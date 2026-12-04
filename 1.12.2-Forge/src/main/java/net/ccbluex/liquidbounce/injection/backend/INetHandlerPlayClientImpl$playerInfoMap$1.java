/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.network.NetworkPlayerInfo
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.injection.backend.NetworkPlayerInfoImpl;
import net.ccbluex.liquidbounce.injection.backend.NetworkPlayerInfoImplKt;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/minecraft/client/network/NetworkPlayerInfo;", "p1", "Lnet/ccbluex/liquidbounce/api/minecraft/client/network/INetworkPlayerInfo;", "invoke"})
public final class INetHandlerPlayClientImpl$playerInfoMap$1
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final INetHandlerPlayClientImpl$playerInfoMap$1 INSTANCE = new INetHandlerPlayClientImpl$playerInfoMap$1();

    @NotNull
    public final NetworkPlayerInfo invoke(@NotNull INetworkPlayerInfo p1) {
        Intrinsics.checkParameterIsNotNull(p1, "p1");
        INetworkPlayerInfo $this$unwrap$iv = p1;
        boolean $i$f$unwrap = false;
        return ((NetworkPlayerInfoImpl)$this$unwrap$iv).getWrapped();
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(NetworkPlayerInfoImplKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "unwrap";
    }

    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/network/INetworkPlayerInfo;)Lnet/minecraft/client/network/NetworkPlayerInfo;";
    }

    public INetHandlerPlayClientImpl$playerInfoMap$1() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo)p0); }
}
