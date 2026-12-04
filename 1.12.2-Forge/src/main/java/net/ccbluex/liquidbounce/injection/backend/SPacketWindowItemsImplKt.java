/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.play.server.SPacketWindowItems
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketWindowItems;
import net.ccbluex.liquidbounce.injection.backend.SPacketWindowItemsImpl;
import net.minecraft.network.play.server.SPacketWindowItems;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/network/play/server/SPacketWindowItems;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/server/ISPacketWindowItems;", "wrap", "LiquidBounce"})
public final class SPacketWindowItemsImplKt {
    @NotNull
    public static final SPacketWindowItems unwrap(@NotNull ISPacketWindowItems iSPacketWindowItems) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iSPacketWindowItems, "$this$unwrap");
        return (SPacketWindowItems)((SPacketWindowItemsImpl)iSPacketWindowItems).getWrapped();
    }

    @NotNull
    public static final ISPacketWindowItems wrap(@NotNull SPacketWindowItems sPacketWindowItems) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(sPacketWindowItems, "$this$wrap");
        return new SPacketWindowItemsImpl<SPacketWindowItems>(sPacketWindowItems);
    }
}

