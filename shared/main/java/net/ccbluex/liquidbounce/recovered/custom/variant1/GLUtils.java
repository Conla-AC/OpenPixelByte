/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom.variant1;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class GLUtils {
    public static int getScreenWidth() {
        return Minecraft.func_71410_x().field_71443_c / GLUtils.getScaleFactor();
    }

    public static int getScaleFactor() {
        int n = 1;
        boolean bl = Minecraft.func_71410_x().func_152349_b();
        int n2 = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
        if (n2 == 0) {
            n2 = 1000;
        }
        while (n < n2 && Minecraft.func_71410_x().field_71443_c / (n + 1) >= 320 && Minecraft.func_71410_x().field_71440_d / (n + 1) >= 240) {
            ++n;
            if (-" ".length() != 0) continue;
            return 0;
        }
        if (bl && n % 2 != 0 && n != 1) {
            --n;
        }
        return n;
    }

    public static int getScreenHeight() {
        return Minecraft.func_71410_x().field_71440_d / GLUtils.getScaleFactor();
    }

    public static int getMouseX() {
        return Mouse.getX() * GLUtils.getScreenWidth() / Minecraft.func_71410_x().field_71443_c;
    }

    public static int getMouseY() {
        return GLUtils.getScreenHeight() - Mouse.getY() * GLUtils.getScreenHeight() / Minecraft.func_71410_x().field_71443_c - 1;
    }

    public static void startScissor(int n, int n2, int n3, int n4) {
        int n5 = new ScaledResolution(Minecraft.func_71410_x()).func_78325_e();
        GL11.glPushMatrix();
        GL11.glEnable(3089);
        GL11.glScissor((int)(n * n5), (int)(Minecraft.func_71410_x().field_71440_d - (n2 + n4) * n5), (int)(n3 * n5), (int)(n4 * n5));
    }

    public static void stopScissor() {
        GL11.glDisable(3089);
        GL11.glPopMatrix();
    }

    public static void startSmooth() {
        GL11.glEnable(2848);
        GL11.glEnable(2881);
        GL11.glEnable(2832);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glHint(3153, 4354);
    }

    public static void endSmooth() {
        GL11.glDisable(2848);
        GL11.glDisable(2881);
        GL11.glEnable(2832);
    }

    public static void pushMatrix() {
        GL11.glPushMatrix();
    }

    public static void popMatrix() {
        GL11.glPopMatrix();
    }

    public static void enable(int n) {
        GL11.glEnable((int)n);
    }

    public static void disable(int n) {
        GL11.glDisable((int)n);
    }

    public static void blendFunc(int n, int n2) {
        GL11.glBlendFunc((int)n, (int)n2);
    }

    public static void translated(double d, double d2, double d3) {
        GL11.glTranslated((double)d, (double)d2, (double)d3);
    }

    public static void rotated(double d, double d2, double d3, double d4) {
        GL11.glRotated((double)d, (double)d2, (double)d3, (double)d4);
    }

    public static void depthMask(boolean bl) {
        GL11.glDepthMask((boolean)bl);
    }

    public static void color(int n, int n2, int n3) {
        GLUtils.color(n, n2, n3, 255);
    }

    public static void color(int n, int n2, int n3, int n4) {
        GlStateManager.func_179131_c((float)((float)n / 255.0f), (float)((float)n2 / 255.0f), (float)((float)n3 / 255.0f), (float)((float)n4 / 255.0f));
    }

    public static void color(int n) {
        GlStateManager.func_179131_c((float)((float)(n >> 16 & 0xFF) / 255.0f), (float)((float)(n >> 8 & 0xFF) / 255.0f), (float)((float)(n & 0xFF) / 255.0f), (float)((float)(n >> 24 & 0xFF) / 255.0f));
    }

    public static void resetColor() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
}

