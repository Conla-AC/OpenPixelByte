/*
 * Decompiled with CFR 0.152.
 */
package me.betterfps;

public class TaylorMath {
    public static final float BF_SIN_TO_COS = 1.5707964f;
    public static final double TAU = Math.PI * 2;

    public float sin(float f) {
        long l = (long)((double)f / (Math.PI * 2));
        double d = (double)f - (double)l * (Math.PI * 2);
        double d2 = d * d;
        double d3 = d2 * d;
        double d4 = d2 * d3;
        double d5 = d2 * d4;
        double d6 = d2 * d5;
        double d7 = d2 * d6;
        double d8 = d2 * d7;
        double d9 = d2 * d8;
        double d10 = d2 * d9;
        d -= d3 * 0.16666666666666666;
        d += d4 * 0.008333333333333333;
        d -= d5 * 1.984126984126984E-4;
        d += d6 * 2.7557319223985893E-6;
        d -= d7 * 2.505210838544172E-8;
        d += d8 * 1.6059043836821613E-10;
        d -= d9 * 7.647163731819816E-13;
        return (float)(d += d10 * 2.8114572543455206E-15);
    }

    public float cos(float f) {
        return this.sin(f + 1.5707964f);
    }
}

