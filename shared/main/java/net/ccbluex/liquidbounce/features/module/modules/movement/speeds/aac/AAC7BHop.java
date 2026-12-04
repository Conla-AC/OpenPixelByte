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

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AAC7BHop;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "onMotion", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AAC7BHop
extends SpeedMode {
    @Override
    public void onUpdate() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (!MovementUtils.isMoving() || iEntityPlayerSP2.getRidingEntity() != null || iEntityPlayerSP2.getHurtTime() > 0) {
            return;
        }
        if (iEntityPlayerSP2.getOnGround()) {
            iEntityPlayerSP2.jump();
            iEntityPlayerSP2.setMotionY(0.405);
            IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
            iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * 1.004);
            IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
            iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() * 1.004);
            return;
        }
        double d = (double)MovementUtils.INSTANCE.getSpeed() * 1.0072;
        double d2 = Math.toRadians(iEntityPlayerSP2.getRotationYaw());
        IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP2;
        boolean bl = false;
        double d3 = Math.sin(d2);
        iEntityPlayerSP5.setMotionX(-d3 * d);
        iEntityPlayerSP5 = iEntityPlayerSP2;
        bl = false;
        d3 = Math.cos(d2);
        iEntityPlayerSP5.setMotionZ(d3 * d);
    }

    @Override
    public void onMotion() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    public AAC7BHop() {
        super("AAC7BHop");
    }
}

