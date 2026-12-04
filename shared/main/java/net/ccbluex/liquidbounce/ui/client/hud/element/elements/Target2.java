package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.ITextureManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.recovered.custom.variant1.Palette;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.EaseUtils;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.PlayerUtils;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name = "Target2")
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\tH\u0002J\u0018\u0010,\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\n\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0018\u00100\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\tH\u0002JX\u00101\u001a\u00020)2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\b\b\u0002\u0010=\u001a\u00020\tJ<\u00101\u001a\u00020)2\u0006\u00102\u001a\u0002032\b\b\u0002\u00104\u001a\u0002082\b\b\u0002\u00105\u001a\u0002082\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\b\b\u0002\u0010=\u001a\u00020\tJ\u0018\u0010>\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010?\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010@\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\tH\u0002J\u0018\u0010A\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010B\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J(\u0010C\u001a\u00020)2\u0006\u00102\u001a\u0002032\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u0006\u0010D\u001a\u00020\tH\u0002J\u0018\u0010E\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010F\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010G\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010H\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010I\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010J\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0018\u0010K\u001a\u00020)2\u0006\u0010*\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002J\u0012\u0010L\u001a\u00020\t2\b\u0010M\u001a\u0004\u0018\u00010$H\u0002J\n\u0010N\u001a\u0004\u0018\u00010/H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O",
   d2 = {
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Target2;",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;",
         "()V",
         "animSpeedValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "backgroundalpha",
         "getBackgroundalpha",
         "()Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "bg",
         "",
         "getBg",
         "()F",
         "setBg",
         "(F)V",
         "blueValue",
         "changeTime",
         "",
         "counter1",
         "",
         "counter2",
         "decimalFormat",
         "Ljava/text/DecimalFormat;",
         "displayPercent",
         "easingHP",
         "fontValue",
         "Lnet/ccbluex/liquidbounce/value/FontValue;",
         "gblueValue",
         "ggreenValue",
         "gredValue",
         "greenValue",
         "lastChangeHealth",
         "lastHealth",
         "lastUpdate",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "prevTarget",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "redValue",
         "switchAnimSpeedValue",
         "switchModeValue",
         "drawAstolfo",
         "",
         "target",
         "nowAnimHP",
         "drawBest",
         "easingHealth",
         "drawElement",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;",
         "drawFlux",
         "drawHead",
         "skin",
         "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;",
         "x",
         "y",
         "scale",
         "width",
         "",
         "height",
         "red",
         "green",
         "blue",
         "alpha",
         "drawLiquid",
         "drawMoon",
         "drawNovo",
         "drawRise",
         "drawRomantic",
         "drawRomanticHead",
         "hurtPercent",
         "drawSparklingWater",
         "drawTenacity",
         "drawWaterMelon",
         "drawZamorozka",
         "drawnewnovo",
         "drawnovoline2",
         "drawnovoline3",
         "getHealth",
         "entity",
         "getTBorder",
         "LiquidBounce"
   }
)
public final class Target2 extends Element {
   public final ListValue modeValue = new ListValue(
      "Mode",
      new String[]{
         "Romantic",
         "WaterMelon",
         "SparklingWater",
         "Best",
         "Novoline",
         "Astolfo",
         "Liquid",
         "Flux",
         "Rise",
         "Zamorozka",
         "novoline2",
         "moon",
         "novoline3",
         "newnovoline",
         "tenacity"
      },
      "Rise"
   );
   public final ListValue switchModeValue = new ListValue("SwitchMode", new String[]{"Slide", "Zoom", "None"}, "Slide");
   public final IntegerValue animSpeedValue = new IntegerValue("AnimSpeed", 10, 5, 20);
   public final IntegerValue switchAnimSpeedValue = new IntegerValue("SwitchAnimSpeed", 20, 5, 40);
   public final FontValue fontValue;
   @NotNull
   public final IntegerValue backgroundalpha;
   public final IntegerValue redValue;
   public final IntegerValue greenValue;
   public final IntegerValue blueValue;
   public final IntegerValue gredValue;
   public final IntegerValue ggreenValue;
   public final IntegerValue gblueValue;
   public float easingHP;
   public IEntityLivingBase prevTarget;
   public float lastHealth;
   public float lastChangeHealth;
   public long changeTime;
   public float displayPercent;
   public float bg;
   public long lastUpdate;
   public final DecimalFormat decimalFormat;
   public final int[] counter1;
   public final int[] counter2;

   @NotNull
   public final IntegerValue getBackgroundalpha() {
      return this.backgroundalpha;
   }

   public final float getBg() {
      return this.bg;
   }

   public final void setBg(float var1) {
      this.bg = var1;
   }

   public final float getHealth(IEntityLivingBase var1) {
      float f;
      if (var1 != null && !var1.isDead()) {
         f = var1.getHealth();
      } else {
         f = 0.0F;
         {}
      }

      return f;
   }

   @Nullable
   @Override
   public Border drawElement() {
      IEntityLivingBase iEntityLivingBase = LiquidBounce.INSTANCE.getCombatManager().getTarget();
      long l = System.currentTimeMillis();
      float f = (float)(l - this.lastUpdate) / (((Number)this.switchAnimSpeedValue.get()).floatValue() * 50.0F);
      this.lastUpdate = System.currentTimeMillis();
      if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
         iEntityLivingBase = MinecraftInstance.mc.getThePlayer();
      }

      if (iEntityLivingBase != null) {
         this.prevTarget = iEntityLivingBase;
      }

      if (this.prevTarget != null) {
         {}

         if (iEntityLivingBase != null) {
            if (vVFgeefIqWw(this.displayPercent, 1) < 0) {
               this.displayPercent += f;
            }

            if (KDRDnDcVgBAVldEDr(this.displayPercent, 1) > 0) {
               this.displayPercent = 1.0F;
               {}
            }
         } else {
            if (KDRDnDcVgBAVldEDr(this.displayPercent, 0) > 0) {
               this.displayPercent -= f;
            }

            if (vVFgeefIqWw(this.displayPercent, 0) < 0) {
               this.displayPercent = 0.0F;
               this.prevTarget = (IEntityLivingBase)null;
               return this.getTBorder();
            }
         }

         if (vVFgeefIqWw(this.getHealth(this.prevTarget), this.lastHealth) != 0) {
            this.lastChangeHealth = this.lastHealth;
            this.lastHealth = this.getHealth(this.prevTarget);
            this.changeTime = l;
         }

         float h;
         if (qfipFEYQjHlBtRZCTupO(l - ((Number)this.animSpeedValue.get()).intValue() * 50, this.changeTime) < 0) {
            h = this.getHealth(this.prevTarget)
               + (this.lastChangeHealth - this.getHealth(this.prevTarget))
                  * (1 - (float)(l - this.changeTime) / (((Number)this.animSpeedValue.get()).floatValue() * 50.0F));
            {}
         } else {
            h = this.getHealth(this.prevTarget);
         }

         float g = h;
         String string = (String)this.switchModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         string = string1;
         switch (string) {
            case "zoom":
               {
                  Border border1 = this.getTBorder();
                  if (border1 == null) {
                     return null;
                  }

                  {}

                  Border border = border1;
                  GL11.glScalef(this.displayPercent, this.displayPercent, this.displayPercent);
                  GL11.glTranslatef(
                     border.getX2() * 0.5F * (1 - this.displayPercent) / this.displayPercent,
                     border.getY2() * 0.5F * (1 - this.displayPercent) / this.displayPercent,
                     0.0F
                  );
                  {}
               }
               break;
            case "slide":
               {
                  {}

                  double e = EaseUtils.INSTANCE.easeInOutExpo(1.0 - this.displayPercent);
                  IClassProvider iClassProvider = MinecraftInstance.classProvider;
                  IMinecraft iMinecraft = MinecraftInstance.mc;
                  Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "mc");
                  double d = iClassProvider.createScaledResolution(iMinecraft).getScaledWidth() - this.getRenderX();
                  GL11.glTranslated(d * e, 0.0, 0.0);
                  {}
               }
         }

         string = (String)this.modeValue.get();
         bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string2 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
         string = string2;
         switch (string) {
            case "newnovoline":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawnewnovo(this.prevTarget, g);
                  {}
               }
               break;
            case "tenacity":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawTenacity(this.prevTarget, g);
                  {}
               }
               break;
            case "sparklingwater":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawSparklingWater(this.prevTarget, g);
                  {}
               }
               break;
            case "liquid":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawLiquid(this.prevTarget, g);
                  {}
               }
               break;
            case "astolfo":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawAstolfo(this.prevTarget, g);
                  {}
               }
               break;
            case "novoline2":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawnovoline2(this.prevTarget, g);
                  {}
               }
               break;
            case "novoline3":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawnovoline3(this.prevTarget, g);
                  {}
               }
               break;
            case "romantic":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawRomantic(this.prevTarget, g);
                  {}
               }
               break;
            case "best":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawBest(this.prevTarget, g);
                  {}
               }
               break;
            case "flux":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawFlux(this.prevTarget, g);
                  {}
               }
               break;
            case "moon":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawMoon(this.prevTarget, g);
                  {}
               }
               break;
            case "rise":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawRise(this.prevTarget, g);
                  {}
               }
               break;
            case "zamorozka":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawZamorozka(this.prevTarget, g);
                  {}
               }
               break;
            case "novoline":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawNovo(this.prevTarget, g);
                  {}
               }
               break;
            case "watermelon":
               {
                  {}

                  if (this.prevTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  this.drawWaterMelon(this.prevTarget, g);
                  {}
               }
         }

         return this.getTBorder();
      } else {
         return this.getTBorder();
      }
   }

   public final void drawWaterMelon(IEntityLivingBase var1, float var2) {
      RenderUtils.drawRoundedCornerRect(-1.5F, 2.5F, 152.5F, 52.5F, 5.0F, new Color(0, 0, 0, 26).getRGB());
      RenderUtils.drawRoundedCornerRect(-1.0F, 2.0F, 152.0F, 52.0F, 5.0F, new Color(0, 0, 0, 26).getRGB());
      RenderUtils.drawRoundedCornerRect(-0.5F, 1.5F, 151.5F, 51.5F, 5.0F, new Color(0, 0, 0, 40).getRGB());
      RenderUtils.drawRoundedCornerRect(-0.0F, 1.0F, 151.0F, 51.0F, 5.0F, new Color(0, 0, 0, 60).getRGB());
      RenderUtils.drawRoundedCornerRect(0.5F, 0.5F, 150.5F, 50.5F, 5.0F, new Color(0, 0, 0, 50).getRGB());
      RenderUtils.drawRoundedCornerRect(1.0F, 0.0F, 150.0F, 50.0F, 5.0F, new Color(0, 0, 0, 50).getRGB());
      float f = PlayerExtensionKt.getHurtPercent(var1);
      float h;
      if (dpaWlWSUverqsyPrnWK(f, 0.0F) == 0) {
         h = 1.0F;
         {}
      } else if (dpaWlWSUverqsyPrnWK(f, 0.5F) < 0) {
         h = 1 - 0.1F * f * 2;
         {}
      } else {
         h = 0.9F + 0.1F * (f - 0.5F) * 2;
      }

      float g = h;
      int i = 35;
      GL11.glPushMatrix();
      GL11.glTranslatef(5.0F, 5.0F, 0.0F);
      GL11.glScalef(g, g, g);
      GL11.glTranslatef(i * 0.5F * (1 - g) / g, i * 0.5F * (1 - g) / g, 0.0F);
      GL11.glColor4f(1.0F, 1 - f, 1 - f, 1.0F);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      ITextureManager iTextureManager = MinecraftInstance.mc.getTextureManager();
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      iTextureManager.bindTexture(iNetworkPlayerInfo.getLocationSkin());
      RenderUtils.drawScaledCustomSizeModalCircle(5, 5, 8.0F, 8.0F, 8, 8, 30, 30, 64.0F, 64.0F);
      RenderUtils.drawScaledCustomSizeModalCircle(5, 5, 40.0F, 8.0F, 8, 8, 30, 30, 64.0F, 64.0F);
      GL11.glPopMatrix();
      IFontRenderer iFontRenderer = Fonts.font35;
      String string = String.valueOf(var1.getName());
      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 45.0F, 12.0F, color.getRGB());
      DecimalFormat decimalFormatx = new DecimalFormat("0.00");
      Fonts.font30.drawString("Armor " + decimalFormatx.format(PlayerUtils.INSTANCE.getAr(var1) * 100) + '%', 45.0F, 24.0F, new Color(200, 200, 200).getRGB());
      RenderUtils.drawRoundedCornerRect(45.0F, 32.0F, 145.0F, 42.0F, 5.0F, new Color(0, 0, 0, 100).getRGB());
      RenderUtils.drawRoundedCornerRect(45.0F, 32.0F, 45.0F + var2 / var1.getMaxHealth() * 100.0F, 42.0F, 5.0F, ColorUtils.rainbow().getRGB());
      Fonts.font30.drawString(decimalFormatx.format(var2 / var1.getMaxHealth() * 100) + '%', 80.0F, 34.0F, new Color(255, 255, 255).getRGB(), true);
   }

   public final void drawRomantic(IEntityLivingBase var1, float var2) {
      float f = (float)this.getRenderX();
      float g = (float)this.getRenderY();
      GL11.glTranslated(-this.getRenderX(), -this.getRenderY(), 0.0);
      GL11.glTranslated(this.getRenderX(), this.getRenderY(), 0.0);
      IFontRenderer iFontRenderer1 = Fonts.font30;
      String string1 = var1.getName();
      if (string1 == null) {
         Intrinsics.throwNpe();
      }

      float h = 26.0F + RangesKt.coerceAtLeast(iFontRenderer1.getStringWidth(string1), 90);
      float i = 24.0F;
      float j = var1.getHurtTime() / 10.0F;
      float l;
      if (XoBHbMEpfbCGeJlLdF(j, 0.0F) == 0) {
         l = 1.0F;
         {}
      } else if (XoBHbMEpfbCGeJlLdF(j, 0.5F) < 0) {
         l = 1 - 0.2F * j * 2;
         {}
      } else {
         l = 0.8F + 0.2F * (j - 0.5F) * 2;
      }

      float k = l;
      RenderUtils.drawRect(0.0F, 0.0F, h, 38.0F, new Color(0, 0, 0, 30));
      RenderUtils.drawShadowWithCustomAlpha(0.0F, 0.0F, h, 38.0F, 255.0F);
      GL11.glPushMatrix();
      GL11.glTranslatef(5.0F, 5.0F, 0.0F);
      GL11.glScalef(k, k, k);
      GL11.glTranslatef(i * 0.5F * (1 - k) / k, i * 0.5F * (1 - k) / k, 0.0F);
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo != null) {
         IResourceLocation iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
         this.drawRomanticHead(iResourceLocation, 24, 24, j);
      }

      GL11.glPopMatrix();
      if (vJurFQxdrSUqxfJkZ(var2, var1.getHealth()) > 0) {
         RenderUtils.drawRect(34.0F, 20.0F, 34.0F + (h - 42.0F) * (var2 / var1.getMaxHealth()), 28.0F, new Color(255, 10, 10));
      }

      GlStateManager.func_179117_G();
      IFontRenderer iFontRenderer = Fonts.font30;
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      iFontRenderer.drawString(string, 34.0F, 20.0F - Fonts.font30.getFontHeight(), new Color(255, 255, 255).getRGB());
      RenderUtils.drawRect(34.0F, 20.0F, h - 8.0F, 28.0F, new Color(61, 61, 61, 50));
      RenderUtils.drawRect(34.0F, 20.0F, 34.0F + var2 / var1.getMaxHealth() * (h - 42.0F), 28.0F, new Color(255, 255, 255));
      if (XoBHbMEpfbCGeJlLdF(var2, var1.getHealth()) < 0) {
         RenderUtils.drawRect(
            var2 / var1.getMaxHealth() * (h - 42.0F) + 34.0F,
            20.0F,
            var1.getHealth() / var1.getMaxHealth() * (h - 42.0F) + 34.0F,
            28.0F,
            new Color(255, 255, 255).getRGB()
         );
      }
   }

   public final void drawRomanticHead(IResourceLocation var1, int var2, int var3, float var4) {
      GL11.glColor4f(1.0F, 1.0F - var4, 1.0F - var4, 1.0F);
      MinecraftInstance.mc.getTextureManager().bindTexture(var1);
      Gui.func_152125_a(2, 2, 8.0F, 8.0F, 8, 8, var2, var3, 64.0F, 64.0F);
   }

   public final void drawSparklingWater(IEntityLivingBase var1, float var2) {
      RenderUtils.drawRoundedCornerRect(-1.5F, 2.5F, 152.5F, 52.5F, 5.0F, new Color(0, 0, 0, 26).getRGB());
      RenderUtils.drawRoundedCornerRect(-1.0F, 2.0F, 152.0F, 52.0F, 5.0F, new Color(0, 0, 0, 26).getRGB());
      RenderUtils.drawRoundedCornerRect(-0.5F, 1.5F, 151.5F, 51.5F, 5.0F, new Color(0, 0, 0, 40).getRGB());
      RenderUtils.drawRoundedCornerRect(-0.0F, 1.0F, 151.0F, 51.0F, 5.0F, new Color(0, 0, 0, 60).getRGB());
      RenderUtils.drawRoundedCornerRect(0.5F, 0.5F, 150.5F, 50.5F, 5.0F, new Color(0, 0, 0, 50).getRGB());
      RenderUtils.drawRoundedCornerRect(1.0F, 0.0F, 150.0F, 50.0F, 5.0F, new Color(0, 0, 0, 50).getRGB());
      if (var1.getHurtTime() > 1) {
         GL11.glColor4f(1.0F, 0.0F, 0.0F, 0.5F);
         RenderUtils.drawEntityOnScreen(25, 48, 32, var1);
         {}
      } else {
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         RenderUtils.drawEntityOnScreen(25, 45, 30, var1);
      }

      IFontRenderer iFontRenderer = Fonts.font35;
      String string = String.valueOf(var1.getName());
      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 45.0F, 6.0F, color.getRGB());
      DecimalFormat decimalFormatx = new DecimalFormat("0.00");
      Fonts.font30.drawString("Armor " + decimalFormatx.format(PlayerUtils.INSTANCE.getAr(var1) * 100) + '%', 45.0F, 40.0F, new Color(200, 200, 200).getRGB());
      RenderUtils.drawRoundedCornerRect(45.0F, 23.0F, 145.0F, 33.0F, 5.0F, new Color(0, 0, 0, 100).getRGB());
      RenderUtils.drawRoundedCornerRect(45.0F, 23.0F, 45.0F + var2 / var1.getMaxHealth() * 100.0F, 33.0F, 5.0F, ColorUtils.rainbow().getRGB());
      Fonts.font30.drawString(decimalFormatx.format(var2 / var1.getMaxHealth() * 100) + '%', 80.0F, 25.0F, new Color(255, 255, 255).getRGB(), true);
   }

   public final void drawAstolfo(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      Color color = RenderUtils.skyRainbow(1, 1.0F, 0.9F);
      float f = var2 / var1.getMaxHealth();
      RenderUtils.drawRect(0.0F, 0.0F, 140.0F, 60.0F, new Color(0, 0, 0, 110).getRGB());
      ColorUtils colorUtils = ColorUtils.INSTANCE;
      Intrinsics.checkExpressionValueIsNotNull(color, "color");
      RenderUtils.drawRect(3.0F, 55.0F, 137.0F, 58.0F, colorUtils.reAlpha(color, 100).getRGB());
      RenderUtils.drawRect(3.0F, 55.0F, 3 + f * 134.0F, 58.0F, color.getRGB());
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      RenderUtils.drawEntityOnScreen(18, 46, 20, var1);
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      iFontRenderer.drawStringWithShadow(string, 37, 6, -1);
      GL11.glPushMatrix();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      iFontRenderer.drawString(MathKt.roundToInt(this.getHealth(var1)) + " ❤", 19, 9, color.getRGB());
      GL11.glPopMatrix();
   }

   public final void drawNovo(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      Color color = ColorUtils.healthColor$default(this.getHealth(var1), var1.getMaxHealth(), 0, 4, null);
      Color color1 = ColorUtils.INSTANCE.darker(color, 0.6F);
      float f = 33.0F + MathKt.roundToInt(this.getHealth(var1) / var1.getMaxHealth() * 10000) / 100;
      RenderUtils.drawRect(0.0F, 0.0F, 140.0F, 40.0F, new Color(40, 40, 40).getRGB());
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      Color color2 = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 33, 5, color2.getRGB());
      RenderUtils.drawEntityOnScreen(20, 35, 15, var1);
      RenderUtils.drawRect(f, 18.0F, 33.0F + MathKt.roundToInt(var2 / var1.getMaxHealth() * 10000) / 100, 25.0F, color1);
      RenderUtils.drawRect(33.0F, 18.0F, f, 25.0F, color);
      color2 = Color.RED;
      Intrinsics.checkExpressionValueIsNotNull(Color.RED, "Color.RED");
      iFontRenderer.drawString("❤", 33, 30, color2.getRGB());
      string = this.decimalFormat.format(this.getHealth(var1));
      Intrinsics.checkExpressionValueIsNotNull(string, "decimalFormat.format(getHealth(target))");
      color2 = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 43, 30, color2.getRGB());
   }

   public final void drawHead(@NotNull IResourceLocation var1, int var2, int var3, int var4, int var5, float var6) {
      Intrinsics.checkParameterIsNotNull(var1, "skin");
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glDepthMask(false);
      OpenGlHelper.func_148821_a(770, 771, 1, 0);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, var6);
      MinecraftInstance.mc.getTextureManager().bindTexture(var1);
      Gui.func_152125_a(var2, var3, 8.0F, 8.0F, 8, 8, var4, var5, 64.0F, 64.0F);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
   }

   public final void drawHead(
      @NotNull IResourceLocation var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      Intrinsics.checkParameterIsNotNull(var1, "skin");
      GL11.glPushMatrix();
      GL11.glTranslatef(var2, var3, 0.0F);
      GL11.glScalef(var4, var4, var4);
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glDepthMask(false);
      OpenGlHelper.func_148821_a(770, 771, 1, 0);
      GL11.glColor4f(
         RangesKt.coerceIn(var7, 0.0F, 1.0F), RangesKt.coerceIn(var8, 0.0F, 1.0F), RangesKt.coerceIn(var9, 0.0F, 1.0F), RangesKt.coerceIn(var10, 0.0F, 1.0F)
      );
      MinecraftInstance.mc.getTextureManager().bindTexture(var1);
      Gui.func_152125_a(0, 0, 8.0F, 8.0F, 8, 8, var5, var6, 64.0F, 64.0F);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
      GL11.glPopMatrix();
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public final void drawLiquid(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer1 = Fonts.font40;
      String string2 = var1.getName();
      if (string2 == null) {
         Intrinsics.throwNpe();
      }

      float f = RangesKt.coerceAtLeast(38 + iFontRenderer1.getStringWidth(string2), 118);
      Color color = Color.BLACK;
      Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
      int j = color.getRGB();
      Color color1 = Color.BLACK;
      Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
      RenderUtils.drawBorderedRect(0.0F, 0.0F, f, 36.0F, 3.0F, j, color1.getRGB());
      if (WcXENqujgOq(var2, this.getHealth(var1)) > 0) {
         RenderUtils.drawRect(0.0F, 34.0F, var2 / var1.getMaxHealth() * f, 36.0F, new Color(252, 185, 65).getRGB());
      }

      RenderUtils.drawRect(0.0F, 34.0F, this.getHealth(var1) / var1.getMaxHealth() * f, 36.0F, new Color(252, 96, 66).getRGB());
      if (IZrdAUXlfquSfAM(var2, this.getHealth(var1)) < 0) {
         RenderUtils.drawRect(var2 / var1.getMaxHealth() * f, 34.0F, this.getHealth(var1) / var1.getMaxHealth() * f, 36.0F, new Color(44, 201, 144).getRGB());
      }

      String string = var1.getName();
      boolean bl = false;
      boolean bl1 = false;
      String string1 = string;
      int i = 0;
      if (string1 == null) {
         Intrinsics.throwNpe();
      }

      Fonts.font40.drawString(string1, 36, 3, 16777215);
      IFontRenderer iFontRenderer = Fonts.font35;
      StringBuilder stringBuilder = new StringBuilder().append("Distance: ");
      DecimalFormat decimalFormatx = this.decimalFormat;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      iFontRenderer.drawString(
         stringBuilder.append(decimalFormatx.format(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, var1))).toString(), 36, 15, 16777215
      );
      INetworkPlayerInfo iNetworkPlayerInfo1 = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo1 == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo1.getLocationSkin(), 2, 2, 30, 30);
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo != null) {
         Fonts.font35.drawString("Ping: " + RangesKt.coerceAtLeast(iNetworkPlayerInfo.getResponseTime(), 0), 36, 24, 16777215);
      }
   }

   public final void drawZamorozka(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      RenderUtils.drawCircleRect(0.0F, 0.0F, 150.0F, 55.0F, 5.0F, new Color(0, 0, 0, 70).getRGB());
      RenderUtils.drawRect(7.0F, 7.0F, 35.0F, 40.0F, new Color(0, 0, 0, 70).getRGB());
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      RenderUtils.drawEntityOnScreen(21, 38, 15, var1);
      float f = 136.0F;
      RenderUtils.drawCircleRect(7.0F, 45.0F, 143.0F, 50.0F, 2.5F, new Color(0, 0, 0, 70).getRGB());
      RenderUtils.drawCircleRect(
         7.0F, 45.0F, 7 + RangesKt.coerceAtLeast(var2 / var1.getMaxHealth() * f, 5.0F), 50.0F, 2.5F, ColorUtils.INSTANCE.rainbowWithAlpha(90).getRGB()
      );
      RenderUtils.drawCircleRect(
         7.0F, 45.0F, 7 + RangesKt.coerceAtLeast(var1.getHealth() / var1.getMaxHealth() * f, 5.0F), 50.0F, 2.5F, ColorUtils.rainbow().getRGB()
      );
      RenderUtils.drawCircleRect(
         43.0F, 15.0F - iFontRenderer.getFontHeight(), 143.0F, 17.0F, (iFontRenderer.getFontHeight() + 1) * 0.45F, new Color(0, 0, 0, 70).getRGB()
      );
      StringBuilder stringBuilder = new StringBuilder().append(var1.getName()).append(' ');
      String string2;
      if (EntityUtils.INSTANCE.getPing2(var1.asEntityPlayer()) != -1) {
         string2 = "§f" + EntityUtils.INSTANCE.getPing2(var1.asEntityPlayer()) + "ms";
         {}
      } else {
         string2 = "";
      }

      iFontRenderer.drawCenteredString(
         stringBuilder.append(string2).toString(), 93.0F, 16.0F - iFontRenderer.getFontHeight(), ColorUtils.rainbow().getRGB(), false
      );
      String string = "Health: " + this.decimalFormat.format(var2) + " §7/ " + this.decimalFormat.format(var1.getMaxHealth());
      int i = 11 + iFontRenderer.getFontHeight();
      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 43, i, color.getRGB());
      stringBuilder = new StringBuilder().append("Distance: ");
      DecimalFormat decimalFormatx = this.decimalFormat;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      String string1 = stringBuilder.append(decimalFormatx.format(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, var1))).toString();
      i = 11 + iFontRenderer.getFontHeight() * 2;
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string1, 43, i, color.getRGB());
   }

   public final void drawMoon(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer;
      String string;
      int i;
      float f;
      label43: {
         iFontRenderer = (IFontRenderer)this.fontValue.get();
         string = this.decimalFormat.format(var2);
         i = RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(var1.getName() + "  " + string + " hp"), 75);
         GL11.glEnable(3042);
         GL11.glDisable(3553);
         GL11.glBlendFunc(770, 771);
         GL11.glEnable(2848);
         GL11.glShadeModel(7425);
         f = 5 + iFontRenderer.getFontHeight() + 3.0F;
         float g = 5;
         String string4 = this.decimalFormat.format(var1.getMaxHealth());
         Intrinsics.checkExpressionValueIsNotNull(string4, "decimalFormat.format(target.maxHealth)");
         int j = (int)(g + (135 - iFontRenderer.getStringWidth(string4)) * (var2 / var1.getMaxHealth()));
         byte b = 5;
         IntProgression intProgression = RangesKt.step(new IntRange(b, j), 5);
         int k = intProgression.getFirst();
         int l = intProgression.getLast();
         int m = intProgression.getStep();
         if (m >= 0) {
            if (k > l) {
               break label43;
            }

            {}
         } else if (k < l) {
            break label43;
         }

         while (true) {
            double d = RangesKt.coerceAtMost(k + 5, j);
            RenderUtils.quickDrawGradientSideways(
               k - 5.0,
               0.0,
               45.0 + i - 1,
               1.0,
               ColorUtils.hslRainbow$default(ColorUtils.INSTANCE, k, 0.0F, 0.0F, 10, 0, 22, null).getRGB(),
               ColorUtils.hslRainbow$default(ColorUtils.INSTANCE, (int)d, 0.0F, 0.0F, 0, 0, 22, null).getRGB()
            );
            if (k == l) {
               break;
            }

            k += m;
            {}
         }
      }

      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      RenderUtils.drawRect(37.0F, f + 5, 37.0F + i, f + 13, new Color(0, 0, 0, 100).getRGB());
      if (AgQlGzbwbDQEJFcAxSEq(var1.getHealth(), var1.getMaxHealth()) <= 0) {
         RenderUtils.drawCircleRect(
            37.0F, f + 5, 37.0F + MathKt.roundToInt(var2 / var1.getMaxHealth() * 8100) / 100, f + 13, 3.0F, new Color(0, 255, 0).getRGB()
         );
      }

      if (AgQlGzbwbDQEJFcAxSEq(var1.getHealth(), var1.getMaxHealth() / 2) < 0) {
         RenderUtils.drawCircleRect(
            37.0F, f + 5, 37.0F + MathKt.roundToInt(var2 / var1.getMaxHealth() * 8100) / 100, f + 13, 3.0F, new Color(255, 255, 0).getRGB()
         );
      }

      if (AgQlGzbwbDQEJFcAxSEq(var1.getHealth(), var1.getMaxHealth() / 4) < 0) {
         RenderUtils.drawCircleRect(
            37.0F, f + 5, 37.0F + MathKt.roundToInt(var2 / var1.getMaxHealth() * 8100) / 100, f + 13, 3.0F, new Color(255, 0, 0).getRGB()
         );
      }

      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      String string3 = var1.getName();
      if (string3 == null) {
         Intrinsics.throwNpe();
      }

      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string3, 37, 5, color.getRGB());
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo.getLocationSkin(), 2, 2, 32, 32);
      GL11.glScaled(0.7, 0.7, 0.7);
      String string1 = string + " hp";
      boolean bl = false;
      boolean bl1 = false;
      String string2 = string1;
      int n = 0;
      color = Color.LIGHT_GRAY;
      Intrinsics.checkExpressionValueIsNotNull(Color.LIGHT_GRAY, "Color.LIGHT_GRAY");
      iFontRenderer.drawString(string2, 53, 23, color.getRGB());
   }

   public final void drawRise(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      RenderUtils.drawCircleRect(0.0F, 0.0F, 150.0F, 50.0F, 5.0F, new Color(0, 0, 0, 130).getRGB());
      float f = PlayerExtensionKt.getHurtPercent(var1);
      float h;
      if (SGbVeqNhZLscyYtE(f, 0.0F) == 0) {
         h = 1.0F;
         {}
      } else if (SGbVeqNhZLscyYtE(f, 0.5F) < 0) {
         h = 1 - 0.2F * f * 2;
         {}
      } else {
         h = 0.8F + 0.2F * (f - 0.5F) * 2;
      }

      float g = h;
      int i = 30;
      GL11.glPushMatrix();
      GL11.glTranslatef(5.0F, 5.0F, 0.0F);
      GL11.glScalef(g, g, g);
      GL11.glTranslatef(i * 0.5F * (1 - g) / g, i * 0.5F * (1 - g) / g, 0.0F);
      GL11.glColor4f(1.0F, 1 - f, 1 - f, 1.0F);
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.quickDrawHead(iNetworkPlayerInfo.getLocationSkin(), 0, 0, i, i);
      GL11.glPopMatrix();
      String string1 = "Name " + var1.getName();
      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string1, 40, 11, color.getRGB());
      StringBuilder stringBuilder = new StringBuilder().append("Distance ");
      DecimalFormat decimalFormatx = this.decimalFormat;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      int j;
      label39: {
         string1 = stringBuilder.append(decimalFormatx.format(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, var1)))
            .append(" Hurt ")
            .append(var1.getHurtTime())
            .toString();
         int o = 11 + iFontRenderer.getFontHeight();
         color = Color.WHITE;
         Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
         iFontRenderer.drawString(string1, 40, o, color.getRGB());
         GL11.glEnable(3042);
         GL11.glDisable(3553);
         GL11.glBlendFunc(770, 771);
         GL11.glEnable(2848);
         GL11.glShadeModel(7425);
         Target2$drawRise$Recovered1 recovered1 = Target2$drawRise$Recovered1.INSTANCE;
         h = 5;
         String string = this.decimalFormat.format(var1.getMaxHealth());
         Intrinsics.checkExpressionValueIsNotNull(string, "decimalFormat.format(target.maxHealth)");
         j = (int)(h + (135 - iFontRenderer.getStringWidth(string)) * (var2 / var1.getMaxHealth()));
         byte b = 5;
         IntProgression intProgression = RangesKt.step(new IntRange(b, j), 5);
         int k = intProgression.getFirst();
         int l = intProgression.getLast();
         int m = intProgression.getStep();
         if (m >= 0) {
            if (k > l) {
               break label39;
            }

            {}
         } else if (k < l) {
            break label39;
         }

         while (true) {
            recovered1.invoke(k, RangesKt.coerceAtMost(k + 5, j));
            if (k == l) {
               break;
            }

            k += m;
            {}
         }
      }

      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      string1 = this.decimalFormat.format(var2);
      Intrinsics.checkExpressionValueIsNotNull(string1, "decimalFormat.format(easingHealth)");
      int n = j + 5;
      int p = 43 - iFontRenderer.getFontHeight() / 2;
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string1, n, p, color.getRGB());
   }

   public final void drawBest(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      float j = 60;
      String string1 = var1.getName();
      if (string1 == null) {
         Intrinsics.throwNpe();
      }

      float f = j + iFontRenderer.getStringWidth(string1) * 1.6F;
      RenderUtils.drawRect(0.0F, 0.0F, f, 47.0F, new Color(0, 0, 0, 120).getRGB());
      RenderUtils.drawRoundedCornerRect(0.0F, 0.0F, var2 / var1.getMaxHealth() * f, 47.0F, 3.0F, new Color(0, 0, 0, 90).getRGB());
      RenderUtils.drawShadowWithCustomAlpha(0.0F, 0.0F, f, 47.0F, 200.0F);
      float g = PlayerExtensionKt.getHurtPercent(var1);
      if (ybGQuCOfzjh(g, 0.0F) == 0) {
         j = 1.0F;
         {}
      } else if (ybGQuCOfzjh(g, 0.5F) < 0) {
         j = 1 - 0.1F * g * 2;
         {}
      } else {
         j = 0.9F + 0.1F * (g - 0.5F) * 2;
      }

      float h = j;
      int i = 35;
      GL11.glPushMatrix();
      GL11.glTranslatef(5.0F, 5.0F, 0.0F);
      GL11.glScalef(h, h, h);
      GL11.glTranslatef(i * 0.5F * (1 - h) / h, i * 0.5F * (1 - h) / h, 0.0F);
      GL11.glColor4f(1.0F, 1 - g, 1 - g, 1.0F);
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo.getLocationSkin(), 0, 0, i, i);
      GL11.glPopMatrix();
      GL11.glPushMatrix();
      GL11.glScalef(1.5F, 1.5F, 1.5F);
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 39, 8, color.getRGB());
      GL11.glPopMatrix();
      string = "Health " + MathKt.roundToInt(var1.getHealth());
      int k = 20 + (int)(iFontRenderer.getFontHeight() * 1.5);
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 56, k, color.getRGB());
   }

   public final void drawFlux(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer1 = Fonts.font40;
      String string2 = var1.getName();
      if (string2 == null) {
         Intrinsics.throwNpe();
      }

      float f = RangesKt.coerceAtLeast(38 + iFontRenderer1.getStringWidth(string2), 70);
      RenderUtils.drawRect(0.0F, 0.0F, f, 34.0F, new Color(40, 40, 40).getRGB());
      float g = f - 2.0F;
      Color color = Color.BLACK;
      Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
      RenderUtils.drawRect(2.0F, 22.0F, g, 24.0F, color.getRGB());
      float h = f - 2.0F;
      color = Color.BLACK;
      Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
      RenderUtils.drawRect(2.0F, 28.0F, h, 30.0F, color.getRGB());
      RenderUtils.drawRect(2.0F, 22.0F, 2 + var2 / var1.getMaxHealth() * (f - 4), 24.0F, new Color(231, 182, 0).getRGB());
      RenderUtils.drawRect(2.0F, 22.0F, 2 + this.getHealth(var1) / var1.getMaxHealth() * (f - 4), 24.0F, new Color(0, 224, 84).getRGB());
      RenderUtils.drawRect(2.0F, 28.0F, 2 + var1.getTotalArmorValue() / 20.0F * (f - 4), 30.0F, new Color(77, 128, 255).getRGB());
      IFontRenderer iFontRenderer = Fonts.font40;
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 22, 3, color.getRGB());
      GL11.glPushMatrix();
      GL11.glScaled(0.7, 0.7, 0.7);
      iFontRenderer = Fonts.font35;
      String string1 = "Health: " + this.decimalFormat.format(this.getHealth(var1));
      float i = (4 + Fonts.font40.getFontHeight()) / 0.7F;
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string1, 31.428572F, i, color.getRGB());
      GL11.glPopMatrix();
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo.getLocationSkin(), 2, 2, 16, 16);
   }

   public final void drawnovoline2(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer3 = Fonts.font40;
      String string3 = var1.getName();
      if (string3 == null) {
         Intrinsics.throwNpe();
      }

      float f = RangesKt.coerceAtLeast(38 + iFontRenderer3.getStringWidth(string3), 118);
      RenderUtils.drawRect(0.0F, 0.0F, f + 14.0F, 44.0F, new Color(0, 0, 0, ((Number)this.backgroundalpha.get()).intValue()).getRGB());
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo.getLocationSkin(), 3, 3, 30, 30);
      IFontRenderer iFontRenderer = Fonts.font40;
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, 34.5F, 4.0F, color.getRGB());
      IFontRenderer iFontRenderer1 = Fonts.font40;
      String string1 = "Health: " + this.decimalFormat.format(var1.getHealth());
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer1.drawString(string1, 34.5F, 14.0F, color.getRGB());
      IFontRenderer iFontRenderer2 = Fonts.font40;
      StringBuilder stringBuilder = new StringBuilder().append("Distance: ");
      DecimalFormat decimalFormatx = this.decimalFormat;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      String string2 = stringBuilder.append(decimalFormatx.format(iEntityPlayerSP.getDistanceToEntity(var1))).append('m').toString();
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer2.drawString(string2, 34.5F, 24.0F, color.getRGB());
      RenderUtils.drawRect(2.5F, 35.5F, f + 11.5F, 37.5F, new Color(0, 0, 0, 200).getRGB());
      RenderUtils.drawRect(
         3.0F,
         36.0F,
         3.0F + var2 / var1.getMaxHealth() * (f + 8.0F),
         37.0F,
         new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue()).getRGB()
      );
      RenderUtils.drawRect(2.5F, 39.5F, f + 11.5F, 41.5F, new Color(0, 0, 0, 200).getRGB());
      RenderUtils.drawRect(3.0F, 40.0F, 3.0F + var1.getTotalArmorValue() / 20.0F * (f + 8.0F), 41.0F, new Color(77, 128, 255).getRGB());
   }

   public final void drawnovoline3(IEntityLivingBase var1, float var2) {
      Color color = new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue());
      int i = (int)var1.getHealth();
      IFontRenderer iFontRenderer = Fonts.font40;
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      float f = RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(string), Fonts.font40.getStringWidth(String.valueOf(this.decimalFormat.format(i)))) + 20.0F;
      float g = RangesKt.coerceIn(var1.getHealth() / var1.getMaxHealth(), 0.0F, var1.getMaxHealth()) * (f - 2.0F);
      RenderUtils.drawRect(-2.0F, -2.0F, 3.0F + f + 36.0F, 38.0F, new Color(50, 50, 50, 150).getRGB());
      RenderUtils.drawRect(-1.0F, -1.0F, 2.0F + f + 36.0F, 37.0F, new Color(0, 0, 0, 100).getRGB());
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo.getLocationSkin(), 0, 0, 36, 36);
      iFontRenderer = Fonts.minecraftFont;
      string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      iFontRenderer.drawStringWithShadow(string, 38, 2, -1);
      RenderUtils.drawRect(37.0F, 14.0F, 37.0F + f, 24.0F, new Color(0, 0, 0, 200).getRGB());
      float h = RangesKt.coerceIn(var2, var1.getHealth(), var1.getMaxHealth()) / var1.getMaxHealth() * (f - 2.0F);
      if (GWwLsRsigkIcJnHK(var2, var1.getHealth()) > 0) {
         float j = 38.0F + h;
         Color color2 = color.darker();
         Intrinsics.checkExpressionValueIsNotNull(color2, "mainColor.darker()");
         RenderUtils.drawRect(38.0F, 15.0F, j, 23.0F, color2.getRGB());
      }

      RenderUtils.drawRect(38.0F, 15.0F, 38.0F + g, 23.0F, color.getRGB());
      iFontRenderer = Fonts.minecraftFont;
      string = String.valueOf(this.decimalFormat.format(i));
      Color color1 = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawStringWithShadow(string, 38, 26, color1.getRGB());
   }

   public final void drawnewnovo(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer1 = Fonts.minecraftFont;
      String string2 = var1.getName();
      if (string2 == null) {
         Intrinsics.throwNpe();
      }

      float f = RangesKt.coerceAtLeast(38 + iFontRenderer1.getStringWidth(string2), 118);
      this.counter1[0]++;
      this.counter2[0]++;
      this.counter1[0] = RangesKt.coerceIn(this.counter1[0], 0, 50);
      this.counter2[0] = RangesKt.coerceIn(this.counter2[0], 0, 80);
      RenderUtils.drawRect(0.0F, 0.0F, f, 34.5F, new Color(0, 0, 0, ((Number)this.backgroundalpha.get()).intValue()));
      Color color = new Color(
         ((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue(), 255
      );
      Color color1 = new Color(
         ((Number)this.gredValue.get()).intValue(), ((Number)this.ggreenValue.get()).intValue(), ((Number)this.gblueValue.get()).intValue(), 255
      );
      RenderUtils.drawGradientSideways(34.0, 16.0, (double)f - 2, 24.0, new Color(40, 40, 40, 220).getRGB(), new Color(60, 60, 60, 255).getRGB());
      double d = (double)(36.0F + var2 / var1.getMaxHealth() * (f - 36.0F)) - 2;
      Color color2 = Palette.fade2(color, this.counter1[0], Fonts.com35.getFontHeight());
      Intrinsics.checkExpressionValueIsNotNull(color2, "Palette.fade2(customColo…],Fonts.com35.fontHeight)");
      int j = color2.getRGB();
      Color color3 = Palette.fade2(color1, this.counter2[0], Fonts.com35.getFontHeight());
      Intrinsics.checkExpressionValueIsNotNull(color3, "Palette.fade2(customColo…, Fonts.com35.fontHeight)");
      RenderUtils.drawGradientSideways(34.0, 16.0, d, 24.0, j, color3.getRGB());
      IFontRenderer iFontRenderer = Fonts.minecraftFont;
      String string = var1.getName();
      if (string == null) {
         Intrinsics.throwNpe();
      }

      iFontRenderer.drawString(string, 34, 4, new Color(255, 255, 255, 255).getRGB());
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      RenderUtils.drawHead(iNetworkPlayerInfo.getLocationSkin(), 2, 2, 30, 30);
      iFontRenderer = Fonts.minecraftFont;
      String string1 = new BigDecimal(var1.getHealth() / var1.getMaxHealth() * 100).setScale(1, 4).toString() + "%";
      int i = (int)(f / 2 + 5);
      color2 = Color.white;
      Intrinsics.checkExpressionValueIsNotNull(Color.white, "Color.white");
      iFontRenderer.drawStringWithShadow(string1, i, 17, color2.getRGB());
   }

   public final void drawTenacity(IEntityLivingBase var1, float var2) {
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      String string1 = var1.getName();
      if (string1 == null) {
         Intrinsics.throwNpe();
      }

      int i = RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(string1), 75);
      float f = PlayerExtensionKt.getHurtPercent(var1);
      RenderUtils.drawRoundedCornerRect(0.0F, 5.0F, 59.0F + i, 45.0F, 6.0F, ColorUtils.rainbow().getRGB());
      float h;
      if (FHdzQFhhQSPpdWjG(f, 0.0F) == 0) {
         h = 1.0F;
         {}
      } else if (FHdzQFhhQSPpdWjG(f, 0.5F) < 0) {
         h = 1 - 0.1F * f * 2;
         {}
      } else {
         h = 0.9F + 0.1F * (f - 0.5F) * 2;
      }

      float g = h;
      int j = 35;
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glPushMatrix();
      GL11.glTranslatef(5.0F, 5.0F, 0.0F);
      GL11.glScalef(g, g, g);
      GL11.glTranslatef(j * 0.5F * (1 - g) / g, j * 0.5F * (1 - g) / g, 0.0F);
      GL11.glColor4f(1.0F, 1 - f, 1 - f, 1.0F);
      ITextureManager iTextureManager = MinecraftInstance.mc.getTextureManager();
      INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(var1.getUniqueID());
      if (iNetworkPlayerInfo == null) {
         Intrinsics.throwNpe();
      }

      iTextureManager.bindTexture(iNetworkPlayerInfo.getLocationSkin());
      RenderUtils.drawScaledCustomSizeModalCircle(5, 5, 8.0F, 8.0F, 8, 8, 30, 30, 64.0F, 64.0F);
      RenderUtils.drawScaledCustomSizeModalCircle(5, 5, 40.0F, 8.0F, 8, 8, 30, 30, 64.0F, 64.0F);
      GL11.glPopMatrix();
      string1 = var1.getName();
      if (string1 == null) {
         Intrinsics.throwNpe();
      }

      float k = 45 + i / 2.0F;
      float l = 1.0F + iFontRenderer.getFontHeight();
      Color color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawCenteredString(string1, k, l, color.getRGB(), false);
      StringBuilder stringBuilder = new StringBuilder().append(String.valueOf(MathKt.roundToInt(var2 / var1.getMaxHealth() * 100))).append(" - ");
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      String string = stringBuilder.append(String.valueOf(MathKt.roundToInt(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, var1))))
         .append("M")
         .toString();
      k = 45.0F + (i - iFontRenderer.getStringWidth(string)) / 2.0F;
      l = 2.0F + (iFontRenderer.getFontHeight() + iFontRenderer.getFontHeight());
      color = Color.WHITE;
      Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
      iFontRenderer.drawString(string, k, l, color.getRGB(), false);
      RenderUtils.drawRoundedCornerRect(44.0F, 32.0F, 44.0F + i, 38.0F, 2.5F, new Color(60, 60, 60, 130).getRGB());
      RenderUtils.drawRoundedCornerRect(44.0F, 32.0F, 44.0F + var2 / var1.getMaxHealth() * i, 38.0F, 2.5F, new Color(240, 240, 240, 250).getRGB());
   }

   public final Border getTBorder() {
      String string = (String)this.modeValue.get();
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string3 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
      string = string3;
      switch (string) {
         case "newnovoline":
            {
               {}

               Border border15 = new Border(0.0F, 0.0F, 140.0F, 40.0F);
               {}

               return border15;
            }
            
         case "tenacity":
            {
               {}

               Border border14 = new Border(0.0F, 0.0F, 140.0F, 40.0F);
               {}

               return border14;
            }
            
         case "sparklingwater":
            {
               {}

               Border border13 = new Border(0.0F, 0.0F, 120.0F, 48.0F);
               {}

               return border13;
            }
            
         case "liquid":
            {
               {}

               Border border12;
               float f = 38;
               IFontRenderer iFontRenderer = Fonts.font40;
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               String string2 = iEntityPlayerSP.getName();
               if (string2 == null) {
                  Intrinsics.throwNpe();
               }

               border12 = new Border(
                  0.0F, 0.0F, f + RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(string2), 118), 36.0F
               );
               {}

               return border12;
            }
            
         case "astolfo":
            {
               {}

               Border border11 = new Border(0.0F, 0.0F, 140.0F, 60.0F);
               {}

               return border11;
            }
            
         case "novoline2":
            {
               {}

               Border border10 = new Border(0.0F, 0.0F, 140.0F, 40.0F);
               {}

               return border10;
            }
            
         case "novoline3":
            {
               {}

               Border border9 = new Border(0.0F, 0.0F, 140.0F, 40.0F);
               {}

               return border9;
            }
            
         case "romantic":
            {
               {}

               Border border8 = new Border(0.0F, 0.0F, 120.0F, 36.0F);
               {}

               return border8;
            }
            
         case "best":
            {
               {}

               Border border7 = new Border(0.0F, 0.0F, 150.0F, 47.0F);
               {}

               return border7;
            }
            
         case "flux":
            {
               {}

               Border border6;
               IFontRenderer iFontRenderer1 = Fonts.font40;
               IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               String string1 = iEntityPlayerSP1.getName();
               if (string1 == null) {
                  Intrinsics.throwNpe();
               }

               border6 = new Border(
                  0.0F, 0.0F, RangesKt.coerceAtLeast(38 + iFontRenderer1.getStringWidth(string1), 70), 34.0F
               );
               {}

               return border6;
            }
            
         case "moon":
            {
               {}

               Border border5 = new Border(0.0F, 0.0F, 140.0F, 40.0F);
               {}

               return border5;
            }
            
         case "rise":
            {
               {}

               Border border4 = new Border(0.0F, 0.0F, 150.0F, 55.0F);
               {}

               return border4;
            }
            
         case "zamorozka":
            {
               {}

               Border border3 = new Border(0.0F, 0.0F, 150.0F, 55.0F);
               {}

               return border3;
            }
            
         case "novoline":
            {
               {}

               Border border2 = new Border(0.0F, 0.0F, 140.0F, 40.0F);
               {}

               return border2;
            }
            
         case "exhibition":
            {
               {}

               Border border1 = new Border(0.0F, 0.0F, 140.0F, 45.0F);
               {}

               return border1;
            }
            
         case "watermelon":
            {
               {}

               Border border = new Border(0.0F, 0.0F, 120.0F, 48.0F);
               {}

               return border;
            }
      }

      return null;
   }

   public Target2() {
      super(-46.0, -40.0, 1.0F, new Side(Side.Horizontal.MIDDLE, Side.Vertical.MIDDLE));
      IFontRenderer iFontRenderer = Fonts.font40;
      Intrinsics.checkExpressionValueIsNotNull(Fonts.font40, "Fonts.font40");
      this.fontValue = new FontValue("Font", iFontRenderer);
      this.backgroundalpha = new IntegerValue("Alpha", 120, 0, 255);
      this.redValue = new IntegerValue("Red", 255, 0, 255);
      this.greenValue = new IntegerValue("Green", 255, 0, 255);
      this.blueValue = new IntegerValue("Blue", 255, 0, 255);
      this.gredValue = new IntegerValue("GradientRed", 255, 0, 255);
      this.ggreenValue = new IntegerValue("GradientGreen", 255, 0, 255);
      this.gblueValue = new IntegerValue("GradientBlue", 255, 0, 255);
      this.lastHealth = 20.0F;
      this.lastChangeHealth = 20.0F;
      this.changeTime = System.currentTimeMillis();
      this.lastUpdate = System.currentTimeMillis();
      this.decimalFormat = new DecimalFormat("0.0");
      this.counter1 = new int[]{50};
      this.counter2 = new int[]{80};
   }

   private static int qfipFEYQjHlBtRZCTupO(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int KDRDnDcVgBAVldEDr(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int vVFgeefIqWw(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int dpaWlWSUverqsyPrnWK(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int vJurFQxdrSUqxfJkZ(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int XoBHbMEpfbCGeJlLdF(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int WcXENqujgOq(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int IZrdAUXlfquSfAM(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int AgQlGzbwbDQEJFcAxSEq(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int SGbVeqNhZLscyYtE(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int ybGQuCOfzjh(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int GWwLsRsigkIcJnHK(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int FHdzQFhhQSPpdWjG(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
