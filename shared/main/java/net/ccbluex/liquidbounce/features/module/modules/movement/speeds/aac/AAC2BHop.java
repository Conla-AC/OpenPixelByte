/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AAC2BHop;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "onMotion", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AAC2BHop
extends SpeedMode {
    @Override
    public void onMotion() {
        IEntityPlayerSP iEntityPlayerSP;
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        if ((iEntityPlayerSP = iEntityPlayerSP2).isInWater()) {
            return;
        }
        if (MovementUtils.isMoving()) {
            if (iEntityPlayerSP.getOnGround()) {
                iEntityPlayerSP.jump();
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
                iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * 1.02);
                IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
                iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() * 1.02);
                {}
            } else {
                if (AAC2BHop.uAwlcGsdAkXit(iEntityPlayerSP.getMotionY(), -0.2) > 0) {
                    iEntityPlayerSP.setJumpMovementFactor(0.08f);
                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
                    iEntityPlayerSP5.setMotionY(iEntityPlayerSP5.getMotionY() + 0.01431);
                    iEntityPlayerSP.setJumpMovementFactor(0.07f);
                }
                {}
            }
        } else {
            iEntityPlayerSP.setMotionX(0.0);
            iEntityPlayerSP.setMotionZ(0.0);
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    public AAC2BHop() {
        super("AAC2BHop");
    }

    private static int uAwlcGsdAkXit(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

