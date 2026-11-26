/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4e;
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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 8o
extends 0L {
    private final 4e 5;
    private int 0;
    private int 4;
    private int 7;
    private static final long a;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String BetxhYlCLI = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8o(5M m, long l, 4q q, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46706))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46707));
        super(m, q, l2, n);
        this.5 = (4e)q;
    }

    @Override
    protected void 7(Object[] objectArray) {
        CallSite callSite;
        3h h;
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
        3h h2;
        block3: {
            long l12;
            block2: {
                h2 = (3h)objectArray[0];
                int n = (Integer)objectArray[1];
                int n2 = (Integer)objectArray[2];
                l11 = (Long)objectArray[3];
                long l13 = l11;
                l10 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46708))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46709));
                l9 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46710))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46711));
                long l14 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46712))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46713));
                long l15 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46714))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46715));
                l8 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46716))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46717));
                l7 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46718))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46719));
                l6 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46720))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46721));
                l5 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46722))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46723));
                l4 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46724))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46725));
                l12 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46726))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46727));
                long l16 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46728))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46729));
                l3 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46730))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46731));
                l2 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46732))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46733));
                long l17 = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46734))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46735));
                l = (l13 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46736))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46737));
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l16;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = 8o.c("\u00ce", (Object)8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46739)), (long)l11), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46740)), (long)l11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46741)), (long)l11);
                    objectArray4[0] = l15;
                    8o.c("\u00ca", (Object)this, (int)((int)8o.c("D", (double)((double)8o.c("\u00ce", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46738)), (long)l11) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8o.class, 2644))), (double)8o.c("D", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8o.class, 2645)), (double)(8o.c("\u00ce", (Object)h2, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46742)), (long)l11) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8o.class, 2646))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46743)), (long)l11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46744)), (long)l11)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46745)), (long)l11);
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l7;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l16;
                    8o.c("\u00ca", (Object)this, (int)(8o.c("\u00ce", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46746)), (long)l11) + 8o.c("\u00ce", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46747)), (long)l11) - 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46748)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5486)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46749)) ^ l11))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46750)), (long)l11);
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l3;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l;
                    8o.c("\u00ca", (Object)this, (int)(8o.c("\u00ce", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46751)), (long)l11) + (8o.c("\u00ce", (Object)this, (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46752)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5487)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46753)) ^ l11))) / 2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46754)), (long)l11);
                    h = h2;
                    Object[] objectArray9 = new Object[3];
                    objectArray9[2] = (double)n2;
                    objectArray9[1] = (double)n;
                    objectArray9[0] = l14;
                    if (8o.c("\u00ce", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46755)), (long)l11) == false) break block2;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l17;
                    callSite = 8o.c("D", (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46756)), (long)l11);
                    break block3;
                }
                catch (2Q q) {
                    throw 8o.a(q);
                }
            }
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l12;
            callSite = 8o.c("D", (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46757)), (long)l11);
        }
        Object[] objectArray12 = new Object[7];
        objectArray12[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8o.class, 2647);
        objectArray12[5] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46762)), (long)l11) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5488)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46763)) ^ l11)));
        objectArray12[4] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46760)), (long)l11) + 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46761)), (long)l11));
        objectArray12[3] = (double)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46759)), (long)l11);
        objectArray12[2] = l2;
        objectArray12[1] = (double)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46758)), (long)l11);
        objectArray12[0] = callSite;
        8o.c("\u00ce", (Object)h, (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46764)), (long)l11);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l8;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l7;
        Object[] objectArray15 = new Object[3];
        objectArray15[2] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46766)), (long)l11) - 8o.c("\u00ce", (Object)this, (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46767)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5489)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46768)) ^ l11)));
        objectArray15[1] = 8o.c("\u00ce", (Object)this, (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46765)), (long)l11);
        objectArray15[0] = l4;
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l7;
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l3;
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l;
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l10;
        Object[] objectArray20 = new Object[5];
        objectArray20[4] = 8o.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46775)), (long)l11);
        objectArray20[3] = l9;
        objectArray20[2] = (double)8o.c("\u00ce", (Object)this, (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46772)), (long)l11) + ((double)8o.c("\u00ce", (Object)this, (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46773)), (long)l11) - 8o.c("\u00ce", (Object)h2, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46774)), (long)l11)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8o.class, 2648));
        objectArray20[1] = (double)(8o.c("\u00ce", (Object)this, (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46770)), (long)l11) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5490)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46771)) ^ l11)));
        objectArray20[0] = 8o.c("\u00ce", (Object)h2, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46769)), (long)l11);
        8o.c("\u00ce", (Object)h2, (Object)objectArray20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46776)), (long)l11);
        Object[] objectArray21 = new Object[1];
        objectArray21[0] = l5;
        Object[] objectArray22 = new Object[3];
        objectArray22[2] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46780)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5491)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46781)) ^ l11)));
        objectArray22[1] = 8o.c("\u00ce", (Object)8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46777)), (long)l11), (Object)objectArray21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46778)), (long)l11), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46779)), (long)l11);
        objectArray22[0] = l4;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l3;
        Object[] objectArray24 = new Object[1];
        objectArray24[0] = l;
        Object[] objectArray25 = new Object[1];
        objectArray25[0] = l10;
        Object[] objectArray26 = new Object[5];
        objectArray26[4] = 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46788)), (long)l11);
        objectArray26[3] = l9;
        objectArray26[2] = (double)8o.c("\u00ce", (Object)this, (Object)objectArray23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46785)), (long)l11) + ((double)8o.c("\u00ce", (Object)this, (Object)objectArray24, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46786)), (long)l11) - 8o.c("\u00ce", (Object)h2, (Object)objectArray25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46787)), (long)l11)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 8o.class, 2649));
        objectArray26[1] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46783)), (long)l11) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5492)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46784)) ^ l11)));
        objectArray26[0] = 8o.c("\u00ce", (Object)h2, (Object)objectArray22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46782)), (long)l11);
        8o.c("\u00ce", (Object)h2, (Object)objectArray26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46789)), (long)l11);
        Object[] objectArray27 = new Object[8];
        objectArray27[7] = l6;
        objectArray27[6] = 8o.c("\u00ff", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46805)), (long)l11);
        objectArray27[5] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46803)), (long)l11) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5498)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46804)) ^ l11)));
        objectArray27[4] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46800)), (long)l11) + 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46801)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5497)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46802)) ^ l11)));
        objectArray27[3] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46798)), (long)l11) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5496)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46799)) ^ l11)));
        objectArray27[2] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46795)), (long)l11) + 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46796)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5495)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46797)) ^ l11)));
        objectArray27[1] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46793)), (long)l11) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5494)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46794)) ^ l11)));
        objectArray27[0] = (double)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46790)), (long)l11) + 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46791)), (long)l11) - 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5493)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46792)) ^ l11)));
        8o.c("\u00ce", (Object)h2, (Object)objectArray27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46806)), (long)l11);
    }

    @Override
    public void 6L(Object[] objectArray) {
        block27: {
            class_11908 class_119082;
            long l;
            long l2;
            block28: {
                String[] stringArray;
                long l3;
                class_11908 class_119083;
                block25: {
                    CallSite callSite;
                    int n;
                    long l4;
                    block23: {
                        block24: {
                            block22: {
                                8o o;
                                block21: {
                                    class_119083 = (class_11908)objectArray[1];
                                    l2 = (Long)objectArray[0];
                                    long l5 = l2;
                                    long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46807))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46808));
                                    l4 = l6 >>> 16;
                                    n = (int)(l6 << 48 >>> 48);
                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46809))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46810));
                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46811))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46812));
                                    stringArray = 38.9();
                                    try {
                                        try {
                                            o = this;
                                            if (stringArray == null) break block21;
                                            if (8o.c("\u00b5", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46813)), (long)l2) == false) break block22;
                                        }
                                        catch (2Q q) {
                                            throw 8o.a(q);
                                        }
                                        o = this;
                                    }
                                    catch (2Q q) {
                                        throw 8o.a(q);
                                    }
                                }
                                try {
                                    callSite = 8o.c("\u00b5", (Object)8o.c("\u00b5", (Object)o, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46814)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46815)), (long)l2);
                                    if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46816)) || stringArray == null) break block23;
                                    if (callSite != false) break block24;
                                }
                                catch (2Q q) {
                                    throw 8o.a(q);
                                }
                            }
                            return;
                        }
                        try {
                            class_119082 = class_119083;
                            if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46817)) || stringArray == null) break block25;
                            callSite = 8o.c("\u00ce", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46818)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 8o.a(q);
                        }
                    }
                    try {
                        block26: {
                            try {
                                if (callSite != 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5499)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46819)) ^ l2))) break block26;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = (int)((short)n);
                                objectArray2[0] = l4;
                                8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46820)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46821)), (long)l2);
                                if (stringArray != null) break block27;
                            }
                            catch (2Q q) {
                                throw 8o.a(q);
                            }
                        }
                        class_119082 = class_119083;
                    }
                    catch (2Q q) {
                        throw 8o.a(q);
                    }
                }
                try {
                    block29: {
                        try {
                            try {
                                if (stringArray == null) break block28;
                                if (8o.c("\u00ce", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46822)), (long)l2) != 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5500)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46823)) ^ l2))) break block29;
                            }
                            catch (2Q q) {
                                throw 8o.a(q);
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l3;
                            8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46824)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46825)), (long)l2);
                            if (stringArray != null) break block27;
                        }
                        catch (2Q q) {
                            throw 8o.a(q);
                        }
                    }
                    class_119082 = class_119083;
                }
                catch (2Q q) {
                    throw 8o.a(q);
                }
            }
            try {
                if (8o.c("\u00ce", (Object)class_119082, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46826)), (long)l2) == 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5501)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46827)) ^ l2))) {
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l;
                    8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46828)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46829)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 8o.a(q);
            }
        }
    }

    @Override
    public void 2(Object[] objectArray) {
        block21: {
            CallSite callSite;
            int n;
            long l;
            long l2;
            block22: {
                class_11909 class_119092;
                String[] stringArray;
                long l3;
                class_11909 class_119093;
                block19: {
                    CallSite callSite2;
                    long l4;
                    block17: {
                        block18: {
                            class_119093 = (class_11909)objectArray[1];
                            l2 = (Long)objectArray[0];
                            long l5 = l2;
                            long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46830))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46831));
                            long l7 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46832))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46833));
                            l = l7 >>> 16;
                            n = (int)(l7 << 48 >>> 48);
                            l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46834))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46835));
                            l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46836))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46837));
                            stringArray = 38.9();
                            try {
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = (double)8o.c("\u00ce", (Object)class_119093, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46839)), (long)l2);
                                objectArray2[1] = (double)8o.c("\u00ce", (Object)class_119093, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46838)), (long)l2);
                                objectArray2[0] = l6;
                                callSite2 = 8o.c("\u00ce", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46840)), (long)l2);
                                if (stringArray == null) break block17;
                                if (callSite2 != false) break block18;
                            }
                            catch (2Q q) {
                                throw 8o.a(q);
                            }
                            return;
                        }
                        try {
                            class_119092 = class_119093;
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46841)) || stringArray == null) break block19;
                            callSite2 = 8o.c("\u00ce", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46842)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 8o.a(q);
                        }
                    }
                    try {
                        block20: {
                            try {
                                if (callSite2 != false) break block20;
                                Object[] objectArray3 = new Object[5];
                                objectArray3[4] = (int)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46850)), (long)l2);
                                objectArray3[3] = (int)(8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46848)), (long)l2) + 8o.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5502)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46849)) ^ l2)));
                                objectArray3[2] = (int)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46847)), (long)l2);
                                objectArray3[1] = l4;
                                objectArray3[0] = 8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46846)), (long)l2);
                                8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)8o.c("\u00b5", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46843)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46844)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46845)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46851)), (long)l2);
                                if (stringArray != null) break block21;
                            }
                            catch (2Q q) {
                                throw 8o.a(q);
                            }
                        }
                        class_119092 = class_119093;
                    }
                    catch (2Q q) {
                        throw 8o.a(q);
                    }
                }
                try {
                    block23: {
                        try {
                            try {
                                callSite = 8o.c("\u00ce", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46852)), (long)l2);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46853)) < l2 || stringArray == null) break block22;
                                if (callSite != true) break block23;
                            }
                            catch (2Q q) {
                                throw 8o.a(q);
                            }
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l3;
                            8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46854)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46855)), (long)l2);
                            if (stringArray != null) break block21;
                        }
                        catch (2Q q) {
                            throw 8o.a(q);
                        }
                    }
                    callSite = 8o.c("\u00ce", (Object)class_119093, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46856)), (long)l2);
                }
                catch (2Q q) {
                    throw 8o.a(q);
                }
            }
            try {
                if (callSite == 2) {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = (int)((short)n);
                    objectArray5[0] = l;
                    8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46857)), (long)l2), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46858)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 8o.a(q);
            }
        }
    }

    @Override
    protected Object 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46859))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46860));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 8o.c("\u00ce", (Object)8o.c("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46861)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46862)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                8o.a = dev.krypton.d.a(6180953019499535389L, -2505581579133018598L, MethodHandles.lookup().lookupClass()).a(259329595333067L);
                8o.j = new Object[76];
                8o.k = new String[76];
                8o.b();
                8o.f = new HashMap<K, V>(13);
                var0 = 8o.a ^ 8362821706419L;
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
                var6_5 = "EM\u0010KTu\u00b8m\u0006Zf\u00acB\u0094\u00cf\u00ad\u007f\u00cf\u00b5\u0098\u0001\u00b7z|\u007f\u00e7$\u00ef\u00ecC{\u00d3\u00c5\u0081\u00e8\u00ebI\u0099\u00b1px\u00be\"\u001cf\b\u0082\u000b6\u0092\u00e6\u0085\u001dN\u00ba\u00cf;\u00a7\u00caQi\u00c2L\u00b3\t\u00a8|Z\u0086\u00da\u00d4\u00aeG\u0089\u0011]\u00ae\u00b4\u00a9\u00e1Fyr\u00f7?\u00e3\u00edQ+\u00ba\u00a7\u0010\u00ed\u00ab\u00bd#\u00d3G\u00a9C\u0086\u008b\u00f8\u001fw\u00e8\u008bW)\\+\u0082";
                var7_6 = "EM\u0010KTu\u00b8m\u0006Zf\u00acB\u0094\u00cf\u00ad\u007f\u00cf\u00b5\u0098\u0001\u00b7z|\u007f\u00e7$\u00ef\u00ecC{\u00d3\u00c5\u0081\u00e8\u00ebI\u0099\u00b1px\u00be\"\u001cf\b\u0082\u000b6\u0092\u00e6\u0085\u001dN\u00ba\u00cf;\u00a7\u00caQi\u00c2L\u00b3\t\u00a8|Z\u0086\u00da\u00d4\u00aeG\u0089\u0011]\u00ae\u00b4\u00a9\u00e1Fyr\u00f7?\u00e3\u00edQ+\u00ba\u00a7\u0010\u00ed\u00ab\u00bd#\u00d3G\u00a9C\u0086\u008b\u00f8\u001fw\u00e8\u008bW)\\+\u0082".length();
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
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u0094\u00c8\u0091\u00a2\b\u00ba\u00f5h\u00e5\u0019KV(\u0095\u00da\u0014";
                    var7_6 = "\u0094\u00c8\u0091\u00a2\b\u00ba\u00f5h\u00e5\u0019KV(\u0095\u00da\u0014".length();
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
lbl42:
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
lbl55:
                // 1 sources

                ** continue;
            }
        }
        8o.d = var8_3;
        8o.e = new Integer[16];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46863))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5503));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28628)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28629)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28630), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5504))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5505))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5506))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5507));
            8o.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 8o.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28631)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28632)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28633)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 3;
            case 2 -> 27;
            case 3 -> 5;
            case 4 -> 30;
            case 5 -> 8;
            case 6 -> 51;
            case 7 -> 9;
            case 8 -> 18;
            case 9 -> 4;
            case 10 -> 15;
            case 11 -> 17;
            case 12 -> 56;
            case 13 -> 48;
            case 14 -> 33;
            case 15 -> 44;
            case 16 -> 34;
            case 17 -> 49;
            case 18 -> 13;
            case 19 -> 14;
            case 20 -> 42;
            case 21 -> 29;
            case 22 -> 24;
            case 23 -> 28;
            case 24 -> 38;
            case 25 -> 16;
            case 26 -> 41;
            case 27 -> 50;
            case 28 -> 53;
            case 29 -> 0;
            case 30 -> 62;
            case 31 -> 32;
            case 32 -> 58;
            case 33 -> 59;
            case 34 -> 37;
            case 35 -> 54;
            case 36 -> 10;
            case 37 -> 57;
            case 38 -> 55;
            case 39 -> 21;
            case 40 -> 11;
            case 41 -> 40;
            case 42 -> 31;
            case 43 -> 61;
            case 44 -> 22;
            case 45 -> 25;
            case 46 -> 46;
            case 47 -> 23;
            case 48 -> 26;
            case 49 -> 19;
            case 50 -> 20;
            case 51 -> 7;
            case 52 -> 52;
            case 53 -> 36;
            case 54 -> 45;
            case 55 -> 1;
            case 56 -> 12;
            case 57 -> 39;
            case 58 -> 35;
            case 59 -> 60;
            case 60 -> 2;
            case 61 -> 6;
            case 62 -> 47;
            default -> 43;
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
        8o.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28634);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28635);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28636);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28637);
        objectArray[4] = Void.TYPE;
        8o.k[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28638);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28639);
        objectArray[6] = Integer.TYPE;
        8o.k[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28640);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28641);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28642);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28643);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28644);
        objectArray[11] = Double.TYPE;
        8o.k[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28645);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28646);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28647);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28648);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28649);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28650);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28651);
        objectArray[18] = Boolean.TYPE;
        8o.k[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28652);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28653);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28654);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28655);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28656);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28657);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28658);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28659);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28660);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28661);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28662);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28663);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28664);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28665);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28666);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28667);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28668);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28669);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28670);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28671);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28672);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28673);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28674);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28675);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28676);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28677);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28678);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28679);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28680);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28681);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28682);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28683);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28684);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28685);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28686);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28687);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28688);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28689);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28690);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28691);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28692);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28693);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28694);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28695);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28696);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28697);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28698);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28699);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28700);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28701);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28702);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28703);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28704);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28705);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28706);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28707);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28708);
        Object[] objectArray2 = objectArray;
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28709);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 8o.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                8o.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 8o.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 8o.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 8o.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 8o.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 8o.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 8o.c(clazz3, string2, clazz2)) != null) {
                    8o.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 8o.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        8o.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28710))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 8o.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46864), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28711)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 8o.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 8o.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 8o.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 8o.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 8o.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 8o.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        8o.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28712))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 8o.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46865), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 8o.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        8o.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28713))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 8o.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 8o.class, 46866), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28714)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28715));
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
            if (c == '\u00b5' || c == '\u00ca' || c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5508)) || c == '\u00d6') {
                field = 8o.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 8o.class, 5509)) ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 8o.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'D' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28716)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28717)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28718)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 8o.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28719)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28720)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 8o.class, 28721)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(8o.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(8o.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

