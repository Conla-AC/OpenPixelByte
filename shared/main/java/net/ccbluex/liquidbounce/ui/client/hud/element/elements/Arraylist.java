package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import me.utils.render.BlurUtils;
import me.utils.render.ShadowUtils;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.recovered.custom.VisualUtils;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.font.AWTFontRenderer;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.AnimationUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name = "Arraylist", single = true)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\n\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u000e\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u000208J\u0010\u0010\\\u001a\u00020Z2\u0006\u0010]\u001a\u000208H\u0002J\b\u0010^\u001a\u00020_H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u000e\u0010\"\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u000e\u0010&\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010*\u001a\n ,*\u0004\u0018\u00010+0+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020807X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020807X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`",
   d2 = {
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Arraylist;",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;",
         "x",
         "",
         "y",
         "scale",
         "",
         "side",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;",
         "(DDFLnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V",
         "abcOrder",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "animationSpeed",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "backgroundColorAlphaValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "backgroundColorBlueValue",
         "backgroundColorGreenValue",
         "backgroundColorRedValue",
         "blurStrength",
         "blurValue",
         "brightnessValue",
         "cRainbowDistValue",
         "cRainbowSecValue",
         "caseValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "colorAlphaValue",
         "getColorAlphaValue",
         "()Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "colorBlueValue",
         "getColorBlueValue",
         "colorBlueValue2",
         "colorGreenValue",
         "getColorGreenValue",
         "colorGreenValue2",
         "colorModeValue",
         "colorRedValue",
         "getColorRedValue",
         "colorRedValue2",
         "fadeDistanceValue",
         "fadeOffset",
         "fadeSpeed",
         "fontRenderer",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;",
         "kotlin.jvm.PlatformType",
         "getFontRenderer",
         "()Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;",
         "setFontRenderer",
         "(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;)V",
         "fontValue",
         "Lnet/ccbluex/liquidbounce/value/FontValue;",
         "gidentspeed",
         "hAnimation",
         "liquidSlowlyDistanceValue",
         "modules",
         "",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "nameBreak",
         "rectLeftValue",
         "rectRightValue",
         "saturationValue",
         "shadow",
         "shadowColorBlueValue",
         "shadowColorGreenValue",
         "shadowColorMode",
         "shadowColorRedValue",
         "shadowNoCutValue",
         "shadowShaderValue",
         "shadowStrength",
         "skyDistanceValue",
         "sortedModules",
         "spaceValue",
         "tags",
         "tagsArrayColor",
         "tagsStyleValue",
         "textBlue",
         "textBlue2",
         "textGreen",
         "textGreen2",
         "textHeightValue",
         "textRed",
         "textRed2",
         "textYValue",
         "vAnimation",
         "x2",
         "",
         "y2",
         "drawElement",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;",
         "getModName",
         "",
         "mod",
         "getModTag",
         "m",
         "updateElement",
         "",
         "LiquidBounce"
   }
)
public final class Arraylist extends Element {
   public final ListValue colorModeValue;
   public final BoolValue blurValue;
   public final FloatValue blurStrength;
   public final BoolValue shadow;
   public final BoolValue shadowShaderValue;
   public final BoolValue shadowNoCutValue;
   public final IntegerValue shadowStrength;
   public final ListValue shadowColorMode;
   public final IntegerValue shadowColorRedValue;
   public final IntegerValue shadowColorGreenValue;
   public final IntegerValue shadowColorBlueValue;
   @NotNull
   public final IntegerValue colorRedValue;
   @NotNull
   public final IntegerValue colorGreenValue;
   @NotNull
   public final IntegerValue colorBlueValue;
   public final IntegerValue colorRedValue2;
   public final IntegerValue colorGreenValue2;
   public final IntegerValue colorBlueValue2;
   public final IntegerValue gidentspeed;
   @NotNull
   public final IntegerValue colorAlphaValue;
   public final FloatValue fadeOffset;
   public final FloatValue fadeSpeed;
   public final IntegerValue textRed;
   public final IntegerValue textGreen;
   public final IntegerValue textBlue;
   public final IntegerValue textRed2;
   public final IntegerValue textGreen2;
   public final IntegerValue textBlue2;
   public final FloatValue saturationValue;
   public final FloatValue brightnessValue;
   public final IntegerValue skyDistanceValue;
   public final IntegerValue cRainbowSecValue;
   public final IntegerValue cRainbowDistValue;
   public final IntegerValue liquidSlowlyDistanceValue;
   public final IntegerValue fadeDistanceValue;
   public final ListValue hAnimation;
   public final ListValue vAnimation;
   public final FloatValue animationSpeed;
   public final BoolValue nameBreak;
   public final BoolValue abcOrder;
   public final BoolValue tags;
   public final ListValue tagsStyleValue;
   public final IntegerValue backgroundColorRedValue;
   public final IntegerValue backgroundColorGreenValue;
   public final IntegerValue backgroundColorBlueValue;
   public final IntegerValue backgroundColorAlphaValue;
   public final ListValue rectRightValue;
   public final ListValue rectLeftValue;
   public final ListValue caseValue;
   public final FloatValue spaceValue;
   public final FloatValue textHeightValue;
   public final FloatValue textYValue;
   public final BoolValue tagsArrayColor;
   public final FontValue fontValue;
   public int x2;
   public float y2;
   public List modules;
   public List sortedModules;
   public IFontRenderer fontRenderer;

   @NotNull
   public final IntegerValue getColorRedValue() {
      return this.colorRedValue;
   }

   @NotNull
   public final IntegerValue getColorGreenValue() {
      return this.colorGreenValue;
   }

   @NotNull
   public final IntegerValue getColorBlueValue() {
      return this.colorBlueValue;
   }

   @NotNull
   public final IntegerValue getColorAlphaValue() {
      return this.colorAlphaValue;
   }

   public final IFontRenderer getFontRenderer() {
      return this.fontRenderer;
   }

   public final void setFontRenderer(IFontRenderer var1) {
      this.fontRenderer = var1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   @Override
   public Border drawElement() {
      final IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      final int[] i = new int[]{0};
      AWTFontRenderer.Companion.setAssumeNonVolatile(true);
      int j = RenderUtils.deltaTime;
      final String string = (String)this.colorModeValue.get();
      String string1 = (String)this.colorModeValue.get();
      final int k = new Color(
            ((Number)this.colorRedValue.get()).intValue(),
            ((Number)this.colorGreenValue.get()).intValue(),
            ((Number)this.colorBlueValue.get()).intValue(),
            ((Number)this.colorAlphaValue.get()).intValue()
         )
         .getRGB();
      int l = new Color(
            ((Number)this.colorRedValue.get()).intValue(),
            ((Number)this.colorGreenValue.get()).intValue(),
            ((Number)this.colorBlueValue.get()).intValue(),
            ((Number)this.colorAlphaValue.get()).intValue()
         )
         .getRGB();
      float f = ((Number)this.spaceValue.get()).floatValue();
      final float g = ((Number)this.textHeightValue.get()).floatValue();
      float h = ((Number)this.textYValue.get()).floatValue();
      int m = new Color(
            ((Number)this.backgroundColorRedValue.get()).intValue(),
            ((Number)this.backgroundColorGreenValue.get()).intValue(),
            ((Number)this.backgroundColorBlueValue.get()).intValue(),
            ((Number)this.backgroundColorAlphaValue.get()).intValue()
         )
         .getRGB();
      boolean bl = (Boolean)this.shadow.get();
      float n = g + f;
      final float o = ((Number)this.saturationValue.get()).floatValue();
      final float p = ((Number)this.brightnessValue.get()).floatValue();
      int q = 0;

      for (Module module : (List<Module>)this.sortedModules) {
         if (module.getArray() && (module.getState() || NyORXVjpykxoAC(module.getSlide(), 0.0F) != 0)) {
            int r;
            label628: {
               String string2 = this.getModName(module);
               r = iFontRenderer.getStringWidth(string2);
               String string3 = (String)this.hAnimation.get();
               switch (string3) {
                  case "Default":
                     {
                        {}

                        if (module.getState()) {
                           if (NyORXVjpykxoAC(module.getSlide(), r) < 0) {
                              module.setSlide(AnimationUtils.easeOut(module.getSlideStep(), r) * r);
                              module.setSlideStep(module.getSlideStep() + j / 4.0F);
                              {}
                           }
                        } else {
                           if (lhbvNhDdUt(module.getSlide(), 0) > 0) {
                              module.setSlide(AnimationUtils.easeOut(module.getSlideStep(), r) * r);
                              module.setSlideStep(module.getSlideStep() - j / 4.0F);
                           }

                           {}
                        }
                        break label628;
                     }
                     
                  case "Slide":
                     {
                        {}

                        if (module.getState()) {
                           if (NyORXVjpykxoAC(module.getSlide(), r) < 0) {
                              module.setSlide((float)AnimationUtils.animate(r, module.getSlide(), ((Number)this.animationSpeed.get()).floatValue() * 0.025 * j));
                              module.setSlideStep(j / 1.0F);
                              {}
                           }
                        } else {
                           if (lhbvNhDdUt(module.getSlide(), 0) > 0) {
                              module.setSlide(
                                 (float)AnimationUtils.animate(-r, module.getSlide(), ((Number)this.animationSpeed.get()).floatValue() * 0.025 * j)
                              );
                              module.setSlideStep(0.0F);
                           }

                           {}
                        }
                        break label628;
                     }
                     
                  case "Astolfo":
                     {
                        {}

                        if (module.getState()) {
                           if (NyORXVjpykxoAC(module.getSlide(), r) < 0) {
                              module.setSlide(module.getSlide() + ((Number)this.animationSpeed.get()).floatValue() * j);
                              module.setSlideStep(j / 1.0F);
                              {}
                           }
                        } else if (lhbvNhDdUt(module.getSlide(), 0) > 0) {
                           module.setSlide(module.getSlide() - ((Number)this.animationSpeed.get()).floatValue() * j);
                           module.setSlideStep(0.0F);
                        }

                        if (lhbvNhDdUt(module.getSlide(), r) > 0) {
                           module.setSlide(r);
                           {}
                        }
                        break label628;
                     }
               }

               float do_;
               if (module.getState()) {
                  do_ = r;
                  {}
               } else {
                  do_ = 0.0F;
               }

               module.setSlide(do_);
               do_ = module.getSlideStep();
               int do_x;
               if (module.getState()) {
                  do_x = j;
                  {}
               } else {
                  do_x = -j;
               }

               module.setSlideStep(do_ + do_x);
            }

            module.setSlide(RangesKt.coerceIn(module.getSlide(), 0.0F, r));
            module.setSlideStep(RangesKt.coerceIn(module.getSlideStep(), 0.0F, r));
         }

         float do_xxxxxx;
         if (this.getSide().getVertical() == Side.Vertical.DOWN) {
            do_xxxxxx = -n;
            {}
         } else {
            do_xxxxxx = n;
         }

         int dd;
         if (this.getSide().getVertical() == Side.Vertical.DOWN) {
            dd = q + 1;
            {}
         } else {
            dd = q;
         }

         float bi = do_xxxxxx * dd;
         if (module.getArray() && lhbvNhDdUt(module.getSlide(), 0.0F) > 0) {
            if (StringsKt.equals((String)this.vAnimation.get(), "Rise", true) && !module.getState()) {
               bi = -iFontRenderer.getFontHeight() - h;
            }

            label589: {
               label588: {
                  float bq = this.modules.size() * 0.02F;
                  String string6 = (String)this.vAnimation.get();
                  switch (string6) {
                     case "LiquidSense":
                        {
                           {}

                           if (module.getState()) {
                              if (NyORXVjpykxoAC(module.getHigt(), bi) < 0) {
                                 module.setHigt(module.getHigt() + (bq - Math.min(module.getHigt() * 0.002F, bq - module.getHigt() * 1.0E-4F)) * j);
                                 module.setHigt(Math.min(bi, module.getHigt()));
                                 {}
                              } else {
                                 module.setHigt(module.getHigt() - (bq - Math.min(module.getHigt() * 0.002F, bq - module.getHigt() * 1.0E-4F)) * j);
                                 module.setHigt(Math.max(module.getHigt(), bi));
                                 {}
                              }
                           }
                           break label589;
                        }
                        
                     case "Rise":
                        

                        {}
                        break;
                     case "Slide":
                        

                        {}
                        break;
                     case "Astolfo":
                        {
                           {}

                           if (NyORXVjpykxoAC(module.getHigt(), bi) < 0) {
                              module.setHigt(module.getHigt() + ((Number)this.animationSpeed.get()).floatValue() / 2.0F * j);
                              module.setHigt(Math.min(bi, module.getHigt()));
                              {}
                           } else {
                              module.setHigt(module.getHigt() - ((Number)this.animationSpeed.get()).floatValue() / 2.0F * j);
                              module.setHigt(Math.max(module.getHigt(), bi));
                              {}
                           }
                           break label589;
                        }
                     default:
                        break label588;
                  }

                  module.setHigt((float)AnimationUtils.animate(bi, module.getHigt(), ((Number)this.animationSpeed.get()).floatValue() * 0.025 * j));
                  {}
                  break label589;
               }

               module.setHigt(bi);
            }

            q++;
            {}
         } else if (!StringsKt.equals((String)this.vAnimation.get(), "rise", true)) {
            module.setHigt(bi);
         }

         {}
      }

      switch (this.getSide().getHorizontal()) {
         case RIGHT:
         case MIDDLE:
            if ((Boolean)this.shadowShaderValue.get()) {
               GL11.glTranslated(-this.getRenderX(), -this.getRenderY(), 0.0);
               GL11.glPushMatrix();
               ShadowUtils.INSTANCE
                  .shadow(
                     ((Number)this.shadowStrength.get()).intValue(),
                     new Function0() {
                        public final void recoveryUnitInvokePrimitive() {
                           GL11.glPushMatrix();
                           GL11.glTranslated(Arraylist.this.getRenderX(), Arraylist.this.getRenderY(), 0.0);
                           Iterable iterable4 = Arraylist.this.modules;
                           int do_xxxxxxxxxxxxxxxxxxxxx = 0;
                           int do_x = 0;

                           for (Object object4 : iterable4) {
                              int do_xx = do_x++;
                              boolean bl5 = false;
                              if (do_xx < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              int do_xxx = do_xx;
                              Module module6 = (Module)object4;
                              int do_xx$local1 = do_xxx;
                              int do_xxx$local2 = 0;
                              float do_xxxx = -module6.getSlide() - 2;
                              byte do_xxxxx;
                              if (StringsKt.equals((String)Arraylist.this.rectRightValue.get(), "right", true)) {
                                 do_xxxxx = 3;
                                 {}
                              } else {
                                 do_xxxxx = 2;
                              }

                              float do_xxxxxx = do_xxxx - do_xxxxx;
                              float do_xxxxxxx = module6.getHigt();
                              float do_xxxxxxxxxx;
                              if (StringsKt.equals((String)Arraylist.this.rectRightValue.get(), "right", true)) {
                                 do_xxxxxxxxxx = -1.0F;
                                 {}
                              } else {
                                 do_xxxxxxxxxx = 0.0F;
                              }

                              float do_xxxxxxxx = module6.getHigt() + g;
                              String string10 = (String)Arraylist.this.shadowColorMode.get();
                              float do_xxxxxxxxxxxx = do_xxxxxxxx;
                              float do_xxxxxxxxx = do_xxxxxxxxxx;
                              float do_xxxxxxxxxxxxxx = do_xxxxxxx;
                              float do_xxxxxxxxxx$local3 = do_xxxxxx;
                              int do_xxxxxxxxxxxx$local4 = 0;
                              if (string10 == null) {
                                 throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                              }

                              int do_xxxxxxxxxxxxx;
                              label98: {
                                 String string12 = string10.toLowerCase();
                                 Intrinsics.checkExpressionValueIsNotNull(string12, "(this as java.lang.String).toLowerCase()");
                                 String string11 = string12;
                                 string10 = string11;
                                 switch (string10) {
                                    case "background":
                                       {
                                          {}

                                          do_xxxxxxxxxxxxx = new Color(
                                                ((Number)Arraylist.this.backgroundColorRedValue.get()).intValue(),
                                                ((Number)Arraylist.this.backgroundColorGreenValue.get()).intValue(),
                                                ((Number)Arraylist.this.backgroundColorBlueValue.get()).intValue()
                                             )
                                             .getRGB();
                                          {}
                                          break label98;
                                       }
                                       
                                    case "text":
                                       {
                                          {}

                                          Color color8 = Color.getHSBColor(module6.getHue(), o, p);
                                          Intrinsics.checkExpressionValueIsNotNull(color8, "Color.getHSBColor(module…, saturation, brightness)");
                                          do_xxxxxxxxxxxx$local4 = color8.getRGB();
                                          int do_xxxxxxxxxxxxxx$local5 = RenderUtils.SkyRainbow(
                                             i[0] * ((Number)Arraylist.this.skyDistanceValue.get()).intValue() * 50,
                                             ((Number)Arraylist.this.saturationValue.get()).floatValue(),
                                             ((Number)Arraylist.this.brightnessValue.get()).floatValue()
                                          );
                                          int do_xxxxxxxxxxxxxxxxx = RenderUtils.getRainbowOpaque(
                                             ((Number)Arraylist.this.cRainbowSecValue.get()).intValue(),
                                             ((Number)Arraylist.this.saturationValue.get()).floatValue(),
                                             ((Number)Arraylist.this.brightnessValue.get()).floatValue(),
                                             i[0] * 50 * ((Number)Arraylist.this.cRainbowDistValue.get()).intValue()
                                          );
                                          int do_xxxxxxxxxxxxxxxxxx = ColorUtils.fade(
                                                new Color(
                                                   ((Number)Arraylist.this.getColorRedValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorGreenValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorBlueValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorAlphaValue().get()).intValue()
                                                ),
                                                do_xx$local1 * ((Number)Arraylist.this.fadeDistanceValue.get()).intValue(),
                                                100
                                             )
                                             .getRGB();
                                          i[0]--;
                                          Color color6 = ColorUtils.LiquidSlowly(
                                             System.nanoTime(),
                                             do_xx$local1 * ((Number)Arraylist.this.liquidSlowlyDistanceValue.get()).intValue(),
                                             ((Number)Arraylist.this.saturationValue.get()).floatValue(),
                                             ((Number)Arraylist.this.brightnessValue.get()).floatValue()
                                          );
                                          Integer integer5;
                                          if (color6 != null) {
                                             integer5 = color6.getRGB();
                                             {}
                                          } else {
                                             integer5 = null;
                                          }

                                          Integer integer4 = integer5;
                                          if (integer4 == null) {
                                             Intrinsics.throwNpe();
                                          }

                                          int do_xxxxxxxxxxxxxxxxxxxxx$local6 = integer4;
                                          if (StringsKt.equals(string, "Random", true)) {
                                             do_xxxxxxxxxxxxx = do_xxxxxxxxxxxx$local4;
                                             {}
                                          } else if (StringsKt.equals(string, "Sky", true)) {
                                             do_xxxxxxxxxxxxx = do_xxxxxxxxxxxxxx$local5;
                                             {}
                                          } else if (StringsKt.equals(string, "CRainbow", true)) {
                                             do_xxxxxxxxxxxxx = do_xxxxxxxxxxxxxxxxx;
                                             {}
                                          } else if (StringsKt.equals(string, "LiquidSlowly", true)) {
                                             do_xxxxxxxxxxxxx = do_xxxxxxxxxxxxxxxxxxxxx$local6;
                                             {}
                                          } else if (StringsKt.equals(string, "Fade", true)) {
                                             do_xxxxxxxxxxxxx = do_xxxxxxxxxxxxxxxxxx;
                                             {}
                                          } else if (StringsKt.equals(string, "Gradinet", true)) {
                                             Color color7 = VisualUtils.getGradientOffset(
                                                new Color(
                                                   ((Number)Arraylist.this.textRed.get()).intValue(),
                                                   ((Number)Arraylist.this.textGreen.get()).intValue(),
                                                   ((Number)Arraylist.this.textBlue.get()).intValue()
                                                ),
                                                new Color(
                                                   ((Number)Arraylist.this.textRed2.get()).intValue(),
                                                   ((Number)Arraylist.this.textGreen2.get()).intValue(),
                                                   ((Number)Arraylist.this.textBlue2.get()).intValue()
                                                ),
                                                (double)do_xx$local1 * ((Number)Arraylist.this.fadeOffset.get()).floatValue()
                                             );
                                             Intrinsics.checkExpressionValueIsNotNull(color7, "VisualUtils.getGradientO…eOffset.get().toDouble())");
                                             do_xxxxxxxxxxxxx = color7.getRGB();
                                             {}
                                          } else {
                                             do_xxxxxxxxxxxxx = k;
                                             {}
                                          }
                                          break label98;
                                       }
                                 }

                                 do_xxxxxxxxxxxxx = new Color(
                                       ((Number)Arraylist.this.shadowColorRedValue.get()).intValue(),
                                       ((Number)Arraylist.this.shadowColorGreenValue.get()).intValue(),
                                       ((Number)Arraylist.this.shadowColorBlueValue.get()).intValue()
                                    )
                                    .getRGB();
                              }

                              RenderUtils.newDrawRect(do_xxxxxxxxxx$local3, do_xxxxxxxxxxxxxx, do_xxxxxxxxx, do_xxxxxxxxxxxx$local4, do_xxxxxxxxxxxxx);
                              {}
                           }

                           GL11.glPopMatrix();
                           i[0] = 0;
                        }
                     
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
},
                     new Function0() {
                        public final void recoveryUnitInvokePrimitive() {
                           if (!(Boolean)Arraylist.this.shadowNoCutValue.get()) {
                              GL11.glPushMatrix();
                              GL11.glTranslated(Arraylist.this.getRenderX(), Arraylist.this.getRenderY(), 0.0);
                              Iterable iterable4 = Arraylist.this.modules;
                              int do_xxxxxxxx = 0;
                              int do_x = 0;

                              for (Object object4 : iterable4) {
                                 int do_xx = do_x++;
                                 boolean bl5 = false;
                                 if (do_xx < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                 }

                                 Module module6 = (Module)object4;
                                 int do_xxx = 0;
                                 float do_xxxx = -module6.getSlide() - 2;
                                 byte do_xxxxx;
                                 if (StringsKt.equals((String)Arraylist.this.rectRightValue.get(), "right", true)) {
                                    do_xxxxx = 3;
                                    {}
                                 } else {
                                    do_xxxxx = 2;
                                 }

                                 float do_xxxxxx = do_xxxx - do_xxxxx;
                                 float do_xxxxxxx = module6.getHigt();
                                 float rightEdge;
                                 if (StringsKt.equals((String)Arraylist.this.rectRightValue.get(), "right", true)) {
                                    rightEdge = -1.0F;
                                    {}
                                 } else {
                                    rightEdge = 0.0F;
                                 }

                                 RenderUtils.quickDrawRect(do_xxxxxx, do_xxxxxxx, rightEdge, module6.getHigt() + g);
                                 {}
                              }

                              GL11.glPopMatrix();
                           }
                        }
                     
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}
                  );
               GL11.glPopMatrix();
               GL11.glTranslated(this.getRenderX(), this.getRenderY(), 0.0);
            }

            if ((Boolean)this.blurValue.get()) {
               GL11.glTranslated(-this.getRenderX(), -this.getRenderY(), 0.0);
               GL11.glPushMatrix();
               final float bd = (float)this.getRenderX();
               final float bg = (float)this.getRenderY();
               float bm = 0.0F;
               float bs = 0.0F;
               Iterable iterable3 = this.modules;
               int bu = 0;
               int bw = 0;

               for (Object object3 : iterable3) {
                  int ca = bw++;
                  boolean bl4 = false;
                  if (ca < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int ce = ca;
                  Module module5 = (Module)object3;
                  int ci = ce;
                  int cl = 0;
                  String string9 = this.getModName(module5);
                  float cq = iFontRenderer.getStringWidth(string9) + 2.0F;
                  float da;
                  if (this.getSide().getVertical() == Side.Vertical.DOWN) {
                     da = -n;
                     {}
                  } else {
                     int dg;
                     if (this.getSide().getVertical() == Side.Vertical.DOWN) {
                        dg = ci + 1;
                        {}
                     } else {
                        dg = ci;
                     }

                     da = n * dg;
                  }

                  float ct = da;
                  bm += ct;
                  bs = Math.min(bs, -cq);
                  {}
               }

               BlurUtils.blur(bd, bg, bd + bs, bg + bm, ((Number)this.blurStrength.get()).floatValue(), false, new Function0() {
                  public final void recoveryUnitInvokePrimitive() {
                     Iterable iterable4 = Arraylist.this.modules;
                     int do_xxxxxxxxx = 0;
                     int do_x = 0;

                     for (Object object4 : iterable4) {
                        int do_xx = do_x++;
                        boolean bl5 = false;
                        if (do_xx < 0) {
                           CollectionsKt.throwIndexOverflow();
                        }

                        Module module6 = (Module)object4;
                        int do_xxx = 0;
                        float do_xxxx = -module6.getSlide() - 2;
                        float do_xxxxx = bd + do_xxxx;
                        byte do_xxxxxx;
                        if (StringsKt.equals((String)Arraylist.this.rectRightValue.get(), "right", true)) {
                           do_xxxxxx = 3;
                           {}
                        } else {
                           do_xxxxxx = 2;
                        }

                        do_xxxxx -= do_xxxxxx;
                        float do_xxxxxxx = bg + module6.getHigt();
                        float do_xxxxxxxx = bd;
                        float rightEdge;
                        if (StringsKt.equals((String)Arraylist.this.rectRightValue.get(), "right", true)) {
                           rightEdge = -1.0F;
                           {}
                        } else {
                           rightEdge = 0.0F;
                        }

                        RenderUtils.quickDrawRect(do_xxxxx, do_xxxxxxx, do_xxxxxxxx + rightEdge, bg + module6.getHigt() + g);
                        {}
                     }
                  }
               
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
});
               GL11.glPopMatrix();
               GL11.glTranslated(this.getRenderX(), this.getRenderY(), 0.0);
            }

            Iterable iterable1 = this.modules;
            int bh = 0;
            int bn = 0;

            for (Object object2 : iterable1) {
               int bv = bn++;
               boolean bl3 = false;
               if (bv < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               int by = bv;
               Module module4 = (Module)object2;
               int cb = by;
               int cd = 0;
               String string8 = this.getModName(module4);
               int cg = iFontRenderer.getStringWidth(string8);
               float cj = -module4.getSlide() - 2;
               Color color3 = Color.getHSBColor(module4.getHue(), o, p);
               Intrinsics.checkExpressionValueIsNotNull(color3, "Color.getHSBColor(module…, saturation, brightness)");
               int cm = color3.getRGB();
               int co = 0;
               co = RenderUtils.SkyRainbow(
                  i[0] * ((Number)this.skyDistanceValue.get()).intValue() * 50,
                  ((Number)this.saturationValue.get()).floatValue(),
                  ((Number)this.brightnessValue.get()).floatValue()
               );
               int cr = 0;
               cr = RenderUtils.getRainbowOpaque(
                  ((Number)this.cRainbowSecValue.get()).intValue(),
                  ((Number)this.saturationValue.get()).floatValue(),
                  ((Number)this.brightnessValue.get()).floatValue(),
                  i[0] * 50 * ((Number)this.cRainbowDistValue.get()).intValue()
               );
               int cu = ColorUtils.fade(
                     new Color(
                        ((Number)this.colorRedValue.get()).intValue(),
                        ((Number)this.colorGreenValue.get()).intValue(),
                        ((Number)this.colorBlueValue.get()).intValue(),
                        ((Number)this.colorAlphaValue.get()).intValue()
                     ),
                     cb * ((Number)this.fadeDistanceValue.get()).intValue(),
                     100
                  )
                  .getRGB();
               i[0]--;
               color3 = ColorUtils.LiquidSlowly(
                  System.nanoTime(),
                  cb * ((Number)this.liquidSlowlyDistanceValue.get()).intValue(),
                  ((Number)this.saturationValue.get()).floatValue(),
                  ((Number)this.brightnessValue.get()).floatValue()
               );
               Integer integer3;
               if (color3 != null) {
                  integer3 = color3.getRGB();
                  {}
               } else {
                  integer3 = null;
               }

               Integer integer1 = integer3;
               if (integer1 == null) {
                  Intrinsics.throwNpe();
               }

               int cv = integer1;
               byte c;
               if (StringsKt.equals((String)this.rectRightValue.get(), "right", true)) {
                  c = 3;
                  {}
               } else {
                  c = 2;
               }

               float db = cj - c;
               float dh = module4.getHigt();
               float dk;
               if (StringsKt.equals((String)this.rectRightValue.get(), "right", true)) {
                  dk = -1.0F;
                  {}
               } else {
                  dk = 0.0F;
               }

               RenderUtils.drawRect(db, dh, dk, module4.getHigt() + g, m);
               byte d;
               if (StringsKt.equals((String)this.rectRightValue.get(), "right", true)) {
                  d = 1;
                  {}
               } else {
                  d = 0;
               }

               dk = cj - d;
               float dm = module4.getHigt() + h;
               int dn;
               if (StringsKt.equals(string, "Random", true)) {
                  dn = cm;
                  {}
               } else if (StringsKt.equals(string, "Sky", true)) {
                  dn = co;
                  {}
               } else if (StringsKt.equals(string, "CRainbow", true)) {
                  dn = cr;
                  {}
               } else if (StringsKt.equals(string, "LiquidSlowly", true)) {
                  dn = cv;
                  {}
               } else if (StringsKt.equals(string, "Fade", true)) {
                  dn = cu;
                  {}
               } else if (StringsKt.equals(string, "Gradinet", true)) {
                  Color color5 = VisualUtils.getGradientOffset(
                     new Color(
                        ((Number)this.colorRedValue.get()).intValue(),
                        ((Number)this.colorGreenValue.get()).intValue(),
                        ((Number)this.colorBlueValue.get()).intValue(),
                        1
                     ),
                     new Color(
                        ((Number)this.colorRedValue2.get()).intValue(),
                        ((Number)this.colorGreenValue2.get()).intValue(),
                        ((Number)this.colorBlueValue2.get()).intValue(),
                        1
                     ),
                     Math.abs(
                           (double)System.currentTimeMillis() / ((Number)this.gidentspeed.get()).intValue() + module4.getHigt() / iFontRenderer.getFontHeight()
                        )
                        / 10
                  );
                  Intrinsics.checkExpressionValueIsNotNull(color5, "VisualUtils.getGradientO…                 ) / 10))");
                  dn = color5.getRGB();
                  {}
               } else {
                  dn = k;
               }

               iFontRenderer.drawString(string8, dk, dm, dn, bl);
               if (!StringsKt.equals((String)this.rectRightValue.get(), "none", true)) {
                  int dc;
                  if (StringsKt.equals(string1, "Random", true)) {
                     dc = cm;
                     {}
                  } else if (StringsKt.equals(string1, "Sky", true)) {
                     dc = co;
                     {}
                  } else if (StringsKt.equals(string1, "CRainbow", true)) {
                     dc = cr;
                     {}
                  } else if (StringsKt.equals(string1, "LiquidSlowly", true)) {
                     dc = cv;
                     {}
                  } else if (StringsKt.equals(string1, "Fade", true)) {
                     dc = cu;
                     {}
                  } else if (StringsKt.equals(string1, "Gradinet", true)) {
                     color3 = VisualUtils.getGradientOffset(
                        new Color(
                           ((Number)this.colorRedValue.get()).intValue(),
                           ((Number)this.colorGreenValue.get()).intValue(),
                           ((Number)this.colorBlueValue.get()).intValue(),
                           1
                        ),
                        new Color(
                           ((Number)this.colorRedValue2.get()).intValue(),
                           ((Number)this.colorGreenValue2.get()).intValue(),
                           ((Number)this.colorBlueValue2.get()).intValue(),
                           1
                        ),
                        Math.abs(
                              (double)System.currentTimeMillis() / ((Number)this.gidentspeed.get()).intValue()
                                 + module4.getHigt() / iFontRenderer.getFontHeight()
                           )
                           / 10
                     );
                     Intrinsics.checkExpressionValueIsNotNull(color3, "VisualUtils.getGradientO…                 ) / 10))");
                     dc = color3.getRGB();
                     {}
                  } else {
                     dc = l;
                  }

                  int cw = dc;
                  if (StringsKt.equals((String)this.rectRightValue.get(), "left", true)) {
                     RenderUtils.drawRect(cj - 3, module4.getHigt(), cj - 2, module4.getHigt() + g, cw);
                     {}
                  } else if (StringsKt.equals((String)this.rectRightValue.get(), "right", true)) {
                     RenderUtils.drawRect(-1.0F, module4.getHigt(), 0.0F, module4.getHigt() + g, cw);
                     {}
                  } else if (StringsKt.equals((String)this.rectRightValue.get(), "outline", true)) {
                     RenderUtils.drawRect(-1.0F, module4.getHigt() - 1.0F, 0.0F, module4.getHigt() + g, cw);
                     RenderUtils.drawRect(cj - 3, module4.getHigt(), cj - 2, module4.getHigt() + g, cw);
                     if (Intrinsics.areEqual(module4, (Module)this.modules.get(0)) ^ true) {
                        String string5 = this.getModName((Module)this.modules.get(cb - 1));
                        RenderUtils.drawRect(
                           cj - 3 - (iFontRenderer.getStringWidth(string5) - iFontRenderer.getStringWidth(string8)),
                           module4.getHigt(),
                           cj - 2,
                           module4.getHigt() + 1,
                           cw
                        );
                        if (Intrinsics.areEqual(module4, (Module)this.modules.get(this.modules.size() - 1))) {
                           RenderUtils.drawRect(cj - 3, module4.getHigt() + g, 0.0F, module4.getHigt() + g + 1, cw);
                           {}
                        }
                     } else {
                        RenderUtils.drawRect(cj - 3, module4.getHigt(), 0.0F, module4.getHigt() - 1, cw);
                        {}
                     }
                  } else if (StringsKt.equals((String)this.rectRightValue.get(), "special", true)) {
                     if (Intrinsics.areEqual(module4, (Module)this.modules.get(0))) {
                        RenderUtils.drawRect(cj - 2, module4.getHigt(), 0.0F, module4.getHigt() - 1, cw);
                     }

                     if (Intrinsics.areEqual(module4, (Module)this.modules.get(this.modules.size() - 1))) {
                        RenderUtils.drawRect(cj - 2, module4.getHigt() + g, 0.0F, module4.getHigt() + g + 1, cw);
                        {}
                     }
                  } else if (StringsKt.equals((String)this.rectRightValue.get(), "top", true) && Intrinsics.areEqual(module4, (Module)this.modules.get(0))) {
                     RenderUtils.drawRect(cj - 2, module4.getHigt(), 0.0F, module4.getHigt() - 1, cw);
                     {}
                  }
               }

               {}
            }

            {}
            break;
         case LEFT:
            if ((Boolean)this.shadowShaderValue.get()) {
               GL11.glTranslated(-this.getRenderX(), -this.getRenderY(), 0.0);
               GL11.glPushMatrix();
               ShadowUtils.INSTANCE
                  .shadow(
                     ((Number)this.shadowStrength.get()).intValue(),
                     new Function0() {
                        public final void recoveryUnitInvokePrimitive() {
                           GL11.glPushMatrix();
                           GL11.glTranslated(Arraylist.this.getRenderX(), Arraylist.this.getRenderY(), 0.0);
                           Iterable iterable4 = Arraylist.this.modules;
                           int do_xxxxxxxxxxxxxxxxxxxxxx = 0;
                           int do_x = 0;

                           for (Object object4 : iterable4) {
                              int do_xx = do_x++;
                              boolean bl5 = false;
                              if (do_xx < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              int do_xxx = do_xx;
                              Module module6 = (Module)object4;
                              int do_xx$local7 = do_xxx;
                              int do_xxx$local8 = 0;
                              String string10 = Arraylist.this.getModName(module6);
                              int do_xxxx = iFontRenderer.getStringWidth(string10);
                              float do_xxxxx = -(do_xxxx - module6.getSlide());
                              byte do_xxxxxx;
                              if (StringsKt.equals((String)Arraylist.this.rectLeftValue.get(), "left", true)) {
                                 do_xxxxxx = 3;
                                 {}
                              } else {
                                 do_xxxxxx = 2;
                              }

                              float do_xxxxxxx = do_xxxxx + do_xxxxxx;
                              float do_xxxxxxxx = module6.getHigt();
                              float do_xxxxxxxxxxx = do_xxxxxxx + do_xxxx;
                              float do_xxxxxxxxx;
                              if (StringsKt.equals((String)Arraylist.this.rectLeftValue.get(), "right", true)) {
                                 do_xxxxxxxxx = 3.0F;
                                 {}
                              } else {
                                 do_xxxxxxxxx = 2.0F;
                              }

                              do_xxxxxxxxxxx += do_xxxxxxxxx;
                              do_xxxxxxxxx = module6.getHigt() + g;
                              String string11 = (String)Arraylist.this.shadowColorMode.get();
                              float do_xxxxxxxxxxxxx = do_xxxxxxxxx;
                              float do_xxxxxxxxxx = do_xxxxxxxxxxx;
                              float do_xxxxxxxxxxxxxxx = do_xxxxxxxx;
                              float do_xxxxxxxxxxx$local9 = 0.0F;
                              int do_xxxxxxxxxxxx = 0;
                              if (string11 == null) {
                                 throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                              }

                              int do_xxxxxxxxxxxxxx;
                              label98: {
                                 String string13 = string11.toLowerCase();
                                 Intrinsics.checkExpressionValueIsNotNull(string13, "(this as java.lang.String).toLowerCase()");
                                 String string12 = string13;
                                 string11 = string12;
                                 switch (string11) {
                                    case "background":
                                       {
                                          {}

                                          do_xxxxxxxxxxxxxx = new Color(
                                                ((Number)Arraylist.this.backgroundColorRedValue.get()).intValue(),
                                                ((Number)Arraylist.this.backgroundColorGreenValue.get()).intValue(),
                                                ((Number)Arraylist.this.backgroundColorBlueValue.get()).intValue()
                                             )
                                             .getRGB();
                                          {}
                                          break label98;
                                       }
                                       
                                    case "text":
                                       {
                                          {}

                                          Color color8 = Color.getHSBColor(module6.getHue(), o, p);
                                          Intrinsics.checkExpressionValueIsNotNull(color8, "Color.getHSBColor(module…, saturation, brightness)");
                                          do_xxxxxxxxxxxx = color8.getRGB();
                                          int do_xxxxxxxxxxxxxxx$local10 = RenderUtils.SkyRainbow(
                                             i[0] * ((Number)Arraylist.this.skyDistanceValue.get()).intValue() * 50,
                                             ((Number)Arraylist.this.saturationValue.get()).floatValue(),
                                             ((Number)Arraylist.this.brightnessValue.get()).floatValue()
                                          );
                                          int do_xxxxxxxxxxxxxxxxxx = RenderUtils.getRainbowOpaque(
                                             ((Number)Arraylist.this.cRainbowSecValue.get()).intValue(),
                                             ((Number)Arraylist.this.saturationValue.get()).floatValue(),
                                             ((Number)Arraylist.this.brightnessValue.get()).floatValue(),
                                             i[0] * 50 * ((Number)Arraylist.this.cRainbowDistValue.get()).intValue()
                                          );
                                          int do_xxxxxxxxxxxxxxxxxxx = ColorUtils.fade(
                                                new Color(
                                                   ((Number)Arraylist.this.getColorRedValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorGreenValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorBlueValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorAlphaValue().get()).intValue()
                                                ),
                                                do_xx$local7 * ((Number)Arraylist.this.fadeDistanceValue.get()).intValue(),
                                                100
                                             )
                                             .getRGB();
                                          i[0]--;
                                          Color color6 = ColorUtils.LiquidSlowly(
                                             System.nanoTime(),
                                             do_xx$local7 * ((Number)Arraylist.this.liquidSlowlyDistanceValue.get()).intValue(),
                                             ((Number)Arraylist.this.saturationValue.get()).floatValue(),
                                             ((Number)Arraylist.this.brightnessValue.get()).floatValue()
                                          );
                                          Integer integer5;
                                          if (color6 != null) {
                                             integer5 = color6.getRGB();
                                             {}
                                          } else {
                                             integer5 = null;
                                          }

                                          Integer integer4 = integer5;
                                          if (integer4 == null) {
                                             Intrinsics.throwNpe();
                                          }

                                          int do_xxxxxxxxxxxxxxxxxxxxxx$local11 = integer4;
                                          if (StringsKt.equals(string, "Random", true)) {
                                             do_xxxxxxxxxxxxxx = do_xxxxxxxxxxxx;
                                             {}
                                          } else if (StringsKt.equals(string, "Sky", true)) {
                                             do_xxxxxxxxxxxxxx = do_xxxxxxxxxxxxxxx$local10;
                                             {}
                                          } else if (StringsKt.equals(string, "CRainbow", true)) {
                                             do_xxxxxxxxxxxxxx = do_xxxxxxxxxxxxxxxxxx;
                                             {}
                                          } else if (StringsKt.equals(string, "LiquidSlowly", true)) {
                                             do_xxxxxxxxxxxxxx = do_xxxxxxxxxxxxxxxxxxxxxx$local11;
                                             {}
                                          } else if (StringsKt.equals(string, "Fade", true)) {
                                             do_xxxxxxxxxxxxxx = do_xxxxxxxxxxxxxxxxxxx;
                                             {}
                                          } else if (StringsKt.equals(string, "Gradinet", true)) {
                                             Color color7 = VisualUtils.getGradientOffset(
                                                new Color(
                                                   ((Number)Arraylist.this.getColorRedValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorGreenValue().get()).intValue(),
                                                   ((Number)Arraylist.this.getColorBlueValue().get()).intValue(),
                                                   1
                                                ),
                                                new Color(
                                                   ((Number)Arraylist.this.colorRedValue2.get()).intValue(),
                                                   ((Number)Arraylist.this.colorGreenValue2.get()).intValue(),
                                                   ((Number)Arraylist.this.colorBlueValue2.get()).intValue(),
                                                   1
                                                ),
                                                Math.abs(
                                                      (double)System.currentTimeMillis() / ((Number)Arraylist.this.gidentspeed.get()).intValue()
                                                         + module6.getHigt() / iFontRenderer.getFontHeight()
                                                   )
                                                   / 10
                                             );
                                             Intrinsics.checkExpressionValueIsNotNull(color7, "VisualUtils.getGradientO…                 ) / 10))");
                                             do_xxxxxxxxxxxxxx = color7.getRGB();
                                             {}
                                          } else {
                                             do_xxxxxxxxxxxxxx = k;
                                             {}
                                          }
                                          break label98;
                                       }
                                 }

                                 do_xxxxxxxxxxxxxx = new Color(
                                       ((Number)Arraylist.this.shadowColorRedValue.get()).intValue(),
                                       ((Number)Arraylist.this.shadowColorGreenValue.get()).intValue(),
                                       ((Number)Arraylist.this.shadowColorBlueValue.get()).intValue()
                                    )
                                    .getRGB();
                              }

                              RenderUtils.drawRect(do_xxxxxxxxxxx$local9, do_xxxxxxxxxxxxxxx, do_xxxxxxxxxx, do_xxxxxxxxxxxxx, do_xxxxxxxxxxxxxx);
                              {}
                           }

                           GL11.glPopMatrix();
                        }
                     
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
},
                     new Function0() {
                        public final void recoveryUnitInvokePrimitive() {
                           if (!(Boolean)Arraylist.this.shadowNoCutValue.get()) {
                              GL11.glPushMatrix();
                              GL11.glTranslated(Arraylist.this.getRenderX(), Arraylist.this.getRenderY(), 0.0);
                              Iterable iterable4 = Arraylist.this.modules;
                              int do_xxxxxxxxxx = 0;
                              int do_x = 0;

                              for (Object object4 : iterable4) {
                                 int do_xx = do_x++;
                                 boolean bl5 = false;
                                 if (do_xx < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                 }

                                 Module module6 = (Module)object4;
                                 int do_xxx = 0;
                                 String string10 = Arraylist.this.getModName(module6);
                                 int do_xxxx = iFontRenderer.getStringWidth(string10);
                                 float do_xxxxx = -(do_xxxx - module6.getSlide());
                                 byte do_xxxxxx;
                                 if (StringsKt.equals((String)Arraylist.this.rectLeftValue.get(), "left", true)) {
                                    do_xxxxxx = 3;
                                    {}
                                 } else {
                                    do_xxxxxx = 2;
                                 }

                                 float do_xxxxxxx = do_xxxxx + do_xxxxxx;
                                 float do_xxxxxxxx = module6.getHigt();
                                 float do_xxxxxxxxx = do_xxxxxxx + do_xxxx;
                                 byte leftOffset;
                                 if (StringsKt.equals((String)Arraylist.this.rectLeftValue.get(), "right", true)) {
                                    leftOffset = 3;
                                    {}
                                 } else {
                                    leftOffset = 2;
                                 }

                                 RenderUtils.quickDrawRect(0.0F, do_xxxxxxxx, do_xxxxxxxxx + leftOffset, module6.getHigt() + g);
                                 {}
                              }

                              GL11.glPopMatrix();
                           }
                        }
                     
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}
                  );
               GL11.glPopMatrix();
               GL11.glTranslated(this.getRenderX(), this.getRenderY(), 0.0);
            }

            if ((Boolean)this.blurValue.get()) {
               GL11.glTranslated(-this.getRenderX(), -this.getRenderY(), 0.0);
               GL11.glPushMatrix();
               final float bc = (float)this.getRenderX();
               final float be = (float)this.getRenderY();
               float bj = 0.0F;
               float br = 0.0F;
               Iterable iterable2 = this.modules;
               int s = 0;
               int t = 0;

               for (Object object : iterable2) {
                  int u = t++;
                  boolean bl1 = false;
                  if (u < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int v = u;
                  Module module1 = (Module)object;
                  int w = v;
                  int x = 0;
                  String string4 = this.getModName(module1);
                  float y = iFontRenderer.getStringWidth(string4) + 2.0F;
                  float cx;
                  if (this.getSide().getVertical() == Side.Vertical.DOWN) {
                     cx = -n;
                     {}
                  } else {
                     int de;
                     if (this.getSide().getVertical() == Side.Vertical.DOWN) {
                        de = w + 1;
                        {}
                     } else {
                        de = w;
                     }

                     cx = n * de;
                  }

                  float z = cx;
                  bj += z;
                  br = Math.max(br, y);
                  {}
               }

               BlurUtils.blur(bc, be, bc + br, be + bj, ((Number)this.blurStrength.get()).floatValue(), false, new Function0() {
                  public final void recoveryUnitInvokePrimitive() {
                     Iterable iterable4 = Arraylist.this.modules;
                     int do_xxxxxxxxxx = 0;
                     int do_x = 0;

                     for (Object object4 : iterable4) {
                        int do_xx = do_x++;
                        boolean bl5 = false;
                        if (do_xx < 0) {
                           CollectionsKt.throwIndexOverflow();
                        }

                        Module module6 = (Module)object4;
                        int do_xxx = 0;
                        String string10 = Arraylist.this.getModName(module6);
                        int do_xxxx = iFontRenderer.getStringWidth(string10);
                        float do_xxxxx = -(do_xxxx - module6.getSlide());
                        byte do_xxxxxx;
                        if (StringsKt.equals((String)Arraylist.this.rectLeftValue.get(), "left", true)) {
                           do_xxxxxx = 3;
                           {}
                        } else {
                           do_xxxxxx = 2;
                        }

                        float do_xxxxxxx = do_xxxxx + do_xxxxxx;
                        do_xxxxx = bc;
                        float do_xxxxxxxx = be + module6.getHigt();
                        float do_xxxxxxxxx = bc + do_xxxxxxx + do_xxxx;
                        byte leftOffset;
                        if (StringsKt.equals((String)Arraylist.this.rectLeftValue.get(), "right", true)) {
                           leftOffset = 3;
                           {}
                        } else {
                           leftOffset = 2;
                        }

                        RenderUtils.quickDrawRect(do_xxxxx, do_xxxxxxxx, do_xxxxxxxxx + leftOffset, be + module6.getHigt() + g);
                        {}
                     }
                  }
               
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
});
               GL11.glPopMatrix();
               GL11.glTranslated(this.getRenderX(), this.getRenderY(), 0.0);
            }

            Iterable iterable = this.modules;
            int bf = 0;
            int bk = 0;

            for (Object object1 : iterable) {
               int bt = bk++;
               boolean bl2 = false;
               if (bt < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               int bx = bt;
               Module module3 = (Module)object1;
               int bz = bx;
               int cc = 0;
               String string7 = this.getModName(module3);
               int cf = iFontRenderer.getStringWidth(string7);
               float cy = -(cf - module3.getSlide());
               byte b;
               if (StringsKt.equals((String)this.rectLeftValue.get(), "left", true)) {
                  b = 3;
                  {}
               } else {
                  b = 2;
               }

               float ch = cy + b;
               Color color = Color.getHSBColor(module3.getHue(), o, p);
               Intrinsics.checkExpressionValueIsNotNull(color, "Color.getHSBColor(module…, saturation, brightness)");
               int ck = color.getRGB();
               int cn = 0;
               cn = RenderUtils.SkyRainbow(
                  i[0] * ((Number)this.skyDistanceValue.get()).intValue() * 50,
                  ((Number)this.saturationValue.get()).floatValue(),
                  ((Number)this.brightnessValue.get()).floatValue()
               );
               int cp = 0;
               cp = RenderUtils.getRainbowOpaque(
                  ((Number)this.cRainbowSecValue.get()).intValue(),
                  ((Number)this.saturationValue.get()).floatValue(),
                  ((Number)this.brightnessValue.get()).floatValue(),
                  i[0] * 50 * ((Number)this.cRainbowDistValue.get()).intValue()
               );
               int cs = ColorUtils.fade(
                     new Color(
                        ((Number)this.colorRedValue.get()).intValue(),
                        ((Number)this.colorGreenValue.get()).intValue(),
                        ((Number)this.colorBlueValue.get()).intValue(),
                        ((Number)this.colorAlphaValue.get()).intValue()
                     ),
                     bz * ((Number)this.fadeDistanceValue.get()).intValue(),
                     100
                  )
                  .getRGB();
               i[0]--;
               Color color1 = ColorUtils.LiquidSlowly(
                  System.nanoTime(),
                  bz * ((Number)this.liquidSlowlyDistanceValue.get()).intValue(),
                  ((Number)this.saturationValue.get()).floatValue(),
                  ((Number)this.brightnessValue.get()).floatValue()
               );
               Integer integer2;
               if (color1 != null) {
                  integer2 = color1.getRGB();
                  {}
               } else {
                  integer2 = null;
               }

               Integer integer = integer2;
               if (integer == null) {
                  Intrinsics.throwNpe();
               }

               int ba = integer;
               float df = module3.getHigt();
               float dj = ch + cf;
               byte e;
               if (StringsKt.equals((String)this.rectLeftValue.get(), "right", true)) {
                  e = 3;
                  {}
               } else {
                  e = 2;
               }

               RenderUtils.drawRect(0.0F, df, dj + e, module3.getHigt() + g, m);
               float dl = module3.getHigt() + h;
               int do_xxx;
               if (StringsKt.equals(string, "Random", true)) {
                  do_xxx = ck;
                  {}
               } else if (StringsKt.equals(string, "Sky", true)) {
                  do_xxx = cn;
                  {}
               } else if (StringsKt.equals(string, "CRainbow", true)) {
                  do_xxx = cp;
                  {}
               } else if (StringsKt.equals(string, "LiquidSlowly", true)) {
                  do_xxx = ba;
                  {}
               } else if (StringsKt.equals(string, "Fade", true)) {
                  do_xxx = cs;
                  {}
               } else if (StringsKt.equals(string, "Gradinet", true)) {
                  Color color4 = VisualUtils.getGradientOffset(
                     new Color(
                        ((Number)this.colorRedValue.get()).intValue(),
                        ((Number)this.colorGreenValue.get()).intValue(),
                        ((Number)this.colorBlueValue.get()).intValue(),
                        1
                     ),
                     new Color(
                        ((Number)this.colorRedValue2.get()).intValue(),
                        ((Number)this.colorGreenValue2.get()).intValue(),
                        ((Number)this.colorBlueValue2.get()).intValue(),
                        1
                     ),
                     Math.abs(
                           (double)System.currentTimeMillis() / ((Number)this.gidentspeed.get()).intValue() + module3.getHigt() / iFontRenderer.getFontHeight()
                        )
                        / 10
                  );
                  Intrinsics.checkExpressionValueIsNotNull(color4, "VisualUtils.getGradientO…                 ) / 10))");
                  do_xxx = color4.getRGB();
                  {}
               } else {
                  do_xxx = k;
               }

               iFontRenderer.drawString(string7, ch, dl, do_xxx, bl);
               if (!StringsKt.equals((String)this.rectLeftValue.get(), "none", true)) {
                  int cz;
                  if (StringsKt.equals(string1, "Random", true)) {
                     cz = ck;
                     {}
                  } else if (StringsKt.equals(string1, "Sky", true)) {
                     cz = cn;
                     {}
                  } else if (StringsKt.equals(string1, "CRainbow", true)) {
                     cz = cp;
                     {}
                  } else if (StringsKt.equals(string1, "LiquidSlowly", true)) {
                     cz = ba;
                     {}
                  } else if (StringsKt.equals(string1, "Fade", true)) {
                     cz = cs;
                     {}
                  } else if (StringsKt.equals(string1, "Gradinet", true)) {
                     Color color2 = VisualUtils.getGradientOffset(
                        new Color(
                           ((Number)this.colorRedValue.get()).intValue(),
                           ((Number)this.colorGreenValue.get()).intValue(),
                           ((Number)this.colorBlueValue.get()).intValue(),
                           1
                        ),
                        new Color(
                           ((Number)this.colorRedValue2.get()).intValue(),
                           ((Number)this.colorGreenValue2.get()).intValue(),
                           ((Number)this.colorBlueValue2.get()).intValue(),
                           1
                        ),
                        Math.abs(
                              (double)System.currentTimeMillis() / ((Number)this.gidentspeed.get()).intValue()
                                 + module3.getHigt() / iFontRenderer.getFontHeight()
                           )
                           / 10
                     );
                     Intrinsics.checkExpressionValueIsNotNull(color2, "VisualUtils.getGradientO…                 ) / 10))");
                     cz = color2.getRGB();
                     {}
                  } else {
                     cz = l;
                  }

                  int bb = cz;
                  if (StringsKt.equals((String)this.rectLeftValue.get(), "left", true)) {
                     RenderUtils.drawRect(0.0F, module3.getHigt() - 1, 1.0F, module3.getHigt() + g, bb);
                     {}
                  } else if (StringsKt.equals((String)this.rectLeftValue.get(), "right", true)) {
                     RenderUtils.drawRect(ch + cf + 2, module3.getHigt(), ch + cf + 2 + 1, module3.getHigt() + g, bb);
                     {}
                  }
               }

               {}
            }

            {}
      }

      if (!MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
         AWTFontRenderer.Companion.setAssumeNonVolatile(false);
         GlStateManager.func_179117_G();
         return null;
      }

      this.x2 = Integer.MIN_VALUE;
      if (this.modules.isEmpty()) {
         Border border1;
         if (this.getSide().getHorizontal() == Side.Horizontal.LEFT) {
            border1 = new Border(0.0F, -1.0F, 20.0F, 20.0F);
            {}
         } else {
            border1 = new Border(0.0F, -1.0F, -20.0F, 20.0F);
         }

         return border1;
      } else {
         for (Module module2 : (List<Module>)this.modules) {
            switch (this.getSide().getHorizontal()) {
               case RIGHT:
               case MIDDLE:
                  int bp = -((int)module2.getSlide()) - 2;
                  if (this.x2 == Integer.MIN_VALUE || bp < this.x2) {
                     this.x2 = bp;
                     {}
                  }
                  break;
               case LEFT:
                  int bo = (int)module2.getSlide() + 14;
                  if (this.x2 == Integer.MIN_VALUE || bo > this.x2) {
                     this.x2 = bo;
                     {}
                  }
            }

            {}
         }

         float di;
         if (this.getSide().getVertical() == Side.Vertical.DOWN) {
            di = -n;
            {}
         } else {
            di = n;
         }

         this.y2 = di * this.modules.size();
         Border border;
         float do_xx = this.x2 - 7.0F;
         float do_x = this.y2;
         float borderOffset;
         if (this.getSide().getVertical() == Side.Vertical.DOWN) {
            borderOffset = 1.0F;
            {}
         } else {
            borderOffset = 0.0F;
         }

         border = new Border(0.0F, 0.0F, do_xx, do_x - borderOffset);
         return border;
      }
   }

   @Override
   public void updateElement() {
      Arraylist arraylist3;
      List list3;
      if ((Boolean)this.abcOrder.get()) {
         Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
         Arraylist arraylist = this;
         int i = 0;
         Iterable iterable1 = iterable;
         ArrayList collection = new ArrayList();
         int j = 0;

         for (Object object : iterable1) {
            boolean bl2;
            label70: {
               Module module = (Module)object;
               int k = 0;
               if (module.getArray()) {
                  boolean bl5;
                  if (StringsKt.equals((String)this.hAnimation.get(), "none", true)) {
                     bl5 = module.getState();
                     {}
                  } else if (wrJtVIdpxaOhUMduSpkT(module.getSlide(), 0) > 0) {
                     bl5 = true;
                     {}
                  } else {
                     bl5 = false;
                  }

                  if (bl5) {
                     bl2 = true;
                     {}
                     break label70;
                  }
               }

               bl2 = false;
            }

            if (bl2) {
               collection.add(object);
               {}
            }
         }

         List list = (List)collection;
         arraylist3 = arraylist;
         list3 = list;
         {}
      } else {
         Iterable iterable2 = LiquidBounce.INSTANCE.getModuleManager().getModules();
         Arraylist arraylist1 = this;
         int l = 0;
         Iterable iterable4 = iterable2;
         ArrayList collection1 = new ArrayList();
         int n = 0;

         for (Object object1 : iterable4) {
            boolean bl4;
            label83: {
               Module module1 = (Module)object1;
               int o = 0;
               if (module1.getArray()) {
                  boolean bl3;
                  if (StringsKt.equals((String)this.hAnimation.get(), "none", true)) {
                     bl3 = module1.getState();
                     {}
                  } else if (wrJtVIdpxaOhUMduSpkT(module1.getSlide(), 0) > 0) {
                     bl3 = true;
                     {}
                  } else {
                     bl3 = false;
                  }

                  if (bl3) {
                     bl4 = true;
                     {}
                     break label83;
                  }
               }

               bl4 = false;
            }

            if (bl4) {
               collection1.add(object1);
               {}
            }
         }

         List list1 = (List)collection1;
         iterable2 = list1;
         arraylist1 = arraylist1;
         l = 0;
         iterable4 = iterable2;
         boolean bl = false;
         Comparator comparator = new Arraylist$RecoveredAnonymous4(this);
         list1 = CollectionsKt.sortedWith(iterable4, comparator);
         arraylist3 = arraylist1;
         list3 = list1;
      }

      arraylist3.modules = list3;
      arraylist3 = this;
      if ((Boolean)this.abcOrder.get()) {
         list3 = CollectionsKt.toList(LiquidBounce.INSTANCE.getModuleManager().getModules());
         {}
      } else {
         Iterable iterable3 = LiquidBounce.INSTANCE.getModuleManager().getModules();
         Arraylist arraylist2 = this;
         int m = 0;
         Iterable iterable5 = iterable3;
         boolean bl1 = false;
         Comparator comparator1 = new Arraylist$RecoveredAnonymous2(this);
         List list2 = CollectionsKt.sortedWith(iterable5, comparator1);
         arraylist3 = arraylist2;
         list3 = CollectionsKt.toList(list2);
      }

      arraylist3.sortedModules = list3;
   }

   public final String getModTag(Module var1) {
      if ((Boolean)this.tags.get() && var1.getTag() != null) {
         StringBuilder stringBuilder = new StringBuilder().append(' ');
         String string1;
         if ((Boolean)this.tagsArrayColor.get()) {
            string1 = "";
            {}
         } else {
            string1 = "§7";
         }

         String string = stringBuilder.append(string1).toString();
         if (!StringsKt.equals((String)this.tagsStyleValue.get(), "default", true)) {
            stringBuilder = new StringBuilder().append(string).append(String.valueOf(((String)this.tagsStyleValue.get()).charAt(0)));
            if (!StringsKt.equals((String)this.tagsStyleValue.get(), "-", true) && !StringsKt.equals((String)this.tagsStyleValue.get(), "|", true)) {
               string1 = "";
            } else {
               string1 = " ";
               {}
            }

            string = stringBuilder.append(string1).toString();
         }

         string = string + var1.getTag();
         if (!StringsKt.equals((String)this.tagsStyleValue.get(), "default", true)
            && !StringsKt.equals((String)this.tagsStyleValue.get(), "-", true)
            && !StringsKt.equals((String)this.tagsStyleValue.get(), "|", true)) {
            string = string + String.valueOf(((String)this.tagsStyleValue.get()).charAt(1));
         }

         return string;
      } else {
         return "";
      }
   }

   @NotNull
   public final String getModName(@NotNull Module var1) {
      Intrinsics.checkParameterIsNotNull(var1, "mod");
      StringBuilder stringBuilder = new StringBuilder();
      String string7;
      if ((Boolean)this.nameBreak.get()) {
         string7 = var1.getName();
         {}
      } else {
         string7 = var1.getName();
      }

      String string = stringBuilder.append(string7).append(this.getModTag(var1)).toString();
      String string1 = (String)this.caseValue.get();
      boolean bl = false;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string4 = string1.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
      string1 = string4;
      switch (string1) {
         case "lower":
            {
               {}

               String string3 = string;
               boolean bl2 = false;
               if (string3 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string6 = string3.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string6, "(this as java.lang.String).toLowerCase()");
               string = string6;
               {}
            }
            break;
         case "upper":
            {
               {}

               String string2 = string;
               boolean bl1 = false;
               if (string2 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string5 = string2.toUpperCase();
               Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toUpperCase()");
               string = string5;
               {}
            }
      }

      return string;
   }

   public Arraylist(double var1, double var3, float var5, @NotNull Side var6) {
      super(recoveryCheckedConstructor1(var1, var6), var3, var5, var6);
      this.colorModeValue = new ListValue("Color", new String[]{"Custom", "Random", "Sky", "CRainbow", "LiquidSlowly", "Fade", "Gradinet"}, "Gradinet");
      this.blurValue = new BoolValue("Blur", false);
      this.blurStrength = new FloatValue("Blur-Strength", 0.0F, 0.0F, 30.0F);
      this.shadow = new BoolValue("ShadowText", true);
      this.shadowShaderValue = new BoolValue("Shadow", false);
      this.shadowNoCutValue = new BoolValue("Shadow-NoCut", false);
      this.shadowStrength = new IntegerValue("Shadow-Strength", 1, 1, 30);
      this.shadowColorMode = new ListValue("Shadow-Color", new String[]{"Background", "Text", "Custom"}, "Background");
      this.shadowColorRedValue = new IntegerValue("Shadow-Red", 0, 0, 255);
      this.shadowColorGreenValue = new IntegerValue("Shadow-Green", 111, 0, 255);
      this.shadowColorBlueValue = new IntegerValue("Shadow-Blue", 255, 0, 255);
      this.colorRedValue = new IntegerValue("Red", 0, 0, 255);
      this.colorGreenValue = new IntegerValue("Green", 111, 0, 255);
      this.colorBlueValue = new IntegerValue("Blue", 255, 0, 255);
      this.colorRedValue2 = new IntegerValue("R2", 0, 0, 255);
      this.colorGreenValue2 = new IntegerValue("G2", 111, 0, 255);
      this.colorBlueValue2 = new IntegerValue("B2", 255, 0, 255);
      this.gidentspeed = new IntegerValue("GidentSpeed", 100, 1, 1000);
      this.colorAlphaValue = new IntegerValue("Alpha", 255, 0, 255);
      this.fadeOffset = new FloatValue("Gradinet-Offset", 0.2F, 0.1F, 1.0F);
      this.fadeSpeed = new FloatValue("Gradinet-Speed", 2.0F, 1.0F, 10.0F);
      this.textRed = new IntegerValue("Gradinet-Red", 0, 0, 255);
      this.textGreen = new IntegerValue("Gradinet-Green", 0, 0, 255);
      this.textBlue = new IntegerValue("Gradinet-Blue", 255, 0, 255);
      this.textRed2 = new IntegerValue("Gradinet-Red-2", 25, 0, 255);
      this.textGreen2 = new IntegerValue("Gradinet-Green-2", 45, 0, 255);
      this.textBlue2 = new IntegerValue("Gradinet-Blue-2", 150, 0, 255);
      this.saturationValue = new FloatValue("Saturation", 0.9F, 0.0F, 1.0F);
      this.brightnessValue = new FloatValue("Brightness", 1.0F, 0.0F, 1.0F);
      this.skyDistanceValue = new IntegerValue("Sky-Distance", 2, 0, 4);
      this.cRainbowSecValue = new IntegerValue("CRainbow-Seconds", 2, 1, 10);
      this.cRainbowDistValue = new IntegerValue("CRainbow-Distance", 2, 1, 6);
      this.liquidSlowlyDistanceValue = new IntegerValue("LiquidSlowly-Distance", 90, 1, 90);
      this.fadeDistanceValue = new IntegerValue("Fade-Distance", 50, 1, 100);
      this.hAnimation = new ListValue("HorizontalAnimation", new String[]{"Default", "None", "Slide", "Astolfo"}, "None");
      this.vAnimation = new ListValue("VerticalAnimation", new String[]{"None", "LiquidSense", "Slide", "Rise", "Astolfo"}, "None");
      this.animationSpeed = new FloatValue("Animation-Speed", 0.25F, 0.01F, 1.0F);
      this.nameBreak = new BoolValue("NameBreak", true);
      this.abcOrder = new BoolValue("Alphabetical-Order", false);
      this.tags = new BoolValue("Tags", true);
      this.tagsStyleValue = new ListValue("TagsStyle", new String[]{"-", "|", "()", "[]", "<>", "Default"}, "-");
      this.backgroundColorRedValue = new IntegerValue("Background-R", 0, 0, 255);
      this.backgroundColorGreenValue = new IntegerValue("Background-G", 0, 0, 255);
      this.backgroundColorBlueValue = new IntegerValue("Background-B", 0, 0, 255);
      this.backgroundColorAlphaValue = new IntegerValue("Background-Alpha", 0, 0, 255);
      this.rectRightValue = new ListValue("Rect-Right", new String[]{"None", "Left", "Right", "Outline", "Special", "Top"}, "None");
      this.rectLeftValue = new ListValue("Rect-Left", new String[]{"None", "Left", "Right"}, "None");
      this.caseValue = new ListValue("Case", new String[]{"None", "Lower", "Upper"}, "None");
      this.spaceValue = new FloatValue("Space", 0.0F, 0.0F, 5.0F);
      this.textHeightValue = new FloatValue("TextHeight", 11.0F, 1.0F, 20.0F);
      this.textYValue = new FloatValue("TextY", 1.0F, 0.0F, 20.0F);
      this.tagsArrayColor = new BoolValue("TagsArrayColor", false);
      IFontRenderer iFontRenderer = Fonts.font40;
      Intrinsics.checkExpressionValueIsNotNull(Fonts.font40, "Fonts.font40");
      this.fontValue = new FontValue("Font", iFontRenderer);
      this.modules = CollectionsKt.emptyList();
      this.sortedModules = CollectionsKt.emptyList();
      this.fontRenderer = Fonts.bold40;
   }

   public Arraylist(double x, double y, float scale, Side side, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
      this((mask & 1) != 0 ? 1.0 : x, (mask & 2) != 0 ? 2.0 : y, (mask & 4) != 0 ? 1.0F : scale, (mask & 8) != 0 ? new Side(Side.Horizontal.RIGHT, Side.Vertical.UP) : side);
   }

   public Arraylist() {
      this(0.0, 0.0, 0.0F, null, 15, null);
   }

   private static int lhbvNhDdUt(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int NyORXVjpykxoAC(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int wrJtVIdpxaOhUMduSpkT(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

    private static double recoveryCheckedConstructor1(double result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "side");
        return result;
    }
}
