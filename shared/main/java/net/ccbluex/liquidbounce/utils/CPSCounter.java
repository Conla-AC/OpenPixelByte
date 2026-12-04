/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils;

import net.ccbluex.liquidbounce.utils.RollingArrayLongBuffer;

public class CPSCounter {
    public static final int MAX_CPS = 50;
    public static final RollingArrayLongBuffer[] TIMESTAMP_BUFFERS = new RollingArrayLongBuffer[MouseButton.values().length];

    public static void registerClick(MouseButton mouseButton) {
        TIMESTAMP_BUFFERS[mouseButton.getIndex()].add(System.currentTimeMillis());
    }

    public static int getCPS(MouseButton mouseButton) {
        return TIMESTAMP_BUFFERS[mouseButton.getIndex()].getTimestampsSince(System.currentTimeMillis() - 1000L);
    }

    static {
        for (int i = 0; i < TIMESTAMP_BUFFERS.length; ++i) {
            CPSCounter.TIMESTAMP_BUFFERS[i] = new RollingArrayLongBuffer(50);
            if (null == null) continue;
            break;
        }
    }

    public static enum MouseButton {
        LEFT(0),
        MIDDLE(1),
        RIGHT(2);

        public int index;

        private MouseButton(int n2) {
            this.index = n2;
        }

        public int getIndex() {
            return this.index;
        }
    }
}

