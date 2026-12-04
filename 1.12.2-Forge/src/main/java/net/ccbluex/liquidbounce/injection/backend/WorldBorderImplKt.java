/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.border.WorldBorder
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.world.border.IWorldBorder;
import net.ccbluex.liquidbounce.injection.backend.WorldBorderImpl;
import net.minecraft.world.border.WorldBorder;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/world/border/WorldBorder;", "Lnet/ccbluex/liquidbounce/api/minecraft/world/border/IWorldBorder;", "wrap", "LiquidBounce"})
public final class WorldBorderImplKt {
    @NotNull
    public static final WorldBorder unwrap(@NotNull IWorldBorder iWorldBorder) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iWorldBorder, "$this$unwrap");
        return ((WorldBorderImpl)iWorldBorder).getWrapped();
    }

    @NotNull
    public static final IWorldBorder wrap(@NotNull WorldBorder worldBorder) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(worldBorder, "$this$wrap");
        return new WorldBorderImpl(worldBorder);
    }
}

