/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="Crosshair", description="skid fdp", category=ModuleCategory.RENDER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/Crosshair;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "brightnessValue", "Lnet/ccbluex/liquidbounce/value/Value;", "", "colorAlphaValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "colorBlueValue", "", "colorGreenValue", "colorModeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "colorRedValue", "crosshairColor", "Ljava/awt/Color;", "getCrosshairColor", "()Ljava/awt/Color;", "dynamicValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "gapValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "hitMarkerValue", "saturationValue", "sizeValue", "widthValue", "onRender2D", "", "event", "Lnet/ccbluex/liquidbounce/event/Render2DEvent;", "LiquidBounce"})
public final class Crosshair
extends Module {
    public final ListValue colorModeValue = new ListValue("Color", new String[]{"Custom", "Slowly", "Rainbow"}, "Custom");
    public final Value<Integer> colorRedValue = new IntegerValue("Red", 255, 0, 255).displayable(new net.ccbluex.liquidbounce.features.module.modules.render.Crosshair$RecoveredAnonymous4(this));
    public final Value<Integer> colorGreenValue = new IntegerValue("Green", 255, 0, 255).displayable(new net.ccbluex.liquidbounce.features.module.modules.render.Crosshair$RecoveredAnonymous3(this));
    public final Value<Integer> colorBlueValue = new IntegerValue("Blue", 255, 0, 255).displayable(new net.ccbluex.liquidbounce.features.module.modules.render.Crosshair$RecoveredAnonymous5(this));
    public final IntegerValue colorAlphaValue = new IntegerValue("Alpha", 255, 0, 255);
    public final Value<Float> saturationValue = new FloatValue("Saturation", 1.0f, 0.0f, 1.0f).displayable(new net.ccbluex.liquidbounce.features.module.modules.render.Crosshair$RecoveredAnonymous2(this));
    public final Value<Float> brightnessValue = new FloatValue("Brightness", 1.0f, 0.0f, 1.0f).displayable(new net.ccbluex.liquidbounce.features.module.modules.render.Crosshair$RecoveredAnonymous1(this));
    public final FloatValue widthValue = new FloatValue("Width", 0.5f, 0.25f, 10.0f);
    public final FloatValue sizeValue = new FloatValue("Length", 7.0f, 0.25f, 15.0f);
    public final FloatValue gapValue = new FloatValue("Gap", 5.0f, 0.25f, 15.0f);
    public final BoolValue dynamicValue = new BoolValue("Dynamic", true);
    public final BoolValue hitMarkerValue = new BoolValue("HitMarker", true);

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        boolean bl;
        Intrinsics.checkParameterIsNotNull(render2DEvent, "event");
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        float f = ((Number)this.widthValue.get()).floatValue();
        float f2 = ((Number)this.sizeValue.get()).floatValue();
        float f3 = ((Number)this.gapValue.get()).floatValue();
        if (((Boolean)this.dynamicValue.get()).booleanValue() && MovementUtils.isMoving()) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        boolean bl2 = bl;
        GL11.glPushMatrix();
        float f4 = (float)scaledResolution.func_78326_a() / 2.0f - f;
        float f5 = (float)scaledResolution.func_78328_b() / 2.0f - f3 - f2;
        if (bl2) {
            n8 = 2;
            {}
        } else {
            n8 = 0;
        }
        float f6 = f5 - (float)n8;
        float f7 = (float)scaledResolution.func_78326_a() / 2.0f + 1.0f + f;
        float f8 = (float)scaledResolution.func_78328_b() / 2.0f - f3;
        if (bl2) {
            n7 = 2;
            {}
        } else {
            n7 = 0;
        }
        RenderUtils.drawBorderedRect(f4, f6, f7, f8 - (float)n7, 0.5f, new Color(0, 0, 0).getRGB(), this.getCrosshairColor().getRGB());
        float f9 = (float)scaledResolution.func_78326_a() / 2.0f - f;
        float f10 = (float)scaledResolution.func_78328_b() / 2.0f + f3 + 1.0f;
        if (bl2) {
            n6 = 2;
            {}
        } else {
            n6 = 0;
        }
        float f11 = f10 + (float)n6 - 0.15f;
        float f12 = (float)scaledResolution.func_78326_a() / 2.0f + 1.0f + f;
        float f13 = (float)scaledResolution.func_78328_b() / 2.0f + 1.0f + f3 + f2;
        if (bl2) {
            n5 = 2;
            {}
        } else {
            n5 = 0;
        }
        RenderUtils.drawBorderedRect(f9, f11, f12, f13 + (float)n5 - 0.15f, 0.5f, new Color(0, 0, 0).getRGB(), this.getCrosshairColor().getRGB());
        float f14 = (float)scaledResolution.func_78326_a() / 2.0f - f3 - f2;
        if (bl2) {
            n4 = 2;
            {}
        } else {
            n4 = 0;
        }
        float f15 = f14 - (float)n4 + 0.15f;
        float f16 = (float)scaledResolution.func_78328_b() / 2.0f - f;
        float f17 = (float)scaledResolution.func_78326_a() / 2.0f - f3;
        if (bl2) {
            n3 = 2;
            {}
        } else {
            n3 = 0;
        }
        RenderUtils.drawBorderedRect(f15, f16, f17 - (float)n3 + 0.15f, (float)(scaledResolution.func_78328_b() / 2) + 1.0f + f, 0.5f, new Color(0, 0, 0).getRGB(), this.getCrosshairColor().getRGB());
        float f18 = (float)scaledResolution.func_78326_a() / 2.0f + 1.0f + f3;
        if (bl2) {
            n2 = 2;
            {}
        } else {
            n2 = 0;
        }
        float f19 = f18 + (float)n2;
        float f20 = (float)scaledResolution.func_78328_b() / 2.0f - f;
        float f21 = (float)scaledResolution.func_78326_a() / 2.0f + f2 + f3 + 1.0f;
        if (bl2) {
            n = 2;
            {}
        } else {
            n = 0;
        }
        RenderUtils.drawBorderedRect(f19, f20, f21 + (float)n, (float)(scaledResolution.func_78328_b() / 2) + 1.0f + f, 0.5f, new Color(0, 0, 0).getRGB(), this.getCrosshairColor().getRGB());
        GL11.glPopMatrix();
        GlStateManager.func_179117_G();
        IEntityLivingBase iEntityLivingBase = LiquidBounce.INSTANCE.getCombatManager().getTarget();
        if (((Boolean)this.hitMarkerValue.get()).booleanValue() && iEntityLivingBase != null && iEntityLivingBase.getHurtTime() > 0) {
            GL11.glPushMatrix();
            GlStateManager.func_179147_l();
            GlStateManager.func_179090_x();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, (float)((float)iEntityLivingBase.getHurtTime() / (float)iEntityLivingBase.getHurtTime()));
            GL11.glEnable(2848);
            GL11.glLineWidth(1.0f);
            GL11.glBegin(3);
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f + f3), (float)((float)scaledResolution.func_78328_b() / 2.0f + f3));
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f + f3 + f2), (float)((float)scaledResolution.func_78328_b() / 2.0f + f3 + f2));
            GL11.glEnd();
            GL11.glBegin(3);
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f - f3), (float)((float)scaledResolution.func_78328_b() / 2.0f - f3));
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f - f3 - f2), (float)((float)scaledResolution.func_78328_b() / 2.0f - f3 - f2));
            GL11.glEnd();
            GL11.glBegin(3);
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f - f3), (float)((float)scaledResolution.func_78328_b() / 2.0f + f3));
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f - f3 - f2), (float)((float)scaledResolution.func_78328_b() / 2.0f + f3 + f2));
            GL11.glEnd();
            GL11.glBegin(3);
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f + f3), (float)((float)scaledResolution.func_78328_b() / 2.0f - f3));
            GL11.glVertex2f((float)((float)scaledResolution.func_78326_a() / 2.0f + f3 + f2), (float)((float)scaledResolution.func_78328_b() / 2.0f - f3 - f2));
            GL11.glEnd();
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GL11.glPopMatrix();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Color getCrosshairColor() {
        Color color;
        String string = (String)this.colorModeValue.get();
        boolean bl = false;
        String string2 = string;
        if (string2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string3 = string2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
        switch (string3) {
            case "custom": {
                color = new Color(((Number)this.colorRedValue.get()).intValue(), ((Number)this.colorGreenValue.get()).intValue(), ((Number)this.colorBlueValue.get()).intValue(), ((Number)this.colorAlphaValue.get()).intValue());
                return color;
            }
            case "slowly": {
                color = ColorUtils.INSTANCE.reAlpha(ColorUtils.slowlyRainbow(System.nanoTime(), 0, ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue()), ((Number)this.colorAlphaValue.get()).intValue());
                if (-"  ".length() <= 0) return color;
                return null;
            }
            case "rainbow": {
                color = ColorUtils.INSTANCE.rainbowWithAlpha(((Number)this.colorAlphaValue.get()).intValue());
                if ((0x12 & (0x12 ^ -" ".length())) == 0) return color;
                return null;
            }
        }
        Color color2 = Color.WHITE;
        color = color2;
        Intrinsics.checkExpressionValueIsNotNull(color2, "Color.WHITE");
        return color;
    }

    public static net.ccbluex.liquidbounce.value.ListValue access$getColorModeValue$p(net.ccbluex.liquidbounce.features.module.modules.render.Crosshair arg0) {
        return arg0.colorModeValue;
    }
}

