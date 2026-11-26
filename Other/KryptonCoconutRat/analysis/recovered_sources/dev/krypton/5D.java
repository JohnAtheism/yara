/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2v;
import dev.krypton.3T;
import dev.krypton.4Y;
import dev.krypton.4a;
import dev.krypton.4h;
import dev.krypton.4j;
import dev.krypton.5p;
import dev.krypton.5u;
import dev.krypton.9J;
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
import net.minecraft.class_1642;
import net.minecraft.class_1657;
import net.minecraft.class_1819;
import net.minecraft.class_3966;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5D
extends 5u {
    private 4j 3l;
    private 4Y 2;
    private 4j 8;
    private 4j 5;
    private 4j 4;
    private 4j 3N;
    private 4j 6;
    private 4j 1;
    private 4j 0;
    private 4h 3;
    private int 85;
    private 5p 9;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String DlJlKlJiPB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5D(int n, char c, short s) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)s << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22607))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22608));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    private boolean 9(Object[] objectArray) {
        Object object;
        block6: {
            block7: {
                boolean bl;
                block9: {
                    block8: {
                        long l = (Long)objectArray[0];
                        long l2 = l = b ^ l;
                        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22609))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22610));
                        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22611))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22612));
                        0Z[] zArray = 9J.5();
                        try {
                            try {
                                try {
                                    object = 5D.c("z", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22613)), (long)l), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22614)), (long)l);
                                    if (zArray == null) break block6;
                                    if (object == false) break block7;
                                }
                                catch (2Q q) {
                                    throw 5D.a(q);
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l3;
                                if (5D.c("z", (Object)5D.c("z", (Object)5D.c("u", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22615)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22616)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22617)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22618)), (long)l) != 5D.c("z", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22619)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22620)), (long)l)) break block8;
                            }
                            catch (2Q q) {
                                throw 5D.a(q);
                            }
                            bl = true;
                            break block9;
                        }
                        catch (2Q q) {
                            throw 5D.a(q);
                        }
                    }
                    bl = false;
                }
                return bl;
            }
            object = true;
        }
        return (boolean)object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 0(4a a2) {
        5D d2;
        long l;
        long l2;
        block165: {
            CallSite callSite;
            long l3;
            block166: {
                Object object;
                0Z[] zArray;
                block160: {
                    long l4;
                    block164: {
                        block161: {
                            class_1657 class_16572;
                            long l5;
                            block162: {
                                block163: {
                                    CallSite callSite2;
                                    long l6;
                                    block158: {
                                        block159: {
                                            Object object2;
                                            block157: {
                                                block155: {
                                                    block156: {
                                                        CallSite callSite3;
                                                        block154: {
                                                            5D d3;
                                                            block148: {
                                                                block149: {
                                                                    CallSite callSite4;
                                                                    block150: {
                                                                        CallSite callSite5;
                                                                        block152: {
                                                                            block153: {
                                                                                block146: {
                                                                                    block147: {
                                                                                        CallSite callSite6;
                                                                                        block144: {
                                                                                            block143: {
                                                                                                5D d4;
                                                                                                block141: {
                                                                                                    block142: {
                                                                                                        block139: {
                                                                                                            block140: {
                                                                                                                long l7;
                                                                                                                block137: {
                                                                                                                    block138: {
                                                                                                                        block135: {
                                                                                                                            block136: {
                                                                                                                                block133: {
                                                                                                                                    block134: {
                                                                                                                                        long l8 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22621));
                                                                                                                                        l5 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22622))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22623));
                                                                                                                                        l3 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22624))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22625));
                                                                                                                                        l4 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22626))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22627));
                                                                                                                                        l = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22628))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22629));
                                                                                                                                        l7 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22630))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22631));
                                                                                                                                        l6 = (l8 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22632))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22633));
                                                                                                                                        zArray = 9J.5();
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                d4 = this;
                                                                                                                                                if (zArray == null) break block133;
                                                                                                                                                if (5D.c("u", (Object)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22634)), (long)l2) <= 0) break block134;
                                                                                                                                            }
                                                                                                                                            catch (2Q q) {
                                                                                                                                                throw 5D.a(q);
                                                                                                                                            }
                                                                                                                                            5D d5 = this;
                                                                                                                                            5D.c("\u00c2", (Object)d5, (int)(5D.c("u", (Object)d5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22635)), (long)l2) - true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22636)), (long)l2);
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        catch (2Q q) {
                                                                                                                                            throw 5D.a(q);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    d4 = this;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (zArray == null) break block135;
                                                                                                                                        if (5D.c("u", (Object)5D.c("u", (Object)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22637)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22638)), (long)l2) == null) break block136;
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                    catch (2Q q) {
                                                                                                                                        throw 5D.a(q);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                catch (2Q q) {
                                                                                                                                    throw 5D.a(q);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            d4 = this;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (zArray == null) break block137;
                                                                                                                                if (5D.c("u", (Object)5D.c("u", (Object)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22639)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22640)), (long)l2) != null) break block138;
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            catch (2Q q) {
                                                                                                                                throw 5D.a(q);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 5D.a(q);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    d4 = this;
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (zArray == null) break block139;
                                                                                                                        Object[] objectArray = new Object[1];
                                                                                                                        objectArray[0] = l7;
                                                                                                                        if (5D.c("z", (Object)d4, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22641)), (long)l2) != false) break block140;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 5D.a(q);
                                                                                                                    }
                                                                                                                }
                                                                                                                catch (2Q q) {
                                                                                                                    throw 5D.a(q);
                                                                                                                }
                                                                                                            }
                                                                                                            d4 = this;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (zArray == null) break block141;
                                                                                                                        if (5D.c("z", (Object)5D.c("u", (Object)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22642)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22643)), (long)l2) == false) break block142;
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 5D.a(q);
                                                                                                                    }
                                                                                                                    callSite6 = 5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22644)), (long)l2);
                                                                                                                    if (zArray == null) break block143;
                                                                                                                }
                                                                                                                catch (2Q q) {
                                                                                                                    throw 5D.a(q);
                                                                                                                }
                                                                                                                if (5D.c("\u00ed", (long)5D.c("z", (Object)5D.c("z", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22645)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22646)), (long)l2), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22647)), (long)l2) == true) break block142;
                                                                                                                return;
                                                                                                            }
                                                                                                            catch (2Q q) {
                                                                                                                throw 5D.a(q);
                                                                                                            }
                                                                                                        }
                                                                                                        catch (2Q q) {
                                                                                                            throw 5D.a(q);
                                                                                                        }
                                                                                                    }
                                                                                                    d4 = this;
                                                                                                }
                                                                                                callSite6 = 5D.c("u", (Object)d4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22648)), (long)l2);
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    block145: {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (zArray == null) break block144;
                                                                                                                                    if (5D.c("z", (Object)5D.c("z", (Object)5D.c("z", (Object)5D.c("z", (Object)5D.c("u", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22649)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22650)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22651)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22652)), (long)l2), (Object)5D.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22653)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22654)), (long)l2) != false) break block145;
                                                                                                                                }
                                                                                                                                catch (2Q q) {
                                                                                                                                    throw 5D.a(q);
                                                                                                                                }
                                                                                                                                callSite6 = 5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22655)), (long)l2);
                                                                                                                                if (zArray == null) break block144;
                                                                                                                            }
                                                                                                                            catch (2Q q) {
                                                                                                                                throw 5D.a(q);
                                                                                                                            }
                                                                                                                            if (5D.c("z", (Object)5D.c("z", (Object)5D.c("z", (Object)5D.c("z", (Object)5D.c("u", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22656)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22657)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22658)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22659)), (long)l2), (Object)5D.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22660)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22661)), (long)l2) != false) break block145;
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 5D.a(q);
                                                                                                                        }
                                                                                                                        callSite6 = 5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22662)), (long)l2);
                                                                                                                        if (zArray == null) break block144;
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 5D.a(q);
                                                                                                                    }
                                                                                                                    if (5D.c("z", (Object)5D.c("z", (Object)5D.c("u", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22663)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22664)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22665)), (long)l2) instanceof class_1819) break block145;
                                                                                                                }
                                                                                                                catch (2Q q) {
                                                                                                                    throw 5D.a(q);
                                                                                                                }
                                                                                                                d3 = this;
                                                                                                                if (zArray == null) break block146;
                                                                                                            }
                                                                                                            catch (2Q q) {
                                                                                                                throw 5D.a(q);
                                                                                                            }
                                                                                                            if (!(5D.c("z", (Object)5D.c("z", (Object)5D.c("u", (Object)5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22666)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22667)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22668)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22669)), (long)l2) instanceof class_1819)) break block147;
                                                                                                        }
                                                                                                        catch (2Q q) {
                                                                                                            throw 5D.a(q);
                                                                                                        }
                                                                                                    }
                                                                                                    d3 = this;
                                                                                                    if (zArray == null) break block146;
                                                                                                }
                                                                                                catch (2Q q) {
                                                                                                    throw 5D.a(q);
                                                                                                }
                                                                                                callSite6 = 5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22670)), (long)l2);
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 5D.a(q);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            if (5D.c("\u00ed", (long)5D.c("z", (Object)5D.c("z", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22671)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22672)), (long)l2), (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22673)), (long)l2) == true) {
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5D.a(q);
                                                                                        }
                                                                                    }
                                                                                    d3 = this;
                                                                                }
                                                                                try {
                                                                                    block151: {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (zArray == null) break block148;
                                                                                                                            if (5D.c("z", (Object)5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22674)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22675)), (long)l2) != false) break block149;
                                                                                                                        }
                                                                                                                        catch (2Q q) {
                                                                                                                            throw 5D.a(q);
                                                                                                                        }
                                                                                                                        callSite4 = 5D.c("u", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22676)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22677)), (long)l2);
                                                                                                                        if (zArray == null) break block150;
                                                                                                                    }
                                                                                                                    catch (2Q q) {
                                                                                                                        throw 5D.a(q);
                                                                                                                    }
                                                                                                                    if (5D.c("z", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22678)), (long)l2) != false) break block151;
                                                                                                                }
                                                                                                                catch (2Q q) {
                                                                                                                    throw 5D.a(q);
                                                                                                                }
                                                                                                                callSite5 = 5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22679)), (long)l2);
                                                                                                                if (zArray == null) break block152;
                                                                                                            }
                                                                                                            catch (2Q q) {
                                                                                                                throw 5D.a(q);
                                                                                                            }
                                                                                                            if (!(5D.c("u", (Object)5D.c("z", (Object)5D.c("u", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22680)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22681)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22682)), (long)l2) > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5D.class, 1908)))) break block151;
                                                                                                        }
                                                                                                        catch (2Q q) {
                                                                                                            throw 5D.a(q);
                                                                                                        }
                                                                                                        d3 = this;
                                                                                                        if (zArray == null) break block153;
                                                                                                    }
                                                                                                    catch (2Q q) {
                                                                                                        throw 5D.a(q);
                                                                                                    }
                                                                                                    if (5D.c("z", (Object)5D.c("u", (Object)5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22683)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22684)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22685)), (long)l2) != false) break block151;
                                                                                                }
                                                                                                catch (2Q q) {
                                                                                                    throw 5D.a(q);
                                                                                                }
                                                                                                callSite4 = 5D.c("u", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22686)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22687)), (long)l2);
                                                                                                if (zArray == null) break block150;
                                                                                            }
                                                                                            catch (2Q q) {
                                                                                                throw 5D.a(q);
                                                                                            }
                                                                                            if (5D.c("z", (Object)5D.c("z", (Object)5D.c("z", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22688)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22689)), (long)l2), (Object)5D.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22690)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22691)), (long)l2) == false) return;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5D.a(q);
                                                                                        }
                                                                                    }
                                                                                    d3 = this;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5D.a(q);
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (zArray == null) break block148;
                                                                                callSite5 = 5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22692)), (long)l2);
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5D.a(q);
                                                                            }
                                                                        }
                                                                        callSite4 = 5D.c("u", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22693)), (long)l2);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (5D.c("z", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22694)), (long)l2) != false) break block149;
                                                                                d3 = this;
                                                                                if (zArray == null) break block148;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5D.a(q);
                                                                            }
                                                                            if (!(5D.c("u", (Object)5D.c("u", (Object)5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22695)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22696)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22697)), (long)l2) <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5D.class, 1909)))) break block149;
                                                                            return;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5D.a(q);
                                                                        }
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5D.a(q);
                                                                    }
                                                                }
                                                                d3 = this;
                                                            }
                                                            callSite = 5D.c("u", (Object)5D.c("u", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22698)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22699)), (long)l2);
                                                            try {
                                                                try {
                                                                    callSite3 = callSite;
                                                                    if (zArray == null) break block154;
                                                                    if (!(callSite3 instanceof class_3966)) return;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5D.a(q);
                                                                }
                                                                callSite3 = callSite;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5D.a(q);
                                                            }
                                                        }
                                                        class_3966 class_39662 = (class_3966)callSite3;
                                                        if (5D.c("z", (Object)5D.c("u", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22700)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22701)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22702)), (long)l2) != 5D.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22703)), (long)l2)) return;
                                                        callSite = 5D.c("z", (Object)class_39662, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22704)), (long)l2);
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                callSite2 = 5D.c("u", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22705)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22706)), (long)l2);
                                                                                if (zArray == null) break block155;
                                                                                if (5D.c("z", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22707)), (long)l2) == null) break block156;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5D.a(q);
                                                                            }
                                                                            object2 = 5D.c("z", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22708)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22709)), (long)l2);
                                                                            if (zArray == null) break block157;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5D.a(q);
                                                                        }
                                                                        if (!object2) break block156;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5D.a(q);
                                                                    }
                                                                    callSite2 = callSite;
                                                                    if (zArray == null) break block155;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5D.a(q);
                                                                }
                                                                if (callSite2 == 5D.c("z", (Object)5D.c("u", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22710)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22711)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22712)), (long)l2)) break block156;
                                                                return;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5D.a(q);
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 5D.a(q);
                                                        }
                                                    }
                                                    callSite2 = callSite;
                                                }
                                                try {
                                                    if (zArray == null) break block158;
                                                    object2 = callSite2 instanceof class_1657;
                                                }
                                                catch (2Q q) {
                                                    throw 5D.a(q);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (object2) break block159;
                                                                callSite2 = callSite;
                                                                if (zArray == null) break block158;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5D.a(q);
                                                            }
                                                            if (callSite2 instanceof class_1642) break block159;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5D.a(q);
                                                        }
                                                        if (5D.c("z", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22713)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22714)), (long)l2) == false) return;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5D.a(q);
                                                    }
                                                    callSite2 = callSite;
                                                    if (zArray == null) break block158;
                                                }
                                                catch (2Q q) {
                                                    throw 5D.a(q);
                                                }
                                                if (callSite2 == null) return;
                                            }
                                            catch (2Q q) {
                                                throw 5D.a(q);
                                            }
                                        }
                                        callSite2 = callSite;
                                    }
                                    try {
                                        object = callSite2 instanceof class_1657;
                                        if (zArray == null) break block160;
                                        if (!object) break block161;
                                    }
                                    catch (2Q q) {
                                        throw 5D.a(q);
                                    }
                                    class_16572 = (class_1657)callSite;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            d2 = this;
                                                            if (zArray == null) break block162;
                                                            if (5D.c("z", (Object)5D.c("u", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22715)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22716)), (long)l2) == false) break block163;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5D.a(q);
                                                        }
                                                        d2 = this;
                                                        if (zArray == null) break block162;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5D.a(q);
                                                    }
                                                    if (5D.c("u", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22717)), (long)l2) == null) break block163;
                                                }
                                                catch (2Q q) {
                                                    throw 5D.a(q);
                                                }
                                                d2 = this;
                                                if (zArray == null) break block162;
                                            }
                                            catch (2Q q) {
                                                throw 5D.a(q);
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = l6;
                                            objectArray[0] = class_16572;
                                            if (5D.c("z", (Object)5D.c("u", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22718)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22719)), (long)l2) == false) break block163;
                                            return;
                                        }
                                        catch (2Q q) {
                                            throw 5D.a(q);
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5D.a(q);
                                    }
                                }
                                d2 = this;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (zArray == null) break block164;
                                                if (5D.c("z", (Object)5D.c("u", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22720)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22721)), (long)l2) == false) break block161;
                                            }
                                            catch (2Q q) {
                                                throw 5D.a(q);
                                            }
                                            object = 5D.c("z", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22722)), (long)l2);
                                            if (zArray == null) break block160;
                                        }
                                        catch (2Q q) {
                                            throw 5D.a(q);
                                        }
                                        if (!object) break block161;
                                    }
                                    catch (2Q q) {
                                        throw 5D.a(q);
                                    }
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = class_16572;
                                    objectArray[0] = l5;
                                    object = 5D.c("\u00ed", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22723)), (long)l2);
                                    if (zArray == null) break block160;
                                }
                                catch (2Q q) {
                                    throw 5D.a(q);
                                }
                                if (object) break block161;
                                return;
                            }
                            catch (2Q q) {
                                throw 5D.a(q);
                            }
                        }
                        d2 = this;
                    }
                    try {
                        if (zArray == null) break block165;
                        object = 5D.c("z", (Object)5D.c("u", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22724)), (long)l2), (long)l4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22725)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 5D.a(q);
                    }
                }
                try {
                    try {
                        try {
                            if (!object) break block166;
                            d2 = this;
                            if (zArray == null) break block165;
                        }
                        catch (2Q q) {
                            throw 5D.a(q);
                        }
                        if (!(5D.c("u", (Object)5D.c("u", (Object)5D.c("u", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22726)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22727)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22728)), (long)l2) <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5D.class, 1910)))) break block166;
                        return;
                    }
                    catch (2Q q) {
                        throw 5D.a(q);
                    }
                }
                catch (2Q q) {
                    throw 5D.a(q);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = true;
            objectArray[0] = callSite;
            5D.c("\u00ed", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22729)), (long)l2);
            d2 = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        5D.c("\u00c2", (Object)d2, (int)5D.c("z", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22730)), (long)l2), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22731)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22732)), (long)l2);
    }

    @3T
    public void 7(2v v) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22733));
        try {
            if (5D.c("\u00ed", (long)5D.c("z", (Object)5D.c("z", (Object)5D.c("u", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22734)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22735)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22736)), (long)l), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22737)), (long)l) != true) {
                5D.c("z", (Object)v, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22738)), (long)l);
            }
        }
        catch (2Q q) {
            throw 5D.a(q);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5D.class, 113);
                5D.b = dev.krypton.d.a(-7075473735075410616L, 7226976105045527676L, MethodHandles.lookup().lookupClass()).a(218845066976498L);
                5D.i = new Object[106];
                5D.j = new String[106];
                5D.b();
                5D.e = new HashMap<K, V>(13);
                var0 = 5D.b ^ 82989117389873L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[16];
                var5_4 = 0;
                var6_5 = "\u0015\u0014\u0003\u00a4\u00e1\u00ffF\u00d4\u00db\u00b2h\u0095\u0080I/v\u0094c\u00b1\u0095umtJv\u001cP\u00cd\u0087\u0001\u0082\u00a2\u00f5\u001c\u0013\u00d4i\u00d8\u00b6\u0084\u0092\u00d8a;\u00af\u00a8H\t\u00d8'Ek\u00f1\u00b9'\u00c3\n\u00c6\u00c1\u00b11X\u00b3\u008b\u0086\t\u00aa\u0014\u008a\u00e6*\u00a8\u00ad\u0088:\u00b7\u00f8\u00b4\u00c3\u00a3~q\u00ab+\u00a6\u00f9\u00b03ovi\u008f\u00e1\u00e6\u00c33\u00e6*\u0083e\u00e6\u00d4\u000f\rp,\u00d8\u00f5\u00f8\u00ad\u009f\u000e";
                var7_6 = "\u0015\u0014\u0003\u00a4\u00e1\u00ffF\u00d4\u00db\u00b2h\u0095\u0080I/v\u0094c\u00b1\u0095umtJv\u001cP\u00cd\u0087\u0001\u0082\u00a2\u00f5\u001c\u0013\u00d4i\u00d8\u00b6\u0084\u0092\u00d8a;\u00af\u00a8H\t\u00d8'Ek\u00f1\u00b9'\u00c3\n\u00c6\u00c1\u00b11X\u00b3\u008b\u0086\t\u00aa\u0014\u008a\u00e6*\u00a8\u00ad\u0088:\u00b7\u00f8\u00b4\u00c3\u00a3~q\u00ab+\u00a6\u00f9\u00b03ovi\u008f\u00e1\u00e6\u00c33\u00e6*\u0083e\u00e6\u00d4\u000f\rp,\u00d8\u00f5\u00f8\u00ad\u009f\u000e".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00fdG\u0082\u00ea\u00c3\u0083\u00d7$\u00a5\u008dr\u00c0\u00c0\u00d8\u001dE";
                    var7_6 = "\u00fdG\u0082\u00ea\u00c3\u0083\u00d7$\u00a5\u008dr\u00c0\u00c0\u00d8\u001dE".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        5D.c = var8_3;
        5D.d = new Integer[16];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22739))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2510));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13431)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13432)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13433), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2511))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2512))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2513))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2514));
            5D.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5D.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13434)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13435)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13436)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 20;
            case 2 -> 52;
            case 3 -> 14;
            case 4 -> 1;
            case 5 -> 60;
            case 6 -> 28;
            case 7 -> 49;
            case 8 -> 16;
            case 9 -> 45;
            case 10 -> 57;
            case 11 -> 21;
            case 12 -> 8;
            case 13 -> 41;
            case 14 -> 17;
            case 15 -> 55;
            case 16 -> 9;
            case 17 -> 63;
            case 18 -> 11;
            case 19 -> 62;
            case 20 -> 36;
            case 21 -> 50;
            case 22 -> 56;
            case 23 -> 19;
            case 24 -> 43;
            case 25 -> 58;
            case 26 -> 27;
            case 27 -> 42;
            case 28 -> 13;
            case 29 -> 44;
            case 30 -> 35;
            case 31 -> 53;
            case 32 -> 4;
            case 33 -> 47;
            case 34 -> 46;
            case 35 -> 48;
            case 36 -> 31;
            case 37 -> 30;
            case 38 -> 26;
            case 39 -> 37;
            case 40 -> 25;
            case 41 -> 10;
            case 42 -> 23;
            case 43 -> 3;
            case 44 -> 12;
            case 45 -> 6;
            case 46 -> 29;
            case 47 -> 38;
            case 48 -> 54;
            case 49 -> 24;
            case 50 -> 22;
            case 51 -> 32;
            case 52 -> 7;
            case 53 -> 15;
            case 54 -> 40;
            case 55 -> 61;
            case 56 -> 59;
            case 57 -> 18;
            case 58 -> 39;
            case 59 -> 34;
            case 60 -> 33;
            case 61 -> 2;
            case 62 -> 5;
            default -> 51;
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
        5D.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13437);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13438);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13439);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13440);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13441);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13442);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13443);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13444);
        objectArray[8] = Void.TYPE;
        5D.j[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13445);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13446);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13447);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13448);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13449);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13450);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13451);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13452);
        objectArray[16] = Boolean.TYPE;
        5D.j[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13453);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13454);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13455);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13456);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13457);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13458);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13459);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13460);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13461);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13462);
        objectArray[26] = Long.TYPE;
        5D.j[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13463);
        objectArray[27] = Integer.TYPE;
        5D.j[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13464);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13465);
        objectArray[29] = Double.TYPE;
        5D.j[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13466);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13467);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13468);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13469);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13470);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13471);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13472);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13473);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13474);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13475);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13476);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13477);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13478);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13479);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13480);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13481);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13482);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13483);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13484);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13485);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13486);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13487);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13488);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13489);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13490);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13491);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13492);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13493);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13494);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13495);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13496);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13497);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13498);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13499);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13500);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13501);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13502);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13503);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13504);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13505);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13506);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13507);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13508);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13509);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13510);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13511);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13512);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13513);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13514);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13515);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13516);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13517);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13518);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13519);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13520);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13521);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13522);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13523);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13524);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13525);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13526);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13527);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13528);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13529);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13530);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13531);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13532);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13533);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13534);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13535);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13536);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13537);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13538);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13539);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13540);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13541);
        Object[] objectArray2 = objectArray;
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13542);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5D.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5D.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5D.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5D.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5D.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5D.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5D.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5D.c(clazz3, string2, clazz2)) != null) {
                    5D.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5D.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5D.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13543))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5D.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22740), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13544)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5D.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5D.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5D.e(l, l2);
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
                clazz3 = 5D.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5D.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5D.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5D.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13545))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5D.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22741), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5D.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5D.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13546))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5D.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5D.class, 22742), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13547)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13548));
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
            if (c == 'u' || c == '\u00c2' || c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2515)) || c == 'F') {
                field = 5D.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5D.class, 2516)) ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5D.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ed' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13549)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13550)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13551)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5D.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13552)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13553)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5D.class, 13554)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5D.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5D.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

