/*
 * Decompiled with CFR 0.152.
 */
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import io.netty.handler.codec.socksx.v5.Socks5AddressType;
import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import io.netty.handler.codec.socksx.v5.Socks5CommandType;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 2c
extends 2b {
    private static final String 9 = "socks5";
    private static final String 5 = "password";
    private static final Socks5InitialRequest 8 = new DefaultSocks5InitialRequest(Collections.singletonList(Socks5AuthMethod.NO_AUTH));
    private static final Socks5InitialRequest 7 = new DefaultSocks5InitialRequest(Arrays.asList(Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD));
    private final String 6;
    private final String 2;
    private String 3;
    private String 1;
    private static transient /* synthetic */ String QExdHPwwfR = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 2c(SocketAddress socketAddress) {
        this(socketAddress, null, null);
    }

    public 2c(SocketAddress socketAddress, String string, String string2) {
        super(socketAddress);
        if (string != null && string.isEmpty()) {
            string = null;
        }
        if (string2 != null && string2.isEmpty()) {
            string2 = null;
        }
        this.6 = string;
        this.2 = string2;
    }

    @Override
    public String 2() {
        return 9;
    }

    @Override
    public String 3() {
        return this.5() == Socks5AuthMethod.PASSWORD ? 5 : "none";
    }

    public String 7() {
        return this.6;
    }

    public String 1() {
        return this.2;
    }

    @Override
    protected void 3(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipeline = channelHandlerContext.pipeline();
        String string = channelHandlerContext.name();
        Socks5InitialResponseDecoder socks5InitialResponseDecoder = new Socks5InitialResponseDecoder();
        channelPipeline.addBefore(string, null, (ChannelHandler)socks5InitialResponseDecoder);
        this.3 = channelPipeline.context((ChannelHandler)socks5InitialResponseDecoder).name();
        this.1 = this.3 + ".encoder";
        channelPipeline.addBefore(string, this.1, (ChannelHandler)Socks5ClientEncoder.DEFAULT);
    }

    @Override
    protected void 7(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.pipeline().remove(this.1);
    }

    @Override
    protected void 9(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipeline = channelHandlerContext.pipeline();
        if (channelPipeline.context(this.3) != null) {
            channelPipeline.remove(this.3);
        }
    }

    @Override
    protected Object 8(ChannelHandlerContext channelHandlerContext) throws Exception {
        return this.5() == Socks5AuthMethod.PASSWORD ? 7 : 8;
    }

    @Override
    protected boolean 2(ChannelHandlerContext channelHandlerContext, Object object) throws Exception {
        if (object instanceof Socks5InitialResponse) {
            Socks5InitialResponse socks5InitialResponse = (Socks5InitialResponse)object;
            Socks5AuthMethod socks5AuthMethod = this.5();
            Socks5AuthMethod socks5AuthMethod2 = socks5InitialResponse.authMethod();
            if (socks5AuthMethod2 != Socks5AuthMethod.NO_AUTH && socks5AuthMethod2 != socks5AuthMethod) {
                throw new 1v(this.4("unexpected authMethod: " + socks5InitialResponse.authMethod()));
            }
            if (socks5AuthMethod2 == Socks5AuthMethod.NO_AUTH) {
                this.2(channelHandlerContext);
            } else if (socks5AuthMethod2 == Socks5AuthMethod.PASSWORD) {
                channelHandlerContext.pipeline().replace(this.3, this.3, (ChannelHandler)new Socks5PasswordAuthResponseDecoder());
                this.6(new DefaultSocks5PasswordAuthRequest(this.6 != null ? this.6 : "", this.2 != null ? this.2 : ""));
            } else {
                throw new Error();
            }
            return false;
        }
        if (object instanceof Socks5PasswordAuthResponse) {
            Socks5PasswordAuthResponse socks5PasswordAuthResponse = (Socks5PasswordAuthResponse)object;
            if (socks5PasswordAuthResponse.status() != Socks5PasswordAuthStatus.SUCCESS) {
                throw new 1v(this.4("authStatus: " + socks5PasswordAuthResponse.status()));
            }
            this.2(channelHandlerContext);
            return false;
        }
        Socks5CommandResponse socks5CommandResponse = (Socks5CommandResponse)object;
        if (socks5CommandResponse.status() != Socks5CommandStatus.SUCCESS) {
            throw new 1v(this.4("status: " + socks5CommandResponse.status()));
        }
        return true;
    }

    private Socks5AuthMethod 5() {
        Socks5AuthMethod socks5AuthMethod = this.6 == null && this.2 == null ? Socks5AuthMethod.NO_AUTH : Socks5AuthMethod.PASSWORD;
        return socks5AuthMethod;
    }

    private void 2(ChannelHandlerContext channelHandlerContext) throws Exception {
        String string;
        Socks5AddressType socks5AddressType;
        InetSocketAddress inetSocketAddress = (InetSocketAddress)this.9();
        if (inetSocketAddress.isUnresolved()) {
            socks5AddressType = Socks5AddressType.DOMAIN;
            string = inetSocketAddress.getHostString();
        } else {
            string = inetSocketAddress.getAddress().getHostAddress();
            if (NetUtil.isValidIpV4Address((String)string)) {
                socks5AddressType = Socks5AddressType.IPv4;
            } else if (NetUtil.isValidIpV6Address((String)string)) {
                socks5AddressType = Socks5AddressType.IPv6;
            } else {
                throw new 1v(this.4("unknown address type: " + StringUtil.simpleClassName((Object)string)));
            }
        }
        channelHandlerContext.pipeline().replace(this.3, this.3, (ChannelHandler)new Socks5CommandResponseDecoder());
        this.6(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, socks5AddressType, string, inetSocketAddress.getPort()));
    }
}

