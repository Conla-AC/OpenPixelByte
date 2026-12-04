/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.timer;

import net.ccbluex.liquidbounce.utils.misc.RandomUtils;

public final class TimeUtils {
    public long lastMS;

    public static long randomDelay(int n, int n2) {
        return RandomUtils.nextInt(n, n2);
    }

    public static long randomClickDelay(int n, int n2) {
        return (long)(Math.random() * (double)(1000 / n - 1000 / n2 + 1) + (double)(1000 / n2));
    }

    public long getCurrentMS() {
        return System.nanoTime() / 1000000L;
    }

    public boolean hasReached(double d) {
        return TimeUtils.NzLIzkZWcAOYgmYD(this.getCurrentMS() - this.lastMS, d) >= 0;
    }

    public boolean hasreached(long l) {
        return TimeUtils.fBbIAajWYTTjjQ(this.getCurrentMS() - this.lastMS, l) >= 0;
    }

    public void reset() {
        this.lastMS = this.getCurrentMS();
    }

    public boolean delay(float f) {
        return TimeUtils.ukcfboYHruCvbywMP(this.getTime() - this.lastMS, f) >= 0;
    }

    public static long getTime() {
        return System.nanoTime() / 1000000L;
    }

    public boolean sleep(long l) {
        if (TimeUtils.QpdJEbYlYfbViyDkbd(this.getTime(), l) >= 0) {
            this.reset();
            return true;
        }
        return false;
    }

    public boolean sleep(double d) {
        if (TimeUtils.yYeETeTBrtR(this.getTime(), d) >= 0) {
            this.reset();
            return true;
        }
        return false;
    }

    private static int NzLIzkZWcAOYgmYD(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int fBbIAajWYTTjjQ(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int ukcfboYHruCvbywMP(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int QpdJEbYlYfbViyDkbd(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int yYeETeTBrtR(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

