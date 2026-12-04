/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.util.Random;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J*\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J\u001a\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0012H\u0007J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0014J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\"\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u0012H\u0007J6\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00142\b\b\u0002\u0010$\u001a\u00020\u00142\b\b\u0002\u0010%\u001a\u00020\u00122\b\b\u0002\u0010&\u001a\u00020\u0012J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u000fH\u0007J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0014H\u0007J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0012H\u0007J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\rH\u0007J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0014H\u0007J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0012H\u0007J\u000e\u0010-\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0012J\u000e\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0018J\u0016\u00100\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0012J(\u00101\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J\u0014\u00102\u001a\u0004\u0018\u00010\u00182\b\u00103\u001a\u0004\u0018\u00010\u0018H\u0007J\u0010\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0018H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2={"Lnet/ccbluex/liquidbounce/utils/render/ColorUtils;", "", "()V", "COLOR_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "allowedCharactersArray", "", "getAllowedCharactersArray", "()[C", "hexColors", "", "startTime", "", "LiquidSlowly", "Ljava/awt/Color;", "time", "count", "", "qd", "", "sq", "colorCode", "code", "", "alpha", "darker", "color", "percentage", "fade", "index", "healthColor", "hp", "maxHP", "hslRainbow", "lowest", "bigest", "indexOffset", "timeSplit", "isAllowedCharacter", "", "character", "", "rainbow", "offset", "rainbowWithAlpha", "randomMagicText", "text", "reAlpha", "slowlyRainbow", "stripColor", "input", "translateAlternateColorCodes", "textToTranslate", "LiquidBounce"})
public final class ColorUtils {
    @NotNull
    public static final char[] allowedCharactersArray;
    public static final Pattern COLOR_PATTERN;
    @JvmField
    @NotNull
    public static final int[] hexColors;
    public static final long startTime;
    public static final ColorUtils INSTANCE;

    @NotNull
    public final char[] getAllowedCharactersArray() {
        return allowedCharactersArray;
    }

    public final boolean isAllowedCharacter(char c) {
        boolean bl;
        if (c != '\u00a7' && c >= ' ' && c != '\u007f') {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @JvmStatic
    @NotNull
    public static final Color colorCode(@NotNull String string, int n) {
        Intrinsics.checkParameterIsNotNull(string, "code");
        String string2 = string;
        boolean bl = false;
        String string3 = string2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
        string2 = string3;
        switch (string2) {
            case "a": {
                
                {return new Color(85, 255, 85, n);}
                
            }
            case "b": {
                
                {return new Color(85, 255, 255, n);}
                
            }
            case "c": {
                
                {return new Color(255, 85, 85, n);}
                
            }
            case "d": {
                
                {return new Color(255, 85, 255, n);}
                
            }
            case "e": {
                
                {return new Color(255, 255, 85, n);}
                
            }
            case "0": {
                
                {return new Color(0, 0, 0, n);}
                
            }
            case "1": {
                
                {return new Color(0, 0, 170, n);}
                
            }
            case "2": {
                
                {return new Color(0, 170, 0, n);}
                
            }
            case "3": {
                
                {return new Color(0, 170, 170, n);}
                
            }
            case "4": {
                
                {return new Color(170, 0, 0, n);}
                
            }
            case "5": {
                
                {return new Color(170, 0, 170, n);}
                
            }
            case "6": {
                
                {return new Color(255, 170, 0, n);}
                
            }
            case "7": {
                
                {return new Color(170, 170, 170, n);}
                
            }
            case "8": {
                
                {return new Color(85, 85, 85, n);}
                
            }
            case "9": {
                
                {return new Color(85, 85, 255, n);}
                
            }
        }
        return new Color(255, 255, 255, n);
    }

    public static Color colorCode$default(String string, int n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = 255;
        }
        return ColorUtils.colorCode(string, n);
    }

    @JvmStatic
    @Nullable
    public static final String stripColor(@Nullable String string) {
        String string2 = string;
        if (string2 != null) {
            {}
        } else {
            return null;
        }
        return COLOR_PATTERN.matcher(string2).replaceAll("");
    }

    @NotNull
    public final Color reAlpha(@NotNull Color color, int n) {
        Intrinsics.checkParameterIsNotNull(color, "color");
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), n);
    }

    @JvmStatic
    @NotNull
    public static final Color slowlyRainbow(long l, int n, float f, float f2) {
        Color color = new Color(Color.HSBtoRGB(((float)l + (float)n * -3000000.0f) / 2.0f / 1.0E9f, f, f2));
        return new Color((float)color.getRed() / 255.0f * 1.0f, (float)color.getGreen() / 255.0f * 1.0f, (float)color.getBlue() / 255.0f * 1.0f, (float)color.getAlpha() / 255.0f);
    }

    @NotNull
    public final Color darker(@NotNull Color color, float f) {
        Intrinsics.checkParameterIsNotNull(color, "color");
        return new Color((int)((float)color.getRed() * f), (int)((float)color.getGreen() * f), (int)((float)color.getBlue() * f), (int)((float)color.getAlpha() * f));
    }

    @NotNull
    public final Color rainbowWithAlpha(int n) {
        return this.reAlpha(ColorUtils.hslRainbow$default(this, 1, 0.0f, 0.0f, 0, 0, 30, null), n);
    }

    @NotNull
    public final Color hslRainbow(int n, float f, float f2, int n2, int n3) {
        float f3 = (float)((int)(System.currentTimeMillis() - startTime) + n * n2) / (float)n3 % 2.0f - 1.0f;
        boolean bl = false;
        Color color = Color.getHSBColor(Math.abs(f3) * (f2 - f) + f, 0.7f, 1.0f);
        Intrinsics.checkExpressionValueIsNotNull(color, "Color.getHSBColor((abs((\u2026-lowest))+lowest,0.7f,1f)");
        return color;
    }

    public static Color hslRainbow$default(ColorUtils colorUtils, int n, float f, float f2, int n2, int n3, int n4, Object object) {
        if ((n4 & 2) != 0) {
            f = 0.41f;
        }
        if ((n4 & 4) != 0) {
            f2 = 0.58f;
        }
        if ((n4 & 8) != 0) {
            n2 = 300;
        }
        if ((n4 & 0x10) != 0) {
            n3 = 1500;
        }
        return colorUtils.hslRainbow(n, f, f2, n2, n3);
    }

    @JvmStatic
    @Nullable
    public static final Color LiquidSlowly(long l, int n, float f, float f2) {
        Color color = new Color(Color.HSBtoRGB(((float)l + (float)n * -3000000.0f) / 2.0f / 1.0E9f, f, f2));
        return new Color((float)color.getRed() / 255.0f * 1.0f, (float)color.getGreen() / 255.0f * 1.0f, (float)color.getBlue() / 255.0f * 1.0f, (float)color.getAlpha() / 255.0f);
    }

    @JvmStatic
    @NotNull
    public static final Color healthColor(float f, float f2, int n) {
        int n2;
        int n3;
        int n4 = (int)(f / f2 * 255.0f);
        int n5 = 255 - n4;
        int n6 = 255;
        boolean bl = false;
        n5 = n3 = Math.min(n5, n6);
        n6 = 0;
        bl = false;
        n3 = Math.max(n5, n6);
        n5 = 255;
        n6 = 0;
        n5 = n2 = Math.min(n4, n5);
        n6 = 0;
        bl = false;
        n2 = Math.max(n5, n6);
        int n7 = n;
        int n8 = 0;
        int n9 = n2;
        int n10 = n3;
        return new Color(n10, n9, n8, n7);
    }

    public static Color healthColor$default(float f, float f2, int n, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = 255;
        }
        return ColorUtils.healthColor(f, f2, n);
    }

    @JvmStatic
    @NotNull
    public static final Color fade(@NotNull Color color, int n, int n2) {
        Intrinsics.checkParameterIsNotNull(color, "color");
        float[] fArray = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        float f = ((float)(System.currentTimeMillis() % 2000L) / 1000.0f + (float)n / (float)n2 * 2.0f) % 2.0f - 1.0f;
        boolean bl = false;
        float f2 = Math.abs(f);
        f2 = 0.5f + 0.5f * f2;
        fArray[2] = f2 % 2.0f;
        return new Color(Color.HSBtoRGB(fArray[0], fArray[1], fArray[2]));
    }

    @JvmStatic
    @NotNull
    public static final String translateAlternateColorCodes(@NotNull String string) {
        int n;
        Intrinsics.checkParameterIsNotNull(string, "textToTranslate");
        String string2 = string;
        int n2 = 0;
        char[] cArray = string2.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray, "(this as java.lang.String).toCharArray()");
        char[] cArray2 = cArray;
        n2 = cArray2.length - 1;
        for (n = 0; n < n2; ++n) {
            if (cArray2[n] != '&' || !StringsKt.contains((CharSequence)"0123456789AaBbCcDdEeFfKkLlMmNnOoRr", cArray2[n + 1], true)) continue;
            cArray2[n] = 167;
            cArray2[n + 1] = Character.toLowerCase(cArray2[n + 1]);
            if ("  ".length() >= (0x5D & (0x5D ^ -" ".length()))) continue;
            return null;
        }
        n = 0;
        return new String(cArray2);
    }

    @NotNull
    public final String randomMagicText(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "text");
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000";
        String string3 = string;
        int n = 0;
        char[] cArray = string3.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray, "(this as java.lang.String).toCharArray()");
        for (char c : cArray) {
            char[] cArray2;
            if (!this.isAllowedCharacter(c)) continue;
            n = new Random().nextInt(string2.length());
            String string4 = string2;
            StringBuilder stringBuilder2 = stringBuilder;
            boolean bl = false;
            cArray2 = string4.toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(cArray2, "(this as java.lang.String).toCharArray()");
            stringBuilder2.append(cArray2[n]);
            if (" ".length() >= 0) continue;
            return null;
        }
        String string5 = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(string5, "stringBuilder.toString()");
        return string5;
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow() {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + 400000L) / 1.0E10f % 1.0f, 1.0f, 1.0f));
        return new Color((float)color.getRed() / 255.0f * 1.0f, (float)color.getGreen() / 255.0f * 1.0f, (float)color.getBlue() / 255.0f * 1.0f, (float)color.getAlpha() / 255.0f);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(long l) {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + l) / 1.0E10f % 1.0f, 1.0f, 1.0f));
        return new Color((float)color.getRed() / 255.0f * 1.0f, (float)color.getGreen() / 255.0f * 1.0f, (float)color.getBlue() / 255.0f * 1.0f, (float)color.getAlpha() / 255.0f);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(float f) {
        return ColorUtils.rainbow(400000L, f);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(int n) {
        return ColorUtils.rainbow(400000L, n / 255);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(long l, int n) {
        return ColorUtils.rainbow(l, (float)n / 255.0f);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(long l, float f) {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + l) / 1.0E10f % 1.0f, 1.0f, 1.0f));
        return new Color((float)color.getRed() / 255.0f * 1.0f, (float)color.getGreen() / 255.0f * 1.0f, (float)color.getBlue() / 255.0f * 1.0f, f);
    }

    static {
        block4: {
            ColorUtils colorUtils;
            INSTANCE = colorUtils = new ColorUtils();
            allowedCharactersArray = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};
            COLOR_PATTERN = Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
            hexColors = new int[16];
            int n = 16;
            boolean bl = false;
            int n2 = 0;
            int n3 = n;
            for (n2 = 0; n2 < n3; ++n2) {
                int n4;
                int n5 = n2;
                boolean bl2 = false;
                int n6 = (n5 >> 3 & 1) * 85;
                if (n5 == 6) {
                    n4 = 85;
                    {}
                } else {
                    n4 = 0;
                }
                int n7 = (n5 >> 2 & 1) * 170 + n6 + n4;
                int n8 = (n5 >> 1 & 1) * 170 + n6;
                int n9 = (n5 & 1) * 170 + n6;
                ColorUtils.hexColors[n5] = (n7 & 0xFF) << 16 | (n8 & 0xFF) << 8 | n9 & 0xFF;
                continue;
            }
            startTime = System.currentTimeMillis();
        }
    }
}

