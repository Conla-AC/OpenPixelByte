/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class VisualUtils
extends MinecraftInstance {
    public static int SkyRainbow(int n, float f, float f2) {
        float f3;
        double d = Math.ceil(System.currentTimeMillis() + (long)n * 109L) / 5.0;
        if (VisualUtils.qhhajifFfXvZsUB((float)((d %= 360.0) / 360.0), 0.5) < 0) {
            f3 = -((float)(d / 360.0));
            {}
        } else {
            f3 = (float)(d / 360.0);
        }
        return Color.getHSBColor(f3, f, f2).getRGB();
    }

    public static int width() {
        return new ScaledResolution(Minecraft.func_71410_x()).func_78326_a();
    }

    public static int height() {
        return new ScaledResolution(Minecraft.func_71410_x()).func_78328_b();
    }

    public static void color(int n) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GL11.glColor4f((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static void drawRect(float f, float f2, float f3, float f4, int n) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        VisualUtils.glColor(n);
        GL11.glBegin(7);
        GL11.glVertex2d((double)f3, (double)f2);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glVertex2d((double)f, (double)f4);
        GL11.glVertex2d((double)f3, (double)f4);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static int getRainbow(int n, int n2, float f, float f2) {
        float f3 = (System.currentTimeMillis() + (long)n2 * (long)n) % 2000L;
        return Color.getHSBColor(f3 /= 2000.0f, f2, f).getRGB();
    }

    public static Color skyRainbow(int n, float f, float f2) {
        float f3;
        double d = Math.ceil(System.currentTimeMillis() + (long)n * 109L) / 5.0;
        if (VisualUtils.ZdrKXqUuAlRnTLnJqAD((float)((d %= 360.0) / 360.0), 0.5) < 0) {
            f3 = -((float)(d / 360.0));
            {}
        } else {
            f3 = (float)(d / 360.0);
        }
        return Color.getHSBColor(f3, f, f2);
    }

    public static int Astolfo(int n, float f, float f2, int n2, int n3, float f3) {
        float f4;
        double d = Math.ceil(System.currentTimeMillis() + (long)n * (long)n2) / (double)n3;
        if (VisualUtils.ZTBJFYLlRyseebXLqpr((float)((d %= (double)f3) / (double)f3), 0.5) < 0) {
            f4 = -((float)(d / (double)f3));
            {}
        } else {
            f4 = (float)(d / (double)f3);
        }
        return Color.getHSBColor(f4, f2, f).getRGB();
    }

    public static int getRainbowOpaque(int n, float f, float f2, int n2) {
        float f3 = (float)((System.currentTimeMillis() + (long)n2) % (long)(n * 1000)) / (float)(n * 1000);
        int n3 = Color.HSBtoRGB(f3, f, f2);
        return n3;
    }

    public static int getNormalRainbow(int n, float f, float f2) {
        double d = Math.ceil((double)(System.currentTimeMillis() + (long)n) / 20.0);
        return Color.getHSBColor((float)((d %= 360.0) / 360.0), f, f2).getRGB();
    }

    public static void glColor(int n) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.func_179131_c((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static void glColor(int n, int n2, int n3, int n4) {
        GlStateManager.func_179131_c((float)((float)n / 255.0f), (float)((float)n2 / 255.0f), (float)((float)n3 / 255.0f), (float)((float)n4 / 255.0f));
    }

    public static void glColor(Color color) {
        float f = (float)color.getRed() / 255.0f;
        float f2 = (float)color.getGreen() / 255.0f;
        float f3 = (float)color.getBlue() / 255.0f;
        float f4 = (float)color.getAlpha() / 255.0f;
        GlStateManager.func_179131_c((float)f, (float)f2, (float)f3, (float)f4);
    }

    public static void glColor(int n, int n2) {
        float f = (float)(n >> 16 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f3 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.func_179131_c((float)f, (float)f2, (float)f3, (float)((float)n2 / 255.0f));
    }

    public static void glColor(int n, float f) {
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.func_179131_c((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static void glColor(Color color, float f) {
        float f2 = (float)color.getRed() / 255.0f;
        float f3 = (float)color.getGreen() / 255.0f;
        float f4 = (float)color.getBlue() / 255.0f;
        GlStateManager.func_179131_c((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static Color reAlpha(Color color, float f) {
        return new Color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f * f);
    }

    public static Color reAlpha(Color color, int n) {
        return new Color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f * (float)n);
    }

    public static int reAlpha(int n, float f) {
        Color color = new Color(n);
        return new Color(0.003921569f * (float)color.getRed(), 0.003921569f * (float)color.getGreen(), 0.003921569f * (float)color.getBlue(), f).getRGB();
    }

    public static void quickPolygonCircle(float f, float f2, float f3, float f4, int n, int n2, int n3) {
        for (int i = -1; i >= n; i -= n3) {
            GL11.glVertex2d((double)((double)f + Math.sin((double)i * Math.PI / 180.0) * (double)f3), (double)((double)f2 + Math.cos((double)i * Math.PI / 180.0) * (double)f4));
            if ("   ".length() > "  ".length()) continue;
            return;
        }
    }

    public static void drawCircleRect(float f, float f2, float f3, float f4, float f5, int n) {
        VisualUtils.glColor(n);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glDisable(2884);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glLineWidth(1.0f);
        GL11.glBegin(9);
        float f6 = (float)Math.min((double)(f3 - f) * 0.5, (double)f5);
        float f7 = (float)Math.min((double)(f4 - f2) * 0.5, (double)f5);
        VisualUtils.quickPolygonCircle(f + f6, f2 + f7, f6, f7, 180, 270, 4);
        VisualUtils.quickPolygonCircle(f3 - f6, f2 + f7, f6, f7, 90, 180, 4);
        VisualUtils.quickPolygonCircle(f3 - f6, f4 - f7, f6, f7, 0, 90, 4);
        VisualUtils.quickPolygonCircle(f + f6, f4 - f7, f6, f7, 270, 360, 4);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glEnable(2884);
        GL11.glDisable(2848);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void drawShadow(int n, int n2, int n3, int n4) {
        ScaledResolution scaledResolution = new ScaledResolution((Minecraft)mc);
        VisualUtils.drawTexturedRect(n - 9, n2 - 9, 9, 9, "paneltopleft", scaledResolution);
        VisualUtils.drawTexturedRect(n - 9, n2 + n4, 9, 9, "panelbottomleft", scaledResolution);
        VisualUtils.drawTexturedRect(n + n3, n2 + n4, 9, 9, "panelbottomright", scaledResolution);
        VisualUtils.drawTexturedRect(n + n3, n2 - 9, 9, 9, "paneltopright", scaledResolution);
        VisualUtils.drawTexturedRect(n - 9, n2, 9, n4, "panelleft", scaledResolution);
        VisualUtils.drawTexturedRect(n + n3, n2, 9, n4, "panelright", scaledResolution);
        VisualUtils.drawTexturedRect(n, n2 - 9, n3, 9, "paneltop", scaledResolution);
        VisualUtils.drawTexturedRect(n, n2 + n4, n3, 9, "panelbottom", scaledResolution);
    }

    public static void drawTexturedRect(int n, int n2, int n3, int n4, String string, ScaledResolution scaledResolution) {
        GL11.glPushMatrix();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        mc.getTextureManager().bindTexture(classProvider.createResourceLocation("liquidbounce/shadow/" + string + ".png"));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Gui.func_146110_a((int)n, (int)n2, 0.0f, 0.0f, (int)n3, (int)n4, (float)n3, (float)n4);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GL11.glPopMatrix();
    }

    public static Color getGradientOffset2(Color color, Color color2, double d) {
        int n;
        double d2;
        if (VisualUtils.FOkDTIlfLTDdAAyS(d, 1.0) > 0) {
            double d3;
            d2 = d % 1.0;
            n = (int)d;
            if (n % 2 == 0) {
                d3 = d2;
                {}
            } else {
                d3 = 1.0 - d2;
            }
            d = d3;
        }
        d2 = 1.0 - d;
        n = (int)((double)color.getRed() * d2 + (double)color2.getRed() * d);
        int n2 = (int)((double)color.getGreen() * d2 + (double)color2.getGreen() * d);
        int n3 = (int)((double)color.getBlue() * d2 + (double)color2.getBlue() * d);
        return new Color(n, n2, n3);
    }

    public static Color getGradientOffset(Color color, Color color2, double d) {
        int n;
        double d2;
        double d3 = Math.abs((double)System.currentTimeMillis() / 16.0) / 60.0 + d;
        if (VisualUtils.aBYuIYBOmwlRDSHK(d3, 1.0) > 0) {
            double d4;
            d2 = d3 % 1.0;
            n = (int)d3;
            if (n % 2 == 0) {
                d4 = d2;
                {}
            } else {
                d4 = 1.0 - d2;
            }
            d3 = d4;
        }
        d2 = 1.0 - d3;
        n = (int)((double)color.getRed() * d2 + (double)color2.getRed() * d3);
        int n2 = (int)((double)color.getGreen() * d2 + (double)color2.getGreen() * d3);
        int n3 = (int)((double)color.getBlue() * d2 + (double)color2.getBlue() * d3);
        int n4 = (int)((double)color.getAlpha() * d2 + (double)color2.getAlpha() * d3);
        return new Color(n, n2, n3, n4);
    }

    private static int qhhajifFfXvZsUB(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int ZdrKXqUuAlRnTLnJqAD(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int ZTBJFYLlRyseebXLqpr(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int FOkDTIlfLTDdAAyS(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int aBYuIYBOmwlRDSHK(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

