/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.utils.ColorUtils2;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.color.Gident;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.recovered.custom.BlurBuffer;
import net.ccbluex.liquidbounce.recovered.custom.VisualUtils;
import net.ccbluex.liquidbounce.recovered.custom.variant2.Palette;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.InfosUtils.Recorder;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Text;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.ServerUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="GameInfo")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0006\u00101\u001a\u00020\u0003J\b\u00102\u001a\u000203H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u000e\u0010(\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/GameInfo;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "(DDF)V", "DATE_FORMAT", "Ljava/text/SimpleDateFormat;", "GameInfo", "Lnet/ccbluex/liquidbounce/value/ListValue;", "GameInfoRows", "", "RectA", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "alphaValue", "astolfoRainbowIndex", "astolfoRainbowOffset", "astolfoclient", "bgalphaValue", "bgblueValue", "bggreenValue", "bgredValue", "blueValue", "blur", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "blurValue", "getBlurValue", "()Lnet/ccbluex/liquidbounce/value/BoolValue;", "brightnessValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "colorModeValue", "distanceValue", "fontValue", "Lnet/ccbluex/liquidbounce/value/FontValue;", "gradientAmountValue", "greenValue", "lineValue", "getLineValue", "newRainbowIndex", "radiusValue", "raduiValue", "redValue", "saturationValue", "textblueValue", "textblueae", "textgreenValue", "textredValue", "calculateBPS", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "LiquidBounce"})
public final class GameInfo
extends Element {
    public final ListValue GameInfo;
    public final IntegerValue alphaValue;
    public final IntegerValue raduiValue;
    public final BoolValue blur;
    public final IntegerValue RectA;
    public final IntegerValue textredValue;
    public final IntegerValue textgreenValue;
    public final IntegerValue textblueValue;
    public final IntegerValue textblueae;
    public final FloatValue brightnessValue;
    public final IntegerValue redValue;
    public final IntegerValue greenValue;
    public final IntegerValue blueValue;
    public final FloatValue radiusValue;
    public final IntegerValue bgredValue;
    public final IntegerValue bggreenValue;
    public final IntegerValue bgblueValue;
    public final IntegerValue bgalphaValue;
    @NotNull
    public final BoolValue blurValue;
    @NotNull
    public final BoolValue lineValue;
    public final IntegerValue newRainbowIndex;
    public final IntegerValue astolfoRainbowOffset;
    public final IntegerValue astolfoclient;
    public final IntegerValue astolfoRainbowIndex;
    public final FloatValue saturationValue;
    public final ListValue colorModeValue;
    public final IntegerValue distanceValue;
    public final IntegerValue gradientAmountValue;
    public FontValue fontValue;
    public int GameInfoRows;
    public final SimpleDateFormat DATE_FORMAT;

    @NotNull
    public final BoolValue getBlurValue() {
        return this.blurValue;
    }

    @NotNull
    public final BoolValue getLineValue() {
        return this.lineValue;
    }

    @Override
    @NotNull
    public Border drawElement() {
        int n;
        IFontRenderer iFontRenderer = Fonts.flux;
        int n2 = Fonts.font40.getFontHeight();
        float f = (float)this.getRenderX();
        float f2 = (float)this.getRenderY();
        double d = 163.0f;
        String string = (String)this.colorModeValue.get();
        int n3 = new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue(), 192).getRGB();
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        if (StringsKt.equals((String)this.GameInfo.get(), "Default", true)) {
            n4 += 0;
            n5 += this.GameInfoRows * 18 + 12;
            n6 += 176;
            n7 += 78;
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea(f, f2 + 8.0f, 176.0f, 70.0f);
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            RenderUtils.drawRect(0.0f, (float)this.GameInfoRows * 18.0f + 25.0f, 176.0f, 80.0f, new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue(), 0).getRGB());
            RenderUtils.drawShadowWithCustomAlpha(0.0f, 12.5f, 176.0f, 64.0f, 255.0f);
            RenderUtils.drawRect(0.0f, 11.0f, 176.0f, 77.0f, new Color(20, 19, 18, 170).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Session Info", 3, this.GameInfoRows * 18 + 14, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("FPS:" + Minecraft.func_175610_ah(), 7, this.GameInfoRows * 18 + 26, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Ping:" + String.valueOf(EntityUtils.INSTANCE.getPing((EntityPlayer)MinecraftInstance.mc2.field_71439_g)), 7, this.GameInfoRows * 18 + 36, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            IFontRenderer iFontRenderer2 = (IFontRenderer)this.fontValue.get();
            StringBuilder stringBuilder = new StringBuilder().append("X:");
            DecimalFormat decimalFormat = Text.Companion.getDECIMAL_FORMAT();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            StringBuilder stringBuilder2 = stringBuilder.append(decimalFormat.format(iEntityPlayerSP.getPosX())).append(" ").append("Y:");
            DecimalFormat decimalFormat2 = Text.Companion.getDECIMAL_FORMAT();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            StringBuilder stringBuilder3 = stringBuilder2.append(decimalFormat2.format(iEntityPlayerSP2.getPosY())).append(" ").append("Z:");
            DecimalFormat decimalFormat3 = Text.Companion.getDECIMAL_FORMAT();
            IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP3 == null) {
                Intrinsics.throwNpe();
            }
            iFontRenderer2.drawStringWithShadow(stringBuilder3.append(decimalFormat3.format(iEntityPlayerSP3.getPosZ())).toString(), 7, this.GameInfoRows * 18 + 47, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("ServerIP:" + ServerUtils.getRemoteIp(), 7, this.GameInfoRows * 18 + 56, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Kills:" + Recorder.INSTANCE.getKillCounts(), 7, this.GameInfoRows * 18 + 68, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            n = ((Number)this.gradientAmountValue.get()).intValue();
            for (int i = 0; i < n; ++i) {
                int n8;
                int n9;
                double d2 = (double)i / (double)((Number)this.gradientAmountValue.get()).intValue() * d;
                double d3 = (double)(i + 1) / (double)((Number)this.gradientAmountValue.get()).intValue() * d;
                double d4 = 8.0 + d2 - 8.0;
                double d5 = 8.0 + d3 + 5.0;
                if (StringsKt.equals(string, "Fade", true)) {
                    Color color = Palette.fade2(new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue()), i * ((Number)this.distanceValue.get()).intValue(), 1000);
                    Intrinsics.checkExpressionValueIsNotNull(color, "Palette.fade2(\n         \u2026                        )");
                    n9 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "Astolfo", true)) {
                    n9 = VisualUtils.Astolfo(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue(), ((Number)this.astolfoRainbowOffset.get()).intValue(), ((Number)this.astolfoRainbowIndex.get()).intValue(), ((Number)this.astolfoclient.get()).intValue());
                    {}
                } else if (StringsKt.equals(string, "Gident", true)) {
                    Color color = VisualUtils.getGradientOffset(new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue()), new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue(), 1), Math.abs((double)System.currentTimeMillis() / (double)((Number)Gident.gidentspeed.get()).intValue() + (double)(i * ((Number)this.distanceValue.get()).intValue())) / 10.0);
                    Intrinsics.checkExpressionValueIsNotNull(color, "VisualUtils.getGradientO\u2026                        )");
                    n9 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "NewRainbow", true)) {
                    n9 = VisualUtils.getRainbow(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.newRainbowIndex.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue());
                    {}
                } else {
                    n9 = n3;
                }
                if (StringsKt.equals(string, "Fade", true)) {
                    Color color = Palette.fade2(new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue()), i * ((Number)this.distanceValue.get()).intValue(), 1000);
                    Intrinsics.checkExpressionValueIsNotNull(color, "Palette.fade2(\n         \u2026                        )");
                    n8 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "Astolfo", true)) {
                    n8 = VisualUtils.Astolfo(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue(), ((Number)this.astolfoRainbowOffset.get()).intValue(), ((Number)this.astolfoRainbowIndex.get()).intValue(), ((Number)this.astolfoclient.get()).intValue());
                    {}
                } else if (StringsKt.equals(string, "Gident", true)) {
                    Color color = VisualUtils.getGradientOffset(new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue()), new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue(), 1), Math.abs((double)System.currentTimeMillis() / (double)((Number)Gident.gidentspeed.get()).intValue() + (double)(i * ((Number)this.distanceValue.get()).intValue())) / 10.0);
                    Intrinsics.checkExpressionValueIsNotNull(color, "VisualUtils.getGradientO\u2026                        )");
                    n8 = color.getRGB();
                    {}
                } else if (StringsKt.equals(string, "NewRainbow", true)) {
                    n8 = VisualUtils.getRainbow(i * ((Number)this.distanceValue.get()).intValue(), ((Number)this.newRainbowIndex.get()).intValue(), ((Number)this.saturationValue.get()).floatValue(), ((Number)this.brightnessValue.get()).floatValue());
                    {}
                } else {
                    n8 = n3;
                }
                RenderUtils.drawGradientSideways(d4, 10.0, d5, 11.0, n9, n8);
                if (" ".length() <= " ".length()) continue;
                return null;
            }
        }
        if (StringsKt.equals((String)this.GameInfo.get(), "Flux", true)) {
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurRoundArea(f, f2 + 10.0f, 120.0f, 65.0f, 7);
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            n4 += 0;
            n5 += this.GameInfoRows * 18 + 12;
            n6 += 150;
            n7 += 80;
            RenderUtils.drawCircleRect(0.0f, 10.0f, 120.0f, 75.0f, 7.0f, new Color(0, 0, 0, 120).getRGB());
            Fonts.flux.drawString("F", 5.0f, 16.0f, -1);
            Fonts.font35.drawString("Play Time: " + this.DATE_FORMAT.format(new Date(System.currentTimeMillis() - Recorder.INSTANCE.getStartTime() - 28800000L)), 20.0f, 15.0f, -1);
            Fonts.flux.drawString("G", 5.0f, 31.0f, -1);
            Fonts.font35.drawString("Kills: " + Recorder.INSTANCE.getKillCounts(), 20.0f, 30.0f, -1);
            Fonts.flux.drawString("H", 5.0f, 46.0f, -1);
            Fonts.font35.drawString("Win / Total: " + Recorder.INSTANCE.getWin() + " / " + Recorder.INSTANCE.getTotalPlayed(), 20.0f, 45.0f, -1);
            Fonts.flux.drawString("I", 5.0f, 61.0f, -1);
            StringBuilder stringBuilder = new StringBuilder().append("Speed:");
            EntityPlayerSP entityPlayerSP = MinecraftInstance.mc2.field_71439_g;
            Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP, "mc2.player");
            Fonts.font35.drawString(stringBuilder.append(MovementUtils.INSTANCE.getBlockSpeed((EntityLivingBase)entityPlayerSP)).append("/bps").toString(), 20.0f, 60.0f, -1);
        }
        if (StringsKt.equals((String)this.GameInfo.get(), "Shadow", true)) {
            n4 += 0;
            n5 += this.GameInfoRows * 18 + 12;
            n6 += 176;
            n7 += 80;
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea(f, f2 + 11.0f, 176.0f, 70.0f);
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Session Info", 3, this.GameInfoRows * 18 + 14, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("FPS:" + Minecraft.func_175610_ah(), 7, this.GameInfoRows * 18 + 26, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Ping:" + String.valueOf(EntityUtils.INSTANCE.getPing((EntityPlayer)MinecraftInstance.mc2.field_71439_g)), 7, this.GameInfoRows * 18 + 36, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            IFontRenderer iFontRenderer3 = (IFontRenderer)this.fontValue.get();
            StringBuilder stringBuilder = new StringBuilder().append("X:");
            DecimalFormat decimalFormat = Text.Companion.getDECIMAL_FORMAT();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            StringBuilder stringBuilder4 = stringBuilder.append(decimalFormat.format(iEntityPlayerSP.getPosX())).append(" ").append("Y:");
            DecimalFormat decimalFormat4 = Text.Companion.getDECIMAL_FORMAT();
            IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP4 == null) {
                Intrinsics.throwNpe();
            }
            StringBuilder stringBuilder5 = stringBuilder4.append(decimalFormat4.format(iEntityPlayerSP4.getPosY())).append(" ").append("Z:");
            DecimalFormat decimalFormat5 = Text.Companion.getDECIMAL_FORMAT();
            IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP5 == null) {
                Intrinsics.throwNpe();
            }
            iFontRenderer3.drawStringWithShadow(stringBuilder5.append(decimalFormat5.format(iEntityPlayerSP5.getPosZ())).toString(), 7, this.GameInfoRows * 18 + 47, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("ServerIP:" + ServerUtils.getRemoteIp(), 7, this.GameInfoRows * 18 + 56, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), ((Number)this.textblueae.get()).intValue()).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Kills:" + Recorder.INSTANCE.getKillCounts(), 7, this.GameInfoRows * 18 + 68, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            RenderUtils.drawRect(0.0f, (float)this.GameInfoRows * 18.0f + 25.0f, 176.0f, 80.0f, new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue(), 0).getRGB());
            RenderUtils.drawShadowWithCustomAlpha(0.0f, 11.0f, 176.0f, 70.0f, 255.0f);
            new Border(0.0f, (float)this.GameInfoRows * 18.0f + 12.0f, 176.0f, 80.0f);
        }
        if (StringsKt.equals((String)this.GameInfo.get(), "Old", true)) {
            n4 += 0;
            n5 += this.GameInfoRows * 18 + 12;
            n6 += 150;
            n7 += 80;
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea((float)this.getRenderX(), (float)this.getRenderY() + 8.0f, 156.0f, 78.0f);
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            RenderUtils.drawShadowWithCustomAlpha(0.0f, 8.0f, 155.0f, 76.0f, 200.0f);
            RenderUtils.drawRect(0.0f, 8.0f, 156.0f, 85.0f, new Color(41, 41, 41, ((Number)this.RectA.get()).intValue()).getRGB());
            iFontRenderer.drawString("c", 47.0f, 2.5f + (float)n2 + 6.0f, n3);
            Fonts.bold35.drawStringWithShadow("Session Info", (int)(50.0f + (float)iFontRenderer.getStringWidth("u")), (int)((float)this.GameInfoRows * 18.0f + 16.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            StringBuilder stringBuilder = new StringBuilder().append("Speed: ");
            EntityPlayerSP entityPlayerSP = MinecraftInstance.mc2.field_71439_g;
            Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP, "mc2.player");
            Fonts.bold30.drawStringWithShadow(stringBuilder.append(MovementUtils.INSTANCE.getBlockSpeed((EntityLivingBase)entityPlayerSP)).toString(), (int)(5.0f + (float)iFontRenderer.getStringWidth("b")), (int)((float)this.GameInfoRows * 20.0f + 30.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            Fonts.bold30.drawStringWithShadow("FPS: " + Minecraft.func_175610_ah(), (int)(5.0f + (float)iFontRenderer.getStringWidth("e")), (int)((float)this.GameInfoRows * 20.0f + 43.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            Fonts.bold30.drawStringWithShadow("Kills: " + Recorder.INSTANCE.getKillCounts(), (int)(5.0f + (float)iFontRenderer.getStringWidth("G")), (int)((float)this.GameInfoRows * 20.0f + 54.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            Fonts.bold30.drawStringWithShadow("Played Time: " + this.DATE_FORMAT.format(new Date(System.currentTimeMillis() - Recorder.INSTANCE.getStartTime() - 28800000L)), (int)(5.0f + (float)iFontRenderer.getStringWidth("G")), (int)((float)this.GameInfoRows * 20.0f + 66.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
        }
        if (StringsKt.equals((String)this.GameInfo.get(), "LoseLine", true)) {
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea(f, f2 + 10.5f, 150.0f, 70.0f);
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            n4 += 0;
            n5 += this.GameInfoRows * 18 + 12;
            n6 += 150;
            n7 += 80;
            RenderUtils.drawShadowWithCustomAlpha(0.0f, 10.5f, 150.0f, 70.0f, 200.0f);
            RenderUtils.drawRect(0.0f, 11.0f, 150.0f, 12.0f, ColorUtils2.hslRainbow$default(10, 0.0f, 0.0f, 30, 0, 0.0f, 0.0f, 118, null).getRGB());
            RenderUtils.drawRect(0.0f, (float)this.GameInfoRows * 18.0f + 12.0f, 150.0f, (float)this.GameInfoRows * 18.0f + 25.0f, new Color(0, 0, 0, 100).getRGB());
            RenderUtils.drawRect(0.0f, (float)this.GameInfoRows * 18.0f + 25.0f, 150.0f, 80.0f, new Color(0, 0, 0, 100).getRGB());
            iFontRenderer.drawString("c", 3.0f, 2.5f + (float)n2 + 6.0f, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            iFontRenderer.drawString("m", 3.0f, 15.9f + (float)n2 + 6.0f, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            iFontRenderer.drawString("f", 3.0f, 28.5f + (float)n2 + 6.0f, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            iFontRenderer.drawString("a", 3.0f, 39.5f + (float)n2 + 6.0f, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            iFontRenderer.drawString("x", 3.0f, 52.0f + (float)n2 + 6.0f, new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Session Info", (int)(5.0f + (float)iFontRenderer.getStringWidth("u")), (int)((float)this.GameInfoRows * 18.0f + 16.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("BPS: " + this.calculateBPS(), (int)(5.0f + (float)iFontRenderer.getStringWidth("b")), (int)((float)this.GameInfoRows * 18.0f + 30.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("FPS: " + Minecraft.func_175610_ah(), (int)(5.0f + (float)iFontRenderer.getStringWidth("e")), (int)((float)this.GameInfoRows * 18.0f + 43.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Kills: " + Recorder.INSTANCE.getKillCounts(), (int)(5.0f + (float)iFontRenderer.getStringWidth("G")), (int)((float)this.GameInfoRows * 18.0f + 54.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
            ((IFontRenderer)this.fontValue.get()).drawStringWithShadow("Played Time: " + this.DATE_FORMAT.format(new Date(System.currentTimeMillis() - Recorder.INSTANCE.getStartTime() - 28800000L)), (int)(5.0f + (float)iFontRenderer.getStringWidth("G")), (int)((float)this.GameInfoRows * 18.0f + 66.0f), new Color(((Number)this.textredValue.get()).intValue(), ((Number)this.textgreenValue.get()).intValue(), ((Number)this.textblueValue.get()).intValue(), 255).getRGB());
        }
        if (StringsKt.equals((String)this.GameInfo.get(), "Normal", true)) {
            IFontRenderer iFontRenderer4 = (IFontRenderer)this.fontValue.get();
            n = iFontRenderer4.getFontHeight() * 5 + 11;
            int n10 = 140;
            n4 += -2;
            n5 += -2;
            n6 += n10;
            n7 += n;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            if (((Boolean)this.blurValue.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                GL11.glPushMatrix();
                BlurBuffer.blurRoundArea((float)this.getRenderX(), (float)this.getRenderY(), n10, n, (int)((Number)this.radiusValue.get()).floatValue());
                GL11.glPopMatrix();
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            RenderUtils.drawShadowWithCustomAlpha(-2.0f, -2.0f, n10 + 2, n + 2, 255.0f);
            RenderUtils.drawRoundedRect(-2.0f, -2.0f, (float)n10, (float)n, (int)((Number)this.radiusValue.get()).floatValue(), new Color(((Number)this.bgredValue.get()).intValue(), ((Number)this.bggreenValue.get()).intValue(), ((Number)this.bgblueValue.get()).intValue(), ((Number)this.bgalphaValue.get()).intValue()).getRGB());
            if (((Boolean)this.lineValue.get()).booleanValue()) {
                Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(HUD.class);
                if (module == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
                }
                HUD hUD = (HUD)module;
                RenderUtils.drawGradientSideways(2.44, (double)iFontRenderer4.getFontHeight() + 2.5 + 0.0, 135.55999994277954, (double)iFontRenderer4.getFontHeight() + 2.5 + (double)1.16f, new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue()).getRGB(), new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue()).getRGB());
            }
            float f3 = (float)n10 / 2.0f;
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
            iFontRenderer4.drawCenteredString("Session Info", f3, 3.0f, color.getRGB(), true);
            String string2 = "Play Time: " + simpleDateFormat.format(new Date(System.currentTimeMillis() - Recorder.INSTANCE.getStartTime() - 28800000L));
            int n11 = (int)((float)iFontRenderer4.getFontHeight() + 8.0f);
            Color color2 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color2, "Color.WHITE");
            iFontRenderer4.drawStringWithShadow(string2, 2, n11, color2.getRGB());
            String string3 = "Players Killed: " + Recorder.INSTANCE.getKillCounts();
            int n12 = (int)((float)(iFontRenderer4.getFontHeight() * 2) + 8.0f);
            Color color3 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color3, "Color.WHITE");
            iFontRenderer4.drawStringWithShadow(string3, 2, n12, color3.getRGB());
            String string4 = "Win: " + Recorder.INSTANCE.getTotalPlayed();
            int n13 = (int)((float)(iFontRenderer4.getFontHeight() * 3) + 8.0f);
            Color color4 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color4, "Color.WHITE");
            iFontRenderer4.drawStringWithShadow(string4, 2, n13, color4.getRGB());
            String string5 = "Total: " + Recorder.INSTANCE.getTotalPlayed();
            int n14 = (int)((float)(iFontRenderer4.getFontHeight() * 4) + 8.0f);
            Color color5 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color5, "Color.WHITE");
            iFontRenderer4.drawStringWithShadow(string5, 2, n14, color5.getRGB());
            return new Border(-2.0f, -2.0f, n10, n);
        }
        if (StringsKt.equals((String)this.GameInfo.get(), "Round", true)) {
            IFontRenderer iFontRenderer5 = Fonts.bold30;
            n4 += 0;
            n5 += 0;
            n6 += 150;
            n7 += 3 + n2 + iFontRenderer5.getFontHeight() * 3 + 30;
            n = 0;
            int n15 = 0;
            int n16 = 0;
            int n17 = 0;
            if (++n == 120) {
                ++n15;
                n = 0;
            }
            if (n15 == 60) {
                ++n16;
                n15 = 0;
            }
            if (n16 == 60) {
                ++n17;
                n16 = 0;
            }
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
            int n18 = color.getRGB();
            int n19 = Fonts.bold30.getFontHeight();
            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                GL11.glPushMatrix();
                BlurBuffer.blurRoundArea((float)this.getRenderX(), (float)this.getRenderY(), 150.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 3) + 30.0f, (int)((Number)this.radiusValue.get()).floatValue());
                GL11.glPopMatrix();
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            VisualUtils.drawCircleRect(0.0f, 0.0f, 150.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 3) + 30.0f, ((Number)this.raduiValue.get()).intValue(), new Color(0, 0, 0, ((Number)this.alphaValue.get()).intValue()).getRGB());
            Fonts.bold40.drawString("Session State", 5.0f, 3.0f, n18);
            iFontRenderer5.drawString("Played Time", 7.0f, 3.0f + (float)n19 + 5.0f, n18);
            iFontRenderer5.drawString("Speed", 7.0f, 3.0f + (float)n19 + (float)iFontRenderer5.getFontHeight() + 10.0f, n18);
            iFontRenderer5.drawString("Ping", 7.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 2) + 15.0f, n18);
            iFontRenderer5.drawString("Kills", 7.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 3) + 20.0f, n18);
            iFontRenderer5.drawString(n17 + "h " + n16 + "m " + n15 + 's', (float)(150 - iFontRenderer5.getStringWidth(n17 + "h " + n16 + "m " + n15 + 's')) - 5.0f, 3.0f + (float)n19 + 5.0f, n18);
            String string6 = decimalFormat.format(MovementUtils.INSTANCE.getBps());
            Intrinsics.checkExpressionValueIsNotNull(string6, "format.format(MovementUtils.bps)");
            String string7 = decimalFormat.format(MovementUtils.INSTANCE.getBps());
            Intrinsics.checkExpressionValueIsNotNull(string7, "format.format(MovementUtils.bps)");
            iFontRenderer5.drawString(string6, (float)(150 - iFontRenderer5.getStringWidth(string7)) - 5.0f, 3.0f + (float)n19 + (float)iFontRenderer5.getFontHeight() + 10.0f, n18);
            Minecraft minecraft = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull(minecraft, "Minecraft.getMinecraft()");
            if (minecraft.func_71356_B()) {
                iFontRenderer5.drawString("0ms (Singleplayer)", (float)(150 - iFontRenderer5.getStringWidth("0ms (Singleplayer)")) - 5.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 2) + 15.0f, n18);
                {}
            } else {
                IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
                Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP, "Minecraft.getMinecraft().player");
                UUID uUID = entityPlayerSP.func_110124_au();
                Intrinsics.checkExpressionValueIsNotNull(uUID, "Minecraft.getMinecraft().player.uniqueID");
                INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(uUID);
                if (iNetworkPlayerInfo == null) {
                    Intrinsics.throwNpe();
                }
                String string8 = String.valueOf(iNetworkPlayerInfo.getResponseTime());
                IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                EntityPlayerSP entityPlayerSP2 = Minecraft.func_71410_x().field_71439_g;
                Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP2, "Minecraft.getMinecraft().player");
                UUID uUID2 = entityPlayerSP2.func_110124_au();
                Intrinsics.checkExpressionValueIsNotNull(uUID2, "Minecraft.getMinecraft().player.uniqueID");
                INetworkPlayerInfo iNetworkPlayerInfo2 = iINetHandlerPlayClient2.getPlayerInfo(uUID2);
                if (iNetworkPlayerInfo2 == null) {
                    Intrinsics.throwNpe();
                }
                iFontRenderer5.drawString(string8, (float)(150 - iFontRenderer5.getStringWidth(String.valueOf(iNetworkPlayerInfo2.getResponseTime()))) - 5.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 2) + 15.0f, n18);
            }
            iFontRenderer5.drawString(String.valueOf(KillAura.Companion.getKillCounts()), (float)(150 - iFontRenderer5.getStringWidth(String.valueOf(KillAura.Companion.getKillCounts()))) - 5.0f, 3.0f + (float)n19 + (float)(iFontRenderer5.getFontHeight() * 3) + 20.0f, n18);
        }
        return new Border(n4, n5, n6, n7);
    }

    public final double calculateBPS() {
        if (MinecraftInstance.mc.getThePlayer() != null) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            double d = iEntityPlayerSP.getPosX();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            double d2 = d - iEntityPlayerSP2.getPrevPosX();
            IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP3 == null) {
                Intrinsics.throwNpe();
            }
            double d3 = iEntityPlayerSP3.getPosZ();
            IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP4 == null) {
                Intrinsics.throwNpe();
            }
            double d4 = Math.hypot(d2, d3 - iEntityPlayerSP4.getPrevPosZ()) * (double)MinecraftInstance.mc.getTimer().getTimerSpeed() * 20.0;
            return (double)Math.round(d4 * 100.0) / 100.0;
        }
        return 0.0;
    }

    public GameInfo(double d, double d2, float f) {
        super(d, d2, f, null, 8, null);
        this.GameInfo = new ListValue("Mode", new String[]{"Default", "Shadow", "Old", "LoseLine", "Flux", "Normal", "Round"}, "Default");
        this.alphaValue = new IntegerValue("Round-Background-Alpha", 180, 0, 255);
        this.raduiValue = new IntegerValue("Round-RoundRadiu", 2, 0, 10);
        this.blur = new BoolValue("Old-Blur", true);
        this.RectA = new IntegerValue("Old-RectA", 120, 0, 255);
        this.textredValue = new IntegerValue("Old-TextRed", 255, 0, 255);
        this.textgreenValue = new IntegerValue("Old-TextRed", 244, 0, 255);
        this.textblueValue = new IntegerValue("Old-TextBlue", 255, 0, 255);
        this.textblueae = new IntegerValue("Old-Textalpha", 255, 0, 255);
        this.brightnessValue = new FloatValue("Brightness", 1.0f, 0.0f, 1.0f);
        this.redValue = new IntegerValue("Text-R", 255, 0, 255);
        this.greenValue = new IntegerValue("Text-G", 255, 0, 255);
        this.blueValue = new IntegerValue("Text-B", 255, 0, 255);
        this.radiusValue = new FloatValue("Normal-Radius", 4.25f, 0.0f, 10.0f);
        this.bgredValue = new IntegerValue("Normal-Bg-R", 255, 0, 255);
        this.bggreenValue = new IntegerValue("Normal-Bg-G", 255, 0, 255);
        this.bgblueValue = new IntegerValue("Normal-Bg-B", 255, 0, 255);
        this.bgalphaValue = new IntegerValue("Normal-Bg-Alpha", 150, 0, 255);
        this.blurValue = new BoolValue("Normal-Blur", true);
        this.lineValue = new BoolValue("Normal-Line", true);
        this.newRainbowIndex = new IntegerValue("NewRainbowOffset", 1, 1, 50);
        this.astolfoRainbowOffset = new IntegerValue("AstolfoOffset", 5, 1, 20);
        this.astolfoclient = new IntegerValue("AstolfoRange", 109, 1, 765);
        this.astolfoRainbowIndex = new IntegerValue("AstolfoIndex", 109, 1, 300);
        this.saturationValue = new FloatValue("Saturation", 0.9f, 0.0f, 1.0f);
        this.colorModeValue = new ListValue("Color", new String[]{"Custom", "Rainbow", "Fade", "Astolfo", "NewRainbow", "Gident"}, "Custom");
        this.distanceValue = new IntegerValue("Distance", 0, 0, 400);
        this.gradientAmountValue = new IntegerValue("Gradient-Amount", 25, 1, 50);
        IFontRenderer iFontRenderer = Fonts.fontSFUI35;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.fontSFUI35");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.DATE_FORMAT = new SimpleDateFormat("HH:mm:ss");
    }

    public GameInfo(double d, double d2, float f, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? 10.0 : d), (((n & 2) != 0) ? 10.0 : d2), (((n & 4) != 0) ? 1.0f : f));
    }

    public GameInfo() {
        this(0.0, 0.0, 0.0f, 7, null);
    }
}

