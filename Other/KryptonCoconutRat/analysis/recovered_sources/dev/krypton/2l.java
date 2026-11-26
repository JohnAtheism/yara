/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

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
import net.minecraft.class_124;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import org.joml.Vector3f;
import org.joml.Vector4f;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2l {
    public static final 2l 9;
    public static final 2l 7q;
    public static final 2l 4;
    public static final 2l 7P;
    public static final 2l 7t;
    public static final 2l 7C;
    public static final 2l 3;
    public static final 2l 7y;
    public static final 2l 7;
    public static final 2l 1;
    public static final 2l 7k;
    public static final 2l 7w;
    public static final 2l 5;
    public int 6;
    public int 0;
    public int 7e;
    public int 8;
    private static int 2;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String BeZtFjoMtf = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 2l(short s, char c, int n) {
        long l = ((long)s << 48 | (long)c << 48 >>> 16 | (long)n << 32 >>> 32) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5943))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5944));
        this((int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 792)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5945)) ^ l)), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 793)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5946)) ^ l)), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 794)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5947)) ^ l)), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 795)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5948)) ^ l)), l2);
    }

    public 2l(int n, int n2, long l, int n3) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5949))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5950));
        int n4 = (int)(l2 >>> 48);
        int n5 = (int)(l2 << 16 >>> 32);
        int n6 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5951)), (long)l);
        2l.b("a", (Object)this, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5952)), (long)l);
        2l.b("a", (Object)this, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5953)), (long)l);
        2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 796)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5954)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5955)), (long)l);
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)((short)n6);
        objectArray[1] = n5;
        objectArray[0] = (int)((char)n4);
        2l.b("h", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5956)), (long)l);
    }

    public 2l(int n, int n2, int n3, int n4, long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5957))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5958));
        int n5 = (int)(l2 >>> 48);
        int n6 = (int)(l2 << 16 >>> 32);
        int n7 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5959)), (long)l);
        2l.b("a", (Object)this, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5960)), (long)l);
        2l.b("a", (Object)this, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5961)), (long)l);
        2l.b("a", (Object)this, (int)n4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5962)), (long)l);
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)((short)n7);
        objectArray[1] = n6;
        objectArray[0] = (int)((char)n5);
        2l.b("h", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5963)), (long)l);
    }

    public 2l(long l, float f, float f2, float f3, float f4) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5964))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5965));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)((int)(f * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 100)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5966)), (long)l);
        2l.b("a", (Object)this, (int)((int)(f2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 101)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5967)), (long)l);
        2l.b("a", (Object)this, (int)((int)(f3 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 102)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5968)), (long)l);
        2l.b("a", (Object)this, (int)((int)(f4 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 103)))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5969)), (long)l);
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)((short)n3);
        objectArray[1] = n2;
        objectArray[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5970)), (long)l);
    }

    public 2l(int n, long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5971))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5972));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5973))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5974));
        int n2 = (int)(l4 >>> 48);
        int n3 = (int)(l4 << 16 >>> 32);
        int n4 = (int)(l4 << 48 >>> 48);
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5975))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5976));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5977))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5978));
        Object[] objectArray = new Object[4];
        objectArray[3] = n4;
        objectArray[2] = n3;
        objectArray[1] = (int)((short)n2);
        objectArray[0] = n;
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5979)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5980)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n;
        objectArray2[0] = l5;
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5981)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5982)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l3;
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5983)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5984)), (long)l);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l6;
        objectArray4[0] = n;
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5985)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5986)), (long)l);
    }

    public 2l(2l l, long l2) {
        l2 = a ^ l2;
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5987)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5988)), (long)l2);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5989)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5990)), (long)l2);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5991)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5992)), (long)l2);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5993)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5994)), (long)l2);
    }

    public 2l(class_124 class_1242, long l) {
        block7: {
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5995))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5996));
            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5997))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5998));
            int n = (int)(l4 >>> 48);
            int n2 = (int)(l4 << 16 >>> 32);
            int n3 = (int)(l4 << 48 >>> 48);
            long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 5999))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6000));
            long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6001))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6002));
            int n4 = 2l.7();
            if (n4 == 0) {
                try {
                    block6: {
                        try {
                            Object object = 2l.b("h", (Object)class_1242, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6003)), (long)l);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6004)) > l) {
                                if (object == false) break block6;
                                Object[] objectArray = new Object[4];
                                objectArray[3] = n3;
                                objectArray[2] = n2;
                                objectArray[1] = (int)((short)n);
                                objectArray[0] = (int)2l.b("h", (Object)2l.b("h", (Object)class_1242, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6005)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6006)), (long)l);
                                2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6007)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6008)), (long)l);
                                object = n4;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = (int)2l.b("h", (Object)2l.b("h", (Object)class_1242, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6009)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6010)), (long)l);
                                objectArray2[0] = l5;
                                2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6011)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6012)), (long)l);
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = (int)2l.b("h", (Object)2l.b("h", (Object)class_1242, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6013)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6014)), (long)l);
                                objectArray3[0] = l3;
                                2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6015)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6016)), (long)l);
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l6;
                                objectArray4[0] = (int)2l.b("h", (Object)2l.b("h", (Object)class_1242, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6017)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6018)), (long)l);
                                2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6019)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6020)), (long)l);
                            }
                            if (object == false) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 2l.a(numberFormatException);
                        }
                    }
                    2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 797)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6021)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6022)), (long)l);
                    2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 798)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6023)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6024)), (long)l);
                    2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 799)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6025)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6026)), (long)l);
                }
                catch (NumberFormatException numberFormatException) {
                    throw 2l.a(numberFormatException);
                }
            }
            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 800)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6027)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6028)), (long)l);
        }
    }

    public 2l(long l, class_5251 class_52512) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6029))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6030));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6031))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6032));
        int n = (int)(l4 >>> 48);
        int n2 = (int)(l4 << 16 >>> 32);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6033))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6034));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6035))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6036));
        Object[] objectArray = new Object[4];
        objectArray[3] = n3;
        objectArray[2] = n2;
        objectArray[1] = (int)((short)n);
        objectArray[0] = (int)2l.b("h", (Object)class_52512, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6037)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6038)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6039)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (int)2l.b("h", (Object)class_52512, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6040)), (long)l);
        objectArray2[0] = l5;
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6041)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6042)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = (int)2l.b("h", (Object)class_52512, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6043)), (long)l);
        objectArray3[0] = l3;
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6044)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6045)), (long)l);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l6;
        objectArray4[0] = (int)2l.b("h", (Object)class_52512, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6046)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6047)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6048)), (long)l);
    }

    public 2l(class_2583 class_25832, long l) {
        block8: {
            CallSite callSite;
            long l2;
            block6: {
                long l3 = l = a ^ l;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6049))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6050));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6051))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6052));
                int n = (int)(l5 >>> 48);
                int n2 = (int)(l5 << 16 >>> 32);
                int n3 = (int)(l5 << 48 >>> 48);
                long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6053))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6054));
                l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6055))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6056));
                int n4 = 2l.7();
                callSite = 2l.b("h", (Object)class_25832, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6057)), (long)l);
                try {
                    block7: {
                        try {
                            try {
                                if (n4 != 0) break block6;
                                if (callSite != null) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 2l.a(numberFormatException);
                            }
                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 801)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6058)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6059)), (long)l);
                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 802)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6060)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6061)), (long)l);
                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 803)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6062)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6063)), (long)l);
                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 804)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6064)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6065)), (long)l);
                            if (n4 == 0) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 2l.a(numberFormatException);
                        }
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = n3;
                    objectArray[2] = n2;
                    objectArray[1] = (int)((short)n);
                    objectArray[0] = (int)2l.b("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6066)), (long)l);
                    2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6067)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6068)), (long)l);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = (int)2l.b("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6069)), (long)l);
                    objectArray2[0] = l6;
                    2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6070)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6071)), (long)l);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = (int)2l.b("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6072)), (long)l);
                    objectArray3[0] = l4;
                    2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6073)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6074)), (long)l);
                }
                catch (NumberFormatException numberFormatException) {
                    throw 2l.a(numberFormatException);
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (int)2l.b("h", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6075)), (long)l);
            2l.b("a", (Object)this, (int)2l.b("\u00d1", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6076)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6077)), (long)l);
        }
    }

    public static int 6(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[3];
        int n3 = (Integer)objectArray[4];
        int n4 = (Integer)objectArray[0];
        l = a ^ l;
        return (n4 << 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 805)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6078)) ^ l))) + (n << 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 806)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6079)) ^ l))) + n2 + (n3 << 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 807)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6080)) ^ l)));
    }

    public static int 7(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[3];
        int n4 = (Integer)objectArray[0];
        long l = ((long)n2 << 48 | (long)n << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ a;
        return n4 >> 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 808)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6081)) ^ l)) & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 809)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6082)) ^ l));
    }

    public static int 3(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        l = a ^ l;
        return n >> 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 810)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6083)) ^ l)) & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 811)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6084)) ^ l));
    }

    public static int 4(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        l = a ^ l;
        return n & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 812)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6085)) ^ l));
    }

    public static int 2(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        return n >> 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 813)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6086)) ^ l)) & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 814)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6087)) ^ l));
    }

    /*
     * Unable to fully structure code
     */
    public static 2l 5(Object[] var0) {
        block17: {
            block18: {
                block14: {
                    block15: {
                        block16: {
                            block12: {
                                block13: {
                                    var5_1 = (Double)var0[2];
                                    var7_2 = (Double)var0[3];
                                    var3_3 = (Long)var0[1];
                                    var1_4 = (Double)var0[0];
                                    v0 = var3_3 = 2l.a ^ var3_3;
                                    var9_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6088))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6089));
                                    var11_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6090))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6091));
                                    var13_7 = 2l.7();
                                    try {
                                        v1 = var5_1;
                                        if (var13_7 != 0) break block12;
                                        if (!(v1 <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 251)))) break block13;
                                    }
                                    catch (NumberFormatException v2) {
                                        throw 2l.a(v2);
                                    }
                                    var25_8 = var7_2;
                                    var27_10 = var7_2;
                                    var29_12 = var7_2;
                                    v3 = new Object[2];
                                    v3[1] = var25_8;
                                    v3[0] = var9_5;
                                    v4 = new Object[2];
                                    v4[1] = var27_10;
                                    v4[0] = var9_5;
                                    v5 = new Object[2];
                                    v5[1] = var29_12;
                                    v5[0] = var9_5;
                                    return new 2l((int)2l.b("\u00d1", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6092)), (long)var3_3), (int)2l.b("\u00d1", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6093)), (long)var3_3), (int)2l.b("\u00d1", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6094)), (long)var3_3), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 815)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6095)) ^ var3_3)), var11_6);
                                }
                                v1 = var1_4;
                            }
                            var14_14 = v1;
                            try {
                                v6 = var14_14;
                                if (var13_7 != 0) break block14;
                                v7 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 252);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6096)) < var3_3) break block15;
                                if (!(v6 >= v7)) break block16;
                            }
                            catch (NumberFormatException v8) {
                                throw 2l.a(v8);
                            }
                            var14_14 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 253);
                        }
                        v9 = var14_14;
                        v7 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 254);
                    }
                    v6 = var14_14 = v9 / v7;
                }
                var24_15 = (int)v6;
                var22_16 = var14_14 - (double)var24_15;
                var16_17 = var7_2 * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 255)) - var5_1);
                var18_18 = var7_2 * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 256)) - var5_1 * var22_16);
                var20_19 = var7_2 * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 257)) - var5_1 * (( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 258)) - var22_16));
                switch (var24_15) {
                    case 0: {
                        var25_9 = var7_2;
                        if (var3_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6097))) ** GOTO lbl71
                        var27_11 = var20_19;
                        var29_13 = var16_17;
                        if (var13_7 == 0) break block17;
                    }
                    case 1: {
                        var25_9 = var18_18;
lbl71:
                        // 2 sources

                        v10 = var13_7;
                        var27_11 = var7_2;
                        if (var3_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6098))) ** GOTO lbl82
                        var29_13 = var16_17;
                        if (v10 == 0) break block17;
                    }
                    case 2: {
                        var25_9 = var16_17;
                        v10 = var13_7;
                        v11 = var7_2;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6099)) < var3_3) ** GOTO lbl90
                        var27_11 = v11;
lbl82:
                        // 2 sources

                        var29_13 = var20_19;
                        if (v10 == 0) break block17;
                    }
                    case 3: {
                        v12 = var16_17;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6100)) <= var3_3) ** GOTO lbl95
                        var25_9 = v12;
                        v10 = var13_7;
                        v11 = var18_18;
lbl90:
                        // 2 sources

                        var27_11 = v11;
                        var29_13 = var7_2;
                        if (v10 == 0) break block17;
                    }
                    case 4: {
                        v12 = var20_19;
lbl95:
                        // 2 sources

                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6101)) > var3_3) {
                            var25_9 = v12;
                            var27_11 = var16_17;
                            var29_13 = var7_2;
                            if (var13_7 == 0) ** break;
                        }
                        break block18;
                    }
                }
                v12 = var7_2;
            }
            var25_9 = v12;
            var27_11 = var16_17;
            var29_13 = var18_18;
        }
        v13 = new Object[2];
        v13[1] = var25_9;
        v13[0] = var9_5;
        v14 = new Object[2];
        v14[1] = var27_11;
        v14[0] = var9_5;
        v15 = new Object[2];
        v15[1] = var29_13;
        v15[0] = var9_5;
        return new 2l((int)2l.b("\u00d1", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6102)), (long)var3_3), (int)2l.b("\u00d1", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6103)), (long)var3_3), (int)2l.b("\u00d1", (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6104)), (long)var3_3), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 816)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6105)) ^ var3_3)), var11_6);
    }

    private static int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)2l.b("\u00d1", (double)(2l.b("\u00d1", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 259)), (double)2l.b("\u00d1", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 260)), (double)((Double)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6106)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6107)), (long)l) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 261))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6108)), (long)l);
    }

    public static float[] 3(Object[] objectArray) {
        float[] fArray;
        block21: {
            float f;
            float f2;
            float f3;
            block16: {
                long l;
                block19: {
                    float f4;
                    float f5;
                    block20: {
                        int n;
                        float f6;
                        reference var7_6;
                        block17: {
                            int n2;
                            block18: {
                                float f7;
                                CallSite callSite;
                                int n3;
                                int n4;
                                block14: {
                                    block15: {
                                        block13: {
                                            block12: {
                                                reference v0;
                                                block11: {
                                                    fArray = (float[])objectArray[4];
                                                    n4 = (Integer)objectArray[0];
                                                    l = (Long)objectArray[3];
                                                    n3 = (Integer)objectArray[2];
                                                    n2 = (Integer)objectArray[1];
                                                    l = a ^ l;
                                                    if (fArray == null) {
                                                        fArray = new float[3];
                                                    }
                                                    var7_6 = 2l.b("\u00d1", (int)n4, (int)2l.b("\u00d1", (int)n2, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6109)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6110)), (long)l);
                                                    callSite = 2l.b("\u00d1", (int)n4, (int)2l.b("\u00d1", (int)n2, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6111)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6112)), (long)l);
                                                    f3 = (float)var7_6 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 104));
                                                    v0 = var7_6;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6113)) <= l) break block11;
                                                    if (v0 == false) break block12;
                                                    v0 = var7_6 - callSite;
                                                }
                                                f2 = (float)v0 / (float)var7_6;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6114)) > l) break block13;
                                            }
                                            f2 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 105);
                                        }
                                        f7 = f2;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6115)) < l) break block14;
                                        if (f7 != ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 106))) break block15;
                                        f =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 107);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6116)) >= l) break block16;
                                    }
                                    f7 = (float)(var7_6 - n4) / (float)(var7_6 - callSite);
                                }
                                f5 = f7;
                                f4 = (float)(var7_6 - n2) / (float)(var7_6 - callSite);
                                f6 = (float)(var7_6 - n3) / (float)(var7_6 - callSite);
                                n = n4;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6117)) < l) break block17;
                                if (n != var7_6) break block18;
                                f = f6 - f4;
                                if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6118))) break block19;
                            }
                            n = n2;
                        }
                        if (n != var7_6) break block20;
                        f = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 108)) + f5 - f6;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6119)) >= l) break block19;
                    }
                    f = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 109)) + f4 - f5;
                }
                f /= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 110));
                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6120))) break block21;
                if (f < ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 111))) {
                    f += ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 112));
                }
            }
            fArray[0] = f;
            fArray[1] = f2;
            fArray[2] = f3;
        }
        return fArray;
    }

    /*
     * Unable to fully structure code
     */
    public static int 0(Object[] var0) {
        block18: {
            block20: {
                block19: {
                    block17: {
                        var3_1 = (Long)var0[3];
                        var1_2 = ((Float)var0[2]).floatValue();
                        var5_3 = ((Float)var0[0]).floatValue();
                        var2_4 = ((Float)var0[1]).floatValue();
                        var3_1 = 2l.a ^ var3_1;
                        var7_5 = 0;
                        var8_6 = 0;
                        var9_7 = 0;
                        var6_8 = 2l.7();
                        try {
                            v0 = var2_4;
                            if (var6_8 != 0) break block17;
                            v1 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 113);
                            if (var3_1 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6121))) ** GOTO lbl30
                            if (v0 == v1) {
                            }
                            ** GOTO lbl28
                        }
                        catch (NumberFormatException v2) {
                            throw 2l.a(v2);
                        }
                        v3 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 114)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 115)));
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6122)) < var3_1) break block19;
                        var9_7 = v3;
                        var8_6 = v3;
                        var7_5 = v3;
                        try {
                            if (var6_8 == 0) ** GOTO lbl-1000
lbl28:
                            // 2 sources

                            v4 = var5_3 - (float)2l.b("\u00d1", (double)var5_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6123)), (long)var3_1);
                            v1 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 116);
lbl30:
                            // 2 sources

                            v0 = v4 * v1;
                        }
                        catch (NumberFormatException v5) {
                            throw 2l.a(v5);
                        }
                    }
                    var10_9 = v0;
                    var11_10 = var10_9 - (float)2l.b("\u00d1", (double)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6124)), (long)var3_1);
                    var12_11 = var1_2 * (( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 117)) - var2_4);
                    var13_12 = var1_2 * (( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 118)) - var2_4 * var11_10);
                    var14_13 = var1_2 * (( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 119)) - var2_4 * (( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 120)) - var11_10));
                    try {
                        v6 = (int)var10_9;
                        if (var6_8 != 0) break block18;
                    }
                    catch (NumberFormatException v7) {
                        throw 2l.a(v7);
                    }
                    {
                        ** switch (v6)
                    }
lbl-1000:
                    // 1 sources

                    {
                        case 0: {
                            var7_5 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 121)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 122)));
                            v3 = var6_8;
                            if (var3_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6125))) break;
                            var8_6 = (int)(var14_13 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 123)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 124)));
                            var9_7 = (int)(var12_11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 125)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 126)));
                            if (v3 == 0) ** GOTO lbl91
                        }
lbl55:
                        // 2 sources

                        case 1: {
                            var7_5 = (int)(var13_12 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 127)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 128)));
                            v3 = var6_8;
                            var8_6 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 129)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 130)));
                            v8 = (int)(var12_11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 131)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 132)));
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6126)) <= var3_1) break block20;
                            var9_7 = v8;
                            if (v3 == 0) ** GOTO lbl91
                        }
lbl63:
                        // 2 sources

                        case 2: {
                            var7_5 = (int)(var12_11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 133)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 134)));
                            v3 = var6_8;
                            var8_6 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 135)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 136)));
                            v8 = (int)(var14_13 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 137)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 138)));
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6127)) <= var3_1) break block20;
                            var9_7 = v8;
                            if (v3 == 0) ** GOTO lbl91
                        }
lbl71:
                        // 2 sources

                        case 3: {
                            var7_5 = (int)(var12_11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 139)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 140)));
                            v3 = var6_8;
                            var8_6 = (int)(var13_12 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 141)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 142)));
                            v8 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 143)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 144)));
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6128)) <= var3_1) break block20;
                            var9_7 = v8;
                            if (v3 == 0) ** GOTO lbl91
                        }
lbl79:
                        // 2 sources

                        case 4: {
                            var7_5 = (int)(var14_13 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 145)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 146)));
                            v3 = var6_8;
                            var8_6 = (int)(var12_11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 147)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 148)));
                            v8 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 149)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 150)));
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6129)) < var3_1) break block20;
                            var9_7 = v8;
                            if (v3 == 0) ** GOTO lbl91
                        }
lbl87:
                        // 2 sources

                        case 5: {
                            var7_5 = (int)(var1_2 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 151)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 152)));
                            var8_6 = (int)(var12_11 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 153)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 154)));
                            var9_7 = (int)(var13_12 * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 155)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 156)));
                        }
lbl91:
                        // 7 sources

                        default: lbl-1000:
                        // 2 sources

                        {
                            v3 = 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 817)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6130)) ^ var3_1)) | var7_5 << 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 818)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6131)) ^ var3_1)) | var8_6 << 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 819)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6132)) ^ var3_1));
                        }
                    }
                }
                v8 = var9_7;
            }
            v6 = v3 | v8;
        }
        return v6;
    }

    public static 2l 2(Object[] objectArray) {
        float f = ((Float)objectArray[2]).floatValue();
        float f2 = ((Float)objectArray[0]).floatValue();
        float f3 = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[3];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6133))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6134));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6135))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6136));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l3;
        objectArray2[2] = Float.valueOf(f);
        objectArray2[1] = Float.valueOf(f3);
        objectArray2[0] = Float.valueOf(f2);
        CallSite callSite = 2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6137)), (long)l);
        return new 2l(callSite >> 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 820)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6138)) ^ l)) & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 821)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6139)) ^ l)), callSite >> 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 822)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6140)) ^ l)) & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 823)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6141)) ^ l)), callSite & 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 824)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6142)) ^ l)), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 825)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6143)) ^ l)), l4);
    }

    public 2l 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6144))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6145));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6146)), (long)l);
        2l.b("a", (Object)this, (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6147)), (long)l);
        2l.b("a", (Object)this, (int)((Integer)objectArray[3]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6148)), (long)l);
        2l.b("a", (Object)this, (int)((Integer)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6149)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6150)), (long)l);
        return this;
    }

    public 2l 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6151))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6152));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6153)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6154)), (long)l);
        return this;
    }

    public 2l 3P(Object[] objectArray) {
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6155))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6156));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6157)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6158)), (long)l);
        return this;
    }

    public 2l 3Q(Object[] objectArray) {
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6159))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6160));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6161)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6162)), (long)l);
        return this;
    }

    public 2l 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6163))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6164));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6165)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6166)), (long)l);
        return this;
    }

    public 2l 1(Object[] objectArray) {
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6167))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6168));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6169))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6170));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6171))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6172));
        int n2 = (int)(l5 >>> 48);
        int n3 = (int)(l5 << 16 >>> 32);
        int n4 = (int)(l5 << 48 >>> 48);
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6173))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6174));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6175))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6176));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n4;
        objectArray2[2] = n3;
        objectArray2[1] = (int)((short)n2);
        objectArray2[0] = n;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = n;
        objectArray4[0] = l4;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l7;
        objectArray5[0] = n;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = (int)2l.b("\u00d1", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6180)), (long)l);
        objectArray6[3] = (int)2l.b("\u00d1", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6179)), (long)l);
        objectArray6[2] = (int)2l.b("\u00d1", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6178)), (long)l);
        objectArray6[1] = (int)2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6177)), (long)l);
        objectArray6[0] = l3;
        return 2l.b("h", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6181)), (long)l);
    }

    public 2l 7(Object[] objectArray) {
        long l = (Long)objectArray[1];
        2l l2 = (2l)objectArray[0];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6182))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6183));
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6184)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6185)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6186)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6187)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6188)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6189)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("r", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6190)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6191)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6192)), (long)l);
        return this;
    }

    /*
     * Unable to fully structure code
     */
    public boolean 7(Object[] var1_1) {
        block14: {
            block18: {
                block17: {
                    var2_2 = (Long)var1_1[0];
                    var2_2 = 2l.a ^ var2_2;
                    var5_3 = 2l.7();
                    var6_4 = 2l.b("h", (String)var1_1[1], (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4921)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6193)), (long)var2_2);
                    v0 = var6_4;
                    if (var5_3 != 0) ** GOTO lbl36
                    if (((CallSite)v0).length == 3) break block14;
                    break block17;
                    catch (NumberFormatException v1) {
                        throw 2l.a(v1);
                    }
                }
                v0 = var6_4;
                v2 = var5_3;
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6194)) <= var2_2) ** GOTO lbl37
                if (v2 != 0) ** GOTO lbl36
                break block18;
                catch (NumberFormatException v3) {
                    throw 2l.a(v3);
                }
            }
            try {
                block19: {
                    if (((CallSite)v0).length == 4) break block14;
                    break block19;
                    catch (NumberFormatException v4) {
                        throw 2l.a(v4);
                    }
                }
                return false;
            }
            catch (NumberFormatException v5) {
                throw 2l.a(v5);
            }
        }
        try {
            block22: {
                block16: {
                    block15: {
                        block20: {
                            v0 = var6_4;
lbl36:
                            // 3 sources

                            v2 = 0;
lbl37:
                            // 2 sources

                            var7_5 = 2l.b("\u00d1", (Object)v0[v2], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6195)), (long)var2_2);
                            var8_7 = 2l.b("\u00d1", (Object)var6_4[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6196)), (long)var2_2);
                            var9_8 = 2l.b("\u00d1", (Object)var6_4[2], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6197)), (long)var2_2);
                            v6 = var6_4;
                            v7 = var5_3;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6198)) < var2_2) break block15;
                            if (v7 != 0) break block20;
                            try {
                                block21: {
                                    if (((CallSite)v6).length != 4) break block16;
                                    break block21;
                                    catch (NumberFormatException v8) {
                                        throw 2l.a(v8);
                                    }
                                }
                                v6 = var6_4;
                            }
                            catch (NumberFormatException v9) {
                                throw 2l.a(v9);
                            }
                        }
                        v7 = 3;
                    }
                    v10 = 2l.b("\u00d1", (Object)v6[v7], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6199)), (long)var2_2);
                    break block22;
                }
                v10 = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6200)), (long)var2_2);
            }
            var10_9 = v10;
            2l.b("a", (Object)this, (int)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6201)), (long)var2_2);
            2l.b("a", (Object)this, (int)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6202)), (long)var2_2);
            2l.b("a", (Object)this, (int)var9_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6203)), (long)var2_2);
            2l.b("a", (Object)this, (int)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6204)), (long)var2_2);
            return true;
        }
        catch (NumberFormatException var7_6) {
            return false;
        }
    }

    public 2l 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6205))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6206));
        return new 2l((int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6207)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6208)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6209)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6210)), (long)l), l2);
    }

    public class_5251 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6211))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6212));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 2l.b("\u00d1", (int)2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6213)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6214)), (long)l);
    }

    public class_2583 0(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ((long)n << 56 | l << 8 >>> 8) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6215))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6216));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        return 2l.b("h", (Object)2l.b("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6217)), (long)l2), (Object)2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6218)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6219)), (long)l2);
    }

    public class_2583 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6220))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6221));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 2l.b("h", (Object)((class_2583)objectArray[1]), (Object)2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6222)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6223)), (long)l);
    }

    public int 5(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ((long)n << 48 | l << 16 >>> 16) ^ a;
        return (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6224)), (long)l2);
    }

    public int 9a(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[0];
        long l = ((long)n3 << 56 | (long)n2 << 32 >>> 8 | (long)n << 40 >>> 40) ^ a;
        return (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6225)), (long)l);
    }

    public int 95(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6226)), (long)l);
    }

    public int 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6227)), (long)l);
    }

    public int 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6228))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6229));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (int)2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6230)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public 2l 4Q(Object[] var1_1) {
        block39: {
            block40: {
                block38: {
                    block36: {
                        block37: {
                            block34: {
                                block35: {
                                    block32: {
                                        block33: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = ((var2_2 = 2l.a ^ var2_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6231))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6232));
                                            var7_4 = 3;
                                            var8_5 /* !! */  = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6233)), (long)var2_2);
                                            var9_6 /* !! */  = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6234)), (long)var2_2);
                                            var6_7 = 2l.9();
                                            var10_8 = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6235)), (long)var2_2);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v0 /* !! */  = var8_5 /* !! */ ;
                                                                    if (var6_7 == 0) break block32;
                                                                    if (v0 /* !! */  != false) break block33;
                                                                }
                                                                catch (NumberFormatException v1) {
                                                                    throw 2l.a(v1);
                                                                }
                                                                v0 /* !! */  = var9_6 /* !! */ ;
                                                                if (var6_7 == 0) break block32;
                                                            }
                                                            catch (NumberFormatException v2) {
                                                                throw 2l.a(v2);
                                                            }
                                                            if (v0 /* !! */  != false) break block33;
                                                        }
                                                        catch (NumberFormatException v3) {
                                                            throw 2l.a(v3);
                                                        }
                                                        v0 /* !! */  = var10_8;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6236)) < var2_2 || var6_7 == 0) break block32;
                                                    }
                                                    catch (NumberFormatException v4) {
                                                        throw 2l.a(v4);
                                                    }
                                                    if (v0 /* !! */  != false) break block33;
                                                }
                                                catch (NumberFormatException v5) {
                                                    throw 2l.a(v5);
                                                }
                                                return new 2l(var7_4, var7_4, var7_4, (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6237)), (long)var2_2), var4_3);
                                            }
                                            catch (NumberFormatException v6) {
                                                throw 2l.a(v6);
                                            }
                                        }
                                        v0 /* !! */  = var8_5 /* !! */ ;
                                    }
                                    try {
                                        try {
                                            try {
                                                if (var6_7 == 0) break block34;
                                                if (v0 /* !! */  <= 0) break block35;
                                            }
                                            catch (NumberFormatException v7) {
                                                throw 2l.a(v7);
                                            }
                                            v0 /* !! */  = var8_5 /* !! */ ;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6238)) < var2_2 || var6_7 == 0) break block34;
                                        }
                                        catch (NumberFormatException v8) {
                                            throw 2l.a(v8);
                                        }
                                        if (v0 /* !! */  >= var7_4) break block35;
                                    }
                                    catch (NumberFormatException v9) {
                                        throw 2l.a(v9);
                                    }
                                    var8_5 /* !! */  = (CallSite)var7_4;
                                }
                                v0 /* !! */  = var9_6 /* !! */ ;
                            }
                            try {
                                try {
                                    try {
                                        if (var6_7 == 0) break block36;
                                        if (v0 /* !! */  <= 0) break block37;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw 2l.a(v10);
                                    }
                                    v0 /* !! */  = var9_6 /* !! */ ;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6239)) <= var2_2 || var6_7 == 0) break block36;
                                }
                                catch (NumberFormatException v11) {
                                    throw 2l.a(v11);
                                }
                                if (v0 /* !! */  >= var7_4) break block37;
                            }
                            catch (NumberFormatException v12) {
                                throw 2l.a(v12);
                            }
                            var9_6 /* !! */  = (CallSite)var7_4;
                        }
                        v0 /* !! */  = var10_8;
                    }
                    try {
                        v13 = var6_7;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6240)) > var2_2) {
                            if (v13 == 0) break block38;
                            if (v0 /* !! */  <= 0) break block39;
                        }
                        ** GOTO lbl102
                    }
                    catch (NumberFormatException v14) {
                        throw 2l.a(v14);
                    }
                    v0 /* !! */  = var10_8;
                }
                try {
                    try {
                        v13 = var6_7;
lbl102:
                        // 2 sources

                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6241)) > var2_2) {
                            if (v13 == 0) break block40;
                            v13 = var7_4;
                        }
                        if (v0 /* !! */  >= v13) break block39;
                    }
                    catch (NumberFormatException v15) {
                        throw 2l.a(v15);
                    }
                    v0 /* !! */  = (CallSite)var7_4;
                }
                catch (NumberFormatException v16) {
                    throw 2l.a(v16);
                }
            }
            var10_8 = v0 /* !! */ ;
        }
        return new 2l((int)2l.b("\u00d1", (int)((int)((double)var8_5 /* !! */  / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 262)))), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 826)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6242)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6243)), (long)var2_2), (int)2l.b("\u00d1", (int)((int)((double)var9_6 /* !! */  / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 263)))), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 827)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6244)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6245)), (long)var2_2), (int)2l.b("\u00d1", (int)((int)((double)var10_8 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 264)))), (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 828)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6246)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6247)), (long)var2_2), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6248)), (long)var2_2), var4_3);
    }

    public 2l 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6249))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6250));
        return new 2l((int)2l.b("\u00d1", (int)((int)((double)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6251)), (long)l) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 265)))), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6252)), (long)l), (int)2l.b("\u00d1", (int)((int)((double)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6253)), (long)l) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 266)))), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6254)), (long)l), (int)2l.b("\u00d1", (int)((int)((double)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6255)), (long)l) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 267)))), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6256)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6257)), (long)l), l2);
    }

    /*
     * Unable to fully structure code
     */
    public void 8(Object[] var1_1) {
        block38: {
            block37: {
                block36: {
                    block35: {
                        block34: {
                            block33: {
                                block32: {
                                    block31: {
                                        var4_2 = (Integer)var1_1[2];
                                        var3_3 = (Integer)var1_1[0];
                                        var2_4 = (Integer)var1_1[1];
                                        var5_5 = ((long)var3_3 << 48 | (long)var2_4 << 32 >>> 16 | (long)var4_2 << 48 >>> 48) ^ 2l.a;
                                        try {
                                            if (2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6258)), (long)var5_5) >= 0) break block31;
                                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 829)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6259)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6260)), (long)var5_5);
                                            break block32;
                                        }
                                        catch (NumberFormatException v0) {
                                            throw 2l.a(v0);
                                        }
                                    }
                                    try {
                                        v1 = this;
                                        v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6261);
                                        if (var4_2 < 0) {
                                            if (2l.b("r", (Object)v1, (long)v2, (long)var5_5) > 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 830)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6262)) ^ var5_5))) {
                                                2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 831)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6263)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6264)), (long)var5_5);
                                            }
                                        }
                                        ** GOTO lbl27
                                    }
                                    catch (NumberFormatException v3) {
                                        throw 2l.a(v3);
                                    }
                                }
                                try {
                                    v1 = this;
                                    v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6265);
lbl27:
                                    // 2 sources

                                    if (var2_4 > 0) {
                                        if (2l.b("r", (Object)v1, (long)v2, (long)var5_5) >= 0) break block33;
                                        2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 832)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6266)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6267)), (long)var5_5);
                                        break block34;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NumberFormatException v4) {
                                    throw 2l.a(v4);
                                }
                            }
                            try {
                                v1 = this;
                                v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6268);
lbl38:
                                // 2 sources

                                v5 = var5_5;
                                if (var3_3 >= 0) {
                                    if (2l.b("r", (Object)v1, (long)v2, (long)v5) > 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 833)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6269)) ^ var5_5))) {
                                        2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 834)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6270)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6271)), (long)var5_5);
                                    }
                                }
                                ** GOTO lbl52
                            }
                            catch (NumberFormatException v6) {
                                throw 2l.a(v6);
                            }
                        }
                        try {
                            v1 = this;
                            v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6272);
                            if (var4_2 > 0) ** GOTO lbl63
                            v5 = var5_5;
lbl52:
                            // 2 sources

                            if (2l.b("r", (Object)v1, (long)v2, (long)v5) >= 0) break block35;
                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 835)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6273)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6274)), (long)var5_5);
                            break block36;
                        }
                        catch (NumberFormatException v7) {
                            throw 2l.a(v7);
                        }
                    }
                    try {
                        v1 = this;
                        if (var2_4 < 0) ** GOTO lbl72
                        v2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6275);
lbl63:
                        // 2 sources

                        if (2l.b("r", (Object)v1, (long)v2, (long)var5_5) > 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 836)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6276)) ^ var5_5))) {
                            2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 837)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6277)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6278)), (long)var5_5);
                        }
                    }
                    catch (NumberFormatException v8) {
                        throw 2l.a(v8);
                    }
                }
                try {
                    v1 = this;
lbl72:
                    // 2 sources

                    v9 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6279);
                    if (var4_2 <= 0) {
                        if (2l.b("r", (Object)v1, (long)v9, (long)var5_5) >= 0) break block37;
                        2l.b("a", (Object)this, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 838)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6280)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6281)), (long)var5_5);
                        break block38;
                    }
                    ** GOTO lbl85
                }
                catch (NumberFormatException v10) {
                    throw 2l.a(v10);
                }
            }
            try {
                block39: {
                    v1 = this;
                    if (var4_2 >= 0) break block39;
                    v9 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6282);
lbl85:
                    // 2 sources

                    if (2l.b("r", (Object)v1, (long)v9, (long)var5_5) <= 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 839)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6283)) ^ var5_5))) break block38;
                    v1 = this;
                }
                2l.b("a", (Object)v1, (int)2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 840)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6284)) ^ var5_5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6285)), (long)var5_5);
            }
            catch (NumberFormatException v11) {
                throw 2l.a(v11);
            }
        }
    }

    public class_243 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return new class_243((double)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6286)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 268)), (double)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6287)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 269)), (double)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6288)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2l.class, 270)));
    }

    public Vector3f 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return new Vector3f((float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6289)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 157)), (float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6290)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 158)), (float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6291)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 159)));
    }

    public Vector4f 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return new Vector4f((float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6292)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 160)), (float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6293)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 161)), (float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6294)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 162)), (float)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6295)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2l.class, 163)));
    }

    public int 9v(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6296))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6297));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6301)), (long)l);
        objectArray2[3] = (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6300)), (long)l);
        objectArray2[2] = (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6299)), (long)l);
        objectArray2[1] = l2;
        objectArray2[0] = (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6298)), (long)l);
        return (int)2l.b("\u00d1", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6302)), (long)l);
    }

    public class_2487 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        class_2487 class_24872 = new class_2487();
        2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4922)), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6303)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6304)), (long)l);
        2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4923)), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6305)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6306)), (long)l);
        2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4924)), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6307)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6308)), (long)l);
        2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4925)), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6309)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6310)), (long)l);
        return class_24872;
    }

    public 2l 9(Object[] objectArray) {
        class_2487 class_24872 = (class_2487)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6311))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6312));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        2l.b("a", (Object)this, (int)2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4926)), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6313)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6314)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4927)), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6315)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6316)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4928)), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6317)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6318)), (long)l);
        2l.b("a", (Object)this, (int)2l.b("h", (Object)class_24872, (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4929)), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6319)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6320)), (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)((short)n3);
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        2l.b("h", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6321)), (long)l);
        return this;
    }

    public String toString() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6322));
        return 2l.b("h", (Object)2l.b("h", (Object)2l.b("h", (Object)2l.b("h", (Object)2l.b("h", (Object)2l.b("h", (Object)2l.b("h", (Object)2l.b("h", (Object)new StringBuilder(), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6323)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6324)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4930)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6325)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6326)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6327)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4931)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6328)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6329)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6330)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4932)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6331)), (long)l), (int)2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6332)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6333)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6334)), (long)l);
    }

    public boolean equals(Object object) {
        Object object2;
        block35: {
            block32: {
                2l l;
                long l2;
                block34: {
                    2l l3;
                    int n;
                    block33: {
                        block31: {
                            2l l4;
                            block29: {
                                block30: {
                                    Object object3;
                                    block26: {
                                        block27: {
                                            l2 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6335));
                                            n = 2l.7();
                                            try {
                                                try {
                                                    object3 = this;
                                                    if (n != 0) break block26;
                                                    if (object3 != object) break block27;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw 2l.a(numberFormatException);
                                                }
                                                return true;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw 2l.a(numberFormatException);
                                            }
                                        }
                                        object3 = object;
                                    }
                                    try {
                                        block28: {
                                            try {
                                                try {
                                                    if (object3 == null) break block28;
                                                    l4 = this;
                                                    if (n != 0) break block29;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw 2l.a(numberFormatException);
                                                }
                                                if (l4.getClass() == object.getClass()) break block30;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw 2l.a(numberFormatException);
                                            }
                                        }
                                        return false;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw 2l.a(numberFormatException);
                                    }
                                }
                                l4 = (2l)object;
                            }
                            l3 = l4;
                            try {
                                try {
                                    object2 = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6336)), (long)l2);
                                    l = l3;
                                    if (n != 0) break block31;
                                    if (object2 != 2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6337)), (long)l2)) break block32;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 2l.a(numberFormatException);
                                }
                                object2 = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6338)), (long)l2);
                                l = l3;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 2l.a(numberFormatException);
                            }
                        }
                        try {
                            try {
                                if (n != 0) break block33;
                                if (object2 != 2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6339)), (long)l2)) break block32;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 2l.a(numberFormatException);
                            }
                            object2 = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6340)), (long)l2);
                            l = l3;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 2l.a(numberFormatException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (n != 0) break block34;
                                if (object2 != 2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6341)), (long)l2)) break block32;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 2l.a(numberFormatException);
                            }
                            object2 = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6342)), (long)l2);
                            if (n != 0) break block35;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 2l.a(numberFormatException);
                        }
                        l = l3;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 2l.a(numberFormatException);
                    }
                }
                try {
                    if (object2 != 2l.b("r", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6343)), (long)l2)) break block32;
                    object2 = true;
                    break block35;
                }
                catch (NumberFormatException numberFormatException) {
                    throw 2l.a(numberFormatException);
                }
            }
            object2 = false;
        }
        return (boolean)object2;
    }

    public int hashCode() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6344));
        CallSite callSite = 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6345)), (long)l);
        reference var3_5 = 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 841)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6346)) ^ l)) * callSite + 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6347)), (long)l);
        var3_5 = 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 842)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6348)) ^ l)) * var3_5 + 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6349)), (long)l);
        var3_5 = 2l.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 843)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6350)) ^ l)) * var3_5 + 2l.b("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6351)), (long)l);
        return (int)var3_5;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                2l.a = dev.krypton.d.a(-8283598086885766387L, 8810054425848916551L, MethodHandles.lookup().lookupClass()).a(147322084344700L);
                var11 = 2l.a ^ 55375114099956L;
                var13_1 = (var11 ^ 1731653937192649675L) & 6967507581463386111L;
                2l.e = new Object[63];
                2l.f = new String[63];
                2l.a();
                2l.d = new HashMap<K, V>(13);
                2l.7(0);
                var0_2 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var11 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_4 = new long[22];
                var3_5 = 0;
                var4_6 = "r\u008c^\u0097SZ\u0091\u00b2y\u0004\u0091\u00a3h\u00bfe\u000b{E\u00e0\u00b9\u008d\u00b2\u00e6\u00af\u001b\u00bd:\u00bc*S\u00dd\u00ce\u00a6\u00c7\u001d\u00ba\u00a5\u00ea\u00b3\u00f3\u0004Gac\u00fc\u009eW\u00be\tzNT\u0096\u0081\u00c9\u00e6\u00bb\u00f2\u00f2\u00b83\t\u0093y\u00b0\u0080q\u00d8\u00dfHY\u0005\u00c6\u009b\u00d6\u001aaz8\u00e6\u00ee\u0098\u0089\u00abG\u00d3_?\u00b1/kk1\u00e4:\u001b\u00c0V\u0092\u00f5xK\u00ea\u00f6\u00b2\u00bb&\u00d0~\u00d9\u007f\u00f3F\u00d3\u00f7d\u00f2'\u00a5\u009a\u008f@\u00ec\u000f\u0088\u0002\u00c7\u0014\u008b\f\u00d9\u00d2\u00a9\u0010\u00aa-6\u00bf\u00f5 \u00bbz\u00fbq\u0015\u00c3\u00f8\u00eb\u00d8\r`\u0088\u00e0\u00ddTAdG\u00f2z";
                var5_7 = "r\u008c^\u0097SZ\u0091\u00b2y\u0004\u0091\u00a3h\u00bfe\u000b{E\u00e0\u00b9\u008d\u00b2\u00e6\u00af\u001b\u00bd:\u00bc*S\u00dd\u00ce\u00a6\u00c7\u001d\u00ba\u00a5\u00ea\u00b3\u00f3\u0004Gac\u00fc\u009eW\u00be\tzNT\u0096\u0081\u00c9\u00e6\u00bb\u00f2\u00f2\u00b83\t\u0093y\u00b0\u0080q\u00d8\u00dfHY\u0005\u00c6\u009b\u00d6\u001aaz8\u00e6\u00ee\u0098\u0089\u00abG\u00d3_?\u00b1/kk1\u00e4:\u001b\u00c0V\u0092\u00f5xK\u00ea\u00f6\u00b2\u00bb&\u00d0~\u00d9\u007f\u00f3F\u00d3\u00f7d\u00f2'\u00a5\u009a\u008f@\u00ec\u000f\u0088\u0002\u00c7\u0014\u008b\f\u00d9\u00d2\u00a9\u0010\u00aa-6\u00bf\u00f5 \u00bbz\u00fbq\u0015\u00c3\u00f8\u00eb\u00d8\r`\u0088\u00e0\u00ddTAdG\u00f2z".length();
                var2_8 = 0;
                while (true) {
                    var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                    v3 = var6_4;
                    v4 = var3_5++;
                    v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl32:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    var4_6 = "n%\u0011\u0089r\u00aaWPd\u00c7/>\u00b8\u000fi\u001c";
                    var5_7 = "n%\u0011\u0089r\u00aaWPd\u00c7/>\u00b8\u000fi\u001c".length();
                    var2_8 = 0;
                    while (true) {
                        var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                        v3 = var6_4;
                        v4 = var3_5++;
                        v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl45:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    break block9;
                    break;
                }
            }
            var8_10 = v5;
            var10_11 = var0_2.doFinal(new byte[]{(byte)(var8_10 >>> 56), (byte)(var8_10 >>> 48), (byte)(var8_10 >>> 40), (byte)(var8_10 >>> 32), (byte)(var8_10 >>> 24), (byte)(var8_10 >>> 16), (byte)(var8_10 >>> 8), (byte)var8_10});
            v7 = ((long)var10_11[0] & 255L) << 56 | ((long)var10_11[1] & 255L) << 48 | ((long)var10_11[2] & 255L) << 40 | ((long)var10_11[3] & 255L) << 32 | ((long)var10_11[4] & 255L) << 24 | ((long)var10_11[5] & 255L) << 16 | ((long)var10_11[6] & 255L) << 8 | (long)var10_11[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl58:
                // 1 sources

                ** continue;
            }
        }
        2l.b = var6_4;
        2l.c = new Integer[22];
        2l.9 = new 2l((int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), var13_1, (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)));
        2l.7q = new 2l((int)2l.a("g", (int)32444, (long)(6913428268798543056L ^ var11)), (int)2l.a("g", (int)31529, (long)(2607269837557989723L ^ var11)), var13_1, (int)2l.a("g", (int)31529, (long)(2607269837557989723L ^ var11)));
        2l.4 = new 2l((int)2l.a("g", (int)1551, (long)(5071120074172693625L ^ var11)), (int)2l.a("g", (int)20825, (long)(4992203804484905778L ^ var11)), var13_1, (int)2l.a("g", (int)20825, (long)(4992203804484905778L ^ var11)));
        2l.7P = new 2l((int)2l.a("g", (int)7648, (long)(8104512442801121169L ^ var11)), (int)2l.a("g", (int)2348, (long)(4164540175880745823L ^ var11)), var13_1, (int)2l.a("g", (int)2348, (long)(4164540175880745823L ^ var11)));
        2l.7t = new 2l(0, 0, var13_1, 0);
        2l.7C = new 2l((int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), 0, var13_1, 0);
        2l.3 = new 2l((int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), (int)2l.a("g", (int)27659, (long)(8346308980266505830L ^ var11)), var13_1, (int)2l.a("g", (int)24931, (long)(6706434508929407775L ^ var11)));
        2l.7y = new 2l((int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), (int)2l.a("g", (int)19462, (long)(2768495918552626812L ^ var11)), var13_1, 0);
        2l.7 = new 2l((int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), var13_1, 0);
        2l.1 = new 2l(0, (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), var13_1, 0);
        2l.7k = new 2l((int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), 0, var13_1, (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)));
        2l.7w = new 2l(0, (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)), var13_1, (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)));
        2l.5 = new 2l(0, 0, var13_1, (int)2l.a("g", (int)19621, (long)(3152820082981582545L ^ var11)));
    }

    public static void 7(int n) {
        2 = n;
    }

    public static int 7() {
        return 2;
    }

    public static int 9() {
        int n = 2l.7();
        if (n == 0) {
            return 106;
        }
        return 0;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6352))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 844));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4933)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4934)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4935), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 845))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 846))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 847))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2l.class, 848));
            2l.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 2l.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4936)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4937)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4938)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 3;
            case 2 -> 22;
            case 3 -> 37;
            case 4 -> 30;
            case 5 -> 58;
            case 6 -> 7;
            case 7 -> 4;
            case 8 -> 15;
            case 9 -> 59;
            case 10 -> 10;
            case 11 -> 52;
            case 12 -> 49;
            case 13 -> 19;
            case 14 -> 43;
            case 15 -> 29;
            case 16 -> 50;
            case 17 -> 0;
            case 18 -> 27;
            case 19 -> 13;
            case 20 -> 62;
            case 21 -> 8;
            case 22 -> 1;
            case 23 -> 51;
            case 24 -> 41;
            case 25 -> 24;
            case 26 -> 39;
            case 27 -> 33;
            case 28 -> 21;
            case 29 -> 32;
            case 30 -> 5;
            case 31 -> 63;
            case 32 -> 26;
            case 33 -> 36;
            case 34 -> 55;
            case 35 -> 61;
            case 36 -> 38;
            case 37 -> 46;
            case 38 -> 31;
            case 39 -> 60;
            case 40 -> 44;
            case 41 -> 6;
            case 42 -> 48;
            case 43 -> 56;
            case 44 -> 14;
            case 45 -> 20;
            case 46 -> 18;
            case 47 -> 17;
            case 48 -> 57;
            case 49 -> 54;
            case 50 -> 9;
            case 51 -> 23;
            case 52 -> 47;
            case 53 -> 45;
            case 54 -> 16;
            case 55 -> 12;
            case 56 -> 40;
            case 57 -> 2;
            case 58 -> 53;
            case 59 -> 42;
            case 60 -> 35;
            case 61 -> 28;
            case 62 -> 34;
            default -> 25;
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
        2l.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4939);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4940);
        objectArray[2] = Integer.TYPE;
        2l.f[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4941);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4942);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4943);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4944);
        objectArray[6] = Boolean.TYPE;
        2l.f[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4945);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4946);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4947);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4948);
        objectArray[10] = Void.TYPE;
        2l.f[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4949);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4950);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4951);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4952);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4953);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4954);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4955);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4956);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4957);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4958);
        objectArray[20] = Double.TYPE;
        2l.f[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4959);
        objectArray[21] = Long.TYPE;
        2l.f[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4960);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4961);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4962);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4963);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4964);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4965);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4966);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4967);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4968);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4969);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4970);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4971);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4972);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4973);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4974);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4975);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4976);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4977);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4978);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4979);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4980);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4981);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4982);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4983);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4984);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4985);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4986);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4987);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4988);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4989);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4990);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4991);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4992);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4993);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4994);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4995);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4996);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4997);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4998);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 4999);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5000);
        Object[] objectArray2 = objectArray;
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5001);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 2l.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                2l.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 2l.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 2l.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 2l.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 2l.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2l.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2l.a(clazz3, string2, clazz2)) != null) {
                    2l.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2l.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2l.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5002))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6353), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5003)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 2l.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2l.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2l.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 2l.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2l.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2l.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2l.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5004))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6354), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2l.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2l.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5005))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2l.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2l.class, 6355), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5006)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5007));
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
            if (c == 'r' || c == 'a' || c == 'O' || c == 'Y') {
                field = 2l.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2l.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5008)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5009)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5010)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 2l.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5011)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5012)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2l.class, 5013)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2l.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(2l.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

