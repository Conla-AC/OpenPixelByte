/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.timer;

public final class MSTimer {
    public long time = -1L;
    public long lastMS;

    public boolean hasTimePassed(long l) {
        boolean bl;
        if (MSTimer.OILWZeZOgHWFGAPScd(System.currentTimeMillis(), this.time + l) >= 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public long hasTimeLeft(long l) {
        return l + this.time - System.currentTimeMillis();
    }

    public void resetTwo() {
        this.lastMS = this.getCurrentMS();
    }

    public long getCurrentMS() {
        return System.nanoTime() / 1000000L;
    }

    public boolean hasReached(double d) {
        boolean bl;
        if (MSTimer.DzRaYITvlsoSjhSIUARn(this.getCurrentMS() - this.lastMS, d) >= 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public void reset() {
        this.time = System.currentTimeMillis();
    }

    private static int OILWZeZOgHWFGAPScd(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int DzRaYITvlsoSjhSIUARn(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

