package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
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
import net.ccbluex.liquidbounce.features.module.modules.misc.Teams;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.GameFontRenderer;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.WorldToScreen;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.GlowShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

@ModuleInfo(name = "NewESP", description = "ESP", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020*J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020#2\u0006\u0010,\u001a\u00020/H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u00060",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/NewESP;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "colorBlueValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "colorGreenValue",
         "colorModeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "colorRainbowValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "colorRedValue",
         "csgoDirectLineValue",
         "csgoShowHealthValue",
         "csgoShowHeldItemValue",
         "csgoShowNameValue",
         "csgoWidthValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "datouValue",
         "getDatouValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "decimalFormat",
         "Ljava/text/DecimalFormat;",
         "invisible",
         "getInvisible",
         "()Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "modeValue",
         "getModeValue",
         "outlineWidthValue",
         "shaderGlowRadiusValue",
         "shaderOutlineRadiusValue",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "doWireFrame",
         "",
         "getColor",
         "Ljava/awt/Color;",
         "entity",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;",
         "isValid",
         "",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "onRender2D",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render2DEvent;",
         "onRender3D",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "LiquidBounce"
   }
)
public final class NewESP extends Module {
   @NotNull
   public final ListValue modeValue = new ListValue(
      "Mode",
      new String[]{"Box", "OtherBox", "WireFrame", "2D", "datou", "Real2D", "CSGO", "CSGO-Old", "Outline", "ShaderOutline", "ShaderGlow", "Jello", "Frame"},
      "CSGO"
   );
   public final FloatValue outlineWidthValue = new FloatValue("Outline-Width", 3.0F, 0.5F, 5.0F);
   public final FloatValue shaderOutlineRadiusValue = new FloatValue("ShaderOutline-Radius", 1.35F, 1.0F, 2.0F);
   public final FloatValue shaderGlowRadiusValue = new FloatValue("ShaderGlow-Radius", 2.3F, 2.0F, 3.0F);
   public final BoolValue csgoDirectLineValue = new BoolValue("CSGO-DirectLine", false);
   public final BoolValue csgoShowHealthValue = new BoolValue("CSGO-ShowHealth", true);
   public final BoolValue csgoShowHeldItemValue = new BoolValue("CSGO-ShowHeldItem", true);
   public final BoolValue csgoShowNameValue = new BoolValue("CSGO-ShowName", true);
   public final FloatValue csgoWidthValue = new FloatValue("CSGOOld-Width", 2.0F, 0.5F, 5.0F);
   public final ListValue colorModeValue = new ListValue("ColorMode", new String[]{"Name", "Armor", "OFF"}, "Name");
   public final IntegerValue colorRedValue = new IntegerValue("R", 255, 0, 255);
   public final IntegerValue colorGreenValue = new IntegerValue("G", 255, 0, 255);
   public final IntegerValue colorBlueValue = new IntegerValue("B", 255, 0, 255);
   public final BoolValue colorRainbowValue = new BoolValue("Rainbow", false);
   @NotNull
   public final ListValue datouValue = new ListValue("datou", new String[]{"yaoer", "huangdou", "caomou", "kaka"}, "yaoer");
   @NotNull
   public final BoolValue invisible = new BoolValue("Invisible", false);
   public final DecimalFormat decimalFormat = new DecimalFormat("0.0");

   @NotNull
   public final ListValue getModeValue() {
      return this.modeValue;
   }

   @NotNull
   public final ListValue getDatouValue() {
      return this.datouValue;
   }

   @NotNull
   public final BoolValue getInvisible() {
      return this.invisible;
   }

   @EventTarget
   public final void onRender3D(@NotNull Render3DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      String string1 = (String)this.modeValue.get();
      boolean bl = false;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string3 = string1.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
      String string = string3;
      Matrix4f matrix4f = WorldToScreen.getMatrix(2982);
      Matrix4f matrix4f1 = WorldToScreen.getMatrix(2983);
      boolean bl2;
      if (!Intrinsics.areEqual(string, "csgo") && !Intrinsics.areEqual(string, "real2d") && !Intrinsics.areEqual(string, "csgo-old")) {
         bl2 = false;
      } else {
         bl2 = true;
         {}
      }

      boolean bl1 = bl2;
      if (bl1) {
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
         GlStateManager.func_179098_w();
         GlStateManager.func_179132_a(true);
         GL11.glLineWidth(1.0F);
      }

      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient == null) {
         Intrinsics.throwNpe();
      }

      for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
         label213:
         if (EntityUtils.isSelected(iEntity, false)) {
            Color color;
            label240: {
               IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
               color = this.getColor(iEntityLivingBase);
               String string2 = string;
               switch (string2) {
                  case "csgo-old":
                     

                     {}
                     break;
                  case "otherbox":
                     

                     {}
                     break label240;
                  case "outline":
                     {
                        {}

                        RenderUtils.drawEntityBox(iEntity, color, true, false, ((Number)this.outlineWidthValue.get()).floatValue());
                        {}
                     }
                     break label213;
                  case "real2d":
                     

                     {}
                     break;
                  case "2d":
                     {
                        {}

                        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
                        ITimer iTimer = MinecraftInstance.mc.getTimer();
                        double o = iEntityLivingBase.getLastTickPosX()
                           + (iEntityLivingBase.getPosX() - iEntityLivingBase.getLastTickPosX()) * iTimer.getRenderPartialTicks()
                           - iRenderManager.getRenderPosX();
                        double p = iEntityLivingBase.getLastTickPosY()
                           + (iEntityLivingBase.getPosY() - iEntityLivingBase.getLastTickPosY()) * iTimer.getRenderPartialTicks()
                           - iRenderManager.getRenderPosY();
                        double r = iEntityLivingBase.getLastTickPosZ()
                           + (iEntityLivingBase.getPosZ() - iEntityLivingBase.getLastTickPosZ()) * iTimer.getRenderPartialTicks()
                           - iRenderManager.getRenderPosZ();
                        int ba = color.getRGB();
                        Color color1 = Color.BLACK;
                        Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
                        RenderUtils.draw2D(iEntityLivingBase, o, p, r, ba, color1.getRGB());
                        {}
                     }
                     break label213;
                  case "box":
                     

                     {}
                     break label240;
                  case "csgo":
                     

                     {}
                     break;
                  case "datou":
                     {
                        {}

                        double d = iEntity.getLastTickPosX()
                           + (iEntity.getPosX() - iEntity.getLastTickPosX()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getRenderPosX();
                        double e = iEntity.getLastTickPosY()
                           + (iEntity.getPosY() - iEntity.getLastTickPosY()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getRenderPosY();
                        double g = iEntity.getLastTickPosZ()
                           + (iEntity.getPosZ() - iEntity.getLastTickPosZ()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getRenderPosZ();
                        GL11.glPushMatrix();
                        float y = (float)d;
                        float z;
                        if (iEntity.isSneaking()) {
                           z = 0.8F;
                           {}
                        } else {
                           z = 1.3F;
                        }

                        GL11.glTranslatef(y, (float)(e + z), (float)g);
                        GL11.glNormal3f(1.0F, 1.0F, 1.0F);
                        MinecraftInstance.mc2.func_175598_ae();
                        GL11.glRotatef(-MinecraftInstance.mc.getRenderManager().getPlayerViewY(), 0.0F, 1.0F, 0.0F);
                        MinecraftInstance.mc2.func_175598_ae();
                        GL11.glRotatef(MinecraftInstance.mc.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
                        float i = 0.06F;
                        GL11.glScalef(-i, -i, i);
                        GL11.glDisable(2896);
                        GL11.glDisable(2929);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        GL11.glPushMatrix();
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                        if (Intrinsics.areEqual((String)this.datouValue.get(), "yaoer")) {
                           RenderUtils.drawImage5(new ResourceLocation("liquidbounce/datou/yaoer.png"), -8, -15, 16, 16);
                        }

                        if (Intrinsics.areEqual((String)this.datouValue.get(), "kaka")) {
                           RenderUtils.drawImage5(new ResourceLocation("liquidbounce/datou/kaka.png"), -8, -15, 16, 16);
                        }

                        if (Intrinsics.areEqual((String)this.datouValue.get(), "huangdou")) {
                           RenderUtils.drawImage5(new ResourceLocation("liquidbounce/datou/huangdou.png"), -8, -15, 16, 16);
                        }

                        if (Intrinsics.areEqual((String)this.datouValue.get(), "caomou")) {
                           RenderUtils.drawImage5(new ResourceLocation("liquidbounce/datou/caomou.png"), -8, -15, 16, 16);
                        }

                        GL11.glPopMatrix();
                        GL11.glPopMatrix();
                        {}
                     }
                     break label213;
                  case "frame":
                     {
                        {}

                        this.doWireFrame();
                        {}
                     }
                  default:
                     break label213;
               }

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
               double[][] f = new double[][]{
                  {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()},
                  {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()},
                  {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()},
                  {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()},
                  {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()},
                  {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()},
                  {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()},
                  {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()}
               };
               float q = MinecraftInstance.mc.getDisplayWidth();
               float h = MinecraftInstance.mc.getDisplayHeight();
               float s = 0.0F;
               float j = 0.0F;
               double[][] m = f;
               int n = m.length;
               int l = 0;

               while (l < n) {
                  double[] k = m[l];
                  Vector2f vector2f1 = WorldToScreen.worldToScreen(
                     new Vector3f((float)k[0], (float)k[1], (float)k[2]),
                     matrix4f,
                     matrix4f1,
                     MinecraftInstance.mc.getDisplayWidth(),
                     MinecraftInstance.mc.getDisplayHeight()
                  );
                  if (vector2f1 != null) {
                     {}

                     Vector2f vector2f = vector2f1;
                     q = RangesKt.coerceAtMost(vector2f.x, q);
                     h = RangesKt.coerceAtMost(vector2f.y, h);
                     s = RangesKt.coerceAtLeast(vector2f.x, s);
                     j = RangesKt.coerceAtLeast(vector2f.y, j);
                  } else {}

                  l++;
                  {}
               }

               if (evZmCAkhhGqKOLLOk(q, MinecraftInstance.mc.getDisplayWidth()) != 0
                  && evZmCAkhhGqKOLLOk(h, MinecraftInstance.mc.getDisplayHeight()) != 0
                  && evZmCAkhhGqKOLLOk(s, 0.0F) != 0
                  && evZmCAkhhGqKOLLOk(j, 0.0F) != 0) {
                  if (Intrinsics.areEqual(string, "csgo")) {
                     RenderUtils.glColor(color);
                     if (!(Boolean)this.csgoDirectLineValue.get()) {
                        float t = (s - q) / 3.0F;
                        float w = (j - h) / 3.0F;
                        GL11.glBegin(3);
                        GL11.glVertex2f(q, h + w);
                        GL11.glVertex2f(q, h);
                        GL11.glVertex2f(q + t, h);
                        GL11.glEnd();
                        GL11.glBegin(3);
                        GL11.glVertex2f(q, j - w);
                        GL11.glVertex2f(q, j);
                        GL11.glVertex2f(q + t, j);
                        GL11.glEnd();
                        GL11.glBegin(3);
                        GL11.glVertex2f(s - t, h);
                        GL11.glVertex2f(s, h);
                        GL11.glVertex2f(s, h + w);
                        GL11.glEnd();
                        GL11.glBegin(3);
                        GL11.glVertex2f(s - t, j);
                        GL11.glVertex2f(s, j);
                        GL11.glVertex2f(s, j - w);
                        GL11.glEnd();
                        {}
                     } else {
                        GL11.glBegin(2);
                        GL11.glVertex2f(q, h);
                        GL11.glVertex2f(q, j);
                        GL11.glVertex2f(s, j);
                        GL11.glVertex2f(s, h);
                        GL11.glEnd();
                     }

                     if ((Boolean)this.csgoShowHealthValue.get()) {
                        float u = (j - h) * (1.0F - iEntityLivingBase.getHealth() / iEntityLivingBase.getMaxHealth());
                        GL11.glColor4f(0.1F, 1.0F, 0.1F, 1.0F);
                        GL11.glBegin(7);
                        GL11.glVertex2f(s + 2.0F, h + u);
                        GL11.glVertex2f(s + 2.0F, j);
                        GL11.glVertex2f(s + 3.0F, j);
                        GL11.glVertex2f(s + 3.0F, h + u);
                        GL11.glEnd();
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                        GL11.glEnable(3553);
                        GL11.glEnable(2929);
                        MinecraftInstance.mc
                           .getFontRendererObj()
                           .drawString(
                              this.decimalFormat.format(iEntityLivingBase.getHealth()) + "§c❤",
                              s + 4.0F,
                              h + u,
                              ColorUtils.healthColor$default(iEntityLivingBase.getHealth(), iEntityLivingBase.getMaxHealth(), 0, 4, null).getRGB(),
                              false
                           );
                        GL11.glDisable(3553);
                        GL11.glDisable(2929);
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                     }

                     if ((Boolean)this.csgoShowHeldItemValue.get() && MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                        IItemStack iItemStack = iEntityLivingBase.asEntityPlayer().getHeldItem();
                        if (iItemStack != null) {
                           string3 = iItemStack.getDisplayName();
                           {}
                        } else {
                           string3 = null;
                        }

                        if (string3 != null) {
                           GL11.glEnable(3553);
                           GL11.glEnable(2929);
                           if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                              IFontRenderer iFontRenderer = MinecraftInstance.mc.getFontRendererObj();
                              IItemStack iItemStack1 = iEntityLivingBase.asEntityPlayer().getHeldItem();
                              if (iItemStack1 == null) {
                                 Intrinsics.throwNpe();
                              }

                              iFontRenderer.drawCenteredString(iItemStack1.getDisplayName(), q + (s - q) / 2.0F, j + 2.0F, -1);
                           }

                           GL11.glDisable(3553);
                           GL11.glDisable(2929);
                        }
                     }

                     if ((Boolean)this.csgoShowNameValue.get()) {
                        GL11.glEnable(3553);
                        GL11.glEnable(2929);
                        if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                           IFontRenderer iFontRenderer1 = MinecraftInstance.mc.getFontRendererObj();
                           IIChatComponent iIChatComponent = iEntityLivingBase.getDisplayName();
                           if (iIChatComponent == null) {
                              Intrinsics.throwNpe();
                           }

                           iFontRenderer1.drawCenteredString(iIChatComponent.getFormattedText(), q + (s - q) / 2.0F, h - 12.0F, -1);
                        }

                        GL11.glDisable(3553);
                        GL11.glDisable(2929);
                        {}
                     }
                  } else if (Intrinsics.areEqual(string, "real2d")) {
                     RenderUtils.drawRect(q - 1, h - 1, q, j, color);
                     RenderUtils.drawRect(s, h - 1, s + 1, j + 1, color);
                     RenderUtils.drawRect(q - 1, j, s, j + 1, color);
                     RenderUtils.drawRect(q - 1, h - 1, s, h, color);
                     {}
                  } else {
                     if (Intrinsics.areEqual(string, "csgo-old")) {
                        float v = ((Number)this.csgoWidthValue.get()).floatValue() * ((j - h) / 50);
                        RenderUtils.drawRect(q - v, h - v, q, j, color);
                        RenderUtils.drawRect(s, h - v, s + v, j + v, color);
                        RenderUtils.drawRect(q - v, j, s, j + v, color);
                        RenderUtils.drawRect(q - v, h - v, s, h, color);
                        float x = (j + v - h) * (iEntityLivingBase.getHealth() / iEntityLivingBase.getMaxHealth());
                        RenderUtils.drawRect(q - v * 3, h - v, q - v * 2, j + v, Color.GRAY);
                        RenderUtils.drawRect(
                           q - v * 3,
                           j - x,
                           q - v * 2,
                           j + v,
                           ColorUtils.healthColor$default(iEntityLivingBase.getHealth(), iEntityLivingBase.getMaxHealth(), 0, 4, null)
                        );
                     }

                     {}
                  }
               }
               break label213;
            }

            RenderUtils.drawEntityBox(iEntity, color, Intrinsics.areEqual(string, "otherbox") ^ true, true, ((Number)this.outlineWidthValue.get()).floatValue());
            {}
         }

         {}
      }

      if (bl1) {
         GL11.glEnable(2929);
         GL11.glMatrixMode(5889);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         GL11.glPopMatrix();
         GL11.glPopAttrib();
      }
   }

   public final boolean isValid(@NotNull IEntityLivingBase var1) {
      Intrinsics.checkParameterIsNotNull(var1, "entity");
      boolean bl;
      if (var1 != MinecraftInstance.mc.getThePlayer() && JjIRellldSIWriOLkt(var1.getHealth(), 0.0F) > 0 && var1 instanceof EntityPlayer && !AntiBot.isBot(var1)
         )
       {
         bl = true;
         {}
      } else {
         bl = false;
      }

      return bl;
   }

   public final void doWireFrame() {
      Matrix4f matrix4f = WorldToScreen.getMatrix(2982);
      Matrix4f matrix4f1 = WorldToScreen.getMatrix(2983);
      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient == null) {
         Intrinsics.throwNpe();
      }

      for (IEntityPlayer iEntityPlayer : iWorldClient.getPlayerEntities()) {
         if (iEntityPlayer.asEntityLivingBase().isInvisible() && !(Boolean)this.invisible.getValue()) {
            return;
         }

         if (this.isValid(iEntityPlayer)) {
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
            GlStateManager.func_179098_w();
            GL11.glDepthMask(true);
            GL11.glLineWidth(2.0F);
            IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
            ITimer iTimer = MinecraftInstance.mc.getTimer();
            IAxisAlignedBB iAxisAlignedBB = iEntityPlayer.getEntityBoundingBox()
               .offset(-iEntityPlayer.getPosX(), -iEntityPlayer.getPosY(), -iEntityPlayer.getPosZ())
               .offset(
                  iEntityPlayer.getLastTickPosX() + (iEntityPlayer.getPosX() - iEntityPlayer.getLastTickPosX()) * iTimer.getRenderPartialTicks(),
                  iEntityPlayer.getLastTickPosY() + (iEntityPlayer.getPosY() - iEntityPlayer.getLastTickPosY()) * iTimer.getRenderPartialTicks(),
                  iEntityPlayer.getLastTickPosZ() + (iEntityPlayer.getPosZ() - iEntityPlayer.getLastTickPosZ()) * iTimer.getRenderPartialTicks()
               )
               .offset(
                  -MinecraftInstance.mc.getRenderManager().getRenderPosX(),
                  -MinecraftInstance.mc.getRenderManager().getRenderPosY(),
                  -MinecraftInstance.mc.getRenderManager().getRenderPosZ()
               );
            double[][] d = new double[][]{
               {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()},
               {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()},
               {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()},
               {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()},
               {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()},
               {iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()},
               {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()},
               {iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()}
            };
            float f = FloatCompanionObject.INSTANCE.getMAX_VALUE();
            float g = FloatCompanionObject.INSTANCE.getMAX_VALUE();
            float h = -1.0F;
            float i = -1.0F;
            double[][] k = d;
            int l = k.length;
            int j = 0;

            while (j < l) {
               double[] e = k[j];
               Vector2f vector2f1 = WorldToScreen.worldToScreen(
                  new Vector3f((float)e[0], (float)e[1], (float)e[2]),
                  matrix4f,
                  matrix4f1,
                  MinecraftInstance.mc.getDisplayWidth(),
                  MinecraftInstance.mc.getDisplayHeight()
               );
               if (vector2f1 != null) {
                  {}

                  Vector2f vector2f = vector2f1;
                  f = Math.min(vector2f.x, f);
                  g = Math.min(vector2f.y, g);
                  h = Math.max(vector2f.x, h);
                  i = Math.max(vector2f.y, i);
               } else {}

               j++;
               {}
            }

            Module module = LiquidBounce.INSTANCE.getModuleManager().get(Teams.class);
            if (module == null) {
               throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.misc.Teams");
            }

            Teams teams = (Teams)module;
            if (toikhUflOWr(f, 0) > 0
               || toikhUflOWr(g, 0) > 0
               || LjrujShLuEWSPLEpTUZ(h, MinecraftInstance.mc.getDisplayWidth()) <= 0
               || LjrujShLuEWSPLEpTUZ(i, MinecraftInstance.mc.getDisplayWidth()) <= 0) {
               float m = iEntityPlayer.getTotalArmorValue2() * 1 + iEntityPlayer.getHealth() * 2;
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               float o = iEntityPlayerSP.getTotalArmorValue2();
               IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               Color color1;
               if (toikhUflOWr(m, o + iEntityPlayerSP1.getHealth() * 2) > 0) {
                  color1 = new Color(255, 0, 0);
                  {}
               } else {
                  color1 = new Color(255, 255, 255);
               }

               Color color = color1;
               if (teams.isInYourTeam(iEntityPlayer)) {
                  color = new Color(50, 255, 50);
               }

               int n;
               if (iEntityPlayer.getHurtTime() == 0) {
                  n = color.getRGB();
                  {}
               } else {
                  n = new Color(255, 0, 0).getRGB();
               }

               RenderUtils.color(n);
               GL11.glBegin(2);
               GL11.glVertex2f(f, g);
               GL11.glVertex2f(f, i);
               GL11.glVertex2f(h, i);
               GL11.glVertex2f(h, g);
               GL11.glEnd();
            }

            GL11.glEnable(2929);
            GL11.glMatrixMode(5889);
            GL11.glPopMatrix();
            GL11.glMatrixMode(5888);
            GL11.glPopMatrix();
            GL11.glPopAttrib();
         }

         {}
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
      ArrayList arrayList2;
      Intrinsics.checkExpressionValueIsNotNull(lowerMode, "(this as java.lang.String).toLowerCase()");
      String string = lowerMode;
      float f = var1.getPartialTicks();
      if (StringsKt.equals(string, "jello", true)) {
         ArrayList<IEntityLivingBase> arrayList = new ArrayList<>();
         GlowShader glowShader = GlowShader.GLOW_SHADER;
         Intrinsics.checkExpressionValueIsNotNull(GlowShader.GLOW_SHADER, "GlowShader.GLOW_SHADER");
         FramebufferShader framebufferShader1 = glowShader;
         float h = 3.0F;
         Color color1 = new Color(120, 120, 120);
         Color color2 = new Color(120, 0, 0);
         boolean bl2 = true;
         int i = 0;
         byte b = 1;

         while (i <= b) {
            framebufferShader1.startDraw(f);
            IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient1 == null) {
               Intrinsics.throwNpe();
            }

            for (IEntity iEntity1 : iWorldClient1.getLoadedEntityList()) {
               if (EntityUtils.isSelected(iEntity1, false)) {
                  IEntityLivingBase iEntityLivingBase1 = iEntity1.asEntityLivingBase();
                  if (bl2 && iEntityLivingBase1.getHurtTime() > 0) {
                     arrayList.add(iEntityLivingBase1);
                     {}
                  } else {
                     MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity1, f, true);
                  }
               }

               {}
            }

            framebufferShader1.stopDraw(color1, h, 1.0F);
            if (arrayList.size() > 0) {
               framebufferShader1.startDraw(f);

               for (IEntityLivingBase iEntityLivingBase3 : arrayList) {
                  IRenderManager iRenderManager1 = MinecraftInstance.mc.getRenderManager();
                  Intrinsics.checkExpressionValueIsNotNull(iEntityLivingBase3, "entity");
                  iRenderManager1.renderEntityStatic(iEntityLivingBase3, f, true);
                  {}
               }

               framebufferShader1.stopDraw(color2, h, 1.0F);
            }

            OutlineShader outlineShader = OutlineShader.OUTLINE_SHADER;
            Intrinsics.checkExpressionValueIsNotNull(OutlineShader.OUTLINE_SHADER, "OutlineShader.OUTLINE_SHADER");
            framebufferShader1 = outlineShader;
            h = 1.2F;
            color1 = new Color(255, 255, 255, 170);
            color2 = new Color(255, 0, 0, 170);
            bl2 = false;
            i++;
            {}
         }
      } else {
         String string2 = string;
         FramebufferShader framebufferShader2;
         switch (string2) {
            case "shaderoutline":
               

               {}

               framebufferShader2 = OutlineShader.OUTLINE_SHADER;
               {}
               break;
            case "shaderglow":
               {
                  {}

                  framebufferShader2 = GlowShader.GLOW_SHADER;
                  {}
                  break;
               }

               
            default:
               return;
         }

         FramebufferShader framebufferShader;
         float j;
         label155: {
            framebufferShader = framebufferShader2;
            String string3 = string;
            switch (string3) {
               case "shaderoutline":
                  {
                     {}

                     j = ((Number)this.shaderOutlineRadiusValue.get()).floatValue();
                     {}
                     break label155;
                  }
                  
               case "shaderglow":
                  {
                     {}

                     j = ((Number)this.shaderGlowRadiusValue.get()).floatValue();
                     {}
                     break label155;
                  }
            }

            j = 1.0F;
         }

         float g = j;
         Map map = new HashMap();
         IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
            if (EntityUtils.isSelected(iEntity, false)) {
               IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
               Color color = this.getColor(iEntityLivingBase);
               if (!map.containsKey(color)) {
                  map.put(color, new ArrayList());
               }

               arrayList2 = (ArrayList)map.get(color);
               if (arrayList2 == null) {
                  Intrinsics.throwNpe();
               }

               arrayList2.add(iEntityLivingBase);
            }

            {}
         }

         Map map1 = map;
         boolean bl3 = false;

         for (Entry entry1 : ((java.util.Map<?, ?>)map1).entrySet()) {
            Entry entry = entry1;
            boolean bl1 = false;
            Color color3 = (Color)entry.getKey();
            entry = entry1;
            bl1 = false;
            ArrayList<IEntityLivingBase> arrayList1 = (ArrayList<IEntityLivingBase>)entry.getValue();
            framebufferShader.startDraw(f);

            for (IEntityLivingBase iEntityLivingBase2 : arrayList1) {
               IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
               Intrinsics.checkExpressionValueIsNotNull(iEntityLivingBase2, "entity");
               iRenderManager.renderEntityStatic(iEntityLivingBase2, f, true);
               {}
            }

            framebufferShader.stopDraw(color3, g, 1.0F);
            {}
         }
      }
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }

   @NotNull
   public final Color getColor(@NotNull IEntity var1) {
      Intrinsics.checkParameterIsNotNull(var1, "entity");
      if (MinecraftInstance.classProvider.isEntityLivingBase(var1)) {
         if (var1.asEntityLivingBase().getHurtTime() > 0) {
            Color color2 = Color.RED;
            Intrinsics.checkExpressionValueIsNotNull(Color.RED, "Color.RED");
            return color2;
         }

         if (EntityUtils.INSTANCE.isFriend(var1)) {
            Color color1 = Color.BLUE;
            Intrinsics.checkExpressionValueIsNotNull(Color.BLUE, "Color.BLUE");
            return color1;
         }

         if (Intrinsics.areEqual((String)this.colorModeValue.get(), "Name")) {
            IIChatComponent iIChatComponent = var1.getDisplayName();
            if (iIChatComponent == null) {
               Intrinsics.throwNpe();
            }

            String string = iIChatComponent.getFormattedText();
            int i = 0;
            if (string == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            char[] d = string.toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(d, "(this as java.lang.String).toCharArray()");
            char[] c = d;
            int k = 0;
            i = c.length;

            while (k < i) {
               if (c[k] == 167) {
                  if (k + 1 >= c.length) {
                     {}
                  } else {
                     int j = GameFontRenderer.Companion.getColorIndex(c[k + 1]);
                     if (j >= 0) {
                        if (j <= 15) {
                           return new Color(ColorUtils.hexColors[j]);
                        }

                        {}
                     }
                  }
               }

               k++;
               {}
            }
         } else if (Intrinsics.areEqual((String)this.colorModeValue.get(), "Armor") && var1 instanceof IEntityPlayer) {
            IItemStack iItemStack1 = (IItemStack)((IEntityPlayer)var1).getInventory().getArmorInventory().get(3);
            if (iItemStack1 == null) {
               return new Color(Integer.MAX_VALUE);
            }

            {}

            IItemStack iItemStack = iItemStack1;
            if (MinecraftInstance.classProvider.isEntityPlayer(iItemStack)) {
               IItem iItem = iItemStack.getItem();
               if (iItem == null) {
                  throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor");
               }

               IItemArmor iItemArmor = (IItemArmor)iItem;
               return new Color(iItemArmor.getColor(iItemStack));
            }
         }
      }

      Color color;
      if ((Boolean)this.colorRainbowValue.get()) {
         color = ColorUtils.rainbow();
         {}
      } else {
         color = new Color(
            ((Number)this.colorRedValue.get()).intValue(), ((Number)this.colorGreenValue.get()).intValue(), ((Number)this.colorBlueValue.get()).intValue()
         );
      }

      return color;
   }

   private static int evZmCAkhhGqKOLLOk(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int JjIRellldSIWriOLkt(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int toikhUflOWr(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int LjrujShLuEWSPLEpTUZ(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
