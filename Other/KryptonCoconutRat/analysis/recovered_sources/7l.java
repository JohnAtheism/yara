/*
 * Decompiled with CFR 0.152.
 */
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7l
extends DefaultPromise {
    final 2b 8;
    private static transient /* synthetic */ String DPjisymzeu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7l(2b b) {
        this.8 = b;
    }

    protected EventExecutor executor() {
        if (2b.0(this.8) == null) {
            throw new IllegalStateException();
        }
        return 2b.0(this.8).executor();
    }

    7l(2b b, 7S s) {
        this(b);
    }
}

