/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0B;
import dev.krypton.4P;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4t
extends 4P {
    private static final long a = d.a(-4999289454341025808L, -2444520632052564669L, MethodHandles.lookup().lookupClass()).a(78070428243625L);
    private static transient /* synthetic */ String prqOHFbjqs = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4t(long l, int n, Map map, List list) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21529))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21530));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21531))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21532));
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = list;
        super(n, l4, 0B.8(objectArray), map);
    }

    public 4t(int n, long l, Map map) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21533))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21534));
        this(l2, n, map, null);
    }

    public 4t(int n, char c, int n2, int n3) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21535))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4t.class, 21536));
        this(l2, n2, new HashMap(), null);
    }
}

