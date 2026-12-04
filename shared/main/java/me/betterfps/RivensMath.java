/*
 * Decompiled with CFR 0.152.
 */
package me.betterfps;

public class RivensMath {
    public static final int BF_SIN_BITS;
    public static final int BF_SIN_MASK;
    public static final int BF_SIN_COUNT;
    public static final float BF_radFull;
    public static final float BF_radToIndex;
    public static final float BF_degFull;
    public static final float BF_degToIndex;
    public static final float[] BF_sin;
    public static final float[] BF_cos;

    public float sin(float f) {
        return BF_sin[(int)(f * BF_radToIndex) & BF_SIN_MASK];
    }

    public float cos(float f) {
        return BF_cos[(int)(f * BF_radToIndex) & BF_SIN_MASK];
    }

    static {
        block2: {
            int n;
            BF_SIN_BITS = 12;
            BF_SIN_MASK = ~(-1 << BF_SIN_BITS);
            BF_SIN_COUNT = BF_SIN_MASK + 1;
            BF_radFull = (float)Math.PI * 2;
            BF_degFull = 360.0f;
            BF_radToIndex = (float)BF_SIN_COUNT / BF_radFull;
            BF_degToIndex = (float)BF_SIN_COUNT / BF_degFull;
            BF_sin = new float[BF_SIN_COUNT];
            BF_cos = new float[BF_SIN_COUNT];
            for (n = 0; n < BF_SIN_COUNT; ++n) {
                RivensMath.BF_sin[n] = (float)Math.sin(((float)n + 0.5f) / (float)BF_SIN_COUNT * BF_radFull);
                RivensMath.BF_cos[n] = (float)Math.cos(((float)n + 0.5f) / (float)BF_SIN_COUNT * BF_radFull);
                if (" ".length() > 0) continue;
                break block2;
            }
            for (n = 0; n < 360; n += 90) {
                RivensMath.BF_sin[(int)((float)n * RivensMath.BF_degToIndex) & RivensMath.BF_SIN_MASK] = (float)Math.sin((double)n * Math.PI / 180.0);
                RivensMath.BF_cos[(int)((float)n * RivensMath.BF_degToIndex) & RivensMath.BF_SIN_MASK] = (float)Math.cos((double)n * Math.PI / 180.0);
                if (4 >= 0) continue;
                break;
            }
        }
    }
}

