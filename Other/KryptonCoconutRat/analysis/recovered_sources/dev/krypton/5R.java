/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0U;
import dev.krypton.1y;
import dev.krypton.49;
import dev.krypton.4D;
import dev.krypton.4e;
import dev.krypton.5u;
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
import java.util.Optional;
import java.util.regex.PatternSyntaxException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5R
extends 5u {
    private static 5R 1e;
    private static final String 9;
    private static final String 0;
    private static final String 8;
    private static final String 7;
    private 4e 5;
    private 49 3;
    private 49 2;
    private 49 1;
    private 49 6;
    private 49 1o;
    private final 4D 4;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String EnipDCxIjH = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5R(long l) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26768))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26769));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26770))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26771));
        super(l4);
        this.4 = new 4D(l3, (int)5R.c("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2970)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26772)) ^ l)), new String[]{5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2971)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26773)) ^ l)), 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2972)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26774)) ^ l)), 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2973)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26775)) ^ l)), 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2974)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26776)) ^ l)), 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2975)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26777)) ^ l))});
    }

    public static 5R 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26778)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Loose catch block
     */
    public class_2561 4(Object[] objectArray) {
        5R r2;
        CallSite callSite;
        String[] stringArray;
        long l;
        long l2;
        long l3;
        class_2561 class_25612;
        block22: {
            block23: {
                String[][] stringArrayArray;
                class_25612 = (class_2561)objectArray[1];
                l3 = (Long)objectArray[0];
                long l4 = l3 = b ^ l3;
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26779))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26780));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26781))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26782));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26783))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26784));
                long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26785))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26786));
                long l7 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26787))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26788));
                stringArray = 0U.0();
                callSite = 5R.e("\u00c1", (Object)class_25612, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26789)), (long)l3);
                try {
                    r2 = this;
                    if (stringArray != null) break block22;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26791)), (long)l3);
                    objectArray2[0] = l5;
                    if (5R.e("\u00c1", (Object)5R.e("I", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26790)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26792)), (long)l3) == false) break block23;
                }
                catch (PatternSyntaxException patternSyntaxException) {
                    throw 5R.a(patternSyntaxException);
                }
                String[][] stringArrayArray2 = new String[5][];
                String[] stringArray2 = new String[2];
                Object[] objectArray3 = new Object[2];
                objectArray3[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15472);
                objectArray3[0] = l7;
                stringArray2[0] = 5R.e("\u00c1", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26793)), (long)l3);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                stringArray2[1] = 5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26794)), (long)l3), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26795)), (long)l3);
                stringArrayArray2[0] = stringArray2;
                String[] stringArray3 = new String[2];
                stringArray3[0] = 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2976)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26796)) ^ l3));
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l6;
                stringArray3[1] = 5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26797)), (long)l3), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26798)), (long)l3);
                stringArrayArray2[1] = stringArray3;
                String[] stringArray4 = new String[2];
                stringArray4[0] = 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2977)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26799)) ^ l3));
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l6;
                stringArray4[1] = 5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26800)), (long)l3), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26801)), (long)l3);
                stringArrayArray2[2] = stringArray4;
                String[] stringArray5 = new String[2];
                stringArray5[0] = 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2978)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26802)) ^ l3));
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l6;
                stringArray5[1] = 5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26803)), (long)l3), (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26804)), (long)l3);
                stringArrayArray2[3] = stringArray5;
                String[] stringArray6 = new String[2];
                stringArray6[0] = 5R.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2979)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26805)) ^ l3));
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l6;
                stringArray6[1] = 5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26806)), (long)l3), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26807)), (long)l3);
                stringArrayArray2[4] = stringArray6;
                String[][] stringArrayArray3 = stringArrayArray = stringArrayArray2;
                int n = stringArrayArray3.length;
                int n2 = 0;
                while (n2 < n) {
                    String[] stringArray7;
                    block29: {
                        block30: {
                            block24: {
                                CallSite callSite2;
                                String[] stringArray8;
                                block31: {
                                    stringArray8 = stringArrayArray3[n2];
                                    stringArray7 = stringArray;
                                    callSite2 = 5R.e("\u00c1", (Object)5R.e("\u00ed", stringArray8[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26808)), (long)l3), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26809)), (long)l3);
                                    if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26810))) break block29;
                                    if (stringArray7 != null) break block30;
                                    if (5R.e("\u00c1", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26811)), (long)l3) == false) break block24;
                                    break block31;
                                    catch (PatternSyntaxException patternSyntaxException) {
                                        throw 5R.a(patternSyntaxException);
                                    }
                                }
                                try {
                                    block32: {
                                        if (5R.e("\u00c1", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26812)), (long)l3) < true) break block24;
                                        break block32;
                                        catch (PatternSyntaxException patternSyntaxException) {
                                            throw 5R.a(patternSyntaxException);
                                        }
                                    }
                                    Object[] objectArray9 = new Object[5];
                                    objectArray9[4] = stringArray8[1];
                                    objectArray9[3] = (int)5R.e("\u00c1", (Object)callSite2, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26814)), (long)l3);
                                    objectArray9[2] = (int)5R.e("\u00c1", (Object)callSite2, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26813)), (long)l3);
                                    objectArray9[1] = l2;
                                    objectArray9[0] = class_25612;
                                    return 5R.e("\u00c1", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26815)), (long)l3);
                                }
                                catch (PatternSyntaxException patternSyntaxException) {
                                    throw 5R.a(patternSyntaxException);
                                }
                            }
                            ++n2;
                        }
                        stringArray7 = stringArray;
                    }
                    if (stringArray7 == null) continue;
                }
                return class_25612;
            }
            r2 = this;
        }
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l;
        CallSite callSite3 = 5R.e("\u00c1", (Object)5R.e("\u00c1", (Object)5R.e("I", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26816)), (long)l3), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26817)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26818)), (long)l3);
        while (5R.e("\u00c1", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26819)), (long)l3) != false) {
            CallSite callSite4;
            CallSite callSite5;
            block28: {
                block27: {
                    CallSite callSite6;
                    block26: {
                        CallSite callSite7;
                        CallSite callSite8;
                        String string;
                        block25: {
                            string = (String)((Object)5R.e("\u00c1", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26820)), (long)l3));
                            callSite8 = 5R.e("\u00c1", string, (int)5R.c("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2980)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26821)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26822)), (long)l3);
                            try {
                                callSite7 = callSite8;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26823)) < l3 || stringArray != null) break block25;
                                if (callSite7 <= 0) continue;
                            }
                            catch (PatternSyntaxException patternSyntaxException) {
                                throw 5R.a(patternSyntaxException);
                            }
                            callSite7 = callSite8;
                        }
                        try {
                            if (callSite7 >= 5R.e("\u00c1", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26824)), (long)l3) - true) {
                                continue;
                            }
                        }
                        catch (PatternSyntaxException patternSyntaxException) {
                            throw 5R.a(patternSyntaxException);
                        }
                        CallSite callSite9 = 5R.e("\u00c1", string, (int)0, (int)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26825)), (long)l3);
                        callSite5 = 5R.e("\u00c1", string, (int)(callSite8 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26826)), (long)l3);
                        callSite4 = 5R.e("\u00c1", (Object)5R.e("\u00ed", (Object)callSite9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26827)), (long)l3), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26828)), (long)l3);
                        callSite6 = callSite4;
                        if (stringArray != null) break block26;
                        try {
                            block33: {
                                if (5R.e("\u00c1", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26829)), (long)l3) == false) break block27;
                                break block33;
                                catch (PatternSyntaxException patternSyntaxException) {
                                    throw 5R.a(patternSyntaxException);
                                }
                            }
                            callSite6 = callSite4;
                        }
                        catch (PatternSyntaxException patternSyntaxException) {
                            throw 5R.a(patternSyntaxException);
                        }
                    }
                    if (5R.e("\u00c1", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26830)), (long)l3) >= true) break block28;
                }
                if (stringArray == null) continue;
            }
            try {
                Object[] objectArray11 = new Object[5];
                objectArray11[4] = callSite5;
                objectArray11[3] = (int)5R.e("\u00c1", (Object)callSite4, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26832)), (long)l3);
                objectArray11[2] = (int)5R.e("\u00c1", (Object)callSite4, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26831)), (long)l3);
                objectArray11[1] = l2;
                objectArray11[0] = class_25612;
                return 5R.e("\u00c1", (Object)this, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26833)), (long)l3);
            }
            catch (PatternSyntaxException patternSyntaxException) {
                if (stringArray == null) continue;
            }
        }
        return class_25612;
    }

    public String 6(Object[] objectArray) {
        String string;
        block15: {
            5R r2;
            String[] stringArray;
            long l;
            long l2;
            block13: {
                block14: {
                    l2 = (Long)objectArray[0];
                    long l3 = l2 = b ^ l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26834))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26835));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26836))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26837));
                    long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26838))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26839));
                    stringArray = 0U.0();
                    try {
                        try {
                            r2 = this;
                            if (stringArray != null) break block13;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26841)), (long)l2);
                            objectArray2[0] = l4;
                            if (5R.e("\u00c1", (Object)5R.e("I", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26840)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26842)), (long)l2) == false) break block14;
                        }
                        catch (PatternSyntaxException patternSyntaxException) {
                            throw 5R.a(patternSyntaxException);
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        return 5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26843)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26844)), (long)l2);
                    }
                    catch (PatternSyntaxException patternSyntaxException) {
                        throw 5R.a(patternSyntaxException);
                    }
                }
                r2 = this;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            CallSite callSite = 5R.e("\u00c1", (Object)5R.e("\u00c1", (Object)5R.e("I", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26845)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26846)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26847)), (long)l2);
            while (true) {
                block20: {
                    Object object;
                    block18: {
                        String string2;
                        Object object2;
                        block19: {
                            CallSite callSite2;
                            CallSite callSite3;
                            String string3;
                            block16: {
                                block17: {
                                    try {
                                        if (5R.e("\u00c1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26848)), (long)l2) == false) break;
                                        string = (String)((Object)5R.e("\u00c1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26849)), (long)l2));
                                        if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26850)) || stringArray != null) break block15;
                                    }
                                    catch (PatternSyntaxException patternSyntaxException) {
                                        throw 5R.a(patternSyntaxException);
                                    }
                                    string3 = string;
                                    callSite3 = 5R.e("\u00c1", string3, (int)5R.c("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2981)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26851)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26852)), (long)l2);
                                    try {
                                        callSite2 = callSite3;
                                        if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26853)) || stringArray != null) break block16;
                                        if (callSite2 > 0) break block17;
                                    }
                                    catch (PatternSyntaxException patternSyntaxException) {
                                        throw 5R.a(patternSyntaxException);
                                    }
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26854)) >= l2) continue;
                                }
                                try {
                                    object = string3;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26855)) < l2) break block18;
                                    object2 = false;
                                    if (stringArray != null) break block19;
                                    callSite2 = 5R.e("\u00c1", (Object)5R.e("\u00c1", (Object)object, (int)object2, (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26856)), (long)l2), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15473)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26857)), (long)l2);
                                }
                                catch (PatternSyntaxException patternSyntaxException) {
                                    throw 5R.a(patternSyntaxException);
                                }
                            }
                            try {
                                if (callSite2 == false) break block20;
                                string2 = string3;
                                object2 = callSite3 + true;
                            }
                            catch (PatternSyntaxException patternSyntaxException) {
                                throw 5R.a(patternSyntaxException);
                            }
                        }
                        object = 5R.e("\u00c1", string2, (int)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26858)), (long)l2);
                    }
                    return object;
                }
                if (stringArray != null) break;
            }
            string =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15474);
        }
        return string;
    }

    public void 99(Object[] objectArray) {
        5R r2;
        String[] stringArray;
        long l;
        long l2;
        String string;
        long l3;
        block9: {
            block10: {
                l3 = (Long)objectArray[1];
                string = (String)objectArray[0];
                long l4 = l3 = b ^ l3;
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26859))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26860));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26861))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26862));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26863))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26864));
                long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26865))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26866));
                stringArray = 0U.0();
                try {
                    try {
                        r2 = this;
                        if (stringArray != null) break block9;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26868)), (long)l3);
                        objectArray2[0] = l5;
                        if (5R.e("\u00c1", (Object)5R.e("I", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26867)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26869)), (long)l3) == false) break block10;
                    }
                    catch (PatternSyntaxException patternSyntaxException) {
                        throw 5R.a(patternSyntaxException);
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = string;
                    objectArray3[0] = l6;
                    5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26870)), (long)l3), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26871)), (long)l3);
                    return;
                }
                catch (PatternSyntaxException patternSyntaxException) {
                    throw 5R.a(patternSyntaxException);
                }
            }
            r2 = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        CallSite callSite = 5R.e("\u00c1", (Object)5R.e("I", (Object)r2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26872)), (long)l3), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26873)), (long)l3);
        for (int i = 0; i < 5R.e("\u00c1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26874)), (long)l3); ++i) {
            CallSite callSite2;
            CallSite callSite3;
            block11: {
                block12: {
                    callSite3 = 5R.e("\u00c1", (String)((Object)5R.e("\u00c1", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26875)), (long)l3)), (int)5R.c("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2982)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26876)) ^ l3)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26877)), (long)l3);
                    try {
                        callSite2 = callSite3;
                        if (l3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26878)) || stringArray != null) break block11;
                        if (callSite2 > 0) break block12;
                    }
                    catch (PatternSyntaxException patternSyntaxException) {
                        throw 5R.a(patternSyntaxException);
                    }
                    if (l3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26879))) continue;
                }
                callSite2 = 5R.e("\u00c1", (Object)5R.e("\u00c1", (String)((Object)5R.e("\u00c1", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26880)), (long)l3)), (int)0, (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26881)), (long)l3), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15475)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26882)), (long)l3);
            }
            try {
                if (callSite2 == false) continue;
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l;
                objectArray5[1] = 5R.e("\u00c1", (Object)5R.e("\u00c1", (Object)5R.e("\u00c1", (Object)new StringBuilder(), (Object)5R.e("\u00c1", (String)((Object)5R.e("\u00c1", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26884)), (long)l3)), (int)0, (int)(callSite3 + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26885)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26886)), (long)l3), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26887)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26888)), (long)l3);
                objectArray5[0] = i;
                5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26883)), (long)l3), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26889)), (long)l3);
                return;
            }
            catch (PatternSyntaxException patternSyntaxException) {
                throw 5R.a(patternSyntaxException);
            }
        }
    }

    private class_5250 2(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        ArrayList arrayList;
        long l;
        long l2;
        block6: {
            block5: {
                Object object;
                block4: {
                    class_2561 class_25612 = (class_2561)objectArray[0];
                    l2 = (Long)objectArray[1];
                    int n = (Integer)objectArray[2];
                    long l3 = l2 = b ^ l2;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26890))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26891));
                    l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26892))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26893));
                    arrayList = new ArrayList();
                    String[] stringArray = 0U.0();
                    5R.e("\u00c1", (Object)class_25612, (arg_0, arg_1) -> 5R.5(l4, arrayList, arg_0, arg_1), (Object)5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26894)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26895)), (long)l2);
                    String[] stringArray2 = stringArray;
                    callSite2 = 5R.e("\u00c1", (Object)5R.e("\u00ed", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26896)), (long)l2), (Object)5R.e("\u00c1", (Object)class_25612, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26897)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26898)), (long)l2);
                    try {
                        try {
                            object = this;
                            if (stringArray2 != null) break block4;
                            Object[] objectArray2 = new Object[5];
                            objectArray2[4] = (int)5R.e("\u00ed", (int)n, (int)5R.e("\u00c1", arrayList, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26899)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26900)), (long)l2);
                            objectArray2[3] = 0;
                            objectArray2[2] = l;
                            objectArray2[1] = arrayList;
                            objectArray2[0] = callSite2;
                            5R.e("\u00c1", (Object)object, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26901)), (long)l2);
                            if (n >= 5R.e("\u00c1", arrayList, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26902)), (long)l2)) break block5;
                        }
                        catch (PatternSyntaxException patternSyntaxException) {
                            throw 5R.a(patternSyntaxException);
                        }
                        object = 5R.e("\u00c1", arrayList, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26903)), (long)l2);
                    }
                    catch (PatternSyntaxException patternSyntaxException) {
                        throw 5R.a(patternSyntaxException);
                    }
                }
                callSite = 5R.e("\u00c1", (Object)((1y)object), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26904)), (long)l2);
                break block6;
            }
            callSite = 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26905)), (long)l2);
        }
        CallSite callSite3 = callSite;
        5R.e("\u00c1", (Object)callSite2, (Object)5R.e("\u00c1", (Object)5R.e("\u00ed", (String)objectArray[4], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26906)), (long)l2), (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26907)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26908)), (long)l2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = (int)5R.e("\u00c1", arrayList, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26911)), (long)l2);
        objectArray3[3] = (int)5R.e("\u00ed", (int)((Integer)objectArray[3]), (int)5R.e("\u00c1", arrayList, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26909)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26910)), (long)l2);
        objectArray3[2] = l;
        objectArray3[1] = arrayList;
        objectArray3[0] = callSite2;
        5R.e("\u00c1", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26912)), (long)l2);
        return callSite2;
    }

    private void 5K(Object[] objectArray) {
        block10: {
            int n = (Integer)objectArray[4];
            long l = (Long)objectArray[2];
            class_5250 class_52502 = (class_5250)objectArray[0];
            List list = (List)objectArray[1];
            int n2 = (Integer)objectArray[3];
            l = b ^ l;
            String[] stringArray = 0U.0();
            try {
                if (n2 >= n) {
                    return;
                }
            }
            catch (PatternSyntaxException patternSyntaxException) {
                throw 5R.a(patternSyntaxException);
            }
            StringBuilder stringBuilder = new StringBuilder();
            CallSite callSite = 5R.e("\u00c1", (Object)((1y)((Object)5R.e("\u00c1", (Object)list, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26913)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26914)), (long)l);
            int n3 = n2;
            while (n3 < n) {
                String[] stringArray2;
                block11: {
                    block12: {
                        1y y;
                        block13: {
                            y = (1y)((Object)5R.e("\u00c1", (Object)list, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26915)), (long)l));
                            try {
                                try {
                                    stringArray2 = stringArray;
                                    if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26916))) {
                                        if (stringArray2 != null) break block10;
                                        stringArray2 = stringArray;
                                    }
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26917)) < l) break block11;
                                    if (stringArray2 != null) break block12;
                                }
                                catch (PatternSyntaxException patternSyntaxException) {
                                    throw 5R.a(patternSyntaxException);
                                }
                                if (5R.e("\u00c1", (Object)5R.e("\u00c1", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26918)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26919)), (long)l) != false) break block13;
                            }
                            catch (PatternSyntaxException patternSyntaxException) {
                                throw 5R.a(patternSyntaxException);
                            }
                            5R.e("\u00c1", (Object)class_52502, (Object)5R.e("\u00c1", (Object)5R.e("\u00ed", (Object)5R.e("\u00c1", (Object)stringBuilder, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26920)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26921)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26922)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26923)), (long)l);
                            stringBuilder = new StringBuilder();
                            callSite = 5R.e("\u00c1", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26924)), (long)l);
                        }
                        5R.e("\u00c1", (Object)stringBuilder, (char)5R.e("\u00c1", (Object)y, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26925)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26926)), (long)l);
                        ++n3;
                    }
                    stringArray2 = stringArray;
                }
                if (stringArray2 == null) continue;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26927)) >= l) {
                5R.e("\u00c1", (Object)class_52502, (Object)5R.e("\u00c1", (Object)5R.e("\u00ed", (Object)5R.e("\u00c1", (Object)stringBuilder, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26928)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26929)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26930)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26931)), (long)l);
            }
        }
    }

    public static void 4(CallbackInfoReturnable callbackInfoReturnable) {
        block10: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            long l2;
            block11: {
                String[] stringArray;
                long l3;
                block9: {
                    long l4 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26932));
                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26933))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26934));
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26935))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26936));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26937))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26938));
                    stringArray = 0U.0();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    callSite2 = 5R.e("\u00ed", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26939)), (long)l2);
                    try {
                        callSite = callSite2;
                        if (stringArray != null) break block9;
                        if (callSite == null) break block10;
                    }
                    catch (PatternSyntaxException patternSyntaxException) {
                        throw 5R.a(patternSyntaxException);
                    }
                    callSite = callSite2;
                }
                try {
                    try {
                        if (stringArray != null) break block11;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        if (5R.e("\u00c1", (Object)callSite, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26940)), (long)l2) == false) break block10;
                    }
                    catch (PatternSyntaxException patternSyntaxException) {
                        throw 5R.a(patternSyntaxException);
                    }
                    callSite = 5R.e("\u00c1", (Object)callbackInfoReturnable, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26941)), (long)l2);
                }
                catch (PatternSyntaxException patternSyntaxException) {
                    throw 5R.a(patternSyntaxException);
                }
            }
            class_5250 class_52502 = (class_5250)callSite;
            Object[] objectArray = new Object[2];
            objectArray[1] = class_52502;
            objectArray[0] = l;
            CallSite callSite3 = 5R.e("\u00c1", (Object)callSite2, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26942)), (long)l2);
            try {
                if (callSite3 != class_52502) {
                    5R.e("\u00c1", (Object)callbackInfoReturnable, (Object)((class_5250)callSite3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26943)), (long)l2);
                }
            }
            catch (PatternSyntaxException patternSyntaxException) {
                throw 5R.a(patternSyntaxException);
            }
        }
    }

    private static Optional 5(long l, List list, class_2583 class_25832, String string) {
        l = b ^ l;
        CallSite callSite = 5R.e("\u00c1", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26944)), (long)l);
        int n = ((CallSite)callSite).length;
        String[] stringArray = 0U.0();
        for (int i = 0; i < n; ++i) {
            CallSite callSite2 = callSite[i];
            5R.e("\u00c1", (Object)list, (Object)new 1y((char)callSite2, class_25832), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26945)), (long)l);
            if (stringArray == null) continue;
        }
        return 5R.e("\u00ed", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26946)), (long)l);
    }

    private Boolean 7(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26947))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26948));
        Object[] objectArray = new Object[2];
        objectArray[1] = 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26950)), (long)l);
        objectArray[0] = l2;
        return 5R.e("\u00ed", (boolean)5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26949)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26951)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26952)), (long)l);
    }

    private Boolean 8(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26953))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26954));
        Object[] objectArray = new Object[2];
        objectArray[1] = 5R.e("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26956)), (long)l);
        objectArray[0] = l2;
        return 5R.e("\u00ed", (boolean)5R.e("\u00c1", (Object)5R.e("I", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26955)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26957)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26958)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.init(5R.class, 91);
                        5R.b = dev.krypton.d.a(7103530859614797783L, 6935962539375819964L, MethodHandles.lookup().lookupClass()).a(39857528663863L);
                        5R.o = new Object[106];
                        5R.p = new String[106];
                        5R.b();
                        5R.e = new HashMap<K, V>(13);
                        var11 = 5R.b ^ 91624050379137L;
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
                        var20_3 = new String[18];
                        var18_4 = 0;
                        var17_5 = "\u00edUm\u000b\u009c\u0004#\u009c\u0002\u009f\u00df\u000be\u00ca\u0010\u00dc\u0016#\u00da\u009b\u0012@\u000b\u00e8 [\u00cfj3\u00ce\u00ddEc\u009f\u00bb\u0093\t\u0090\u0003\u00fc\u00d0P\u00a4r\u0011\u00ea\u00ae\u00ac7\u0017\u00f5\u00a8\u00b5\u00e7U|\u00af\u0018Lj\u00e0&\u00cfp\u0089\u00beB\u00b3\u00d3T\u0082*wf2\u00fa\u0084\u009e\u0099\u00bc(Y\u0018\u00bao\u009b\u00b0\u0082\u008d\u00eaN\u00885/I\u00f8\r^7\u0004\u00eb\u00cdg2\u0088Y\u007f \u00f5}\u00e8\u00dc\u0015\u00e1{\u0084\u00a3v\u0010\u0086\u00bas\u001a\u00a8\u00b1*\u00fc^u[Z\u00c5;?G\u00803\u00db\u0010\u00f5\u0018\u00a3\u00e4*:\u00a5Q\r\u0096\u00b2\u00a7\u00f6\u00a1\u001a\u0014\u009eh\u00fe\u00f2\u0094\u000f%{\u00a3a \u00ab\u00e6r\u00c2\u00af\u00ad\u00bd\u00b1\u009b\u00e5\u009f\u00b4\u00b0\u00c6{\u00077\u00b6`\u00b4B\u00cb\u00b6C9~\u0088N\b\u00ce1?\u0010\u00da\u009c\u00000\u00c4\u00ff\u00d6SRV\u0002\u00f3\t\u00d4G<\u0010\u00c9|\u0012 \u001aHD\b\u0001>\u00ce\u008da\u00fes\u00bc \u0092\u00f5\u00dc xB\u0001\u0019]\u00a0\u00d1\u00ad\u0004C\u0010\u00b5\u00d3\u0013\u00f5\u00bd\u008fg\u00e1\u0091\u00ee\u00f4\u009a\u0018>\u007f+\u00d6\u0010\u00fc\u00b5,+\u00d9(\u00f0H\u00b38\u0001\u008f+\u00b5\u00b6\u0007(\u00b4:%O\u009a\u00d4\u001541NW\u00e2\u00fa\u00a6\u00b3uy{\u00cf'P\u00d9I\u0001\u00a6\u00007d\u00f0\u007f$\u00f1\u0007\u00d0\u00b9P\u001f\u00d5g\u00c7\u0010\u0096\u00b3Q\u008d\u00ae\u00dc\u0001\u0096\u00ce\u0016\u00e8\u00a8\u00admh\u0097 \u00ad\u00ab\u0006c`\u0005K<\u008cx\u00ea\u00bf\u008aW]\u0088\u008ao\u00a7\u00f7J:\u00f6\u0002\u00bfc\u00f5\rF\u00bb\u00a4& \u0086\"3\u0081\u0082U\u00cf\u00bd]$D\u00af2\u00b4u\u00ca\u009b\fc\u00b2P>j\u00f0\u00f1\u00f0\u00ec\"\u000f\u0085\u00d4\u0084\u0018\u00d0V\bG\u0089\u0011\u0015\u0004'\u00e0pBU\u0091\u00e1\u00d7h\u00a8\u00f6'?\u00be4\u00d7";
                        var19_6 = "\u00edUm\u000b\u009c\u0004#\u009c\u0002\u009f\u00df\u000be\u00ca\u0010\u00dc\u0016#\u00da\u009b\u0012@\u000b\u00e8 [\u00cfj3\u00ce\u00ddEc\u009f\u00bb\u0093\t\u0090\u0003\u00fc\u00d0P\u00a4r\u0011\u00ea\u00ae\u00ac7\u0017\u00f5\u00a8\u00b5\u00e7U|\u00af\u0018Lj\u00e0&\u00cfp\u0089\u00beB\u00b3\u00d3T\u0082*wf2\u00fa\u0084\u009e\u0099\u00bc(Y\u0018\u00bao\u009b\u00b0\u0082\u008d\u00eaN\u00885/I\u00f8\r^7\u0004\u00eb\u00cdg2\u0088Y\u007f \u00f5}\u00e8\u00dc\u0015\u00e1{\u0084\u00a3v\u0010\u0086\u00bas\u001a\u00a8\u00b1*\u00fc^u[Z\u00c5;?G\u00803\u00db\u0010\u00f5\u0018\u00a3\u00e4*:\u00a5Q\r\u0096\u00b2\u00a7\u00f6\u00a1\u001a\u0014\u009eh\u00fe\u00f2\u0094\u000f%{\u00a3a \u00ab\u00e6r\u00c2\u00af\u00ad\u00bd\u00b1\u009b\u00e5\u009f\u00b4\u00b0\u00c6{\u00077\u00b6`\u00b4B\u00cb\u00b6C9~\u0088N\b\u00ce1?\u0010\u00da\u009c\u00000\u00c4\u00ff\u00d6SRV\u0002\u00f3\t\u00d4G<\u0010\u00c9|\u0012 \u001aHD\b\u0001>\u00ce\u008da\u00fes\u00bc \u0092\u00f5\u00dc xB\u0001\u0019]\u00a0\u00d1\u00ad\u0004C\u0010\u00b5\u00d3\u0013\u00f5\u00bd\u008fg\u00e1\u0091\u00ee\u00f4\u009a\u0018>\u007f+\u00d6\u0010\u00fc\u00b5,+\u00d9(\u00f0H\u00b38\u0001\u008f+\u00b5\u00b6\u0007(\u00b4:%O\u009a\u00d4\u001541NW\u00e2\u00fa\u00a6\u00b3uy{\u00cf'P\u00d9I\u0001\u00a6\u00007d\u00f0\u007f$\u00f1\u0007\u00d0\u00b9P\u001f\u00d5g\u00c7\u0010\u0096\u00b3Q\u008d\u00ae\u00dc\u0001\u0096\u00ce\u0016\u00e8\u00a8\u00admh\u0097 \u00ad\u00ab\u0006c`\u0005K<\u008cx\u00ea\u00bf\u008aW]\u0088\u008ao\u00a7\u00f7J:\u00f6\u0002\u00bfc\u00f5\rF\u00bb\u00a4& \u0086\"3\u0081\u0082U\u00cf\u00bd]$D\u00af2\u00b4u\u00ca\u009b\fc\u00b2P>j\u00f0\u00f1\u00f0\u00ec\"\u000f\u0085\u00d4\u0084\u0018\u00d0V\bG\u0089\u0011\u0015\u0004'\u00e0pBU\u0091\u00e1\u00d7h\u00a8\u00f6'?\u00be4\u00d7".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = 5R.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "7\u0090m\u0013\u00a3\u00f5\u0089\u00ce`\u008cP\u008b\u00a3`\u0092B \u00b8\u007f0\u00cf8\u00e2\u0017\u00b1\u00a0\u00b2v\u00eb\u0015\u00eaI`v\u0003\u00f7\u00ac\u00e3N\u0005t\u00fb\u00f7\u0086\u00f6\u008c\u008dr2";
                            var19_6 = "7\u0090m\u0013\u00a3\u00f5\u0089\u00ce`\u008cP\u008b\u00a3`\u0092B \u00b8\u007f0\u00cf8\u00e2\u0017\u00b1\u00a0\u00b2v\u00eb\u0015\u00eaI`v\u0003\u00f7\u00ac\u00e3N\u0005t\u00fb\u00f7\u0086\u00f6\u008c\u008dr2".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = 5R.a(var21_9).intern();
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
                5R.c = var20_3;
                5R.d = new String[18];
                5R.8 = 5R.a("h", (int)20714, (long)(8149754161003803174L ^ var11));
                5R.9 = 5R.a("h", (int)2448, (long)(8545538355865643858L ^ var11));
                5R.0 = 5R.a("h", (int)8681, (long)(3468744450324644653L ^ var11));
                5R.7 = 5R.a("h", (int)25810, (long)(4377083769287869969L ^ var11));
                5R.k = new HashMap<K, V>(13);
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
                var6_12 = new long[12];
                var3_13 = 0;
                var4_14 = "\u00d9\u001bpbt\u0090\u008d\u00acu\u0088\u00d9\u00a7 \u0001\u00d4\u0080+V\u00c3X\u0004!\u00fe\u0019\u0088e\u008a\u0094bL\u007f\u009f\u0017\u0006Z\u00d8\u00d7\u00bfy\u001dj\u0017d\u00d6\u00bc]\u00af\u00ed\u009a\u008d\u00f2\u00c8\u0080\u00c9)b\u00acb\u00e5|g\u00ea\u0094o\u00f4\u001f\u00e0\u00a4\u00d3Cb\u00ce\u00b9\u00fa\u009f\u00d0\u00cb`pz";
                var5_15 = "\u00d9\u001bpbt\u0090\u008d\u00acu\u0088\u00d9\u00a7 \u0001\u00d4\u0080+V\u00c3X\u0004!\u00fe\u0019\u0088e\u008a\u0094bL\u007f\u009f\u0017\u0006Z\u00d8\u00d7\u00bfy\u001dj\u0017d\u00d6\u00bc]\u00af\u00ed\u009a\u008d\u00f2\u00c8\u0080\u00c9)b\u00acb\u00e5|g\u00ea\u0094o\u00f4\u001f\u00e0\u00a4\u00d3Cb\u00ce\u00b9\u00fa\u009f\u00d0\u00cb`pz".length();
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
lbl86:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "`\u00f1H\u00d8\u00dd\u00c1v\u00bf\u00d4!\u0094\u0006\u00d6\u00ca9\u00ae";
                    var5_15 = "`\u00f1H\u00d8\u00dd\u00c1v\u00bf\u00d4!\u0094\u0006\u00d6\u00ca9\u00ae".length();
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
lbl99:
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
lbl112:
                // 1 sources

                ** continue;
            }
        }
        5R.i = var6_12;
        5R.j = new Integer[12];
    }

    private static PatternSyntaxException a(PatternSyntaxException patternSyntaxException) {
        return patternSyntaxException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2983)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26959))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2984));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15476)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15477)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15478), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15479));
            5R.d[n2] = 5R.a(((Cipher)objectArray[0]).doFinal(byArray2));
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15480)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15481)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15482)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26960))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2985));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15483)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15484)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15485), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2986))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2987))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2988))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5R.class, 2989));
            5R.j[n2] = n3;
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15486)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15487)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15488)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 61;
            case 2 -> 2;
            case 3 -> 21;
            case 4 -> 13;
            case 5 -> 17;
            case 6 -> 60;
            case 7 -> 11;
            case 8 -> 59;
            case 9 -> 25;
            case 10 -> 47;
            case 11 -> 58;
            case 12 -> 28;
            case 13 -> 1;
            case 14 -> 63;
            case 15 -> 48;
            case 16 -> 41;
            case 17 -> 42;
            case 18 -> 32;
            case 19 -> 62;
            case 20 -> 52;
            case 21 -> 4;
            case 22 -> 35;
            case 23 -> 5;
            case 24 -> 18;
            case 25 -> 0;
            case 26 -> 19;
            case 27 -> 12;
            case 28 -> 14;
            case 29 -> 53;
            case 30 -> 34;
            case 31 -> 57;
            case 32 -> 23;
            case 33 -> 33;
            case 34 -> 51;
            case 35 -> 55;
            case 36 -> 43;
            case 37 -> 9;
            case 38 -> 8;
            case 39 -> 49;
            case 40 -> 37;
            case 41 -> 27;
            case 42 -> 45;
            case 43 -> 29;
            case 44 -> 46;
            case 45 -> 10;
            case 46 -> 44;
            case 47 -> 7;
            case 48 -> 22;
            case 49 -> 54;
            case 50 -> 50;
            case 51 -> 40;
            case 52 -> 36;
            case 53 -> 39;
            case 54 -> 6;
            case 55 -> 16;
            case 56 -> 56;
            case 57 -> 15;
            case 58 -> 30;
            case 59 -> 31;
            case 60 -> 38;
            case 61 -> 20;
            case 62 -> 24;
            default -> 26;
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
        5R.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15489);
        objectArray[1] = Integer.TYPE;
        5R.p[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15490);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15491);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15492);
        objectArray[4] = Boolean.TYPE;
        5R.p[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15493);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15494);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15495);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15496);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15497);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15498);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15499);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15500);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15501);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15502);
        objectArray[14] = Void.TYPE;
        5R.p[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15503);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15504);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15505);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15506);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15507);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15508);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15509);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15510);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15511);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15512);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15513);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15514);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15515);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15516);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15517);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15518);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15519);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15520);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15521);
        objectArray[33] = Character.TYPE;
        5R.p[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15522);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15523);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15524);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15525);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15526);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15527);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15528);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15529);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15530);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15531);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15532);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15533);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15534);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15535);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15536);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15537);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15538);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15539);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15540);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15541);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15542);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15543);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15544);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15545);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15546);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15547);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15548);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15549);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15550);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15551);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15552);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15553);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15554);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15555);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15556);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15557);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15558);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15559);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15560);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15561);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15562);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15563);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15564);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15565);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15566);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15567);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15568);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15569);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15570);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15571);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15572);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15573);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15574);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15575);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15576);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15577);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15578);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15579);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15580);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15581);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15582);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15583);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15584);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15585);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15586);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15587);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15588);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15589);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15590);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15591);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15592);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15593);
        Object[] objectArray2 = objectArray;
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15594);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5R.e(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                5R.o[n] = clazz = Class.forName(p[n]);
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
        Field field = 5R.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5R.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5R.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 5R.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5R.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5R.c(clazz3, string2, clazz2)) != null) {
                    5R.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5R.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5R.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15595))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5R.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26961), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15596)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5R.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5R.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5R.e(l, l2);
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
                clazz3 = 5R.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5R.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5R.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5R.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15597))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5R.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26962), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5R.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5R.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15598))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5R.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5R.class, 26963), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15599)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15600));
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
            if (c == 'I' || c == 'B' || c == 't' || c == '\u00e3') {
                field = 5R.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5R.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ed' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15601)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15602)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15603)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5R.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15604)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15605)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5R.class, 15606)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5R.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(5R.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5R.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

