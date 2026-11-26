/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0B;
import dev.krypton.4x;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import java.util.Set;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4E
extends 4x {
    private static final long a = d.a(6353608405026634318L, 4733607233098911303L, MethodHandles.lookup().lookupClass()).a(18489127186735L);
    private static transient /* synthetic */ String hwxmrspOUP = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4E(int n, Set set, long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4E.class, 19771))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4E.class, 19772));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4E.class, 19773))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4E.class, 19774));
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        super(n, 0B.5(objectArray), set, l4);
    }
}

