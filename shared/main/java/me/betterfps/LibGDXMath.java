/*
 * Decompiled with CFR 0.152.
 */
package me.betterfps;

public class LibGDXMath {
    public static final float BF_PI = (float)Math.PI;
    public static final int BF_SIN_BITS;
    public static final int BF_SIN_MASK;
    public static final int BF_SIN_COUNT;
    public static final float BF_radFull = (float)Math.PI * 2;
    public static final float BF_degFull = 360.0f;
    public static final float BF_radToIndex = 2607.5945f;
    public static final float BF_degToIndex = 45.511112f;
    public static final float BF_degreesToRadians = (float)Math.PI / 180;
    public static final float[] BF_table;

    public float sin(float f) {
        return BF_table[(int)(f * 2607.5945f) & 0x3FFF];
    }

    public float cos(float f) {
        return BF_table[(int)((f + 1.5707964f) * 2607.5945f) & 0x3FFF];
    }

    static {
        block2: {
            int n;
            BF_SIN_MASK = 16383;
            BF_SIN_COUNT = 16384;
            BF_SIN_BITS = 14;
            BF_table = new float[16384];
            for (n = 0; n < 16384; ++n) {
                LibGDXMath.BF_table[n] = (float)Math.sin(((float)n + 0.5f) / 16384.0f * ((float)Math.PI * 2));
                if ((0x27 & (0x27 ^ -" ".length())) == 0) continue;
                break block2;
            }
            for (n = 0; n < 360; n += 90) {
                LibGDXMath.BF_table[(int)((float)n * 45.511112f) & 0x3FFF] = (float)Math.sin((float)n * ((float)Math.PI / 180));
                if (0 == 0) continue;
                break;
            }
        }
    }
}

