# Krypton / "Coconut Rat" — analysis artifacts

A cracked copy of the paid **Krypton** DonutSMP hacked client with an embedded
**Coconut Rat** Discord/Minecraft session-token stealer. The original JAR is
malware and is **not** stored here, per [SECURITY.md](../../SECURITY.md). This
folder contains static-analysis output only.

## Sample

| Property | Value |
|---|---|
| File | `Krypton 1.21.11.jar` |
| SHA-256 | `aa9e3affa8939a00db086665ee3784ed0837f743d83f2f59e85ab4b5ce618593` |
| Size | 14,229,422 bytes; 694 ZIP entries |
| Declared name | `Krypton - Cracked by Xennt Squad` |
| Fabric entrypoint | hidden `dev.krypton.Il` (duplicate `entrypoints` key shadows decoy `com.example.ExampleMod`) |
| Native layer | `dev/krypton/Io/e.dll` `a45da943…6ee6`, `f.dll` `81b213a4…c7b7a` — jvmtp 1.8 protector runtime |

## Layout

| Path | Contents |
|---|---|
| `analysis/REPORT.md` | Full static malware report, MITRE mapping, IOCs, limitations |
| `analysis/CoconutRat_deobfuscated.java` | Stealer `p379036/a.class` with all 21 XOR strings decrypted |
| `analysis/CordSnapper_analysis.md` | `dev.krypton.6b` recovery, incl. Windows VM runtime capture |
| `analysis/CordSnapper_deobfuscated.java` | Module source with native constants rewritten as `DC_*` |
| `analysis/DLL_ANALYSIS.md` | PE/export/anti-debug/anti-VM analysis of both DLLs |
| `analysis/JAVA_DEOBFUSCATION_STATUS.md` | Recovery status: 609 classes; what is still jvmtp-protected |
| `analysis/ioc.txt` | Copy/paste indicators |
| `analysis/recovered_sources/` | 609 CFR-decompiled Java files |
| `analysis/recovered_native/` | Ghidra pseudocode / objdump of the DLLs |
| `analysis/CordSnapper_tables/` | Encrypted DES tables used in the recovery |

## Findings in brief

* **Credential theft:** `p379036.a` harvests Minecraft session JWTs by reflection
  and Discord tokens from six clients' LevelDB stores, decrypting DPAPI keys via
  `powershell -Command [ProtectedData]::Unprotect`. Validates tokens against
  `discord.com/api/v9/users/@me`, fingerprints the host (`api.ipify.org`,
  `ip-api.com`), then POSTs a ZIP report to a hardcoded Discord webhook as
  `Coconut Rat` with an `@everyone` ping. All strings are Base64+XOR (`5A 21 21 9F 13 4C 8E 02`).
* **Deception:** duplicate `entrypoints` key in `fabric.mod.json` hides the real
  entrypoint behind a template `ExampleMod`; the decoy entrypoint is the one that
  calls the stealer and is shadowed under Fabric's Gson parser (so the stealer is
  likely dormant in the shipped configuration — treat the sample as malicious regardless).
* **Protection:** everything else is wrapped in commercial **jvmtp 1.8**
  (native-compiled methods, encrypted VM, TLS/JNI self-decryption, debugger kill
  via `TerminateProcess(0xDEAD)`, VM/Wine detection). The DLLs are protection
  infrastructure, not C2 or stealers.
* **Cord Snapper:** a user-facing "send base coordinates to a Discord webhook"
  module; fully recovered with a controlled Windows VM capture. The webhook is a
  **user setting**, not a second hardcoded exfil endpoint.

YARA rules: [`../../yara/coconutrat.yar`](../../yara/coconutrat.yar).

Do not execute any of this outside an isolated, authorized lab.
