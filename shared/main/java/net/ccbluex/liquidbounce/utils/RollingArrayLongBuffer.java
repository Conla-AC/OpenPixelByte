/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils;

public class RollingArrayLongBuffer {
    public final long[] contents;
    public int currentIndex = 0;

    public RollingArrayLongBuffer(int n) {
        this.contents = new long[n];
    }

    public long[] getContents() {
        return this.contents;
    }

    public void add(long l) {
        this.currentIndex = (this.currentIndex + 1) % this.contents.length;
        this.contents[this.currentIndex] = l;
    }

    public int getTimestampsSince(long l) {
        for (int i = 0; i < this.contents.length; ++i) {
            int n;
            if (this.currentIndex < i) {
                n = this.contents.length - i + this.currentIndex;
                {}
            } else {
                n = this.currentIndex - i;
            }
            if (RollingArrayLongBuffer.beJHrMoheUzjJSMnhKSj(this.contents[n], l) >= 0) continue;
            return i;
        }
        return this.contents.length;
    }

    private static int beJHrMoheUzjJSMnhKSj(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }
}

