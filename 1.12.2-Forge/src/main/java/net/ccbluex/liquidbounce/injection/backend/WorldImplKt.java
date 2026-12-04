/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.injection.backend.WorldImpl;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/world/World;", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorld;", "wrap", "LiquidBounce"})
public final class WorldImplKt {
    @NotNull
    public static final World unwrap(@NotNull IWorld iWorld) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iWorld, "$this$unwrap");
        return ((WorldImpl)iWorld).getWrapped();
    }

    @NotNull
    public static final IWorld wrap(@NotNull World world) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(world, "$this$wrap");
        return new WorldImpl<World>(world);
    }
}

