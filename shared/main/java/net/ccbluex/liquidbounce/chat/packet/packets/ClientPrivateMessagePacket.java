/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.chat.packet.packets;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.chat.User;
import net.ccbluex.liquidbounce.chat.packet.packets.Packet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/liquidbounce/chat/packet/packets/ClientPrivateMessagePacket;", "Lnet/ccbluex/liquidbounce/chat/packet/packets/Packet;", "id", "", "user", "Lnet/ccbluex/liquidbounce/chat/User;", "content", "(Ljava/lang/String;Lnet/ccbluex/liquidbounce/chat/User;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getId", "getUser", "()Lnet/ccbluex/liquidbounce/chat/User;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LiquidBounce"})
public final class ClientPrivateMessagePacket
implements Packet {
    @SerializedName(value="author_id")
    @NotNull
    public final String id;
    @SerializedName(value="author_info")
    @NotNull
    public final User user;
    @SerializedName(value="content")
    @NotNull
    public final String content;

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final User getUser() {
        return this.user;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public ClientPrivateMessagePacket(@NotNull String string, @NotNull User user, @NotNull String string2) {
        Intrinsics.checkParameterIsNotNull(string, "id");
        Intrinsics.checkParameterIsNotNull(user, "user");
        Intrinsics.checkParameterIsNotNull(string2, "content");
        this.id = string;
        this.user = user;
        this.content = string2;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final User component2() {
        return this.user;
    }

    @NotNull
    public final String component3() {
        return this.content;
    }

    @NotNull
    public final ClientPrivateMessagePacket copy(@NotNull String string, @NotNull User user, @NotNull String string2) {
        Intrinsics.checkParameterIsNotNull(string, "id");
        Intrinsics.checkParameterIsNotNull(user, "user");
        Intrinsics.checkParameterIsNotNull(string2, "content");
        return new ClientPrivateMessagePacket(string, user, string2);
    }

    public static ClientPrivateMessagePacket copy$default(ClientPrivateMessagePacket clientPrivateMessagePacket, String string, User user, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = clientPrivateMessagePacket.id;
        }
        if ((n & 2) != 0) {
            user = clientPrivateMessagePacket.user;
        }
        if ((n & 4) != 0) {
            string2 = clientPrivateMessagePacket.content;
        }
        return clientPrivateMessagePacket.copy(string, user, string2);
    }

    @NotNull
    public String toString() {
        return "ClientPrivateMessagePacket(id=" + this.id + ", user=" + this.user + ", content=" + this.content + ")";
    }

    public int hashCode() {
        int n;
        int n2;
        int n3;
        String string = this.id;
        if (string != null) {
            n3 = string.hashCode();
            {}
        } else {
            n3 = 0;
        }
        int n4 = n3 * 31;
        User user = this.user;
        if (user != null) {
            n2 = ((Object)user).hashCode();
            {}
        } else {
            n2 = 0;
        }
        int n5 = (n4 + n2) * 31;
        String string2 = this.content;
        if (string2 != null) {
            n = string2.hashCode();
            {}
        } else {
            n = 0;
        }
        return n5 + n;
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof ClientPrivateMessagePacket)) break block3;
                ClientPrivateMessagePacket clientPrivateMessagePacket = (ClientPrivateMessagePacket)object;
                if (!Intrinsics.areEqual(this.id, clientPrivateMessagePacket.id) || !Intrinsics.areEqual(this.user, clientPrivateMessagePacket.user) || !Intrinsics.areEqual(this.content, clientPrivateMessagePacket.content)) break block3;
            }
            return true;
        }
        return false;
    }
}

