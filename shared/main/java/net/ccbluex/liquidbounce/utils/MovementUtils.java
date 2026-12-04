/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.utils;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0007J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\rJ\u0012\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0011H\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048FX\u0087\u0004\u00a2\u0006\f\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\f\u001a\u00020\r8FX\u0087\u0004\u00a2\u0006\f\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\f\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/liquidbounce/utils/MovementUtils;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "bps", "", "getBps", "()D", "setBps", "(D)V", "direction", "direction$annotations", "getDirection", "isMoving", "", "isMoving$annotations", "()Z", "movingYaw", "", "getMovingYaw", "()F", "speed", "getSpeed", "forward", "", "length", "getBlockSpeed", "entityIn", "Lnet/minecraft/entity/EntityLivingBase;", "hasMotion", "strafe", "LiquidBounce"})
public final class MovementUtils
extends MinecraftInstance {
    public static double bps;
    public static final MovementUtils INSTANCE;

    public final double getBps() {
        return bps;
    }

    public final void setBps(double d) {
        bps = d;
    }

    public final float getSpeed() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        double d = iEntityPlayerSP.getMotionX();
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        double d2 = d * iEntityPlayerSP2.getMotionX();
        IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
        }
        double d3 = iEntityPlayerSP3.getMotionZ();
        IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP4 == null) {
            Intrinsics.throwNpe();
        }
        double d4 = d2 + d3 * iEntityPlayerSP4.getMotionZ();
        boolean bl = false;
        return (float)Math.sqrt(d4);
    }

    @JvmStatic
    public static void isMoving$annotations() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean isMoving() {
        if (MinecraftInstance.mc.getThePlayer() == null) return false;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (MovementUtils.hVPFtOpCZOMi(iEntityPlayerSP.getMovementInput().getMoveForward(), 0.0f) == 0) {
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            if (MovementUtils.hVPFtOpCZOMi(iEntityPlayerSP2.getMovementInput().getMoveStrafe(), 0.0f) == 0) return false;
        }
        boolean bl = true;
        if ("  ".length() == "  ".length()) return bl;
        return (0x44 & (0x44 ^ -" ".length())) != 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean hasMotion() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (MovementUtils.UZCWLMHsjl(iEntityPlayerSP.getMotionX(), 0.0) == 0) return false;
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        if (MovementUtils.UZCWLMHsjl(iEntityPlayerSP2.getMotionZ(), 0.0) == 0) return false;
        IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
        }
        if (MovementUtils.UZCWLMHsjl(iEntityPlayerSP3.getMotionY(), 0.0) == 0) return false;
        return true;
    }

    @JvmStatic
    @JvmOverloads
    public static final void strafe(float f) {
        IEntityPlayerSP iEntityPlayerSP;
        if (!MovementUtils.isMoving()) {
            return;
        }
        double d = MovementUtils.getDirection();
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP = iEntityPlayerSP2;
        boolean bl = false;
        double d2 = Math.sin(d);
        iEntityPlayerSP3.setMotionX(-d2 * (double)f);
        iEntityPlayerSP3 = iEntityPlayerSP;
        bl = false;
        d2 = Math.cos(d);
        iEntityPlayerSP3.setMotionZ(d2 * (double)f);
    }

    public static void strafe$default(float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = INSTANCE.getSpeed();
        }
        MovementUtils.strafe(f);
    }

    @JvmStatic
    @JvmOverloads
    public static final void strafe() {
        MovementUtils.strafe$default(0.0f, 1, null);
    }

    public final float getMovingYaw() {
        return (float)(MovementUtils.getDirection() * 180.0 / Math.PI);
    }

    public final double getBlockSpeed(@NotNull EntityLivingBase entityLivingBase) {
        Intrinsics.checkParameterIsNotNull(entityLivingBase, "entityIn");
        return BigDecimal.valueOf(Math.sqrt(Math.pow(entityLivingBase.field_70165_t - entityLivingBase.field_70169_q, 2.0) + Math.pow(entityLivingBase.field_70161_v - entityLivingBase.field_70166_s, 2.0)) * 20.0).setScale(1, 4).doubleValue();
    }

    @JvmStatic
    public static final void forward(double d) {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        double d2 = Math.toRadians(iEntityPlayerSP2.getRotationYaw());
        double d3 = iEntityPlayerSP2.getPosX();
        IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
        boolean bl = false;
        double d4 = Math.sin(d2);
        double d5 = d3 + -d4 * d;
        double d6 = iEntityPlayerSP2.getPosZ();
        d4 = iEntityPlayerSP2.getPosY();
        d3 = d5;
        bl = false;
        double d7 = Math.cos(d2);
        iEntityPlayerSP3.setPosition(d3, d4, d6 + d7 * d);
    }

    @JvmStatic
    public static void direction$annotations() {
    }

    public static final double getDirection() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        float f = iEntityPlayerSP2.getRotationYaw();
        if (MovementUtils.jwrUSXNnhPtLuZVxL(iEntityPlayerSP2.getMoveForward(), 0.0f) < 0) {
            f += 180.0f;
        }
        float f2 = 1.0f;
        if (MovementUtils.jwrUSXNnhPtLuZVxL(iEntityPlayerSP2.getMoveForward(), 0.0f) < 0) {
            f2 = -0.5f;
            {}
        } else if (MovementUtils.LyqOtmkKudWNDQFaBjH(iEntityPlayerSP2.getMoveForward(), 0.0f) > 0) {
            f2 = 0.5f;
        }
        if (MovementUtils.LyqOtmkKudWNDQFaBjH(iEntityPlayerSP2.getMoveStrafing(), 0.0f) > 0) {
            f -= 90.0f * f2;
        }
        if (MovementUtils.jwrUSXNnhPtLuZVxL(iEntityPlayerSP2.getMoveStrafing(), 0.0f) < 0) {
            f += 90.0f * f2;
        }
        return Math.toRadians(f);
    }

    static {
        MovementUtils movementUtils;
        INSTANCE = movementUtils = new MovementUtils();
    }

    private static int hVPFtOpCZOMi(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int UZCWLMHsjl(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int LyqOtmkKudWNDQFaBjH(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int jwrUSXNnhPtLuZVxL(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

