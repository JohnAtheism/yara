/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4Y;
import dev.krypton.4q;
import dev.krypton.5M;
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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 8H
extends 0L {
    private static final 2l 89;
    private static final 2l 0d;
    private static final float 7 = 4.0f;
    private static final float 0_ = 2.0f;
    private static final float 2 = 8.0f;
    private final 4Y 85;
    public double 8W;
    public double 3;
    private boolean 1;
    private boolean 8f;
    private double 4;
    private double 5;
    private double 8u;
    private double 0;
    private String 0O;
    private static final long a;
    private static final String d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String ypfnQPZfgK = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8H(long l, 5M m, 4q q, int n) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45612));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45613))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45614));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45615))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45616));
        super(m, q, l3, n);
        8H.c("G", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2576)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45617)), (long)l);
        8H.c("G", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2577)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45618)), (long)l);
        8H.c("G", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28002)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45619)), (long)l);
        this.85 = (4Y)q;
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        8H.c("G", (Object)this, (double)((double)8H.c("\u00c0", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45620)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45621)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        8H.c("G", (Object)this, (double)((double)(8H.c("\u00c0", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45622)), (long)l) + 8H.c("\u00c0", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45623)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45624)), (long)l);
    }

    @Override
    protected void 7(Object[] objectArray) {
        8H h;
        reference var45_24;
        reference var44_23;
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
        3h h2;
        long l14;
        block9: {
            block10: {
                l14 = (Long)objectArray[3];
                h2 = (3h)objectArray[0];
                long l15 = l14;
                l13 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45625))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45626));
                l12 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45627))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45628));
                l11 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45629))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45630));
                long l16 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45631))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45632));
                l10 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45633))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45634));
                l9 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45635))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45636));
                l8 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45637))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45638));
                long l17 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45639))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45640));
                l7 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45641))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45642));
                long l18 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45643))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45644));
                l6 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45645))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45646));
                l5 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45647))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45648));
                l4 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45649))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45650));
                long l19 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45651))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45652));
                l3 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45653))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45654));
                l2 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45655))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45656));
                long l20 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45657))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45658));
                long l21 = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45659))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45660));
                l = (l15 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45661))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45662));
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l19;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l17;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l21;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l17;
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l6;
                8H.c("G", (Object)this, (double)((8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45663)), (long)l14), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45664)), (long)l14) - 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45665)), (long)l14), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45666)), (long)l14)) / (8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45667)), (long)l14), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45668)), (long)l14) - 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45669)), (long)l14), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45670)), (long)l14)) * (double)(8H.c("\u00c0", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45671)), (long)l14) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5390)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45672)) ^ l14))) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2578))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45673)), (long)l14);
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l16;
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l17;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l21;
                Object[] objectArray10 = new Object[1];
                objectArray10[0] = l17;
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l6;
                8H.c("G", (Object)this, (double)((8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45674)), (long)l14), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45675)), (long)l14) - 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45676)), (long)l14), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45677)), (long)l14)) / (8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45678)), (long)l14), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45679)), (long)l14) - 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45680)), (long)l14), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45681)), (long)l14)) * (double)(8H.c("\u00c0", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45682)), (long)l14) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5391)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45683)) ^ l14))) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2579))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45684)), (long)l14);
                8H.c("G", (Object)this, (double)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45685)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45686)), (long)l14);
                8H.c("G", (Object)this, (double)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45687)), (long)l14), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45688)), (long)l14);
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l18;
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l20;
                var44_23 = 8H.c("\u00c0", (Object)this, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45689)), (long)l14) + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45690)), (long)l14) + 8H.c("\u00c0", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45691)), (long)l14) + 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5392)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45692)) ^ l14));
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l8;
                var45_24 = 8H.c("\u00c0", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45693)), (long)l14) + 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5393)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45694)) ^ l14));
                String[] stringArray = 38.9();
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l6;
                reference var46_25 = 8H.c("\u00c0", (Object)this, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45695)), (long)l14) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5394)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45696)) ^ l14));
                Object[] objectArray16 = new Object[7];
                objectArray16[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2580);
                objectArray16[5] = (double)((float)var44_23 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8H.class, 856)));
                objectArray16[4] = l3;
                objectArray16[3] = (double)(var45_24 + var46_25);
                objectArray16[2] = (double)var44_23;
                objectArray16[1] = (double)var45_24;
                objectArray16[0] = 8H.c("\u00e3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45697)), (long)l14);
                8H.c("\u00c0", (Object)h2, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45698)), (long)l14);
                String[] stringArray2 = stringArray;
                try {
                    try {
                        h = this;
                        if (stringArray2 == null) break block9;
                        if (8H.c("h", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45699)), (long)l14) > 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45700)), (long)l14)) {
                        }
                        break block10;
                    }
                    catch (2Q q) {
                        throw 8H.a(q);
                    }
                    Object[] objectArray17 = new Object[7];
                    objectArray17[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2583);
                    objectArray17[5] = (double)((float)var44_23 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8H.class, 857)));
                    objectArray17[4] = l3;
                    objectArray17[3] = (double)var45_24 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45703)), (long)l14) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2582));
                    objectArray17[2] = (double)var44_23;
                    objectArray17[1] = (double)var45_24 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45702)), (long)l14) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2581));
                    objectArray17[0] = 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45701)), (long)l14);
                    8H.c("\u00c0", (Object)h2, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45704)), (long)l14);
                }
                catch (2Q q) {
                    throw 8H.a(q);
                }
            }
            h = this;
        }
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l2;
        CallSite callSite = 8H.c("\u00c0", (Object)h, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45705)), (long)l14);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l5;
        Object[] objectArray20 = new Object[3];
        objectArray20[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2584);
        objectArray20[1] = l13;
        objectArray20[0] = (double)8H.c("\u00c0", (Object)this, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45706)), (long)l14);
        CallSite callSite2 = 8H.c("\u00c0", (Object)h2, (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45707)), (long)l14);
        Object[] objectArray21 = new Object[2];
        objectArray21[1] = callSite;
        objectArray21[0] = l10;
        CallSite callSite3 = 8H.c("\u00c0", (Object)h2, (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45709)), (long)l14);
        long l16 = l14 - ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45708));
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l8;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l6;
        int n = (int)((double)(8H.c("\u00c0", (Object)this, (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45710)), (long)l14) + 8H.c("\u00c0", (Object)this, (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45711)), (long)l14)) - callSite3 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2585)));
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l9;
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l6;
        Object[] objectArray26 = new Object[3];
        objectArray26[2] = (double)(8H.c("\u00c0", (Object)this, (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45713)), (long)l14) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5395)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45714)) ^ l14)));
        objectArray26[1] = 8H.c("\u00c0", (Object)this, (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45712)), (long)l14);
        objectArray26[0] = l7;
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l8;
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l5;
        Object[] objectArray29 = new Object[3];
        objectArray29[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2586);
        objectArray29[1] = l13;
        objectArray29[0] = (double)8H.c("\u00c0", (Object)this, (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45718)), (long)l14);
        Object[] objectArray30 = new Object[5];
        objectArray30[4] = 8H.c("\u00e3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45720)), (long)l14);
        objectArray30[3] = l12;
        objectArray30[2] = (double)8H.c("\u00c0", (Object)h2, (Object)objectArray29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45719)), (long)l14);
        objectArray30[1] = (double)(8H.c("\u00c0", (Object)this, (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45716)), (long)l14) + 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5396)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45717)) ^ l14)));
        objectArray30[0] = 8H.c("\u00c0", (Object)h2, (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45715)), (long)l14);
        8H.c("\u00c0", (Object)h2, (Object)objectArray30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45721)), (long)l14);
        Object[] objectArray31 = new Object[1];
        objectArray31[0] = l8;
        Object[] objectArray32 = new Object[1];
        objectArray32[0] = l6;
        Object[] objectArray33 = new Object[3];
        objectArray33[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2587);
        objectArray33[1] = l11;
        objectArray33[0] = callSite;
        Object[] objectArray34 = new Object[1];
        objectArray34[0] = l5;
        Object[] objectArray35 = new Object[4];
        objectArray35[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2589);
        objectArray35[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2588);
        objectArray35[1] = l4;
        objectArray35[0] = (double)(8H.c("\u00c0", (Object)this, (Object)objectArray34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45726)), (long)l14) + 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5398)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45727)) ^ l14)));
        Object[] objectArray36 = new Object[6];
        objectArray36[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2590);
        objectArray36[4] = 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45729)), (long)l14);
        objectArray36[3] = (double)8H.c("\u00c0", (Object)h2, (Object)objectArray35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45728)), (long)l14);
        objectArray36[2] = l;
        objectArray36[1] = (double)(8H.c("\u00c0", (Object)this, (Object)objectArray31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45722)), (long)l14) + 8H.c("\u00c0", (Object)this, (Object)objectArray32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45723)), (long)l14) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5397)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45724)) ^ l14))) - 8H.c("\u00c0", (Object)h2, (Object)objectArray33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45725)), (long)l14);
        objectArray36[0] = callSite;
        8H.c("\u00c0", (Object)h2, (Object)objectArray36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45730)), (long)l14);
        float f = (float)var44_23 + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8H.class, 858)) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8H.class, 859));
        if (l17 <= 0) {
            try {
                Object[] objectArray37 = new Object[7];
                objectArray37[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2595);
                objectArray37[5] = (double)(f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8H.class, 860)));
                objectArray37[4] = l3;
                objectArray37[3] = (double)((float)((double)var45_24 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45733)), (long)l14) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2593)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2594))));
                objectArray37[2] = (double)f;
                objectArray37[1] = (double)((float)((double)var45_24 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45732)), (long)l14) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2591)) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2592))));
                objectArray37[0] = 8H.c("\u00e3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45731)), (long)l14);
                8H.c("\u00c0", (Object)h2, (Object)objectArray37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45734)), (long)l14);
                Object[] objectArray38 = new Object[7];
                objectArray38[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2600);
                objectArray38[5] = (double)(f + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 8H.class, 861)));
                objectArray38[4] = l3;
                objectArray38[3] = (double)((float)((double)var45_24 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45737)), (long)l14) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2598)) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2599))));
                objectArray38[2] = (double)f;
                objectArray38[1] = (double)((float)((double)var45_24 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45736)), (long)l14) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2596)) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2597))));
                objectArray38[0] = 8H.c("\u00e3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45735)), (long)l14);
                8H.c("\u00c0", (Object)h2, (Object)objectArray38, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45738)), (long)l14);
                if (0Z.5() == null) {
                    38.1(new String[4]);
                }
            }
            catch (2Q q) {
                throw 8H.a(q);
            }
        }
    }

    private String 2(Object[] objectArray) {
        long l;
        block10: {
            CallSite callSite;
            8H h;
            block12: {
                CallSite callSite2;
                CallSite callSite3;
                long l2;
                block11: {
                    block8: {
                        l = (Long)objectArray[0];
                        long l3 = l = a ^ l;
                        l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45739))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45740));
                        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45741))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45742));
                        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45743))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45744));
                        String[] stringArray = 38.9();
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        callSite3 = 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45745)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45746)), (long)l);
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        callSite2 = 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45747)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45748)), (long)l);
                        try {
                            block9: {
                                try {
                                    try {
                                        if (stringArray == null) break block8;
                                        if (callSite3 != 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45749)), (long)l)) break block9;
                                    }
                                    catch (2Q q) {
                                        throw 8H.a(q);
                                    }
                                    if (callSite2 == 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45750)), (long)l)) break block10;
                                }
                                catch (2Q q) {
                                    throw 8H.a(q);
                                }
                            }
                            8H.c("G", (Object)this, (double)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45751)), (long)l);
                            8H.c("G", (Object)this, (double)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45752)), (long)l);
                        }
                        catch (2Q q) {
                            throw 8H.a(q);
                        }
                    }
                    try {
                        h = this;
                        if (callSite3 != callSite2) break block11;
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = (double)callSite3;
                        objectArray4[0] = l2;
                        callSite = 8H.c("\u00c0", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45753)), (long)l);
                        break block12;
                    }
                    catch (2Q q) {
                        throw 8H.a(q);
                    }
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = (double)callSite3;
                objectArray5[0] = l2;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = (double)callSite2;
                objectArray6[0] = l2;
                callSite = 8H.c("\u00c0", (Object)8H.c("\u00c0", (Object)8H.c("\u00c0", (Object)8H.c("\u00c0", (Object)new StringBuilder(), (Object)8H.c("\u00c0", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45754)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45755)), (long)l), (Object)d, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45756)), (long)l), (Object)8H.c("\u00c0", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45757)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45758)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45759)), (long)l);
            }
            8H.c("G", (Object)h, (String)((Object)callSite), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45760)), (long)l);
        }
        return 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45761)), (long)l);
    }

    private String 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45762))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45763));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45764))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45765));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l4;
        objectArray3[1] = (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45766)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45767)), (long)l);
        objectArray3[0] = d2;
        return 8H.c("\u00c9", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45768)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void 2(Object[] var1_1) {
        block40: {
            block41: {
                block39: {
                    block48: {
                        block46: {
                            block44: {
                                block42: {
                                    block38: {
                                        var2_2 = (class_11909)var1_1[1];
                                        var3_3 = (Boolean)var1_1[2];
                                        var4_4 = (Long)var1_1[0];
                                        v0 = var4_4;
                                        var6_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45769))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45770));
                                        var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45771))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45772));
                                        var10_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45773))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45774));
                                        var12_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45775))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45776));
                                        var14_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45777))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45778));
                                        var16_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45779))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45780));
                                        var18_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45781))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45782));
                                        var20_12 = 38.9();
                                        try {
                                            try {
                                                try {
                                                    v1 = 8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45783)), (long)var4_4);
                                                    if (var20_12 == null) break block38;
                                                    if (v1 != false) break block39;
                                                }
                                                catch (2Q v2) {
                                                    throw 8H.a(v2);
                                                }
                                                v3 = this;
                                                v4 = var20_12;
                                                if (var4_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45784))) break block40;
                                                if (v4 != null) {
                                                }
                                                break block41;
                                            }
                                            catch (2Q v5) {
                                                throw 8H.a(v5);
                                            }
                                            v6 = new Object[3];
                                            v6[2] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45786)), (long)var4_4);
                                            v6[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45785)), (long)var4_4);
                                            v6[0] = var6_5;
                                            v1 = 8H.c("\u00c0", (Object)v3, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45787)), (long)var4_4);
                                        }
                                        catch (2Q v7) {
                                            throw 8H.a(v7);
                                        }
                                    }
                                    try {
                                        block43: {
                                            try {
                                                try {
                                                    try {
                                                        if (v1 == false) break block39;
                                                        v8 = this;
                                                        v9 = var2_2;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45788)) <= var4_4 || var20_12 == null) break block42;
                                                    }
                                                    catch (2Q v10) {
                                                        throw 8H.a(v10);
                                                    }
                                                    v11 = new Object[3];
                                                    v11[2] = var18_11;
                                                    v11[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45790)), (long)var4_4);
                                                    v11[0] = (double)8H.c("\u00c0", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45789)), (long)var4_4);
                                                    if (8H.c("\u00c0", (Object)v8, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45791)), (long)var4_4) == false) break block43;
                                                }
                                                catch (2Q v12) {
                                                    throw 8H.a(v12);
                                                }
                                                8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5399)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45792)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45793)), (long)var4_4);
                                                v13 = new Object[2];
                                                v13[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45794)), (long)var4_4);
                                                v13[0] = var14_9;
                                                8H.c("\u00c0", (Object)this, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45795)), (long)var4_4);
                                                if (var20_12 != null) break block39;
                                            }
                                            catch (2Q v14) {
                                                throw 8H.a(v14);
                                            }
                                        }
                                        v8 = this;
                                        v9 = var2_2;
                                    }
                                    catch (2Q v15) {
                                        throw 8H.a(v15);
                                    }
                                }
                                try {
                                    try {
                                        block45: {
                                            try {
                                                try {
                                                    v16 = new Object[3];
                                                    v16[2] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45797)), (long)var4_4);
                                                    v16[1] = var16_10;
                                                    v16[0] = (double)8H.c("\u00c0", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45796)), (long)var4_4);
                                                    v17 = 8H.c("\u00c0", (Object)v8, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45798)), (long)var4_4);
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45799)) < var4_4 || var20_12 == null) break block44;
                                                    if (v17 == false) break block45;
                                                }
                                                catch (2Q v18) {
                                                    throw 8H.a(v18);
                                                }
                                                8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5400)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45800)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45801)), (long)var4_4);
                                                v19 = new Object[2];
                                                v19[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45802)), (long)var4_4);
                                                v19[0] = var8_6;
                                                8H.c("\u00c0", (Object)this, (Object)v19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45803)), (long)var4_4);
                                                if (var20_12 != null) break block39;
                                            }
                                            catch (2Q v20) {
                                                throw 8H.a(v20);
                                            }
                                        }
                                        v21 = 8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45804)), (long)var4_4);
                                        v22 = this;
                                        if (var4_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45805)) || var20_12 == null) break block46;
                                    }
                                    catch (2Q v23) {
                                        throw 8H.a(v23);
                                    }
                                    v24 = new Object[1];
                                    v24[0] = var10_7;
                                    cfr_temp_0 = v21 - ((double)8H.c("\u00c0", (Object)v22, (Object)v24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45806)), (long)var4_4) + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45807)), (long)var4_4));
                                    v17 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                }
                                catch (2Q v25) {
                                    throw 8H.a(v25);
                                }
                            }
                            try {
                                block47: {
                                    try {
                                        if (v17 >= 0) break block47;
                                        8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5401)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45808)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45809)), (long)var4_4);
                                        v26 = new Object[2];
                                        v26[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45810)), (long)var4_4);
                                        v26[0] = var14_9;
                                        8H.c("\u00c0", (Object)this, (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45811)), (long)var4_4);
                                        if (var20_12 != null) break block39;
                                    }
                                    catch (2Q v27) {
                                        throw 8H.a(v27);
                                    }
                                }
                                v21 = 8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45812)), (long)var4_4);
                                v22 = this;
                            }
                            catch (2Q v28) {
                                throw 8H.a(v28);
                            }
                        }
                        try {
                            block49: {
                                block50: {
                                    try {
                                        try {
                                            v29 = new Object[1];
                                            v29[0] = var10_7;
                                            v30 = (double)8H.c("\u00c0", (Object)v22, (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45813)), (long)var4_4);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45814)) >= var4_4) {
                                                v31 = this;
                                                if (var20_12 == null) break block48;
                                                v32 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45815);
                                                if (var4_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45816))) break block49;
                                                if (!(v21 > v30 + 8H.c("h", (Object)v31, (long)v32, (long)var4_4))) break block50;
                                            }
                                            ** GOTO lbl204
                                        }
                                        catch (2Q v33) {
                                            throw 8H.a(v33);
                                        }
                                        8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5402)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45817)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45818)), (long)var4_4);
                                        v34 = new Object[2];
                                        v34[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45819)), (long)var4_4);
                                        v34[0] = var8_6;
                                        8H.c("\u00c0", (Object)this, (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45820)), (long)var4_4);
                                        if (var20_12 != null) break block39;
                                    }
                                    catch (2Q v35) {
                                        throw 8H.a(v35);
                                    }
                                }
                                v36 = 8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45821)), (long)var4_4);
                                v37 = new Object[1];
                                v37[0] = var10_7;
                                v38 = (double)8H.c("\u00c0", (Object)this, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45822)), (long)var4_4);
                                v39 = this;
                                v32 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45823);
                            }
                            v21 = v36 - (v38 + 8H.c("h", (Object)v39, (long)v32, (long)var4_4));
                            v40 = new Object[1];
                            v40[0] = var10_7;
                            v41 = (double)8H.c("\u00c0", (Object)this, (Object)v40, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45824)), (long)var4_4);
                            v31 = this;
                        }
                        catch (2Q v42) {
                            throw 8H.a(v42);
                        }
                    }
                    try {
                        block51: {
                            try {
                                v30 = v41 + 8H.c("h", (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45825)), (long)var4_4) - 8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45826)), (long)var4_4);
lbl204:
                                // 2 sources

                                if (!(v21 < v30)) break block51;
                                8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5403)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45827)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45828)), (long)var4_4);
                                v43 = new Object[2];
                                v43[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45829)), (long)var4_4);
                                v43[0] = var14_9;
                                8H.c("\u00c0", (Object)this, (Object)v43, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45830)), (long)var4_4);
                                if (var20_12 != null) break block39;
                            }
                            catch (2Q v44) {
                                throw 8H.a(v44);
                            }
                        }
                        8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5404)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45831)) ^ var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45832)), (long)var4_4);
                        v45 = new Object[2];
                        v45[1] = (double)8H.c("\u00c0", (Object)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45833)), (long)var4_4);
                        v45[0] = var8_6;
                        8H.c("\u00c0", (Object)this, (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45834)), (long)var4_4);
                    }
                    catch (2Q v46) {
                        throw 8H.a(v46);
                    }
                }
                v3 = this;
            }
            v47 = new Object[3];
            v47[2] = var3_3;
            v47[1] = var2_2;
            v4 = v47;
            v47[0] = var12_8;
        }
        super.2(v4);
    }

    @Override
    public void 6L(Object[] objectArray) {
        8H h;
        long l;
        class_11908 class_119082;
        block6: {
            block7: {
                class_119082 = (class_11908)objectArray[1];
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45835))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45836));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45837))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45838));
                long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45839))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45840));
                long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45841))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45842));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45843))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45844));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            h = this;
                            if (stringArray == null) break block6;
                            if (8H.c("h", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45845)), (long)l2) == false) break block7;
                        }
                        catch (2Q q) {
                            throw 8H.a(q);
                        }
                        if (8H.c("\u00c0", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45846)), (long)l2) != 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5405)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45847)) ^ l2))) break block7;
                    }
                    catch (2Q q) {
                        throw 8H.a(q);
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l4;
                    objectArray3[0] = (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45849)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45850)), (long)l2);
                    8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45848)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45851)), (long)l2);
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l7;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l5;
                    objectArray5[0] = (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45853)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45854)), (long)l2);
                    8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45852)), (long)l2), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45855)), (long)l2);
                }
                catch (2Q q) {
                    throw 8H.a(q);
                }
            }
            h = this;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = class_119082;
        objectArray6[0] = l;
        super.6L(objectArray6);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 3(Object[] var1_1) {
        block14: {
            block12: {
                block13: {
                    block11: {
                        var2_2 = (Double)var1_1[0];
                        var4_3 = (Double)var1_1[1];
                        var6_4 = (Long)var1_1[2];
                        v0 = var6_4 = 8H.a ^ var6_4;
                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45856))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45857));
                        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45858))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45859));
                        var12_7 = 38.9();
                        try {
                            try {
                                try {
                                    v1 = new Object[3];
                                    v1[2] = var4_3;
                                    v1[1] = var2_2;
                                    v1[0] = var8_5;
                                    v2 /* !! */  = 8H.c("\u00c0", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45860)), (long)var6_4);
                                    if (var12_7 == null) break block11;
                                    if (v2 /* !! */  == false) break block12;
                                }
                                catch (2Q v3) {
                                    throw 8H.a(v3);
                                }
                                v4 = var2_2;
                                v5 = new Object[1];
                                v5[0] = var10_6;
                                v6 = (double)8H.c("\u00c0", (Object)this, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45861)), (long)var6_4);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45862)) >= var6_4) {
                                    v7 = this;
                                    if (var12_7 == null) break block13;
                                }
                                ** GOTO lbl58
                            }
                            catch (2Q v8) {
                                throw 8H.a(v8);
                            }
                            cfr_temp_0 = v4 - (v6 + 8H.c("h", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45863)), (long)var6_4) - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2601)));
                            v2 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                        }
                        catch (2Q v9) {
                            throw 8H.a(v9);
                        }
                    }
                    try {
                        if (v2 /* !! */  <= 0) break block12;
                        v4 = var2_2;
                        v10 = new Object[1];
                        v10[0] = var10_6;
                        v11 = (double)8H.c("\u00c0", (Object)this, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45864)), (long)var6_4);
                        v7 = this;
                    }
                    catch (2Q v12) {
                        throw 8H.a(v12);
                    }
                }
                try {
                    v6 = v11 + 8H.c("h", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45865)), (long)var6_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2602));
lbl58:
                    // 2 sources

                    v13 = (cfr_temp_1 = v4 - v6) == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    if (var12_7 == null) break block14;
                    if (v13 >= 0) break block12;
                }
                catch (2Q v14) {
                    throw 8H.a(v14);
                }
                v13 = 1;
                break block14;
            }
            v13 = 0;
        }
        return (boolean)v13;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 4(Object[] var1_1) {
        block14: {
            block12: {
                block13: {
                    block11: {
                        var2_2 = (Double)var1_1[0];
                        var4_3 = (Long)var1_1[1];
                        var6_4 = (Double)var1_1[2];
                        v0 = var4_3 = 8H.a ^ var4_3;
                        var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45866))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45867));
                        var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45868))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45869));
                        var12_7 = 38.9();
                        try {
                            try {
                                try {
                                    v1 = new Object[3];
                                    v1[2] = var6_4;
                                    v1[1] = var2_2;
                                    v1[0] = var8_5;
                                    v2 /* !! */  = 8H.c("\u00c0", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45870)), (long)var4_3);
                                    if (var12_7 == null) break block11;
                                    if (v2 /* !! */  == false) break block12;
                                }
                                catch (2Q v3) {
                                    throw 8H.a(v3);
                                }
                                v4 = var2_2;
                                v5 = new Object[1];
                                v5[0] = var10_6;
                                v6 = (double)8H.c("\u00c0", (Object)this, (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45871)), (long)var4_3);
                                if (var4_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45872))) {
                                    v7 = v6 + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45873)), (long)var4_3);
                                    v8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2603);
                                    if (var12_7 == null) break block13;
                                }
                                ** GOTO lbl59
                            }
                            catch (2Q v9) {
                                throw 8H.a(v9);
                            }
                            cfr_temp_0 = v4 - (v7 - v8);
                            v2 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                        }
                        catch (2Q v10) {
                            throw 8H.a(v10);
                        }
                    }
                    try {
                        if (v2 /* !! */  <= 0) break block12;
                        v4 = var2_2;
                        v11 = new Object[1];
                        v11[0] = var10_6;
                        v7 = (double)8H.c("\u00c0", (Object)this, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45874)), (long)var4_3) + 8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45875)), (long)var4_3);
                        v8 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2604);
                    }
                    catch (2Q v12) {
                        throw 8H.a(v12);
                    }
                }
                try {
                    v6 = v7 + v8;
lbl59:
                    // 2 sources

                    v13 = (cfr_temp_1 = v4 - v6) == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    if (var12_7 == null) break block14;
                    if (v13 >= 0) break block12;
                }
                catch (2Q v14) {
                    throw 8H.a(v14);
                }
                v13 = 1;
                break block14;
            }
            v13 = 0;
        }
        return (boolean)v13;
    }

    @Override
    public void 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        class_11909 class_119092 = (class_11909)objectArray[1];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45876))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45877));
        try {
            if (8H.c("\u00c0", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45878)), (long)l) == false) {
                8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5406)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45879)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45880)), (long)l);
                8H.c("G", (Object)this, (boolean)8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5407)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45881)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45882)), (long)l);
            }
        }
        catch (2Q q) {
            throw 8H.a(q);
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = class_119092;
        objectArray2[0] = l2;
        super.4(objectArray2);
    }

    @Override
    public void 6(Object[] objectArray) {
        Object[] objectArray2;
        8H h;
        block12: {
            long l;
            double d2;
            double d3;
            class_11909 class_119092;
            block13: {
                block14: {
                    Object[] objectArray3;
                    long l2;
                    long l3;
                    block10: {
                        block11: {
                            class_119092 = (class_11909)objectArray[0];
                            d3 = (Double)objectArray[1];
                            d2 = (Double)objectArray[2];
                            l3 = (Long)objectArray[3];
                            long l4 = l3;
                            l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45883))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45884));
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45885))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45886));
                            long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45887))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45888));
                            objectArray3 = 38.9();
                            try {
                                try {
                                    h = this;
                                    if (objectArray3 == null) break block10;
                                    if (8H.c("h", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45889)), (long)l3) != false) {
                                    }
                                    break block11;
                                }
                                catch (2Q q) {
                                    throw 8H.a(q);
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = (double)8H.c("\u00c0", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45890)), (long)l3);
                                objectArray4[0] = l5;
                                8H.c("\u00c0", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45891)), (long)l3);
                            }
                            catch (2Q q) {
                                throw 8H.a(q);
                            }
                        }
                        h = this;
                    }
                    try {
                        try {
                            objectArray2 = objectArray3;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45892)) < l3) break block12;
                            if (objectArray2 == null) break block13;
                            if (8H.c("h", (Object)h, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45893)), (long)l3) != false) {
                            }
                            break block14;
                        }
                        catch (2Q q) {
                            throw 8H.a(q);
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = (double)8H.c("\u00c0", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45894)), (long)l3);
                        objectArray5[0] = l2;
                        8H.c("\u00c0", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45895)), (long)l3);
                    }
                    catch (2Q q) {
                        throw 8H.a(q);
                    }
                }
                h = this;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = l;
            objectArray6[2] = d2;
            objectArray6[1] = d3;
            objectArray2 = objectArray6;
            objectArray6[0] = class_119092;
        }
        super.6(objectArray2);
    }

    private void 37(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d2 = (Double)objectArray[1];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45896))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45897));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45898))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45899));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45900))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45901));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45902))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45903));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45904))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45905));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45906))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45907));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45908))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45909));
        long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45910))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45911));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        double d3 = d2 - (double)(8H.c("\u00c0", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45912)), (long)l) + 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5408)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45913)) ^ l)));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        CallSite callSite = 8H.c("\u00c9", (double)(d3 / (double)(8H.c("\u00c0", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45914)), (long)l) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5409)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45915)) ^ l)))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2605)), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2606)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45916)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l8;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l9;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l9;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l7;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45923)), (long)l), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45924)), (long)l);
        objectArray8[1] = (double)(callSite * (8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45917)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45918)), (long)l) - 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45919)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45920)), (long)l)) + 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45921)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45922)), (long)l));
        objectArray8[0] = l10;
        CallSite callSite2 = 8H.c("\u00c9", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45925)), (long)l);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l4;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l5;
        objectArray10[0] = (double)8H.c("\u00c9", (double)callSite2, (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45927)), (long)l), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45928)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45929)), (long)l);
        8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45926)), (long)l), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45930)), (long)l);
    }

    private void 3r(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45931))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45932));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45933))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45934));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45935))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45936));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45937))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45938));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45939))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45940));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45941))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45942));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45943))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45944));
        long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45945))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45946));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        double d3 = d2 - (double)(8H.c("\u00c0", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45947)), (long)l) + 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5410)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45948)) ^ l)));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        CallSite callSite = 8H.c("\u00c9", (double)(d3 / (double)(8H.c("\u00c0", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45949)), (long)l) - 8H.a("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5411)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45950)) ^ l)))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2607)), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8H.class, 2608)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45951)), (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l8;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l9;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l9;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l7;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45958)), (long)l), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45959)), (long)l);
        objectArray8[1] = (double)(callSite * (8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45952)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45953)), (long)l) - 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45954)), (long)l), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45955)), (long)l)) + 8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45956)), (long)l), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45957)), (long)l));
        objectArray8[0] = l10;
        CallSite callSite2 = 8H.c("\u00c9", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45960)), (long)l);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l5;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = l3;
        objectArray10[0] = (double)8H.c("\u00c9", (double)callSite2, (double)8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45962)), (long)l), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45963)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45964)), (long)l);
        8H.c("\u00c0", (Object)8H.c("h", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45961)), (long)l), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45965)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    8H.a = dev.krypton.d.a(424520330621689707L, -7790767544414775005L, MethodHandles.lookup().lookupClass()).a(135741350798652L);
                    var14 = 8H.a ^ 105285242200013L;
                    var16_1 = (var14 ^ 594611492132050759L) & -918778395257110534L;
                    8H.k = new Object[106];
                    8H.l = new String[106];
                    8H.b();
                    var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                        v2 = v2;
                        v2[var12_3] = (byte)(var14 << var12_3 * 8 >>> 56);
                    }
                    break block12;
lbl18:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var13_4 = var11_2.doFinal("\u00a28\r7\u00ae;\u00fd\u008c".getBytes("ISO-8859-1"));
                ** while (true)
                8H.d = 8H.b(var13_4).intern();
                8H.j = new HashMap<K, V>(13);
                var0_5 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var14 >>> 56);
                for (var1_6 = 1; var1_6 < 8; ++var1_6) {
                    v5 = v5;
                    v5[var1_6] = (byte)(var14 << var1_6 * 8 >>> 56);
                }
                var0_5.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_7 = new long[16];
                var3_8 = 0;
                var4_9 = "ai\u0085\u0006\u0010\u00c5\u008a~\r\u00e7|\u00f1\r4v\u001b\u00b8G\u009d\u00e9t\u00cc\u00b1[@^\u00a4\u00eb\u00fd\\\u0000\u00f9\u00b8\u00a4].\u0005\u0010\\\u0014_5\u00a0\u0000\u00aaT\u00ec(\u0099\u00aa\u00f3\u001f\u00e6\u00fb\u009d\u00eb\u009a\u0002:A\u0013o1t\u00c2\u008e\u00cb\u00a6\u00c2\u000b\u0007\u0090\u0016\u009c,\u00be\u00f1\u0015\u00eb\u008d\u001a\u008c\u00eces\u00a0\u00c4\u00a7\u00aec2\u00e1g\u00a2\u00b7M\u00d6\u008cr(9\u0087\u00aa{:\u0005\u00d6\u0006\u001c\u00d6n\u00a0";
                var5_10 = "ai\u0085\u0006\u0010\u00c5\u008a~\r\u00e7|\u00f1\r4v\u001b\u00b8G\u009d\u00e9t\u00cc\u00b1[@^\u00a4\u00eb\u00fd\\\u0000\u00f9\u00b8\u00a4].\u0005\u0010\\\u0014_5\u00a0\u0000\u00aaT\u00ec(\u0099\u00aa\u00f3\u001f\u00e6\u00fb\u009d\u00eb\u009a\u0002:A\u0013o1t\u00c2\u008e\u00cb\u00a6\u00c2\u000b\u0007\u0090\u0016\u009c,\u00be\u00f1\u0015\u00eb\u008d\u001a\u008c\u00eces\u00a0\u00c4\u00a7\u00aec2\u00e1g\u00a2\u00b7M\u00d6\u008cr(9\u0087\u00aa{:\u0005\u00d6\u0006\u001c\u00d6n\u00a0".length();
                var2_11 = 0;
                while (true) {
                    var7_12 = var4_9.substring(var2_11, var2_11 += 8).getBytes("ISO-8859-1");
                    v6 = var6_7;
                    v7 = var3_8++;
                    v8 = ((long)var7_12[0] & 255L) << 56 | ((long)var7_12[1] & 255L) << 48 | ((long)var7_12[2] & 255L) << 40 | ((long)var7_12[3] & 255L) << 32 | ((long)var7_12[4] & 255L) << 24 | ((long)var7_12[5] & 255L) << 16 | ((long)var7_12[6] & 255L) << 8 | (long)var7_12[7] & 255L;
                    v9 = -1;
                    break block10;
                    break;
                }
lbl49:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_11 < var5_10) ** continue;
                    var4_9 = "\u00c5\u0083o\u00c0[Vl^\u00c4k\u00c8\u0083,2h?";
                    var5_10 = "\u00c5\u0083o\u00c0[Vl^\u00c4k\u00c8\u0083,2h?".length();
                    var2_11 = 0;
                    while (true) {
                        var7_12 = var4_9.substring(var2_11, var2_11 += 8).getBytes("ISO-8859-1");
                        v6 = var6_7;
                        v7 = var3_8++;
                        v8 = ((long)var7_12[0] & 255L) << 56 | ((long)var7_12[1] & 255L) << 48 | ((long)var7_12[2] & 255L) << 40 | ((long)var7_12[3] & 255L) << 32 | ((long)var7_12[4] & 255L) << 24 | ((long)var7_12[5] & 255L) << 16 | ((long)var7_12[6] & 255L) << 8 | (long)var7_12[7] & 255L;
                        v9 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl62:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_11 < var5_10) ** continue;
                    break block11;
                    break;
                }
            }
            var8_13 = v8;
            var10_14 = var0_5.doFinal(new byte[]{(byte)(var8_13 >>> 56), (byte)(var8_13 >>> 48), (byte)(var8_13 >>> 40), (byte)(var8_13 >>> 32), (byte)(var8_13 >>> 24), (byte)(var8_13 >>> 16), (byte)(var8_13 >>> 8), (byte)var8_13});
            v10 = ((long)var10_14[0] & 255L) << 56 | ((long)var10_14[1] & 255L) << 48 | ((long)var10_14[2] & 255L) << 40 | ((long)var10_14[3] & 255L) << 32 | ((long)var10_14[4] & 255L) << 24 | ((long)var10_14[5] & 255L) << 16 | ((long)var10_14[6] & 255L) << 8 | (long)var10_14[7] & 255L;
            switch (v9) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl75:
                // 1 sources

                ** continue;
            }
        }
        8H.e = var6_7;
        8H.f = new Integer[16];
        8H.89 = new 2l((int)8H.a("u", (int)19062, (long)(5494533023618005560L ^ var14)), (int)8H.a("u", (int)20805, (long)(6373054079251865856L ^ var14)), var16_1, (int)8H.a("u", (int)31609, (long)(8125604603193740080L ^ var14)));
        8H.0d = new 2l((int)8H.a("u", (int)15112, (long)(3805878294426520392L ^ var14)), (int)8H.a("u", (int)31565, (long)(2470379947352705801L ^ var14)), var16_1, (int)8H.a("u", (int)31565, (long)(2470379947352705801L ^ var14)));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5412)) & byArray[i];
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45966))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5413));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28003)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28004)), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28005), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5414))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5415))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5416))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8H.class, 5417));
            8H.f[n2] = n3;
        }
        return f[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8H.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28006)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28007)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28008)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (8H.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 14;
            case 2 -> 45;
            case 3 -> 24;
            case 4 -> 9;
            case 5 -> 35;
            case 6 -> 26;
            case 7 -> 56;
            case 8 -> 22;
            case 9 -> 29;
            case 10 -> 17;
            case 11 -> 48;
            case 12 -> 50;
            case 13 -> 38;
            case 14 -> 60;
            case 15 -> 41;
            case 16 -> 18;
            case 17 -> 19;
            case 18 -> 40;
            case 19 -> 54;
            case 20 -> 28;
            case 21 -> 36;
            case 22 -> 31;
            case 23 -> 3;
            case 24 -> 11;
            case 25 -> 62;
            case 26 -> 8;
            case 27 -> 30;
            case 28 -> 46;
            case 29 -> 16;
            case 30 -> 0;
            case 31 -> 52;
            case 32 -> 1;
            case 33 -> 4;
            case 34 -> 32;
            case 35 -> 59;
            case 36 -> 63;
            case 37 -> 20;
            case 38 -> 21;
            case 39 -> 57;
            case 40 -> 13;
            case 41 -> 53;
            case 42 -> 27;
            case 43 -> 7;
            case 44 -> 6;
            case 45 -> 23;
            case 46 -> 55;
            case 47 -> 44;
            case 48 -> 39;
            case 49 -> 37;
            case 50 -> 42;
            case 51 -> 58;
            case 52 -> 12;
            case 53 -> 2;
            case 54 -> 49;
            case 55 -> 15;
            case 56 -> 43;
            case 57 -> 34;
            case 58 -> 25;
            case 59 -> 51;
            case 60 -> 61;
            case 61 -> 5;
            case 62 -> 47;
            default -> 33;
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
        8H.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28009);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28010);
        objectArray[2] = Double.TYPE;
        8H.l[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28011);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28012);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28013);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28014);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28015);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28016);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28017);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28018);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28019);
        objectArray[11] = Integer.TYPE;
        8H.l[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28020);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28021);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28022);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28023);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28024);
        objectArray[16] = Void.TYPE;
        8H.l[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28025);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28026);
        objectArray[18] = Boolean.TYPE;
        8H.l[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28027);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28028);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28029);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28030);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28031);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28032);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28033);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28034);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28035);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28036);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28037);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28038);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28039);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28040);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28041);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28042);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28043);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28044);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28045);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28046);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28047);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28048);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28049);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28050);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28051);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28052);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28053);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28054);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28055);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28056);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28057);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28058);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28059);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28060);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28061);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28062);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28063);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28064);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28065);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28066);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28067);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28068);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28069);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28070);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28071);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28072);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28073);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28074);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28075);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28076);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28077);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28078);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28079);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28080);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28081);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28082);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28083);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28084);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28085);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28086);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28087);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28088);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28089);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28090);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28091);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28092);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28093);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28094);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28095);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28096);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28097);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28098);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28099);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28100);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28101);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28102);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28103);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28104);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28105);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28106);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28107);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28108);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28109);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28110);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28111);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28112);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28113);
        Object[] objectArray2 = objectArray;
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28114);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8H.e(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                8H.k[n] = clazz = Class.forName(8H.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 8H.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8H.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8H.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 8H.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 8H.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8H.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8H.c(clazz3, string2, clazz2)) != null) {
                    8H.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8H.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8H.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28115))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8H.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45967), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28116)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 8H.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8H.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8H.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 8H.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 8H.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 8H.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8H.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8H.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28117))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8H.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45968), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8H.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8H.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28118))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8H.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8H.class, 45969), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28119)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28120));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == 'G' || c == '\u00e3' || c == 'V') {
                field = 8H.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8H.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c9' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28121)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28122)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28123)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8H.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28124)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28125)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8H.class, 28126)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8H.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(8H.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

