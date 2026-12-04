/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.timer;

public final class TickTimer {
    public int tick;

    public void update() {
        ++this.tick;
    }

    public void reset() {
        this.tick = 0;
    }

    public boolean hasTimePassed(int n) {
        boolean bl;
        if (this.tick >= n) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }
}

