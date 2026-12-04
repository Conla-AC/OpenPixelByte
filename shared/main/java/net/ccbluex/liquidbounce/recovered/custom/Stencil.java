/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.shader.Framebuffer
 *  org.lwjgl.opengl.EXTFramebufferObject
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public class Stencil {
    public static Minecraft mc = Minecraft.func_71410_x();

    public static void dispose() {
        GL11.glDisable(2960);
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
    }

    public static void erase(boolean bl) {
        int n;
        if (bl) {
            n = 514;
            {}
        } else {
            n = 517;
        }
        GL11.glStencilFunc((int)n, 1, 65535);
        GL11.glStencilOp(7680, 7680, 7681);
        GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GL11.glAlphaFunc(516, 0.0f);
    }

    public static void write(boolean bl) {
        Stencil.checkSetupFBO();
        GL11.glClearStencil(0);
        GL11.glClear(1024);
        GL11.glEnable(2960);
        GL11.glStencilFunc(519, 1, 65535);
        GL11.glStencilOp(7680, 7680, 7681);
        if (!bl) {
            GlStateManager.func_179135_a((boolean)false, (boolean)false, (boolean)false, (boolean)false);
        }
    }

    public static void write(boolean bl, Framebuffer framebuffer, boolean bl2, boolean bl3) {
        int n;
        Stencil.checkSetupFBO(framebuffer);
        if (bl2) {
            GL11.glClearStencil(0);
            GL11.glClear(1024);
            GL11.glEnable(2960);
        }
        if (bl3) {
            n = 0;
            {}
        } else {
            n = 1;
        }
        GL11.glStencilFunc(519, (int)n, 65535);
        GL11.glStencilOp(7680, 7680, 7681);
        if (!bl) {
            GlStateManager.func_179135_a((boolean)false, (boolean)false, (boolean)false, (boolean)false);
        }
    }

    public static void checkSetupFBO() {
        Framebuffer framebuffer = mc.func_147110_a();
        if (framebuffer != null && framebuffer.field_147624_h > -1) {
            Stencil.setupFBO(framebuffer);
            framebuffer.field_147624_h = -1;
        }
    }

    public static void checkSetupFBO(Framebuffer framebuffer) {
        if (framebuffer != null && framebuffer.field_147624_h > -1) {
            Stencil.setupFBO(framebuffer);
            framebuffer.field_147624_h = -1;
        }
    }

    public static void setupFBO(Framebuffer framebuffer) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT((int)framebuffer.field_147624_h);
        int n = EXTFramebufferObject.glGenRenderbuffersEXT();
        EXTFramebufferObject.glBindRenderbufferEXT(36161, (int)n);
        EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, (int)Minecraft.func_71410_x().field_71443_c, (int)Minecraft.func_71410_x().field_71440_d);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, (int)n);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, (int)n);
    }
}

