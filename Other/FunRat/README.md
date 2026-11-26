# FunRat artifacts

FunRat is a multi-stage Minecraft session stealer and Windows credential
harvester. The full analysis lives in [Papers/FunRat.md](../../Papers/FunRat.md).

This folder holds the static-analysis artifacts referenced by that report.
Nothing here is runnable malware; the decompiled sources are for reading only.

## Layout

| Path | Contents |
| --- | --- |
| `stage1-loader/decompiled/aurora/` | Stage 1 Fabric mod, raw CFR output: entrypoint (`orchid`) plus loader and string-decoding classes (`rattle`, `sardine`, `sherbet`, `quake`, `stumble`). |
| `stage2-downloader/decompiled/core/core.java` | Stage 2 TON/relay-backed downloader that writes `JavaInt.jar` and `dis.jar`. |
| `stage3-javaint/decompiled/` | Stage 3 Windows collection implant, raw CFR 0.152 output (`core/Main.java`, `core/meow.java`, JNA helpers). |
| `stage3-javaint/reconstructed/JavaInt.java` | Cleaned, readable reconstruction of the stage 3 control flow. |
| `stage4-discord/decompiled/` | Stage 4 Discord token stealer/spammer, raw CFR output (`org/example/Main.java`, `core/TorBridge.java`). |
| `stage4-discord/reconstructed/DiscordSpam.java` | Cleaned reconstruction of the stage 4 module. |

## Notes

- `decompiled/` files are verbatim decompiler output. `reconstructed/` files are
  rewritten for readability and omit decoded strings and reflection helpers.
- `stage3-javaint/decompiled/core/Main.java` is the authoritative raw
  decompilation of `JavaInt.jar` (~48k lines, obfuscated control flow).
- `stage4-discord/decompiled/org/example/Main.java` is the authoritative raw
  decompilation of the Discord module.
- Do not run any of this outside an isolated lab. See
  [SECURITY.md](../../SECURITY.md).
