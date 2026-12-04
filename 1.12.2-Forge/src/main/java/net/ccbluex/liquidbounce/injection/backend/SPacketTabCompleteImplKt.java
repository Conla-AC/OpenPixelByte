/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.play.server.SPacketTabComplete
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketTabComplete;
import net.ccbluex.liquidbounce.injection.backend.SPacketTabCompleteImpl;
import net.minecraft.network.play.server.SPacketTabComplete;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/network/play/server/SPacketTabComplete;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/server/ISPacketTabComplete;", "wrap", "LiquidBounce"})
public final class SPacketTabCompleteImplKt {
    @NotNull
    public static final SPacketTabComplete unwrap(@NotNull ISPacketTabComplete iSPacketTabComplete) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iSPacketTabComplete, "$this$unwrap");
        return (SPacketTabComplete)((SPacketTabCompleteImpl)iSPacketTabComplete).getWrapped();
    }

    @NotNull
    public static final ISPacketTabComplete wrap(@NotNull SPacketTabComplete sPacketTabComplete) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(sPacketTabComplete, "$this$wrap");
        return new SPacketTabCompleteImpl<SPacketTabComplete>(sPacketTabComplete);
    }
}

