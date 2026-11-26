/*
    YARA rules for the "Krypton / Coconut Rat" cracked Minecraft client
    -------------------------------------------------------------------
    Sample: Krypton 1.21.11.jar
      SHA-256: aa9e3affa8939a00db086665ee3784ed0837f743d83f2f59e85ab4b5ce618593
      Size:    14,229,422 bytes
      SHA-256 of embedded e.dll: a45da9434e486c7987b652282a33124e9a97c7905099f42f095a41dee4526ee6
      SHA-256 of embedded f.dll: 81b213a445347483d01865017bffdd54499cda4d3229621a6177918d089c7b7a

    Notes:
      * Almost every behavioural string in the stealer is Base64+XOR encrypted
        (key 5A 21 21 9F 13 4C 8E 02), so raw-JAR coverage relies on ZIP entry
        names, which are stored in clear.
      * Class rules match extracted .class files (strings inside entries are
        deflated in the archive). Decoded rules match decompiled output, memory
        dumps, or the analysis artifacts in Other/KryptonCoconutRat/.
      * The DLL rule requires sample-specific JNI export names in addition to
        generic jvmtp section markers, because jvmtp itself is legitimate
        commercial software.
      * Existing yara/krypton_loader.yar covers a DIFFERENT Krypton sample
        (702,525 bytes, com/example/Helper.class, Ethereum dead-drop).

    Author: malware analysis notes
    Date:   2026-11-26
    TLP:    WHITE
*/

import "hash"


rule CoconutRat_Krypton_KnownHash
{
    meta:
        description = "Exact known Krypton / Coconut Rat cracked client JAR"
        author = "malware analysis notes"
        date = "2026-11-26"
        sample_sha256 = "aa9e3affa8939a00db086665ee3784ed0837f743d83f2f59e85ab4b5ce618593"
        severity = "high"
        confidence = "high"
        scope = "any file"
    condition:
        filesize == 14229422 and
        hash.sha256(0, filesize) == "aa9e3affa8939a00db086665ee3784ed0837f743d83f2f59e85ab4b5ce618593"
}


rule CoconutRat_Krypton_JAR_Structural
{
    meta:
        description = "Raw JAR: Krypton cracked client entry layout (jvmtp DLLs, hidden entrypoint, p379036 stealer)"
        author = "malware analysis notes"
        date = "2026-11-26"
        severity = "high"
        confidence = "high"
        scope = "raw JAR/ZIP"
    strings:
        $dll_e     = "dev/krypton/Io/e.dll" ascii
        $dll_f     = "dev/krypton/Io/f.dll" ascii
        $agent     = "a/b804821ee8d998c32/a.class" ascii
        $stealer   = "p379036/a.class" ascii
        $decoy     = "com/example/ExampleMod.class" ascii
        $real_main = "dev/krypton/Il.class" ascii
        $cfg_a     = "dev/krypton/Io/a" ascii
        $cfg_b     = "dev/krypton/Io/b" ascii
        $cfg_c     = "dev/krypton/Io/c" ascii
        $cfg_d     = "dev/krypton/Io/d" ascii
        $mixins    = "client.mixins.json" ascii
        $fabric    = "fabric.mod.json" ascii
    condition:
        uint32be(0) == 0x504B0304 and
        filesize > 10MB and filesize < 20MB and
        all of ($dll_e, $dll_f, $agent, $stealer, $decoy, $real_main) and
        $fabric and $mixins and
        3 of ($cfg_*)
}


rule CoconutRat_Stealer_Class
{
    meta:
        description = "Extracted p379036/a.class: Coconut Rat Discord/Minecraft token stealer"
        author = "malware analysis notes"
        date = "2026-11-26"
        severity = "high"
        confidence = "high"
        scope = "extracted .class file"
    strings:
        $cls      = "p379036/a" ascii
        $u1       = "Coconut_Rat_" ascii
        $u2       = "Coconut Rat" ascii
        $u3       = "New Hit" ascii
        $u4       = "----Coconut" ascii
        $u5       = "payload_json" ascii
        $u6       = "allowed_mentions" ascii
        $u7       = "everyone" ascii
        $u8       = "getSession" ascii
        $u9       = "Authorization" ascii
        $u10      = "User-Agent" ascii
        $u11      = "fields=country" ascii
        $u12      = "\"country\"" ascii
        $u13      = "Local State" ascii
        $u14      = "leveldb" ascii
        $u15      = "powershell" ascii
    condition:
        uint32be(0) == 0xCAFEBABE and
        filesize < 100KB and
        $cls and
        10 of ($u*)
        /* C2 URLs are XOR+Base64 encrypted in this class; see Decoded_Indicators. */
}


rule CoconutRat_Encrypted_Module_Config
{
    meta:
        description = "Extracted encrypted client config: hardcoded victim/licence UUID and cheat module labels"
        author = "malware analysis notes"
        date = "2026-11-26"
        severity = "medium"
        confidence = "high"
        scope = "extracted dev/krypton/Io/{a,b,c,d} files"
    strings:
        $uuid   = "382c032e-1746-4eee-8182-1a75967d31c2" ascii
        $hash   = "597cbf87e2a2841921dde26d98f53aa0" ascii
        $b64    = "MzgyYzAzMmUtMTc0Ni00ZWVlLTgxODItMWE3NTk2N2QzMWMy" ascii
        $mod1   = "Automatically aims at players for you" ascii
        $mod2   = "Automatically crystals fast for you" ascii
        $mod3   = "Automatically blows up respawn anchors for you" ascii
        $set1   = "Notification Duration" ascii
        $set2   = "Hotkeys Position" ascii
    condition:
        filesize < 200KB and
        ( $uuid or $b64 ) and
        ( $hash or 1 of ($mod*) or 1 of ($set*) )
}


rule CoconutRat_Decoded_Indicators
{
    meta:
        description = "Decoded Coconut Rat webhook/C2/bypass indicators in memory, deobfuscated output or analysis files"
        author = "malware analysis notes"
        date = "2026-11-26"
        severity = "high"
        confidence = "high"
        scope = "memory dump, deobfuscated source, or analysis artifacts"
        comment = "Will also match this repository's analysis files by design; exclude them in production scans."
    strings:
        $hook1  = "discord.com/api/webhooks/1567993661617213510" ascii wide nocase
        $hook2  = "BoHZun4w5cs9JuJkAvnjwCOQ5JVXTZR9UDJuynySbc8YLZeLlWIXKtTsdf7bBN2-yBVP" ascii wide
        $dcapi  = "discord.com/api/v9/users/@me" ascii wide nocase
        $ipify  = "api.ipify.org" ascii wide nocase
        $ipapi  = "ip-api.com/json/" ascii wide nocase
        $name1  = "Coconut Rat" ascii wide
        $name2  = "New Hit" ascii wide
        $name3  = "Coconut_Rat_" ascii wide
        $xorkey = "5A 21 21 9F 13 4C 8E 02" ascii wide nocase
        $seed   = "FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64" ascii wide nocase
        $brand  = "Krypton - Cracked by Xennt Squad" ascii wide
        $bypass = "api.kryptonclient.org" ascii wide nocase
        $uuid   = "382c032e-1746-4eee-8182-1a75967d31c2" ascii wide nocase
        $tag    = "Toasty Is Here" ascii wide
        $pkg    = "a.b804821ee8d998c32" ascii wide
    condition:
        4 of them
}


rule CoconutRat_Native_jvmtp_Runtime
{
    meta:
        description = "Sample-specific jvmtp 1.8 native runtime in e.dll / f.dll (encrypted VM, anti-debug, Krypton JNI exports)"
        author = "malware analysis notes"
        date = "2026-11-26"
        severity = "high"
        confidence = "high"
        scope = "PE DLL"
        comment = "Requires the sample-specific JNI export name; generic jvmtp section markers alone are not malware."
    strings:
        $sect1 = ".jvmtpbt" ascii
        $sect2 = ".jvmtpmf" ascii
        $magic = "1KAPTMVJ" ascii
        $exp1  = "jvmtp_seed" ascii
        $exp2  = "Java_a_b804821ee8d998c32_a_init" ascii
        $exp3  = "JNI_OnLoad" ascii
        $exp4  = "Java_dev_krypton_Ig_bindModuleMetadata" ascii
        $k1    = "dev/krypton/2E" ascii
        $k2    = "dev/krypton/5u" ascii
        $anti1 = "VBoxVBoxVBox" ascii
        $anti2 = "VMwareVMware" ascii
        $anti3 = "wine_get_version" ascii
        $anti4 = "CheckRemoteDebuggerPresent" ascii
    condition:
        uint16(0) == 0x5A4D and
        filesize > 50KB and
        $exp2 and
        ( 1 of ($sect*) or $magic ) and
        ( $exp1 or $exp4 or $exp3 ) and
        ( 1 of ($k*) or 1 of ($anti*) )
}


rule CoconutRat_Native_fdll_Bridge
{
    meta:
        description = "Sample-specific f.dll JNI trampoline that registers the hidden native method used by bindModuleMetadata"
        author = "malware analysis notes"
        date = "2026-11-26"
        severity = "medium"
        confidence = "high"
        scope = "PE DLL"
    strings:
        $exp  = "Java_dev_krypton_Ig_bindModuleMetadata" ascii
        $err  = "Cannot bind recovered module metadata" ascii
        $prep = "prepare" ascii
        $sig  = "([Ljava/lang/Object;)Z" ascii
        $exc  = "java/lang/IllegalStateException" ascii
    condition:
        uint16(0) == 0x5A4D and
        filesize < 500KB and
        $exp and $err and
        2 of ($prep, $sig, $exc)
}
