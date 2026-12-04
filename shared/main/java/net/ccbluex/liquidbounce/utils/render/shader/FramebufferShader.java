/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.shader.Framebuffer
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.ccbluex.liquidbounce.utils.render.shader;

import java.awt.Color;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.utils.render.shader.Shader;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public abstract class FramebufferShader
extends Shader {
    public static Framebuffer framebuffer;
    public float red;
    public float green;
    public float blue;
    public float alpha = 1.0f;
    public float radius = 2.0f;
    public float quality = 1.0f;
    public boolean entityShadows;

    public FramebufferShader(String string) {
        super(string);
    }

    public void startDraw(float f) {
        classProvider.getGlStateManager().enableAlpha();
        classProvider.getGlStateManager().pushMatrix();
        classProvider.getGlStateManager().pushAttrib();
        framebuffer = this.setupFrameBuffer(framebuffer);
        framebuffer.func_147614_f();
        framebuffer.func_147610_a(true);
        this.entityShadows = mc.getGameSettings().getEntityShadows();
        mc.getGameSettings().setEntityShadows(false);
        mc.getEntityRenderer().setupCameraTransform(f, 0);
    }

    public void stopDraw(Color color, float f, float f2) {
        mc.getGameSettings().setEntityShadows(this.entityShadows);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        mc.getFramebuffer().bindFramebuffer(true);
        this.red = (float)color.getRed() / 255.0f;
        this.green = (float)color.getGreen() / 255.0f;
        this.blue = (float)color.getBlue() / 255.0f;
        this.alpha = (float)color.getAlpha() / 255.0f;
        this.radius = f;
        this.quality = f2;
        mc.getEntityRenderer().disableLightmap();
        RenderHelper.func_74518_a();
        this.startShader();
        mc.getEntityRenderer().setupOverlayRendering();
        this.drawFramebuffer(framebuffer);
        this.stopShader();
        mc.getEntityRenderer().disableLightmap();
        classProvider.getGlStateManager().popMatrix();
        classProvider.getGlStateManager().popAttrib();
    }

    public Framebuffer setupFrameBuffer(Framebuffer framebuffer) {
        if (framebuffer != null) {
            framebuffer.func_147608_a();
        }
        framebuffer = new Framebuffer(mc.getDisplayWidth(), mc.getDisplayHeight(), true);
        return framebuffer;
    }

    public void drawFramebuffer(Framebuffer framebuffer) {
        IScaledResolution iScaledResolution = classProvider.createScaledResolution(mc);
        GL11.glBindTexture(3553, (int)framebuffer.field_147617_g);
        GL11.glBegin(7);
        GL11.glTexCoord2d(0.0, 1.0);
        GL11.glVertex2d(0.0, 0.0);
        GL11.glTexCoord2d(0.0, 0.0);
        GL11.glVertex2d(0.0, (double)iScaledResolution.getScaledHeight());
        GL11.glTexCoord2d(1.0, 0.0);
        GL11.glVertex2d((double)iScaledResolution.getScaledWidth(), (double)iScaledResolution.getScaledHeight());
        GL11.glTexCoord2d(1.0, 1.0);
        GL11.glVertex2d((double)iScaledResolution.getScaledWidth(), 0.0);
        GL11.glEnd();
        GL20.glUseProgram(0);
    }
}

