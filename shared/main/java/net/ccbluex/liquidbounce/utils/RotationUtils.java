/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.math.MathHelper
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.utils;

import java.util.Random;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.TickEvent;
import net.ccbluex.liquidbounce.features.module.modules.combat.FastBow;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RaycastUtils;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

public final class RotationUtils
extends MinecraftInstance
implements Listenable {
    public static final Random random = new Random();
    public static int keepLength;
    public static Rotation targetRotation;
    public static Rotation serverRotation;
    public static boolean keepCurrentRotation;
    public static double x;
    public static double y;
    public static double z;

    public static VecRotation faceBlock(WBlockPos wBlockPos) {
        if (wBlockPos == null) {
            return null;
        }
        VecRotation vecRotation = null;
        double d = 0.1;
        while (RotationUtils.jNvqHNbFmVhfMzrvO(d, 0.9) < 0) {
            double d2 = 0.1;
            while (RotationUtils.jNvqHNbFmVhfMzrvO(d2, 0.9) < 0) {
                double d3 = 0.1;
                while (RotationUtils.jNvqHNbFmVhfMzrvO(d3, 0.9) < 0) {
                    WVec3 wVec3 = new WVec3(mc.getThePlayer().getPosX(), mc.getThePlayer().getEntityBoundingBox().getMinY() + (double)mc.getThePlayer().getEyeHeight(), mc.getThePlayer().getPosZ());
                    WVec3 wVec32 = new WVec3(wBlockPos).addVector(d, d2, d3);
                    double d4 = wVec3.distanceTo(wVec32);
                    double d5 = wVec32.getXCoord() - wVec3.getXCoord();
                    double d6 = wVec32.getYCoord() - wVec3.getYCoord();
                    double d7 = wVec32.getZCoord() - wVec3.getZCoord();
                    double d8 = Math.sqrt(d5 * d5 + d7 * d7);
                    Rotation rotation = new Rotation(WMathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(d7, d5)) - 90.0f), WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(d6, d8)))));
                    WVec3 wVec33 = RotationUtils.getVectorForRotation(rotation);
                    WVec3 wVec34 = wVec3.addVector(wVec33.getXCoord() * d4, wVec33.getYCoord() * d4, wVec33.getZCoord() * d4);
                    IMovingObjectPosition iMovingObjectPosition = mc.getTheWorld().rayTraceBlocks(wVec3, wVec34, false, false, true);
                    if (iMovingObjectPosition != null && iMovingObjectPosition.getTypeOfHit() == IMovingObjectPosition.WMovingObjectType.BLOCK) {
                        VecRotation vecRotation2 = new VecRotation(wVec32, rotation);
                        if (vecRotation == null || RotationUtils.jNvqHNbFmVhfMzrvO(RotationUtils.getRotationDifference(vecRotation2.getRotation()), RotationUtils.getRotationDifference(vecRotation.getRotation())) < 0) {
                            vecRotation = vecRotation2;
                        }
                    }
                    d3 += 0.1;
                    if (-" ".length() < " ".length()) continue;
                    return null;
                }
                d2 += 0.1;
                if (-"  ".length() <= 0) continue;
                return null;
            }
            d += 0.1;
            if ("   ".length() == "   ".length()) continue;
            return null;
        }
        return vecRotation;
    }

    public static void faceBow(IEntity iEntity, boolean bl, boolean bl2, float f) {
        float f2;
        float f3;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        IEntityPlayerSP iEntityPlayerSP = mc.getThePlayer();
        double d7 = iEntity.getPosX();
        if (bl2) {
            d6 = (iEntity.getPosX() - iEntity.getPrevPosX()) * (double)f;
            {}
        } else {
            d6 = 0.0;
        }
        double d8 = d7 + d6;
        double d9 = iEntityPlayerSP.getPosX();
        if (bl2) {
            d5 = iEntityPlayerSP.getPosX() - iEntityPlayerSP.getPrevPosX();
            {}
        } else {
            d5 = 0.0;
        }
        double d10 = d8 - (d9 + d5);
        double d11 = iEntity.getEntityBoundingBox().getMinY();
        if (bl2) {
            d4 = (iEntity.getEntityBoundingBox().getMinY() - iEntity.getPrevPosY()) * (double)f;
            {}
        } else {
            d4 = 0.0;
        }
        double d12 = d11 + d4 + (double)iEntity.getEyeHeight() - 0.15;
        double d13 = iEntityPlayerSP.getEntityBoundingBox().getMinY();
        if (bl2) {
            d3 = iEntityPlayerSP.getPosY() - iEntityPlayerSP.getPrevPosY();
            {}
        } else {
            d3 = 0.0;
        }
        double d14 = d12 - (d13 + d3) - (double)iEntityPlayerSP.getEyeHeight();
        double d15 = iEntity.getPosZ();
        if (bl2) {
            d2 = (iEntity.getPosZ() - iEntity.getPrevPosZ()) * (double)f;
            {}
        } else {
            d2 = 0.0;
        }
        double d16 = d15 + d2;
        double d17 = iEntityPlayerSP.getPosZ();
        if (bl2) {
            d = iEntityPlayerSP.getPosZ() - iEntityPlayerSP.getPrevPosZ();
            {}
        } else {
            d = 0.0;
        }
        double d18 = d16 - (d17 + d);
        double d19 = Math.sqrt(d10 * d10 + d18 * d18);
        if (LiquidBounce.moduleManager.getModule(FastBow.class).getState()) {
            f3 = f2 = 1.0f;
            {}
        } else {
            f3 = f2 = (float)iEntityPlayerSP.getItemInUseDuration() / 20.0f;
        }
        if (RotationUtils.toeEsWmllygGcNy(f2 = (f2 * f2 + f2 * 2.0f) / 3.0f, 1.0f) > 0) {
            f2 = 1.0f;
        }
        Rotation rotation = new Rotation((float)(Math.atan2(d18, d10) * 180.0 / Math.PI) - 90.0f, (float)(-Math.toDegrees(Math.atan(((double)(f2 * f2) - Math.sqrt((double)(f2 * f2 * f2 * f2) - (double)0.006f * ((double)0.006f * (d19 * d19) + 2.0 * d14 * (double)(f2 * f2)))) / ((double)0.006f * d19)))));
        if (bl) {
            RotationUtils.setTargetRotation(rotation);
            {}
        } else {
            RotationUtils.limitAngleChange(new Rotation(iEntityPlayerSP.getRotationYaw(), iEntityPlayerSP.getRotationPitch()), rotation, 10 + new Random().nextInt(6)).toPlayer(mc.getThePlayer());
        }
    }

    public static Rotation toRotation(WVec3 wVec3, boolean bl) {
        WVec3 wVec32 = new WVec3(mc.getThePlayer().getPosX(), mc.getThePlayer().getEntityBoundingBox().getMinY() + (double)mc.getThePlayer().getEyeHeight(), mc.getThePlayer().getPosZ());
        if (bl) {
            wVec32.addVector(mc.getThePlayer().getMotionX(), mc.getThePlayer().getMotionY(), mc.getThePlayer().getMotionZ());
        }
        double d = wVec3.getXCoord() - wVec32.getXCoord();
        double d2 = wVec3.getYCoord() - wVec32.getYCoord();
        double d3 = wVec3.getZCoord() - wVec32.getZCoord();
        return new Rotation(WMathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(d3, d)) - 90.0f), WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(d2, Math.sqrt(d * d + d3 * d3))))));
    }

    public static Rotation getNCPRotations(WVec3 wVec3, boolean bl) {
        WVec3 wVec32 = new WVec3(RotationUtils.mc2.field_71439_g.field_70165_t, RotationUtils.mc2.field_71439_g.func_174813_aQ().field_72338_b + (double)RotationUtils.mc2.field_71439_g.func_70047_e(), RotationUtils.mc2.field_71439_g.field_70161_v);
        if (bl) {
            wVec32.addVector(RotationUtils.mc2.field_71439_g.field_70159_w, RotationUtils.mc2.field_71439_g.field_70181_x, RotationUtils.mc2.field_71439_g.field_70179_y);
        }
        double d = wVec3.getXCoord() - wVec32.getXCoord();
        double d2 = wVec3.getYCoord() - wVec32.getYCoord();
        double d3 = wVec3.getZCoord() - wVec32.getZCoord();
        double d4 = MathHelper.func_76133_a((double)(d * d + d3 * d3));
        return new Rotation((float)(Math.atan2(d3, d) * 180.0 / Math.PI) - 90.0f, (float)(-Math.atan2(d2, d4) * 180.0 / Math.PI));
    }

    public static VecRotation lockView(IAxisAlignedBB iAxisAlignedBB, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f) {
        if (bl) {
            WVec3 wVec3 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * (x * 0.3 + 1.0), iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * (y * 0.3 + 1.0), iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * (z * 0.3 + 1.0));
            return new VecRotation(wVec3, RotationUtils.toRotation(wVec3, bl3));
        }
        WVec3 wVec3 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * x * 0.8, iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * y * 0.8, iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * z * 0.8);
        Rotation rotation = RotationUtils.toRotation(wVec3, bl3);
        WVec3 wVec32 = mc.getThePlayer().getPositionEyes(1.0f);
        double d = 0.0;
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 0.0;
        double d6 = 0.0;
        double d7 = 0.0;
        double d8 = 0.0;
        double d9 = 0.0;
        VecRotation vecRotation = null;
        d = 0.45;
        d4 = 0.55;
        d7 = 0.0125;
        d2 = 0.65;
        d5 = 0.75;
        d8 = 0.0125;
        d3 = 0.45;
        d6 = 0.55;
        d9 = 0.0125;
        double d10 = d;
        while (RotationUtils.LqIpoPYLpDPTKwPOKDZ(d10, d4) < 0) {
            double d11 = d2;
            while (RotationUtils.LqIpoPYLpDPTKwPOKDZ(d11, d5) < 0) {
                double d12 = d3;
                while (RotationUtils.LqIpoPYLpDPTKwPOKDZ(d12, d6) < 0) {
                    block11: {
                        VecRotation vecRotation2;
                        block12: {
                            block13: {
                                Rotation rotation2;
                                WVec3 wVec33;
                                block10: {
                                    wVec33 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * d10, iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * d11, iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * d12);
                                    rotation2 = RotationUtils.toRotation(wVec33, bl3);
                                    double d13 = wVec32.distanceTo(wVec33);
                                    if (RotationUtils.ZirtaLQOyEuyaqLHMtq(d13, f) <= 0) break block10;
                                    {}
                                    break block11;
                                }
                                if (!bl4 && !RotationUtils.isVisible(wVec33)) break block11;
                                vecRotation2 = new VecRotation(wVec33, rotation2);
                                if (vecRotation == null) break block12;
                                if (!bl2) break block13;
                                if (RotationUtils.LqIpoPYLpDPTKwPOKDZ(RotationUtils.getRotationDifference(vecRotation2.getRotation(), rotation), RotationUtils.getRotationDifference(vecRotation.getRotation(), rotation)) >= 0) break block11;
                                {}
                                break block12;
                            }
                            if (RotationUtils.LqIpoPYLpDPTKwPOKDZ(RotationUtils.getRotationDifference(vecRotation2.getRotation()), RotationUtils.getRotationDifference(vecRotation.getRotation())) >= 0) break block11;
                        }
                        vecRotation = vecRotation2;
                    }
                    d12 += d9;
                    if (-4 <= 0) continue;
                    return null;
                }
                d11 += d8;
                if ("   ".length() != -" ".length()) continue;
                return null;
            }
            d10 += d7;
            if ("  ".length() == "  ".length()) continue;
            return null;
        }
        return vecRotation;
    }

    public static Rotation getNewRotations(WVec3 wVec3, boolean bl) {
        WVec3 wVec32 = new WVec3(RotationUtils.mc2.field_71439_g.field_70165_t, RotationUtils.mc2.field_71439_g.func_174813_aQ().field_72338_b + (double)RotationUtils.mc2.field_71439_g.func_70047_e(), RotationUtils.mc2.field_71439_g.field_70161_v);
        double d = wVec3.getXCoord() - wVec32.getXCoord();
        double d2 = wVec3.getYCoord() - wVec32.getYCoord();
        double d3 = wVec3.getZCoord() - wVec32.getZCoord();
        double d4 = MathHelper.func_76133_a((double)(d * d + d3 * d3));
        float f = (float)(Math.atan2(d3, d) * 180.0 / Math.PI) - 90.0f;
        float f2 = (float)(-Math.atan2(d2, d4) * 180.0 / Math.PI);
        return new Rotation(f, f2);
    }

    public static Rotation OtherRotation(IAxisAlignedBB iAxisAlignedBB, WVec3 wVec3, boolean bl, boolean bl2, float f) {
        double d;
        double d2;
        WVec3 wVec32 = new WVec3(mc.getThePlayer().getPosX(), mc.getThePlayer().getEntityBoundingBox().getMinY() + (double)mc.getThePlayer().getEyeHeight(), mc.getThePlayer().getPosZ());
        WVec3 wVec33 = mc.getThePlayer().getPositionEyes(1.0f);
        VecRotation vecRotation = null;
        double d3 = 0.15;
        while (RotationUtils.GaisCPfhwkeUCuFPoiic(d3, 0.85) < 0) {
            d2 = 0.15;
            while (RotationUtils.GaisCPfhwkeUCuFPoiic(d2, 1.0) < 0) {
                d = 0.15;
                while (RotationUtils.GaisCPfhwkeUCuFPoiic(d, 0.85) < 0) {
                    WVec3 wVec34 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * d3, iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * d2, iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * d);
                    Rotation rotation = RotationUtils.toRotation(wVec34, bl);
                    double d4 = wVec33.distanceTo(wVec34);
                    if (RotationUtils.qAVGFMnpUxUVg(d4, f) > 0) {
                        {}
                    } else if (bl2 || RotationUtils.isVisible(wVec34)) {
                        VecRotation vecRotation2 = new VecRotation(wVec34, rotation);
                        if (vecRotation == null) {
                            vecRotation = vecRotation2;
                        }
                    }
                    d += 0.1;
                    if ("  ".length() == "  ".length()) continue;
                    return null;
                }
                d2 += 0.1;
                if ("  ".length() != -" ".length()) continue;
                return null;
            }
            d3 += 0.1;
            if (-" ".length() <= " ".length()) continue;
            return null;
        }
        if (bl) {
            wVec32.addVector(mc.getThePlayer().getMotionX(), mc.getThePlayer().getMotionY(), mc.getThePlayer().getMotionZ());
        }
        d3 = wVec3.getXCoord() - wVec32.getXCoord();
        d2 = wVec3.getYCoord() - wVec32.getYCoord();
        d = wVec3.getZCoord() - wVec32.getZCoord();
        return new Rotation(WMathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(d, d3)) - 90.0f), WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(d2, Math.sqrt(d3 * d3 + d * d))))));
    }

    public static WVec3 getCenter(IAxisAlignedBB iAxisAlignedBB) {
        return new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * 0.5, iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * 0.5, iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * 0.5);
    }

    public static VecRotation searchCenter(IAxisAlignedBB iAxisAlignedBB, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f) {
        if (bl) {
            WVec3 wVec3 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * (x * 0.3 + 1.0), iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * (y * 0.3 + 1.0), iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * (z * 0.3 + 1.0));
            return new VecRotation(wVec3, RotationUtils.toRotation(wVec3, bl3));
        }
        WVec3 wVec3 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * x * 0.8, iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * y * 0.8, iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * z * 0.8);
        Rotation rotation = RotationUtils.toRotation(wVec3, bl3);
        WVec3 wVec32 = mc.getThePlayer().getPositionEyes(1.0f);
        VecRotation vecRotation = null;
        double d = 0.15;
        while (RotationUtils.UTdeuEUNILxIhGe(d, 0.85) < 0) {
            double d2 = 0.15;
            while (RotationUtils.UTdeuEUNILxIhGe(d2, 1.0) < 0) {
                double d3 = 0.15;
                while (RotationUtils.UTdeuEUNILxIhGe(d3, 0.85) < 0) {
                    block11: {
                        VecRotation vecRotation2;
                        block12: {
                            block13: {
                                Rotation rotation2;
                                WVec3 wVec33;
                                block10: {
                                    wVec33 = new WVec3(iAxisAlignedBB.getMinX() + (iAxisAlignedBB.getMaxX() - iAxisAlignedBB.getMinX()) * d, iAxisAlignedBB.getMinY() + (iAxisAlignedBB.getMaxY() - iAxisAlignedBB.getMinY()) * d2, iAxisAlignedBB.getMinZ() + (iAxisAlignedBB.getMaxZ() - iAxisAlignedBB.getMinZ()) * d3);
                                    rotation2 = RotationUtils.toRotation(wVec33, bl3);
                                    double d4 = wVec32.distanceTo(wVec33);
                                    if (RotationUtils.BnJJYTVbRVAEirS(d4, f) <= 0) break block10;
                                    {}
                                    break block11;
                                }
                                if (!bl4 && !RotationUtils.isVisible(wVec33)) break block11;
                                vecRotation2 = new VecRotation(wVec33, rotation2);
                                if (vecRotation == null) break block12;
                                if (!bl2) break block13;
                                if (RotationUtils.UTdeuEUNILxIhGe(RotationUtils.getRotationDifference(vecRotation2.getRotation(), rotation), RotationUtils.getRotationDifference(vecRotation.getRotation(), rotation)) >= 0) break block11;
                                {}
                                break block12;
                            }
                            if (RotationUtils.UTdeuEUNILxIhGe(RotationUtils.getRotationDifference(vecRotation2.getRotation()), RotationUtils.getRotationDifference(vecRotation.getRotation())) >= 0) break block11;
                        }
                        vecRotation = vecRotation2;
                    }
                    d3 += 0.1;
                    if ((0x21 & (0x21 ^ -" ".length())) == 0) continue;
                    return null;
                }
                d2 += 0.1;
                if (-4 <= 0) continue;
                return null;
            }
            d += 0.1;
            if (0 == 0) continue;
            return null;
        }
        return vecRotation;
    }

    public static double getRotationDifference(IEntity iEntity) {
        Rotation rotation = RotationUtils.toRotation(RotationUtils.getCenter(iEntity.getEntityBoundingBox()), true);
        return RotationUtils.getRotationDifference(rotation, new Rotation(mc.getThePlayer().getRotationYaw(), mc.getThePlayer().getRotationPitch()));
    }

    public static double getRotationDifference(Rotation rotation) {
        double d;
        if (serverRotation == null) {
            d = 0.0;
            {}
        } else {
            d = RotationUtils.getRotationDifference(rotation, serverRotation);
        }
        return d;
    }

    public static double getRotationDifference(Rotation rotation, Rotation rotation2) {
        return Math.hypot(RotationUtils.getAngleDifference(rotation.getYaw(), rotation2.getYaw()), rotation.getPitch() - rotation2.getPitch());
    }

    @NotNull
    public static Rotation limitAngleChange(Rotation rotation, Rotation rotation2, float f) {
        float f2;
        float f3;
        float f4 = RotationUtils.getAngleDifference(rotation2.getYaw(), rotation.getYaw());
        float f5 = RotationUtils.getAngleDifference(rotation2.getPitch(), rotation.getPitch());
        float f6 = rotation.getYaw();
        if (RotationUtils.xshumtiyJvAZkWFtn(f4, f) > 0) {
            f3 = f;
            {}
        } else {
            f3 = Math.max(f4, -f);
        }
        float f7 = f6 + f3;
        float f8 = rotation.getPitch();
        if (RotationUtils.xshumtiyJvAZkWFtn(f5, f) > 0) {
            f2 = f;
            {}
        } else {
            f2 = Math.max(f5, -f);
        }
        return new Rotation(f7, f8 + f2);
    }

    public static float getAngleDifference(float f, float f2) {
        return ((f - f2) % 360.0f + 540.0f) % 360.0f - 180.0f;
    }

    public static WVec3 getVectorForRotation(Rotation rotation) {
        float f = (float)Math.cos(-rotation.getYaw() * ((float)Math.PI / 180) - (float)Math.PI);
        float f2 = (float)Math.sin(-rotation.getYaw() * ((float)Math.PI / 180) - (float)Math.PI);
        float f3 = (float)(-Math.cos(-rotation.getPitch() * ((float)Math.PI / 180)));
        float f4 = (float)Math.sin(-rotation.getPitch() * ((float)Math.PI / 180));
        return new WVec3(f2 * f3, f4, f * f3);
    }

    public static boolean isFaced(IEntity iEntity, double d) {
        boolean bl;
        if (RaycastUtils.raycastEntity(d, iEntity2 -> {
            boolean bl$lambdaLocal;
            if (iEntity != null && iEntity.equals(iEntity2)) {
                bl$lambdaLocal = true;
                {}
            } else {
                bl$lambdaLocal = false;
            }
            return bl$lambdaLocal;
        }) != null) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public static boolean isVisible(WVec3 wVec3) {
        boolean bl;
        WVec3 wVec32 = new WVec3(mc.getThePlayer().getPosX(), mc.getThePlayer().getEntityBoundingBox().getMinY() + (double)mc.getThePlayer().getEyeHeight(), mc.getThePlayer().getPosZ());
        if (mc.getTheWorld().rayTraceBlocks(wVec32, wVec3) == null) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @EventTarget
    public void onTick(TickEvent tickEvent) {
        if (targetRotation != null && --keepLength <= 0) {
            RotationUtils.reset();
        }
        if (RotationUtils.IljDFkWEKHTNC(random.nextGaussian(), 0.8) > 0) {
            x = Math.random();
        }
        if (RotationUtils.IljDFkWEKHTNC(random.nextGaussian(), 0.8) > 0) {
            y = Math.random();
        }
        if (RotationUtils.IljDFkWEKHTNC(random.nextGaussian(), 0.8) > 0) {
            z = Math.random();
        }
    }

    public static void setTargetRotation(Rotation rotation, int n) {
        if (Double.isNaN(rotation.getYaw()) || Double.isNaN(rotation.getPitch()) || RotationUtils.YEPznDNSIFwRxh(rotation.getPitch(), 90.0f) > 0 || RotationUtils.upgLEPZgtZxvh(rotation.getPitch(), -90.0f) < 0) {
            return;
        }
        rotation.fixedSensitivity(mc.getGameSettings().getMouseSensitivity());
        targetRotation = rotation;
        keepLength = n;
    }

    public static void setTargetRotation(Rotation rotation) {
        RotationUtils.setTargetRotation(rotation, 0);
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (classProvider.isCPacketPlayer(iPacket)) {
            ICPacketPlayer iCPacketPlayer = iPacket.asCPacketPlayer();
            if (!(targetRotation == null || keepCurrentRotation || RotationUtils.WCzJAveQiuLayTaNHkOv(targetRotation.getYaw(), serverRotation.getYaw()) == 0 && RotationUtils.WCzJAveQiuLayTaNHkOv(targetRotation.getPitch(), serverRotation.getPitch()) == 0)) {
                iCPacketPlayer.setYaw(targetRotation.getYaw());
                iCPacketPlayer.setPitch(targetRotation.getPitch());
                iCPacketPlayer.setRotating(true);
            }
            if (iCPacketPlayer.isRotating()) {
                serverRotation = new Rotation(iCPacketPlayer.getYaw(), iCPacketPlayer.getPitch());
            }
        }
    }

    public static void reset() {
        keepLength = 0;
        targetRotation = null;
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        serverRotation = new Rotation(0.0f, 0.0f);
        keepCurrentRotation = false;
        x = random.nextDouble();
        y = random.nextDouble();
        z = random.nextDouble();
    }

    private static int jNvqHNbFmVhfMzrvO(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int toeEsWmllygGcNy(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int ZirtaLQOyEuyaqLHMtq(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int LqIpoPYLpDPTKwPOKDZ(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int qAVGFMnpUxUVg(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int GaisCPfhwkeUCuFPoiic(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int BnJJYTVbRVAEirS(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int UTdeuEUNILxIhGe(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int xshumtiyJvAZkWFtn(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int IljDFkWEKHTNC(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int YEPznDNSIFwRxh(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int upgLEPZgtZxvh(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int WCzJAveQiuLayTaNHkOv(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }
}

