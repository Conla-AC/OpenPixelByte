/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.NetworkManager
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.injection.backend.NetworkManagerImpl;
import net.minecraft.network.NetworkManager;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/network/NetworkManager;", "Lnet/ccbluex/liquidbounce/api/minecraft/INetworkManager;", "wrap", "LiquidBounce"})
public final class NetworkManagerImplKt {
    @NotNull
    public static final NetworkManager unwrap(@NotNull INetworkManager iNetworkManager) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iNetworkManager, "$this$unwrap");
        return ((NetworkManagerImpl)iNetworkManager).getWrapped();
    }

    @NotNull
    public static final INetworkManager wrap(@NotNull NetworkManager networkManager) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(networkManager, "$this$wrap");
        return new NetworkManagerImpl(networkManager);
    }
}

