/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AACHop350;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "Lnet/ccbluex/liquidbounce/event/Listenable;", "()V", "handleEvents", "", "onDisable", "", "onEnable", "onMotion", "event", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "onMove", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AACHop350
extends SpeedMode
implements Listenable {
    @Override
    public void onMotion() {
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (motionEvent.getEventState() == EventState.POST && MovementUtils.isMoving() && !iEntityPlayerSP2.isInWater() && !iEntityPlayerSP2.isInLava()) {
            IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
            iEntityPlayerSP3.setJumpMovementFactor(iEntityPlayerSP3.getJumpMovementFactor() + 0.00208f);
            if (AACHop350.EHhfDKrGZLarvaVc(iEntityPlayerSP2.getFallDistance(), 1.0f) <= 0) {
                if (iEntityPlayerSP2.getOnGround()) {
                    iEntityPlayerSP2.jump();
                    IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
                    iEntityPlayerSP4.setMotionX(iEntityPlayerSP4.getMotionX() * (double)1.0118f);
                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP2;
                    iEntityPlayerSP5.setMotionZ(iEntityPlayerSP5.getMotionZ() * (double)1.0118f);
                    {}
                } else {
                    IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP2;
                    iEntityPlayerSP6.setMotionY(iEntityPlayerSP6.getMotionY() - (double)0.0147f);
                    IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP2;
                    iEntityPlayerSP7.setMotionX(iEntityPlayerSP7.getMotionX() * (double)1.00138f);
                    IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP2;
                    iEntityPlayerSP8.setMotionZ(iEntityPlayerSP8.getMotionZ() * (double)1.00138f);
                }
            }
        }
    }

    @Override
    public void onEnable() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2.getOnGround()) {
            iEntityPlayerSP2.setMotionZ(0.0);
            iEntityPlayerSP2.setMotionX(iEntityPlayerSP2.getMotionZ());
        }
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            iEntityPlayerSP.setJumpMovementFactor(0.02f);
            {}
        }
    }

    @Override
    public boolean handleEvents() {
        return this.isActive();
    }

    public AACHop350() {
        super("AACHop3.5.0");
        LiquidBounce.INSTANCE.getEventManager().registerListener(this);
    }

    private static int EHhfDKrGZLarvaVc(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

