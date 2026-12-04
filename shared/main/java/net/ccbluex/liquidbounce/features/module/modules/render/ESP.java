package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.GameFontRenderer;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.WorldToScreen;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.GlowShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

@ModuleInfo(name = "ESP", description = "Allows you to see targets through walls.", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0012\u0010\u001c\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001dH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/ESP;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "botValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "colorBlueValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "colorGreenValue",
         "colorRainbow",
         "colorRedValue",
         "colorTeam",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "shaderGlowRadius",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "shaderOutlineRadius",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "getColor",
         "Ljava/awt/Color;",
         "entity",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;",
         "onRender2D",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render2DEvent;",
         "onRender3D",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "Companion",
         "LiquidBounce"
   }
)
public final class ESP extends Module {
   @JvmField
   @NotNull
   public final ListValue modeValue = new ListValue(
      "Mode", new String[]{"Box", "OtherBox", "WireFrame", "2D", "Real2D", "Outline", "ShaderOutline", "ShaderGlow"}, "Box"
   );
   public final FloatValue shaderOutlineRadius = new FloatValue("ShaderOutline-Radius", 1.35F, 1.0F, 2.0F);
   public final FloatValue shaderGlowRadius = new FloatValue("ShaderGlow-Radius", 2.3F, 2.0F, 3.0F);
   public final IntegerValue colorRedValue = new IntegerValue("R", 255, 0, 255);
   public final IntegerValue colorGreenValue = new IntegerValue("G", 255, 0, 255);
   public final IntegerValue colorBlueValue = new IntegerValue("B", 255, 0, 255);
   public final BoolValue colorRainbow = new BoolValue("Rainbow", false);
   public final BoolValue colorTeam = new BoolValue("Team", false);
   public final BoolValue botValue = new BoolValue("Bots", true);
   @JvmField
   public static boolean renderNameTags = true;
   public static final ESP.Companion Companion = new ESP.Companion(null);

   @EventTarget
   public final void onRender3D(@Nullable Render3DEvent var1) {
      String string = (String)this.modeValue.get();
      Matrix4f matrix4f = WorldToScreen.getMatrix(2982);
      Matrix4f matrix4f1 = WorldToScreen.getMatrix(2983);
      boolean bl = StringsKt.equals(string, "real2d", true);
      if (bl) {
         GL11.glPushAttrib(8192);
         GL11.glEnable(3042);
         GL11.glDisable(3553);
         GL11.glDisable(2929);
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glOrtho(0.0, MinecraftInstance.mc.getDisplayWidth(), MinecraftInstance.mc.getDisplayHeight(), 0.0, -1.0, 1.0);
         GL11.glMatrixMode(5888);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glDisable(2929);
         GL11.glBlendFunc(770, 771);
         MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
         GL11.glDepthMask(true);
         GL11.glLineWidth(1.0F);
      }

      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient == null) {
         Intrinsics.throwNpe();
      }

      for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
         if (MinecraftInstance.classProvider.isEntityLivingBase(iEntity)) {
            if (!(Boolean)this.botValue.get() && AntiBot.isBot(iEntity.asEntityLivingBase())) {
               {}
            } else {
               label100:
               if (Intrinsics.areEqual(iEntity, MinecraftInstance.mc.getThePlayer()) ^ true && EntityUtils.isSelected(iEntity, false)) {
                  IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
                  Color color = this.getColor(iEntityLivingBase);
                  String string1 = string;
                  boolean bl1 = false;
                  if (string1 == null) {
                     throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                  }

                  String string2 = string1.toLowerCase();
                  Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
                  string1 = string2;
                  switch (string1) {
                     case "otherbox":
                        
                        break;
                     case "real2d":
                        

                        {}

                        IRenderManager iRenderManager1 = MinecraftInstance.mc.getRenderManager();
                        ITimer iTimer1 = MinecraftInstance.mc.getTimer();
                        IAxisAlignedBB iAxisAlignedBB = iEntityLivingBase.getEntityBoundingBox()
                           .offset(-iEntityLivingBase.getPosX(), -iEntityLivingBase.getPosY(), -iEntityLivingBase.getPosZ())
                           .offset(
                              iEntityLivingBase.getLastTickPosX()
                                 + (iEntityLivingBase.getPosX() - iEntityLivingBase.getLastTickPosX()) * iTimer1.getRenderPartialTicks(),
                              iEntityLivingBase.getLastTickPosY()
                                 + (iEntityLivingBase.getPosY() - iEntityLivingBase.getLastTickPosY()) * iTimer1.getRenderPartialTicks(),
                              iEntityLivingBase.getLastTickPosZ()
                                 + (iEntityLivingBase.getPosZ() - iEntityLivingBase.getLastTickPosZ()) * iTimer1.getRenderPartialTicks()
                           )
                           .offset(-iRenderManager1.getRenderPosX(), -iRenderManager1.getRenderPosY(), -iRenderManager1.getRenderPosZ());
                        double[][] e = new double[][]{
                           {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()},
                           {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()},
                           {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()},
                           {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()},
                           {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()},
                           {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()},
                           {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()},
                           {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()}
                        };
                        float o = FloatCompanionObject.INSTANCE.getMAX_VALUE();
                        float g = FloatCompanionObject.INSTANCE.getMAX_VALUE();
                        float p = -1.0F;
                        float i = -1.0F;
                        double[][] l = e;
                        int m = l.length;
                        int k = 0;

                        while (k < m) {
                           double[] j = l[k];
                           Vector2f vector2f1 = WorldToScreen.worldToScreen(
                              new Vector3f((float)j[0], (float)j[1], (float)j[2]),
                              matrix4f,
                              matrix4f1,
                              MinecraftInstance.mc.getDisplayWidth(),
                              MinecraftInstance.mc.getDisplayHeight()
                           );
                           if (vector2f1 != null) {
                              {}

                              Vector2f vector2f = vector2f1;
                              float n = vector2f.x;
                              boolean bl2 = false;
                              o = Math.min(n, o);
                              n = vector2f.y;
                              bl2 = false;
                              g = Math.min(n, g);
                              n = vector2f.x;
                              bl2 = false;
                              p = Math.max(n, p);
                              n = vector2f.y;
                              bl2 = false;
                              i = Math.max(n, i);
                           } else {}

                           k++;
                           {}
                        }

                        if (QOaGLATqMcjLbur(o, 0) <= 0
                           && QOaGLATqMcjLbur(g, 0) <= 0
                           && iniGErfJwJWG(p, MinecraftInstance.mc.getDisplayWidth()) > 0
                           && iniGErfJwJWG(i, MinecraftInstance.mc.getDisplayWidth()) > 0) {
                           break label100;
                        }

                        GL11.glColor4f(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, 1.0F);
                        GL11.glBegin(2);
                        GL11.glVertex2f(o, g);
                        GL11.glVertex2f(o, i);
                        GL11.glVertex2f(p, i);
                        GL11.glVertex2f(p, g);
                        GL11.glEnd();
                        {}
                        break label100;
                     case "2d":
                        {
                           {}

                           IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
                           ITimer iTimer = MinecraftInstance.mc.getTimer();
                           double d = iEntityLivingBase.getLastTickPosX()
                              + (iEntityLivingBase.getPosX() - iEntityLivingBase.getLastTickPosX()) * iTimer.getRenderPartialTicks()
                              - iRenderManager.getRenderPosX();
                           double f = iEntityLivingBase.getLastTickPosY()
                              + (iEntityLivingBase.getPosY() - iEntityLivingBase.getLastTickPosY()) * iTimer.getRenderPartialTicks()
                              - iRenderManager.getRenderPosY();
                           double h = iEntityLivingBase.getLastTickPosZ()
                              + (iEntityLivingBase.getPosZ() - iEntityLivingBase.getLastTickPosZ()) * iTimer.getRenderPartialTicks()
                              - iRenderManager.getRenderPosZ();
                           int q = color.getRGB();
                           Color color1 = Color.BLACK;
                           Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
                           RenderUtils.draw2D(iEntityLivingBase, d, f, h, q, color1.getRGB());
                           {}
                        }
                        break label100;
                     case "box":
                        {
                           {}
                           break;
                        }
                     default:
                        break label100;
                  }

                  boolean bl3;
                  if (!StringsKt.equals(string, "otherbox", true)) {
                     bl3 = true;
                     {}
                  } else {
                     bl3 = false;
                  }

                  RenderUtils.drawEntityBox(iEntity, color, bl3);
                  {}
               }
            }
         }

         {}
      }

      if (bl) {
         GL11.glEnable(2929);
         GL11.glMatrixMode(5889);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         GL11.glPopMatrix();
         GL11.glPopAttrib();
      }
   }

   @EventTarget
   public final void onRender2D(@NotNull Render2DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      String string1 = (String)this.modeValue.get();
      boolean bl = false;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String lowerMode = string1.toLowerCase();
      ArrayList arrayList1;
      Intrinsics.checkExpressionValueIsNotNull(lowerMode, "(this as java.lang.String).toLowerCase()");
      String string = lowerMode;
      float g = var1.getPartialTicks();
      FramebufferShader framebufferShader1;
      if (StringsKt.equals(string, "shaderoutline", true)) {
         framebufferShader1 = OutlineShader.OUTLINE_SHADER;
         {}
      } else {
         GlowShader glowShader;
         if (StringsKt.equals(string, "shaderglow", true)) {
            glowShader = GlowShader.GLOW_SHADER;
            {}
         } else {
            glowShader = null;
         }

         framebufferShader1 = glowShader;
      }

      if (framebufferShader1 != null) {
         if (((85 + 136 - 94 + 50 ^ 98 + 29 - 2 + 31) & (111 + 26 - 67 + 102 ^ 70 + 62 - 36 + 33 ^ -" ".length())) <= 0) {
            FramebufferShader framebufferShader = framebufferShader1;
            float h;
            if (StringsKt.equals(string, "shaderoutline", true)) {
               h = ((Number)this.shaderOutlineRadius.get()).floatValue();
               {}
            } else if (StringsKt.equals(string, "shaderglow", true)) {
               h = ((Number)this.shaderGlowRadius.get()).floatValue();
               {}
            } else {
               h = 1.0F;
            }

            float f = h;
            renderNameTags = false;

            try {
               HashMap hashMap = new HashMap();
               IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
               if (iWorldClient == null) {
                  Intrinsics.throwNpe();
               }

               for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
                  if (!EntityUtils.isSelected(iEntity, false)) {
                     {}
                  } else if (AntiBot.isBot(iEntity.asEntityLivingBase()) && !(Boolean)this.botValue.get()) {
                     {}
                  } else {
                     Color color = this.getColor(iEntity);
                     if (!hashMap.containsKey(color)) {
                        hashMap.put(color, new ArrayList());
                     }

                     arrayList1 = (ArrayList)hashMap.get(color);
                     if (arrayList1 == null) {
                        Intrinsics.throwNpe();
                     }

                     arrayList1.add(iEntity);
                  }

                  {}
               }

               Map map = hashMap;
               boolean bl1 = false;

               for (Entry entry1 : ((java.util.Map<?, ?>)map).entrySet()) {
                  Entry entry = entry1;
                  boolean bl2 = false;
                  Color color1 = (Color)entry.getKey();
                  entry = entry1;
                  bl2 = false;
                  ArrayList arrayList = (ArrayList)entry.getValue();
                  framebufferShader.startDraw(g);

                  for (IEntity iEntity1 : (ArrayList<IEntity>)arrayList) {
                     IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
                     Intrinsics.checkExpressionValueIsNotNull(iEntity1, "entity");
                     iRenderManager.renderEntityStatic(iEntity1, g, true);
                     {}
                  }

                  framebufferShader.stopDraw(color1, f, 1.0F);
                  {}
               }
            } catch (Exception exception) {
               ClientUtils.getLogger().error("An error occurred while rendering all entities for shader esp", exception);
            }

            renderNameTags = true;
            framebufferShader.stopDraw(this.getColor(null), f, 1.0F);
         }
      }
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }

   @NotNull
   public final Color getColor(@Nullable IEntity var1) {
      ESP eSP = this;
      boolean bl = false;
      boolean bl1 = false;
      ESP eSP1 = eSP;
      int i = 0;
      if (var1 != null && MinecraftInstance.classProvider.isEntityLivingBase(var1)) {
         IEntityLivingBase iEntityLivingBase = var1.asEntityLivingBase();
         if (iEntityLivingBase.getHurtTime() > 0) {
            Color color2 = Color.RED;
            Intrinsics.checkExpressionValueIsNotNull(Color.RED, "Color.RED");
            return color2;
         }

         if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase) && PlayerExtensionKt.isClientFriend(iEntityLivingBase.asEntityPlayer())) {
            Color color1 = Color.BLUE;
            Intrinsics.checkExpressionValueIsNotNull(Color.BLUE, "Color.BLUE");
            return color1;
         }

         if ((Boolean)eSP1.colorTeam.get()) {
            IIChatComponent iIChatComponent = iEntityLivingBase.getDisplayName();
            if (iIChatComponent != null) {
               {}

               String string = iIChatComponent.getFormattedText();
               int j = 0;
               if (string == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               char[] d = string.toCharArray();
               Intrinsics.checkExpressionValueIsNotNull(d, "(this as java.lang.String).toCharArray()");
               char[] c = d;
               int m = Integer.MAX_VALUE;
               j = 0;
               int k = c.length;

               while (j < k) {
                  if (c[j] == 167) {
                     if (j + 1 >= c.length) {
                        {}
                     } else {
                        int l = GameFontRenderer.Companion.getColorIndex(c[j + 1]);
                        if (l >= 0) {
                           if (l <= 15) {
                              m = ColorUtils.hexColors[l];
                              {}
                              break;
                           }

                           {}
                        }
                     }
                  }

                  j++;
                  {}
               }

               return new Color(m);
            }

            {}
         }
      }

      Color color;
      if ((Boolean)this.colorRainbow.get()) {
         color = ColorUtils.rainbow();
         {}
      } else {
         color = new Color(
            ((Number)this.colorRedValue.get()).intValue(), ((Number)this.colorGreenValue.get()).intValue(), ((Number)this.colorBlueValue.get()).intValue()
         );
      }

      return color;
   }

   private static int QOaGLATqMcjLbur(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int iniGErfJwJWG(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005",
      d2 = {"Lnet/ccbluex/liquidbounce/features/module/modules/render/ESP$Companion;", "", "()V", "renderNameTags", "", "LiquidBounce"}
   )
   public static final class Companion {
      public Companion() {
      }
   
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { this(); }
}
}
