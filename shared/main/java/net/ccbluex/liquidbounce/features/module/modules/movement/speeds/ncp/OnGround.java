/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.ncp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/ncp/OnGround;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "onMotion", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class OnGround
extends SpeedMode {
    @Override
    public void onMotion() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null || !MovementUtils.isMoving()) {
            return;
        }
        if (OnGround.BzUtEsoWlM(iEntityPlayerSP.getFallDistance(), 3.994) > 0) {
            return;
        }
        if (iEntityPlayerSP.isInWater() || iEntityPlayerSP.isOnLadder() || iEntityPlayerSP.isCollidedHorizontally()) {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        iEntityPlayerSP2.setPosY(iEntityPlayerSP2.getPosY() - (double)0.3993f);
        iEntityPlayerSP.setMotionY(-1000.0);
        iEntityPlayerSP.setCameraPitch(0.3f);
        iEntityPlayerSP.setDistanceWalkedModified(44.0f);
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        if (iEntityPlayerSP.getOnGround()) {
            IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
            iEntityPlayerSP3.setPosY(iEntityPlayerSP3.getPosY() + (double)0.3993f);
            iEntityPlayerSP.setMotionY(0.3993f);
            iEntityPlayerSP.setDistanceWalkedOnStepModified(44.0f);
            IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
            iEntityPlayerSP4.setMotionX(iEntityPlayerSP4.getMotionX() * (double)1.59f);
            IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
            iEntityPlayerSP5.setMotionZ(iEntityPlayerSP5.getMotionZ() * (double)1.59f);
            iEntityPlayerSP.setCameraPitch(0.0f);
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.199f);
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    public OnGround() {
        super("OnGround");
    }

    private static int BzUtEsoWlM(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

