/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest;
import io.netty.handler.codec.socksx.v4.Socks4ClientDecoder;
import io.netty.handler.codec.socksx.v4.Socks4ClientEncoder;
import io.netty.handler.codec.socksx.v4.Socks4CommandResponse;
import io.netty.handler.codec.socksx.v4.Socks4CommandStatus;
import io.netty.handler.codec.socksx.v4.Socks4CommandType;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 2S
extends 2b {
    private static final String 6 = "socks4";
    private static final String 9 = "username";
    private final String 0;
    private String 7;
    private String 5;
    private static transient /* synthetic */ String SjsooVXfyt = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 2S(SocketAddress socketAddress) {
        this(socketAddress, null);
    }

    public 2S(SocketAddress socketAddress, String string) {
        super(socketAddress);
        if (string != null && string.isEmpty()) {
            string = null;
        }
        this.0 = string;
    }

    @Override
    public String 2() {
        return 6;
    }

    @Override
    public String 3() {
        return this.0 != null ? 9 : "none";
    }

    public String 5() {
        return this.0;
    }

    @Override
    protected void 3(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipeline = channelHandlerContext.pipeline();
        String string = channelHandlerContext.name();
        Socks4ClientDecoder socks4ClientDecoder = new Socks4ClientDecoder();
        channelPipeline.addBefore(string, null, (ChannelHandler)socks4ClientDecoder);
        this.7 = channelPipeline.context((ChannelHandler)socks4ClientDecoder).name();
        this.5 = this.7 + ".encoder";
        channelPipeline.addBefore(string, this.5, (ChannelHandler)Socks4ClientEncoder.INSTANCE);
    }

    @Override
    protected void 7(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipeline = channelHandlerContext.pipeline();
        channelPipeline.remove(this.5);
    }

    @Override
    protected void 9(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipeline = channelHandlerContext.pipeline();
        channelPipeline.remove(this.7);
    }

    @Override
    protected Object 8(ChannelHandlerContext channelHandlerContext) throws Exception {
        InetSocketAddress inetSocketAddress = (InetSocketAddress)this.9();
        String string = inetSocketAddress.isUnresolved() ? inetSocketAddress.getHostString() : inetSocketAddress.getAddress().getHostAddress();
        return new DefaultSocks4CommandRequest(Socks4CommandType.CONNECT, string, inetSocketAddress.getPort(), this.0 != null ? this.0 : "");
    }

    @Override
    protected boolean 2(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        Socks4CommandResponse socks4CommandResponse = (Socks4CommandResponse)object;
        Socks4CommandStatus socks4CommandStatus = socks4CommandResponse.status();
        if (socks4CommandStatus == Socks4CommandStatus.SUCCESS) {
            return true;
        }
        throw new 1v(this.4("status: " + socks4CommandStatus));
    }
}

