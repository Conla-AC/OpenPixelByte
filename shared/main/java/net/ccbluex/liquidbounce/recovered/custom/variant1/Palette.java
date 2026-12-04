/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom.variant1;

import java.awt.Color;
import java.util.function.Supplier;

public enum Palette {
    GREEN(() -> new Color(0, 255, 138)),
    WHITE(() -> Color.WHITE),
    PURPLE(() -> new Color(198, 139, 255)),
    DARK_PURPLE(() -> new Color(133, 46, 215)),
    BLUE(() -> new Color(116, 202, 255));

    public final Supplier<Color> colorSupplier;

    private Palette(Supplier<Color> supplier) {
        this.colorSupplier = supplier;
    }

    public static Color fade(Color color) {
        return Palette.fade(color, 2, 100, 2.0f);
    }

    public static Color fade(Color color, int n, int n2, float f) {
        float[] fArray = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        float f2 = Math.abs(((float)(System.currentTimeMillis() % 10000L) / 1000.0f + (float)n / (float)n2 * 2.0f) % 2.0f - 1.0f);
        f2 = 0.1f + 0.9f * f2;
        fArray[2] = f2 % 2.0f;
        return new Color(Color.HSBtoRGB(fArray[0], fArray[1], fArray[2]));
    }

    public static Color fade2(Color color, int n, int n2) {
        float[] fArray = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        float f = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0f + (float)n / (float)n2 * 2.0f) % 2.0f - 1.0f);
        f = 0.5f + 0.5f * f;
        fArray[2] = f % 2.0f;
        return new Color(Color.HSBtoRGB(fArray[0], fArray[1], fArray[2]));
    }

    public Color getColor() {
        return this.colorSupplier.get();
    }
}

