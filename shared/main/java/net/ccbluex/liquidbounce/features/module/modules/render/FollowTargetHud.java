package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name = "FollowTargetHud", description = "FDP", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/FollowTargetHud;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "entityKeep",
         "",
         "fontValue",
         "Lnet/ccbluex/liquidbounce/value/FontValue;",
         "jelloAlphaValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "jelloColorValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "materialShadow",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "scaleValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "targetTicks",
         "",
         "translateX",
         "translateY",
         "xChange",
         "",
         "getPlayerName",
         "entity",
         "Lnet/minecraft/entity/EntityLivingBase;",
         "onRender3D",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "renderNameTag",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "tag",
         "Companion",
         "LiquidBounce"
   }
)
public final class FollowTargetHud extends Module {
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Juul", "Jello", "Material", "Arris", "FDP"}, "Juul");
   public final FontValue fontValue;
   public final BoolValue jelloColorValue;
   public final IntegerValue jelloAlphaValue;
   public final FloatValue scaleValue;
   public final FloatValue translateY;
   public final FloatValue translateX;
   public final BoolValue materialShadow;
   public float xChange;
   public int targetTicks;
   public String entityKeep;
   @NotNull
   public static final DecimalFormat HEALTH_FORMAT = new DecimalFormat("#.#");
   public static final FollowTargetHud.Companion Companion = new FollowTargetHud.Companion(null);

   @EventTarget
   public final void onRender3D(@NotNull Render3DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (MinecraftInstance.mc.getThePlayer() != null) {
         IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
            if (EntityUtils.isSelected(iEntity, false)) {
               IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
               IIChatComponent iIChatComponent = iEntity.getDisplayName();
               if (iIChatComponent != null) {
                  {}

                  this.renderNameTag(iEntityLivingBase, iIChatComponent.getUnformattedText());
               } else {}
            }

            {}
         }
      }
   }

   public final String getPlayerName(EntityLivingBase var1) {
      ITextComponent iTextComponent = var1.func_145748_c_();
      Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "entity.displayName");
      String string = iTextComponent.func_150254_d();
      Intrinsics.checkExpressionValueIsNotNull(string, "name");
      return string;
   }

   public final void renderNameTag(IEntityLivingBase var1, String var2) {
      this.xChange = ((Number)this.translateX.get()).floatValue() * 20;
      Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
      }

      KillAura killAura = (KillAura)module;
      if (!(Intrinsics.areEqual(var1, killAura.getTarget()) ^ true)) {
         if (Intrinsics.areEqual(var1, killAura.getTarget())) {
            this.entityKeep = String.valueOf(var1.getName());
            int i = this.targetTicks++;
            if (this.targetTicks >= 5) {
               this.targetTicks = 4;
               {}
            }
         } else if (killAura.getTarget() == null) {
            int k = this.targetTicks;
            this.targetTicks += -1;
            if (this.targetTicks <= -1) {
               this.targetTicks = 0;
               this.entityKeep = "dg636 top";
            }
         }

         if (this.targetTicks != 0) {
            IFontRenderer iFontRenderer1 = (IFontRenderer)this.fontValue.get();
            IFontRenderer iFontRenderer = Fonts.com30;
            GL11.glPushMatrix();
            IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
            ITimer iTimer = MinecraftInstance.mc.getTimer();
            GL11.glTranslated(
               var1.getLastTickPosX() + (var1.getPosX() - var1.getLastTickPosX()) * iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX(),
               var1.getLastTickPosY()
                  + (var1.getPosY() - var1.getLastTickPosY()) * iTimer.getRenderPartialTicks()
                  - iRenderManager.getRenderPosY()
                  + var1.getEyeHeight()
                  + ((Number)this.translateY.get()).floatValue(),
               var1.getLastTickPosZ() + (var1.getPosZ() - var1.getLastTickPosZ()) * iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosZ()
            );
            GL11.glRotatef(-MinecraftInstance.mc.getRenderManager().getPlayerViewY(), 0.0F, 1.0F, 0.0F);
            GL11.glRotatef(MinecraftInstance.mc.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            float f = iEntityPlayerSP.getDistanceToEntity(var1) / 4.0F;
            if (CxdALLyLGODRn(f, 1.0F) < 0) {
               f = 1.0F;
            }

            float g = f / 150.0F * ((Number)this.scaleValue.get()).floatValue();
            RenderUtils.disableGlCap(2896, 2929);
            RenderUtils.enableGlCap(3042);
            GL11.glBlendFunc(770, 771);
            IIChatComponent iIChatComponent = var1.getDisplayName();
            if (iIChatComponent == null) {
               Intrinsics.throwNpe();
            }

            String string = iIChatComponent.getUnformattedText();
            float h = var1.getHealth() / var1.getMaxHealth();
            if (gkDrNIAlZFmVQGH(h, 1) > 0) {
               h = 1.0F;
            }

            String string1 = (String)this.modeValue.get();
            boolean bl = false;
            if (string1 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string8 = string1.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string8, "(this as java.lang.String).toLowerCase()");
            string1 = string8;
            switch (string1) {
               case "FDP":
                  {
                     {}

                     GL11.glScalef(-g * 2, -g * 2, g * 2);
                     RenderUtils.drawRoundedCornerRect(-70.0F, 0.0F, 70.0F, 40.0F, 5.0F, new Color(0, 0, 0, 95).getRGB());
                     int x = -30 + (int)this.xChange;
                     Color color4 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(string, x, 5, color4.getRGB());
                     String string11 = "Health " + (int)var1.getHealth();
                     x = -30 + (int)this.xChange;
                     int z = 5 + iFontRenderer.getFontHeight();
                     color4 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(string11, x, z, color4.getRGB());
                     RenderUtils.drawRoundedCornerRect(
                        -30.0F + this.xChange,
                        5 + iFontRenderer.getFontHeight() * 2,
                        -30.0F + this.xChange + h * 95.0F,
                        37.0F,
                        3.0F,
                        ColorUtils.rainbow().getRGB()
                     );
                     {}
                  }
                  break;
               case "juul":
                  {
                     {}

                     GL11.glScalef(-g * 2, -g * 2, g * 2);
                     RenderUtils.drawRoundedCornerRect(-120.0F + this.xChange, -16.0F, -50.0F + this.xChange, 10.0F, 5.0F, new Color(64, 64, 64, 255).getRGB());
                     RenderUtils.drawRoundedCornerRect(-110.0F + this.xChange, 0.0F, -20.0F + this.xChange, 35.0F, 5.0F, new Color(96, 96, 96, 255).getRGB());
                     int v = -105 + (int)this.xChange;
                     Color color3 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString("Attacking", v, -13, color3.getRGB());
                     v = -106 + (int)this.xChange;
                     color3 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(var2, v, 10, color3.getRGB());
                     String string4 = (int)(var1.getHealth() * 10.0F) * 0.1F + " / 20";
                     v = -25 - iFontRenderer1.getStringWidth(string4) + (int)this.xChange;
                     color3 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(string4, v, 22, color3.getRGB());
                     StringBuilder stringBuilder = new StringBuilder().append("⤢");
                     IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     String string5 = stringBuilder.append(String.valueOf((int)(iEntityPlayerSP1.getDistanceToEntity(var1) * 10.0F) * 0.1F)).toString();
                     v = -25 - iFontRenderer1.getStringWidth(string5) + (int)this.xChange;
                     color3 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(string5, v, 10, color3.getRGB());
                     RenderUtils.drawRoundedCornerRect(-104.0F + this.xChange, 22.0F, -50.0F + this.xChange, 30.0F, 1.0F, new Color(64, 64, 64, 255).getRGB());
                     float s = -104.0F + this.xChange;
                     float w = -104.0F + h * 54 + this.xChange;
                     Color color6 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     RenderUtils.drawRoundedCornerRect(s, 22.0F, w, 30.0F, 1.0F, color6.getRGB());
                     {}
                  }
                  break;
               case "arris":
                  {
                     {}

                     GL11.glScalef(-g * 2, -g * 2, g * 2);
                     float l = h;
                     int m = RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(var1.getName() + "  " + l + " hp"), 75);
                     RenderUtils.drawRoundedCornerRect(this.xChange, 0.0F, 45.0F + m + this.xChange, 40.0F, 7.0F, new Color(0, 0, 0, 110).getRGB());
                     String string10 = var1.getName();
                     if (string10 == null) {
                        Intrinsics.throwNpe();
                     }

                     int t = 40 + (int)this.xChange;
                     Color color2 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer.drawString(string10, t, 5, color2.getRGB());
                     String string6 = HEALTH_FORMAT.format(var1.getHealth()) + " hp";
                     boolean bl2 = false;
                     boolean bl3 = false;
                     String string7 = string6;
                     int j = 0;
                     t = 40 + m - iFontRenderer.getStringWidth(string7) + (int)this.xChange;
                     color2 = Color.LIGHT_GRAY;
                     Intrinsics.checkExpressionValueIsNotNull(Color.LIGHT_GRAY, "Color.LIGHT_GRAY");
                     iFontRenderer.drawString(string7, t, 5, color2.getRGB());
                     float n = 5 + iFontRenderer.getFontHeight() + 3.0F;
                     float r = 40.0F + this.xChange;
                     float u = 40 + this.xChange + h * m;
                     float y = n + 4;
                     color2 = Color.GREEN;
                     Intrinsics.checkExpressionValueIsNotNull(Color.GREEN, "Color.GREEN");
                     RenderUtils.drawRect(r, n, u, y, color2.getRGB());
                     RenderUtils.drawRect(
                        40.0F + this.xChange, n + 9, 40 + this.xChange + var1.getTotalArmorValue() / 20.0F * m, n + 13, new Color(77, 128, 255).getRGB()
                     );
                     {}
                  }
                  break;
               case "jello":
                  {
                     {}

                     Color color = new Color(255, 255, 255, ((Number)this.jelloAlphaValue.get()).intValue());
                     IIChatComponent iIChatComponent1 = var1.getDisplayName();
                     if (iIChatComponent1 == null) {
                        Intrinsics.throwNpe();
                     }

                     String string2 = iIChatComponent1.getUnformattedText();
                     if ((Boolean)this.jelloColorValue.get() && StringsKt.startsWith$default(string2, "§", false, 2, null)) {
                        String string3 = string2;
                        byte b = 1;
                        byte c = 2;
                        boolean bl1 = false;
                        if (string3 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String string9 = string3.substring(b, c);
                        Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        color = ColorUtils.colorCode(string9, ((Number)this.jelloAlphaValue.get()).intValue());
                     }

                     Color color1 = new Color(50, 50, 50, ((Number)this.jelloAlphaValue.get()).intValue());
                     int o = iFontRenderer1.getStringWidth(var2);
                     float p = o + 4.0F - (-o - 4.0F);
                     float q = var1.getHealth() / var1.getMaxHealth();
                     GL11.glScalef(-g * 2, -g * 2, g * 2);
                     RenderUtils.drawRect(this.xChange, -iFontRenderer1.getFontHeight() * 3.0F, o + 8.0F + this.xChange, -3.0F, color1);
                     if (gkDrNIAlZFmVQGH(q, 1) > 0) {
                        q = 1.0F;
                     }

                     RenderUtils.drawRect(this.xChange, -3.0F, p * q + this.xChange, 1.0F, color);
                     RenderUtils.drawRect(p * q + this.xChange, -3.0F, o + 8.0F + this.xChange, 1.0F, color1);
                     int ba = 4 + (int)this.xChange;
                     int bb = -iFontRenderer1.getFontHeight() * 2 - 4;
                     Color color5 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(var2, ba, bb, color5.getRGB());
                     GL11.glScalef(0.5F, 0.5F, 0.5F);
                     String string12 = "Health: " + (int)var1.getHealth();
                     ba = 4 + (int)this.xChange;
                     bb = -iFontRenderer1.getFontHeight() * 2;
                     color5 = Color.WHITE;
                     Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
                     iFontRenderer1.drawString(string12, ba, bb, color5.getRGB());
                     {}
                  }
                  break;
               case "material":
                  {
                     {}

                     GL11.glScalef(-g * 2, -g * 2, g * 2);
                     RenderUtils.drawRoundedCornerRect(-40.0F + this.xChange, 0.0F, 40.0F + this.xChange, 30.0F, 5.0F, new Color(72, 72, 72, 220).getRGB());
                     RenderUtils.drawRoundedCornerRect(
                        -35.0F + this.xChange, 7.0F, -35.0F + h * 70 + this.xChange, 12.0F, 2.0F, new Color(10, 250, 10, 255).getRGB()
                     );
                     {}
                  }
            }

            RenderUtils.resetCaps();
            GlStateManager.func_179117_G();
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glPopMatrix();
         }
      }
   }

   public FollowTargetHud() {
      IFontRenderer iFontRenderer = Fonts.com30;
      Intrinsics.checkExpressionValueIsNotNull(Fonts.com30, "Fonts.com30");
      this.fontValue = new FontValue("Font", iFontRenderer);
      this.jelloColorValue = new BoolValue("JelloHPColor", true);
      this.jelloAlphaValue = new IntegerValue("JelloAlpha", 170, 0, 255);
      this.scaleValue = new FloatValue("Scale", 1.0F, 1.0F, 4.0F);
      this.translateY = new FloatValue("TanslateY", 0.55F, -2.0F, 2.0F);
      this.translateX = new FloatValue("TranslateX", 0.0F, -2.0F, 2.0F);
      this.materialShadow = new BoolValue("MaterialShadow", false);
      this.xChange = ((Number)this.translateX.get()).floatValue() * 20;
      this.entityKeep = "yes";
   }

   private static int gkDrNIAlZFmVQGH(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int CxdALLyLGODRn(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007",
      d2 = {
            "Lnet/ccbluex/liquidbounce/features/module/modules/render/FollowTargetHud$Companion;",
            "",
            "()V",
            "HEALTH_FORMAT",
            "Ljava/text/DecimalFormat;",
            "getHEALTH_FORMAT",
            "()Ljava/text/DecimalFormat;",
            "LiquidBounce"
      }
   )
   public static final class Companion {
      @NotNull
      public final DecimalFormat getHEALTH_FORMAT() {
         return FollowTargetHud.HEALTH_FORMAT;
      }

      public Companion() {
      }
   
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { this(); }
}
}
