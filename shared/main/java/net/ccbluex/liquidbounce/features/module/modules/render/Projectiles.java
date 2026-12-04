package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;

@ModuleInfo(name = "Projectiles", description = "Allows you to see where arrows will land.", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/Projectiles;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "colorBlueValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "colorGreenValue",
         "colorMode",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "colorRedValue",
         "interpolateHSB",
         "Ljava/awt/Color;",
         "startColor",
         "endColor",
         "process",
         "",
         "onRender3D",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "LiquidBounce"
   }
)
public final class Projectiles extends Module {
   public final ListValue colorMode = new ListValue("Color", new String[]{"Custom", "BowPower", "Rainbow"}, "Custom");
   public final IntegerValue colorRedValue = new IntegerValue("R", 0, 0, 255);
   public final IntegerValue colorGreenValue = new IntegerValue("G", 160, 0, 255);
   public final IntegerValue colorBlueValue = new IntegerValue("B", 255, 0, 255);

   @EventTarget
   public final void onRender3D(@NotNull Render3DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if ("   ".length() != (196 ^ 192)) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient1 != null) {
               if (((24 + 76 - 68 + 109 ^ 7 + 140 - 142 + 186) & (15 ^ 114 ^ 75 ^ 4 ^ -" ".length())) >= 0) {
                  IWorldClient iWorldClient = iWorldClient1;
                  IItemStack iItemStack1 = iEntityPlayerSP.getHeldItem();
                  if (iItemStack1 != null) {
                     if (((64 ^ 106) & ~(105 ^ 67) ^ 11 ^ 15) > -" ".length()) {
                        IItemStack iItemStack = iItemStack1;
                        IItem iItem = iItemStack.getItem();
                        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
                        boolean bl = false;
                        float f = 1.5F;
                        float g = 0.99F;
                        float h = 0.0F;
                        float i = 0.0F;
                        if (MinecraftInstance.classProvider.isItemBow(iItem)) {
                           if (!iEntityPlayerSP.isUsingItem()) {
                              return;
                           }

                           bl = true;
                           h = 0.05F;
                           i = 0.3F;
                           float j = iEntityPlayerSP.getItemInUseDuration() / 20.0F;
                           j = (j * j + j * 2.0F) / 3.0F;
                           if (PjrFrZJpwllMhDZU(j, 0.1F) < 0) {
                              return;
                           }

                           if (wrjntBghFqOmdltYGffC(j, 1.0F) > 0) {
                              j = 1.0F;
                           }

                           f = j * 3.0F;
                           {}
                        } else if (MinecraftInstance.classProvider.isItemFishingRod(iItem)) {
                           h = 0.04F;
                           i = 0.25F;
                           g = 0.92F;
                           {}
                        } else if (MinecraftInstance.classProvider.isItemPotion(iItem) && iItemStack.isSplash()) {
                           h = 0.05F;
                           i = 0.25F;
                           f = 0.5F;
                           {}
                        } else {
                           if (!MinecraftInstance.classProvider.isItemSnowball(iItem)
                              && !MinecraftInstance.classProvider.isItemEnderPearl(iItem)
                              && !MinecraftInstance.classProvider.isItemEgg(iItem)) {
                              return;
                           }

                           h = 0.03F;
                           i = 0.25F;
                        }

                        float bu;
                        if (RotationUtils.targetRotation != null) {
                           bu = RotationUtils.targetRotation.getYaw();
                           {}
                        } else {
                           bu = iEntityPlayerSP.getRotationYaw();
                        }

                        float ba = bu;
                        float bv;
                        if (RotationUtils.targetRotation != null) {
                           bv = RotationUtils.targetRotation.getPitch();
                           {}
                        } else {
                           bv = iEntityPlayerSP.getRotationPitch();
                        }

                        float k = bv;
                        float l = ba / 180.0F * (float)Math.PI;
                        float m = k / 180.0F * (float)Math.PI;
                        double x = iRenderManager.getRenderPosX();
                        boolean bl1 = false;
                        float z = (float)Math.cos(l);
                        double d = x - z * 0.16F;
                        double bb = iRenderManager.getRenderPosY() + iEntityPlayerSP.getEyeHeight() - 0.1F;
                        x = iRenderManager.getRenderPosZ();
                        boolean bl2 = false;
                        z = (float)Math.sin(l);
                        double e = x - z * 0.16F;
                        boolean bl3 = false;
                        float bs = -((float)Math.sin(l));
                        bl3 = false;
                        float y = (float)Math.cos(m);
                        double bw = bs * y;
                        double bz;
                        if (bl) {
                           bz = 1.0;
                           {}
                        } else {
                           bz = 0.4;
                        }

                        double bc = bw * bz;
                        byte b;
                        if (MinecraftInstance.classProvider.isItemPotion(iItem) && iItemStack.isSplash()) {
                           b = -20;
                           {}
                        } else {
                           b = 0;
                        }

                        float n = (k + b) / 180.0F * (float) Math.PI;
                        boolean bl4 = false;
                        double bx = -((float)Math.sin(n));
                        if (bl) {
                           bz = 1.0;
                           {}
                        } else {
                           bz = 0.4;
                        }

                        double bf = bx * bz;
                        boolean bl5 = false;
                        float bt = (float)Math.cos(l);
                        bl5 = false;
                        y = (float)Math.cos(m);
                        double by = bt * y;
                        if (bl) {
                           bz = 1.0;
                           {}
                        } else {
                           bz = 0.4;
                        }

                        double bj = by * bz;
                        double o = bc * bc + bf * bf + bj * bj;
                        boolean bl7 = false;
                        double bn = Math.sqrt(o);
                        double bd = bc / bn;
                        double bg = bf / bn;
                        double bk = bj / bn;
                        double be = bd * f;
                        double bh = bg * f;
                        double bm = bk * f;
                        IMovingObjectPosition iMovingObjectPosition = (IMovingObjectPosition)null;
                        boolean bl6 = false;
                        bl7 = false;
                        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
                        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
                        GL11.glDepthMask(false);
                        RenderUtils.enableGlCap(3042, 2848);
                        RenderUtils.disableGlCap(2929, 3008, 3553);
                        GL11.glBlendFunc(770, 771);
                        GL11.glHint(3154, 4354);
                        String string = (String)this.colorMode.get();
                        boolean bl8 = false;
                        if (string == null) {
                           throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String string1 = string.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
                        string = string1;
                        switch (string) {
                           case "bowpower":
                              {
                                 {}

                                 Color color = Color.RED;
                                 Intrinsics.checkExpressionValueIsNotNull(Color.RED, "Color.RED");
                                 Color color1 = Color.GREEN;
                                 Intrinsics.checkExpressionValueIsNotNull(Color.GREEN, "Color.GREEN");
                                 RenderUtils.glColor(this.interpolateHSB(color, color1, f / 30 * 10));
                                 {}
                              }
                              break;
                           case "custom":
                              {
                                 {}

                                 RenderUtils.glColor(
                                    new Color(
                                       ((Number)this.colorRedValue.get()).intValue(),
                                       ((Number)this.colorGreenValue.get()).intValue(),
                                       ((Number)this.colorBlueValue.get()).intValue(),
                                       255
                                    )
                                 );
                                 {}
                              }
                              break;
                           case "rainbow":
                              {
                                 {}

                                 RenderUtils.glColor(ColorUtils.rainbow());
                                 {}
                              }
                        }

                        GL11.glLineWidth(2.0F);
                        iWorldRenderer.begin(3, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));

                        while (!bl6 && JFNSMpCMckVtrIDnWmwK(bb, 0.0) > 0) {
                           WVec3 wVec3 = new WVec3(d, bb, e);
                           WVec3 wVec32 = new WVec3(d + be, bb + bh, e + bm);
                           iMovingObjectPosition = iWorldClient.rayTraceBlocks(wVec3, wVec32, false, true, false);
                           WVec3 wVec31 = new WVec3(d, bb, e);
                           WVec3 wVec33 = new WVec3(d + be, bb + bh, e + bm);
                           if (iMovingObjectPosition != null) {
                              bl6 = true;
                              wVec33 = new WVec3(
                                 iMovingObjectPosition.getHitVec().getXCoord(),
                                 iMovingObjectPosition.getHitVec().getYCoord(),
                                 iMovingObjectPosition.getHitVec().getZCoord()
                              );
                           }

                           IAxisAlignedBB iAxisAlignedBB = MinecraftInstance.classProvider
                              .createAxisAlignedBB(d - i, bb - i, e - i, d + i, bb + i, e + i)
                              .addCoord(be, bh, bm)
                              .expand(1.0, 1.0, 1.0);
                           double q = (iAxisAlignedBB.getMinX() - 2.0) / 16.0;
                           int s = 0;
                           int p = (int)Math.floor(q);
                           double r = (iAxisAlignedBB.getMaxX() + 2.0) / 16.0;
                           boolean bl9 = false;
                           int bo = (int)Math.floor(r);
                           double bq = (iAxisAlignedBB.getMinZ() - 2.0) / 16.0;
                           int t = 0;
                           int bp = (int)Math.floor(bq);
                           double br = (iAxisAlignedBB.getMaxZ() + 2.0) / 16.0;
                           int u = 0;
                           s = (int)Math.floor(br);
                           t = 0;
                           List list = new ArrayList();
                           t = p;
                           u = bo;
                           if (t <= u) {
                              while (true) {
                                 int v = bp;
                                 int w = s;
                                 if (v <= w) {
                                    while (true) {
                                       iWorldClient.getChunkFromChunkCoords(t, v).getEntitiesWithinAABBForEntity(iEntityPlayerSP, iAxisAlignedBB, list, null);
                                       if (v == w) {
                                          break;
                                       }

                                       v++;
                                       {}
                                    }
                                 }

                                 if (t == u) {
                                    break;
                                 }

                                 t++;
                                 {}
                              }
                           }

                           for (IEntity iEntity : (List<IEntity>)list) {
                              if (iEntity.canBeCollidedWith() && Intrinsics.areEqual(iEntity, iEntityPlayerSP) ^ true) {
                                 IAxisAlignedBB iAxisAlignedBB1 = iEntity.getEntityBoundingBox().expand(i, i, i);
                                 IMovingObjectPosition iMovingObjectPosition2 = iAxisAlignedBB1.calculateIntercept(wVec31, wVec33);
                                 if (iMovingObjectPosition2 != null) {
                                    {}

                                    IMovingObjectPosition iMovingObjectPosition1 = iMovingObjectPosition2;
                                    bl7 = true;
                                    bl6 = true;
                                    iMovingObjectPosition = iMovingObjectPosition1;
                                 } else {}
                              }

                              {}
                           }

                           d += be;
                           bb += bh;
                           e += bm;
                           IIBlockState iIBlockState = iWorldClient.getBlockState(new WBlockPos(d, bb, e));
                           double bi;
                           if (Intrinsics.areEqual(
                              iIBlockState.getBlock().getMaterial(iIBlockState), MinecraftInstance.classProvider.getMaterialEnum(MaterialType.WATER)
                           )) {
                              be *= 0.6;
                              bi = bh * 0.6;
                              bm *= 0.6;
                              {}
                           } else {
                              be *= g;
                              bi = bh * g;
                              bm *= g;
                           }

                           bh = bi - h;
                           iWorldRenderer.pos(d - iRenderManager.getRenderPosX(), bb - iRenderManager.getRenderPosY(), e - iRenderManager.getRenderPosZ())
                              .endVertex();
                           {}
                        }

                        iTessellator.draw();
                        GL11.glPushMatrix();
                        GL11.glTranslated(d - iRenderManager.getRenderPosX(), bb - iRenderManager.getRenderPosY(), e - iRenderManager.getRenderPosZ());
                        if (iMovingObjectPosition != null) {
                           IEnumFacing iEnumFacing = iMovingObjectPosition.getSideHit();
                           if (iEnumFacing == null) {
                              Intrinsics.throwNpe();
                           }

                           switch (iEnumFacing.getAxisOrdinal()) {
                              case 0:
                                 GL11.glRotatef(90.0F, 0.0F, 0.0F, 1.0F);
                                 {}
                              case 1:
                              default:
                                 break;
                              case 2:
                                 GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
                                 {}
                           }

                           if (bl7) {
                              RenderUtils.glColor(new Color(255, 0, 0, 150));
                           }
                        }

                        GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                        Cylinder cylinder = new Cylinder();
                        cylinder.setDrawStyle(100011);
                        cylinder.draw(0.2F, 0.0F, 0.0F, 60, 1);
                        GL11.glPopMatrix();
                        GL11.glDepthMask(true);
                        RenderUtils.resetCaps();
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                     }
                  }
               }
            }
         }
      }
   }

   @Nullable
   public final Color interpolateHSB(@NotNull Color var1, @NotNull Color var2, float var3) {
      Intrinsics.checkParameterIsNotNull(var1, "startColor");
      Intrinsics.checkParameterIsNotNull(var2, "endColor");
      float[] f = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      float[] g = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
      float h = (f[2] + g[2]) / 2;
      float i = (f[1] + g[1]) / 2;
      float m;
      if (htVzdMgydeqTmCXycz(f[0], g[0]) > 0) {
         m = f[0];
         {}
      } else {
         m = g[0];
      }

      float j = m;
      if (htVzdMgydeqTmCXycz(f[0], g[0]) > 0) {
         m = g[0];
         {}
      } else {
         m = f[0];
      }

      float k = m;
      float l = (j - k) * var3 + k;
      return Color.getHSBColor(l, i, h);
   }

   private static int wrjntBghFqOmdltYGffC(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int PjrFrZJpwllMhDZU(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int JFNSMpCMckVtrIDnWmwK(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int htVzdMgydeqTmCXycz(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }
}
