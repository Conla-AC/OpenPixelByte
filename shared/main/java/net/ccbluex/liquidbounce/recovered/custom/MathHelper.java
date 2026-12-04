/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.util.Random;
import java.util.UUID;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class MathHelper {
    public static final float SQRT_2;
    public static final float[] SIN_TABLE;
    public static final int[] multiplyDeBruijnBitPosition;
    public static final double field_181163_d;
    public static final double[] field_181164_e;
    public static final double[] field_181165_f;

    public static float sin(float f) {
        return SIN_TABLE[(int)(f * 10430.378f) & 0xFFFF];
    }

    public static float cos(float f) {
        return SIN_TABLE[(int)(f * 10430.378f + 16384.0f) & 0xFFFF];
    }

    public static float sqrt_float(float f) {
        return (float)Math.sqrt(f);
    }

    public static float sqrt_double(double d) {
        return (float)Math.sqrt(d);
    }

    public static int floor_float(float f) {
        int n;
        int n2 = (int)f;
        if (MathHelper.nPTDhxaHkgUvyq(f, n2) < 0) {
            n = n2 - 1;
            {}
        } else {
            n = n2;
        }
        return n;
    }

    @SideOnly(value=Side.CLIENT)
    public static int truncateDoubleToInt(double d) {
        return (int)(d + 1024.0) - 1024;
    }

    public static int floor_double(double d) {
        int n;
        int n2 = (int)d;
        if (MathHelper.RXpEYOubXMrbmQ(d, n2) < 0) {
            n = n2 - 1;
            {}
        } else {
            n = n2;
        }
        return n;
    }

    public static long floor_double_long(double d) {
        long l;
        long l2 = (long)d;
        if (MathHelper.MOSyZyrDvlpOm(d, l2) < 0) {
            l = l2 - 1L;
            {}
        } else {
            l = l2;
        }
        return l;
    }

    @SideOnly(value=Side.CLIENT)
    public static int func_154353_e(double d) {
        double d2;
        if (MathHelper.OQRqsnZnmcfCXRjxsyCF(d, 0.0) >= 0) {
            d2 = d;
            {}
        } else {
            d2 = -d + 1.0;
        }
        return (int)d2;
    }

    public static float abs(float f) {
        float f2;
        if (MathHelper.MsEFZbrengDaT(f, 0.0f) >= 0) {
            f2 = f;
            {}
        } else {
            f2 = -f;
        }
        return f2;
    }

    public static int abs_int(int n) {
        int n2;
        if (n >= 0) {
            n2 = n;
            {}
        } else {
            n2 = -n;
        }
        return n2;
    }

    public static int ceiling_float_int(float f) {
        int n;
        int n2 = (int)f;
        if (MathHelper.AMKCyHiVTssio(f, n2) > 0) {
            n = n2 + 1;
            {}
        } else {
            n = n2;
        }
        return n;
    }

    public static int ceiling_double_int(double d) {
        int n;
        int n2 = (int)d;
        if (MathHelper.dLXCkLNvyteiZNuO(d, n2) > 0) {
            n = n2 + 1;
            {}
        } else {
            n = n2;
        }
        return n;
    }

    public static int clamp_int(int n, int n2, int n3) {
        int n4;
        if (n < n2) {
            return n2;
        }
        if (n > n3) {
            n4 = n3;
            {}
        } else {
            n4 = n;
        }
        return n4;
    }

    public static float clamp_float(float f, float f2, float f3) {
        float f4;
        if (MathHelper.axRvTIlANQyw(f, f2) < 0) {
            return f2;
        }
        if (MathHelper.eLspHUMeZEmfMyrZxQzC(f, f3) > 0) {
            f4 = f3;
            {}
        } else {
            f4 = f;
        }
        return f4;
    }

    public static double clamp_double(double d, double d2, double d3) {
        double d4;
        if (MathHelper.yonBOtIGJVihbxcHwRhf(d, d2) < 0) {
            return d2;
        }
        if (MathHelper.sddDUAzCLMXlWky(d, d3) > 0) {
            d4 = d3;
            {}
        } else {
            d4 = d;
        }
        return d4;
    }

    public static double denormalizeClamp(double d, double d2, double d3) {
        double d4;
        if (MathHelper.LvuxtXXUHpaGW(d3, 0.0) < 0) {
            return d;
        }
        if (MathHelper.WFXeQUFKkVDv(d3, 1.0) > 0) {
            d4 = d2;
            {}
        } else {
            d4 = d + (d2 - d) * d3;
        }
        return d4;
    }

    public static double abs_max(double d, double d2) {
        double d3;
        if (MathHelper.bJfWPkHyBRGnK(d, 0.0) < 0) {
            d = -d;
        }
        if (MathHelper.bJfWPkHyBRGnK(d2, 0.0) < 0) {
            d2 = -d2;
        }
        if (MathHelper.FDvJuCaCYJPh(d, d2) > 0) {
            d3 = d;
            {}
        } else {
            d3 = d2;
        }
        return d3;
    }

    @SideOnly(value=Side.CLIENT)
    public static int bucketInt(int n, int n2) {
        int n3;
        if (n < 0) {
            n3 = -((-n - 1) / n2) - 1;
            {}
        } else {
            n3 = n / n2;
        }
        return n3;
    }

    public static int getRandomIntegerInRange(Random random, int n, int n2) {
        int n3;
        if (n >= n2) {
            n3 = n;
            {}
        } else {
            n3 = random.nextInt(n2 - n + 1) + n;
        }
        return n3;
    }

    public static float randomFloatClamp(Random random, float f, float f2) {
        float f3;
        if (MathHelper.DuOytbMBmJISjZVg(f, f2) >= 0) {
            f3 = f;
            {}
        } else {
            f3 = random.nextFloat() * (f2 - f) + f;
        }
        return f3;
    }

    public static double getRandomDoubleInRange(Random random, double d, double d2) {
        double d3;
        if (MathHelper.eUumSqAovcH(d, d2) >= 0) {
            d3 = d;
            {}
        } else {
            d3 = random.nextDouble() * (d2 - d) + d;
        }
        return d3;
    }

    public static double average(long[] lArray) {
        long l = 0L;
        long[] lArray2 = lArray;
        int n = lArray.length;
        for (int i = 0; i < n; ++i) {
            long l2 = lArray2[i];
            l += l2;
            if ("   ".length() >= 0) continue;
            return 0.0;
        }
        return (double)l / (double)lArray.length;
    }

    @SideOnly(value=Side.CLIENT)
    public static boolean epsilonEquals(float f, float f2) {
        boolean bl;
        if (MathHelper.AhmcOAIUZgvtsfCBafI(MathHelper.abs(f2 - f), 1.0E-5f) < 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @SideOnly(value=Side.CLIENT)
    public static int normalizeAngle(int n, int n2) {
        return (n % n2 + n2) % n2;
    }

    public static float wrapAngleTo180_float(float f) {
        if (MathHelper.hDCiFmMWLIsDDrVBY(f %= 360.0f, 180.0f) >= 0) {
            f -= 360.0f;
        }
        if (MathHelper.ZyJjCyYfBUaIg(f, -180.0f) < 0) {
            f += 360.0f;
        }
        return f;
    }

    public static double wrapAngleTo180_double(double d) {
        if (MathHelper.GbfeqsVXCohPfhMu(d %= 360.0, 180.0) >= 0) {
            d -= 360.0;
        }
        if (MathHelper.vAFOZlMCNGvUDFaAHG(d, -180.0) < 0) {
            d += 360.0;
        }
        return d;
    }

    public static int parseIntWithDefault(String string, int n) {
        try {
            return Integer.parseInt(string);
        }
        catch (Throwable throwable) {
            return n;
        }
    }

    public static int parseIntWithDefaultAndMax(String string, int n, int n2) {
        return Math.max(n2, MathHelper.parseIntWithDefault(string, n));
    }

    public static double parseDoubleWithDefault(String string, double d) {
        try {
            return Double.parseDouble(string);
        }
        catch (Throwable throwable) {
            return d;
        }
    }

    public static double parseDoubleWithDefaultAndMax(String string, double d, double d2) {
        return Math.max(d2, MathHelper.parseDoubleWithDefault(string, d));
    }

    public static int roundUpToPowerOfTwo(int n) {
        int n2 = n - 1;
        n2 |= n2 >> 1;
        n2 |= n2 >> 2;
        n2 |= n2 >> 4;
        n2 |= n2 >> 8;
        n2 |= n2 >> 16;
        return n2 + 1;
    }

    public static boolean isPowerOfTwo(int n) {
        boolean bl;
        if (n != 0 && (n & n - 1) == 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public static int calculateLogBaseTwoDeBruijn(int n) {
        int n2;
        if (MathHelper.isPowerOfTwo(n)) {
            n2 = n;
            {}
        } else {
            n2 = MathHelper.roundUpToPowerOfTwo(n);
        }
        n = n2;
        return multiplyDeBruijnBitPosition[(int)((long)n * 125613361L >> 27) & 0x1F];
    }

    public static int calculateLogBaseTwo(int n) {
        int n2;
        int n3 = MathHelper.calculateLogBaseTwoDeBruijn(n);
        if (MathHelper.isPowerOfTwo(n)) {
            n2 = 0;
            {}
        } else {
            n2 = 1;
        }
        return n3 - n2;
    }

    public static int roundUp(int n, int n2) {
        int n3;
        int n4;
        if (n2 == 0) {
            return 0;
        }
        if (n == 0) {
            return n2;
        }
        if (n < 0) {
            n2 *= -1;
        }
        if ((n4 = n % n2) == 0) {
            n3 = n;
            {}
        } else {
            n3 = n + n2 - n4;
        }
        return n3;
    }

    @SideOnly(value=Side.CLIENT)
    public static int func_180183_b(float f, float f2, float f3) {
        return MathHelper.func_180181_b(MathHelper.floor_float(f * 255.0f), MathHelper.floor_float(f2 * 255.0f), MathHelper.floor_float(f3 * 255.0f));
    }

    @SideOnly(value=Side.CLIENT)
    public static int func_180181_b(int n, int n2, int n3) {
        int n4 = (n << 8) + n2;
        n4 = (n4 << 8) + n3;
        return n4;
    }

    @SideOnly(value=Side.CLIENT)
    public static int func_180188_d(int n, int n2) {
        int n3 = (n & 0xFF0000) >> 16;
        int n4 = (n2 & 0xFF0000) >> 16;
        int n5 = (n & 0xFF00) >> 8;
        int n6 = (n2 & 0xFF00) >> 8;
        int n7 = (n & 0xFF) >> 0;
        int n8 = (n2 & 0xFF) >> 0;
        int n9 = (int)((float)n3 * (float)n4 / 255.0f);
        int n10 = (int)((float)n5 * (float)n6 / 255.0f);
        int n11 = (int)((float)n7 * (float)n8 / 255.0f);
        return n & 0xFF000000 | n9 << 16 | n10 << 8 | n11;
    }

    @SideOnly(value=Side.CLIENT)
    public static double func_181162_h(double d) {
        return d - Math.floor(d);
    }

    public static UUID getRandomUuid(Random random) {
        long l = random.nextLong() & 0xFFFFFFFFFFFF0FFFL | 0x4000L;
        long l2 = random.nextLong() & 0x3FFFFFFFFFFFFFFFL | Long.MIN_VALUE;
        return new UUID(l, l2);
    }

    @SideOnly(value=Side.CLIENT)
    public static long getCoordinateRandom(int n, int n2, int n3) {
        long l = (long)(n * 3129871) ^ (long)n3 * 116129781L ^ (long)n2;
        l = l * l * 42317861L + l * 11L;
        return l;
    }

    public static double func_181160_c(double d, double d2, double d3) {
        return (d - d2) / (d3 - d2);
    }

    public static double atan2(double d, double d2) {
        double d3;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        double d4 = d2 * d2 + d * d;
        if (Double.isNaN(d4)) {
            return Double.NaN;
        }
        if (MathHelper.ZLUOMVbIxrAYTucyPlT(d, 0.0) < 0) {
            bl6 = true;
            {}
        } else {
            bl6 = false;
        }
        if (bl5 = bl6) {
            d = -d;
        }
        if (MathHelper.ZLUOMVbIxrAYTucyPlT(d2, 0.0) < 0) {
            bl4 = true;
            {}
        } else {
            bl4 = false;
        }
        if (bl3 = bl4) {
            d2 = -d2;
        }
        if (MathHelper.lJZfEEgyBFCBuXBUDh(d, d2) > 0) {
            bl2 = true;
            {}
        } else {
            bl2 = false;
        }
        if (bl = bl2) {
            d3 = d2;
            d2 = d;
            d = d3;
        }
        d3 = MathHelper.func_181161_i(d4);
        d2 *= d3;
        double d5 = field_181163_d + (d *= d3);
        int n = (int)Double.doubleToRawLongBits(d5);
        double d6 = field_181164_e[n];
        double d7 = field_181165_f[n];
        double d8 = d5 - field_181163_d;
        double d9 = d * d7 - d2 * d8;
        double d10 = (6.0 + d9 * d9) * d9 * 0.16666666666666666;
        double d11 = d6 + d10;
        if (bl) {
            d11 = 1.5707963267948966 - d11;
        }
        if (bl3) {
            d11 = Math.PI - d11;
        }
        if (bl5) {
            d11 = -d11;
        }
        return d11;
    }

    public static double func_181161_i(double d) {
        double d2 = 0.5 * d;
        long l = Double.doubleToRawLongBits(d);
        l = 6910469410427058090L - (l >> 1);
        d = Double.longBitsToDouble(l);
        d *= 1.5 - d2 * d * d;
        return d;
    }

    @SideOnly(value=Side.CLIENT)
    public static int hsvToRGB(float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        int n = (int)(f * 6.0f) % 6;
        float f7 = f * 6.0f - (float)n;
        float f8 = f3 * (1.0f - f2);
        float f9 = f3 * (1.0f - f7 * f2);
        float f10 = f3 * (1.0f - (1.0f - f7) * f2);
        switch (n) {
            case 0: {
                f6 = f3;
                f5 = f10;
                f4 = f8;
                if (null == null) break;
                return 0x3E & (0x3E ^ -" ".length());
            }
            case 1: {
                f6 = f9;
                f5 = f3;
                f4 = f8;
                if ("   ".length() != " ".length()) break;
                return 0x17 & (0x17 ^ -" ".length());
            }
            case 2: {
                f6 = f8;
                f5 = f3;
                f4 = f10;
                if (-"  ".length() < 0) break;
                return " ".length() & (" ".length() ^ -" ".length());
            }
            case 3: {
                f6 = f8;
                f5 = f9;
                f4 = f3;
                if ("   ".length() >= " ".length()) break;
                return 0;
            }
            case 4: {
                f6 = f10;
                f5 = f8;
                f4 = f3;
                if ((0x3C & (0x3C ^ -" ".length())) < "  ".length()) break;
                return 0x62 & (0x62 ^ -" ".length());
            }
            case 5: {
                f6 = f3;
                f5 = f8;
                f4 = f9;
                if (-"  ".length() <= 0) break;
                return 8 & (8 ^ -" ".length());
            }
            default: {
                throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + f + ", " + f2 + ", " + f3);
            }
        }
        int n2 = MathHelper.clamp_int((int)(f6 * 255.0f), 0, 255);
        int n3 = MathHelper.clamp_int((int)(f5 * 255.0f), 0, 255);
        int n4 = MathHelper.clamp_int((int)(f4 * 255.0f), 0, 255);
        return n2 << 16 | n3 << 8 | n4;
    }

    static {
        block2: {
            int n;
            SQRT_2 = MathHelper.sqrt_float(2.0f);
            SIN_TABLE = new float[65536];
            for (n = 0; n < 65536; ++n) {
                MathHelper.SIN_TABLE[n] = (float)Math.sin((double)n * Math.PI * 2.0 / 65536.0);
                if (0 == 0) continue;
                break block2;
            }
            multiplyDeBruijnBitPosition = new int[]{0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
            field_181163_d = Double.longBitsToDouble(4805340802404319232L);
            field_181164_e = new double[257];
            field_181165_f = new double[257];
            for (n = 0; n < 257; ++n) {
                double d = (double)n / 256.0;
                double d2 = Math.asin(d);
                MathHelper.field_181165_f[n] = Math.cos(d2);
                MathHelper.field_181164_e[n] = d2;
                if (null == null) continue;
                break;
            }
        }
    }

    private static int nPTDhxaHkgUvyq(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int RXpEYOubXMrbmQ(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int MOSyZyrDvlpOm(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int OQRqsnZnmcfCXRjxsyCF(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int MsEFZbrengDaT(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int AMKCyHiVTssio(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int dLXCkLNvyteiZNuO(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int eLspHUMeZEmfMyrZxQzC(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int axRvTIlANQyw(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int sddDUAzCLMXlWky(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int yonBOtIGJVihbxcHwRhf(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int WFXeQUFKkVDv(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int LvuxtXXUHpaGW(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int FDvJuCaCYJPh(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int bJfWPkHyBRGnK(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int DuOytbMBmJISjZVg(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int eUumSqAovcH(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int AhmcOAIUZgvtsfCBafI(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int hDCiFmMWLIsDDrVBY(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int ZyJjCyYfBUaIg(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int GbfeqsVXCohPfhMu(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int vAFOZlMCNGvUDFaAHG(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int lJZfEEgyBFCBuXBUDh(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int ZLUOMVbIxrAYTucyPlT(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

