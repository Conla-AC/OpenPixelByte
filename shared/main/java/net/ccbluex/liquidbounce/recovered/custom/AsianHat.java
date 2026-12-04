/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.AxisAlignedBB
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.color.Gident;
import net.ccbluex.liquidbounce.recovered.custom.VisualUtils;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="AsianHat", description="Yep. China Hat.", category=ModuleCategory.RENDER)
public class AsianHat
extends Module {
    public final ListValue colorModeValue = new ListValue("Color", new String[]{"Custom", "Rainbow", "Sky", "LiquidSlowly", "Fade", "Gident"}, "Custom");
    public final IntegerValue colorRedValue = new IntegerValue("Red", 255, 0, 255);
    public final IntegerValue colorGreenValue = new IntegerValue("Green", 255, 0, 255);
    public final IntegerValue colorBlueValue = new IntegerValue("Blue", 255, 0, 255);
    public final IntegerValue colorAlphaValue = new IntegerValue("Alpha", 255, 0, 255);
    public final IntegerValue colorEndAlphaValue = new IntegerValue("EndAlpha", 255, 0, 255);
    public final FloatValue saturationValue = new FloatValue("Saturation", 1.0f, 0.0f, 1.0f);
    public final FloatValue brightnessValue = new FloatValue("Brightness", 1.0f, 0.0f, 1.0f);
    public final IntegerValue mixerSecondsValue = new IntegerValue("Seconds", 2, 1, 10);
    public final IntegerValue spaceValue = new IntegerValue("Color-Space", 0, 0, 100);
    public final BoolValue noFirstPerson = new BoolValue("NoFirstPerson", true);
    public final BoolValue hatBorder = new BoolValue("HatBorder", true);
    public final IntegerValue borderAlphaValue = new IntegerValue("BorderAlpha", 255, 0, 255);
    public final FloatValue borderWidthValue = new FloatValue("BorderWidth", 1.0f, 0.1f, 4.0f);
    public final List<double[]> positions = new ArrayList<double[]>();
    public double lastRadius = 0.0;

    public void checkPosition(double d) {
        if (AsianHat.hDDXbzQQIFfnqrlM(d, this.lastRadius) != 0) {
            this.positions.clear();
            for (int i = 0; i <= 360; ++i) {
                this.positions.add(new double[]{-Math.sin((double)i * Math.PI / 180.0) * d, Math.cos((double)i * Math.PI / 180.0) * d});
                if ((4 & (4 ^ -" ".length())) == 0) continue;
                return;
            }
        }
        this.lastRadius = d;
    }

    @EventTarget
    public void onRender3D(Render3DEvent render3DEvent) {
        float f;
        float f2;
        EntityPlayerSP entityPlayerSP = AsianHat.mc2.field_71439_g;
        if (entityPlayerSP == null || ((Boolean)this.noFirstPerson.get()).booleanValue() && AsianHat.mc2.field_71474_y.field_74320_O == 0) {
            return;
        }
        AxisAlignedBB axisAlignedBB = entityPlayerSP.func_174813_aQ();
        double d = axisAlignedBB.field_72336_d - axisAlignedBB.field_72340_a;
        double d2 = axisAlignedBB.field_72337_e - axisAlignedBB.field_72338_b;
        double d3 = entityPlayerSP.field_70142_S + (entityPlayerSP.field_70165_t - entityPlayerSP.field_70142_S) * (double)AsianHat.mc2.field_71428_T.field_194147_b;
        double d4 = entityPlayerSP.field_70137_T + (entityPlayerSP.field_70163_u - entityPlayerSP.field_70137_T) * (double)AsianHat.mc2.field_71428_T.field_194147_b;
        double d5 = entityPlayerSP.field_70136_U + (entityPlayerSP.field_70161_v - entityPlayerSP.field_70136_U) * (double)AsianHat.mc2.field_71428_T.field_194147_b;
        Color color = this.getColor((Entity)entityPlayerSP, 0);
        float f3 = (float)color.getRed() / 255.0f;
        float f4 = (float)color.getGreen() / 255.0f;
        float f5 = (float)color.getBlue() / 255.0f;
        float f6 = (float)((Integer)this.colorAlphaValue.get()).intValue() / 255.0f;
        float f7 = (float)((Integer)this.colorEndAlphaValue.get()).intValue() / 255.0f;
        float f8 = render3DEvent.getPartialTicks();
        double d6 = -mc.getRenderManager().getViewerPosX();
        double d7 = -mc.getRenderManager().getViewerPosY();
        double d8 = -mc.getRenderManager().getViewerPosZ();
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        this.checkPosition(d);
        AsianHat.pre3D();
        bufferBuilder.func_181668_a(9, DefaultVertexFormats.field_181706_f);
        bufferBuilder.func_181662_b(d6 + d3, d7 + d4 + d2 + 0.3, d8 + d5).func_181666_a(f3, f4, f5, f6).func_181675_d();
        int n = 0;
        for (double[] object : this.positions) {
            double dArray = d3 + object[0];
            double d9 = d5 + object[1];
            if ((Integer)this.spaceValue.get() > 0 && !((String)this.colorModeValue.get()).equalsIgnoreCase("Custom")) {
                Color color2 = this.getColor((Entity)entityPlayerSP, n * (Integer)this.spaceValue.get());
                float color3 = (float)color2.getRed() / 255.0f;
                f2 = (float)color2.getGreen() / 255.0f;
                f = (float)color2.getBlue() / 255.0f;
                bufferBuilder.func_181662_b(d6 + dArray, d7 + d4 + d2, d8 + d9).func_181666_a(color3, f2, f, f7).func_181675_d();
                {}
            } else {
                bufferBuilder.func_181662_b(d6 + dArray, d7 + d4 + d2, d8 + d9).func_181666_a(f3, f4, f5, f7).func_181675_d();
            }
            ++n;
            if ("   ".length() > 0) continue;
            return;
        }
        bufferBuilder.func_181662_b(d6 + d3, d7 + d4 + d2 + 0.3, d8 + d5).func_181666_a(f3, f4, f5, f6).func_181675_d();
        tessellator.func_78381_a();
        if (((Boolean)this.hatBorder.get()).booleanValue()) {
            float f10 = (float)((Integer)this.borderAlphaValue.get()).intValue() / 255.0f;
            GL11.glLineWidth((float)((Float)this.borderWidthValue.get()).floatValue());
            bufferBuilder.func_181668_a(2, DefaultVertexFormats.field_181706_f);
            n = 0;
            for (double[] dArray : this.positions) {
                double d10 = d3 + dArray[0];
                double d11 = d5 + dArray[1];
                if ((Integer)this.spaceValue.get() > 0 && !((String)this.colorModeValue.get()).equalsIgnoreCase("Custom")) {
                    Color color3 = this.getColor((Entity)entityPlayerSP, n * (Integer)this.spaceValue.get());
                    f2 = (float)color3.getRed() / 255.0f;
                    f = (float)color3.getGreen() / 255.0f;
                    float f9 = (float)color3.getBlue() / 255.0f;
                    bufferBuilder.func_181662_b(d6 + d10, d7 + d4 + d2, d8 + d11).func_181666_a(f2, f, f9, f10).func_181675_d();
                    {}
                } else {
                    bufferBuilder.func_181662_b(d6 + d10, d7 + d4 + d2, d8 + d11).func_181666_a(f3, f4, f5, f10).func_181675_d();
                }
                ++n;
                if ((0x11 & (0x11 ^ -" ".length())) == 0) continue;
                return;
            }
            tessellator.func_78381_a();
        }
        AsianHat.post3D();
    }

    public final Color getColor(Entity entity, int n) {
        String string = (String)this.colorModeValue.get();
        int n2 = -1;
        switch (string) {
            case "Gident": {
                
                n2 = 0;
                {break;}
                
            }
            case "Custom": {
                
                n2 = 1;
                {break;}
                
            }
            case "Rainbow": {
                
                n2 = 2;
                {break;}
                
            }
            case "Sky": {
                
                n2 = 3;
                {break;}
                
            }
            case "LiquidSlowly": {
                
                n2 = 4;
            }
        }
        switch (n2) {
            case 0: {
                return VisualUtils.getGradientOffset(new Color((Integer)Gident.redValue.get(), (Integer)Gident.greenValue.get(), (Integer)Gident.blueValue.get()), new Color((Integer)Gident.redValue2.get(), (Integer)Gident.greenValue2.get(), (Integer)Gident.blueValue2.get()), (float)n * 16.39f);
            }
            case 1: {
                return new Color((Integer)this.colorRedValue.get(), (Integer)this.colorGreenValue.get(), (Integer)this.colorBlueValue.get());
            }
            case 2: {
                return new Color(RenderUtils.getRainbowOpaque((Integer)this.mixerSecondsValue.get(), ((Float)this.saturationValue.get()).floatValue(), ((Float)this.brightnessValue.get()).floatValue(), n));
            }
            case 3: {
                return RenderUtils.skyRainbow(n, ((Float)this.saturationValue.get()).floatValue(), ((Float)this.brightnessValue.get()).floatValue());
            }
            case 4: {
                return ColorUtils.LiquidSlowly(System.nanoTime(), n, ((Float)this.saturationValue.get()).floatValue(), ((Float)this.brightnessValue.get()).floatValue());
            }
        }
        return ColorUtils.fade(new Color((Integer)this.colorRedValue.get(), (Integer)this.colorGreenValue.get(), (Integer)this.colorBlueValue.get()), n, 100);
    }

    public static void pre3D() {
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glShadeModel(7425);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDisable(2896);
        GL11.glDepthMask((boolean)false);
        GL11.glHint(3154, 4354);
        GL11.glDisable(2884);
    }

    public static void post3D() {
        GL11.glDepthMask((boolean)true);
        GL11.glEnable(2929);
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private static int hDDXbzQQIFfnqrlM(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

