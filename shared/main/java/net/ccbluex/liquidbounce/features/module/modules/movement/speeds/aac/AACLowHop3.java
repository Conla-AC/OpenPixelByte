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

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AACLowHop3;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "firstJump", "", "waitForGround", "onEnable", "", "onMotion", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AACLowHop3
extends SpeedMode {
    public boolean firstJump;
    public boolean waitForGround;

    @Override
    public void onEnable() {
        this.firstJump = true;
    }

    @Override
    public void onMotion() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (MovementUtils.isMoving()) {
            if (iEntityPlayerSP2.getHurtTime() <= 0) {
                if (iEntityPlayerSP2.getOnGround()) {
                    this.waitForGround = false;
                    if (!this.firstJump) {
                        this.firstJump = true;
                    }
                    iEntityPlayerSP2.jump();
                    iEntityPlayerSP2.setMotionY(0.41);
                    {}
                } else {
                    if (this.waitForGround) {
                        return;
                    }
                    if (iEntityPlayerSP2.isCollidedHorizontally()) {
                        return;
                    }
                    this.firstJump = false;
                    IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                    iEntityPlayerSP3.setMotionY(iEntityPlayerSP3.getMotionY() - 0.0149);
                }
                if (!iEntityPlayerSP2.isCollidedHorizontally()) {
                    double d;
                    if (this.firstJump) {
                        d = 0.0016;
                        {}
                    } else {
                        d = 0.001799;
                    }
                    MovementUtils.forward(d);
                    {}
                }
            } else {
                this.firstJump = true;
                this.waitForGround = true;
                {}
            }
        } else {
            iEntityPlayerSP2.setMotionZ(0.0);
            iEntityPlayerSP2.setMotionX(0.0);
        }
        double d = MovementUtils.INSTANCE.getSpeed();
        double d2 = MovementUtils.getDirection();
        IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
        boolean bl = false;
        double d3 = Math.sin(d2);
        iEntityPlayerSP4.setMotionX(-(d3 * d));
        d2 = MovementUtils.getDirection();
        iEntityPlayerSP4 = iEntityPlayerSP2;
        bl = false;
        d3 = Math.cos(d2);
        iEntityPlayerSP4.setMotionZ(d3 * d);
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    public AACLowHop3() {
        super("AACLowHop3");
    }
}

