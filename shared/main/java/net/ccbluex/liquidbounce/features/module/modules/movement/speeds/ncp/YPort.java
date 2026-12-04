/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.ncp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/ncp/YPort;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "baseMoveSpeed", "", "getBaseMoveSpeed", "()D", "lastDist", "level", "", "moveSpeed", "safeJump", "", "timerDelay", "getBlock", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "offset", "axisAlignedBB", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;", "onMotion", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "round", "value", "LiquidBounce"})
public final class YPort
extends SpeedMode {
    public double moveSpeed = 0.2873;
    public int level = 1;
    public double lastDist;
    public int timerDelay;
    public boolean safeJump;

    @Override
    public void onMotion() {
        double d;
        block24: {
            block25: {
                if (this.safeJump || MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) break block24;
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP.isOnLadder()) break block24;
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP2.isInsideOfMaterial(MinecraftInstance.classProvider.getMaterialEnum(MaterialType.WATER))) break block24;
                IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP3 == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP3.isInsideOfMaterial(MinecraftInstance.classProvider.getMaterialEnum(MaterialType.LAVA))) break block24;
                IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP4 == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP4.isInWater()) break block24;
                if (!MinecraftInstance.classProvider.isBlockAir(this.getBlock(-1.1)) && !MinecraftInstance.classProvider.isBlockAir(this.getBlock(-1.1))) break block25;
                if (MinecraftInstance.classProvider.isBlockAir(this.getBlock(-0.1))) break block24;
                IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP5 == null) {
                    Intrinsics.throwNpe();
                }
                if (YPort.cHKRTMqKBsHprobf(iEntityPlayerSP5.getMotionX(), 0.0) == 0) break block24;
                IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP6 == null) {
                    Intrinsics.throwNpe();
                }
                if (YPort.cHKRTMqKBsHprobf(iEntityPlayerSP6.getMotionZ(), 0.0) == 0) break block24;
                IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP7 == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP7.getOnGround()) break block24;
                IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP8 == null) {
                    Intrinsics.throwNpe();
                }
                if (YPort.wgrPVgdqErgkvKroWc(iEntityPlayerSP8.getFallDistance(), 3.0f) >= 0) break block24;
                IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP9 == null) {
                    Intrinsics.throwNpe();
                }
                if (YPort.AIHVgiGVawKzF(iEntityPlayerSP9.getFallDistance(), 0.05) <= 0) break block24;
            }
            if (this.level == 3) {
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                iEntityPlayerSP.setMotionY(-0.3994);
            }
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        double d2 = iEntityPlayerSP.getPosX();
        IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP10 == null) {
            Intrinsics.throwNpe();
        }
        double d3 = d2 - iEntityPlayerSP10.getPrevPosX();
        IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP11 == null) {
            Intrinsics.throwNpe();
        }
        double d4 = iEntityPlayerSP11.getPosZ();
        IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP12 == null) {
            Intrinsics.throwNpe();
        }
        double d5 = d4 - iEntityPlayerSP12.getPrevPosZ();
        double d6 = d3 * d3 + d5 * d5;
        YPort yPort = this;
        boolean bl = false;
        yPort.lastDist = d = Math.sqrt(d6);
        if (!MovementUtils.isMoving()) {
            this.safeJump = true;
            {}
        } else {
            IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP13 == null) {
                Intrinsics.throwNpe();
            }
            if (iEntityPlayerSP13.getOnGround()) {
                this.safeJump = false;
            }
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        block54: {
            block58: {
                block57: {
                    block56: {
                        block55: {
                            block52: {
                                block53: {
                                    Intrinsics.checkParameterIsNotNull(moveEvent, "event");
                                    ++this.timerDelay;
                                    this.timerDelay %= 5;
                                    if (this.timerDelay != 0) {
                                        MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                                        {}
                                    } else {
                                        if (MovementUtils.INSTANCE.hasMotion()) {
                                            MinecraftInstance.mc.getTimer().setTimerSpeed(32767.0f);
                                        }
                                        if (MovementUtils.INSTANCE.hasMotion()) {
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
                                    if (iEntityPlayerSP.getOnGround() && MovementUtils.INSTANCE.hasMotion()) {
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
                                    if (YPort.ekyepzomSFBHp(this.round(d - (double)((int)iEntityPlayerSP4.getPosY())), this.round(0.138)) == 0) {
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
                                    if (this.level != 1) break block52;
                                    IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP7 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (YPort.yUFDzevfqhskOjQlN(iEntityPlayerSP7.getMoveForward(), 0.0f) != 0) break block53;
                                    IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP8 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (YPort.yUFDzevfqhskOjQlN(iEntityPlayerSP8.getMoveStrafing(), 0.0f) == 0) break block52;
                                }
                                this.level = 2;
                                this.moveSpeed = 1.38 * this.getBaseMoveSpeed() - 0.01;
                                {}
                                break block54;
                            }
                            if (this.level != 2) break block55;
                            this.level = 3;
                            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP == null) {
                                Intrinsics.throwNpe();
                            }
                            iEntityPlayerSP.setMotionY(0.3994f);
                            moveEvent.setY(0.3994f);
                            this.moveSpeed *= 2.149;
                            {}
                            break block54;
                        }
                        if (this.level != 3) break block56;
                        this.level = 4;
                        double d = 0.66 * (this.lastDist - this.getBaseMoveSpeed());
                        this.moveSpeed = this.lastDist - d;
                        {}
                        break block54;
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
                    IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP9 == null) {
                        Intrinsics.throwNpe();
                    }
                    IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP9.getEntityBoundingBox();
                    IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP10 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iWorldClient.getCollidingBoundingBoxes(iEntity, iAxisAlignedBB.offset(0.0, iEntityPlayerSP10.getMotionY(), 0.0)).size() > 0) break block57;
                    IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP11 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!iEntityPlayerSP11.isCollidedVertically()) break block58;
                }
                this.level = 1;
            }
            this.moveSpeed = this.lastDist - this.lastDist / 159.0;
        }
        this.moveSpeed = Math.max(this.moveSpeed, this.getBaseMoveSpeed());
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        float f = iEntityPlayerSP.getMovementInput().getMoveForward();
        IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP12 == null) {
            Intrinsics.throwNpe();
        }
        float f2 = iEntityPlayerSP12.getMovementInput().getMoveStrafe();
        IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP13 == null) {
            Intrinsics.throwNpe();
        }
        float f3 = iEntityPlayerSP13.getRotationYaw();
        if (YPort.yUFDzevfqhskOjQlN(f, 0.0f) == 0 && YPort.yUFDzevfqhskOjQlN(f2, 0.0f) == 0) {
            moveEvent.setX(0.0);
            moveEvent.setZ(0.0);
            {}
        } else if (YPort.yUFDzevfqhskOjQlN(f, 0.0f) != 0) {
            if (YPort.ZAIZbrXjnDmzYOrNBt(f2, 1.0f) >= 0) {
                int n;
                if (YPort.ZAIZbrXjnDmzYOrNBt(f, 0.0f) > 0) {
                    n = -45;
                    {}
                } else {
                    n = 45;
                }
                f3 += (float)n;
                f2 = 0.0f;
                {}
            } else if (YPort.yUFDzevfqhskOjQlN(f2, -1.0f) <= 0) {
                int n;
                if (YPort.ZAIZbrXjnDmzYOrNBt(f, 0.0f) > 0) {
                    n = 45;
                    {}
                } else {
                    n = -45;
                }
                f3 += (float)n;
                f2 = 0.0f;
            }
            if (YPort.ZAIZbrXjnDmzYOrNBt(f, 0.0f) > 0) {
                f = 1.0f;
                {}
            } else if (YPort.yUFDzevfqhskOjQlN(f, 0.0f) < 0) {
                f = -1.0f;
            }
        }
        double d = Math.cos(Math.toRadians((double)f3 + 90.0));
        double d2 = Math.sin(Math.toRadians((double)f3 + 90.0));
        moveEvent.setX((double)f * this.moveSpeed * d + (double)f2 * this.moveSpeed * d2);
        moveEvent.setZ((double)f * this.moveSpeed * d2 - (double)f2 * this.moveSpeed * d);
        IEntityPlayerSP iEntityPlayerSP14 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP14 == null) {
            Intrinsics.throwNpe();
        }
        iEntityPlayerSP14.setStepHeight(0.6f);
        if (YPort.yUFDzevfqhskOjQlN(f, 0.0f) == 0 && YPort.yUFDzevfqhskOjQlN(f2, 0.0f) == 0) {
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
            int n = iPotionEffect.getAmplifier();
            d *= 1.0 + 0.2 * (double)(n + 1);
        }
        return d;
    }

    public final IBlock getBlock(IAxisAlignedBB iAxisAlignedBB) {
        double d = iAxisAlignedBB.getMinX();
        boolean bl = false;
        int n = (int)Math.floor(d);
        d = iAxisAlignedBB.getMaxX();
        bl = false;
        int n2 = (int)Math.floor(d) + 1;
        while (n < n2) {
            double d2 = iAxisAlignedBB.getMinZ();
            boolean bl2 = false;
            int n3 = (int)Math.floor(d2);
            d2 = iAxisAlignedBB.getMaxZ();
            bl2 = false;
            int n4 = (int)Math.floor(d2) + 1;
            while (n3 < n4) {
                IBlock iBlock;
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                if ((iBlock = iWorldClient.getBlockState(new WBlockPos(n, (int)iAxisAlignedBB.getMinY(), n3)).getBlock()) != null) {
                    return iBlock;
                }
                ++n3;
                if (0 >= 0) continue;
                return null;
            }
            ++n;
            if ("   ".length() != 0) continue;
            return null;
        }
        return null;
    }

    public final IBlock getBlock(double d) {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        return this.getBlock(iEntityPlayerSP.getEntityBoundingBox().offset(0.0, d, 0.0));
    }

    public final double round(double d) {
        BigDecimal bigDecimal = new BigDecimal(d);
        BigDecimal bigDecimal2 = bigDecimal.setScale(3, RoundingMode.HALF_UP);
        Intrinsics.checkExpressionValueIsNotNull(bigDecimal2, "bd.setScale(3, RoundingMode.HALF_UP)");
        bigDecimal = bigDecimal2;
        return bigDecimal.doubleValue();
    }

    public YPort() {
        super("YPort");
    }

    private static int wgrPVgdqErgkvKroWc(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int AIHVgiGVawKzF(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int cHKRTMqKBsHprobf(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int ZAIZbrXjnDmzYOrNBt(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int yUFDzevfqhskOjQlN(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int ekyepzomSFBHp(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

