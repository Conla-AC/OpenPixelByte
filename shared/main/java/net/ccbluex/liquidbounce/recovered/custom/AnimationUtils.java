/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

public final class AnimationUtils {
    public static double animate(double d, double d2, double d3) {
        double d4;
        double d5;
        boolean bl;
        boolean bl2;
        if (AnimationUtils.IxJcMkfjFelGyVMDt(d2, d) == 0) {
            return d2;
        }
        if (AnimationUtils.IxJcMkfjFelGyVMDt(d, d2) > 0) {
            bl2 = bl = true;
            {}
        } else {
            bl2 = bl = false;
        }
        if (AnimationUtils.oPsExMjfDiiSY(d3, 0.0) < 0) {
            d3 = 0.0;
            {}
        } else if (AnimationUtils.IxJcMkfjFelGyVMDt(d3, 1.0) > 0) {
            d3 = 1.0;
        }
        if (AnimationUtils.oPsExMjfDiiSY(d5 = (d4 = Math.max(d, d2) - Math.min(d, d2)) * d3, 0.1) < 0) {
            d5 = 0.1;
        }
        if (bl) {
            if (AnimationUtils.IxJcMkfjFelGyVMDt(d2 += d5, d) >= 0) {
                d2 = d;
                {}
            }
        } else if (AnimationUtils.oPsExMjfDiiSY(d, d2) < 0 && AnimationUtils.oPsExMjfDiiSY(d2 -= d5, d) <= 0) {
            d2 = d;
        }
        return d2;
    }

    public static float animate(float f, float f2, float f3) {
        double d;
        double d2;
        boolean bl;
        boolean bl2;
        if (AnimationUtils.IXjiFxUpzYxxqoMix(f2, f) == 0) {
            return f2;
        }
        if (AnimationUtils.IXjiFxUpzYxxqoMix(f, f2) > 0) {
            bl2 = bl = true;
            {}
        } else {
            bl2 = bl = false;
        }
        if (AnimationUtils.fIoGqpLOmEVasXJXLrM(f3, 0.0f) < 0) {
            f3 = 0.0f;
            {}
        } else if (AnimationUtils.IXjiFxUpzYxxqoMix(f3, 1.0f) > 0) {
            f3 = 1.0f;
        }
        if (AnimationUtils.kiLqZJVRFLTycNF(d2 = (d = Math.max((double)f, (double)f2) - Math.min((double)f, (double)f2)) * (double)f3, 0.1) < 0) {
            d2 = 0.1;
        }
        if (bl) {
            if (AnimationUtils.IXjiFxUpzYxxqoMix(f2 += (float)d2, f) >= 0) {
                f2 = f;
                {}
            }
        } else if (AnimationUtils.fIoGqpLOmEVasXJXLrM(f, f2) < 0 && AnimationUtils.fIoGqpLOmEVasXJXLrM(f2 -= (float)d2, f) <= 0) {
            f2 = f;
        }
        return f2;
    }

    public static double changer(double d, double d2, double d3, double d4) {
        if (AnimationUtils.TVLipsJHAIl(d += d2, d4) > 0) {
            d = d4;
        }
        if (AnimationUtils.CMNIBRqwkriR(d, d3) < 0) {
            d = d3;
        }
        return d;
    }

    public static float changer(float f, float f2, float f3, float f4) {
        if (AnimationUtils.CtzSBajqVrLOGrhiW(f += f2, f4) > 0) {
            f = f4;
        }
        if (AnimationUtils.yignvUgNqVQjI(f, f3) < 0) {
            f = f3;
        }
        return f;
    }

    private static int IxJcMkfjFelGyVMDt(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int oPsExMjfDiiSY(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int IXjiFxUpzYxxqoMix(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int fIoGqpLOmEVasXJXLrM(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int kiLqZJVRFLTycNF(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int TVLipsJHAIl(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int CMNIBRqwkriR(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int CtzSBajqVrLOGrhiW(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int yignvUgNqVQjI(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

