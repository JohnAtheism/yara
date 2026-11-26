/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpClientCodec;
import java.net.SocketAddress;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7u
implements ChannelInboundHandler,
ChannelOutboundHandler {
    final HttpClientCodec 9 = new HttpClientCodec();
    private static transient /* synthetic */ String SBxZYrHniY = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7u() {
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.handlerAdded(channelHandlerContext);
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.handlerRemoved(channelHandlerContext);
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) throws Exception {
        this.9.exceptionCaught(channelHandlerContext, throwable);
    }

    public void channelRegistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.channelRegistered(channelHandlerContext);
    }

    public void channelUnregistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.channelUnregistered(channelHandlerContext);
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.channelActive(channelHandlerContext);
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.channelInactive(channelHandlerContext);
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        this.9.channelRead(channelHandlerContext, object);
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.channelReadComplete(channelHandlerContext);
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        this.9.userEventTriggered(channelHandlerContext, object);
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.channelWritabilityChanged(channelHandlerContext);
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        this.9.bind(channelHandlerContext, socketAddress, channelPromise);
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        this.9.connect(channelHandlerContext, socketAddress, socketAddress2, channelPromise);
    }

    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        this.9.disconnect(channelHandlerContext, channelPromise);
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        this.9.close(channelHandlerContext, channelPromise);
    }

    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        this.9.deregister(channelHandlerContext, channelPromise);
    }

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.read(channelHandlerContext);
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object object, ChannelPromise channelPromise) throws Exception {
        this.9.write(channelHandlerContext, object, channelPromise);
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.9.flush(channelHandlerContext);
    }

    7u(1P p) {
        this();
    }
}

