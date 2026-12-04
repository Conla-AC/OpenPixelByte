/*
 * Decompiled with CFR 0.152.
 */
package me.betterfps;

public class RivensHalfMath {
    public static final float BF_SIN_TO_COS;
    public static final int BF_SIN_BITS;
    public static final int BF_SIN_MASK;
    public static final int BF_SIN_MASK2;
    public static final int BF_SIN_COUNT;
    public static final int BF_SIN_COUNT2;
    public static final float BF_radFull;
    public static final float BF_radToIndex;
    public static final float[] BF_sinHalf;

    public float sin(float f) {
        int n;
        int n2 = (int)(f * BF_radToIndex) & BF_SIN_MASK;
        int n3 = n2 & BF_SIN_MASK2;
        if (n2 == n3) {
            n = 1;
            {}
        } else {
            n = -1;
        }
        int n4 = n;
        return BF_sinHalf[n3] * (float)n4;
    }

    public float cos(float f) {
        return this.sin(f + BF_SIN_TO_COS);
    }

    static {
        block5: {
            float[] fArray;
            BF_SIN_TO_COS = 1.5707964f;
            BF_SIN_BITS = 12;
            BF_SIN_MASK = ~(-1 << BF_SIN_BITS);
            BF_SIN_MASK2 = BF_SIN_MASK >> 1;
            BF_SIN_COUNT = BF_SIN_MASK + 1;
            BF_SIN_COUNT2 = BF_SIN_MASK2 + 1;
            BF_radFull = (float)Math.PI * 2;
            BF_radToIndex = (float)BF_SIN_COUNT / BF_radFull;
            BF_sinHalf = new float[BF_SIN_COUNT2];
            for (int i = 0; i < BF_SIN_COUNT2; ++i) {
                RivensHalfMath.BF_sinHalf[i] = (float)Math.sin(((double)i + (double)Math.min(1, i % (BF_SIN_COUNT / 4)) * 0.5) / (double)BF_SIN_COUNT * (double)BF_radFull);
                if ((0x31 & (0x31 ^ -" ".length())) == 0) continue;
                break block5;
            }
            for (float f : fArray = new float[]{1.5707964f, 1.5707964f + BF_SIN_TO_COS}) {
                int n;
                int n2 = (int)(f * BF_radToIndex) & BF_SIN_MASK;
                int n3 = n2 & BF_SIN_MASK2;
                if (n2 == n3) {
                    n = 1;
                    {}
                } else {
                    n = -1;
                }
                int n4 = n;
                RivensHalfMath.BF_sinHalf[n3] = (float)(Math.sin(f) / (double)n4);
                if ("   ".length() <= "   ".length()) continue;
                break;
            }
        }
    }
}

