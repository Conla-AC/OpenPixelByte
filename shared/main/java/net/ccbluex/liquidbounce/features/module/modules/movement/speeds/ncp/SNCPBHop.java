/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.ncp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovementInput;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/ncp/SNCPBHop;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "baseMoveSpeed", "", "getBaseMoveSpeed", "()D", "lastDist", "level", "", "moveSpeed", "timerDelay", "onDisable", "", "onEnable", "onMotion", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "round", "value", "LiquidBounce"})
public final class SNCPBHop
extends SpeedMode {
    public int level = 1;
    public double moveSpeed = 0.2873;
    public double lastDist;
    public int timerDelay;

    @Override
    public void onEnable() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        this.lastDist = 0.0;
        this.moveSpeed = 0.0;
        this.level = 4;
    }

    @Override
    public void onDisable() {
        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
        this.moveSpeed = this.getBaseMoveSpeed();
        this.level = 0;
    }

    @Override
    public void onMotion() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        double d = iEntityPlayerSP.getPosX();
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        double d2 = d - iEntityPlayerSP2.getPrevPosX();
        IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
        }
        double d3 = iEntityPlayerSP3.getPosZ();
        IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP4 == null) {
            Intrinsics.throwNpe();
        }
        double d4 = d3 - iEntityPlayerSP4.getPrevPosZ();
        this.lastDist = Math.sqrt(d2 * d2 + d4 * d4);
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        block69: {
            block77: {
                block76: {
                    boolean bl;
                    block73: {
                        block75: {
                            block74: {
                                boolean bl2;
                                block72: {
                                    block71: {
                                        block70: {
                                            block67: {
                                                block68: {
                                                    Intrinsics.checkParameterIsNotNull(moveEvent, "event");
                                                    SNCPBHop sNCPBHop = this;
                                                    ++sNCPBHop.timerDelay;
                                                    int cfr_ignored_0 = sNCPBHop.timerDelay;
                                                    this.timerDelay %= 5;
                                                    if (this.timerDelay != 0) {
                                                        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                                                        {}
                                                    } else {
                                                        if (MovementUtils.isMoving()) {
                                                            MinecraftInstance.mc.getTimer().setTimerSpeed(32767.0f);
                                                        }
                                                        if (MovementUtils.isMoving()) {
                                                            MinecraftInstance.mc.getTimer().setTimerSpeed(1.3f);
                                                            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                                            if (iEntityPlayerSP == null) {
                                                                Intrinsics.throwNpe();
                                                            }
                                                            iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * (double)1.02f);
                                                            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                                                            if (iEntityPlayerSP2 == null) {
                                                                Intrinsics.throwNpe();
                                                            }
                                                            iEntityPlayerSP2.setMotionZ(iEntityPlayerSP2.getMotionZ() * (double)1.02f);
                                                        }
                                                    }
                                                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                                    if (iEntityPlayerSP == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    if (iEntityPlayerSP.getOnGround() && MovementUtils.isMoving()) {
                                                        this.level = 2;
                                                    }
                                                    IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                                                    if (iEntityPlayerSP3 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    double d = iEntityPlayerSP3.getPosY();
                                                    IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                                                    if (iEntityPlayerSP4 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    if (SNCPBHop.NoogxEZEsXtkKSS(this.round(d - (double)((int)iEntityPlayerSP4.getPosY())), this.round(0.138)) == 0) {
                                                        IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                                                        if (iEntityPlayerSP5 == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        iEntityPlayerSP5.setMotionY(iEntityPlayerSP5.getMotionY() - 0.08);
                                                        moveEvent.setY(moveEvent.getY() - 0.09316090325960147);
                                                        IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                                                        if (iEntityPlayerSP6 == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        iEntityPlayerSP6.setPosY(iEntityPlayerSP6.getPosY() - 0.09316090325960147);
                                                    }
                                                    if (this.level != 1) break block67;
                                                    IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                                    if (iEntityPlayerSP7 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    if (SNCPBHop.AaeIdnbMYsSBqq(iEntityPlayerSP7.getMoveForward(), 0.0f) != 0) break block68;
                                                    IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                                                    if (iEntityPlayerSP8 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    if (SNCPBHop.AaeIdnbMYsSBqq(iEntityPlayerSP8.getMoveStrafing(), 0.0f) == 0) break block67;
                                                }
                                                this.level = 2;
                                                this.moveSpeed = 1.35 * this.getBaseMoveSpeed() - 0.01;
                                                {}
                                                break block69;
                                            }
                                            if (this.level != 2) break block70;
                                            this.level = 3;
                                            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                            if (iEntityPlayerSP == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            iEntityPlayerSP.setMotionY(0.3994f);
                                            moveEvent.setY(0.3994f);
                                            this.moveSpeed *= 2.149;
                                            {}
                                            break block69;
                                        }
                                        if (this.level != 3) break block71;
                                        this.level = 4;
                                        double d = 0.66 * (this.lastDist - this.getBaseMoveSpeed());
                                        this.moveSpeed = this.lastDist - d;
                                        {}
                                        break block69;
                                    }
                                    if (this.level != 88) break block72;
                                    this.moveSpeed = this.getBaseMoveSpeed();
                                    this.lastDist = 0.0;
                                    this.level = 89;
                                    {}
                                    break block69;
                                }
                                if (this.level != 89) break block73;
                                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                                if (iWorldClient == null) {
                                    Intrinsics.throwNpe();
                                }
                                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP == null) {
                                    Intrinsics.throwNpe();
                                }
                                IEntity iEntity = iEntityPlayerSP;
                                IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP9 == null) {
                                    Intrinsics.throwNpe();
                                }
                                IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP9.getEntityBoundingBox();
                                IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP10 == null) {
                                    Intrinsics.throwNpe();
                                }
                                Collection<IAxisAlignedBB> collection = iWorldClient.getCollidingBoundingBoxes(iEntity, iAxisAlignedBB.offset(0.0, iEntityPlayerSP10.getMotionY(), 0.0));
                                boolean bl3 = false;
                                if (!collection.isEmpty()) {
                                    bl2 = true;
                                    {}
                                } else {
                                    bl2 = false;
                                }
                                if (bl2) break block74;
                                IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP11 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (!iEntityPlayerSP11.isCollidedVertically()) break block75;
                            }
                            this.level = 1;
                        }
                        this.lastDist = 0.0;
                        this.moveSpeed = this.getBaseMoveSpeed();
                        return;
                    }
                    IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                    if (iWorldClient == null) {
                        Intrinsics.throwNpe();
                    }
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    IEntity iEntity = iEntityPlayerSP;
                    IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP12 == null) {
                        Intrinsics.throwNpe();
                    }
                    IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP12.getEntityBoundingBox();
                    IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP13 == null) {
                        Intrinsics.throwNpe();
                    }
                    Collection<IAxisAlignedBB> collection = iWorldClient.getCollidingBoundingBoxes(iEntity, iAxisAlignedBB.offset(0.0, iEntityPlayerSP13.getMotionY(), 0.0));
                    boolean bl4 = false;
                    if (!collection.isEmpty()) {
                        bl = true;
                        {}
                    } else {
                        bl = false;
                    }
                    if (bl) break block76;
                    IEntityPlayerSP iEntityPlayerSP14 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP14 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!iEntityPlayerSP14.isCollidedVertically()) break block77;
                }
                this.moveSpeed = this.getBaseMoveSpeed();
                this.lastDist = 0.0;
                this.level = 88;
                return;
            }
            this.moveSpeed = this.lastDist - this.lastDist / 159.0;
        }
        this.moveSpeed = RangesKt.coerceAtLeast(this.moveSpeed, this.getBaseMoveSpeed());
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IMovementInput iMovementInput = iEntityPlayerSP.getMovementInput();
        float f = iMovementInput.getMoveForward();
        float f2 = iMovementInput.getMoveStrafe();
        IEntityPlayerSP iEntityPlayerSP15 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP15 == null) {
            Intrinsics.throwNpe();
        }
        float f3 = iEntityPlayerSP15.getRotationYaw();
        if (SNCPBHop.AaeIdnbMYsSBqq(f, 0.0f) == 0 && SNCPBHop.AaeIdnbMYsSBqq(f2, 0.0f) == 0) {
            moveEvent.setX(0.0);
            moveEvent.setZ(0.0);
            {}
        } else if (SNCPBHop.AaeIdnbMYsSBqq(f, 0.0f) != 0) {
            if (SNCPBHop.QFKmemACGKJUZvrM(f2, 1.0f) >= 0) {
                int n;
                if (SNCPBHop.QFKmemACGKJUZvrM(f, 0.0f) > 0) {
                    n = -45;
                    {}
                } else {
                    n = 45;
                }
                f3 += (float)n;
                f2 = 0.0f;
                {}
            } else if (SNCPBHop.AaeIdnbMYsSBqq(f2, -1.0f) <= 0) {
                int n;
                if (SNCPBHop.QFKmemACGKJUZvrM(f, 0.0f) > 0) {
                    n = 45;
                    {}
                } else {
                    n = -45;
                }
                f3 += (float)n;
                f2 = 0.0f;
            }
            if (SNCPBHop.QFKmemACGKJUZvrM(f, 0.0f) > 0) {
                f = 1.0f;
                {}
            } else if (SNCPBHop.AaeIdnbMYsSBqq(f, 0.0f) < 0) {
                f = -1.0f;
            }
        }
        double d = Math.cos(Math.toRadians((double)f3 + 90.0));
        double d2 = Math.sin(Math.toRadians((double)f3 + 90.0));
        moveEvent.setX((double)f * this.moveSpeed * d + (double)f2 * this.moveSpeed * d2);
        moveEvent.setZ((double)f * this.moveSpeed * d2 - (double)f2 * this.moveSpeed * d);
        IEntityPlayerSP iEntityPlayerSP16 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP16 == null) {
            Intrinsics.throwNpe();
        }
        iEntityPlayerSP16.setStepHeight(0.6f);
        if (SNCPBHop.AaeIdnbMYsSBqq(f, 0.0f) == 0 && SNCPBHop.AaeIdnbMYsSBqq(f2, 0.0f) == 0) {
            moveEvent.setX(0.0);
            moveEvent.setZ(0.0);
        }
    }

    public final double getBaseMoveSpeed() {
        double d = 0.2873;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (iEntityPlayerSP.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            IPotionEffect iPotionEffect = iEntityPlayerSP2.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED));
            if (iPotionEffect == null) {
                Intrinsics.throwNpe();
            }
            d *= 1.0 + 0.2 * (double)(iPotionEffect.getAmplifier() + 1);
        }
        return d;
    }

    public final double round(double d) {
        BigDecimal bigDecimal = new BigDecimal(d);
        BigDecimal bigDecimal2 = bigDecimal.setScale(3, RoundingMode.HALF_UP);
        Intrinsics.checkExpressionValueIsNotNull(bigDecimal2, "bigDecimal.setScale(3, RoundingMode.HALF_UP)");
        bigDecimal = bigDecimal2;
        return bigDecimal.doubleValue();
    }

    public SNCPBHop() {
        super("SNCPBHop");
    }

    private static int QFKmemACGKJUZvrM(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int AaeIdnbMYsSBqq(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int NoogxEZEsXtkKSS(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

