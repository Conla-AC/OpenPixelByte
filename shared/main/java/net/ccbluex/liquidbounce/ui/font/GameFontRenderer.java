package net.ccbluex.liquidbounce.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.ccbluex.liquidbounce.event.TextEvent;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.RainbowFontShader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001+B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016J0\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J*\u0010\u001f\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016J2\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J*\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016J<\u0010\"\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020'H\u0016J\u0012\u0010*\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010¨\u0006,",
   d2 = {
         "Lnet/ccbluex/liquidbounce/ui/font/GameFontRenderer;",
         "Lnet/ccbluex/liquidbounce/api/util/IWrappedFontRenderer;",
         "font",
         "Ljava/awt/Font;",
         "(Ljava/awt/Font;)V",
         "boldFont",
         "Lnet/ccbluex/liquidbounce/ui/font/AWTFontRenderer;",
         "boldItalicFont",
         "defaultFont",
         "getDefaultFont",
         "()Lnet/ccbluex/liquidbounce/ui/font/AWTFontRenderer;",
         "setDefaultFont",
         "(Lnet/ccbluex/liquidbounce/ui/font/AWTFontRenderer;)V",
         "fontHeight",
         "",
         "getFontHeight",
         "()I",
         "height",
         "getHeight",
         "italicFont",
         "size",
         "getSize",
         "drawCenteredString",
         "s",
         "",
         "x",
         "",
         "y",
         "color",
         "shadow",
         "",
         "drawString",
         "text",
         "drawStringWithShadow",
         "drawText",
         "ignoreColor",
         "rainbow",
         "getCharWidth",
         "character",
         "",
         "getColorCode",
         "charCode",
         "getStringWidth",
         "Companion",
         "LiquidBounce"
   }
)
public final class GameFontRenderer implements IWrappedFontRenderer {
   public final int fontHeight;
   @NotNull
   public AWTFontRenderer defaultFont;
   public AWTFontRenderer boldFont;
   public AWTFontRenderer italicFont;
   public AWTFontRenderer boldItalicFont;
   public static final GameFontRenderer.Companion Companion = new GameFontRenderer.Companion(null);

   public final int getFontHeight() {
      return this.fontHeight;
   }

   @NotNull
   public final AWTFontRenderer getDefaultFont() {
      return this.defaultFont;
   }

   public final void setDefaultFont(@NotNull AWTFontRenderer var1) {
      Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
      this.defaultFont = var1;
   }

   public final int getHeight() {
      return this.defaultFont.getHeight() / 2;
   }

   public final int getSize() {
      return this.defaultFont.getFont().getSize();
   }

   @Override
   public int drawString(@Nullable String var1, float var2, float var3, int var4) {
      return this.drawString(var1, var2, var3, var4, false);
   }

   @Override
   public int drawStringWithShadow(@Nullable String var1, float var2, float var3, int var4) {
      return this.drawString(var1, var2, var3, var4, true);
   }

   @Override
   public int drawCenteredString(@NotNull String var1, float var2, float var3, int var4, boolean var5) {
      Intrinsics.checkParameterIsNotNull(var1, "s");
      return this.drawString(var1, var2 - this.getStringWidth(var1) / 2.0F, var3, var4, var5);
   }

   @Override
   public int drawCenteredString(@NotNull String var1, float var2, float var3, int var4) {
      Intrinsics.checkParameterIsNotNull(var1, "s");
      return this.drawStringWithShadow(var1, var2 - this.getStringWidth(var1) / 2.0F, var3, var4);
   }

   @Override
   public int drawString(@Nullable String var1, float var2, float var3, int var4, boolean var5) {
      String string = var1;
      TextEvent textEvent = new TextEvent(string);
      LiquidBounce.INSTANCE.getEventManager().callEvent(textEvent);
      String string1 = textEvent.getText();
      if (string1 != null) {
         {}

         string = string1;
         float f = var3 - 3.0F;
         boolean bl = RainbowFontShader.INSTANCE.isInUse();
         if (var5) {
            GL20.glUseProgram(0);
            drawText$default(this, string, var2 + 1.0F, f + 1.0F, new Color(0, 0, 0, 150).getRGB(), true, false, 32, null);
         }

         return this.drawText(string, var2, f, var4, false, bl);
      } else {
         return 0;
      }
   }

   public final int drawText(String var1, float var2, float var3, int var4, boolean var5, boolean var6) {
      if (var1 == null) {
         return 0;
      }

      CharSequence charSequence = var1;
      int i = 0;
      boolean bl = false;
      boolean bl7;
      if (charSequence.length() == 0) {
         bl7 = true;
         {}
      } else {
         bl7 = false;
      }

      if (bl7) {
         return (int)var2;
      }

      int s = RainbowFontShader.INSTANCE.getProgramId();
      if (var6) {
         GL20.glUseProgram(s);
      }

      GL11.glTranslated(var2 - 1.5, var3 + 0.5, 0.0);
      WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().enableAlpha();
      WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().enableBlend();
      WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
      WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().enableTexture2D();
      i = var4;
      if ((i & -67108864) == 0) {
         i |= -16777216;
      }

      int j = i >> 24 & 0xFF;
      if (StringsKt.contains$default(var1, "§", false, 2, null)) {
         List list = StringsKt.split$default(var1, new String[]{"§"}, false, 0, 6, null);
         Object object = this.defaultFont;
         double d = 0.0;
         boolean bl1 = false;
         boolean bl2 = false;
         boolean bl3 = false;
         boolean bl4 = false;
         boolean bl5 = false;
         Iterable iterable = list;
         int k = 0;
         int l = 0;

         for (Object object1 : iterable) {
            int m = l++;
            boolean bl6 = false;
            if (m < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            int n = m;
            String string = (String)object1;
            int o = n;
            int p = 0;
            String string1 = string;
            char c = '\u0000';
            if (string1.length() == 0) {
               bl7 = true;
               {}
            } else {
               bl7 = false;
            }

            if (bl7) {
               {}
            } else {
               if (o == 0) {
                  ((AWTFontRenderer)object).drawString(string, d, 0.0, i);
                  d += ((AWTFontRenderer)object).getStringWidth(string);
                  {}
               } else {
                  String string2 = string;
                  int q = 1;
                  int r = 0;
                  if (string2 == null) {
                     throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                  }

                  label144: {
                     String string3 = string2.substring(q);
                     Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).substring(startIndex)");
                     string1 = string3;
                     c = string.charAt(0);
                     q = Companion.getColorIndex(c);
                     r = q;
                     if (0 > r) {
                        {}
                     } else if (15 >= r) {
                        if (!var5) {
                           i = ColorUtils.hexColors[q] | j << 24;
                           if (var6) {
                              GL20.glUseProgram(0);
                           }
                        }

                        bl2 = false;
                        bl3 = false;
                        bl1 = false;
                        bl5 = false;
                        bl4 = false;
                        {}
                        break label144;
                     }

                     if (q == 16) {
                        bl1 = true;
                        {}
                     } else if (q == 17) {
                        bl2 = true;
                        {}
                     } else if (q == 18) {
                        bl4 = true;
                        {}
                     } else if (q == 19) {
                        bl5 = true;
                        {}
                     } else if (q == 20) {
                        bl3 = true;
                        {}
                     } else if (q == 21) {
                        i = var4;
                        if ((i & -67108864) == 0) {
                           i |= -16777216;
                        }

                        if (var6) {
                           GL20.glUseProgram(s);
                        }

                        bl2 = false;
                        bl3 = false;
                        bl1 = false;
                        bl5 = false;
                        bl4 = false;
                        {}
                     }
                  }

                  AWTFontRenderer aWTFontRenderer;
                  if (bl2 && bl3) {
                     aWTFontRenderer = this.boldItalicFont;
                     {}
                  } else if (bl2) {
                     aWTFontRenderer = this.boldFont;
                     {}
                  } else if (bl3) {
                     aWTFontRenderer = this.italicFont;
                     {}
                  } else {
                     aWTFontRenderer = this.defaultFont;
                  }

                  object = aWTFontRenderer;
                  String string4;
                  if (bl1) {
                     string4 = ColorUtils.INSTANCE.randomMagicText(string1);
                     {}
                  } else {
                     string4 = string1;
                  }

                  ((AWTFontRenderer)object).drawString(string4, d, 0.0, i);
                  if (bl4) {
                     RenderUtils.drawLine(
                        d / 2.0 + 1,
                        ((AWTFontRenderer)object).getHeight() / 3.0,
                        (d + ((AWTFontRenderer)object).getStringWidth(string1)) / 2.0 + 1,
                        ((AWTFontRenderer)object).getHeight() / 3.0,
                        this.fontHeight / 16.0F
                     );
                  }

                  if (bl5) {
                     RenderUtils.drawLine(
                        d / 2.0 + 1,
                        ((AWTFontRenderer)object).getHeight() / 2.0,
                        (d + ((AWTFontRenderer)object).getStringWidth(string1)) / 2.0 + 1,
                        ((AWTFontRenderer)object).getHeight() / 2.0,
                        this.fontHeight / 16.0F
                     );
                  }

                  d += ((AWTFontRenderer)object).getStringWidth(string1);
               }

               {}
            }
         }

         {}
      } else {
         this.defaultFont.drawString(var1, 0.0, 0.0, i);
      }

      WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().disableBlend();
      GL11.glTranslated(-(var2 - 1.5), -(var3 + 0.5), 0.0);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      return (int)(var2 + this.getStringWidth(var1));
   }

   @Override
   public int getColorCode(char var1) {
      return ColorUtils.hexColors[Companion.getColorIndex(var1)];
   }

   @Override
   public int getStringWidth(@Nullable String var1) {
      String string = var1;
      TextEvent textEvent = new TextEvent(string);
      LiquidBounce.INSTANCE.getEventManager().callEvent(textEvent);
      String string4 = textEvent.getText();
      if (string4 != null) {
         {}

         string = string4;
         int q;
         if (StringsKt.contains$default(string, "§", false, 2, null)) {
            List list = StringsKt.split$default(string, new String[]{"§"}, false, 0, 6, null);
            Object object = this.defaultFont;
            int i = 0;
            boolean bl = false;
            boolean bl1 = false;
            Iterable iterable = list;
            int j = 0;
            int k = 0;

            for (Object object1 : iterable) {
               int l = k++;
               boolean bl2 = false;
               if (l < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               int m = l;
               String string1 = (String)object1;
               int n = m;
               int o = 0;
               String string2 = string1;
               char c = '\u0000';
               boolean bl4;
               if (string2.length() == 0) {
                  bl4 = true;
                  {}
               } else {
                  bl4 = false;
               }

               if (bl4) {
                  {}
               } else {
                  if (n == 0) {
                     i += ((AWTFontRenderer)object).getStringWidth(string1);
                     {}
                  } else {
                     String string3 = string1;
                     int p = 1;
                     boolean bl3 = false;
                     if (string3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                     }

                     string4 = string3.substring(p);
                     Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).substring(startIndex)");
                     string2 = string4;
                     c = string1.charAt(0);
                     p = Companion.getColorIndex(c);
                     if (p < 16) {
                        bl = false;
                        bl1 = false;
                        {}
                     } else if (p == 17) {
                        bl = true;
                        {}
                     } else if (p == 20) {
                        bl1 = true;
                        {}
                     } else if (p == 21) {
                        bl = false;
                        bl1 = false;
                        {}
                     }

                     AWTFontRenderer aWTFontRenderer;
                     if (bl && bl1) {
                        aWTFontRenderer = this.boldItalicFont;
                        {}
                     } else if (bl) {
                        aWTFontRenderer = this.boldFont;
                        {}
                     } else if (bl1) {
                        aWTFontRenderer = this.italicFont;
                        {}
                     } else {
                        aWTFontRenderer = this.defaultFont;
                     }

                     object = aWTFontRenderer;
                     i += ((AWTFontRenderer)object).getStringWidth(string2);
                  }

                  {}
               }
            }

            q = i / 2;
            {}
         } else {
            q = this.defaultFont.getStringWidth(string) / 2;
         }

         return q;
      } else {
         return 0;
      }
   }

   @Override
   public int getCharWidth(char var1) {
      return this.getStringWidth(String.valueOf(var1));
   }

   public GameFontRenderer(@NotNull Font var1) {
      Intrinsics.checkParameterIsNotNull(var1, "font");
      this.defaultFont = new AWTFontRenderer(var1, 0, 0, false, 14, null);
      Font font = var1.deriveFont(1);
      Intrinsics.checkExpressionValueIsNotNull(font, "font.deriveFont(Font.BOLD)");
      this.boldFont = new AWTFontRenderer(font, 0, 0, false, 14, null);
      font = var1.deriveFont(2);
      Intrinsics.checkExpressionValueIsNotNull(font, "font.deriveFont(Font.ITALIC)");
      this.italicFont = new AWTFontRenderer(font, 0, 0, false, 14, null);
      font = var1.deriveFont(3);
      Intrinsics.checkExpressionValueIsNotNull(font, "font.deriveFont(Font.BOLD or Font.ITALIC)");
      this.boldItalicFont = new AWTFontRenderer(font, 0, 0, false, 14, null);
      this.fontHeight = this.getHeight();
   }

   @JvmStatic
   public static final int getColorIndex(char var0) {
      return Companion.getColorIndex(var0);
   }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007",
      d2 = {"Lnet/ccbluex/liquidbounce/ui/font/GameFontRenderer$Companion;", "", "()V", "getColorIndex", "", "type", "", "LiquidBounce"}
   )
   public static final class Companion {
      @JvmStatic
      public final int getColorIndex(char var1) {
         char c = var1;
         char d = c;
         if ('0' > d) {
            {}
         } else if ('9' >= d) {
            int k = var1 - '0';
            {}

            return k;
         }

         d = c;
         if ('a' > d) {
            {}
         } else if ('f' >= d) {
            int j = var1 - 'a' + 10;
            {}

            return j;
         }

         d = c;
         if ('k' > d) {
            {}
         } else if ('o' >= d) {
            int i = var1 - 'k' + 16;
            {}

            return i;
         }

         byte b;
         if (c == 'r') {
            b = 21;
            {}
         } else {
            b = -1;
         }

         return b;
      }

      public Companion() {
      }
   
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { this(); }
}

    public static int drawText$default(GameFontRenderer receiver, String text, float x, float y, int color, boolean shadow, boolean outline, int mask, Object marker) {
        if ((mask & 32) != 0) outline = false;
        return receiver.drawText(text, x, y, color, shadow, outline);
    }
}
