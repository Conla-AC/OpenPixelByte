/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dJ\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t\u00a8\u0006 "}, d2={"Lnet/ccbluex/liquidbounce/utils/Rotation;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "yaw", "", "pitch", "(FF)V", "getPitch", "()F", "setPitch", "(F)V", "getYaw", "setYaw", "applyStrafeToPlayer", "", "event", "Lnet/ccbluex/liquidbounce/event/StrafeEvent;", "component1", "component2", "copy", "equals", "", "other", "", "fixedSensitivity", "sensitivity", "hashCode", "", "toPlayer", "player", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;", "toString", "", "LiquidBounce"})
public final class Rotation
extends MinecraftInstance {
    public float yaw;
    public float pitch;

    public final void toPlayer(@NotNull IEntityPlayer iEntityPlayer) {
        block3: {
            block2: {
                Intrinsics.checkParameterIsNotNull(iEntityPlayer, "player");
                float f = this.yaw;
                boolean bl = false;
                if (Float.isNaN(f)) break block2;
                f = this.pitch;
                bl = false;
                if (!Float.isNaN(f)) break block3;
            }
            return;
        }
        this.fixedSensitivity(MinecraftInstance.mc.getGameSettings().getMouseSensitivity());
        iEntityPlayer.setRotationYaw(this.yaw);
        iEntityPlayer.setRotationPitch(this.pitch);
    }

    public final void fixedSensitivity(float f) {
        float f2 = f * 0.6f + 0.2f;
        float f3 = f2 * f2 * f2 * 1.2f;
        Rotation rotation = RotationUtils.serverRotation;
        float f4 = this.yaw - rotation.yaw;
        f4 -= f4 % f3;
        this.yaw = rotation.yaw + f4;
        float f5 = this.pitch - rotation.pitch;
        f5 -= f5 % f3;
        this.pitch = rotation.pitch + f5;
    }

    public final void applyStrafeToPlayer(@NotNull StrafeEvent strafeEvent) {
        float f;
        Intrinsics.checkParameterIsNotNull(strafeEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        int n = (int)((WMathHelper.wrapAngleTo180_float(iEntityPlayerSP2.getRotationYaw() - this.yaw - 23.5f - 135.0f) + 180.0f) / 45.0f);
        float f2 = this.yaw;
        float f3 = strafeEvent.getStrafe();
        float f4 = strafeEvent.getForward();
        float f5 = strafeEvent.getFriction();
        float f6 = 0.0f;
        float f7 = 0.0f;
        switch (n) {
            case 0: {
                f6 = f4;
                f7 = f3;
                if ((0x5F & (0x5F ^ -" ".length())) <= " ".length()) break;
                return;
            }
            case 1: {
                f6 += f4;
                f7 -= f4;
                f6 += f3;
                f7 += f3;
                if ("   ".length() <= "   ".length()) break;
                return;
            }
            case 2: {
                f6 = f3;
                f7 = -f4;
                if (-" ".length() != "   ".length()) break;
                return;
            }
            case 3: {
                f6 -= f4;
                f7 -= f4;
                f6 += f3;
                f7 -= f3;
                if (-" ".length() != "  ".length()) break;
                return;
            }
            case 4: {
                f6 = -f4;
                f7 = -f3;
                if (5 != 0) break;
                return;
            }
            case 5: {
                f6 -= f4;
                f7 += f4;
                f6 -= f3;
                f7 -= f3;
                if (5 > 0) break;
                return;
            }
            case 6: {
                f6 = -f3;
                f7 = f4;
                if ("   ".length() != 0) break;
                return;
            }
            case 7: {
                f6 += f4;
                f7 += f4;
                f6 -= f3;
                f7 += f3;
                if (-" ".length() <= -" ".length()) break;
                return;
            }
        }
        if (Rotation.mGKaSlPsUPQWQw(f6, 1.0f) > 0 || Rotation.fpVBTATNgvnVyHUVqbc(f6, 0.9f) < 0 && Rotation.mGKaSlPsUPQWQw(f6, 0.3f) > 0 || Rotation.fpVBTATNgvnVyHUVqbc(f6, -1.0f) < 0 || Rotation.mGKaSlPsUPQWQw(f6, -0.9f) > 0 && Rotation.fpVBTATNgvnVyHUVqbc(f6, -0.3f) < 0) {
            f6 *= 0.5f;
        }
        if (Rotation.mGKaSlPsUPQWQw(f7, 1.0f) > 0 || Rotation.fpVBTATNgvnVyHUVqbc(f7, 0.9f) < 0 && Rotation.mGKaSlPsUPQWQw(f7, 0.3f) > 0 || Rotation.fpVBTATNgvnVyHUVqbc(f7, -1.0f) < 0 || Rotation.mGKaSlPsUPQWQw(f7, -0.9f) > 0 && Rotation.fpVBTATNgvnVyHUVqbc(f7, -0.3f) < 0) {
            f7 *= 0.5f;
        }
        if (Rotation.mGKaSlPsUPQWQw(f = f7 * f7 + f6 * f6, 1.0E-4f) >= 0) {
            boolean bl = false;
            if (Rotation.fpVBTATNgvnVyHUVqbc(f = (float)Math.sqrt(f), 1.0f) < 0) {
                f = 1.0f;
            }
            f = f5 / f;
            f7 *= f;
            f6 *= f;
            float f8 = (float)((double)f2 * Math.PI / 180.0);
            boolean bl2 = false;
            float f9 = (float)Math.sin(f8);
            float f10 = (float)((double)f2 * Math.PI / 180.0);
            boolean bl3 = false;
            f8 = (float)Math.cos(f10);
            IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
            iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() + ((double)(f7 * f8) - (double)f6 * (double)f9));
            IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
            iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() + ((double)(f6 * f8) + (double)f7 * (double)f9));
        }
    }

    public final float getYaw() {
        return this.yaw;
    }

    public final void setYaw(float f) {
        this.yaw = f;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final void setPitch(float f) {
        this.pitch = f;
    }

    public Rotation(float f, float f2) {
        this.yaw = f;
        this.pitch = f2;
    }

    public final float component1() {
        return this.yaw;
    }

    public final float component2() {
        return this.pitch;
    }

    @NotNull
    public final Rotation copy(float f, float f2) {
        return new Rotation(f, f2);
    }

    public static Rotation copy$default(Rotation rotation, float f, float f2, int n, Object object) {
        if ((n & 1) != 0) {
            f = rotation.yaw;
        }
        if ((n & 2) != 0) {
            f2 = rotation.pitch;
        }
        return rotation.copy(f, f2);
    }

    @NotNull
    public String toString() {
        return "Rotation(yaw=" + this.yaw + ", pitch=" + this.pitch + ")";
    }

    public int hashCode() {
        return Float.hashCode(this.yaw) * 31 + Float.hashCode(this.pitch);
    }

    public boolean equals(@Nullable Object object) {
        block3: {
            block2: {
                if (this == object) break block2;
                if (!(object instanceof Rotation)) break block3;
                Rotation rotation = (Rotation)object;
                if (Float.compare(this.yaw, rotation.yaw) != 0 || Float.compare(this.pitch, rotation.pitch) != 0) break block3;
            }
            return true;
        }
        return false;
    }

    private static int mGKaSlPsUPQWQw(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int fpVBTATNgvnVyHUVqbc(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

