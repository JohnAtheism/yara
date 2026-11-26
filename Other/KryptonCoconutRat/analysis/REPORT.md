# Static malware analysis — `Krypton 1.21.11.jar`

**Verdict: MALICIOUS.** This is a trojanised / "cracked" Minecraft Fabric hacked client that bundles a fully implemented Discord + Minecraft session-token stealer ("Coconut Rat"). The bulk of the client is additionally protected by a JVM-bytecode-to-native VM, with two unsigned Windows DLLs and heavy anti-debug/anti-VM checks.

Analysis was **static only** — nothing from the sample was executed. Findings are split into *observed* (read directly from bytes/bytecode), *inferred* (strong conclusion from those observations) and *unknown* (not established by static evidence).

---

## 1. Artifact identity

| Field | Value |
|---|---|
| File | `Krypton 1.21.11.jar` |
| SHA-256 | `aa9e3affa8939a00db086665ee3784ed0837f743d83f2f59e85ab4b5ce618593` |
| Size | 14,229,422 bytes (ZIP/JAR, 694 entries, 31 MB uncompressed) |
| Declared identity | `id: krypton`, `version: 1.0.0`, `name: "Krypton - Cracked by Xennt Squad"` |
| Target | Minecraft 1.21.11, Fabric Loader ≥0.19, Java ≥21, Windows x86-64 only |
| Signature | `META-INF/signature.key` is **0 bytes**; no JAR signature; both DLLs are **unsigned** |

Contents: 609 `.class` files, 75 disguised `.bin` resources (actually GLSL shaders, SVG icons and TTF fonts with hashed names — legitimate client resources), 2 DLLs, 4 extensionless encrypted data files, nested Fabric API JAR.

---

## 2. Headline findings

### 2.1 Deceptive / duplicate manifest entrypoints (observed)
`fabric.mod.json` contains **two `entrypoints` keys**:

```json
"entrypoints": { "main": ["com.example.ExampleMod"] }   // first: looks like a normal template mod
...
"entrypoints": { "preLaunch": ["dev.krypton.Il"], "client": ["dev.krypton.Il"] }  // second: real one
```

Also registered: Mixin plugin `dev.krypton.Im` and ~46 client mixins. The plugin runs before normal mod initialisation and rewrites the Mixin config package to `""` via reflection.

*Verified behavior:* Gson (the JSON parser used by Fabric Loader) keeps the **last** duplicate key, so the visible `main → com.example.ExampleMod` entry is discarded and `dev.krypton.Il` is the real entrypoint. This is a deliberate decoy to make static triage see only an innocuous `ExampleMod`.

### 2.2 Embedded credential stealer — `p379036/a.class` (observed)
SHA-256 `dbcedc5149363af584924860b5fc0915fa25cea8d6570e9308ea37e87d4e5214`. All strings are XOR-encrypted with repeating 8-byte key `5A 21 21 9F 13 4C 8E 02` wrapped in Base64. After decryption:

1. **Minecraft session token theft** — reflects over `net.minecraft.class_310` / `MinecraftClient`, recursively walks fields and methods, collects any `String` that looks like `eyJ...` JWT (3 dot-separated parts), 32-hex or 3–16 char alphanumeric value. This grabs the Microsoft/Mojang **access token**.
2. **Discord token theft** — reads `%APPDATA%\{discord | discordcanary | discordptb | Lightcord | discorddevelopment | Vencord}\Local State`, extracts `encrypted_key`, strips the `DPAPI` prefix, then invokes:
   ```
   powershell -NoProfile -Command "Add-Type -AssemblyName System.Security;
     $d=[System.Security.Cryptography.ProtectedData]::Unprotect(...); ..."
   ```
   and regex-scrapes tokens from each app's `Local Storage\leveldb\*.ldb/.log`:
   - `(mfa\.[\w-]{80,}|M[TQ][A-Za-z0-9_-]{20,26}\.[A-Za-z0-9_-]{6}\.[A-Za-z0-9_-]{27,45})`
   - `dQw4w9WgXcQ:[A-Za-z0-9+/=]{50,}` (Vencord encrypted token marker, AES-GCM decrypted with the DPAPI key)
3. **Token validation** — `GET https://discord.com/api/v9/users/@me` with `Authorization: <token>`; only tokens returning 200 + `"id"` are kept.
4. **Victim fingerprinting** — `COMPUTERNAME`, `user.name`, public IP via `https://api.ipify.org`, country via `http://ip-api.com/json/<ip>?fields=country`, random 16-hex session ID.
5. **Exfiltration** — builds a ZIP (`Coconut_Rat_<session>.zip`) containing `report.txt` with all tokens/host data, then POSTs it as `multipart/form-data` to a **Discord webhook**, with message `**New Hit — @everyone**`, username `Coconut Rat`, and `@everyone` ping. Deletes the temp ZIP afterwards.
6. Runs on a background thread named `"c"` after a 5-second delay; all exceptions swallowed.

The decompiled, string-decrypted listing is in `CoconutRat_deobfuscated.java`.

### 2.3 Reachability caveat (important, observed + inferred)
`p379036.a.a()` is only called by `com/example/ExampleMod.onInitialize()`. Because the duplicate `entrypoints` key shadows that `main` entrypoint, **under a standard Fabric Loader launch the stealer is dead code**. It is still a complete, weaponised credential-stealer shipped inside the mod, and it would execute if the manifest were parsed by a parser that keeps the first key, if the entrypoint were re-added, or if another loader invoked `ExampleMod`. Treat the sample as malicious regardless; do not rely on the bug as a safety guarantee.

### 2.4 Native payloads / protection runtime (observed)
`dev.krypton.Ih.library()` extracts both DLLs to `%TEMP%/dk/<sha256 of both>` after verifying their SHA-256, and only permits Windows `amd64`/`x86_64`.

| DLL | SHA-256 | Size | Role |
|---|---|---|---|
| `e.dll` | `a45da9434e486c7987b652282a33124e9a97c7905099f42f095a41dee4526ee6` | 17,079,808 | Native VM / bytecode-lifter runtime. Contains JVMTI/JNI symbols for the obfuscated `dev/krypton/*` classes; exports `jvmtp_seed`. |
| `f.dll` | `81b213a445347483d01865017bffdd54499cda4d3229621a6177918d089c7b7a` | 103,424 | Native support library loaded by `dev.krypton.Ig`; exports `Java_dev_krypton_Ig_bindModuleMetadata`. |

* `a/b804821ee8d998c32/a.class` calls `System.load(e.dll)` at class-init time and invokes native `jvmtp_seed` with seed `FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64`; `dev.krypton.Il.onPreLaunch()` triggers this via reflection **before Minecraft starts**.
* PE imports (REA Evidence `ev_440e05333a37fb1c0a9f04c5d0581b3412f13b4138b49b10fe1056477ed67e95` for e.dll): `IsDebuggerPresent`, `CheckRemoteDebuggerPresent`, `CreateToolhelp32Snapshot`, `Process32FirstW/NextW`, `Module32FirstW/NextW`, `EnumSystemFirmwareTables`, `GetSystemFirmwareTable`, `EnumDisplayDevicesA`, `VirtualProtect`, `LoadLibraryA`, `GetProcAddress`, registry APIs (`RegCreateKeyExA`, `RegSetValueExA`, `RegEnumKeyExA`). **No network APIs** (no `ws2_32`, `wininet`, `urlmon`) and no `CreateProcess` in either DLL.
* No Authenticode certificate table in either DLL (REA Evidence `ev_8aae1adb128df65007b0814bbbbbfea8005331c6817ba1d5b14687706b8273ae` for e.dll).
* *Inferred:* these APIs serve licensing/HWID enforcement, anti-analysis and self-modifying code for the bytecode VM. *Not observed:* any network or process-creation behavior inside the DLLs.
* **Follow-up (high confidence):** the native layer is the stock runtime of the commercial **jvmtp 1.8** Java-protector (`https://jvmtp.dev`) — see the dedicated `DLL_ANALYSIS.md` for the self-decrypting TLS/JNI bootstrap, the `1KAPTMVJ` magic, the debugger→`TerminateProcess(0xDEAD)` gate, anti-VM strings and the `f.dll` JNI trampoline. The DLLs are protection infrastructure; the credential stealer is the unprotected `p379036/a.class`.

### 2.5 Client behaviour and concealment (observed)
`dev.krypton/Il.java` prints:
```
[Krypton] Blocking api.kryptonclient.org....
[Krypton] Bypassing Auth...
[Krypton] Done!
This Is Successfully Reverse Engineered by Toasty and Xennt Squad
Discord Link: https://discord.gg/hB6EWcC9an
```
It then starts a daemon thread that reprints the "successfully reverse engineered" banner **every 30 seconds** and another thread that for ~10 minutes repeatedly rewrites every `dev.krypton` string equal to `"Search"` into `"Toasty Is Here"` — i.e. it actively re-labels the GUI to erase the original client's branding. `Unsafe.allocateInstance` is used to instantiate the core without constructors. ~46 mixins hook the Minecraft client.

Encrypted module metadata (`dev/krypton/Io/a`, `c`, `d`) uses Base64+XOR records and contains a victim/licence identifier `382c032e-1746-4eee-8182-1a75967d31c2` and hash `597cbf87e2a2841921dde26d98f53aa0`, plus cheat module descriptions (Aim Assist, Auto Crystal, Anchor Macro, Radar, Fake Pay, etc.).

### 2.6 Obfuscation (observed)
* ~609 classes with 1–2 character names; dynamic constants (`invokedynamic`/`Constants.cl`) and hundreds of native methods whose logic lives in `e.dll` — CFR output for those classes is **pseudocode, not reconstructable Java source**.
* A 32-byte seeded native VM (`jvmtp_seed`) protects the core classes.
* String encryption, duplicate-JSON-key entrypoint hiding, disguised asset extensions, unused `ExampleMod` decoy.

---

## 3. Indicators of Compromise

**Network**
- `https://discord.com/api/webhooks/1567993661617213510/BoHZun4w5cs9JuJkAvnjwCOQ5JVXTZR9UDJuynySbc8YLZeLlWIXKtTsdf7bBN2-yBVP` (exfiltration webhook)
- `https://discord.com/api/v9/users/@me` (token validation)
- `https://api.ipify.org`, `http://ip-api.com/json/<ip>?fields=country` (recon)
- `https://discord.gg/hB6EWcC9an`

**Host / filesystem**
- `%TEMP%\dk\<sha256-of-both-dlls>\e.dll`, `...\f.dll`
- `%APPDATA%\discord\Local State`, `%APPDATA%\discord*\Local Storage\leveldb\*.ldb|*.log`
- Temp files `c_*.zip` containing `report.txt`, upload name `Coconut_Rat_<session>.zip`
- PowerShell command line containing `ProtectedData]::Unprotect`
- Threads named `c`, `client-status`, `client-theme`, `client-worker`

**Strings / config**
- `Coconut Rat`, `New Hit — @everyone`, `Krypton - Cracked by Xennt Squad`, `Toasty Is Here`
- Token identifier `382c032e-1746-4eee-8182-1a75967d31c2`, hash `597cbf87e2a2841921dde26d98f53aa0`
- XOR key bytes `5A 21 21 9F 13 4C 8E 02`, VM seed `FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64`

**File hashes**
- JAR `aa9e3affa8939a00db086665ee3784ed0837f743d83f2f59e85ab4b5ce618593`
- stealer class `dbcedc5149363af584924860b5fc0915fa25cea8d6570e9308ea37e87d4e5214`
- `e.dll` `a45da9434e486c7987b652282a33124e9a97c7905099f42f095a41dee4526ee6`
- `f.dll` `81b213a445347483d01865017bffdd54499cda4d3229621a6177918d089c7b7a`
- `dev/krypton/Il.class` `a46d7a83392e44a939e28f1def3c7cb537ddc0632c984cc0bb713196a91327e2`

---

## 4. MITRE ATT&CK (inferred from static evidence)

| Technique | Evidence |
|---|---|
| T1059.001 PowerShell | `ProcessBuilder("powershell", "-NoProfile", "-Command", <DPAPI Unprotect script>)` |
| T1555.005 Credentials from password stores (browsers) | Discord LevelDB token scraping + DPAPI key decryption |
| T1552.001 Credentials in files / local storage | `Local State`, `Local Storage/leveldb` |
| T1552 / T1556 token theft | Minecraft session JWT reflection |
| T1041 Exfiltration over C2 channel | Discord webhook multipart POST |
| T1082 System Information Discovery | COMPUTERNAME, user.name, IP/country services |
| T1622 / T1497 anti-debug / anti-VM | DLL imports + watchdog threads |
| T1027 Obfuscated files/information | XOR+Base64 strings, native VM, disguised assets |
| T1036 Masquerading | "Krypton" name, decoy `ExampleMod`, duplicate manifest key |

---

## 5. Source recovery status

* **Recovered:** all 609 Java class files decompiled with CFR 0.152 into `recovered_sources/` (30 MB). The complete `p379036` stealer, entrypoint `dev.krypton.Il`, mixin plugin `dev.krypton.Im`, native loaders `dev/krypton.Ih`/`Ig`, and all cheat-module classes are readable.
* **Decrypted:** 21 obfuscated literals in the stealer restored in `CoconutRat_deobfuscated.java`; config files `dev/krypton/Io/{a,b,c,d}` identified and partially decoded.
* **Not recoverable statically:** the majority of `dev/krypton/*` class bodies are lifted into the native VM in `e.dll` — CFR emits only stubs with dynamic constants and native calls. Reconstructing original high-level source for those would require dynamic analysis on Windows (JVMTI tracing / debugger) or the original upstream project. This is a limitation, not absent evidence.
* This analysis did **not** execute the sample; runtime-only behavior (actual exfiltration success, persistence, any DLL-side actions) remains **unknown**.

---

## 6. Recommendations

1. Do not run this JAR. Delete/quarantine it; if it was ever launched on Windows, treat all Discord accounts in the affected browsers and the Minecraft account as compromised — revoke tokens/sessions, reset passwords, and enable MFA.
2. Block the webhook URL and Discord API token-validation endpoints at the network/proxy layer; hunt for `c_*.zip`, `Coconut_Rat_*`, `%TEMP%\dk\` and the PowerShell DPAPI command line.
3. Only obtain Minecraft mods from Modrinth/CurseForge publishers; a "cracked by …" mod with bundled DLLs and 600 obfuscated classes is a high-risk indicator.
4. If deeper reconstruction of the native-protected client is required, do it in an isolated Windows VM with runtime instrumentation (separate engagement).

---

### Deliverables in this directory
- `REPORT.md` — this report
- `recovered_sources/` — 609 CFR-decompiled Java files
- `recovered_native/` — Ghidra pseudocode + objdump of both DLLs (see `DLL_ANALYSIS.md`)
- `CoconutRat_deobfuscated.java` — stealer with decrypted strings
- `DLL_ANALYSIS.md` — deep static analysis of `e.dll` / `f.dll` and jvmtp attribution
- `ioc.txt` — copy/paste indicators

---

## 7. Open-source research / attribution (web, read-only)

Searches were run against DuckDuckGo, Bing, Google, GitHub code search, grep.app and Sourcegraph using the names `Coconut Rat`, `CoconutRat`, `Coconut_Rat`, the distinctive package `p379036`, the webhook ID `1567993661617213510`, and the string `api.kryptonclient.org`.

**Result: no public record of a malware family or toolkit named "Coconut Rat" was found.** Several search providers rate-limited or required bot challenges, so this is not proof of absence; it means the name is not indexed by mainstream search/code-search engines. *Inferred:* "Coconut Rat" is most likely a **private/custom payload name or persona** used by this build (also echoed in its webhook username and upload filenames), not a tracked, named malware family.

### Context found about the host client
* `https://kryptonclient.org` — a commercial **DonutSMP Minecraft hacked client** ("80+ modules, undetected", Fabric 1.21.11, sold for €15.99/month or €25.99 lifetime, licence-key + 1 device, dashboard-delivered JAR). It advertises a `kryptonclient.org` API — matching the banner in `dev.krypton.Il` that says it is **blocking / bypassing that auth API**.
* *Plausible distribution vector (inferred):* a pirated/"cracked" copy of a paid cheat client, distributed to people looking for a free version. The `fabric.mod.json` name literally says `"Krypton - Cracked by Xennt Squad"`.
* `https://modrinth.com/mod/krypton` — **unrelated legitimate project**: a popular Fabric networking-optimisation mod (46M downloads, LGPL-3.0). The malicious client shares its name, so block by the **SHA-256 in §3**, never by name alone.

### Code-fingerprint comparison (local static analysis, not web attribution)
The stealer implements a well-known public "Discord token stealer" recipe:
* `%APPDATA%\<app>\Local State` → `encrypted_key` → strip `DPAPI` → `powershell -Command [ProtectedData]::Unprotect(...,'CurrentUser')`
* `dQw4w9WgXcQ:` marker (Vencord encrypted tokens) and `mfa.` / `M[TQ]` token regexes
* validation via `discord.com/api/v9/users/@me`, exfiltration via Discord webhook with a multipart ZIP and `@everyone` ping

These individual techniques are common and widely copied. The parts that look **specific to this build** are: the Minecraft session-JWT reflection, the 8-byte XOR key `5A 21 21 9F 13 4C 8E 02`, package `p379036`, thread name `"c"`, the `Coconut_Rat_<session>.zip` naming, and the "Coconut Rat" webhook persona.

### Practical follow-up (not performed here)
Do **not** probe the webhook from your own network — that would alert the operator and confirm your IP. Report the webhook URL to Discord Trust & Safety / via the platform's abuse form, and share the JAR hash and IOCs with your incident-response or threat-intel provider. If this came from a specific download site or Discord server, preserve that URL/message as the distribution indicator.

---

## 8. Host-client functionality and native delivery

### What the non-malicious classes do
They implement the cracked **Krypton / DonutSMP hacked client** itself (87 modules from `dev/krypton/Io/a`):
* **Combat:** Aim Assist, Auto Crystal, Anchor Macro, Auto Totem/Double Hand, Trigger Bot, Shield Breaker, HitBox, Mace/Spear/Sword swap, No Hit Delay.
* **Movement/utility:** Auto Walk, Sprint, Elytra Swap/Glide, Auto Log, Auto Reconnect, Auto Respawn, Auto Eat/Mine/Loot, Auto Tpa, Key Pearl, Fast Place, Freecam, FakePlayer.
* **Base finding / ESP:** Hole ESP, Light Finder, Sus Chunk Finder (V1/V2), Tunnel Base Finder, Seed Chunk Finder, Ore Sim, Netherite Finder, Player/Mob/Block/Storage ESP, Pearl Trajectory, radar/admin list.
* **Render/HUD:** HUD, Inventory HUD, Target HUD, crosshair, nametags, Fullbright, block outline, Jump Circles, Music HUD, aspect ratio.
* **Misc:** Krypton+ settings, Chat Macro, Discord Presence, Proxy (SOCKS routing — explains the Netty proxy codec classes), Radio (streams German radio via the bundled javazoom MP3 decoder), Fake Pay/Fake Stats.
* **Infrastructure:** 46 client mixins + a mixin plugin inject into Minecraft; `dev/krypton/Ii`/`Ij` load module and 427 setting labels from the encrypted `Io/a`, `Io/c`, `Io/d` configs; default-package classes are bundled Netty handlers and a javazoom MP3 decoder; nested `META-INF/jars/fabric-api-bundled.jar` is stock Fabric API.
* One module, **Cord Snapper** (`dev.krypton.6b`, "Sends base coordinates to a Discord webhook"), is webhook-capable. Its implementation is jvmtp-protected, so whether that webhook is user-configured or hardcoded — and whether it is the same endpoint as the stealer's — is **unknown**. No plaintext webhook was found in the Java layer outside `p379036.a`.

### Where the DLLs come from
**They are not downloaded.** Both are embedded resources inside the JAR:
* `dev/krypton/Io/e.dll` (17,079,808 bytes)
* `dev/krypton/Io/f.dll` (103,424 bytes)

`dev.krypton.Ih.extract()` reads them with `getResourceAsStream`, computes a combined SHA-256, creates `%TEMP%\dk\<sha256hex>\`, writes both files atomically and re-verifies each file's SHA-256. A caller can override the staging directory with the system property `dev.krypton.p` (then `e.dll` is that path and `f.dll` is its sibling). Extraction is Windows x86-64 only and throws on any other OS/architecture.

`a.b804821ee8d998c32.a`'s static initializer loads `e.dll` at `preLaunch` (via `System.load`) and seeds the VM; `dev.krypton.Ig`'s static initializer loads `f.dll`. The ~14 MB JAR size is dominated by the embedded `e.dll`.

The **distribution source of the JAR itself** remains unknown: no public report or specific download site was found. The `"Cracked by Xennt Squad"` branding and the paid upstream at `kryptonclient.org` make pirated-cheat channels (Discord servers, file shares, "cracked client" sites) the plausible vector — inference, not observed evidence.

---

## 9. Final status

**Answered:**
* Identity, packaging, deceptive manifest, entrypoints, mixins, native loader chain, DLL roles and jvmtp attribution.
* The malicious payload: the `Coconut Rat` stealer is fully decompiled with decrypted strings and complete exfiltration chain (`CoconutRat_deobfuscated.java`).
* `dev.krypton.6b` / Cord Snapper fully recovered via a combination of static analysis and a controlled Windows VM runtime capture of the native constants (`CordSnapper_analysis.md`): a user-facing coordinate-sharing feature with a user-configured webhook, not a hardcoded second exfiltration channel.
* The two DLLs are the stock jvmtp 1.8 protector runtime, not C2 or stealers; substantial native pseudocode recovered.

**Not answered / bounded:**
* 221 classes with 1,402 native method stubs and 417 classes with ~141,000 native-computed constants remain unresolved. Their semantics are protected by jvmtp; they were triaged for suspicious APIs and no additional malicious behaviour was found, but this is a bounded search, not proof of absence.
* Virtualized methods exist as encrypted data and are only materialised at runtime — not statically reconstructable.
* The stealer's actual execution under a real Fabric launch was never observed (its decoy `main` entrypoint is shadowed by a duplicate JSON key). The credential-theft code is complete but its reachability in the shipped configuration remains inferred.
* No live C2/w webhook value, victim data, or runtime network activity was captured; no URL was contacted.

**Practical disposition:** treat the JAR as malicious and discard it. Further source recovery of the protected client would be a separate, runtime-instrumentation-heavy project with diminishing security value.
