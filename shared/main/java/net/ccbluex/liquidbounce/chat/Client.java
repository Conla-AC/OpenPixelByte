/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelPipeline
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.nio.NioEventLoopGroup
 *  io.netty.channel.socket.SocketChannel
 *  io.netty.channel.socket.nio.NioSocketChannel
 *  io.netty.handler.codec.http.DefaultHttpHeaders
 *  io.netty.handler.codec.http.HttpClientCodec
 *  io.netty.handler.codec.http.HttpHeaders
 *  io.netty.handler.codec.http.HttpObjectAggregator
 *  io.netty.handler.codec.http.websocketx.TextWebSocketFrame
 *  io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker
 *  io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory
 *  io.netty.handler.codec.http.websocketx.WebSocketVersion
 *  io.netty.handler.ssl.SslContext
 *  io.netty.handler.ssl.util.InsecureTrustManagerFactory
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.chat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory;
import io.netty.handler.codec.http.websocketx.WebSocketVersion;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.UUID;
import javax.net.ssl.TrustManagerFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.chat.ClientHandler;
import net.ccbluex.liquidbounce.chat.ClientListener;
import net.ccbluex.liquidbounce.chat.packet.PacketDeserializer;
import net.ccbluex.liquidbounce.chat.packet.PacketSerializer;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientErrorPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientMessagePacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientMojangInfoPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientNewJWTPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientPrivateMessagePacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientSuccessPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.Packet;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerBanUserPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerLoginJWTPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerLoginMojangPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerMessagePacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerPrivateMessagePacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerRequestJWTPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerRequestMojangInfoPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerUnbanUserPacket;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.login.UserUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0018J\u0006\u0010 \u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u0018J\u0006\u0010%\u001a\u00020\u001eJ\u0015\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0018H\u0000\u00a2\u0006\u0002\b(J\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0018J\u000e\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,J\u0016\u0010-\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u0018J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002J\u000e\u0010/\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u00060"}, d2={"Lnet/ccbluex/liquidbounce/chat/Client;", "Lnet/ccbluex/liquidbounce/chat/ClientListener;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "channel", "Lio/netty/channel/Channel;", "getChannel$LiquidBounce", "()Lio/netty/channel/Channel;", "setChannel$LiquidBounce", "(Lio/netty/channel/Channel;)V", "deserializer", "Lnet/ccbluex/liquidbounce/chat/packet/PacketDeserializer;", "jwt", "", "getJwt", "()Z", "setJwt", "(Z)V", "loggedIn", "getLoggedIn", "setLoggedIn", "serializer", "Lnet/ccbluex/liquidbounce/chat/packet/PacketSerializer;", "username", "", "getUsername", "()Ljava/lang/String;", "setUsername", "(Ljava/lang/String;)V", "banUser", "", "target", "connect", "disconnect", "isConnected", "loginJWT", "token", "loginMojang", "onMessage", "message", "onMessage$LiquidBounce", "sendMessage", "sendPacket", "packet", "Lnet/ccbluex/liquidbounce/chat/packet/packets/Packet;", "sendPrivateMessage", "toUUID", "unbanUser", "LiquidBounce"})
public abstract class Client
extends MinecraftInstance
implements ClientListener {
    @Nullable
    public Channel channel;
    @NotNull
    public String username = "";
    public boolean jwt;
    public boolean loggedIn;
    public final PacketSerializer serializer = new PacketSerializer();
    public final PacketDeserializer deserializer = new PacketDeserializer();

    @Nullable
    public final Channel getChannel$LiquidBounce() {
        return this.channel;
    }

    public final void setChannel$LiquidBounce(@Nullable Channel channel) {
        this.channel = channel;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public final void setUsername(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.username = string;
    }

    public final boolean getJwt() {
        return this.jwt;
    }

    public final void setJwt(boolean bl) {
        this.jwt = bl;
    }

    public final boolean getLoggedIn() {
        return this.loggedIn;
    }

    public final void setLoggedIn(boolean bl) {
        this.loggedIn = bl;
    }

    public final void connect() {
        try {
        SslContext sslContext;
        this.onConnect();
        URI uRI = new URI("wss://chat.liquidbounce.net:7886/ws");
        boolean bl = StringsKt.equals(uRI.getScheme(), "wss", true);
        if (bl) {
            sslContext = SslContext.newClientContext((TrustManagerFactory)InsecureTrustManagerFactory.INSTANCE);
            {}
        } else {
            sslContext = null;
        }
        SslContext sslContext2 = sslContext;
        NioEventLoopGroup nioEventLoopGroup = new NioEventLoopGroup();
        WebSocketClientHandshaker webSocketClientHandshaker = WebSocketClientHandshakerFactory.newHandshaker((URI)uRI, (WebSocketVersion)WebSocketVersion.V13, null, (boolean)true, (HttpHeaders)((HttpHeaders)new DefaultHttpHeaders()));
        Intrinsics.checkExpressionValueIsNotNull(webSocketClientHandshaker, "WebSocketClientHandshake\u2026ue, DefaultHttpHeaders())");
        ClientHandler clientHandler = new ClientHandler(this, webSocketClientHandshaker);
        Bootstrap bootstrap = new Bootstrap();
        ((Bootstrap)((Bootstrap)bootstrap.group((EventLoopGroup)nioEventLoopGroup)).channel(NioSocketChannel.class)).handler((ChannelHandler)new ChannelInitializer<SocketChannel>(){
            public final SslContext $sslContext = sslContext2;
            public final ClientHandler $handler = clientHandler;

            public void initChannel(@NotNull SocketChannel socketChannel) {
                Intrinsics.checkParameterIsNotNull(socketChannel, "ch");
                ChannelPipeline channelPipeline = socketChannel.pipeline();
                if (this.$sslContext != null) {
                    channelPipeline.addLast(new ChannelHandler[]{(ChannelHandler)this.$sslContext.newHandler(socketChannel.alloc())});
                }
                channelPipeline.addLast(new ChannelHandler[]{(ChannelHandler)new HttpClientCodec(), (ChannelHandler)new HttpObjectAggregator(8192), (ChannelHandler)this.$handler});
            }

        });
        this.channel = bootstrap.connect(uRI.getHost(), uRI.getPort()).sync().channel();
        clientHandler.getHandshakeFuture().sync();
        if (this.isConnected()) {
            this.onConnected();
        }
    
        } catch (Exception error) {
            Client.<RuntimeException>rethrowConnectionError(error);
        }
    }

    public final void disconnect() {
        Channel channel = this.channel;
        if (channel != null) {
            channel.close();
            {}
        }
        this.channel = null;
        this.username = "";
        this.jwt = false;
    }

    public final void loginMojang() {
        this.sendPacket(new ServerRequestMojangInfoPacket());
    }

    public final void loginJWT(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "token");
        this.onLogon();
        this.sendPacket(new ServerLoginJWTPacket(string, true));
        this.jwt = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isConnected() {
        if (this.channel == null) return false;
        Channel channel = this.channel;
        if (channel == null) {
            Intrinsics.throwNpe();
        }
        if (!channel.isOpen()) return false;
        boolean bl = true;
        if (-" ".length() != (5 ^ " ".length())) return bl;
        return (0x3F & (0x3F ^ -" ".length())) != 0;
    }

    public final void onMessage$LiquidBounce(@NotNull String string) {
        Packet packet;
        block3: {
            Intrinsics.checkParameterIsNotNull(string, "message");
            Gson gson = new GsonBuilder().registerTypeAdapter((Type)((Object)Packet.class), (Object)this.deserializer).create();
            packet = (Packet)gson.fromJson(string, Packet.class);
            if (!(packet instanceof ClientMojangInfoPacket)) break block3;
            this.onLogon();
            try {
                String string2 = ((ClientMojangInfoPacket)packet).getSessionHash();
                MinecraftInstance.functions.sessionServiceJoinServer(MinecraftInstance.mc.getSession().getProfile(), MinecraftInstance.mc.getSession().getToken(), string2);
                this.username = MinecraftInstance.mc.getSession().getUsername();
                this.jwt = false;
                String string3 = MinecraftInstance.mc.getSession().getUsername();
                UUID uUID = MinecraftInstance.mc.getSession().getProfile().getId();
                Intrinsics.checkExpressionValueIsNotNull(uUID, "mc.session.profile.id");
                this.sendPacket(new ServerLoginMojangPacket(string3, uUID, true));
            }
            catch (Throwable throwable) {
                this.onError(throwable);
            }
            {}
            return;
        }
        Packet packet2 = packet;
        Intrinsics.checkExpressionValueIsNotNull(packet2, "packet");
        this.onPacket(packet2);
    }

    public final void sendPacket(@NotNull Packet packet) {
        Intrinsics.checkParameterIsNotNull(packet, "packet");
        Gson gson = new GsonBuilder().registerTypeAdapter((Type)((Object)Packet.class), (Object)this.serializer).create();
        Channel channel = this.channel;
        if (channel != null) {
            channel.writeAndFlush((Object)new TextWebSocketFrame(gson.toJson((Object)packet, (Type)((Object)Packet.class))));
            {}
        }
    }

    public final void sendMessage(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "message");
        this.sendPacket(new ServerMessagePacket(string));
    }

    public final void sendPrivateMessage(@NotNull String string, @NotNull String string2) {
        Intrinsics.checkParameterIsNotNull(string, "username");
        Intrinsics.checkParameterIsNotNull(string2, "message");
        this.sendPacket(new ServerPrivateMessagePacket(string, string2));
    }

    public final void banUser(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "target");
        this.sendPacket(new ServerBanUserPacket(this.toUUID(string)));
    }

    public final void unbanUser(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "target");
        this.sendPacket(new ServerUnbanUserPacket(this.toUUID(string)));
    }

    public final String toUUID(String string) {
        String string2;
        try {
            UUID.fromString(string);
            string2 = string;
            {}
        }
        catch (IllegalArgumentException illegalArgumentException) {
            String string3 = UserUtils.INSTANCE.getUUID(string);
            if (StringsKt.isBlank(string3)) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer(string3).insert(20, '-').insert(16, '-').insert(12, '-').insert(8, '-');
            String string4 = stringBuffer.toString();
            Intrinsics.checkExpressionValueIsNotNull(string4, "uuid.toString()");
            string2 = string4;
        }
        return string2;
    }

    public Client() {
        this.serializer.registerPacket("RequestMojangInfo", ServerRequestMojangInfoPacket.class);
        this.serializer.registerPacket("LoginMojang", ServerLoginMojangPacket.class);
        this.serializer.registerPacket("Message", ServerMessagePacket.class);
        this.serializer.registerPacket("PrivateMessage", ServerPrivateMessagePacket.class);
        this.serializer.registerPacket("BanUser", ServerBanUserPacket.class);
        this.serializer.registerPacket("UnbanUser", ServerUnbanUserPacket.class);
        this.serializer.registerPacket("RequestJWT", ServerRequestJWTPacket.class);
        this.serializer.registerPacket("LoginJWT", ServerLoginJWTPacket.class);
        this.deserializer.registerPacket("MojangInfo", ClientMojangInfoPacket.class);
        this.deserializer.registerPacket("NewJWT", ClientNewJWTPacket.class);
        this.deserializer.registerPacket("Message", ClientMessagePacket.class);
        this.deserializer.registerPacket("PrivateMessage", ClientPrivateMessagePacket.class);
        this.deserializer.registerPacket("Error", ClientErrorPacket.class);
        this.deserializer.registerPacket("Success", ClientSuccessPacket.class);
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> void rethrowConnectionError(Throwable error) throws E { throw (E)error; }
}

