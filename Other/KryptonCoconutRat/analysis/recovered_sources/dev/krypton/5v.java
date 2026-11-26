/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1E;
import dev.krypton.1t;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.49;
import dev.krypton.4m;
import dev.krypton.5u;
import dev.krypton.71;
import dev.krypton.7e;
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
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_2818;
import net.minecraft.class_6574;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5v
extends 5u {
    private 49 9;
    private final double[] 0;
    private class_6574 2;
    private ExecutorService 6;
    private HashSet 4;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String WLkLLpglha = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5v(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32414))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32415));
        super(l2);
        double[] dArray = new double[5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3646)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32416)) ^ l))];
        dArray[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2080);
        dArray[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2081);
        dArray[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2082);
        dArray[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2083);
        dArray[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2084);
        dArray[5] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2085);
        dArray[5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3647)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32417)) ^ l))] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2086);
        dArray[5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3648)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32418)) ^ l))] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2087);
        this.0 = dArray;
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 5(1t t) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32419));
        5v.e("k", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32420)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32421)), (long)l);
    }

    @3T
    public void 4(1E e) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32422));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32423))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32424));
        CallSite callSite = 5v.e("k", (Object)5v.e("\u00f1", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32425)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32426)), (long)l), (int)5v.e("k", (Object)5v.e("\u00f1", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32427)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32428)), (long)l), (int)5v.e("k", (Object)5v.e("\u00f1", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32429)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32430)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32431)), (long)l);
        Object[] objectArray = new Object[2];
        objectArray[1] = callSite;
        objectArray[0] = l2;
        5v.e("k", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32432)), (long)l);
    }

    @3T
    public void 4(71 var1_1) {
        long l;
        long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32433));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32434))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32435));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32436))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32437));
        String[] stringArray = 7e.3();
        CallSite callSite = 5v.e("k", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32438)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32439)), (long)l);
        while (5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32440)), (long)l) != false) {
            CallSite callSite2;
            class_1923 class_19232;
            block5: {
                block6: {
                    class_19232 = (class_1923)5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32441)), (long)l);
                    try {
                        try {
                            callSite2 = 5v.e("k", (Object)5v.e("\u00f1", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32442)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32443)), (long)l), (int)5v.e("\u00f1", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32444)), (long)l), (int)5v.e("\u00f1", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32445)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32446)), (long)l);
                            if (stringArray != null) break block5;
                            if (callSite2 != false) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 5v.a(numberFormatException);
                        }
                        5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32447)), (long)l);
                        if (stringArray == null) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 5v.a(numberFormatException);
                    }
                }
                callSite2 = 5v.e("k", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32448)), (long)l);
            }
            double d2 = (double)callSite2;
            double d3 = (double)5v.e("k", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32449)), (long)l);
            double d4 = d2 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2088));
            double d5 = d3 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2089));
            2l l5 = new 2l(0, (int)5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3649)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32450)) ^ l)), 0, (int)5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3650)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32451)) ^ l)), l4);
            Object[] objectArray = new Object[11];
            objectArray[10] = l3;
            objectArray[9] = 0;
            objectArray[8] = 5v.e("\u00f2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32453)), (long)l);
            objectArray[7] = l5;
            objectArray[6] = l5;
            objectArray[5] = d5;
            objectArray[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2091);
            objectArray[3] = d4;
            objectArray[2] = d3;
            objectArray[1] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5v.class, 2090);
            objectArray[0] = d2;
            5v.e("k", (Object)5v.e("\u00f1", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32452)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32454)), (long)l);
            if (stringArray == null) continue;
        }
    }

    private void 3t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32455))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32456));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32457))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32458));
        String[] stringArray = 7e.3();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CallSite callSite = 5v.e("k", (Object)5v.e("j", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32459)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32460)), (long)l);
        while (5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32461)), (long)l) != false) {
            class_2818 class_28182 = (class_2818)5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32462)), (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = class_28182;
            objectArray3[0] = l4;
            5v.e("k", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32463)), (long)l);
            if (stringArray == null) continue;
        }
    }

    private void 59(Object[] objectArray) {
        long l = (Long)objectArray[0];
        class_2818 class_28182 = (class_2818)objectArray[1];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32464))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32465));
        5v.e("k", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32466)), (long)l), () -> this.5q(l2, class_28182), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32467)), (long)l);
    }

    private boolean 9(Object[] objectArray) {
        double d2;
        block12: {
            block13: {
                String[] stringArray;
                int n;
                long l;
                block11: {
                    int n2;
                    block10: {
                        block8: {
                            block9: {
                                l = (Long)objectArray[3];
                                n = (Integer)objectArray[1];
                                l = b ^ l;
                                stringArray = 7e.3();
                                try {
                                    try {
                                        n2 = n;
                                        if (stringArray != null) break block8;
                                        if (n2 < 5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3651)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32468)) ^ l))) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw 5v.a(numberFormatException);
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 5v.a(numberFormatException);
                                }
                            }
                            n2 = n;
                        }
                        try {
                            if (stringArray != null) break block10;
                            if (n2 > 0) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 5v.a(numberFormatException);
                        }
                        n2 = 1;
                    }
                    return n2 != 0;
                }
                CallSite callSite = 5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32469)), (long)l)[n];
                CallSite callSite2 = 5v.e("k", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32470)), (long)l), (int)((Integer)objectArray[0]), (int)n, (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32471)), (long)l);
                try {
                    double d3 = (double)5v.e("k", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32472)), (long)l) - callSite;
                    d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                    if (stringArray != null) break block12;
                    if (d2 >= 0) break block13;
                }
                catch (NumberFormatException numberFormatException) {
                    throw 5v.a(numberFormatException);
                }
                d2 = 1.0;
                break block12;
            }
            d2 = 0.0;
        }
        return (boolean)d2;
    }

    /*
     * WARNING - void declaration
     */
    private void 5q(long l, class_2818 class_28182) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32473))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32474));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32475))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32476));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32477))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32478));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32479))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32480));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32481))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32482));
        CallSite callSite = 5v.e("k", (Object)class_28182, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32483)), (long)l);
        CallSite callSite2 = 5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32484)), (long)l);
        reference var17_10 = 5v.e("k", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32485)), (long)l);
        String[] stringArray = 7e.3();
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = 0L;
        int n = (int)5v.e("k", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32486)), (long)l);
        4m m = new 4m(l7);
        CallSite callSite3 = callSite2;
        block10: while (true) {
            void var20_15;
            int n2 = var20_15;
            block11: while (n2 < callSite2 + 5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3652)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32487)) ^ l))) {
                reference var21_16 = var17_10;
                while (var21_16 < var17_10 + 5v.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3653)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32488)) ^ l))) {
                    String[] stringArray2;
                    block16: {
                        block17: {
                            n2 = 1;
                            if (stringArray != null) continue block11;
                            int n3 = n2;
                            while (n3 < n) {
                                String[] stringArray3;
                                block18: {
                                    block19: {
                                        block20: {
                                            block21: {
                                                Object[] objectArray2 = new Object[4];
                                                objectArray2[3] = (int)var21_16;
                                                objectArray2[2] = n3;
                                                objectArray2[1] = l5;
                                                objectArray2[0] = (int)var20_15;
                                                CallSite callSite4 = 5v.e("k", (Object)5v.e("k", (Object)m, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32489)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32490)), (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                stringArray2 = stringArray;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32491)) < l) break block16;
                                                                if (stringArray2 != null) break block17;
                                                                stringArray3 = stringArray;
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32492)) < l) break block18;
                                                                if (stringArray3 != null) break block19;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw 5v.a(numberFormatException);
                                                            }
                                                            Object[] objectArray3 = new Object[4];
                                                            objectArray3[3] = l6;
                                                            objectArray3[2] = (int)var21_16;
                                                            objectArray3[1] = n3;
                                                            objectArray3[0] = (int)var20_15;
                                                            if (5v.e("k", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32493)), (long)l) != false) break block20;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw 5v.a(numberFormatException);
                                                        }
                                                        if (callSite4 == 5v.e("\u00f2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32494)), (long)l)) break block21;
                                                        break block20;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw 5v.a(numberFormatException);
                                                    }
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw 5v.a(numberFormatException);
                                                }
                                            }
                                            try {
                                                if (5v.e("k", (Object)5v.e("\u00f1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32495)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32496)), (long)l) != false) {
                                                    Object[] objectArray4 = new Object[3];
                                                    objectArray4[2] = 5v.e("k", (Object)5v.e("k", (Object)5v.e("k", (Object)5v.e("k", (Object)5v.e("k", (Object)new StringBuilder(), (Object)5v.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3655)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32498)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32499)), (long)l), (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32500)), (long)l), (Object)5v.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3656)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32501)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32502)), (long)l), (int)var17_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32503)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32504)), (long)l);
                                                    objectArray4[1] = 5v.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3654)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32497)) ^ l));
                                                    objectArray4[0] = l3;
                                                    5v.e("j", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32505)), (long)l);
                                                }
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw 5v.a(numberFormatException);
                                            }
                                            return;
                                        }
                                        ++n3;
                                    }
                                    stringArray3 = stringArray;
                                }
                                if (stringArray3 == null) continue;
                            }
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32506)) > l) {
                                ++var21_16;
                            }
                        }
                        stringArray2 = stringArray;
                    }
                    if (stringArray2 == null) continue;
                }
                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32507))) break block10;
                ++var20_15;
                if (stringArray == null) continue block10;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.init(5v.class, 98);
                        5v.b = dev.krypton.d.a(1522319067723476159L, 7805003401049192989L, MethodHandles.lookup().lookupClass()).a(99962349165993L);
                        5v.o = new Object[109];
                        5v.p = new String[109];
                        5v.b();
                        5v.e = new HashMap<K, V>(13);
                        var11 = 5v.b ^ 59271749586850L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "\u00ea.\u00117\u00b5\u00cc\u00bcT\u001c=\t\u00ac\u008aUDUP\u00bc\u00f4#\u00d0`6\u0006\u0017\u0011\u00fd\u0090\f\u0016#\u00dem\u00de\u0001%\u00cd\u00be\u0082\u00d0\u00d6\u00f6\u00b9C\u00b0=\u00d6\u0092\u0005\u00a9\u00c4U\u0086\u001d*\u0097'\u0000\u008c\u00c1\u009a\u00af\u00bb\u0019%\u00ed\u0018[>\u0082\"\u00fc\u00d9\u00b3\u00df\u009eD\u00d5\u00c2\u0090\u00e7\u0098[\u00eb\u008b\u001eX\u00cc\u0000\u0017O!>+\u00a8\u009b/\u0010v\u00efo\u0080#n\u0001\u00f8\u009djVO 1\u00ac\u00da@[\u00aaH\u00dff,\u0099di\u0081\u0006P\u00b1\u00bb1\u00dda\u0007\u00d5\u0016Z\u0094L\u0098^'\u00e8\u0018wW\u001f\u00e2\u0018\u00c8\u00c9\u0005[\u00a5G\u00a2\u000e\u009b|P'\u0090+z5\u0012l\u00e2\u0085d\u001a\u00d9\u00bd\u007f\tf\u0086eNZ";
                        var19_6 = "\u00ea.\u00117\u00b5\u00cc\u00bcT\u001c=\t\u00ac\u008aUDUP\u00bc\u00f4#\u00d0`6\u0006\u0017\u0011\u00fd\u0090\f\u0016#\u00dem\u00de\u0001%\u00cd\u00be\u0082\u00d0\u00d6\u00f6\u00b9C\u00b0=\u00d6\u0092\u0005\u00a9\u00c4U\u0086\u001d*\u0097'\u0000\u008c\u00c1\u009a\u00af\u00bb\u0019%\u00ed\u0018[>\u0082\"\u00fc\u00d9\u00b3\u00df\u009eD\u00d5\u00c2\u0090\u00e7\u0098[\u00eb\u008b\u001eX\u00cc\u0000\u0017O!>+\u00a8\u009b/\u0010v\u00efo\u0080#n\u0001\u00f8\u009djVO 1\u00ac\u00da@[\u00aaH\u00dff,\u0099di\u0081\u0006P\u00b1\u00bb1\u00dda\u0007\u00d5\u0016Z\u0094L\u0098^'\u00e8\u0018wW\u001f\u00e2\u0018\u00c8\u00c9\u0005[\u00a5G\u00a2\u000e\u009b|P'\u0090+z5\u0012l\u00e2\u0085d\u001a\u00d9\u00bd\u007f\tf\u0086eNZ".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 5v.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "M\u00cf\u00b1X6A\u00feu\u00f8';\u00b1\u0091\u00b0\u00b6\u00d1\u00b5\u00f0\u00fdr_\u00e9V\u0005\u0014\u00c4hX;ciM\u00e6\u00ef\u0005\u0099v2\u0016\u00c5\u0018\u0094a\u00e6\u00ae\u00e1\u00a1t\u00041\u00ca\u00fa\u00f2\u00ce\u00c1\u0011\u00eb\u0085\u00b1c\u00b7\u00e8A:\u0094";
                            var19_6 = "M\u00cf\u00b1X6A\u00feu\u00f8';\u00b1\u0091\u00b0\u00b6\u00d1\u00b5\u00f0\u00fdr_\u00e9V\u0005\u0014\u00c4hX;ciM\u00e6\u00ef\u0005\u0099v2\u0016\u00c5\u0018\u0094a\u00e6\u00ae\u00e1\u00a1t\u00041\u00ca\u00fa\u00f2\u00ce\u00c1\u0011\u00eb\u0085\u00b1c\u00b7\u00e8A:\u0094".length();
                            var16_7 = 40;
                            var15_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = 5v.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                5v.c = var20_3;
                5v.d = new String[6];
                5v.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "5\u00b5\u00da=5T\u00d4v]\u00b7\u00c1\u00d7$%\u00cd\u00e5\u0093bO[R8\u00d3\u0017&\u00d2c$0\u00f8\u00e5\u00d1\u00a2\u00ad\u000f3{\u00fb\u00d4r\u0090\u008d\u001d+D\u00f2Q\u00d5\u00e3r\u000f\u0006#\u00bcM\u0080\f\u00e5\u00a3\u00caF\u00aa\fh";
                var5_15 = "5\u00b5\u00da=5T\u00d4v]\u00b7\u00c1\u00d7$%\u00cd\u00e5\u0093bO[R8\u00d3\u0017&\u00d2c$0\u00f8\u00e5\u00d1\u00a2\u00ad\u000f3{\u00fb\u00d4r\u0090\u008d\u001d+D\u00f2Q\u00d5\u00e3r\u000f\u0006#\u00bcM\u0080\f\u00e5\u00a3\u00caF\u00aa\fh".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "y\u001f21\u0095\u001aA\u00f2\u00b1~\u00a0\u0083o/#\u00b2";
                    var5_15 = "y\u001f21\u0095\u001aA\u00f2\u00b1~\u00a0\u0083o/#\u00b2".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        5v.i = var6_12;
        5v.j = new Integer[10];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3657)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32508))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3658));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18774)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18775)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18776), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18777));
            5v.d[n2] = 5v.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18778)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18779)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18780)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32509))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3659));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18781)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18782)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18783), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3660))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3661))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3662))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5v.class, 3663));
            5v.j[n2] = n3;
        }
        return j[n2];
    }

    private static native int c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18784)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18785)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18786)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18787);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18788);
        objectArray[2] = Long.TYPE;
        5v.p[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18789);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18790);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18791);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18792);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18793);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18794);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18795);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18796);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18797);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18798);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18799);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18800);
        objectArray[14] = Boolean.TYPE;
        5v.p[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18801);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18802);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18803);
        objectArray[17] = Void.TYPE;
        5v.p[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18804);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18805);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18806);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18807);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18808);
        objectArray[22] = Integer.TYPE;
        5v.p[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18809);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18810);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18811);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18812);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18813);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18814);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18815);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18816);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18817);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18818);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18819);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18820);
        objectArray[34] = Float.TYPE;
        5v.p[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18821);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18822);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18823);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18824);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18825);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18826);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18827);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18828);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18829);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18830);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18831);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18832);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18833);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18834);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18835);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18836);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18837);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18838);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18839);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18840);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18841);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18842);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18843);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18844);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18845);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18846);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18847);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18848);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18849);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18850);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18851);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18852);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18853);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18854);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18855);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18856);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18857);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18858);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18859);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18860);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18861);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18862);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18863);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18864);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18865);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18866);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18867);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18868);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18869);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18870);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18871);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18872);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18873);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18874);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18875);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18876);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18877);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18878);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18879);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18880);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18881);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18882);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18883);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18884);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18885);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18886);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18887);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18888);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18889);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18890);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18891);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18892);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18893);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18894);
        Object[] objectArray2 = objectArray;
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18895);
    }

    private static native Class f(long var0, long var2);

    private static native Field c(Class var0, String var1, Class var2);

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 5v.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5v.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5v.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 5v.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5v.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5v.c(clazz3, string2, clazz2)) != null) {
                    5v.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5v.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5v.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18896))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5v.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32510), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18897)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method h(long l, long l2) {
        int n = 5v.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 5v.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5v.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5v.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5v.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18898))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5v.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32511), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5v.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5v.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18899))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5v.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5v.class, 32512), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18900)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18901));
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
            if (c == '\u00f1' || c == 'T' || c == '\u00f2' || c == 'u') {
                field = 5v.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5v.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'j' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18902)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18903)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18904)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5v.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18905)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18906)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5v.class, 18907)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5v.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(5v.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5v.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

