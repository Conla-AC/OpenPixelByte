/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.util.math.MathHelper
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public class Render {
    public float alpha = 255.0f;
    public WVec3 vec3;
    public long time;
    public float d;
    public Color color;

    public Render(double d, double d2, double d3, long l, Color color) {
        this.vec3 = new WVec3(d, d2, d3);
        this.time = l;
        this.color = color;
    }

    public void draw() {
        double d;
        int n;
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glShadeModel(7425);
        GL11.glDisable(3553);
        GlStateManager.func_179097_i();
        GL11.glEnable(2848);
        GL11.glDisable(2896);
        GL11.glDepthMask((boolean)false);
        GL11.glHint(3154, 4354);
        GL11.glLineWidth(3.0f);
        GL11.glBegin(3);
        double d2 = Minecraft.func_71410_x().func_175598_ae().field_78730_l;
        double d3 = Minecraft.func_71410_x().func_175598_ae().field_78731_m;
        double d4 = Minecraft.func_71410_x().func_175598_ae().field_78728_n;
        RenderUtils.setColor(new Color(this.color.getRed(), this.color.getGreen(), this.color.getBlue(), (int)this.alpha).getRGB());
        for (n = 0; n <= 360; ++n) {
            GL11.glVertex3d((double)(this.vec3.getXCoord() - d2 + Math.cos((double)n * Math.PI / 180.0) * 0.6 * (double)this.d), (double)(this.vec3.getYCoord() - d3), (double)(this.vec3.getZCoord() - d4 + Math.sin((double)n * Math.PI / 180.0) * 0.6 * (double)this.d));
            if (null == null) continue;
            return;
        }
        GL11.glEnd();
        GL11.glBegin(5);
        for (n = 0; n <= 360; n += 10) {
            for (int i = 0; i <= 3; ++i) {
                GL11.glVertex3d((double)(this.vec3.getXCoord() - d2 + -Math.sin(Math.toRadians(n)) * (double)this.d), (double)(this.vec3.getYCoord() - d3), (double)(this.vec3.getZCoord() - d4 + Math.cos(Math.toRadians(n)) * (double)this.d));
                GL11.glVertex3d((double)(this.vec3.getXCoord() - d2 + -Math.sin(Math.toRadians(n)) * ((double)this.d - (double)i / 10.0)), (double)(this.vec3.getYCoord() - d3), (double)(this.vec3.getZCoord() - d4 + Math.cos(Math.toRadians(n)) * ((double)this.d - (double)i / 10.0)));
                if (-"   ".length() < 0) continue;
                return;
            }
            if ("   ".length() != 0) continue;
            return;
        }
        double d5 = 0.0;
        if (Render.nrMDOuCjkDxGKjI(d5, 361.0) < 0) {
            d5 += 5.0;
        }
        d = 0.0;
        if (Render.nrMDOuCjkDxGKjI(d, 255.0) < 0) {
            d += 3.0;
        }
        GL11.glEnd();
        GL11.glDepthMask((boolean)true);
        GlStateManager.func_179126_j();
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
        if (Render.BqjpEGQJsEkKrLP(this.d, 1.5f) == 0) {
            this.alpha = (float)((double)this.alpha - 0.0);
            this.alpha = MathHelper.func_76131_a((float)this.alpha, 0.0f, 255.0f);
        }
        this.d = (float)((double)this.d + 0.005 * d5);
        this.d = MathHelper.func_76131_a((float)this.d, 0.0f, 1.5f);
    }

    public float alpha() {
        return this.alpha;
    }

    private static int BqjpEGQJsEkKrLP(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int nrMDOuCjkDxGKjI(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

