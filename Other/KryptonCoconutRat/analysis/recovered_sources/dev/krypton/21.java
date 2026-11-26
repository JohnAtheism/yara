/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3h;
import dev.krypton.6X;
import dev.krypton.9Z;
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
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public abstract class 21
extends class_437
implements 6X,
9Z {
    protected static final 2l 6;
    protected static final 2l 9;
    protected static final 2l 0;
    protected static final 2l 7;
    protected static final 2l 0Z;
    protected static final 2l 0t;
    protected static final 2l 0A;
    protected static final 2l 03;
    protected static final 2l 0f;
    protected static final 2l 2;
    private static final 2l 5;
    private static final 2l 1;
    private static final 2l 4;
    private final 2l 8;
    private final String 06;
    protected int 3;
    protected int 0h;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final Object[] i;
    private static final String[] j;

    protected 21(String string, char c, int n, char c2) {
        long l = ((long)c << 48 | (long)n << 32 >>> 16 | (long)c2 << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4246))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4247));
        int n2 = (int)(l2 >>> 48);
        int n3 = (int)(l2 << 16 >>> 48);
        int n4 = (int)(l2 << 32 >>> 32);
        super((class_2561)class_2561.method_43473());
        this.8 = new 2l((short)n2, (char)n3, n4);
        this.06 = string;
    }

    protected abstract int 7(Object[] var1);

    protected abstract int 4(Object[] var1);

    protected int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 526)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4248)) ^ l));
    }

    public String 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4249)), (long)l);
    }

    protected abstract void 9(Object[] var1);

    @Override
    public final void 0Y(Object[] objectArray) {
        CallSite callSite;
        double d2;
        double d3;
        double d4;
        double d5;
        CallSite callSite2;
        Object object = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        Object object2 = (Integer)objectArray[3];
        class_332 class_3322 = (class_332)objectArray[0];
        float f = ((Float)objectArray[4]).floatValue();
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4250))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4251));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4252))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4253));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4254))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4255));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4256))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4257));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4258))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4259));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4260))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4261));
        long l9 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4262))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4263));
        long l10 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4264))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4265));
        long l11 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4266))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4267));
        long l12 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4268))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4269));
        long l13 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4270))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4271));
        long l14 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4272))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4273));
        int n = (int)(l14 >>> 32);
        int n2 = (int)(l14 << 32 >>> 48);
        int n3 = (int)(l14 << 48 >>> 48);
        long l15 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4274))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4275));
        long l16 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4276))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4277));
        long l17 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4278))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4279));
        long l18 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4280))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4281));
        long l19 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4282))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4283));
        long l20 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4284))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4285));
        long l21 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4286))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4287));
        long l22 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4288))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4289));
        long l23 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4290))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4291));
        long l24 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4292))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4293));
        long l25 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4294))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4295));
        long l26 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4296))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4297));
        long l27 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4298))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4299));
        long l28 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4300))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4301));
        long l29 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4302))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4303));
        long l30 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4304))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4305));
        long l31 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4306))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4307));
        CallSite callSite3 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4308)), (long)l);
        int n4 = 1Z.0();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = class_3322;
        objectArray2[0] = l11;
        21.c("\u00e5", (Object)callSite3, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4309)), (long)l);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = (int)((char)n3);
        objectArray3[2] = (int)((short)n2);
        objectArray3[1] = (double)object;
        objectArray3[0] = n;
        object = 21.c("\u00e5", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4310)), (long)l);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = (int)((char)n3);
        objectArray4[2] = (int)((short)n2);
        objectArray4[1] = (double)object2;
        objectArray4[0] = n;
        object2 = 21.c("\u00e5", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4311)), (long)l);
        int n5 = n4;
        CallSite callSite4 = 21.c("\u00e5", (Object)21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4312)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4313)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4314)), (long)l);
        CallSite callSite5 = 21.c("\u00e5", (Object)21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4315)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4316)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4317)), (long)l);
        try {
            callSite2 = callSite3;
            d5 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 197);
            d4 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 198);
            d3 = (double)callSite4;
            d2 = (double)callSite5;
            callSite = 21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4318)), (long)l), (long)l6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4319)), (long)l) != false ? 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4320)), (long)l) : 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4321)), (long)l);
        }
        catch (2Q q) {
            throw 21.a(q);
        }
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = l28;
        objectArray5[4] = callSite;
        objectArray5[3] = d2;
        objectArray5[2] = d3;
        objectArray5[1] = d4;
        objectArray5[0] = d5;
        21.c("\u00e5", (Object)callSite2, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4322)), (long)l);
        int n6 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 527);
        CallSite callSite6 = 21.c("\u00e5", (Object)this, (Object)new Object[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4323)), (long)l);
        long l32 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4324)) ^ l;
        CallSite callSite7 = 21.c("\u00e5", (Object)this, (Object)new Object[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4325)), (long)l);
        21.c("\u00b5", (Object)this, (int)((callSite4 - callSite6) / 2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4326)), (long)l);
        21.c("\u00b5", (Object)this, (int)((callSite5 - callSite7) / 2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4327)), (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l16;
        CallSite callSite8 = 21.c("\u00e5", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4328)), (long)l);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l23;
        Object[] objectArray8 = new Object[8];
        objectArray8[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 200);
        objectArray8[6] = 21.c("\u00ca", (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4333)), (long)l);
        objectArray8[5] = l29;
        objectArray8[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 199);
        objectArray8[3] = (double)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4332)), (long)l) + callSite7);
        objectArray8[2] = (double)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4331)), (long)l) + callSite6);
        objectArray8[1] = (double)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4330)), (long)l);
        objectArray8[0] = (double)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4329)), (long)l);
        21.c("\u00e5", (Object)callSite3, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4334)), (long)l);
        Object[] objectArray9 = new Object[10];
        objectArray9[9] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 204);
        objectArray9[8] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 203);
        objectArray9[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 202);
        objectArray9[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 201);
        objectArray9[5] = (double)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4339)), (long)l) + callSite8);
        objectArray9[4] = (double)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4338)), (long)l) + callSite6);
        objectArray9[3] = (double)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4337)), (long)l);
        objectArray9[2] = (double)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4336)), (long)l);
        objectArray9[1] = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4335)), (long)l);
        objectArray9[0] = l3;
        21.c("\u00e5", (Object)callSite3, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4340)), (long)l);
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = 1;
        objectArray10[1] = l12;
        objectArray10[0] = (int)21.b("u", (int)n6, (long)l32);
        CallSite callSite9 = 21.c("\u00ca", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4341)), (long)l);
        Object[] objectArray11 = new Object[2];
        objectArray11[1] = l22;
        objectArray11[0] = callSite9;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = 0;
        objectArray12[0] = l9;
        21.c("\u00e5", (Object)21.c("\u00e5", (Object)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4342)), (long)l), (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4343)), (long)l), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4344)), (long)l);
        reference var75_46 = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4345)), (long)l) + callSite6 / 2;
        reference var76_47 = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4346)), (long)l) + callSite8;
        Object[] objectArray13 = new Object[9];
        objectArray13[8] = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4351)), (long)l);
        objectArray13[7] = callSite9;
        objectArray13[6] = callSite9;
        objectArray13[5] = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4350)), (long)l);
        objectArray13[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 205);
        objectArray13[3] = (double)(var75_46 - 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4349)), (long)l));
        objectArray13[2] = (double)var76_47;
        objectArray13[1] = l20;
        objectArray13[0] = (double)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4348)), (long)l);
        21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4347)), (long)l), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4352)), (long)l);
        Object[] objectArray14 = new Object[9];
        objectArray14[8] = callSite9;
        objectArray14[7] = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4356)), (long)l);
        objectArray14[6] = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4355)), (long)l);
        objectArray14[5] = callSite9;
        objectArray14[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 206);
        objectArray14[3] = (double)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4354)), (long)l) + callSite6 - var75_46);
        objectArray14[2] = (double)var76_47;
        objectArray14[1] = l20;
        objectArray14[0] = (double)var75_46;
        21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4353)), (long)l), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4357)), (long)l);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l15;
        21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4358)), (long)l), (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4359)), (long)l);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l27;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l13;
        21.c("\u00e5", (Object)21.c("\u00ca", (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4360)), (long)l), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4361)), (long)l);
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l4;
        21.c("\u00ca", (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4362)), (long)l);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l27;
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l19;
        21.c("\u00e5", (Object)21.c("\u00ca", (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4363)), (long)l), (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4364)), (long)l);
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l21;
        21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4365)), (long)l), (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4366)), (long)l);
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l25;
        Object[] objectArray23 = new Object[3];
        objectArray23[2] = (double)(callSite6 - 21.b("u", (int)157, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4368)) ^ l)));
        objectArray23[1] = 21.c("\u00e5", (Object)this, (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4367)), (long)l);
        objectArray23[0] = l24;
        CallSite callSite10 = 21.c("\u00e5", (Object)callSite3, (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4369)), (long)l);
        Object[] objectArray24 = new Object[2];
        objectArray24[1] = callSite10;
        objectArray24[0] = l5;
        CallSite callSite11 = 21.c("\u00e5", (Object)callSite3, (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4370)), (long)l);
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l17;
        Object[] objectArray26 = new Object[5];
        objectArray26[4] = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4374)), (long)l);
        objectArray26[3] = l18;
        objectArray26[2] = (double)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4372)), (long)l) + ((double)callSite8 - 21.c("\u00e5", (Object)callSite3, (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4373)), (long)l)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 208));
        objectArray26[1] = (double)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4371)), (long)l) + callSite6 / 2) - callSite11 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 207));
        objectArray26[0] = callSite10;
        21.c("\u00e5", (Object)callSite3, (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4375)), (long)l);
        Object[] objectArray27 = new Object[1];
        objectArray27[0] = l7;
        CallSite callSite12 = 21.c("\u00e5", (Object)this, (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4376)), (long)l);
        Object[] objectArray28 = new Object[1];
        objectArray28[0] = l31;
        Object[] objectArray29 = new Object[1];
        objectArray29[0] = l30;
        Object[] objectArray30 = new Object[1];
        objectArray30[0] = l31;
        Object[] objectArray31 = new Object[1];
        objectArray31[0] = l30;
        Object[] objectArray32 = new Object[7];
        objectArray32[6] = (int)callSite12;
        objectArray32[5] = (int)callSite12;
        objectArray32[4] = l8;
        objectArray32[3] = (int)21.c("\u00e5", (Object)this, (Object)objectArray31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4380)), (long)l);
        objectArray32[2] = (int)21.c("\u00e5", (Object)this, (Object)objectArray30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4379)), (long)l);
        objectArray32[1] = (double)object2;
        objectArray32[0] = (double)object;
        Object[] objectArray33 = new Object[6];
        objectArray33[5] = (boolean)21.c("\u00e5", (Object)this, (Object)objectArray32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4381)), (long)l);
        objectArray33[4] = (int)callSite12;
        objectArray33[3] = (int)21.c("\u00e5", (Object)this, (Object)objectArray29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4378)), (long)l);
        objectArray33[2] = (int)21.c("\u00e5", (Object)this, (Object)objectArray28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4377)), (long)l);
        objectArray33[1] = l10;
        objectArray33[0] = callSite3;
        21.c("\u00ca", (Object)objectArray33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4382)), (long)l);
        reference var81_51 = 21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4383)), (long)l) + callSite8 + true;
        reference var82_52 = callSite7 - callSite8 - true;
        try {
            Object[] objectArray34 = new Object[8];
            objectArray34[7] = Float.valueOf(f);
            objectArray34[6] = object2;
            objectArray34[5] = object;
            objectArray34[4] = (int)var82_52;
            objectArray34[3] = (int)callSite6;
            objectArray34[2] = (int)var81_51;
            objectArray34[1] = (int)21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4384)), (long)l);
            objectArray34[0] = callSite3;
            21.c("\u00e5", (Object)this, (Object)objectArray34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4385)), (long)l);
            if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4386))) {
                Object[] objectArray35 = new Object[1];
                objectArray35[0] = l26;
                21.c("\u00e5", (Object)callSite3, (Object)objectArray35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4387)), (long)l);
                if (n5 != 0) {
                    dev.krypton.0Z.7(new String[3]);
                }
            }
        }
        catch (2Q q) {
            throw 21.a(q);
        }
    }

    private int 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4388))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4389));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (int)21.c("\u00ca", (int)21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 528)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4390)) ^ l)), (int)(21.c("\u00e5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4391)), (long)l) - 21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 529)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4392)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4393)), (long)l);
    }

    private int 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4394))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4395));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (int)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4396)), (long)l) + 21.c("\u00e5", (Object)this, (Object)new Object[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4397)), (long)l) - 21.c("\u00e5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4398)), (long)l) - 21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 530)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4399)) ^ l)));
    }

    private int 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4400))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4401));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4402))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4403));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        return (int)(21.c("b", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4404)), (long)l) + (21.c("\u00e5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4405)), (long)l) - 21.c("\u00e5", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4406)), (long)l)) / 2);
    }

    protected void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4407)), (long)l), (Object)21.c("b", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4408)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4409)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4410)), (long)l);
    }

    public boolean method_25402(class_11909 class_119092, boolean bl) {
        21 v3;
        block4: {
            block5: {
                long l;
                long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4411));
                long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4412))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4413));
                int n = (int)(l3 >>> 32);
                int n2 = (int)(l3 << 32 >>> 48);
                int n3 = (int)(l3 << 48 >>> 48);
                long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4414))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4415));
                long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4416))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4417));
                long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4418))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4419));
                long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4420))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4421));
                long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4422))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4423));
                int n4 = 1Z.0();
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                CallSite callSite = 21.c("\u00e5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4424)), (long)l);
                try {
                    try {
                        v3 = this;
                        if (n4 != 0) break block4;
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = (int)((char)n3);
                        objectArray2[2] = (int)((short)n2);
                        objectArray2[1] = (double)21.c("\u00e5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4425)), (long)l);
                        objectArray2[0] = n;
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = (int)((char)n3);
                        objectArray3[2] = (int)((short)n2);
                        objectArray3[1] = (double)21.c("\u00e5", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4427)), (long)l);
                        objectArray3[0] = n;
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l8;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l5;
                        Object[] objectArray6 = new Object[7];
                        objectArray6[6] = (int)callSite;
                        objectArray6[5] = (int)callSite;
                        objectArray6[4] = l6;
                        objectArray6[3] = (int)21.c("\u00e5", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4430)), (long)l);
                        objectArray6[2] = (int)21.c("\u00e5", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4429)), (long)l);
                        objectArray6[1] = (double)21.c("\u00e5", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4428)), (long)l);
                        objectArray6[0] = (double)21.c("\u00e5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4426)), (long)l);
                        if (21.c("\u00e5", (Object)v3, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4431)), (long)l) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 21.a(q);
                    }
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l7;
                    21.c("\u00e5", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4432)), (long)l);
                    return true;
                }
                catch (2Q q) {
                    throw 21.a(q);
                }
            }
            v3 = this;
        }
        return super.method_25402(class_119092, bl);
    }

    protected int 3(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[2];
        double d2 = (Double)objectArray[1];
        int n3 = (Integer)objectArray[3];
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
        return (int)(d2 * (double)21.c("\u00e5", (Object)21.c("\u00e5", (Object)21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4433)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4434)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4435)), (long)l));
    }

    protected boolean 5(Object[] objectArray) {
        int n;
        block18: {
            block15: {
                double d2;
                int n2;
                int n3;
                int n4;
                block17: {
                    double d3;
                    double d4;
                    block16: {
                        long l;
                        block14: {
                            double d5 = (Double)objectArray[0];
                            int n5 = (Integer)objectArray[5];
                            l = (Long)objectArray[4];
                            d4 = (Double)objectArray[1];
                            n4 = (Integer)objectArray[3];
                            n3 = (Integer)objectArray[6];
                            int n6 = (Integer)objectArray[2];
                            l = a ^ l;
                            n2 = 1Z.0();
                            try {
                                try {
                                    d2 = d5;
                                    d3 = n6;
                                    if (n2 != 0) break block14;
                                    if (!(d2 >= d3)) break block15;
                                }
                                catch (2Q q) {
                                    throw 21.a(q);
                                }
                                d2 = d5;
                                d3 = n6 + n5;
                            }
                            catch (2Q q) {
                                throw 21.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (n2 != 0) break block16;
                                    if (!(d2 <= d3)) break block15;
                                }
                                catch (2Q q) {
                                    throw 21.a(q);
                                }
                                d2 = d4;
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4436)) || n2 != 0) break block17;
                            }
                            catch (2Q q) {
                                throw 21.a(q);
                            }
                            d3 = n4;
                        }
                        catch (2Q q) {
                            throw 21.a(q);
                        }
                    }
                    try {
                        if (!(d2 >= d3)) break block15;
                        d2 = d4;
                    }
                    catch (2Q q) {
                        throw 21.a(q);
                    }
                }
                try {
                    double d6 = d2 - (double)(n4 + n3);
                    n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                    if (n2 != 0) break block18;
                    if (n > 0) break block15;
                }
                catch (2Q q) {
                    throw 21.a(q);
                }
                n = 1;
                break block18;
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    protected void 8(Object[] var1_1) {
        block23: {
            block28: {
                block26: {
                    block25: {
                        block24: {
                            block22: {
                                block19: {
                                    block27: {
                                        block20: {
                                            block21: {
                                                var10_2 = (Integer)var1_1[4];
                                                var6_3 = (2l)var1_1[2];
                                                var8_4 = (Long)var1_1[3];
                                                var4_5 = (Integer)var1_1[7];
                                                var2_6 = (Integer)var1_1[6];
                                                var7_7 = (String)var1_1[1];
                                                var5_8 = (3h)var1_1[0];
                                                var3_9 = (Integer)var1_1[5];
                                                v0 = var8_4 = 21.a ^ var8_4;
                                                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4437))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4438));
                                                var11_10 = (int)(v1 >>> 48);
                                                var12_11 = (int)(v1 << 16 >>> 32);
                                                var13_12 = (int)(v1 << 48 >>> 48);
                                                var14_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4439))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4440));
                                                var16_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4441))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4442));
                                                var18_15 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4443))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4444));
                                                var20_16 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4445))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4446));
                                                var22_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4447))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4448));
                                                var24_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4450));
                                                var26_19 = 1Z.5();
                                                try {
                                                    v2 = 21.a("q", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 531)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4451)) ^ var8_4));
                                                    if (var26_19 == 0) break block19;
                                                    v3 /* !! */  = 21.c("\u00e5", (Object)v2, (Object)var7_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4452)), (long)var8_4);
                                                    if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4453))) break block20;
                                                    if (v3 /* !! */  == false) break block21;
                                                }
                                                catch (2Q v4) {
                                                    throw 21.a(v4);
                                                }
                                                var27_20 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4454)), (long)var8_4);
                                                v3 /* !! */  = (CallSite)var26_19;
                                                v5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4455);
                                                v6 = var8_4;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4456)) <= var8_4) break block27;
                                                var28_21 = 21.c("Y", (long)v5, (long)v6);
                                                if (v3 /* !! */  != false) break block23;
                                            }
                                            v3 /* !! */  =  /* dynamic constant */ (CallSite)(CallSite)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 532);
                                        }
                                        v5 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4457);
                                        v6 = var8_4;
                                    }
                                    v2 = 21.a("q", (int)v3 /* !! */ , (long)(v5 ^ v6));
                                }
                                try {
                                    v7 = 21.c("\u00e5", (Object)v2, (Object)var7_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4458)), (long)var8_4);
                                    if (var26_19 == 0) break block22;
                                    if (v7 != false) {
                                    }
                                    ** GOTO lbl62
                                }
                                catch (2Q v8) {
                                    throw 21.a(v8);
                                }
                                var27_20 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4459)), (long)var8_4);
                                if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4460))) ** GOTO lbl62
                                var28_21 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4461)), (long)var8_4);
                                try {
                                    try {
                                        if (var26_19 != 0) break block23;
lbl62:
                                        // 3 sources

                                        v9 = this;
                                        v10 = var6_3;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4462)) < var8_4 || var26_19 == 0) break block24;
                                    }
                                    catch (2Q v11) {
                                        throw 21.a(v11);
                                    }
                                    v12 = new Object[4];
                                    v12[3] = (int)((char)var13_12);
                                    v12[2] = var12_11;
                                    v12[1] = (int)((char)var11_10);
                                    v12[0] = v10;
                                    v7 = 21.c("\u00e5", (Object)v9, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4463)), (long)var8_4);
                                }
                                catch (2Q v13) {
                                    throw 21.a(v13);
                                }
                            }
                            if (v7 == false) ** GOTO lbl85
                            var27_20 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4464)), (long)var8_4);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4465)) < var8_4) ** GOTO lbl85
                            var28_21 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4466)), (long)var8_4);
                            try {
                                try {
                                    if (var26_19 != 0) break block23;
lbl85:
                                    // 3 sources

                                    v9 = this;
                                    if (var26_19 == 0) break block25;
                                }
                                catch (2Q v14) {
                                    throw 21.a(v14);
                                }
                                v10 = var6_3;
                            }
                            catch (2Q v15) {
                                throw 21.a(v15);
                            }
                        }
                        try {
                            v16 = new Object[2];
                            v16[1] = v10;
                            v16[0] = var18_15;
                            if (21.c("\u00e5", (Object)v9, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4467)), (long)var8_4) == false) break block26;
                            v9 = this;
                        }
                        catch (2Q v17) {
                            throw 21.a(v17);
                        }
                    }
                    v18 = new Object[1];
                    v18[0] = var22_17;
                    v19 = 21.c("\u00e5", (Object)v9, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4468)), (long)var8_4);
                    if (var8_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4469))) break block28;
                    var27_20 = v19;
                    var28_21 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4470)), (long)var8_4);
                    if (var26_19 != 0) break block23;
                }
                v19 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4471)), (long)var8_4);
            }
            var27_20 = v19;
            var28_21 = 21.c("Y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4472)), (long)var8_4);
        }
        v20 = new Object[8];
        v20[7] = 5;
        v20[6] = var4_5;
        v20[5] = var2_6;
        v20[4] = var3_9;
        v20[3] = var10_2;
        v20[2] = var28_21;
        v20[1] = var5_8;
        v20[0] = var24_18;
        21.c("\u00e5", (Object)this, (Object)v20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4473)), (long)var8_4);
        v21 = new Object[2];
        v21[1] = var7_7;
        v21[0] = var20_16;
        var29_22 = 21.c("\u00e5", (Object)var5_8, (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4474)), (long)var8_4);
        v22 = new Object[1];
        v22[0] = var14_13;
        v23 = new Object[5];
        v23[4] = var27_20;
        v23[3] = var16_14;
        v23[2] = (double)var3_9 + ((double)var4_5 - 21.c("\u00e5", (Object)var5_8, (Object)v22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4475)), (long)var8_4)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 211));
        v23[1] = (double)var10_2 + (double)var2_6 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 209)) - var29_22 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 21.class, 210));
        v23[0] = var7_7;
        21.c("\u00e5", (Object)var5_8, (Object)v23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4476)), (long)var8_4);
    }

    protected void 3(Object[] objectArray) {
        3h h = (3h)objectArray[1];
        int n = (Integer)objectArray[3];
        2l l = (2l)objectArray[2];
        int n2 = (Integer)objectArray[6];
        int n3 = (Integer)objectArray[5];
        int n4 = (Integer)objectArray[7];
        long l2 = (Long)objectArray[0];
        int n5 = (Integer)objectArray[4];
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4477))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4478));
        Object[] objectArray2 = new Object[7];
        objectArray2[6] = (double)n4;
        objectArray2[5] = (double)(n5 + n2);
        objectArray2[4] = (double)(n + n3);
        objectArray2[3] = (double)n5;
        objectArray2[2] = l3;
        objectArray2[1] = (double)n;
        objectArray2[0] = l;
        21.c("\u00e5", (Object)h, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4479)), (long)l2);
    }

    private boolean 4(Object[] objectArray) {
        Object object;
        block15: {
            block13: {
                CallSite callSite;
                long l;
                block14: {
                    CallSite callSite2;
                    int n;
                    2l l2;
                    block12: {
                        l = (Long)objectArray[0];
                        l2 = (2l)objectArray[1];
                        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4480))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4481));
                        n = 1Z.5();
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        callSite2 = 21.c("\u00e5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4482)), (long)l);
                        try {
                            try {
                                object = 21.c("b", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4483)), (long)l);
                                if (n == 0) break block12;
                                if (object != 21.c("b", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4484)), (long)l)) break block13;
                            }
                            catch (2Q q) {
                                throw 21.a(q);
                            }
                            object = 21.c("b", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4485)), (long)l);
                        }
                        catch (2Q q) {
                            throw 21.a(q);
                        }
                    }
                    try {
                        try {
                            try {
                                callSite = callSite2;
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4486)) || n == 0) break block14;
                                if (object != 21.c("b", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4487)), (long)l)) break block13;
                            }
                            catch (2Q q) {
                                throw 21.a(q);
                            }
                            object = 21.c("b", (Object)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4488)), (long)l);
                            if (n == 0) break block15;
                        }
                        catch (2Q q) {
                            throw 21.a(q);
                        }
                        callSite = callSite2;
                    }
                    catch (2Q q) {
                        throw 21.a(q);
                    }
                }
                try {
                    if (object != 21.c("b", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4489)), (long)l)) break block13;
                    object = true;
                    break block15;
                }
                catch (2Q q) {
                    throw 21.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    private boolean 0(Object[] objectArray) {
        Object object;
        block16: {
            block14: {
                2l l;
                int n;
                long l2;
                int n2;
                2l l3;
                block15: {
                    block13: {
                        l3 = (2l)objectArray[0];
                        int n3 = (Integer)objectArray[1];
                        int n4 = (Integer)objectArray[2];
                        n2 = (Integer)objectArray[3];
                        l2 = ((long)n3 << 48 | (long)n4 << 32 >>> 16 | (long)n2 << 48 >>> 48) ^ a;
                        n = 1Z.0();
                        try {
                            try {
                                l = l3;
                                if (n != 0) break block13;
                                if (21.c("b", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4490)), (long)l2) <= 21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 533)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4491)) ^ l2))) break block14;
                            }
                            catch (2Q q) {
                                throw 21.a(q);
                            }
                            l = l3;
                        }
                        catch (2Q q) {
                            throw 21.a(q);
                        }
                    }
                    try {
                        try {
                            if (n != 0) break block15;
                            if (21.c("b", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4492)), (long)l2) <= 21.c("b", (Object)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4493)), (long)l2) + 21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 534)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4494)) ^ l2))) break block14;
                        }
                        catch (2Q q) {
                            throw 21.a(q);
                        }
                        l = l3;
                    }
                    catch (2Q q) {
                        throw 21.a(q);
                    }
                }
                try {
                    try {
                        object = 21.c("b", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4495)), (long)l2);
                        Object object2 = n;
                        if (n2 >= 0) {
                            if (object2 != 0) break block16;
                            object2 = 21.c("b", (Object)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4496)), (long)l2) + 21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 535)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4497)) ^ l2));
                        }
                        if (object <= object2) break block14;
                    }
                    catch (2Q q) {
                        throw 21.a(q);
                    }
                    object = true;
                    break block16;
                }
                catch (2Q q) {
                    throw 21.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    protected 2l 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4498))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4499));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 1;
        objectArray2[1] = l2;
        objectArray2[0] = (int)21.b("u", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 536)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4500)) ^ l));
        return 21.c("\u00ca", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4501)), (long)l);
    }

    public void method_25420(class_332 class_3322, int n, int n2, float f) {
    }

    public boolean method_25422() {
        return false;
    }

    public final void method_25394(class_332 class_3322, int n, int n2, float f) {
    }

    public boolean method_25421() {
        return false;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    21.a = d.a(-6997822667539025526L, 5033370743344739040L, MethodHandles.lookup().lookupClass()).a(91384880823313L);
                    v0 = var20 = 21.a ^ 121242343890190L;
                    var22_1 = (v0 ^ 6989727243069873640L) & 616409565356323835L;
                    var24_2 = (v0 ^ -2223063072553274407L) & 2042727505833622397L;
                    21.i = new Object[132];
                    21.j = new String[132];
                    21.b();
                    21.e = new HashMap<K, V>(13);
                    var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v1 = SecretKeyFactory.getInstance("DES");
                    v2 = new byte[8];
                    v3 = v2;
                    v2[0] = (byte)(var20 >>> 56);
                    for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                        v3 = v3;
                        v3[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                    }
                    var11_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                    var18_5 = new String[2];
                    var16_6 = 0;
                    var15_7 = "G\u0088\u00f4\u0014\u00be6\u001e\u0099\u008f[\u0007.\u00e1\u00da\u0085D\u0010\u0016\u00dc\u00c1`Qa\u00a7\u0005\u0014\u00dc\u00ael\u00a91?\u00d7";
                    var17_8 = "G\u0088\u00f4\u0014\u00be6\u001e\u0099\u008f[\u0007.\u00e1\u00da\u0085D\u0010\u0016\u00dc\u00c1`Qa\u00a7\u0005\u0014\u00dc\u00ael\u00a91?\u00d7".length();
                    var14_9 = 16;
                    var13_10 = -1;
lbl26:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var18_5[var16_6++] = 21.a(var19_11).intern();
                        if ((var13_10 += var14_9) < var17_8) {
                            var14_9 = var15_7.charAt(var13_10);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v4 = ++var13_10;
                    var19_11 = var11_3.doFinal(var15_7.substring(v4, v4 + var14_9).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                21.b = var18_5;
                21.c = new String[2];
                21.h = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                v5 = SecretKeyFactory.getInstance("DES");
                v6 = new byte[8];
                v7 = v6;
                v6[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v7 = v7;
                    v7[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(2, (Key)v5.generateSecret(new DESKeySpec(v7)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[39];
                var3_15 = 0;
                var4_16 = "\u00a6\u00b7\u008d\u00e4\u00c2m\u008f:P\u00d5\u0007\u001f\u001cpXE|:\u0003G.B-\u00d6\u00f8C\u0012\u00de\u0091\u0004\u009e\u00f7\u00a2\u0019D\u0095~\u0081\u00c2\u00de\u00f6Y5\u0000\u008a\u00fc\u009c\u0097\u00f6\u0090\u00d8~\u00bd\u00c1\u00a2\u00d8\u00b6\u00a6\u0099\u00a6*Az\u00e9\u0088\u00b1\u0014J%:\u00fe\u009d\u001a\u00cb\u0010\u0087\t\u00aa\u007f\u00f1f\u00c7W\u00dbj\u0087y\u00fe\u0080\u00dai\u008a\u00009\u00e1\u0006\u009d\u0001:le\u00b1K%\u008c\np\u0084\u00b2\u0006\t\u00e2m\u0089'I\u007f\u00ea\u00d4\f\u00dfl\u00bcz\u00e7\u00db\u00fd,\u00aa\u001ek\u00dd2J\u00848\u0093\u00a0)\\I\u00dc\u00b2\u009cL\\K5q\u00fe\u00bew3t\u00a7y\u009bW\u0098`\u00eczn\u000b@?\u00f4?\"u\u00e3#\u00d6G\u00fa\u00c2\u00d7So\u00d3)\u00e8\"\u00da.&\u00edg2\u00ca:j\u0000\u00ca\u0000\u0091\u001a\u0095-n\u00fd\u00f2\u001c\u0093\u00fd)z\u00a6\u00e2\u00c7pj\u00c9O\u00fb\u00c4l\u008e\u0016\u0080O\u0018OL\u00ea:\u0003\u0015b<:\u00af\u00a4\u00c3\u0007W:\u00d5q\u00b46\u0084:\u00fb\u00f5\u00a3\b\u0019\u008e\u00b0N\u0012\u00c7\u00b7^\u00bdj\u0093\u007fr\u0098\u00dc8\u0083\u00a2\u00ae\u000eD\u00eb@\u00bc\u00c7\u00fcj\u00ea\u00d9bo\u00a39mO%&\u00b6\u001f\u00df\u00cb6\u00c1\u001bO\u00f5\u0011\u00e3\u00b7";
                var5_17 = "\u00a6\u00b7\u008d\u00e4\u00c2m\u008f:P\u00d5\u0007\u001f\u001cpXE|:\u0003G.B-\u00d6\u00f8C\u0012\u00de\u0091\u0004\u009e\u00f7\u00a2\u0019D\u0095~\u0081\u00c2\u00de\u00f6Y5\u0000\u008a\u00fc\u009c\u0097\u00f6\u0090\u00d8~\u00bd\u00c1\u00a2\u00d8\u00b6\u00a6\u0099\u00a6*Az\u00e9\u0088\u00b1\u0014J%:\u00fe\u009d\u001a\u00cb\u0010\u0087\t\u00aa\u007f\u00f1f\u00c7W\u00dbj\u0087y\u00fe\u0080\u00dai\u008a\u00009\u00e1\u0006\u009d\u0001:le\u00b1K%\u008c\np\u0084\u00b2\u0006\t\u00e2m\u0089'I\u007f\u00ea\u00d4\f\u00dfl\u00bcz\u00e7\u00db\u00fd,\u00aa\u001ek\u00dd2J\u00848\u0093\u00a0)\\I\u00dc\u00b2\u009cL\\K5q\u00fe\u00bew3t\u00a7y\u009bW\u0098`\u00eczn\u000b@?\u00f4?\"u\u00e3#\u00d6G\u00fa\u00c2\u00d7So\u00d3)\u00e8\"\u00da.&\u00edg2\u00ca:j\u0000\u00ca\u0000\u0091\u001a\u0095-n\u00fd\u00f2\u001c\u0093\u00fd)z\u00a6\u00e2\u00c7pj\u00c9O\u00fb\u00c4l\u008e\u0016\u0080O\u0018OL\u00ea:\u0003\u0015b<:\u00af\u00a4\u00c3\u0007W:\u00d5q\u00b46\u0084:\u00fb\u00f5\u00a3\b\u0019\u008e\u00b0N\u0012\u00c7\u00b7^\u00bdj\u0093\u007fr\u0098\u00dc8\u0083\u00a2\u00ae\u000eD\u00eb@\u00bc\u00c7\u00fcj\u00ea\u00d9bo\u00a39mO%&\u00b6\u001f\u00df\u00cb6\u00c1\u001bO\u00f5\u0011\u00e3\u00b7".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v8 = var6_14;
                    v9 = var3_15++;
                    v10 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[2] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v11 = -1;
                    break block13;
                    break;
                }
lbl64:
                // 1 sources

                while (true) {
                    v8[v9] = v12;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u00e2wf\u00e4\u0018\u00f9EF;F\u00d7\u0083D\u00eaul";
                    var5_17 = "\u00e2wf\u00e4\u0018\u00f9EF;F\u00d7\u0083D\u00eaul".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v8 = var6_14;
                        v9 = var3_15++;
                        v10 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[2] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v11 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    v8[v9] = v12;
                    if (var2_18 < var5_17) ** continue;
                    break block14;
                    break;
                }
            }
            var8_20 = v10;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v12 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[2] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v11) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl90:
                // 1 sources

                ** continue;
            }
        }
        21.f = var6_14;
        21.g = new Integer[39];
        21.6 = new 2l((int)21.b("u", (int)28932, (long)(588043496343081800L ^ var20)), (int)21.b("u", (int)16915, (long)(9172738902305382469L ^ var20)), (int)21.b("u", (int)31357, (long)(8048518762845509692L ^ var20)), (int)21.b("u", (int)31836, (long)(7905856579015974454L ^ var20)), var24_2);
        21.9 = new 2l((int)21.b("u", (int)32362, (long)(5461765939233135660L ^ var20)), (int)21.b("u", (int)28669, (long)(5226086296034643381L ^ var20)), (int)21.b("u", (int)5010, (long)(5934064417100231106L ^ var20)), (int)21.b("u", (int)17553, (long)(5213103460045989629L ^ var20)), var24_2);
        21.0 = new 2l((int)21.b("u", (int)28864, (long)(4717505564457177768L ^ var20)), (int)21.b("u", (int)31409, (long)(3447758827530426605L ^ var20)), var22_1, (int)21.b("u", (int)31409, (long)(3447758827530426605L ^ var20)));
        21.7 = new 2l((int)21.b("u", (int)31409, (long)(3447758827530426605L ^ var20)), (int)21.b("u", (int)31409, (long)(3447758827530426605L ^ var20)), var22_1, (int)21.b("u", (int)31409, (long)(3447758827530426605L ^ var20)));
        21.0Z = new 2l((int)21.b("u", (int)17383, (long)(3558942946734285230L ^ var20)), (int)21.b("u", (int)27227, (long)(8743315299698149397L ^ var20)), (int)21.b("u", (int)26969, (long)(8197488154695633682L ^ var20)), (int)21.b("u", (int)4817, (long)(1951815139534958778L ^ var20)), var24_2);
        21.0t = new 2l((int)21.b("u", (int)22519, (long)(7134324605034509747L ^ var20)), (int)21.b("u", (int)13773, (long)(3257612716983736205L ^ var20)), (int)21.b("u", (int)10973, (long)(2490425258297313431L ^ var20)), (int)21.b("u", (int)8644, (long)(212935039388861340L ^ var20)), var24_2);
        21.0A = new 2l((int)21.b("u", (int)4237, (long)(3056594397894144735L ^ var20)), (int)21.b("u", (int)7071, (long)(5223834777725336005L ^ var20)), (int)21.b("u", (int)25335, (long)(1845743603592167588L ^ var20)), (int)21.b("u", (int)5166, (long)(3854379534293399157L ^ var20)), var24_2);
        21.03 = new 2l((int)21.b("u", (int)6327, (long)(8655881255897955032L ^ var20)), (int)21.b("u", (int)5993, (long)(2188740282161657134L ^ var20)), (int)21.b("u", (int)31290, (long)(3258872702238005351L ^ var20)), (int)21.b("u", (int)17244, (long)(8676286282793951513L ^ var20)), var24_2);
        21.0f = new 2l((int)21.b("u", (int)15786, (long)(2577443733842878439L ^ var20)), (int)21.b("u", (int)27687, (long)(4829504441955782248L ^ var20)), var22_1, (int)21.b("u", (int)32396, (long)(1635150121058475215L ^ var20)));
        21.2 = new 2l((int)21.b("u", (int)10779, (long)(9124790306134575193L ^ var20)), (int)21.b("u", (int)28403, (long)(3855212816916090014L ^ var20)), var22_1, (int)21.b("u", (int)1496, (long)(1922520113841006470L ^ var20)));
        21.5 = new 2l(0, 0, 0, (int)21.b("u", (int)8081, (long)(3577207729969429966L ^ var20)), var24_2);
        21.1 = new 2l(0, 0, 0, 0, var24_2);
        21.4 = new 2l((int)21.b("u", (int)4817, (long)(1951815139534958778L ^ var20)), (int)21.b("u", (int)4817, (long)(1951815139534958778L ^ var20)), (int)21.b("u", (int)4817, (long)(1951815139534958778L ^ var20)), (int)21.b("u", (int)7022, (long)(7360601277676091707L ^ var20)), var24_2);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 537)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4502))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 538));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3582)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3583)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3584), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3585));
            21.c[n2] = 21.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 21.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3586)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3587)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3588)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4503))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 539));
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3589)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3590)), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3591), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 540))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 541))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 542))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 21.class, 543));
            21.g[n2] = n3;
        }
        return g[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 21.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3592)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3593)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3594)) + methodType.toString(), exception);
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
            case 0 -> 28;
            case 1 -> 59;
            case 2 -> 3;
            case 3 -> 34;
            case 4 -> 35;
            case 5 -> 21;
            case 6 -> 23;
            case 7 -> 26;
            case 8 -> 9;
            case 9 -> 48;
            case 10 -> 32;
            case 11 -> 39;
            case 12 -> 60;
            case 13 -> 33;
            case 14 -> 24;
            case 15 -> 7;
            case 16 -> 43;
            case 17 -> 19;
            case 18 -> 2;
            case 19 -> 50;
            case 20 -> 17;
            case 21 -> 14;
            case 22 -> 42;
            case 23 -> 55;
            case 24 -> 31;
            case 25 -> 46;
            case 26 -> 22;
            case 27 -> 45;
            case 28 -> 51;
            case 29 -> 25;
            case 30 -> 56;
            case 31 -> 44;
            case 32 -> 57;
            case 33 -> 1;
            case 34 -> 4;
            case 35 -> 41;
            case 36 -> 11;
            case 37 -> 62;
            case 38 -> 36;
            case 39 -> 0;
            case 40 -> 18;
            case 41 -> 6;
            case 42 -> 16;
            case 43 -> 54;
            case 44 -> 37;
            case 45 -> 49;
            case 46 -> 12;
            case 47 -> 61;
            case 48 -> 10;
            case 49 -> 58;
            case 50 -> 29;
            case 51 -> 27;
            case 52 -> 5;
            case 53 -> 63;
            case 54 -> 38;
            case 55 -> 47;
            case 56 -> 13;
            case 57 -> 8;
            case 58 -> 52;
            case 59 -> 15;
            case 60 -> 20;
            case 61 -> 53;
            case 62 -> 40;
            default -> 30;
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
        21.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3595);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3596);
        objectArray[2] = Integer.TYPE;
        21.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3597);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3598);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3599);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3600);
        objectArray[6] = Void.TYPE;
        21.j[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3601);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3602);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3603);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3604);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3605);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3606);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3607);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3608);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3609);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3610);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3611);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3612);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3613);
        objectArray[19] = Double.TYPE;
        21.j[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3614);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3615);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3616);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3617);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3618);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3619);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3620);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3621);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3622);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3623);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3624);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3625);
        objectArray[31] = Boolean.TYPE;
        21.j[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3626);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3627);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3628);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3629);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3630);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3631);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3632);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3633);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3634);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3635);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3636);
        objectArray[42] = Long.TYPE;
        21.j[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3637);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3638);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3639);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3640);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3641);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3642);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3643);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3644);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3645);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3646);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3647);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3648);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3649);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3650);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3651);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3652);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3653);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3654);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3655);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3656);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3657);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3658);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3659);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3660);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3661);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3662);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3663);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3664);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3665);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3666);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3667);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3668);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3669);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3670);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3671);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3672);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3673);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3674);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3675);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3676);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3677);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3678);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3679);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3680);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3681);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3682);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3683);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3684);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3685);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3686);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3687);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3688);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3689);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3690);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3691);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3692);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3693);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3694);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3695);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3696);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3697);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3698);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3699);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3700);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3701);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3702);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3703);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3704);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3705);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3706);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3707);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3708);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3709);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3710);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3711);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3712);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3713);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3714);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3715);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3716);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3717);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3718);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3719);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3720);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3721);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3722);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3723);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3724);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3725);
        Object[] objectArray2 = objectArray;
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3726);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 21.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                21.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 21.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 21.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 21.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 21.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 21.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 21.c(clazz3, string2, clazz2)) != null) {
                    21.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 21.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        21.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3727))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 21.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4504), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3728)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 21.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 21.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 21.e(l, l2);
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
                clazz3 = 21.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 21.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 21.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        21.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3729))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 21.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4505), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 21.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        21.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3730))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 21.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 21.class, 4506), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3731)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3732));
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
            if (c == 'b' || c == '\u00b5' || c == 'Y' || c == 'Q') {
                field = 21.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 21.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ca' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3733)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3734)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3735)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 21.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3736)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3737)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 21.class, 3738)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(21.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(21.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(21.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

