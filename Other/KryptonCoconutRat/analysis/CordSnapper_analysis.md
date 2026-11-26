# Reverse engineering `dev.krypton.6b` ("Cord Snapper")

Module description from `dev/krypton/Io/a`: **"Sends base coordinates to a Discord webhook."** This is a *client feature*, distinct from the `p379036.a` credential stealer.

## 1. Verdict on virtualization

`dev.krypton.6b` is **not virtualized**. Its class file contains ordinary Java bytecode for:
* `public void 1(dev.krypton.4a)` — the module tick/handler (the real logic);
* `private static void 7(long, dev.krypton.4Q)` — sends data and catches `IOException`;
* the complete `<clinit>` table-decryption routine;
* reflection helpers (`c`, `d`, `g`, `h`), UTF-8 decoder (`a(byte[])`), and invokedynamic bootstraps.

Its `native` methods are only jvmtp helpers: `0(Object[])`, `f(long,long)` (Class resolver), `d(Class,String,Class,int,Class[])` (Method resolver), `b(Lookup,MutableCallSite,String,MethodType,Object[])` (dispatch). The class extends `dev.krypton.5u`, whose own `<clinit>` calls the jvmtp runtime.

## 2. What the code does (from bytecode)

* `<clinit>` calls `a.b804821ee8d998c32.a.init(6b.class, 168)` (native seed), then computes a secret `b` via `dev.krypton.d.a(4018590221701222373L, 2455367160569284907L, class).a(104392138241736L)`.
* It builds a 57-entry `o[]` / `p[]` table of obfuscated class/field/method descriptors via native `Constants.cs(...)` (85 string constants, IDs 22492–22576). `g(long,long)` / `h(long,long)` decode a descriptor (base-36 class IDs separated by `\u0008`) and resolve `Field`/`Method` reflectively; `b(Lookup,...,String,MethodType,Object[])` maps the first character (`¤`, `¢`, `ª`, `B`, `G`, `N`, …) to getter/setter/virtual/static/special method handles. This is a **reflection-dispatch obfuscator**.
* `1(4a)` reads player/world data (via `2l` and `dev.krypton.1`), builds strings with `new StringBuilder()` + `6b.a(int,long)`, assembles a `7f` (JSON-like) object, passes it to a `4Q` object (HTTP client wrapper), and registers `() -> 6b.7(l9, q)` as a callback. `7` invokes a method on `4Q` and swallows `IOException` — consistent with an HTTP POST of coordinates.
* 87 `DC_LONG`, 21 `DC_INT`, 85 `DC_STRING` values are resolved by the native `Constants` bootstrap and are not present in the class file.

## 3. DES-encrypted tables — recovered structure

`<clinit>` decrypts four embedded ciphertext strings with DES. Key derivation (verified against bytecode):

```
v = b XOR 0x743443DDF7FA        # 127767825741818
key[0] = (byte)(v >>> 56)
key[i] = (byte)(v << (8*i) >>> 56)  for i = 1..7
IV = 8 zero bytes
```

* Tables `S1`, `S2` → `String[] c` (5 entries) using `DES/CBC/PKCS5Padding`, bytes via `ISO-8859-1`. Chunking: start with 16 chars (S1) / 40 chars (S2); after each chunk, the next chunk length is the single char at the current offset.
* Tables `T1`, `T2` → `long[] i` (8 entries) using `DES/CBC/NoPadding`, 8-byte chunks interpreted big-endian.

Ciphertexts (Latin-1 bytes, hex) are in `CordSnapper_tables/`:

| File | chars | hex prefix |
|---|---|---|
| `enc0.txt` (S1) | 66 | `32a32d3d80f2ef9d48fa8abda879781d…` |
| `enc1.txt` (S2) | 81 | `dcb79814380ffc8270f5cde166fc629f…` |
| `enc2.txt` (T1) | 48 | `7db7ef078b65a7fb6718cee5f2bc5953…` |
| `enc3.txt` (T2) | 16 | `ca2674103cf64517093bdd4abecbc124` |

## 4. Attempted static break — result

I loaded the original class files in a Linux JVM with all 222 classes' native methods replaced by harmless stubs (ASM), and stubbed `Ih.library` / `a.init` so the Windows-only DLL load is skipped. This let the pure-Java table-building code run without executing `e.dll` or contacting any network.

* The pure-Java seed computation returned `b = 38,553,199,421,424` (0x23105DC1A7F0).
* With `v = b XOR 0x743443DDF7FA`, DES decryption of the first ciphertext block fails with `BadPaddingException`; nearby candidate keys (b, XOR constant, sum, difference) also yield non-printable output.

**Inference:** the real `b` is not the value produced by the unassisted Java computation. The jvmtp `a.init(6b.class, 168)` call before it (and/or the native `Constants` bootstrap) changes runtime state that feeds the seed. That state lives in `e.dll`, so the final DES key cannot be recovered statically from the JAR alone.

## 5. What is delivered

* `CordSnapper_deobfuscated.java` — full CFR output with 193 native-resolved constants rewritten as `DC_LONG(id)` / `DC_INT(id)` / `DC_STRING(id)`; readable control flow and reflect-dispatch logic.
* `CordSnapper_tables/enc0..3.txt` — the four exact ciphertexts.
* This document — the verified decryption algorithm, so the tables can be decrypted once the real seed is known (e.g. from a Windows VM capture).

## 6. Second pass: inside the native runtime (still no seed)

I decompiled the full `Java_a_b804821ee8d998c32_a_init` function (4,144 lines, `recovered_native/e_init_big.c`) by raising Ghidra's decompiler payload limit. Findings:

* `a.init(Class, int)` is a **dispatcher over ~219 class IDs** (0..0xda). Each branch checks an id plus several anti-tamper gates (`FUN_7ffaf4830b70` etc.) and then calls a registration helper (`FUN_7ffaf53153b0` / `...5430` / `...5580` / `...5a20` / `...5b00`) with a table of JNI method names, signatures and native function pointers.
* The branch for **id 168 (0xa8, `6b`)** copies a 168-byte descriptor table from `e.dll` RVA `0xdce230`. Its entries are triples of pointers to (encrypted) method-name strings, signature strings and native code pointers — e.g. signature fragments like `hodType;)Ljava/lang/invoke/MethodHandle;` and class refs `dev/krypton/4I`, `dev/krypton/9v`, `javax/net/ssl/SSLContext`, `java/util/concurrent/ThreadPoolExecutor` appear in neighbouring tables. The names themselves are stored encrypted.
* No plaintext occurrence of the DES key bytes, the computed seed `38553199421424`, the XOR constant, or the dynamic-constant IDs (37854…37940, 4488…4508, 22492…22576) was found in `e.dll`'s raw image.
* I brute-forced plausible key-derivation variants (XOR/no-XOR, rotated and reversed key bytes, ECB/CBC, zero/embedded IV, 8/16-byte blocks): none produced printable plaintext.

**Conclusion:** the protector registers encrypted JNI method tables and computes the per-class constants at runtime. The seed needed for `6b`'s DES tables is not present in the shipped bytes in a directly usable form. Static recovery of the final strings requires either a Windows VM capture of the resolved constants/seed or reversing the jvmtp constant generator end-to-end — neither was attempted here.

## 7. Runtime capture from the user's isolated Windows VM (2026-11-26)

The user ran a plain-Java class loader on Windows 11 (JDK 25) with outbound network blocked, no debugger and no `-javaagent`. Because the JAR's JNA dependency is absent, they supplied a minimal FFM-based stand-in for the single JNA call `jvmtp_seed`; the DLL was still loaded by the real code and the class initializer ran normally (exit 0, empty stderr).

Captured values (verbatim):
* `b = 74670651364405` (`0x43E99DA65435`)
* `c[0] = 2E B6 8E FC D2 53 8B 5C`
* `c[1] = B0 87 E6 83 B4 7C FD BB 40 0C D4 43 3B 06 CE F2`
* `c[2] = 15 9B AB 20 66 9A EC 55`
* `c[3] = 29 C7 57 E3 AD 02 32 27 15 A2 C2 66 16 D9 5C FD FE 86 19 81 7F 8C 37 55`
* `c[4] = D1 CA 47 6B 68 B9 FD D4 EB A6 E3 12 0C 9A D9 20 C2 1D 66 9B 83 3B 79 75`
* `i[]` (longs): `-8628710593689387038, -8198622555239118071, -9125722526748678839, 5778798194077892316, 8822315329120174130, 3772675826082209025, -6423595643193338464, -3441281279402847150`
* `d[]` and `j[]` remain null (lazily filled by `6b.a(int,long)` / `6b.c(int,long)`).

**Correction:** my earlier local decryption failure was my own encoding bug, **not** jvmtp runtime patching. Once the decrypted bytes are treated correctly (`6b.a(byte[])` UTF-8-decodes them with a 0xFF mask), local decryption with the captured `b` reproduces the VM's `c[0..4]` and `i[0..7]` **byte-for-byte**. The shipped bytecode is an exact model of the decryption.

## 8. Final recovery (successful)

A second VM run called the public native `Constants.cl/ci/cs` methods directly and returned all 193 dynamic constants (LONG 37854–37940, INT 4488–4508, STRING 22492–22576). With those plus the captured `b`, `c[]` and `i[]`, the second-level DES decryption was reproduced locally:

```
l11 = b ^ CL(37858) = 102138947824444 (0x5ce513b3eb3c)
a(4489,37898) -> "Coordinates Logged"
a(4490,37900) -> "Coordinates:"
a(4491..4496) -> "**", "**", "**", "**", "**", "**"
a(4500,37927) -> "Krypton CordSnapper"
c(4497,37923) -> 36
c(4498,37924) -> 123
c(4499,37925) -> 160
c(4501,37931) -> 40
```

`6b` also reads a `String` **field** from its own module instance (`6b.e("¤", ...)`) and passes it to `new 4Q(...)` — the HTTP client wrapper — and the encrypted setting table `dev/krypton/Io/c` contains four labels `"Webhook"`. **Conclusion (high confidence):** Cord Snapper posts a Discord-style embed titled **"Krypton CordSnapper"** with a **"Coordinates Logged" / "Coordinates:"** body and bold coordinates, using a **webhook URL from the module's own user-configurable setting**. It is a user-facing coordinate-sharing feature, not a hardcoded second exfiltration endpoint for the credential stealer. This resolves the open question from §1.

## 9. Limitation

Windows execution was performed by the user in a disposable, network-blocked VM with no debugger/agent (and with an FFM stand-in for the absent JNA jar). No URL was visited and no token used. The webhook is user-configured (see §8); it was not compared with the `p379036.a` exfiltration endpoint because no live value was captured. Cord Snapper is a suspicious network-capable feature, not proven second-stage malware.
