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

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AAC6BHop;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "legitJump", "", "onDisable", "", "onEnable", "onMotion", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AAC6BHop
extends SpeedMode {
    public boolean legitJump;

    @Override
    public void onUpdate() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        if (iEntityPlayerSP2.isInWater()) {
            return;
        }
        if (MovementUtils.isMoving()) {
            if (iEntityPlayerSP2.getOnGround()) {
                if (this.legitJump) {
                    iEntityPlayerSP2.setMotionY(0.4);
                    MovementUtils.strafe(0.15f);
                    iEntityPlayerSP2.setOnGround(false);
                    this.legitJump = false;
                    return;
                }
                iEntityPlayerSP2.setMotionY(0.41);
                MovementUtils.strafe(0.47458485f);
            }
            if (AAC6BHop.yOgMdptETJpgLVWQTX(iEntityPlayerSP2.getMotionY(), 0.0) < 0 && AAC6BHop.AiagHSDWSEklwTO(iEntityPlayerSP2.getMotionY(), -0.2) > 0) {
                MinecraftInstance.mc.getTimer().setTimerSpeed((float)(1.2 + iEntityPlayerSP2.getMotionY()));
            }
            iEntityPlayerSP2.setSpeedInAir(0.022151f);
            {}
        } else {
            this.legitJump = true;
            iEntityPlayerSP2.setMotionX(0.0);
            iEntityPlayerSP2.setMotionZ(0.0);
        }
    }

    @Override
    public void onMotion() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    @Override
    public void onEnable() {
        this.legitJump = true;
    }

    @Override
    public void onDisable() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            iEntityPlayerSP.setSpeedInAir(0.02f);
            {}
        }
    }

    public AAC6BHop() {
        super("AAC6BHop");
    }

    private static int AiagHSDWSEklwTO(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int yOgMdptETJpgLVWQTX(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

