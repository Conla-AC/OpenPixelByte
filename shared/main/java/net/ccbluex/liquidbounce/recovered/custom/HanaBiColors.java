/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;

public enum HanaBiColors {
    BLACK(-16711423),
    BLUE(-12028161),
    DARKBLUE(-12621684),
    GREEN(-9830551),
    DARKGREEN(-9320847),
    WHITE(-65794),
    AQUA(-7820064),
    DARKAQUA(-12621684),
    GREY(-9868951),
    DARKGREY(-14342875),
    RED(-65536),
    DARKRED(-8388608),
    ORANGE(-29696),
    DARKORANGE(-2263808),
    YELLOW(-256),
    DARKYELLOW(-2702025),
    MAGENTA(-18751),
    DARKMAGENTA(-2252579);

    public int c;

    private HanaBiColors(int n2) {
        this.c = n2;
    }

    public static int getColor(Color color) {
        return HanaBiColors.getColor(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public static int getColor(int n) {
        return HanaBiColors.getColor(n, n, n, 255);
    }

    public static int getColor(int n, int n2) {
        return HanaBiColors.getColor(n, n, n, n2);
    }

    public static int getColor(int n, int n2, int n3) {
        return HanaBiColors.getColor(n, n2, n3, 255);
    }

    public static int getColor(int n, int n2, int n3, int n4) {
        int n5 = 0;
        n5 |= n4 << 24;
        n5 |= n << 16;
        n5 |= n2 << 8;
        return n5 |= n3;
    }
}

