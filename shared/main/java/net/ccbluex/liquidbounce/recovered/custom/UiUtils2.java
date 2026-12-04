/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class UiUtils2 {
    public static int width() {
        return new ScaledResolution(Minecraft.func_71410_x()).func_78326_a();
    }

    public static int height() {
        return new ScaledResolution(Minecraft.func_71410_x()).func_78328_b();
    }

    public static int anima(int n, int n2) {
        int n3 = 0;
        if (n3 < n) {
            n3 += n2;
        }
        if (n3 > n) {
            n3 -= n2;
        }
        return n3;
    }

    public static void drawImage(ResourceLocation resourceLocation, int n, int n2, int n3, int n4) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(resourceLocation);
        Gui.func_146110_a((int)n, (int)n2, 0.0f, 0.0f, (int)n3, -1, (float)n3, -1.0f);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void drawImage(ResourceLocation resourceLocation, int n, int n2, int n3, int n4, Color color) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getBlue() / 255.0f), (float)((float)color.getRed() / 255.0f), 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(resourceLocation);
        Gui.func_146110_a((int)n, (int)n2, 0.0f, 0.0f, (int)n3, -1, (float)n3, -1.0f);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void drawRoundRect(double d, double d2, double d3, double d4, int n) {
        UiUtils2.drawRect(d + 1.0, d2, d3 - 1.0, d4, n);
        UiUtils2.drawRect(d, d2 + 1.0, d + 1.0, d4 - 1.0, n);
        UiUtils2.drawRect(d + 1.0, d2 + 1.0, d + 0.5, d2 + 0.5, n);
        UiUtils2.drawRect(d + 1.0, d2 + 1.0, d + 0.5, d2 + 0.5, n);
        UiUtils2.drawRect(d3 - 1.0, d2 + 1.0, d3 - 0.5, d2 + 0.5, n);
        UiUtils2.drawRect(d3 - 1.0, d2 + 1.0, d3, d4 - 1.0, n);
        UiUtils2.drawRect(d + 1.0, d4 - 1.0, d + 0.5, d4 - 0.5, n);
        UiUtils2.drawRect(d3 - 1.0, d4 - 1.0, d3 - 0.5, d4 - 0.5, n);
    }

    public static void drawRoundRectWithRect(double d, double d2, double d3, double d4, int n) {
        UiUtils2.drawRect(d + 1.0, d2, d3 - 1.0, d4, n);
        UiUtils2.drawRect(d, d2 + 1.0, d + 1.0, d4 - 1.0, n);
        UiUtils2.drawRect(d + 1.0, d2 + 1.0, d + 0.5, d2 + 0.5, n);
        UiUtils2.drawRect(d + 1.0, d2 + 1.0, d + 0.5, d2 + 0.5, n);
        UiUtils2.drawRect(d3 - 1.0, d2 + 1.0, d3 - 0.5, d2 + 0.5, n);
        UiUtils2.drawRect(d3 - 1.0, d2 + 1.0, d3, d4 - 1.0, n);
        UiUtils2.drawRect(d + 1.0, d4 - 1.0, d + 0.5, d4 - 0.5, n);
        UiUtils2.drawRect(d3 - 1.0, d4 - 1.0, d3 - 0.5, d4 - 0.5, n);
    }

    public static void startGlScissor(int n, int n2, int n3, int n4) {
        Minecraft minecraft = Minecraft.func_71410_x();
        int n5 = 1;
        int n6 = minecraft.field_71474_y.field_74335_Z;
        if (n6 == 0) {
            n6 = 1000;
        }
        while (n5 < n6 && minecraft.field_71443_c / (n5 + 1) >= 320 && minecraft.field_71440_d / (n5 + 1) >= 240) {
            ++n5;
            if ("   ".length() >= " ".length()) continue;
            return;
        }
        GL11.glPushMatrix();
        GL11.glEnable(3089);
        GL11.glScissor((int)(n * n5), (int)(minecraft.field_71440_d - (n2 + n4) * n5), (int)(n3 * n5), (int)(n4 * n5));
    }

    public static void stopGlScissor() {
        GL11.glDisable(3089);
        GL11.glPopMatrix();
    }

    public static void drawGradient(double d, double d2, double d3, double d4, int n, int n2) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        float f5 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f6 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f7 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f8 = (float)(n2 & 0xFF) / 255.0f;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glPushMatrix();
        GL11.glBegin(7);
        GL11.glColor4f((float)f2, (float)f3, (float)f4, (float)f);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glColor4f((float)f6, (float)f7, (float)f8, (float)f5);
        GL11.glVertex2d((double)d, (double)d4);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
    }

    public static void drawGradientSideways(double d, double d2, double d3, double d4, int n, int n2) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        float f5 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f6 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f7 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f8 = (float)(n2 & 0xFF) / 255.0f;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glPushMatrix();
        GL11.glBegin(7);
        GL11.glColor4f((float)f2, (float)f3, (float)f4, (float)f);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glVertex2d((double)d, (double)d4);
        GL11.glColor4f((float)f6, (float)f7, (float)f8, (float)f5);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static void outlineRect(double d, double d2, double d3, double d4, double d5, int n, int n2) {
        UiUtils2.drawRect(d + d5, d2 + d5, d3 - d5, d4 - d5, n);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UiUtils2.drawRect(d + d5, d2, d3 - d5, d2 + d5, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UiUtils2.drawRect(d, d2, d + d5, d4, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UiUtils2.drawRect(d3 - d5, d2, d3, d4, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UiUtils2.drawRect(d + d5, d4 - d5, d3 - d5, d4, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void drawRect(double d, double d2, double d3, double d4, int n) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        RenderUtils.glColor(new Color(n));
        GL11.glBegin(7);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glVertex2d((double)d, (double)d4);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }
}

