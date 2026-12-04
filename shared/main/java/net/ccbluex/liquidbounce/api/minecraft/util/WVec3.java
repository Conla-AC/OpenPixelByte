/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.api.minecraft.util;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\tJ\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\bJ!\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0086\bJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0000J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001cJ\u0011\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00a8\u0006 "}, d2={"Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3;", "", "blockPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3i;", "(Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3i;)V", "xCoord", "", "yCoord", "zCoord", "(DDD)V", "getXCoord", "()D", "getYCoord", "getZCoord", "add", "vec", "addVector", "x", "y", "z", "distanceTo", "equals", "", "other", "hashCode", "", "rotatePitch", "pitch", "", "rotateYaw", "yaw", "squareDistanceTo", "LiquidBounce"})
public final class WVec3 {
    final private double xCoord;
    final private double yCoord;
    final private double zCoord;

    @NotNull
    public final WVec3 addVector(double d, double d2, double d3) {
        int n = 0;
        return new WVec3(this.getXCoord() + d, this.getYCoord() + d2, this.getZCoord() + d3);
    }

    public final double distanceTo(@NotNull WVec3 wVec3) {
        Intrinsics.checkParameterIsNotNull(wVec3, "vec");
        double d = wVec3.xCoord - this.xCoord;
        double d2 = wVec3.yCoord - this.yCoord;
        double d3 = wVec3.zCoord - this.zCoord;
        double d4 = d * d + d2 * d2 + d3 * d3;
        boolean bl = false;
        return Math.sqrt(d4);
    }

    public final double squareDistanceTo(@NotNull WVec3 wVec3) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wVec3, "vec");
        double d = wVec3.getXCoord() - this.getXCoord();
        double d2 = wVec3.getYCoord() - this.getYCoord();
        double d3 = wVec3.getZCoord() - this.getZCoord();
        return d * d + d2 * d2 + d3 * d3;
    }

    @NotNull
    public final WVec3 add(@NotNull WVec3 wVec3) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wVec3, "vec");
        WVec3 wVec32 = this;
        double d = wVec3.getXCoord();
        double d2 = wVec3.getYCoord();
        double d3 = wVec3.getZCoord();
        boolean bl = false;
        return new WVec3(wVec32.getXCoord() + d, wVec32.getYCoord() + d2, wVec32.getZCoord() + d3);
    }

    @NotNull
    public final WVec3 rotatePitch(float f) {
        boolean bl = false;
        float f2 = (float)Math.cos(f);
        boolean bl2 = false;
        float f3 = (float)Math.sin(f);
        double d = this.xCoord;
        double d2 = this.yCoord * (double)f2 + this.zCoord * (double)f3;
        double d3 = this.zCoord * (double)f2 - this.yCoord * (double)f3;
        return new WVec3(d, d2, d3);
    }

    @NotNull
    public final WVec3 rotateYaw(float f) {
        boolean bl = false;
        float f2 = (float)Math.cos(f);
        boolean bl2 = false;
        float f3 = (float)Math.sin(f);
        double d = this.xCoord * (double)f2 + this.zCoord * (double)f3;
        double d2 = this.yCoord;
        double d3 = this.zCoord * (double)f2 - this.xCoord * (double)f3;
        return new WVec3(d, d2, d3);
    }

    public boolean equals(@Nullable Object object) {
        Class<?> clazz;
        if (this == object) {
            return true;
        }
        Class<?> clazz2 = this.getClass();
        Object object2 = object;
        if (object2 != null) {
            clazz = object2.getClass();
            {}
        } else {
            clazz = null;
        }
        if (Intrinsics.areEqual(clazz2, clazz) ^ true) {
            return false;
        }
        Object object3 = object;
        if (object3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.util.WVec3");
        }
        WVec3 cfr_ignored_0 = (WVec3)object3;
        if (WVec3.tiKqnqJmgyFpVLV(this.xCoord, ((WVec3)object).xCoord) != 0) {
            return false;
        }
        if (WVec3.tiKqnqJmgyFpVLV(this.yCoord, ((WVec3)object).yCoord) != 0) {
            return false;
        }
        return WVec3.tiKqnqJmgyFpVLV(this.zCoord, ((WVec3)object).zCoord) == 0;
    }

    public int hashCode() {
        int n = Double.hashCode(this.xCoord);
        n = 31 * n + Double.hashCode(this.yCoord);
        n = 31 * n + Double.hashCode(this.zCoord);
        return n;
    }

    public final double getXCoord() {
        return this.xCoord;
    }

    public final double getYCoord() {
        return this.yCoord;
    }

    public final double getZCoord() {
        return this.zCoord;
    }

    public WVec3(double d, double d2, double d3) {
        this.xCoord = d;
        this.yCoord = d2;
        this.zCoord = d3;
    }

    public WVec3(@NotNull WVec3i wVec3i) {
        this(recoveryRequireBlockPos(wVec3i).getX(), wVec3i.getY(), wVec3i.getZ());
    }

    private static int tiKqnqJmgyFpVLV(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
    private static WVec3i recoveryRequireBlockPos(WVec3i position) {
        Intrinsics.checkParameterIsNotNull(position, "blockPos");
        return position;
    }
}

