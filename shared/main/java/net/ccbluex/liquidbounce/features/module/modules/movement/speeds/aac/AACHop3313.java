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
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016\u00a8\u0006\n"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AACHop3313;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "onDisable", "", "onMotion", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AACHop3313
extends SpeedMode {
    @Override
    public void onMotion() {
    }

    @Override
    public void onUpdate() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (!MovementUtils.isMoving() || iEntityPlayerSP2.isInWater() || iEntityPlayerSP2.isInLava() || iEntityPlayerSP2.isOnLadder() || iEntityPlayerSP2.isRiding() || iEntityPlayerSP2.getHurtTime() > 0) {
            return;
        }
        if (iEntityPlayerSP2.getOnGround() && iEntityPlayerSP2.isCollidedVertically()) {
            float f = iEntityPlayerSP2.getRotationYaw() * ((float)Math.PI / 180);
            IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
            double d = iEntityPlayerSP3.getMotionX();
            IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP3;
            boolean bl = false;
            float f2 = (float)Math.sin(f);
            iEntityPlayerSP4.setMotionX(d - (double)(f2 * 0.202f));
            IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP2;
            d = iEntityPlayerSP5.getMotionZ();
            iEntityPlayerSP4 = iEntityPlayerSP5;
            bl = false;
            f2 = (float)Math.cos(f);
            iEntityPlayerSP4.setMotionZ(d + (double)(f2 * 0.202f));
            iEntityPlayerSP2.setMotionY(0.405);
            LiquidBounce.INSTANCE.getEventManager().callEvent(new JumpEvent(0.405f));
            MovementUtils.strafe$default(0.0f, 1, null);
            {}
        } else if (AACHop3313.dmMPhpASiEgPPKZi(iEntityPlayerSP2.getFallDistance(), 0.31f) < 0) {
            float f;
            IBlock iBlock;
            IBlock iBlock2;
            WBlockPos wBlockPos = iEntityPlayerSP2.getPosition();
            IClassProvider iClassProvider = MinecraftInstance.classProvider;
            boolean bl = false;
            Object object = MinecraftInstance.mc.getTheWorld();
            if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos)) != null) {
                iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                {}
            } else {
                iBlock2 = null;
            }
            if (iClassProvider.isBlockCarpet(iBlock = iBlock2)) {
                return;
            }
            if (AACHop3313.dmMPhpASiEgPPKZi(iEntityPlayerSP2.getMoveStrafing(), 0.0f) == 0) {
                f = 0.027f;
                {}
            } else {
                f = 0.021f;
            }
            iEntityPlayerSP2.setJumpMovementFactor(f);
            IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP2;
            iEntityPlayerSP6.setMotionX(iEntityPlayerSP6.getMotionX() * 1.001);
            IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP2;
            iEntityPlayerSP7.setMotionZ(iEntityPlayerSP7.getMotionZ() * 1.001);
            if (!iEntityPlayerSP2.isCollidedHorizontally()) {
                IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP2;
                iEntityPlayerSP8.setMotionY(iEntityPlayerSP8.getMotionY() - 0.01499999314546585);
                {}
            }
        } else {
            iEntityPlayerSP2.setJumpMovementFactor(0.02f);
        }
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        iEntityPlayerSP.setJumpMovementFactor(0.02f);
    }

    public AACHop3313() {
        super("AACHop3.3.13");
    }

    private static int dmMPhpASiEgPPKZi(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

