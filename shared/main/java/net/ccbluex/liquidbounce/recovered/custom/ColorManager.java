/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;

public class ColorManager {
    public static int getRainbow(int n, int n2) {
        float f = (System.currentTimeMillis() + (long)n2) % (long)n;
        return Color.getHSBColor(f /= (float)n, 0.8f, 1.0f).getRGB();
    }

    public static int rainbow(int n) {
        double d = Math.ceil((double)(System.currentTimeMillis() + (long)n) / 20.0);
        return Color.getHSBColor((float)((d %= 360.0) / 360.0), 0.8f, 0.7f).brighter().getRGB();
    }

    public static Color getChromaRainbow(double d, double d2) {
        float f = 2000.0f;
        return new Color(Color.HSBtoRGB((float)(((double)System.currentTimeMillis() - d * 10.0 * 1.0 - d2 * 10.0 * 1.0) % (double)f) / f, 0.8f, 0.8f));
    }

    public static int getRainbow2(int n, int n2) {
        float f = (System.currentTimeMillis() + (long)n2) % (long)n;
        return Color.getHSBColor(f /= (float)n, 0.8f, 0.8f).getRGB();
    }

    public static int fluxRainbow(int n, long l, float f) {
        double d = Math.ceil((double)((System.currentTimeMillis() + l) / 8L) + (double)n / 20.0);
        return Color.getHSBColor((float)((d %= 360.0) / 360.0), f, 1.0f).getRGB();
    }

    public static int as() {
        int[] nArray = new int[]{0};
        int[] nArray2 = nArray;
        nArray2[0] = nArray2[0] + 1;
        return ColorManager.getRainbow3(nArray[0] * 20);
    }

    public static int getRainbow3(int n) {
        float f;
        double d = 0.0;
        double d2 = Math.ceil((System.currentTimeMillis() + (long)(n * 2)) / 5L);
        if (ColorManager.NCWJnpAywoWKu((float)(d / 360.0), 0.5) < 0) {
            f = -((float)(d2 / 360.0));
            {}
        } else {
            f = (float)((d2 %= 360.0) / 360.0);
        }
        float f2 = f;
        return Color.getHSBColor(f2, 0.5f, 1.0f).getRGB();
    }

    public static int astolfoRainbow(int n, int n2, int n3) {
        float f;
        double d = Math.ceil(System.currentTimeMillis() + (long)(n * n3)) / (double)n2;
        if (ColorManager.nKiUAmLqlbnGCh((float)((d %= 360.0) / 360.0), 0.5) < 0) {
            f = -((float)(d / 360.0));
            {}
        } else {
            f = (float)(d / 360.0);
        }
        return Color.getHSBColor(f, 0.5f, 1.0f).getRGB();
    }

    public static Color rainbow(long l, float f, float f2) {
        float f3 = ((float)l + (1.0f + f) * 2.0E8f) / 1.0E10f % 1.0f;
        long l2 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB(f3, 1.0f, 1.0f)), 16);
        Color color = new Color((int)l2);
        return new Color((float)color.getRed() / 255.0f * f2, (float)color.getGreen() / 255.0f * f2, (float)color.getBlue() / 255.0f * f2, (float)color.getAlpha() / 255.0f);
    }

    private static int NCWJnpAywoWKu(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int nKiUAmLqlbnGCh(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

