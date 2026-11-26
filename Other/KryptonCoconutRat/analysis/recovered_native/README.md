# Recovered native code (static)

All files were produced by decompiling/disassembling the DLLs **without executing them**.

| File | What it is |
|---|---|
| `f_decomp_ghidra.c` | Ghidra 12.2 headless pseudocode for **all 393 functions** of `f.dll` (0 failures). The JNI export `Java_dev_krypton_Ig_bindModuleMetadata` is at the top; the rest is mostly statically linked MSVC CRT. |
| `e_selected_ghidra.c` | Ghidra 12.2 pseudocode for the **key `e.dll` functions**: `.jvmtpbt` key writer, SSE2 in-place decryptor, `IsDebuggerPresent` gate, `TerminateProcess(0xDEAD)` gate, self-decrypt bootstrap, TLS callback, `JNI_OnLoad`, `jvmtp_seed`. The large `Java_a_b804821ee8d998c32_a_init` function could not be decompiled in one response ("Response buffer size exceeded"); its raw disassembly is in the `.asm` file. |
| `e_init_big.c` | Full 4,144-line decompilation of `Java_a_b804821ee8d998c32_a_init` — the ~219-class-ID dispatcher that registers encrypted JNI method tables for every protected class (including id 168 for `dev.krypton.6b`). |
| `e_jvmtpbt.asm` | `objdump -d -M intel` of the complete custom `.jvmtpbt` section, the `jvmtp_seed` / Java init exports, and the `.text` TLS callback. |

## How to read them

* Ghidra output is **pseudocode, not original source**. Names like `FUN_7ffaf57d45e0`, `DAT_...`, `param_1` are Ghidra placeholders.
* `e.dll` full auto-analysis was attempted but the process was killed on this 17 MB binary; only selected functions were decompiled with analysis disabled.
* The **protected Java methods are not recoverable from these files**. jvmtp virtualized methods exist as encrypted data and are only materialised at runtime; see `DLL_ANALYSIS.md` §5.
* Addresses use each DLL's preferred image base: `e.dll` `0x7ffaf4790000`, `f.dll` `0x180000000`.

## Key functions in `e_selected_ghidra.c`

* `SEL_7ffaf57d4000` — writes the four dwords `0xccfd5365`, `0xf7f86e57`, `0x365833d9`, `0x30b4d46c`.
* `FUN_7ffaf57d4020` — large SSE2 routine that XOR-decrypts a buffer in 16-byte blocks (the custom stream cipher).
* Gate at `0x7ffaf57d45a0` — `IsDebuggerPresent`; if detected, gate at `0x7ffaf57d45c0` calls `TerminateProcess(GetCurrentProcess(), 0xDEAD)`.
* `FUN_7ffaf57d45e0` — verifies `1KAPTMVJ` magic and state dwords, calls `VirtualProtect(RWX)`, decrypts, restores protection, `FlushInstructionCache`.
* `FUN_7ffaf57d4730` (`JNI_OnLoad`) — calls the bootstrap, returns `JNI_VERSION_1_6`.
* `FUN_7ffaf5303af0` (`jvmtp_seed`) — validates 32-byte seed and dispatches through the runtime table.

## Tooling used
`java -jar cfr-0.152.jar` (Java layer), `/opt/ghidra/support/analyzeHeadless` with a custom `DecompileDump.java` / `DecompileSelected.java` post-script, `objdump -d -M intel`, `pefile`, and REA's portable PE inspection tools.
