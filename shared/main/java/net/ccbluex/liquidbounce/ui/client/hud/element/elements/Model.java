package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ElementInfo(name = "Model")
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018",
   d2 = {
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Model;",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;",
         "x",
         "",
         "y",
         "(DD)V",
         "customPitch",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "customYaw",
         "pitchMode",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "rotate",
         "",
         "rotateDirection",
         "",
         "yawMode",
         "drawElement",
         "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;",
         "drawEntityOnScreen",
         "",
         "yaw",
         "pitch",
         "entityLivingBase",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "LiquidBounce"
   }
)
public final class Model extends Element {
   public final ListValue yawMode = new ListValue("Yaw", new String[]{"Player", "Animation", "Custom"}, "Animation");
   public final FloatValue customYaw = new FloatValue("CustomYaw", 0.0F, -180.0F, 180.0F);
   public final ListValue pitchMode = new ListValue("Pitch", new String[]{"Player", "Custom"}, "Player");
   public final FloatValue customPitch = new FloatValue("CustomPitch", 0.0F, -90.0F, 90.0F);
   public float rotate;
   public boolean rotateDirection;

   @NotNull
   @Override
   public Border drawElement() {
      String string = (String)this.yawMode.get();
      int i = 0;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      float j;
      label101: {
         String string4 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
         string = string4;
         switch (string) {
            case "custom":
               {
                  {}

                  j = ((Number)this.customYaw.get()).floatValue();
                  {}
                  break label101;
               }
               
            case "player":
               {
                  {}

                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  j = iEntityPlayerSP.getRotationYaw();
                  {}
                  break label101;
               }
               
            case "animation":
               {
                  {}

                  i = RenderUtils.deltaTime;
                  if (this.rotateDirection) {
                     if (CCBXAMCTGhIHyoOi(this.rotate, 70.0F) <= 0) {
                        this.rotate += 0.12F * i;
                        {}
                     } else {
                        this.rotateDirection = false;
                        this.rotate = 70.0F;
                        {}
                     }
                  } else if (iKcwwvCMPtI(this.rotate, -70.0F) >= 0) {
                     this.rotate -= 0.12F * i;
                     {}
                  } else {
                     this.rotateDirection = true;
                     this.rotate = -70.0F;
                  }

                  j = this.rotate;
                  {}
                  break label101;
               }
         }

         j = 0.0F;
      }

      float f = j;
      String string1 = (String)this.pitchMode.get();
      boolean bl = false;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      label92: {
         String string3 = string1.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
         String string2 = string3;
         switch (string2) {
            case "custom":
               {
                  {}

                  j = ((Number)this.customPitch.get()).floatValue();
                  {}
                  break label92;
               }
               
            case "player":
               {
                  IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP1 == null) {
                     Intrinsics.throwNpe();
                  }

                  j = iEntityPlayerSP1.getRotationPitch();
                  {}
                  break label92;
               }
         }

         j = 0.0F;
      }

      float g = j;
      if (iKcwwvCMPtI(g, 0) > 0) {
         j = -g;
         {}
      } else {
         boolean bl1 = false;
         j = Math.abs(g);
      }

      float h = j;
      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      this.drawEntityOnScreen(f, h, iEntityPlayerSP2);
      return new Border(30.0F, 10.0F, -30.0F, -100.0F);
   }

   public final void drawEntityOnScreen(float var1, float var2, IEntityLivingBase var3) {
      MinecraftInstance.classProvider.getGlStateManager().resetColor();
      MinecraftInstance.classProvider.getGlStateManager().enableColorMaterial();
      GL11.glPushMatrix();
      GL11.glTranslatef(0.0F, 0.0F, 50.0F);
      GL11.glScalef(-50.0F, 50.0F, 50.0F);
      GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
      float f = var3.getRenderYawOffset();
      float g = var3.getRotationYaw();
      float h = var3.getRotationPitch();
      float i = var3.getPrevRotationYawHead();
      float j = var3.getRotationYawHead();
      GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
      MinecraftInstance.functions.enableStandardItemLighting();
      GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);
      float k = var2 / 40.0F;
      boolean bl = false;
      GL11.glRotatef(-((float)Math.atan(k)) * 20.0F, 1.0F, 0.0F, 0.0F);
      k = var1 / 40.0F;
      IEntityLivingBase iEntityLivingBase = var3;
      bl = false;
      float l = (float)Math.atan(k);
      iEntityLivingBase.setRenderYawOffset(l * 20.0F);
      k = var1 / 40.0F;
      iEntityLivingBase = var3;
      bl = false;
      l = (float)Math.atan(k);
      iEntityLivingBase.setRotationYaw(l * 40.0F);
      k = var2 / 40.0F;
      iEntityLivingBase = var3;
      bl = false;
      l = (float)Math.atan(k);
      iEntityLivingBase.setRotationPitch(-l * 20.0F);
      var3.setRotationYawHead(var3.getRotationYaw());
      var3.setPrevRotationYawHead(var3.getRotationYaw());
      GL11.glTranslatef(0.0F, 0.0F, 0.0F);
      IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
      iRenderManager.setPlayerViewY(180.0F);
      iRenderManager.setRenderShadow(false);
      iRenderManager.renderEntityWithPosYaw(var3, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      iRenderManager.setRenderShadow(true);
      var3.setRenderYawOffset(f);
      var3.setRotationYaw(g);
      var3.setRotationPitch(h);
      var3.setPrevRotationYawHead(i);
      var3.setRotationYawHead(j);
      GL11.glPopMatrix();
      MinecraftInstance.functions.disableStandardItemLighting();
      MinecraftInstance.classProvider.getGlStateManager().disableRescaleNormal();
      MinecraftInstance.functions.setActiveTextureLightMapTexUnit();
      MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
      MinecraftInstance.functions.setActiveTextureDefaultTexUnit();
      MinecraftInstance.classProvider.getGlStateManager().resetColor();
   }

   public Model(double var1, double var3) {
      super(var1, var3, 0.0F, null, 12, null);
   }

   public Model(double x, double y, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
      this((mask & 1) != 0 ? 40.0 : x, (mask & 2) != 0 ? 100.0 : y);
   }

   public Model() {
      this(0.0, 0.0, 3, null);
   }

   private static int iKcwwvCMPtI(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int CCBXAMCTGhIHyoOi(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
