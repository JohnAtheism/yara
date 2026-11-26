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
import java.util.Map;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4U
extends 4P {
    private static final long a = d.a(3778051575703425072L, -6964411576295675263L, MethodHandles.lookup().lookupClass()).a(216311802116773L);
    private static transient /* synthetic */ String gGObDOQmCl = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4U(int n, Map map, long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4U.class, 20182))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4U.class, 20183));
        super(n, l2, 0B.7(new Object[0]), map);
    }

    public 4U(long l, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4U.class, 20184))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4U.class, 20185));
        this(n, new HashMap(), l2);
    }
}

