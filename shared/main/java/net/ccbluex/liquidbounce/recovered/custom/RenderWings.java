/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.Wings;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderWings
extends ModelBase {
    public Minecraft mc = Minecraft.func_71410_x();
    public ResourceLocation location;
    public final ModelRenderer wing;
    public final ModelRenderer wingTip;
    public final boolean playerUsesFullHeight;
    public final Wings Wings = (Wings)LiquidBounce.moduleManager.getModule(Wings.class);
    public String WingMode = (String)this.Wings.getWingStyle().get();

    public RenderWings() {
        if (this.WingMode.equals("Dragon")) {
            this.location = new ResourceLocation("liquidbounce/dragon.png");
            {}
        } else if (this.WingMode.equals("Simple")) {
            this.location = new ResourceLocation("liquidbounce/neon.png");
        }
        this.playerUsesFullHeight = true;
        this.func_78085_a("wing.bone", 0, 0);
        this.func_78085_a("wing.skin", -10, 8);
        this.func_78085_a("wingtip.bone", 0, 5);
        this.func_78085_a("wingtip.skin", -10, 18);
        this.wing = new ModelRenderer((ModelBase)this, "wing");
        this.wing.func_78787_b(30, 30);
        this.wing.func_78793_a(-2.0f, 0.0f, 0.0f);
        this.wing.func_78786_a("bone", -10.0f, -1.0f, -1.0f, 10, 2, 2);
        this.wing.func_78786_a("skin", -10.0f, 0.0f, 0.5f, 10, 0, 10);
        this.wingTip = new ModelRenderer((ModelBase)this, "wingtip");
        this.wingTip.func_78787_b(30, 30);
        this.wingTip.func_78793_a(-10.0f, 0.0f, 0.0f);
        this.wingTip.func_78786_a("bone", -10.0f, -0.5f, -0.5f, 10, 1, 1);
        this.wingTip.func_78786_a("skin", -10.0f, 0.0f, 0.5f, 10, 0, 10);
        this.wing.func_78792_a(this.wingTip);
    }

    public void renderWings(float f) {
        double d;
        double d2 = 1.0;
        double d3 = this.interpolate(this.mc.field_71439_g.field_70760_ar, this.mc.field_71439_g.field_70761_aq, f);
        GL11.glPushMatrix();
        GL11.glScaled((double)(-d2), (double)(-d2), (double)d2);
        GL11.glRotated((double)(180.0 + d3), 0.0, 1.0, 0.0);
        if (this.playerUsesFullHeight) {
            d = 1.45;
            {}
        } else {
            d = 1.25;
        }
        GL11.glTranslated(0.0, (double)(-d / d2), 0.0);
        GL11.glTranslated(0.0, 0.0, (double)(0.2 / d2));
        if (this.mc.field_71439_g.func_70093_af()) {
            GL11.glTranslated(0.0, (double)(0.125 / d2), 0.0);
        }
        if (((String)this.Wings.getColourType().get()).equals("Chroma")) {
            RenderUtils.glColor(ColorUtils.rainbow(), 255.0f);
            {}
        } else if (((String)this.Wings.getColourType().get()).equals("Custom")) {
            RenderUtils.glColor(new Color(this.Wings.getCR().get(), this.Wings.getCG().get(), this.Wings.getCB().get()), 255.0f);
            {}
        } else {
            GL11.glColor3f(1.0f, 1.0f, 1.0f);
        }
        this.mc.func_110434_K().func_110577_a(this.location);
        for (int i = 0; i < 2; ++i) {
            GL11.glEnable(2884);
            float f2 = (float)(System.currentTimeMillis() % 1000L) / 1000.0f * (float)Math.PI * 2.0f;
            this.wing.field_78795_f = (float)Math.toRadians(-80.0) - (float)Math.cos(f2) * 0.2f;
            this.wing.field_78796_g = (float)Math.toRadians(20.0) + (float)Math.sin(f2) * 0.4f;
            this.wing.field_78808_h = (float)Math.toRadians(20.0);
            this.wingTip.field_78808_h = -((float)(Math.sin(f2 + 2.0f) + 0.5)) * 0.75f;
            this.wing.func_78785_a(0.0625f);
            GL11.glScalef(-1.0f, 1.0f, 1.0f);
            if (i != 0) continue;
            GL11.glCullFace(1028);
            if (0 == 0) continue;
            return;
        }
        GL11.glCullFace(1029);
        GL11.glDisable(2884);
        GL11.glColor3f(255.0f, 255.0f, 255.0f);
        GL11.glPopMatrix();
    }

    public double interpolate(float f, float f2, float f3) {
        double d = (double)(f + (f2 - f) * f3) % 360.0;
        if (RenderWings.RsPhLYOGWnKwkpqzk(d, 0.0) < 0) {
            d += 360.0;
        }
        return d;
    }

    private static int RsPhLYOGWnKwkpqzk(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

