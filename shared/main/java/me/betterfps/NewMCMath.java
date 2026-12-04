/*
 * Decompiled with CFR 0.152.
 */
package me.betterfps;

import me.betterfps.MiscUtils;

public class NewMCMath {
    public static final float[] SIN_TABLE = MiscUtils.INSTANCE.make(new float[65536], fArray -> {
        for (int i = 0; i < ((float[])fArray).length; ++i) {
            fArray[i] = (float)Math.sin((double)i * Math.PI * 2.0 / 65536.0);
            if ((0x34 & (0x34 ^ -" ".length())) == 0) continue;
            return;
        }
    });

    public float sin(float f) {
        return SIN_TABLE[(int)(f * 10430.378f) & 0xFFFF];
    }

    public float cos(float f) {
        return SIN_TABLE[(int)(f * 10430.378f + 16384.0f) & 0xFFFF];
    }
}

