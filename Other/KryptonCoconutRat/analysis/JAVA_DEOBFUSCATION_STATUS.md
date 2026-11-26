# Java-layer recovery status — what is still "devirtualized"

Static inventory of the 609 CFR-decompiled files in `recovered_sources/`.

## Counts

| Category | Files |
|---|---|
| Total decompiled classes | 609 |
| Have `native` method declarations (body removed from bytecode) | **221** |
| Use `invokedynamic` constants resolved by native `Constants.*` | **417** |
| Both | 187 |
| Native only | 34 |
| Dynamic constants only | 230 |
| **Neither — plain decompiled Java** | **158** |

* **1,402 native method declarations** across 221 classes. The largest: `dev/krypton/3H` (110), `dev/krypton/3o` (72), `dev/krypton/2E` (66), `dev/krypton/5u` (58), `dev/krypton/4N` (53), `dev/krypton/56` (49).
* **140,713 dynamic-constant markers** across 417 classes (`Constants.cl/ci/cf/cd/cs`). Heaviest: `dev/krypton/3M` (5,866), `dev/krypton/6a` (3,840), `dev/krypton/5_` (3,371).
* Of the 512 `dev/krypton/*` classes, **272 are named in `e.dll`** (i.e. have a native implementation); 240 are not.

## Why the dynamic constants are also blocked

`dev/krypton/Constants.java` is itself native:

```java
public static native int    ci(MethodHandles.Lookup, String, Class, int);
public static native long   cl(MethodHandles.Lookup, String, Class, int);
public static native float  cf(MethodHandles.Lookup, String, Class, int);
public static native double cd(MethodHandles.Lookup, String, Class, int);
public static native String cs(MethodHandles.Lookup, String, Class, int);
static { a.init(Constants.class, 86); }   // a = a.b804821ee8d998c32.a -> e.dll
```

So every `/* dynamic constant */ (long)Constants.cl(...)` marker is a value computed inside `e.dll`, seeded by `a.init(Constants.class, 86)`. Resolving them statically requires reversing that generator, or capturing the resolved values at runtime.

## What is fully recovered (plain Java, 158 classes)

Includes the entire malicious stealer `p379036.a` (21 strings decrypted), the decoy `com.example.ExampleMod`, real entrypoint `dev.krypton.Il`, mixin plugin `dev.krypton.Im`, native loaders `dev.krypton.Ih`/`Ig`, and most cheat-module/GUI classes. No evidence that the stealer was jvmtp-protected.

## Triage of the 158 plain classes

I scanned all 158 plain classes for sensitive APIs and plaintext network endpoints:

* **Only `p379036/a.java`** combines `ProcessBuilder`, `HttpClient`, `URI.create`, `Paths.get`, `Base64` and reflection — the credential stealer.
* `dev.krypton/Il`, `Ii`, `Ij`, `Im` use `setAccessible`/`Unsafe`/`Base64` to load the encrypted module configs and bootstrap the native layer — expected, already documented.
* 6 default-package classes use `java.net.Socket`/`HttpClientCodec` (`26`, `2S`, `2b`, `2c`, `3p`, `7u`) — these are Netty SOCKS/HTTP proxy codec handlers belonging to the networking client, **not C2**.
* The only plaintext URLs outside the stealer are example URLs in a bundled MP3 decoder (`00`, `73`) and the Discord invite in `Il`.
* `dev.krypton.a/d/r` implement an internal tree/map data structure; `Ik` is a trivial identity helper; the remaining default-package classes are bundled libraries (Netty handlers, javazoom MP3 decoder).

**No additional malicious behaviour was found in the untouched classes.**

## Bottom line

Yes — a substantial amount of Java-side code is still unresolved:
1. **1,402 native methods** whose logic is in `e.dll` as either native-compiled machine code or encrypted VM programs.
2. **140,713 constants** computed by the native `Constants` bootstrap.

Neither can be turned back into original Java by a decompiler. Recovering those semantics would require a Windows runtime with JVMTI/JNI instrumentation (capture resolved constants, trace native calls, dump decrypted VM programs) or the upstream source of the cracked client. Nothing in the sample executes here, so runtime recovery was not attempted.
