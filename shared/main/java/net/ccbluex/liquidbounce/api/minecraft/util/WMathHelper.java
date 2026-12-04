/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.api.minecraft.util;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0087\bJ!\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\tH\u0087\bJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0007\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/liquidbounce/api/minecraft/util/WMathHelper;", "", "()V", "clamp_double", "", "num", "min", "max", "clamp_float", "", "floor_double", "", "value", "wrapAngleTo180_float", "angle", "LiquidBounce"})
public final class WMathHelper {
    public static final WMathHelper INSTANCE;

    @JvmStatic
    public static final float wrapAngleTo180_float(float f) {
        float f2 = f % 360.0f;
        if (WMathHelper.NjSdDIrUjqvQNZHkkj(f2, 180.0f) >= 0) {
            f2 -= 360.0f;
        }
        if (WMathHelper.WthtINwKaQsGac(f2, -180.0f) < 0) {
            f2 += 360.0f;
        }
        return f2;
    }

    @JvmStatic
    public static final float clamp_float(float f, float f2, float f3) {
        float f4;
        int n = 0;
        if (WMathHelper.RpflrjXnCZdjJIK(f, f2) < 0) {
            f4 = f2;
            {}
        } else if (WMathHelper.pklYrQdbQsDy(f, f3) > 0) {
            f4 = f3;
            {}
        } else {
            f4 = f;
        }
        return f4;
    }

    @JvmStatic
    public static final int floor_double(double d) {
        int n;
        int n2 = (int)d;
        if (WMathHelper.AVsPESXAlwg(d, n2) < 0) {
            n = n2 - 1;
            {}
        } else {
            n = n2;
        }
        return n;
    }

    @JvmStatic
    public static final double clamp_double(double d, double d2, double d3) {
        double d4;
        int n = 0;
        if (WMathHelper.hNtdAZqfJRKO(d, d2) < 0) {
            d4 = d2;
            {}
        } else if (WMathHelper.AmlpLHykPQkrORMtNDT(d, d3) > 0) {
            d4 = d3;
            {}
        } else {
            d4 = d;
        }
        return d4;
    }

    private WMathHelper() {
    }

    static {
        WMathHelper wMathHelper;
        INSTANCE = wMathHelper = new WMathHelper();
    }

    private static int NjSdDIrUjqvQNZHkkj(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int WthtINwKaQsGac(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int pklYrQdbQsDy(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int RpflrjXnCZdjJIK(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int AVsPESXAlwg(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int AmlpLHykPQkrORMtNDT(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int hNtdAZqfJRKO(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

