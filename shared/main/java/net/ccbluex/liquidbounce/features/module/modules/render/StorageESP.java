package net.ccbluex.liquidbounce.features.module.modules.render;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestAura;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.GlowShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name = "StorageESP", description = "Allows you to see chests, dispensers, etc. through walls.", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/StorageESP;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "chestValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "dispenserValue",
         "enderChestValue",
         "furnaceValue",
         "hopperValue",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "shulkerBoxValue",
         "getColor",
         "Ljava/awt/Color;",
         "tileEntity",
         "Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;",
         "onRender2D",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render2DEvent;",
         "onRender3D",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "LiquidBounce"
   }
)
public final class StorageESP extends Module {
   public final ListValue modeValue = new ListValue(
      "Mode", new String[]{"Box", "OtherBox", "Outline", "ShaderOutline", "ShaderGlow", "2D", "WireFrame"}, "Outline"
   );
   public final BoolValue chestValue = new BoolValue("Chest", true);
   public final BoolValue enderChestValue = new BoolValue("EnderChest", true);
   public final BoolValue furnaceValue = new BoolValue("Furnace", true);
   public final BoolValue dispenserValue = new BoolValue("Dispenser", true);
   public final BoolValue hopperValue = new BoolValue("Hopper", true);
   public final BoolValue shulkerBoxValue = new BoolValue("ShulkerBox", true);

   public final Color getColor(ITileEntity var1) {
      Color color;
      if ((Boolean)this.chestValue.get()
         && MinecraftInstance.classProvider.isTileEntityChest(var1)
         && !ChestAura.INSTANCE.getClickedBlocks().contains(var1.getPos())) {
         color = new Color(0, 66, 255);
         {}
      } else if ((Boolean)this.enderChestValue.get()
         && MinecraftInstance.classProvider.isTileEntityEnderChest(var1)
         && !ChestAura.INSTANCE.getClickedBlocks().contains(var1.getPos())) {
         color = Color.MAGENTA;
         {}
      } else if ((Boolean)this.furnaceValue.get() && MinecraftInstance.classProvider.isTileEntityFurnace(var1)) {
         color = Color.BLACK;
         {}
      } else if ((Boolean)this.dispenserValue.get() && MinecraftInstance.classProvider.isTileEntityDispenser(var1)) {
         color = Color.BLACK;
         {}
      } else if ((Boolean)this.hopperValue.get() && MinecraftInstance.classProvider.isTileEntityHopper(var1)) {
         color = Color.GRAY;
         {}
      } else if ((Boolean)this.shulkerBoxValue.get() && MinecraftInstance.classProvider.isTileEntityShulkerBox(var1)) {
         color = new Color(110, 77, 110).brighter();
         {}
      } else {
         color = null;
      }

      return color;
   }

   @EventTarget
   public final void onRender3D(@NotNull Render3DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");

      try {
         String string = (String)this.modeValue.get();
         if (StringsKt.equals(string, "outline", true)) {
            ClientUtils.disableFastRender();
            OutlineUtils.checkSetupFBO();
         }

         float f = MinecraftInstance.mc.getGameSettings().getGammaSetting();
         MinecraftInstance.mc.getGameSettings().setGammaSetting(100000.0F);
         IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         for (ITileEntity iTileEntity : iWorldClient.getLoadedTileEntityList()) {
            Color color1 = this.getColor(iTileEntity);
            if (color1 != null) {
               {}

               Color color = color1;
               if (!MinecraftInstance.classProvider.isTileEntityChest(iTileEntity) && !MinecraftInstance.classProvider.isTileEntityEnderChest(iTileEntity)) {
                  WBlockPos wBlockPos2 = iTileEntity.getPos();
                  boolean bl3;
                  if (!StringsKt.equals(string, "otherbox", true)) {
                     bl3 = true;
                     {}
                  } else {
                     bl3 = false;
                  }

                  RenderUtils.drawBlockBox(wBlockPos2, color, bl3);
                  {}
               } else {
                  label197: {
                     String string1 = string;
                     boolean bl = false;
                     if (string1 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                     }

                     String string3 = string1.toLowerCase();
                     Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                     string1 = string3;
                     switch (string1) {
                        case "otherbox":
                           

                           {}
                           break;
                        case "outline":
                           {
                              {}

                              RenderUtils.glColor(color);
                              OutlineUtils.renderOne(3.0F);
                              MinecraftInstance.functions.renderTileEntity(iTileEntity, var1.getPartialTicks(), -1);
                              OutlineUtils.renderTwo();
                              MinecraftInstance.functions.renderTileEntity(iTileEntity, var1.getPartialTicks(), -1);
                              OutlineUtils.renderThree();
                              MinecraftInstance.functions.renderTileEntity(iTileEntity, var1.getPartialTicks(), -1);
                              OutlineUtils.renderFour(color);
                              MinecraftInstance.functions.renderTileEntity(iTileEntity, var1.getPartialTicks(), -1);
                              OutlineUtils.renderFive();
                              OutlineUtils.setColor(Color.WHITE);
                              {}
                           }
                           break label197;
                        case "wireframe":
                           {
                              {}

                              GL11.glPushMatrix();
                              GL11.glPushAttrib(1048575);
                              GL11.glPolygonMode(1032, 6913);
                              GL11.glDisable(3553);
                              GL11.glDisable(2896);
                              GL11.glDisable(2929);
                              GL11.glEnable(2848);
                              GL11.glEnable(3042);
                              GL11.glBlendFunc(770, 771);
                              RenderUtils.glColor(color);
                              GL11.glLineWidth(1.5F);
                              MinecraftInstance.functions.renderTileEntity(iTileEntity, var1.getPartialTicks(), -1);
                              GL11.glPopAttrib();
                              GL11.glPopMatrix();
                              {}
                           }
                           break label197;
                        case "2d":
                           {
                              {}

                              WBlockPos wBlockPos = iTileEntity.getPos();
                              int j = color.getRGB();
                              Color color4 = Color.BLACK;
                              Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
                              RenderUtils.draw2D(wBlockPos, j, color4.getRGB());
                              {}
                           }
                           break label197;
                        case "box":
                           
                           break;
                        default:
                           break label197;
                     }

                     WBlockPos wBlockPos1 = iTileEntity.getPos();
                     boolean bl2;
                     if (!StringsKt.equals(string, "otherbox", true)) {
                        bl2 = true;
                        {}
                     } else {
                        bl2 = false;
                     }

                     RenderUtils.drawBlockBox(wBlockPos1, color, bl2);
                     {}
                  }
               }
            } else {}

            {}
         }

         iWorldClient = MinecraftInstance.mc.getTheWorld();
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
            label156:
            if (MinecraftInstance.classProvider.isEntityMinecartChest(iEntity)) {
               String string2 = string;
               boolean bl1 = false;
               if (string2 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string4 = string2.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
               string2 = string4;
               switch (string2) {
                  case "otherbox":
                     

                     {}
                     break;
                  case "outline":
                     {
                        {}

                        bl1 = MinecraftInstance.mc.getGameSettings().getEntityShadows();
                        MinecraftInstance.mc.getGameSettings().setEntityShadows(false);
                        RenderUtils.glColor(new Color(0, 66, 255));
                        OutlineUtils.renderOne(3.0F);
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                        OutlineUtils.renderTwo();
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                        OutlineUtils.renderThree();
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                        OutlineUtils.renderFour(new Color(0, 66, 255));
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                        OutlineUtils.renderFive();
                        OutlineUtils.setColor(Color.WHITE);
                        MinecraftInstance.mc.getGameSettings().setEntityShadows(bl1);
                        {}
                     }
                     break label156;
                  case "wireframe":
                     {
                        {}

                        bl1 = MinecraftInstance.mc.getGameSettings().getEntityShadows();
                        MinecraftInstance.mc.getGameSettings().setEntityShadows(false);
                        GL11.glPushMatrix();
                        GL11.glPushAttrib(1048575);
                        GL11.glPolygonMode(1032, 6913);
                        GL11.glDisable(3553);
                        GL11.glDisable(2896);
                        GL11.glDisable(2929);
                        GL11.glEnable(2848);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        RenderUtils.glColor(new Color(0, 66, 255));
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                        RenderUtils.glColor(new Color(0, 66, 255));
                        GL11.glLineWidth(1.5F);
                        MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
                        GL11.glPopAttrib();
                        GL11.glPopMatrix();
                        MinecraftInstance.mc.getGameSettings().setEntityShadows(bl1);
                        {}
                     }
                     break label156;
                  case "2d":
                     {
                        {}

                        WBlockPos wBlockPos3 = iEntity.getPosition();
                        int i = new Color(0, 66, 255).getRGB();
                        Color color3 = Color.BLACK;
                        Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
                        RenderUtils.draw2D(wBlockPos3, i, color3.getRGB());
                        {}
                     }
                     break label156;
                  case "box":
                     
                     break;
                  default:
                     break label156;
               }

               Color color2 = new Color(0, 66, 255);
               boolean bl4;
               if (!StringsKt.equals(string, "otherbox", true)) {
                  bl4 = true;
                  {}
               } else {
                  bl4 = false;
               }

               RenderUtils.drawEntityBox(iEntity, color2, bl4);
               {}
            }

            {}
         }

         RenderUtils.glColor(new Color(255, 255, 255, 255));
         MinecraftInstance.mc.getGameSettings().setGammaSetting(f);
      } catch (Exception exception) {
         return;
      }

      if (-(42 ^ 2 ^ 102 ^ 75) < 0) {
         ;
      }
   }

   @EventTarget
   public final void onRender2D(@NotNull Render2DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      String string = (String)this.modeValue.get();
      FramebufferShader framebufferShader1;
      if (StringsKt.equals(string, "shaderoutline", true)) {
         framebufferShader1 = OutlineShader.OUTLINE_SHADER;
         {}
      } else {
         if (StringsKt.equals(string, "shaderglow", true)) {
            framebufferShader1 = GlowShader.GLOW_SHADER;
            {}
         } else {
            framebufferShader1 = null;
         }

         framebufferShader1 = framebufferShader1;
      }

      if (framebufferShader1 != null) {
         if ("   ".length() >= 0) {
            FramebufferShader framebufferShader = framebufferShader1;
            float f = var1.getPartialTicks();
            IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
            framebufferShader.startDraw(var1.getPartialTicks());

            try {
               HashMap hashMap = new HashMap();
               IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
               if (iWorldClient == null) {
                  Intrinsics.throwNpe();
               }

               for (ITileEntity iTileEntity : iWorldClient.getLoadedTileEntityList()) {
                  Color color2 = this.getColor(iTileEntity);
                  if (color2 != null) {
                     {}

                     Color color = color2;
                     if (!hashMap.containsKey(color)) {
                        hashMap.put(color, new ArrayList());
                     }

                     Object object = hashMap.get(color);
                     if (object == null) {
                        Intrinsics.throwNpe();
                     }

                     ((ArrayList)object).add(iTileEntity);
                  } else {}

                  {}
               }

               Map map = hashMap;
               boolean bl = false;

               for (Entry entry1 : ((java.util.Map<?, ?>)map).entrySet()) {
                  Entry entry = entry1;
                  boolean bl1 = false;
                  Color color1 = (Color)entry.getKey();
                  entry = entry1;
                  bl1 = false;
                  ArrayList arrayList = (ArrayList)entry.getValue();
                  framebufferShader.startDraw(f);

                  for (ITileEntity iTileEntity1 : (ArrayList<ITileEntity>)arrayList) {
                     IRenderManager iRenderManager1 = MinecraftInstance.mc.getRenderManager();
                     Intrinsics.checkExpressionValueIsNotNull(iTileEntity1, "entity");
                     iRenderManager1.renderEntityAt(
                        iTileEntity1,
                        iTileEntity1.getPos().getX() - iRenderManager.getRenderPosX(),
                        iTileEntity1.getPos().getY() - iRenderManager.getRenderPosY(),
                        iTileEntity1.getPos().getZ() - iRenderManager.getRenderPosZ(),
                        f
                     );
                     {}
                  }

                  float h;
                  if (StringsKt.equals(string, "shaderglow", true)) {
                     h = 2.5F;
                     {}
                  } else {
                     h = 1.5F;
                  }

                  framebufferShader.stopDraw(color1, h, 1.0F);
                  {}
               }
            } catch (Exception exception) {
               ClientUtils.getLogger().error("An error occurred while rendering all storages for shader esp", exception);
            }

            Color color3 = new Color(0, 66, 255);
            float g;
            if (StringsKt.equals(string, "shaderglow", true)) {
               g = 2.5F;
               {}
            } else {
               g = 1.5F;
            }

            framebufferShader.stopDraw(color3, g, 1.0F);
         }
      }
   }
}
