/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.render;

import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;

public class AnimationUtils {
    public static double delta;

    public static float easeOut(float f, float f2) {
        f = f / f2 - 1.0f;
        return f * f * f + 1.0f;
    }

    public static float easeOutElastic(float f) {
        float f2;
        double d = 2.0943951023931953;
        if (AnimationUtils.pzdGevwPWmledHKIQl(f, 0.0f) == 0) {
            f2 = 0.0f;
            {}
        } else {
            double d2;
            if (AnimationUtils.pzdGevwPWmledHKIQl(f, 1.0f) == 0) {
                d2 = 1.0;
                {}
            } else {
                d2 = Math.pow(2.0, -10.0f * f) * Math.sin(((double)(f * 10.0f) - 0.75) * d) + 1.0;
            }
            f2 = (float)d2;
        }
        return f2;
    }

    public static float lstransition(float f, float f2, double d) {
        double d2 = Math.abs(f2 - f);
        float f3 = (float)Math.abs((double)(f2 - (f2 - Math.abs(f2 - f))) / (100.0 - d * 10.0));
        float f4 = f;
        if (AnimationUtils.erxfcfCpykDphgvdcH(d2, 0.0) > 0) {
            if (AnimationUtils.udlhWBfeoGnLZoyPnjh(f, f2) < 0) {
                f4 += f3 * (float)RenderUtils.deltaTime;
                {}
            } else if (AnimationUtils.WShpyRZNifThT(f, f2) > 0) {
                f4 -= f3 * (float)RenderUtils.deltaTime;
                {}
            }
        } else {
            f4 = f2;
        }
        if (AnimationUtils.DFeXfqEtzSfeF(Math.abs(f2 - f4), 0.01) < 0 && AnimationUtils.WShpyRZNifThT(f4, f2) != 0) {
            f4 = f2;
        }
        return f4;
    }

    public static double animate(double d, double d2, double d3) {
        double d4;
        double d5;
        double d6;
        boolean bl;
        if (AnimationUtils.RbIyucEOrPujtky(d, d2) > 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        boolean bl2 = bl;
        boolean bl3 = bl;
        if (AnimationUtils.oTHJqdxrBhcazg(d3, 0.0) < 0) {
            d3 = 0.0;
            {}
        } else if (AnimationUtils.RbIyucEOrPujtky(d3, 1.0) > 0) {
            d3 = 1.0;
        }
        if (AnimationUtils.oTHJqdxrBhcazg(d6 = (d5 = Math.max(d, d2) - Math.min(d, d2)) * d3, 0.1) < 0) {
            d6 = 0.1;
        }
        if (bl2) {
            d4 = d2 = d2 + d6;
            {}
        } else {
            d4 = d2 = d2 - d6;
        }
        d2 = d4;
        return d2;
    }

    private static int pzdGevwPWmledHKIQl(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int WShpyRZNifThT(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int udlhWBfeoGnLZoyPnjh(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int erxfcfCpykDphgvdcH(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int DFeXfqEtzSfeF(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int RbIyucEOrPujtky(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int oTHJqdxrBhcazg(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

