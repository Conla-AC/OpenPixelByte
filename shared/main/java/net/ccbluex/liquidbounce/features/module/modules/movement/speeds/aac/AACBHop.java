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

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016\u00a8\u0006\n"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AACBHop;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "onDisable", "", "onMotion", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AACBHop
extends SpeedMode {
    @Override
    public void onMotion() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2.isInWater()) {
            return;
        }
        if (MovementUtils.isMoving()) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.08f);
            if (iEntityPlayerSP2.getOnGround()) {
                iEntityPlayerSP2.setMotionY(0.399);
                float f = iEntityPlayerSP2.getRotationYaw() * ((float)Math.PI / 180);
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                double d = iEntityPlayerSP3.getMotionX();
                IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP3;
                boolean bl = false;
                float f2 = (float)Math.sin(f);
                iEntityPlayerSP4.setMotionX(0.66 - (double)(f2 * 0.2f));
                IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP2;
                d = iEntityPlayerSP5.getMotionZ();
                iEntityPlayerSP4 = iEntityPlayerSP5;
                bl = false;
                f2 = (float)Math.cos(f);
                iEntityPlayerSP4.setMotionZ(0.66 + (double)(f2 * 0.2f));
                MinecraftInstance.mc.getTimer().setTimerSpeed(2.0f);
                {}
            } else {
                IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP2;
                iEntityPlayerSP6.setMotionY(iEntityPlayerSP6.getMotionY() * 0.97);
                IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP2;
                iEntityPlayerSP7.setMotionX(iEntityPlayerSP7.getMotionX() * 1.008);
                IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP2;
                iEntityPlayerSP8.setMotionZ(iEntityPlayerSP8.getMotionZ() * 1.008);
                {}
            }
        } else {
            iEntityPlayerSP2.setMotionX(0.0);
            iEntityPlayerSP2.setMotionZ(0.0);
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    @Override
    public void onDisable() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
    }

    public AACBHop() {
        super("AACBHop");
    }
}

