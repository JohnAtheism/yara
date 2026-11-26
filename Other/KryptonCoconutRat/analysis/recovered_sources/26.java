/*
 * Decompiled with CFR 0.152.
 */
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.charset.Charset;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 26
extends 2b {
    private static final String 2 = "http";
    private static final String 9 = "basic";
    private final 7u 0 = new 7u(null);
    private final String 6;
    private final String 4;
    private final CharSequence 8;
    private final HttpHeaders 5;
    private final boolean 1;
    private HttpResponseStatus 3;
    private HttpHeaders 7;
    private static transient /* synthetic */ String CqmPglVVXz = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 26(SocketAddress socketAddress) {
        this(socketAddress, null);
    }

    public 26(SocketAddress socketAddress, HttpHeaders httpHeaders) {
        this(socketAddress, httpHeaders, false);
    }

    public 26(SocketAddress socketAddress, HttpHeaders httpHeaders, boolean bl) {
        super(socketAddress);
        this.6 = null;
        this.4 = null;
        this.8 = null;
        this.5 = httpHeaders;
        this.1 = bl;
    }

    public 26(SocketAddress socketAddress, String string, String string2) {
        this(socketAddress, string, string2, null);
    }

    public 26(SocketAddress socketAddress, String string, String string2, HttpHeaders httpHeaders) {
        this(socketAddress, string, string2, httpHeaders, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public 26(SocketAddress socketAddress, String string, String string2, HttpHeaders httpHeaders, boolean bl) {
        super(socketAddress);
        ByteBuf byteBuf;
        this.6 = (String)ObjectUtil.checkNotNull((Object)string, (String)"username");
        this.4 = (String)ObjectUtil.checkNotNull((Object)string2, (String)"password");
        ByteBuf byteBuf2 = Unpooled.copiedBuffer((CharSequence)(string + ':' + string2), (Charset)CharsetUtil.UTF_8);
        try {
            byteBuf = Base64.encode((ByteBuf)byteBuf2, (boolean)false);
        }
        finally {
            byteBuf2.release();
        }
        try {
            this.8 = new AsciiString((CharSequence)("Basic " + byteBuf.toString(CharsetUtil.US_ASCII)));
        }
        finally {
            byteBuf.release();
        }
        this.5 = httpHeaders;
        this.1 = bl;
    }

    @Override
    public String 2() {
        return 2;
    }

    @Override
    public String 3() {
        return this.8 != null ? 9 : "none";
    }

    public String 8() {
        return this.6;
    }

    public String 0() {
        return this.4;
    }

    @Override
    protected void 3(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipeline = channelHandlerContext.pipeline();
        String string = channelHandlerContext.name();
        channelPipeline.addBefore(string, null, (ChannelHandler)this.0);
    }

    @Override
    protected void 7(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.0.9.removeOutboundHandler();
    }

    @Override
    protected void 9(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.0.9.removeInboundHandler();
    }

    @Override
    protected Object 8(ChannelHandlerContext channelHandlerContext) throws Exception {
        InetSocketAddress inetSocketAddress = (InetSocketAddress)this.9();
        String string = HttpUtil.formatHostnameForHttp((InetSocketAddress)inetSocketAddress);
        int n = inetSocketAddress.getPort();
        String string2 = string + ":" + n;
        String string3 = this.1 && (n == 80 || n == 443) ? string : string2;
        DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.CONNECT, string2, Unpooled.EMPTY_BUFFER, false);
        defaultFullHttpRequest.headers().set((CharSequence)HttpHeaderNames.HOST, (Object)string3);
        if (this.8 != null) {
            defaultFullHttpRequest.headers().set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)this.8);
        }
        if (this.5 != null) {
            defaultFullHttpRequest.headers().add(this.5);
        }
        return defaultFullHttpRequest;
    }

    @Override
    protected boolean 2(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        boolean bl;
        if (object instanceof HttpResponse) {
            if (this.3 != null) {
                throw new 12(this.4("too many responses"), null);
            }
            HttpResponse httpResponse = (HttpResponse)object;
            this.3 = httpResponse.status();
            this.7 = httpResponse.headers();
        }
        if (bl = object instanceof LastHttpContent) {
            if (this.3 == null) {
                throw new 12(this.4("missing response"), this.7);
            }
            if (this.3.code() != 200) {
                throw new 12(this.4("status: " + this.3), this.7);
            }
        }
        return bl;
    }
}

