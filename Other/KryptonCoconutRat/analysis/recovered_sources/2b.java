/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.PendingWriteQueue;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.util.concurrent.TimeUnit;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class 2b
extends ChannelDuplexHandler {
    private static final InternalLogger 0 = InternalLoggerFactory.getInstance(2b.class);
    private static final long 2 = 10000L;
    static final String 9 = "none";
    private final SocketAddress 3j;
    private volatile SocketAddress 4;
    private volatile long 3 = 10000L;
    private volatile ChannelHandlerContext 30;
    private PendingWriteQueue 3J;
    private boolean 7;
    private boolean 6;
    private boolean 1;
    private final 7l 5 = new 7l(this, null);
    private Future 3X;
    private final ChannelFutureListener 8 = new 7S(this);

    protected 2b(SocketAddress socketAddress) {
        this.3j = (SocketAddress)ObjectUtil.checkNotNull((Object)socketAddress, (String)"proxyAddress");
    }

    public abstract String 2();

    public abstract String 3();

    public final SocketAddress 6() {
        return this.3j;
    }

    public final SocketAddress 9() {
        return this.4;
    }

    public final boolean 8() {
        return this.5.isSuccess();
    }

    public final Future 2() {
        return this.5;
    }

    public final long 8() {
        return this.3;
    }

    public final void 6(long l) {
        if (l <= 0L) {
            l = 0L;
        }
        this.3 = l;
    }

    public final void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.30 = channelHandlerContext;
        this.3(channelHandlerContext);
        if (channelHandlerContext.channel().isActive()) {
            this.1(channelHandlerContext);
        }
    }

    protected abstract void 3(ChannelHandlerContext var1) throws Exception;

    protected abstract void 7(ChannelHandlerContext var1) throws Exception;

    protected abstract void 9(ChannelHandlerContext var1) throws Exception;

    public final void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        if (this.4 != null) {
            channelPromise.setFailure((Throwable)new ConnectionPendingException());
            return;
        }
        this.4 = socketAddress;
        channelHandlerContext.connect(this.3j, socketAddress2, channelPromise);
    }

    public final void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.1(channelHandlerContext);
        channelHandlerContext.fireChannelActive();
    }

    private void 1(ChannelHandlerContext channelHandlerContext) throws Exception {
        Object object;
        long l = this.3;
        if (l > 0L) {
            this.3X = channelHandlerContext.executor().schedule((Runnable)new 72(this), l, TimeUnit.MILLISECONDS);
        }
        if ((object = this.8(channelHandlerContext)) != null) {
            this.6(object);
        }
        2b.8(channelHandlerContext);
    }

    protected abstract Object 8(ChannelHandlerContext var1) throws Exception;

    protected final void 6(Object object) {
        this.30.writeAndFlush(object).addListener((GenericFutureListener)this.8);
    }

    public final void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.7) {
            channelHandlerContext.fireChannelInactive();
        } else {
            this.4(new 1v(this.4("disconnected")));
        }
    }

    public final void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
        if (this.7) {
            channelHandlerContext.fireExceptionCaught(throwable);
        } else {
            this.4(throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        if (this.7) {
            this.6 = false;
            channelHandlerContext.fireChannelRead(object);
        } else {
            this.6 = true;
            Throwable throwable = null;
            try {
                boolean bl = this.2(channelHandlerContext, object);
                if (bl) {
                    this.1();
                }
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
            }
            finally {
                ReferenceCountUtil.release((Object)object);
                if (throwable != null) {
                    this.4(throwable);
                }
            }
        }
    }

    protected abstract boolean 2(ChannelHandlerContext var1, Object var2) throws Exception;

    private void 1() {
        this.7 = true;
        this.3();
        if (!this.5.isDone()) {
            boolean bl = true;
            bl &= this.1();
            this.30.fireUserEventTriggered((Object)new 3p(this.2(), this.3(), this.3j, this.4));
            if (bl &= this.9()) {
                this.8();
                if (this.1) {
                    this.30.flush();
                }
                this.5.trySuccess(this.30.channel());
            } else {
                1v v = new 1v("failed to remove all codec handlers added by the proxy handler; bug?");
                this.9(v);
            }
        }
    }

    private boolean 9() {
        try {
            this.9(this.30);
            return true;
        }
        catch (Exception exception) {
            0.warn("Failed to remove proxy decoders:", (Throwable)exception);
            return false;
        }
    }

    private boolean 1() {
        try {
            this.7(this.30);
            return true;
        }
        catch (Exception exception) {
            0.warn("Failed to remove proxy encoders:", (Throwable)exception);
            return false;
        }
    }

    private void 4(Throwable throwable) {
        this.7 = true;
        this.3();
        if (!this.5.isDone()) {
            if (!(throwable instanceof 1v)) {
                throwable = new 1v(this.4(throwable.toString()), throwable);
            }
            this.9();
            this.1();
            this.9(throwable);
        }
    }

    private void 9(Throwable throwable) {
        this.2(throwable);
        this.5.tryFailure(throwable);
        this.30.fireExceptionCaught(throwable);
        this.30.close();
    }

    private void 3() {
        if (this.3X != null) {
            this.3X.cancel(false);
            this.3X = null;
        }
    }

    protected final String 4(String string) {
        if (string == null) {
            string = "";
        }
        StringBuilder stringBuilder = new StringBuilder(128 + string.length()).append(this.2()).append(", ").append(this.3()).append(", ").append(this.3j).append(" => ").append(this.4);
        if (!string.isEmpty()) {
            stringBuilder.append(", ").append(string);
        }
        return stringBuilder.toString();
    }

    public final void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.6) {
            this.6 = false;
            2b.8(channelHandlerContext);
        } else {
            channelHandlerContext.fireChannelReadComplete();
        }
    }

    public final void write(ChannelHandlerContext channelHandlerContext, Object object, ChannelPromise channelPromise) throws Exception {
        if (this.7) {
            this.8();
            channelHandlerContext.write(object, channelPromise);
        } else {
            this.5(channelHandlerContext, object, channelPromise);
        }
    }

    public final void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.7) {
            this.8();
            channelHandlerContext.flush();
        } else {
            this.1 = true;
        }
    }

    private static void 8(ChannelHandlerContext channelHandlerContext) {
        if (!channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
    }

    private void 8() {
        if (this.3J != null) {
            this.3J.removeAndWriteAll();
            this.3J = null;
        }
    }

    private void 2(Throwable throwable) {
        if (this.3J != null) {
            this.3J.removeAndFailAll(throwable);
            this.3J = null;
        }
    }

    private void 5(ChannelHandlerContext channelHandlerContext, Object object, ChannelPromise channelPromise) {
        PendingWriteQueue pendingWriteQueue = this.3J;
        if (pendingWriteQueue == null) {
            this.3J = pendingWriteQueue = new PendingWriteQueue(channelHandlerContext);
        }
        pendingWriteQueue.add(object, channelPromise);
    }

    static void 7(2b b, Throwable throwable) {
        b.4(throwable);
    }

    static 7l 0(2b b) {
        return b.5;
    }

    static ChannelHandlerContext 0(2b b) {
        return b.30;
    }
}

