/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7S
implements ChannelFutureListener {
    final 2b 0;
    private static transient /* synthetic */ String XXWevNMJGU = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    7S(2b b) {
        this.0 = b;
    }

    public void 8(ChannelFuture channelFuture) throws Exception {
        if (!channelFuture.isSuccess()) {
            2b.7(this.0, channelFuture.cause());
        }
    }

    public void operationComplete(Future future) throws Exception {
        this.8((ChannelFuture)future);
    }
}

