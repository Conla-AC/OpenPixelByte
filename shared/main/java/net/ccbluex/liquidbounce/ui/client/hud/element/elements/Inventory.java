/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.inventory.IInventory
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.util.IWrappedArray;
import net.ccbluex.liquidbounce.features.module.modules.color.Gident;
import net.ccbluex.liquidbounce.recovered.custom.BlurBuffer;
import net.ccbluex.liquidbounce.recovered.custom.VisualUtils;
import net.ccbluex.liquidbounce.recovered.custom.variant2.Palette;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.inventory.IInventory;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Inventory")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010*\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010+\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J \u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0002\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u001aH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Inventory;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "(DDF)V", "astolfoRainbowIndex", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "astolfoRainbowOffset", "astolfoclient", "blueValue", "blur", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "brightnessValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "colorModeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "distanceValue", "fontValue", "Lnet/ccbluex/liquidbounce/value/FontValue;", "gidentspeed", "gradientAmountValue", "greenValue", "inventoryRows", "", "lowerInv", "Lnet/minecraft/inventory/IInventory;", "mc1", "Lnet/minecraft/client/Minecraft;", "modeValue", "newRainbowIndex", "redValue", "saturationValue", "title", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "renderInventory1", "", "player", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityPlayerSP;", "renderInventory2", "renderInventory3", "renderItemStack", "stack", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "LiquidBounce"})
public final class Inventory
extends Element {
    public int inventoryRows;
    public final IInventory lowerInv = null;
    public final BoolValue blur;
    public final BoolValue title;
    public final ListValue modeValue;
    public final FloatValue brightnessValue;
    public final IntegerValue redValue;
    public final IntegerValue greenValue;
    public final IntegerValue blueValue;
    public final IntegerValue gidentspeed;
    public final IntegerValue newRainbowIndex;
    public final IntegerValue astolfoRainbowOffset;
    public final IntegerValue astolfoclient;
    public final IntegerValue astolfoRainbowIndex;
    public final FloatValue saturationValue;
    public final ListValue colorModeValue;
    public final IntegerValue distanceValue;
    public final IntegerValue gradientAmountValue;
    public FontValue fontValue;
    public Minecraft mc1;

    @Override
    @NotNull
    public Border drawElement() {
        float f = (float)this.getRenderX();
        float f2 = (float)this.getRenderY();
        String string = (String)this.colorModeValue.get();
        int n = new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue()).getRGB();
        if (((Boolean)this.blur.get()).booleanValue()) {
            GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
            GL11.glPushMatrix();
            BlurBuffer.blurArea(f + 7.0f, f2 + 18.0f, 166.0f, 70.0f);
            GL11.glPopMatrix();
            GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
        }
        String string2 = (String)this.modeValue.get();
        boolean bl = false;
        String string3 = string2;
        if (string3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string4 = string3.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
        string2 = string4;
        switch (string2) {
            case "default": {
                
                RenderUtils.drawRect(7.0f, 21.0f, 172.0f, 90.0f, new Color(20, 19, 18, 170).getRGB());
                {break;}
                
            }
        }
        double d = 163.0f;
        if (StringsKt.equals((String)this.modeValue.get(), "Default", true)) {
            RenderUtils.drawShadowWithCustomAlpha(7.0f, 21.0f, 165.0f, 68.0f, 200.0f);
            int n2 = ((Number)this.gradientAmountValue.get()).intValue();
            for (int i = 0; i < n2; ++i) {
                int n3;
                int n4;
                double d2 = (double)i / (double)((Number)this.gradientAmountValue.get()).intValue() * d;
                double d3 = (double)(i + 1) / (double)((Number)this.gradientAmountValue.get()).intValue() * d;
                double d4 = 8.0 + d2;
                double d5 = 8.0 + d3;
                if (StringsKt.equals(string, "Fade", true)) {
                    Color color = Palette.fade2(new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue()), i * ((Number)this.distanceValue.get()).intValue(), 1000);
                    Intrinsics.checkExpressionValueIsNotNull(color, "Palette.fade2(\n         \u2026                        )");
                    n4 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "Astolfo", true)) {
                    n4 = VisualUtils.Astolfo(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue(), ((Number)this.astolfoRainbowOffset.get()).intValue(), ((Number)this.astolfoRainbowIndex.get()).intValue(), ((Number)this.astolfoclient.get()).intValue());
                    {}
                } else if (StringsKt.equals(string, "Gident", true)) {
                    Color color = VisualUtils.getGradientOffset(new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue()), new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue(), 1), Math.abs((double)System.currentTimeMillis() / (double)((Number)Gident.gidentspeed.get()).intValue() + (double)(i * ((Number)this.distanceValue.get()).intValue())) / 10.0);
                    Intrinsics.checkExpressionValueIsNotNull(color, "VisualUtils.getGradientO\u2026                        )");
                    n4 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "NewRainbow", true)) {
                    n4 = VisualUtils.getRainbow(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.newRainbowIndex.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue());
                    {}
                } else {
                    n4 = n;
                }
                if (StringsKt.equals(string, "Fade", true)) {
                    Color color = Palette.fade2(new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue()), i * ((Number)this.distanceValue.get()).intValue(), 1000);
                    Intrinsics.checkExpressionValueIsNotNull(color, "Palette.fade2(\n         \u2026                        )");
                    n3 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "Astolfo", true)) {
                    n3 = VisualUtils.Astolfo(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue(), ((Number)this.astolfoRainbowOffset.get()).intValue(), ((Number)this.astolfoRainbowIndex.get()).intValue(), ((Number)this.astolfoclient.get()).intValue());
                    {}
                } else if (StringsKt.equals(string, "Gident", true)) {
                    Color color = VisualUtils.getGradientOffset(new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue()), new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue(), 1), Math.abs((double)System.currentTimeMillis() / (double)((Number)Gident.gidentspeed.get()).intValue() + (double)(i * ((Number)this.distanceValue.get()).intValue())) / 10.0);
                    Intrinsics.checkExpressionValueIsNotNull(color, "VisualUtils.getGradientO\u2026                        )");
                    n3 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "NewRainbow", true)) {
                    n3 = VisualUtils.getRainbow(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.newRainbowIndex.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue());
                    {}
                } else {
                    n3 = n;
                }
                RenderUtils.drawGradientSideways(d4, 20.0, d5, 21.0, n4, n3);
                if (4 >= 4) continue;
                return null;
            }
        }
        if (StringsKt.equals((String)this.modeValue.get(), "Shadow", true)) {
            RenderUtils.drawShadowWithCustomAlpha(7.0f, 18.0f, 166.0f, 70.0f, 255.0f);
        }
        if (((Boolean)this.title.get()).booleanValue()) {
            ((IFontRenderer)this.fontValue.get()).drawString("Inventory", 10, 23, new Color(0xFFFFFF).getRGB());
        }
        if (this.lowerInv != null) {
            this.inventoryRows = this.lowerInv.func_70302_i_();
        }
        this.renderInventory1(MinecraftInstance.mc.getThePlayer());
        this.renderInventory2(MinecraftInstance.mc.getThePlayer());
        this.renderInventory3(MinecraftInstance.mc.getThePlayer());
        return new Border(8.0f, (float)this.inventoryRows * 18.0f + 17.0f, 172.0f, 90.0f);
    }

    public final void renderInventory1(IEntityPlayerSP iEntityPlayerSP) {
        IItemStack iItemStack = null;
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        IWrappedArray<IItemStack> iWrappedArray = iEntityPlayerSP2.getInventory().getMainInventory();
        int n = 8;
        iWrappedArray = iEntityPlayerSP.getInventory().getMainInventory();
        int n2 = 17;
        for (int i = 9; i <= n2; ++i) {
            iItemStack = iWrappedArray.get(i);
            if (iItemStack != null) {
                this.renderItemStack(iItemStack, n, 30);
            }
            n += 18;
            if ((0x33 & (0x33 ^ -" ".length())) >= (0x14 & (0x14 ^ -" ".length()))) continue;
            return;
        }
    }

    public final void renderInventory2(IEntityPlayerSP iEntityPlayerSP) {
        IItemStack iItemStack = null;
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        IWrappedArray<IItemStack> iWrappedArray = iEntityPlayerSP2.getInventory().getMainInventory();
        int n = 8;
        iWrappedArray = iEntityPlayerSP.getInventory().getMainInventory();
        int n2 = 26;
        for (int i = 18; i <= n2; ++i) {
            iItemStack = iWrappedArray.get(i);
            if (iItemStack != null) {
                this.renderItemStack(iItemStack, n, 48);
            }
            n += 18;
            if (0 <= 0) continue;
            return;
        }
    }

    public final void renderInventory3(IEntityPlayerSP iEntityPlayerSP) {
        IItemStack iItemStack = null;
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        IWrappedArray<IItemStack> iWrappedArray = iEntityPlayerSP2.getInventory().getMainInventory();
        int n = 8;
        iWrappedArray = iEntityPlayerSP.getInventory().getMainInventory();
        int n2 = 35;
        for (int i = 27; i <= n2; ++i) {
            iItemStack = iWrappedArray.get(i);
            if (iItemStack != null) {
                this.renderItemStack(iItemStack, n, 66);
            }
            n += 18;
            if ("   ".length() != 0) continue;
            return;
        }
    }

    public final void renderItemStack(IItemStack iItemStack, int n, int n2) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        RenderHelper.func_74520_c();
        MinecraftInstance.mc.getRenderItem().renderItemAndEffectIntoGUI(iItemStack, n, n2);
        MinecraftInstance.mc.getRenderItem().renderItemOverlays(MinecraftInstance.mc.getFontRendererObj(), iItemStack, n, n2);
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }

    public Inventory(double d, double d2, float f) {
        super(d, d2, f, null, 8, null);
        this.blur = new BoolValue("Blur", true);
        this.title = new BoolValue("Title", false);
        this.modeValue = new ListValue("Background", new String[]{"Default", "Shadow"}, "Default");
        this.brightnessValue = new FloatValue("Brightness", 1.0f, 0.0f, 1.0f);
        this.redValue = new IntegerValue("Text-R", 255, 0, 255);
        this.greenValue = new IntegerValue("Text-G", 255, 0, 255);
        this.blueValue = new IntegerValue("Text-B", 255, 0, 255);
        this.gidentspeed = new IntegerValue("GidentSpeed", 100, 1, 1000);
        this.newRainbowIndex = new IntegerValue("NewRainbowOffset", 1, 1, 50);
        this.astolfoRainbowOffset = new IntegerValue("AstolfoOffset", 5, 1, 20);
        this.astolfoclient = new IntegerValue("AstolfoRange", 109, 1, 765);
        this.astolfoRainbowIndex = new IntegerValue("AstolfoIndex", 109, 1, 300);
        this.saturationValue = new FloatValue("Saturation", 0.9f, 0.0f, 1.0f);
        this.colorModeValue = new ListValue("Text-Color", new String[]{"Custom", "Rainbow", "Fade", "Astolfo", "NewRainbow", "Gident"}, "Custom");
        this.distanceValue = new IntegerValue("Distance", 0, 0, 400);
        this.gradientAmountValue = new IntegerValue("Gradient-Amount", 25, 1, 50);
        IFontRenderer iFontRenderer = Fonts.fontSFUI35;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.fontSFUI35");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.mc1 = Minecraft.func_71410_x();
    }

    public Inventory(double d, double d2, float f, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? -1.0 : d), (((n & 2) != 0) ? 121.0 : d2), (((n & 4) != 0) ? 1.0f : f));
    }

    public Inventory() {
        this(0.0, 0.0, 0.0f, 7, null);
    }
}

