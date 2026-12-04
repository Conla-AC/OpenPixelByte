/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom.variant2;

import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class GLUtils {
    public static FloatBuffer colorBuffer;
    public static Map<Integer, Boolean> glCapMap;

    public static void disableStandardItemLighting() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179122_b(0);
        GlStateManager.func_179122_b(1);
        GlStateManager.func_179119_h();
    }

    public static void enableGUIStandardItemLighting() {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(-30.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(165.0f, 1.0f, 0.0f, 0.0f);
        GLUtils.enableStandardItemLighting();
        GlStateManager.func_179121_F();
    }

    public static void enableStandardItemLighting() {
        GlStateManager.func_179145_e();
        GlStateManager.func_179085_a(0);
        GlStateManager.func_179085_a(1);
        GlStateManager.func_179142_g();
        GlStateManager.func_179104_a(1032, 5634);
        float f = 0.4f;
        float f2 = 0.6f;
        GL11.glLight(16384, 4609, (FloatBuffer)GLUtils.setColorBuffer(0.6f, 0.6f, 0.6f, 1.0f));
        GL11.glLight(16384, 4608, (FloatBuffer)GLUtils.setColorBuffer(0.0f, 0.0f, 0.0f, 1.0f));
        GL11.glLight(16385, 4609, (FloatBuffer)GLUtils.setColorBuffer(0.6f, 0.6f, 0.6f, 1.0f));
        GL11.glLight(16385, 4608, (FloatBuffer)GLUtils.setColorBuffer(0.0f, 0.0f, 0.0f, 1.0f));
        GlStateManager.func_179103_j(7424);
        GL11.glLightModel(2899, (FloatBuffer)GLUtils.setColorBuffer(0.4f, 0.4f, 0.4f, 1.0f));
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

    public static FloatBuffer setColorBuffer(double d, double d2, double d3, double d4) {
        return GLUtils.setColorBuffer((float)d, (float)d2, (float)d3, (float)d4);
    }

    public static FloatBuffer setColorBuffer(float f, float f2, float f3, float f4) {
        colorBuffer.clear();
        colorBuffer.put(f).put(f2).put(f3).put(f4);
        colorBuffer.flip();
        return colorBuffer;
    }

    public static void setGLCap(int n, boolean bl) {
        glCapMap.put(n, GL11.glGetBoolean((int)n));
        if (bl) {
            GL11.glEnable((int)n);
            {}
        } else {
            GL11.glDisable((int)n);
        }
    }

    public static void revertGLCap(int n) {
        Boolean bl = glCapMap.get(n);
        if (bl != null) {
            if (bl.booleanValue()) {
                GL11.glEnable((int)n);
                {}
            } else {
                GL11.glDisable((int)n);
            }
        }
    }

    public static void glEnable(int n) {
        GLUtils.setGLCap(n, true);
    }

    public static void glDisable(int n) {
        GLUtils.setGLCap(n, false);
    }

    public static void revertAllCaps() {
        for (int n : glCapMap.keySet()) {
            GLUtils.revertGLCap(n);
            if (-"   ".length() <= 0) continue;
            return;
        }
    }

    static {
        glCapMap = new HashMap<Integer, Boolean>();
    }
}

