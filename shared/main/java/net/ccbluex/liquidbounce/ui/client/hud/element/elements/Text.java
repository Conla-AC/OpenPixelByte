package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.CPSCounter;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.ServerUtils;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.RainbowFontShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.TextValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementInfo(name = "Text")
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\n\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010&\u001a\u00020\rH\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0016H\u0016J \u0010,\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0016H\u0016J\u0010\u0010.\u001a\u00020\r2\u0006\u0010&\u001a\u00020\rH\u0002J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010)\u001a\u000200J\b\u00101\u001a\u00020(H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063",
   d2 = {
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Text;",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;",
         "x",
         "",
         "y",
         "scale",
         "",
         "side",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;",
         "(DDFLnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V",
         "blueValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "display",
         "",
         "getDisplay",
         "()Ljava/lang/String;",
         "displayString",
         "Lnet/ccbluex/liquidbounce/value/TextValue;",
         "displayText",
         "editMode",
         "",
         "editTicks",
         "",
         "fontValue",
         "Lnet/ccbluex/liquidbounce/value/FontValue;",
         "greenValue",
         "prevClick",
         "",
         "rainbow",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "rainbowX",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "rainbowY",
         "redValue",
         "shadow",
         "drawElement",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;",
         "getReplacement",
         "str",
         "handleKey",
         "",
         "c",
         "",
         "keyCode",
         "handleMouseClick",
         "mouseButton",
         "multiReplace",
         "setColor",
         "Ljava/awt/Color;",
         "updateElement",
         "Companion",
         "LiquidBounce"
   }
)
public final class Text extends Element {
   public final TextValue displayString;
   public final IntegerValue redValue;
   public final IntegerValue greenValue;
   public final IntegerValue blueValue;
   public final BoolValue rainbow;
   public final FloatValue rainbowX;
   public final FloatValue rainbowY;
   public final BoolValue shadow;
   public FontValue fontValue;
   public boolean editMode;
   public int editTicks;
   public long prevClick;
   public String displayText;
   @NotNull
   public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
   @NotNull
   public static final SimpleDateFormat HOUR_FORMAT = new SimpleDateFormat("HH:mm");
   @NotNull
   public static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("0.00");
   public static final Text.Companion Companion = new Text.Companion(null);

   public final String getDisplay() {
      CharSequence charSequence = (CharSequence)this.displayString.get();
      boolean bl = false;
      boolean bl1;
      if (charSequence.length() == 0) {
         bl1 = true;
         {}
      } else {
         bl1 = false;
      }

      String string1;
      if (bl1 && !this.editMode) {
         string1 = "Text Element";
         {}
      } else {
         string1 = (String)this.displayString.get();
      }

      String string = string1;
      return this.multiReplace(string);
   }

   public final String getReplacement(String var1) {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP != null) {
         String string = var1;
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string3 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
         string = string3;
         switch (string) {
            case "health":
               {
                  {}

                  return DECIMAL_FORMAT.format(iEntityPlayerSP.getHealth());
               }
               
            case "x":
               {
                  {}

                  return DECIMAL_FORMAT.format(iEntityPlayerSP.getPosX());
               }
               
            case "y":
               {
                  {}

                  return DECIMAL_FORMAT.format(iEntityPlayerSP.getPosY());
               }
               
            case "z":
               {
                  {}

                  return DECIMAL_FORMAT.format(iEntityPlayerSP.getPosZ());
               }
               
            case "xdp":
               {
                  {}

                  return String.valueOf(iEntityPlayerSP.getPosX());
               }
               
            case "ydp":
               {
                  {}

                  return String.valueOf(iEntityPlayerSP.getPosY());
               }
               
            case "zdp":
               {
                  {}

                  return String.valueOf(iEntityPlayerSP.getPosZ());
               }
               
            case "food":
               {
                  {}

                  return String.valueOf(iEntityPlayerSP.getFoodStats().getFoodLevel());
               }
               
            case "ping":
               {
                  {}

                  return String.valueOf(PlayerExtensionKt.getPing(iEntityPlayerSP));
               }
               
            case "maxhealth":
               {
                  {}

                  return DECIMAL_FORMAT.format(iEntityPlayerSP.getMaxHealth());
               }
               
            case "velocity":
               {
                  {}

                  DecimalFormat decimalFormat1 = DECIMAL_FORMAT;
                  double e = iEntityPlayerSP.getMotionX() * iEntityPlayerSP.getMotionX() + iEntityPlayerSP.getMotionZ() * iEntityPlayerSP.getMotionZ();
                  DecimalFormat decimalFormat = decimalFormat1;
                  boolean bl1 = false;
                  double d = Math.sqrt(e);
                  return decimalFormat.format(d);
               }
         }
      }

      String string1 = var1;
      boolean bl2 = false;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string2 = string1.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
      string1 = string2;
      switch (string1) {
         case "clientversion":
            {
               {}

               {}

               return "b1";
            }
            
         case "username":
            {
               string2 = MinecraftInstance.mc.getSession().getUsername();
               {}

               return string2;
            }
            
         case "clientcreator":
            {
               {}

               {}

               return "CCBlueX";
            }
            
         case "cps":
            {
               {}

               return String.valueOf(CPSCounter.getCPS(CPSCounter.MouseButton.LEFT));
            }
            
         case "fps":
            {
               {}

               string2 = String.valueOf(MinecraftInstance.mc.getDebugFPS());
               {}

               return string2;
            }
            
         case "date":
            {
               {}

               string2 = DATE_FORMAT.format(System.currentTimeMillis());
               {}

               return string2;
            }
            
         case "lcps":
            {
               {}

               return String.valueOf(CPSCounter.getCPS(CPSCounter.MouseButton.LEFT));
            }
            
         case "mcps":
            {
               {}

               return String.valueOf(CPSCounter.getCPS(CPSCounter.MouseButton.MIDDLE));
            }
            
         case "rcps":
            {
               {}

               return String.valueOf(CPSCounter.getCPS(CPSCounter.MouseButton.RIGHT));
            }
            
         case "time":
            {
               {}

               string2 = HOUR_FORMAT.format(System.currentTimeMillis());
               {}

               return string2;
            }
            
         case "clientname":
            {
               {}

               {}

               return "PixelByte";
            }
            
         case "serverip":
            {
               {}

               string2 = ServerUtils.getRemoteIp();
               {}

               return string2;
            }
      }

      return null;
   }

   public final String multiReplace(String var1) {
      int i = -1;
      StringBuilder stringBuilder = new StringBuilder();
      int j = 0;
      int k = var1.length();

      while (j < k) {
         label40:
         if (var1.charAt(j) == '%') {
            if (i != -1) {
               if (i + 1 != j) {
                  String string1 = var1;
                  int l = i + 1;
                  Text text = this;
                  boolean bl = false;
                  if (string1 == null) {
                     throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                  }

                  String string4 = string1.substring(l, j);
                  Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                  String string2 = string4;
                  String string = text.getReplacement(string2);
                  if (string != null) {
                     stringBuilder.append(string);
                     i = -1;
                     {}
                     break label40;
                  }
               }

               stringBuilder.append(var1, i, j);
            }

            i = j;
            {}
         } else if (i == -1) {
            stringBuilder.append(var1.charAt(j));
         }

         j++;
         {}
      }

      if (i != -1) {
         stringBuilder.append(var1, i, var1.length());
      }

      String string3 = stringBuilder.toString();
      Intrinsics.checkExpressionValueIsNotNull(string3, "result.toString()");
      return string3;
   }

   @Nullable
   @Override
   public Border drawElement() {
      int i = new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue())
         .getRGB();
      IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
      boolean bl = (Boolean)this.rainbow.get();
      float l;
      if (bcvNFCDakDKWQTTuv(((Number)this.rainbowX.get()).floatValue(), 0.0F) == 0) {
         l = 0.0F;
         {}
      } else {
         l = 1.0F / ((Number)this.rainbowX.get()).floatValue();
      }

      float f = l;
      if (bcvNFCDakDKWQTTuv(((Number)this.rainbowY.get()).floatValue(), 0.0F) == 0) {
         l = 0.0F;
         {}
      } else {
         l = 1.0F / ((Number)this.rainbowY.get()).floatValue();
      }

      float g = l;
      float h = (float)(System.currentTimeMillis() % 10000) / 10000.0F;
      int j = 0;
      if (bl) {
         RainbowFontShader.INSTANCE.setStrengthX(f);
         RainbowFontShader.INSTANCE.setStrengthY(g);
         RainbowFontShader.INSTANCE.setOffset(h);
         RainbowFontShader.INSTANCE.startShader();
      }

      RainbowFontShader rainbowFontShader = RainbowFontShader.INSTANCE;
      boolean bl1 = false;
      Throwable throwable1 = (Throwable)null;

      try {
         RainbowFontShader rainbowFontShader1 = rainbowFontShader;
         int k = 0;
         int n;
         if (bl) {
            n = 0;
            {}
         } else {
            n = i;
         }

         iFontRenderer.drawString(this.displayText, 0.0F, 0.0F, n, (Boolean)this.shadow.get());
         if (this.editMode && MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen()) && this.editTicks <= 40) {
            float m = iFontRenderer.getStringWidth(this.displayText) + 2.0F;
            if (bl) {
               n = ColorUtils.rainbow(400000000L).getRGB();
               {}
            } else {
               n = i;
            }

            iFontRenderer.drawString("_", m, 0.0F, n, (Boolean)this.shadow.get());
         }

         Unit unit = Unit.INSTANCE;
      } catch (Throwable throwable) {
         throwable1 = throwable;
         throw throwable;
      } finally {
         CloseableKt.closeFinally(rainbowFontShader, throwable1);
      }

      {}

      if (this.editMode && !MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
         this.editMode = false;
         this.updateElement();
      }

      return new Border(-2.0F, -2.0F, iFontRenderer.getStringWidth(this.displayText) + 2.0F, iFontRenderer.getFontHeight());
   }

   @Override
   public void updateElement() {
      this.editTicks += 5;
      if (this.editTicks > 80) {
         this.editTicks = 0;
      }

      String string;
      if (this.editMode) {
         string = (String)this.displayString.get();
         {}
      } else {
         string = this.getDisplay();
      }

      this.displayText = string;
   }

   @Override
   public void handleMouseClick(double var1, double var3, int var5) {
      if (this.isInBorder(var1, var3) && var5 == 0) {
         if (zTNmquOSDliwsrmo(System.currentTimeMillis() - this.prevClick, 250L) <= 0) {
            this.editMode = true;
         }

         this.prevClick = System.currentTimeMillis();
         {}
      } else {
         this.editMode = false;
      }
   }

   @Override
   public void handleKey(char var1, int var2) {
      if (this.editMode && MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
         if (var2 == 14) {
            String string = (this.displayString.get());
            byte b = 0;
            boolean bl1;
            if (string.length() > 0) {
               bl1 = true;
               {}
            } else {
               bl1 = false;
            }

            if (bl1) {
               TextValue textValue1 = this.displayString;
               string = (String)this.displayString.get();
               b = 0;
               int i = ((String)this.displayString.get()).length() - 1;
               TextValue textValue = textValue1;
               boolean bl = false;
               if (string == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string2 = string.substring(b, i);
               Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
               String string1 = string2;
               textValue.set(string1);
            }

            this.updateElement();
            return;
         }

         if (ColorUtils.INSTANCE.isAllowedCharacter(var1) || var1 == 167) {
            this.displayString.set((String)this.displayString.get() + var1);
         }

         this.updateElement();
      }
   }

   @NotNull
   public final Text setColor(@NotNull Color var1) {
      Intrinsics.checkParameterIsNotNull(var1, "c");
      this.redValue.set(var1.getRed());
      this.greenValue.set(var1.getGreen());
      this.blueValue.set(var1.getBlue());
      return this;
   }

   public Text(double var1, double var3, float var5, @NotNull Side var6) {
      super(recoveryCheckedConstructor1(var1, var6), var3, var5, var6);
      this.displayString = new TextValue("DisplayText", "");
      this.redValue = new IntegerValue("Red", 255, 0, 255);
      this.greenValue = new IntegerValue("Green", 255, 0, 255);
      this.blueValue = new IntegerValue("Blue", 255, 0, 255);
      this.rainbow = new BoolValue("Rainbow", false);
      this.rainbowX = new FloatValue("Rainbow-X", -1000.0F, -2000.0F, 2000.0F);
      this.rainbowY = new FloatValue("Rainbow-Y", -1000.0F, -2000.0F, 2000.0F);
      this.shadow = new BoolValue("Shadow", true);
      IFontRenderer iFontRenderer = Fonts.font40;
      Intrinsics.checkExpressionValueIsNotNull(Fonts.font40, "Fonts.font40");
      this.fontValue = new FontValue("Font", iFontRenderer);
      this.displayText = this.getDisplay();
   }

   public Text(double x, double y, float scale, Side side, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
      this((mask & 1) != 0 ? 10.0 : x, (mask & 2) != 0 ? 10.0 : y, (mask & 4) != 0 ? 1.0F : scale, (mask & 8) != 0 ? Side.Companion.cfr_renamed_0() : side);
   }

   public Text() {
      this(0.0, 0.0, 0.0F, null, 15, null);
   }

   private static int bcvNFCDakDKWQTTuv(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int zTNmquOSDliwsrmo(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006¨\u0006\u000f",
      d2 = {
            "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Text$Companion;",
            "",
            "()V",
            "DATE_FORMAT",
            "Ljava/text/SimpleDateFormat;",
            "getDATE_FORMAT",
            "()Ljava/text/SimpleDateFormat;",
            "DECIMAL_FORMAT",
            "Ljava/text/DecimalFormat;",
            "getDECIMAL_FORMAT",
            "()Ljava/text/DecimalFormat;",
            "HOUR_FORMAT",
            "getHOUR_FORMAT",
            "defaultClient",
            "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Text;",
            "LiquidBounce"
      }
   )
   public static final class Companion {
      @NotNull
      public final SimpleDateFormat getDATE_FORMAT() {
         return Text.DATE_FORMAT;
      }

      @NotNull
      public final SimpleDateFormat getHOUR_FORMAT() {
         return Text.HOUR_FORMAT;
      }

      @NotNull
      public final DecimalFormat getDECIMAL_FORMAT() {
         return Text.DECIMAL_FORMAT;
      }

      @NotNull
      public final Text defaultClient() {
         Text text = new Text(2.0, 2.0, 2.0F, null, 8, null);
         text.displayString.set("%clientName%");
         text.shadow.set(true);
         FontValue fontValue = text.fontValue;
         IFontRenderer iFontRenderer = Fonts.font40;
         Intrinsics.checkExpressionValueIsNotNull(Fonts.font40, "Fonts.font40");
         fontValue.set(iFontRenderer);
         text.setColor(new Color(0, 111, 255));
         return text;
      }

      public Companion() {
      }
   
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { this(); }
}

    private static double recoveryCheckedConstructor1(double result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "side");
        return result;
    }
}
