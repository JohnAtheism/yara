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
public class 4z
extends 4x {
    private static final long a = d.a(4962806815384524002L, 5256449296445189725L, MethodHandles.lookup().lookupClass()).a(246799528286816L);
    private static transient /* synthetic */ String ZAcRskrQcM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4z(int n, long l, Set set) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z.class, 21677))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z.class, 21678));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z.class, 21679))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4z.class, 21680));
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        super(n, 0B.1(objectArray), set, l3);
    }
}

