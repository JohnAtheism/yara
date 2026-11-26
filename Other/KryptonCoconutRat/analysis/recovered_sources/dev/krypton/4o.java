/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.28;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.4d;
import dev.krypton.4j;
import dev.krypton.4r;
import dev.krypton.5K;
import dev.krypton.5u;
import dev.krypton.6a;
import dev.krypton.6h;
import dev.krypton.6n;
import dev.krypton.7G;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4o
implements 4r {
    private static final 2l 9i;
    private static final 2l 1;
    private static final 2l 9o;
    private static final 2l 9;
    private static final 2l 7;
    private final 4j 0;
    private final 4d 6;
    private final List 8;
    private final 2l 2;
    private int 4;
    private boolean 5;
    private long 3;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String yyEXJzLsgl = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    4o(long l, 4j j, int n, 4d d2) {
        long l2 = (l << 32 | (long)n << 32 >>> 32) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20866))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20867));
        this.8 = new ArrayList();
        this.2 = new 2l(0, 0, 0, 0, l3);
        4o.c("\u00c9", (Object)this, (int)4o.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2278)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20868)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20869)), (long)l2);
        4o.c("\u00c9", (Object)this, (long)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20870)), (long)l2);
        this.0 = j;
        this.6 = d2;
    }

    @Override
    public void 4(Object[] objectArray) {
        float f;
        Object object;
        float f2;
        float f3;
        float f4;
        CallSite callSite;
        CallSite callSite2;
        0Z[] zArray;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        int n;
        long l14;
        long l15;
        long l16;
        long l17;
        int n2;
        long l18;
        6n n3;
        block23: {
            Object object2;
            block24: {
                4o o;
                long l19;
                long l20;
                block20: {
                    4o o2;
                    long l21;
                    block21: {
                        long l22;
                        block22: {
                            n3 = (6n)objectArray[0];
                            l18 = (Long)objectArray[4];
                            n2 = (Integer)objectArray[3];
                            long l23 = l18;
                            l17 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20871))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20872));
                            l22 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20873))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20874));
                            l16 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20875))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20876));
                            l15 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20877))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20878));
                            long l24 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20879))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20880));
                            long l25 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20881))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20882));
                            l14 = l25 >>> 16;
                            n = (int)(l25 << 48 >>> 48);
                            l13 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20883))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20884));
                            l12 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20885))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20886));
                            l11 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20887))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20888));
                            l10 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20889))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20890));
                            l9 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20891))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20892));
                            l8 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20893))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20894));
                            l7 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20895))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20896));
                            l6 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20897))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20898));
                            l5 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20899))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20900));
                            l20 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20901))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20902));
                            l4 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20903))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20904));
                            l3 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20905))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20906));
                            l19 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20907))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20908));
                            l2 = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20909))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20910));
                            l = (l23 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20911))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20912));
                            zArray = 7G.1();
                            try {
                                try {
                                    o = this;
                                    if (zArray != null) break block20;
                                    l21 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20913);
                                    if (l18 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20914))) break block21;
                                    if (4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)o, (long)l21, (long)l18), (long)l24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20915)), (long)l18) != false) break block22;
                                }
                                catch (2Q q) {
                                    throw 4o.a(q);
                                }
                                return;
                            }
                            catch (2Q q) {
                                throw 4o.a(q);
                            }
                        }
                        o2 = this;
                        l21 = l22;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l21;
                    4o.c("\u00aa", (Object)o2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20916)), (long)l18);
                    o = this;
                }
                try {
                    if (4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20917)), (long)l18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20918)), (long)l18) != false) {
                        return;
                    }
                }
                catch (2Q q) {
                    throw 4o.a(q);
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l20;
                callSite2 = 4o.c("w", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20919)), (long)l18);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l19;
                callSite = 4o.c("\u00aa", (Object)n3, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20920)), (long)l18);
                f4 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 244);
                f3 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 245);
                f2 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 246);
                Object object3 =  /* dynamic constant */ (Object)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 247);
                object =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 248);
                for (int i = 0; i < 4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20921)), (long)l18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20922)), (long)l18); ++i) {
                    28 var64_37 = (28)((Object)4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20923)), (long)l18), (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20924)), (long)l18));
                    f = (float)4o.c("w", (float)object3, (float)4o.c("\u00ba", (Object)var64_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20925)), (long)l18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20926)), (long)l18);
                    if (l18 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20927))) break block23;
                    object3 = f;
                    f = object;
                    object2 = 4o.c("\u00ba", (Object)var64_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20928)), (long)l18) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 249));
                    if (zArray == null) {
                        object = 4o.c("w", (float)f, (float)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20929)), (long)l18);
                        if (zArray == null) continue;
                    }
                    break block24;
                }
                f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 250);
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20930)) <= l18) break block23;
                object2 = f4 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 251)) + object3 + object + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 252));
            }
            f = (float)4o.c("w", (float)f, (float)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20931)), (long)l18);
        }
        float f5 = f;
        float f6 = f3 + (float)4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20932)), (long)l18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20933)), (long)l18) * f2 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 253));
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = l7;
        objectArray5[2] = Float.valueOf(f5);
        objectArray5[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 254));
        objectArray5[0] = 4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20934)), (long)l18);
        CallSite callSite3 = 4o.c("\u00aa", (Object)n3, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20935)), (long)l18);
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = l4;
        objectArray6[2] = Float.valueOf(f6);
        objectArray6[1] = Float.valueOf((float)n2 - f6 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 255)));
        objectArray6[0] = 4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20936)), (long)l18);
        CallSite callSite4 = 4o.c("\u00aa", (Object)n3, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20937)), (long)l18);
        Object[] objectArray7 = new Object[6];
        objectArray7[5] = Float.valueOf(f6);
        objectArray7[4] = Float.valueOf(f5);
        objectArray7[3] = Float.valueOf((float)callSite4);
        objectArray7[2] = Float.valueOf((float)callSite3);
        objectArray7[1] = 4o.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2279)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20938)) ^ l18));
        objectArray7[0] = l16;
        4o.c("\u00aa", (Object)n3, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20939)), (long)l18);
        int n4 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2280);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l3;
        Object[] objectArray9 = new Object[7];
        objectArray9[6] = 4o.c("\u00aa", (Object)n3, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20940)), (long)l18);
        objectArray9[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1891);
        objectArray9[4] = (double)(callSite4 + f6);
        objectArray9[3] = (double)(callSite3 + f5);
        objectArray9[2] = (double)callSite4;
        objectArray9[1] = (double)callSite3;
        objectArray9[0] = l10;
        4o.c("w", (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20941)), (long)l18);
        long l26 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20942)) ^ l18;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l13;
        objectArray10[0] = callSite;
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = (int)4o.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2281)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20945)) ^ l18));
        objectArray11[0] = l12;
        Object[] objectArray12 = new Object[8];
        objectArray12[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1892);
        objectArray12[6] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 259)));
        objectArray12[5] = (int)((short)n);
        objectArray12[4] = (double)(callSite3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 258)));
        objectArray12[3] = (double)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 257)));
        objectArray12[2] = l14;
        objectArray12[1] = (double)(callSite3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 256)));
        objectArray12[0] = 4o.c("\u00aa", (Object)4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20943)), (long)l18), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20944)), (long)l18), (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20946)), (long)l18);
        4o.c("w", (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20947)), (long)l18);
        Object[] objectArray13 = new Object[6];
        objectArray13[5] = callSite;
        objectArray13[4] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 262));
        objectArray13[3] = Float.valueOf((float)(callSite4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 261))));
        objectArray13[2] = Float.valueOf((float)(callSite3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 260))));
        objectArray13[1] = l11;
        objectArray13[0] = 4o.a("h", (int)n4, (long)l26);
        4o.c("w", (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20948)), (long)l18);
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l8;
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l6;
        Object[] objectArray16 = new Object[5];
        objectArray16[4] = 4o.c("\u00aa", (Object)n3, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20951)), (long)l18);
        objectArray16[3] = (double)callSite4 + ((double)f3 - 4o.c("\u00aa", (Object)callSite2, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20950)), (long)l18)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1893));
        objectArray16[2] = (double)(callSite3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 263)));
        objectArray16[1] = 4o.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2282)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20949)) ^ l18));
        objectArray16[0] = l15;
        4o.c("\u00aa", (Object)callSite2, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20952)), (long)l18);
        Object[] objectArray17 = new Object[6];
        objectArray17[5] = 4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20953)), (long)l18);
        objectArray17[4] = (double)(callSite4 + f3 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 264)));
        objectArray17[3] = (double)(callSite3 + f5 - f4);
        objectArray17[2] = l9;
        objectArray17[1] = (double)(callSite4 + f3);
        objectArray17[0] = (double)(callSite3 + f4);
        4o.c("w", (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20954)), (long)l18);
        for (int i = 0; i < 4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20955)), (long)l18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20956)), (long)l18); ++i) {
            CallSite callSite5;
            CallSite callSite6;
            double d2;
            double d3;
            CallSite callSite7;
            CallSite callSite8;
            reference var69_43;
            28 var68_42;
            block26: {
                block25: {
                    CallSite callSite9;
                    var68_42 = (28)((Object)4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20957)), (long)l18), (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20958)), (long)l18));
                    var69_43 = callSite4 + f3 + (float)i * f2;
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l8;
                    double d4 = (double)var69_43 + ((double)f2 - 4o.c("\u00aa", (Object)callSite2, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20959)), (long)l18)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1894));
                    try {
                        Object[] objectArray19 = new Object[1];
                        objectArray19[0] = l5;
                        callSite9 = 4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)var68_42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20960)), (long)l18), (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20961)), (long)l18) != false ? callSite : 4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20962)), (long)l18);
                    }
                    catch (2Q q) {
                        throw 4o.a(q);
                    }
                    try {
                        Object[] objectArray20 = new Object[8];
                        objectArray20[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1895);
                        objectArray20[6] = (double)(var69_43 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 267)));
                        objectArray20[5] = (int)((short)n);
                        objectArray20[4] = (double)(callSite3 + f4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 266)));
                        objectArray20[3] = (double)(var69_43 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 265)));
                        objectArray20[2] = l14;
                        objectArray20[1] = (double)(callSite3 + f4);
                        objectArray20[0] = callSite9;
                        4o.c("w", (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20963)), (long)l18);
                        callSite8 = callSite2;
                        callSite7 = 4o.c("\u00ba", (Object)var68_42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20964)), (long)l18);
                        d3 = (double)(callSite3 + f4 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 268)));
                        d2 = d4;
                        Object[] objectArray21 = new Object[1];
                        objectArray21[0] = l5;
                        if (4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)var68_42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20965)), (long)l18), (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20966)), (long)l18) == false) break block25;
                        Object[] objectArray22 = new Object[1];
                        objectArray22[0] = l6;
                        callSite6 = 4o.c("\u00aa", (Object)n3, (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20967)), (long)l18);
                        break block26;
                    }
                    catch (2Q q) {
                        throw 4o.a(q);
                    }
                }
                callSite6 = 4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20968)), (long)l18);
            }
            CallSite callSite10 = callSite6;
            double d5 = d2;
            double d6 = d3;
            CallSite callSite11 = callSite7;
            Object[] objectArray23 = new Object[5];
            objectArray23[4] = callSite10;
            objectArray23[3] = d5;
            objectArray23[2] = d6;
            objectArray23[1] = callSite11;
            objectArray23[0] = l15;
            4o.c("\u00aa", (Object)callSite8, (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20969)), (long)l18);
            reference var72_45 = callSite3 + f5 - f4 - object;
            try {
                Object[] objectArray24 = new Object[1];
                objectArray24[0] = l5;
                callSite5 = 4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)var68_42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20970)), (long)l18), (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20971)), (long)l18) != false ? 4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20972)), (long)l18) : 4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20973)), (long)l18);
            }
            catch (2Q q) {
                throw 4o.a(q);
            }
            Object[] objectArray25 = new Object[8];
            objectArray25[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1896);
            objectArray25[6] = (double)(var69_43 + f2 - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 270)));
            objectArray25[5] = (int)((short)n);
            objectArray25[4] = (double)(var72_45 + object);
            objectArray25[3] = (double)(var69_43 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 269)));
            objectArray25[2] = l14;
            objectArray25[1] = (double)var72_45;
            objectArray25[0] = callSite5;
            4o.c("w", (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20974)), (long)l18);
            Object[] objectArray26 = new Object[3];
            objectArray26[2] = l;
            objectArray26[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1897);
            objectArray26[0] = false;
            Object[] objectArray27 = new Object[1];
            objectArray27[0] = l17;
            Object[] objectArray28 = new Object[7];
            objectArray28[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1899);
            objectArray28[5] = l2;
            objectArray28[4] = false;
            objectArray28[3] = 4o.c("\u00aa", (Object)n3, (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20978)), (long)l18);
            objectArray28[2] = (double)var69_43 + ((double)f2 - 4o.c("\u00aa", (Object)callSite2, (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20977)), (long)l18)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1898));
            objectArray28[1] = (double)(var72_45 + (object - 4o.c("\u00ba", (Object)var68_42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20976)), (long)l18)) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4o.class, 271)));
            objectArray28[0] = 4o.c("\u00ba", (Object)var68_42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20975)), (long)l18);
            4o.c("\u00aa", (Object)callSite2, (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20979)), (long)l18);
            if (zArray == null) continue;
        }
    }

    private void 9(Object[] objectArray) {
        5u u;
        Object object;
        0Z[] zArray;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        int n;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        block36: {
            4o o;
            Object object2;
            block38: {
                block51: {
                    4o o2;
                    long l9;
                    block39: {
                        reference var29_18;
                        reference var27_15;
                        block37: {
                            CallSite callSite2;
                            block35: {
                                l8 = (Long)objectArray[0];
                                long l10 = l8 = a ^ l8;
                                long l11 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20980))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20981));
                                l7 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20982))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20983));
                                l6 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20984))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20985));
                                l5 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20986))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20987));
                                long l12 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20988))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20989));
                                l4 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20990))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20991));
                                long l13 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20992))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20993));
                                long l14 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20994))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20995));
                                n = (int)(l14 >>> 32);
                                l3 = l14 << 32 >>> 32;
                                l2 = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20996))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20997));
                                l = (l10 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20998))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 20999));
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l11;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l13;
                                callSite = 4o.c("\u00aa", (Object)4o.c("\u00aa", (Object)4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21000)), (long)l8), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21001)), (long)l8), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21002)), (long)l8);
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l12;
                                var27_15 = 4o.c("w", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21003)), (long)l8);
                                zArray = 7G.1();
                                CallSite callSite3 = 4o.c("\u00aa", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21004)), (long)l8);
                                for (object = 0; object < 4o.c("\u00aa", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21005)), (long)l8); ++object) {
                                    u = (5u)((Object)4o.c("\u00aa", (Object)callSite, (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21006)), (long)l8));
                                    object2 = 4o.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2283)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21007)) ^ l8));
                                    callSite2 = var29_18;
                                    if (l8 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21008)) && zArray == null) {
                                        var29_18 = object2 * callSite2 + System.identityHashCode(u);
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = l3;
                                        objectArray5[0] = n;
                                        var29_18 = 4o.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2284)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21009)) ^ l8)) * var29_18 + 4o.c("\u00aa", (Object)u, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21010)), (long)l8);
                                        if (zArray == null) continue;
                                    }
                                    break block35;
                                }
                                if (l8 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21011))) {
                                    try {
                                        object2 = var29_18;
                                        if (zArray != null) break block36;
                                        callSite2 = 4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21012)), (long)l8);
                                    }
                                    catch (2Q q) {
                                        throw 4o.a(q);
                                    }
                                }
                                break block51;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (object2 != callSite2) break block37;
                                                reference cfr_temp_0 = var27_15 - 4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21013)), (long)l8);
                                                object2 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                                if (zArray != null) break block36;
                                            }
                                            catch (2Q q) {
                                                throw 4o.a(q);
                                            }
                                            if (object2 != false) break block37;
                                        }
                                        catch (2Q q) {
                                            throw 4o.a(q);
                                        }
                                        o = this;
                                        if (zArray != null) break block38;
                                    }
                                    catch (2Q q) {
                                        throw 4o.a(q);
                                    }
                                    l9 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21014);
                                    if (l8 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21015))) break block39;
                                    if (4o.c("\u00ba", (Object)o, (long)l9, (long)l8) != false) break block37;
                                }
                                catch (2Q q) {
                                    throw 4o.a(q);
                                }
                                return;
                            }
                            catch (2Q q) {
                                throw 4o.a(q);
                            }
                        }
                        4o.c("\u00c9", (Object)this, (int)var29_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21016)), (long)l8);
                        4o.c("\u00c9", (Object)this, (long)var27_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21017)), (long)l8);
                        o2 = this;
                        l9 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21018);
                    }
                    4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)o2, (long)l9, (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21019)), (long)l8);
                }
                o = this;
            }
            4o.c("\u00c9", (Object)o, (boolean)4o.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2285)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21020)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21021)), (long)l8);
            object = false;
            object2 = object;
        }
        while (object < 4o.c("\u00aa", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21022)), (long)l8)) {
            0Z[] zArray2;
            block40: {
                block41: {
                    block42: {
                        CallSite callSite4;
                        CallSite callSite5;
                        block48: {
                            CallSite callSite6;
                            block49: {
                                block50: {
                                    CallSite callSite7;
                                    block46: {
                                        Object[] objectArray6;
                                        5u u2;
                                        block43: {
                                            block44: {
                                                block45: {
                                                    u = (5u)((Object)4o.c("\u00aa", (Object)callSite, (int)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21023)), (long)l8));
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    zArray2 = zArray;
                                                                    if (l8 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21024))) break block40;
                                                                    if (zArray2 != null) break block41;
                                                                    Object[] objectArray7 = new Object[2];
                                                                    objectArray7[1] = l3;
                                                                    objectArray7[0] = n;
                                                                    if (4o.c("\u00aa", (Object)u, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21025)), (long)l8) == -1) break block42;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 4o.a(q);
                                                                }
                                                                u2 = u;
                                                                objectArray6 = zArray;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21026)) <= l8) break block43;
                                                                if (objectArray6 == null) {
                                                                }
                                                                break block44;
                                                            }
                                                            catch (2Q q) {
                                                                throw 4o.a(q);
                                                            }
                                                            Object[] objectArray8 = new Object[2];
                                                            objectArray8[1] = u2;
                                                            objectArray8[0] = l6;
                                                            if (4o.c("w", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21027)), (long)l8) == false) break block45;
                                                            break block42;
                                                        }
                                                        catch (2Q q) {
                                                            throw 4o.a(q);
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 4o.a(q);
                                                    }
                                                }
                                                u2 = u;
                                            }
                                            Object[] objectArray6 = new Object[1];
                                            objectArray6 = objectArray6;
                                            objectArray9[0] = l2;
                                        }
                                        callSite5 = 4o.c("\u00aa", (Object)u2, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21028)), (long)l8);
                                        try {
                                            try {
                                                block47: {
                                                    try {
                                                        try {
                                                            callSite7 = callSite5;
                                                            if (l8 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21029)) || zArray != null) break block46;
                                                            if (4o.c("\u00aa", (Object)callSite7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21030)), (long)l8) == false) break block47;
                                                        }
                                                        catch (2Q q) {
                                                            throw 4o.a(q);
                                                        }
                                                        4o.c("\u00c9", (Object)this, (boolean)4o.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2286)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21031)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21032)), (long)l8);
                                                        if (zArray == null) break block42;
                                                    }
                                                    catch (2Q q) {
                                                        throw 4o.a(q);
                                                    }
                                                }
                                                callSite4 = callSite5;
                                                if (zArray != null) break block48;
                                            }
                                            catch (2Q q) {
                                                throw 4o.a(q);
                                            }
                                            callSite7 = 4o.c("\u00aa", (Object)callSite4, (Object)4o.c("l", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21033)), (long)l8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21034)), (long)l8);
                                        }
                                        catch (2Q q) {
                                            throw 4o.a(q);
                                        }
                                    }
                                    try {
                                        callSite6 = 4o.c("\u00aa", (Object)callSite7, (Object)4o.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2287)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21035)) ^ l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21036)), (long)l8);
                                        if (l8 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21037))) break block49;
                                        if (callSite6 == false) break block50;
                                        break block42;
                                    }
                                    catch (2Q q) {
                                        throw 4o.a(q);
                                    }
                                }
                                Object[] objectArray10 = new Object[2];
                                objectArray10[1] = l3;
                                objectArray10[0] = n;
                                callSite6 = 4o.c("\u00aa", (Object)u, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21038)), (long)l8);
                            }
                            Object[] objectArray11 = new Object[2];
                            objectArray11[1] = l4;
                            objectArray11[0] = (int)callSite6;
                            callSite4 = 4o.c("w", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21039)), (long)l8);
                        }
                        CallSite callSite8 = callSite4;
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = l7;
                        Object[] objectArray13 = new Object[2];
                        objectArray13[1] = callSite5;
                        objectArray13[0] = l;
                        Object[] objectArray14 = new Object[1];
                        objectArray14[0] = l7;
                        Object[] objectArray15 = new Object[2];
                        objectArray15[1] = callSite8;
                        objectArray15[0] = l;
                        Object[] objectArray16 = new Object[1];
                        objectArray16[0] = l7;
                        Object[] objectArray17 = new Object[4];
                        objectArray17[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4o.class, 1900);
                        objectArray17[2] = false;
                        objectArray17[1] = l5;
                        objectArray17[0] = callSite8;
                        4o.c("\u00aa", (Object)4o.c("\u00ba", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21040)), (long)l8), (Object)new 28(u, (String)((Object)callSite5), (String)((Object)callSite8), (float)4o.c("\u00aa", (Object)4o.c("w", (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21041)), (long)l8), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21042)), (long)l8), (float)4o.c("\u00aa", (Object)4o.c("w", (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21043)), (long)l8), (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21044)), (long)l8), (float)4o.c("\u00aa", (Object)4o.c("w", (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21045)), (long)l8), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21046)), (long)l8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21047)), (long)l8);
                    }
                    ++object;
                }
                zArray2 = zArray;
            }
            if (zArray2 == null) continue;
        }
    }

    private static boolean 9(Object[] objectArray) {
        boolean bl;
        block14: {
            block16: {
                block15: {
                    5u u = (5u)objectArray[1];
                    long l = (Long)objectArray[0];
                    l = a ^ l;
                    0Z[] zArray = 7G.1();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = u instanceof 6n;
                                                if (zArray != null) break block14;
                                                if (bl) break block15;
                                            }
                                            catch (2Q q) {
                                                throw 4o.a(q);
                                            }
                                            bl = u instanceof 6a;
                                            if (zArray != null) break block14;
                                        }
                                        catch (2Q q) {
                                            throw 4o.a(q);
                                        }
                                        if (bl) break block15;
                                    }
                                    catch (2Q q) {
                                        throw 4o.a(q);
                                    }
                                    bl = u instanceof 6h;
                                    if (zArray != null) break block14;
                                }
                                catch (2Q q) {
                                    throw 4o.a(q);
                                }
                                if (bl) break block15;
                            }
                            catch (2Q q) {
                                throw 4o.a(q);
                            }
                            bl = u instanceof 5K;
                            if (zArray != null) break block14;
                        }
                        catch (2Q q) {
                            throw 4o.a(q);
                        }
                        if (!bl) break block16;
                    }
                    catch (2Q q) {
                        throw 4o.a(q);
                    }
                }
                bl = true;
                break block14;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    private static String 4(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 8[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            4o.a = dev.krypton.d.a(7577863284179975433L, -6935494364945503446L, MethodHandles.lookup().lookupClass()).a(121763387078530L);
                            var25 = 4o.a ^ 73928109335247L;
                            var27_1 = (var25 ^ 45302042800391746L) & -334608361571747331L;
                            4o.i = new Object[123];
                            4o.j = new String[123];
                            4o.a();
                            4o.d = new HashMap<K, V>(13);
                            var16_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var25 >>> 56);
                            for (var17_3 = 1; var17_3 < 8; ++var17_3) {
                                v2 = v2;
                                v2[var17_3] = (byte)(var25 << var17_3 * 8 >>> 56);
                            }
                            var16_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var23_4 = new String[28];
                            var21_5 = 0;
                            var20_6 = " \u00d0\u00de\u009cIY\u00a77BMjk\u00ff\u008a_\u00fb\u0010*\u00e1\u008a\u00c8\u0013M\u00fbZ)R\u000eB{=\u00924\u0010\u00ce\u008b\u00af\u00a4\u00d7Ll\u00bd\"P^V\u008fJ,\u00e9\u0010\u009aE\u0088\u0097+\u00d4\u00fe\u00f9\u0018\r \u0091\u00ff\u00e6\u009e\u00fd\u0010\u00c49I\u0082\u009d\u00a75\u0001\u00fb] LI1\u00bb\u00f8\u0010\u009f\u008e\u008a/\u001d\u00cd\u00fdW\u00dc\u00a66\u00c0V\u00b5\u0090\u00dd\u0010)\u00c9\u00d2\",\u0090u\u00c3&R\u00e3\u00c2J\u00f4;/\u0010\u0090jbB\u00f7\u00a1\u008f\u00b5\u000b\u00a4\u00c9\u001e\u00bb\u0096\u00a7\u00f3\u0010\u00d8B\u00888\u00e0m\u00ee\u000f\u00c5\u001cg7\u00be\n\u00e1\u009d\u0010Z\u0016\u00c0\u00af'g\u00bd\u00fah\u00a9\u00d7\u00a6\u0011\u00a5\u00fc\u00aa\u0010a\u00ac\n\t\u000fI\u008f\u00e8\u0084\u0015\u00997{\f;\u00f3\u0010\te\u00be\u008f;U\u0092vN6\u00a6Z\u00b7d\u008a\u00a0\u0010\u00a0\u00b5t\rs\u000f}-G\u00ff\u00a4\u00e1\u0014\u00a0\u00d5x \u00bcr\u00f3\u00c3\tu\u0006j\u00fd\u00ec(\u00d0\u008c.P\u00c0gu\u00ef\u0098u\u0090W\u00828!\u00cfC#\u00afM\u0000\u0010B\u00ac5\u00ed*\u008cI\u00bb_\"\u001c\u009bc\u00ae:8\u0010\u0097\u001f\u00ad\u0012\u001a\u00cb\u00feIw\u001f\u0096k\u0083(\u00fc\u00b6\u0010\u00d7h[c\u00f9\u00cd\u00e9zQ\u00ce(Cg\u00b5n} \u0006\u0019\u00f5\u0093\u00f9\u00fb\u0019Wh\u00a6\u008d\u00a29\u0098\u00e5\u00fd\u0015h\u001aM\t\u00d91\u00abs4\u00c7\u0093\u0085\u00c6\u000f\u0002\u0010\u00c8\u009b8\u00df\u008191\u0083\fB\u0086a\u00c1\u00a7\u0005 \u0010\u00f5c\u000fg=\u00f5n\u00f6\u0082\u0016\u00ffT\u00d9\u00fd\u0090\u0016\u0010\u00fd\u00b5U8\u00de}\u0091\u00bf\u008d\u00a4\u00bc\u0081\u001f\u00a8=a\u0010\u0095\u0093\u00c1\u00a0\u008a\u008b\u0005`\u00a4>\u00fc\u009ey\u00d82\u00be\u0010%\u00cb4\u00dc\u00bcR\u00ac\u00af\u0084Ve>\u00bd<W\u0000\u0010eL\u00c7\u00b5\u00c1r\u008d\u00fc*\u009d\u00d0\u00c4\u0018)bG\u0010\u0080\u0000)o6\u00d0\u0099j\u00d4\u00fedi\u00a8f\u0004S\u0010\u0082\u0087x\b\u00da\n\u00d6\u00e0,L\u0005Hd\u00f1\u00bcd";
                            var22_7 = " \u00d0\u00de\u009cIY\u00a77BMjk\u00ff\u008a_\u00fb\u0010*\u00e1\u008a\u00c8\u0013M\u00fbZ)R\u000eB{=\u00924\u0010\u00ce\u008b\u00af\u00a4\u00d7Ll\u00bd\"P^V\u008fJ,\u00e9\u0010\u009aE\u0088\u0097+\u00d4\u00fe\u00f9\u0018\r \u0091\u00ff\u00e6\u009e\u00fd\u0010\u00c49I\u0082\u009d\u00a75\u0001\u00fb] LI1\u00bb\u00f8\u0010\u009f\u008e\u008a/\u001d\u00cd\u00fdW\u00dc\u00a66\u00c0V\u00b5\u0090\u00dd\u0010)\u00c9\u00d2\",\u0090u\u00c3&R\u00e3\u00c2J\u00f4;/\u0010\u0090jbB\u00f7\u00a1\u008f\u00b5\u000b\u00a4\u00c9\u001e\u00bb\u0096\u00a7\u00f3\u0010\u00d8B\u00888\u00e0m\u00ee\u000f\u00c5\u001cg7\u00be\n\u00e1\u009d\u0010Z\u0016\u00c0\u00af'g\u00bd\u00fah\u00a9\u00d7\u00a6\u0011\u00a5\u00fc\u00aa\u0010a\u00ac\n\t\u000fI\u008f\u00e8\u0084\u0015\u00997{\f;\u00f3\u0010\te\u00be\u008f;U\u0092vN6\u00a6Z\u00b7d\u008a\u00a0\u0010\u00a0\u00b5t\rs\u000f}-G\u00ff\u00a4\u00e1\u0014\u00a0\u00d5x \u00bcr\u00f3\u00c3\tu\u0006j\u00fd\u00ec(\u00d0\u008c.P\u00c0gu\u00ef\u0098u\u0090W\u00828!\u00cfC#\u00afM\u0000\u0010B\u00ac5\u00ed*\u008cI\u00bb_\"\u001c\u009bc\u00ae:8\u0010\u0097\u001f\u00ad\u0012\u001a\u00cb\u00feIw\u001f\u0096k\u0083(\u00fc\u00b6\u0010\u00d7h[c\u00f9\u00cd\u00e9zQ\u00ce(Cg\u00b5n} \u0006\u0019\u00f5\u0093\u00f9\u00fb\u0019Wh\u00a6\u008d\u00a29\u0098\u00e5\u00fd\u0015h\u001aM\t\u00d91\u00abs4\u00c7\u0093\u0085\u00c6\u000f\u0002\u0010\u00c8\u009b8\u00df\u008191\u0083\fB\u0086a\u00c1\u00a7\u0005 \u0010\u00f5c\u000fg=\u00f5n\u00f6\u0082\u0016\u00ffT\u00d9\u00fd\u0090\u0016\u0010\u00fd\u00b5U8\u00de}\u0091\u00bf\u008d\u00a4\u00bc\u0081\u001f\u00a8=a\u0010\u0095\u0093\u00c1\u00a0\u008a\u008b\u0005`\u00a4>\u00fc\u009ey\u00d82\u00be\u0010%\u00cb4\u00dc\u00bcR\u00ac\u00af\u0084Ve>\u00bd<W\u0000\u0010eL\u00c7\u00b5\u00c1r\u008d\u00fc*\u009d\u00d0\u00c4\u0018)bG\u0010\u0080\u0000)o6\u00d0\u0099j\u00d4\u00fedi\u00a8f\u0004S\u0010\u0082\u0087x\b\u00da\n\u00d6\u00e0,L\u0005Hd\u00f1\u00bcd".length();
                            var19_8 = 16;
                            var18_9 = -1;
lbl25:
                            // 2 sources

                            while (true) {
                                v3 = ++var18_9;
                                v4 = var20_6.substring(v3, v3 + var19_8);
                                v5 = -1;
                                break block20;
                                break;
                            }
lbl30:
                            // 1 sources

                            while (true) {
                                var23_4[var21_5++] = 4o.a(var24_10).intern();
                                if ((var18_9 += var19_8) < var22_7) {
                                    var19_8 = var20_6.charAt(var18_9);
                                    ** continue;
                                }
                                var20_6 = "m\u00df\u0087t\u0011\u00b7\u00c9\u00cdt\u0090\u0099\u00a6V7&\u00ef\u0010\u009b\u00a8\u0006\u0003\r`\u00ab.\u0090h\u0011\u0097\u0095h6V";
                                var22_7 = "m\u00df\u0087t\u0011\u00b7\u00c9\u00cdt\u0090\u0099\u00a6V7&\u00ef\u0010\u009b\u00a8\u0006\u0003\r`\u00ab.\u0090h\u0011\u0097\u0095h6V".length();
                                var19_8 = 16;
                                var18_9 = -1;
lbl39:
                                // 2 sources

                                while (true) {
                                    v6 = ++var18_9;
                                    v4 = var20_6.substring(v6, v6 + var19_8);
                                    v5 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl44:
                            // 1 sources

                            while (true) {
                                var23_4[var21_5++] = 4o.a(var24_10).intern();
                                if ((var18_9 += var19_8) < var22_7) {
                                    var19_8 = var20_6.charAt(var18_9);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_10 = var16_2.doFinal(v4.getBytes("ISO-8859-1"));
                        switch (v5) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl56:
                            // 1 sources

                            ** continue;
                        }
                    }
                    4o.b = var23_4;
                    4o.c = new String[28];
                    4o.g = new HashMap<K, V>(13);
                    var5_11 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var25 >>> 56);
                    for (var6_12 = 1; var6_12 < 8; ++var6_12) {
                        v9 = v9;
                        v9[var6_12] = (byte)(var25 << var6_12 * 8 >>> 56);
                    }
                    var5_11.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_13 = new long[20];
                    var8_14 = 0;
                    var9_15 = "7\u00f6\u00a9\u0098\u00a1\u00ac\f7\u00ea\u00f17\u00e4\u00fa\u00af\u0092'\u0096\u00dd\u00ccZ\u00c2\u00d3|!\u00a9\u00cc`\u00a1\u0005\u00b3\u0088\u00c8\u0084rq\u00c0u\u00deL\u0014{vX47\u00b8\u00efo\u0011s\u0005z\u0080K-\u0013&\u0091h\ru\u00ac\u00c0y\u00fdA\u00c1;Ui\u00e5\u0084\u00b7\u00cd\u009aI\u00a4\u00bf\u00b2\u0094\u0004\u00f6\u001b\u0018f}\u00ba\u009b\u00ae\u00b6\u008e\u00ad\u009f\u00e4\tw\u00c7\u00efr\u00f7\u00d8,\u00dc\u00ba\u00fd\u00ba1\u00f4\u0002X\u00a8Spg\u00ed\u00d5j\u0011YdJ\u00dc\u0001u\u008a\u0086\u00e53\u00cdi\u00c2\u0095\u0017\r\u00b6\u0094\u00c1\u00e9\u00cd?i\u00c1\u00e7\u0090";
                    var10_16 = "7\u00f6\u00a9\u0098\u00a1\u00ac\f7\u00ea\u00f17\u00e4\u00fa\u00af\u0092'\u0096\u00dd\u00ccZ\u00c2\u00d3|!\u00a9\u00cc`\u00a1\u0005\u00b3\u0088\u00c8\u0084rq\u00c0u\u00deL\u0014{vX47\u00b8\u00efo\u0011s\u0005z\u0080K-\u0013&\u0091h\ru\u00ac\u00c0y\u00fdA\u00c1;Ui\u00e5\u0084\u00b7\u00cd\u009aI\u00a4\u00bf\u00b2\u0094\u0004\u00f6\u001b\u0018f}\u00ba\u009b\u00ae\u00b6\u008e\u00ad\u009f\u00e4\tw\u00c7\u00efr\u00f7\u00d8,\u00dc\u00ba\u00fd\u00ba1\u00f4\u0002X\u00a8Spg\u00ed\u00d5j\u0011YdJ\u00dc\u0001u\u008a\u0086\u00e53\u00cdi\u00c2\u0095\u0017\r\u00b6\u0094\u00c1\u00e9\u00cd?i\u00c1\u00e7\u0090".length();
                    var7_17 = 0;
                    while (true) {
                        var12_18 = var9_15.substring(var7_17, var7_17 += 8).getBytes("ISO-8859-1");
                        v10 = var11_13;
                        v11 = var8_14++;
                        v12 = ((long)var12_18[0] & 255L) << 56 | ((long)var12_18[1] & 255L) << 48 | ((long)var12_18[2] & 255L) << 40 | ((long)var12_18[3] & 255L) << 32 | ((long)var12_18[4] & 255L) << 24 | ((long)var12_18[5] & 255L) << 16 | ((long)var12_18[6] & 255L) << 8 | (long)var12_18[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl83:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_17 < var10_16) ** continue;
                        var9_15 = "\u00c0\u00da\u00b7\u00e1\u0010\u0011\u00cd\u008er(HzM\u0012Xh";
                        var10_16 = "\u00c0\u00da\u00b7\u00e1\u0010\u0011\u00cd\u008er(HzM\u0012Xh".length();
                        var7_17 = 0;
                        while (true) {
                            var12_18 = var9_15.substring(var7_17, var7_17 += 8).getBytes("ISO-8859-1");
                            v10 = var11_13;
                            v11 = var8_14++;
                            v12 = ((long)var12_18[0] & 255L) << 56 | ((long)var12_18[1] & 255L) << 48 | ((long)var12_18[2] & 255L) << 40 | ((long)var12_18[3] & 255L) << 32 | ((long)var12_18[4] & 255L) << 24 | ((long)var12_18[5] & 255L) << 16 | ((long)var12_18[6] & 255L) << 8 | (long)var12_18[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl96:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_17 < var10_16) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_19 = v12;
                var15_20 = var5_11.doFinal(new byte[]{(byte)(var13_19 >>> 56), (byte)(var13_19 >>> 48), (byte)(var13_19 >>> 40), (byte)(var13_19 >>> 32), (byte)(var13_19 >>> 24), (byte)(var13_19 >>> 16), (byte)(var13_19 >>> 8), (byte)var13_19});
                v14 = ((long)var15_20[0] & 255L) << 56 | ((long)var15_20[1] & 255L) << 48 | ((long)var15_20[2] & 255L) << 40 | ((long)var15_20[3] & 255L) << 32 | ((long)var15_20[4] & 255L) << 24 | ((long)var15_20[5] & 255L) << 16 | ((long)var15_20[6] & 255L) << 8 | (long)var15_20[7] & 255L;
                switch (v13) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl109:
                    // 1 sources

                    ** continue;
                }
            }
            4o.e = var11_13;
            4o.f = new Integer[20];
            var0_21 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_22 = 1; var1_22 < 8; ++var1_22) {
                v17 = v17;
                v17[var1_22] = (byte)(var25 << var1_22 * 8 >>> 56);
            }
            break block24;
lbl123:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_21.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_23 = 5340109715050406156L;
        var4_24 = var0_21.doFinal(new byte[]{(byte)(var2_23 >>> 56), (byte)(var2_23 >>> 48), (byte)(var2_23 >>> 40), (byte)(var2_23 >>> 32), (byte)(var2_23 >>> 24), (byte)(var2_23 >>> 16), (byte)(var2_23 >>> 8), (byte)var2_23});
        ** while (true)
        4o.h = ((long)var4_24[0] & 255L) << 56 | ((long)var4_24[1] & 255L) << 48 | ((long)var4_24[2] & 255L) << 40 | ((long)var4_24[3] & 255L) << 32 | ((long)var4_24[4] & 255L) << 24 | ((long)var4_24[5] & 255L) << 16 | ((long)var4_24[6] & 255L) << 8 | (long)var4_24[7] & 255L;
        4o.9i = new 2l((int)4o.b("v", (int)2, (long)(4765397796437059224L ^ var25)), (int)4o.b("v", (int)1031, (long)(8084401845428413081L ^ var25)), (int)4o.b("v", (int)13686, (long)(6922204973181883362L ^ var25)), (int)4o.b("v", (int)25607, (long)(6610663056821584532L ^ var25)), var27_1);
        4o.1 = new 2l((int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)5744, (long)(9118688997856768229L ^ var25)), var27_1);
        4o.9o = new 2l((int)4o.b("v", (int)10679, (long)(6444999584988942122L ^ var25)), (int)4o.b("v", (int)6919, (long)(1333723952069180804L ^ var25)), (int)4o.b("v", (int)10336, (long)(4624427303406718716L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), var27_1);
        4o.9 = new 2l((int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)16153, (long)(5191185746141469062L ^ var25)), var27_1);
        4o.7 = new 2l((int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)28753, (long)(3877913336694150857L ^ var25)), (int)4o.b("v", (int)6617, (long)(8893197278606425928L ^ var25)), var27_1);
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2315)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21089))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2316));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12046)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12047)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12048), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12049));
            4o.c[n2] = 4o.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 4o.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12050)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12051)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12052)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21090))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2317));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12053)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12054)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12055), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2318))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2319))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2320))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4o.class, 2321));
            4o.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 4o.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12056)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12057)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12058)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 30;
            case 2 -> 22;
            case 3 -> 8;
            case 4 -> 16;
            case 5 -> 40;
            case 6 -> 11;
            case 7 -> 41;
            case 8 -> 47;
            case 9 -> 36;
            case 10 -> 52;
            case 11 -> 57;
            case 12 -> 15;
            case 13 -> 56;
            case 14 -> 7;
            case 15 -> 24;
            case 16 -> 27;
            case 17 -> 6;
            case 18 -> 28;
            case 19 -> 29;
            case 20 -> 58;
            case 21 -> 43;
            case 22 -> 44;
            case 23 -> 59;
            case 24 -> 9;
            case 25 -> 42;
            case 26 -> 20;
            case 27 -> 2;
            case 28 -> 35;
            case 29 -> 21;
            case 30 -> 37;
            case 31 -> 17;
            case 32 -> 46;
            case 33 -> 33;
            case 34 -> 23;
            case 35 -> 26;
            case 36 -> 38;
            case 37 -> 1;
            case 38 -> 19;
            case 39 -> 53;
            case 40 -> 50;
            case 41 -> 0;
            case 42 -> 45;
            case 43 -> 55;
            case 44 -> 5;
            case 45 -> 12;
            case 46 -> 18;
            case 47 -> 62;
            case 48 -> 51;
            case 49 -> 63;
            case 50 -> 31;
            case 51 -> 48;
            case 52 -> 10;
            case 53 -> 49;
            case 54 -> 54;
            case 55 -> 25;
            case 56 -> 32;
            case 57 -> 4;
            case 58 -> 3;
            case 59 -> 34;
            case 60 -> 14;
            case 61 -> 39;
            case 62 -> 13;
            default -> 60;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        4o.j[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12059);
        objectArray[1] = Float.TYPE;
        4o.j[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12060);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12061);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12062);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12063);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12064);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12065);
        objectArray[7] = Void.TYPE;
        4o.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12066);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12067);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12068);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12069);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12070);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12071);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12072);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12073);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12074);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12075);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12076);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12077);
        objectArray[19] = Double.TYPE;
        4o.j[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12078);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12079);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12080);
        objectArray[22] = Integer.TYPE;
        4o.j[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12081);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12082);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12083);
        objectArray[25] = Boolean.TYPE;
        4o.j[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12084);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12085);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12086);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12087);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12088);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12089);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12090);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12091);
        objectArray[33] = Long.TYPE;
        4o.j[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12092);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12093);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12094);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12095);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12096);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12097);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12098);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12099);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12100);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12101);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12102);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12103);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12104);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12105);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12106);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12107);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12108);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12109);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12110);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12111);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12112);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12113);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12114);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12115);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12116);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12117);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12118);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12119);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12120);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12121);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12122);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12123);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12124);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12125);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12126);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12127);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12128);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12129);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12130);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12131);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12132);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12133);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12134);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12135);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12136);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12137);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12138);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12139);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12140);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12141);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12142);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12143);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12144);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12145);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12146);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12147);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12148);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12149);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12150);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12151);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12152);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12153);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12154);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12155);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12156);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12157);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12158);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12159);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12160);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12161);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12162);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12163);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12164);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12165);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12166);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12167);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12168);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12169);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12170);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12171);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12172);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12173);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12174);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12175);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12176);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12177);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12178);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12179);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12180);
        Object[] objectArray2 = objectArray;
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12181);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4o.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                4o.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 4o.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4o.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4o.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 4o.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4o.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4o.a(clazz3, string2, clazz2)) != null) {
                    4o.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4o.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4o.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12182))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4o.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21091), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12183)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 4o.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4o.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4o.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4o.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = 4o.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4o.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4o.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12184))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4o.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21092), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4o.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4o.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12185))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4o.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4o.class, 21093), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12186)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12187));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == '\u00c9' || c == 'l' || c == '\u00dc') {
                field = 4o.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4o.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'w' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12188)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12189)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12190)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4o.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12191)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12192)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4o.class, 12193)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4o.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(4o.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(4o.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

