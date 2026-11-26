# Native payload analysis — `e.dll` and `f.dll`

Companion to `REPORT.md`. All work below is **static**: PE parsing (pefile), REA portable PE tools, `objdump`, Ghidra 12.2 headless decompilation, and vendor documentation. **Nothing was executed.**

## 1. Identity and packaging

| | `e.dll` | `f.dll` |
|---|---|---|
| SHA-256 | `a45da9434e486c7987b652282a33124e9a97c7905099f42f095a41dee4526ee6` | `81b213a445347483d01865017bffdd54499cda4d3229621a6177918d089c7b7a` |
| Size | 17,079,808 | 103,424 |
| Format | PE32+ DLL, x86-64, 9 sections | PE32+ DLL, x86-64, 6 sections |
| PE timestamp | **2066-06-28** (forged/future) | 2026-10-18 |
| Image base | `0x7ffaf4790000` | `0x180000000` |
| Overlay | none | none |
| Signature | **no Authenticode table** | **no Authenticode table** |

### Sections

`e.dll`: `.text` 12.3 MB (entropy 6.09), `.rdata` 2.2 MB (**entropy 7.87** — encrypted/packed data), `.buildid`, `.data` (mostly zero), `.pdata`, **`.jvmtpbt`** (executable, 0x743 bytes), **`.jvmtpmf`** (0x18 bytes), **`.tls`**, `.reloc`.
`f.dll`: ordinary MSVC-style sections; no custom protection sections.

## 2. Exports (REA `inspect_native_exports`)

`e.dll` — only three exports:
1. `JNI_OnLoad` (returns JNI version `0x10006` / JNI 1.6)
2. `Java_a_b804821ee8d998c32_a_init`
3. `jvmtp_seed`

`f.dll` — one export:
1. `Java_dev_krypton_Ig_bindModuleMetadata`

These line up exactly with the Java loaders: `a/b804821ee8d998c32/a.class` calls `System.load(e.dll)` then `jvmtp_seed(byte[32])`; `dev/krypton/Ig.class` calls `System.load(f.dll)` and declares native `bindModuleMetadata(Class, Class)`.

## 3. `e.dll` — self-decrypting protector runtime

### Boot chain
* A **TLS callback** (`.../0x7ffaf57d4720`) calls the bootstrap at `.../0x7ffaf57d45e0` on process attach (`fdwReason == 1`). `JNI_OnLoad` calls the same bootstrap again.
* The bootstrap verifies a magic qword at `.jvmtpbt+0x1000` = **`0x4a564d5450414b31`** → ASCII **`1KAPTMVJ`** (the same magic starts the `.jvmtpmf` section).
* It checks two state dwords and two "gate" functions, then calls `VirtualProtect(..., 0x40 /*PAGE_EXECUTE_READWRITE*/)` on a region whose length is stored in the protector metadata, decrypts it in place with an **SSE2 stream cipher** (XOR/shift/multiply, with `expand 32-byte k` ChaCha-style constants visible), calls `VirtualProtect` to restore the old protection, then `FlushInstructionCache`.
* The bootstrap then advances the state to `2` (one-time init).

### Anti-analysis
* Gate 1 at `.../0x7ffaf57d45a0`: `IsDebuggerPresent`; if non-zero → gate 2 at `.../0x7ffaf57d45c0`: `GetCurrentProcess` + `TerminateProcess(handle, 0xDEAD)` — **immediate process kill on debugger detection**.
* Imports also include `CheckRemoteDebuggerPresent`, `CreateToolhelp32Snapshot`, `Process32FirstW/NextW`, `Module32FirstW/NextW`, `EnumSystemFirmwareTables`, `GetSystemFirmwareTable`, `EnumDisplayDevicesA`.
* Embedded anti-VM/Wine strings: `VBoxVBoxVBox`, `VMwareVMware`, `wine_get_version`, `HARDWARE\DESCRIPTION\System`, `HARDWARE\DESCRIPTION\System\BIOS`, `SYSTEM\CurrentControlSet\Enum\PCI`, `\\.\PhysicalDrive0`, `Software\Classes\CLSID`, `%s\System32\winevt\Logs`.
* 272 distinct `dev/krypton/<name>` strings and JNI descriptors such as `(CLdev/krypton/24;SILdev/krypton/5u;)V` — the native runtime implements/transpiles specific client classes/methods.
* No network APIs (`ws2_32`, `wininet`, `urlmon`) and no `CreateProcess` in either DLL.

### `jvmtp_seed`
Validates non-null pointer and `len >= 0x20`, then looks up a handler through a runtime table and tail-jumps to it — i.e. it installs the 32-byte seed (`FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64`, supplied from Java) into the protector runtime.

### `Java_a_b804821ee8d998c32_a_init`
Large one-shot guarded initializer (`lock cmpxchg`, ~0xa80-byte stack frame) that performs several internal setup calls and checks three runtime-state flags before proceeding. It is the JNI entry used by the protected classes.

## 4. `f.dll` — JNI trampoline (Ghidra 12.2 headless, 393/393 functions decompiled)

`Java_dev_krypton_Ig_bindModuleMetadata(JNIEnv*, jclass, Class a, Class b)`:
1. `FindClass(b)` and `GetMethodID(b, "prepare", "(Ljava/lang/Object;)Z")`; caches both in globals.
2. Checks for a pending Java exception; if none:
3. Calls `RegisterNatives(a, {name:"1", sig:"([Ljava/lang/Object;)Z", fnPtr: 0x180001030}, 1)`.
4. On failure, throws `java/lang/IllegalStateException("Cannot bind recovered module metadata")`.

The registered native `1([Ljava/lang/Object;)Z` is a thunk at `0x180001030` → `0x180001000`, which calls the cached `prepare(Object)` method through `CallBooleanMethodV`. In other words, `f.dll` installs a hidden native bridge that forwards a call back into Java. This is a **call-concealment/hook-restoration mechanism**, not exfiltration or command execution.

The remaining 392 decompiled functions are almost entirely the statically linked **MSVC C/C++ runtime**: exception dispatch (`__C_specific_handler`, `RtlVirtualUnwind`), `__acrt*` floating-point table management (`VirtualProtect` on `.fptable`), `LoadLibraryExW`/`GetProcAddress`, and Watson fail-fast paths (`TerminateProcess` with `0xc0000409` / `0xc0000417`). The `IsDebuggerPresent` calls in `f.dll` sit inside CRT exception handling, not custom anti-analysis logic — unlike `e.dll`, where it is a deliberate kill switch.

## 5. Attribution of the native layer

Vendor documentation at **`https://jvmtp.dev`** and **`https://jvmtp.dev/features`** (jvmtp 1.8, © 2026) describes a commercial "Java bytecode → C++/JNI transpiler":
* protected methods leave the JAR as native machine code;
* sensitive methods run in an **encrypted VM**, rebuilt differently per release, decrypted on demand and self-modifying at runtime;
* optional native obfuscation: hidden strings/constants, scrambled control flow, **concealed calls**;
* anti-tamper: refuses to run under a debugger/profiler/injected agent, **restores its own call table on entry**, re-checks continuously;
* "Nothing phones home" — the protected JAR is self-contained.

Every observed element matches: the `jvmtp_seed` export, `1KAPTMVJ` magic, `.jvmtpbt`/`.jvmtpmf` sections, self-decryption under `VirtualProtect`, `IsDebuggerPresent`→`TerminateProcess(0xDEAD)`, anti-VM strings, and `f.dll`'s call-table bridging.

**Conclusion (high confidence, inferred):** both DLLs are the **stock runtime of the commercial jvmtp Java protector**, applied to the cracked Krypton client. They are protective/anti-analysis infrastructure, **not** the credential-stealing component. The stealer is the plain-Java `p379036/a.class`, deliberately left outside the protector (likely so it can be compiled/portable and perhaps to preserve the decoy entrypoint). The DLLs still materially hinder analysis and should be treated as hostile artefacts, but no evidence of network activity, process creation, persistence or data theft was found in them.

## 6. Limitations / unknowns
* Decompiling the virtualized methods is out of reach statically: their logic exists as encrypted data and is only materialised at runtime. Ghidra output for `e.dll` covers the native runtime/bootstrap, not the protected Java methods.
* Dynamic behavior (actual decryption keys, timing of anti-tamper checks, whether any protected method implements additional functionality) was **not** observed — no Windows execution was performed.
* The forged 2066 PE timestamp is evidence of deliberate metadata tampering or a nonstandard build, but its exact cause is unknown.

## 7. Recovered native code

Decompiled/disassembled artefacts are in `recovered_native/`:
* `f_decomp_ghidra.c` — Ghidra pseudocode for all **393** `f.dll` functions (0 failures).
* `e_selected_ghidra.c` — Ghidra pseudocode for the key `e.dll` functions (bootstrap, cipher, anti-debug gates, `JNI_OnLoad`, `jvmtp_seed`, TLS callback). The large Java-init function exceeded the decompiler's response buffer; its raw disassembly is included instead.
* `e_jvmtpbt.asm` — objdump of the full custom `.jvmtpbt` section plus exports/TLS callback.
* `README.md` — reading guide and function index.

Full auto-analysis of the 17 MB `e.dll` was killed on this host, so only selected functions were decompiled (with analysis disabled). The virtualized Java methods are encrypted data and are not statically reconstructable.

## 8. Evidence references
* REA `inspect_pe_imports` e.dll: `ev_440e05333a37fb1c0a9f04c5d0581b3412f13b4138b49b10fe1056477ed67e95`
* REA `inspect_pe_certificates` e.dll: `ev_8aae1adb128df65007b0814bbbbbfea8005331c6817ba1d5b14687706b8273ae`
* REA `inspect_pe_load_config` e.dll: `ev_5fd386a20f0628a4969a99e509fd2c4a1dbb93c93e193048d8bd021299360831`
* Local artefacts: `objdump` disassembly of `.jvmtpbt`, Ghidra headless output `/tmp/opencode/f_decomp.c` (393 functions), vendor pages above.
