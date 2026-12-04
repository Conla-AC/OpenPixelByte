/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

public class AnimationUtil {
    public static float easeOut(float f, float f2) {
        f = f / f2 - 1.0f;
        return f * f * f + 1.0f;
    }

    public static float moveTowards(float f, float f2, float f3, float f4) {
        float f5 = (f2 - f) * f3;
        if (AnimationUtil.OKFNbHkoahkBjhVcMJr(f5, 0.0f) > 0) {
            f5 = Math.max(f4, f5);
            f5 = Math.min(f2 - f, f5);
            {}
        } else if (AnimationUtil.gCyCbzZlAAtUfVSN(f5, 0.0f) < 0) {
            f5 = Math.min(-f4, f5);
            f5 = Math.max(f2 - f, f5);
        }
        return f + f5;
    }

    public static float calculateCompensation(float f, float f2, long l, int n) {
        float f3 = f2 - f;
        if (AnimationUtil.bCPenYHOooKPWYBhTLE(l, 1L) < 0) {
            l = 1L;
        }
        if (AnimationUtil.nSpKtpcuUiudtYtMQtQ(f3, n) > 0) {
            double d;
            double d2;
            if (AnimationUtil.SlowifucJp((long)n * l / 16L, 0.25) < 0) {
                d2 = 0.5;
                {}
            } else {
                d2 = (long)n * l / 16L;
            }
            if (AnimationUtil.OFJmrBBwlZtgu(f2 = (float)((double)f2 - (d = d2)), f) < 0) {
                f2 = f;
                {}
            }
        } else if (AnimationUtil.OFJmrBBwlZtgu(f3, -n) < 0) {
            double d;
            double d3;
            if (AnimationUtil.SlowifucJp((long)n * l / 16L, 0.25) < 0) {
                d3 = 0.5;
                {}
            } else {
                d3 = (long)n * l / 16L;
            }
            if (AnimationUtil.nSpKtpcuUiudtYtMQtQ(f2 = (float)((double)f2 + (d = d3)), f) > 0) {
                f2 = f;
                {}
            }
        } else {
            f2 = f;
        }
        return f2;
    }

    public static float animate(float f, float f2, double d) {
        float f3;
        boolean bl;
        boolean bl2;
        if (AnimationUtil.wQouSxQaYzeJqSW(f, f2) > 0) {
            bl2 = bl = true;
            {}
        } else {
            bl2 = bl = false;
        }
        if (AnimationUtil.IOdiDpKcYeyBVWXX(d, 0.0) < 0) {
            d = 0.0;
            {}
        } else if (AnimationUtil.hQooQFDyomwDuD(d, 1.0) > 0) {
            d = 1.0;
        }
        float f4 = Math.max(f, f2) - Math.min(f, f2);
        float f5 = (float)((double)f4 * d);
        if (bl) {
            f3 = f2 + f5;
            {}
        } else {
            f3 = f2 - f5;
        }
        f2 = f3;
        return f2;
    }

    public static double animate(double d, double d2, double d3) {
        double d4;
        double d5;
        double d6;
        boolean bl;
        boolean bl2;
        if (AnimationUtil.yDkqCybrvAHw(d, d2) > 0) {
            bl2 = bl = true;
            {}
        } else {
            bl2 = bl = false;
        }
        if (AnimationUtil.ASeXwEXAHKwCqfX(d3, 0.0) < 0) {
            d3 = 0.0;
            {}
        } else if (AnimationUtil.yDkqCybrvAHw(d3, 1.0) > 0) {
            d3 = 1.0;
        }
        if (AnimationUtil.ASeXwEXAHKwCqfX(d6 = (d5 = Math.max(d, d2) - Math.min(d, d2)) * d3, 0.1f) < 0) {
            d6 = 0.1f;
        }
        if (bl) {
            d4 = d2 + d6;
            {}
        } else {
            d4 = d2 - d6;
        }
        d2 = d4;
        return d2;
    }

    public static float mvoeUD(float f, float f2, float f3) {
        return AnimationUtil.moveUD(f, f2, 0.125f, f3);
    }

    public static float moveUD(float f, float f2, float f3, float f4) {
        float f5 = (f2 - f) * f3;
        if (AnimationUtil.WgOwMtYxzcrg(f5, 10.0f) > 0) {
            f5 = Math.max(f4, f5);
            f5 = Math.min(f2 - f, f5);
            {}
        } else if (AnimationUtil.PGBRcZbCKovbQucIp(f5, 10.0f) < 0) {
            f5 = Math.min(-f4, f5);
            f5 = Math.max(f2 - f, f5);
        }
        return f + f5;
    }

    private static int OKFNbHkoahkBjhVcMJr(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int gCyCbzZlAAtUfVSN(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int bCPenYHOooKPWYBhTLE(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int nSpKtpcuUiudtYtMQtQ(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int OFJmrBBwlZtgu(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int SlowifucJp(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int wQouSxQaYzeJqSW(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int hQooQFDyomwDuD(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int IOdiDpKcYeyBVWXX(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int yDkqCybrvAHw(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int ASeXwEXAHKwCqfX(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int WgOwMtYxzcrg(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int PGBRcZbCKovbQucIp(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

