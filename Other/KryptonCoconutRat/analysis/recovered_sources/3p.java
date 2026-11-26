/*
 * Decompiled with CFR 0.152.
 */
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 3p {
    private final String 4;
    private final String 3;
    private final SocketAddress 2;
    private final SocketAddress 1;
    private String 7;
    private static transient /* synthetic */ String MWqRWGNCgW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3p(String string, String string2, SocketAddress socketAddress, SocketAddress socketAddress2) {
        this.4 = (String)ObjectUtil.checkNotNull((Object)string, (String)"protocol");
        this.3 = (String)ObjectUtil.checkNotNull((Object)string2, (String)"authScheme");
        this.2 = (SocketAddress)ObjectUtil.checkNotNull((Object)socketAddress, (String)"proxyAddress");
        this.1 = (SocketAddress)ObjectUtil.checkNotNull((Object)socketAddress2, (String)"destinationAddress");
    }

    public String 4() {
        return this.4;
    }

    public String 5() {
        return this.3;
    }

    public SocketAddress 8() {
        return this.2;
    }

    public SocketAddress 4() {
        return this.1;
    }

    public String toString() {
        if (this.7 != null) {
            return this.7;
        }
        StringBuilder stringBuilder = new StringBuilder(128).append(StringUtil.simpleClassName((Object)this)).append('(').append(this.4).append(", ").append(this.3).append(", ").append(this.2).append(" => ").append(this.1).append(')');
        this.7 = stringBuilder.toString();
        return this.7;
    }
}

