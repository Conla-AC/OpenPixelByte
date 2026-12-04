package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.GlowShader;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "ItemESP", description = "Allows you to see items through walls.", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/ItemESP;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "colorBlueValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "colorGreenValue",
         "colorRainbow",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "colorRedValue",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "shaderRadiusValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "getColor",
         "Ljava/awt/Color;",
         "onRender2D",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render2DEvent;",
         "onRender3D",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "LiquidBounce"
   }
)
public final class ItemESP extends Module {
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Box", "OtherBox", "ShaderOutline", "ShaderGlow"}, "Box");
   public final FloatValue shaderRadiusValue = new FloatValue("ShaderRadius", 2.0F, 0.5F, 5.0F);
   public final IntegerValue colorRedValue = new IntegerValue("R", 0, 0, 255);
   public final IntegerValue colorGreenValue = new IntegerValue("G", 255, 0, 255);
   public final IntegerValue colorBlueValue = new IntegerValue("B", 0, 0, 255);
   public final BoolValue colorRainbow = new BoolValue("Rainbow", true);

   public final Color getColor() {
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

   @EventTarget
   public final void onRender3D(@Nullable Render3DEvent var1) {
      Color color = this.getColor();
      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient == null) {
         Intrinsics.throwNpe();
      }

      for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
         if (!MinecraftInstance.classProvider.isEntityItem(iEntity) && !MinecraftInstance.classProvider.isEntityArrow(iEntity)) {
            {}
         } else {
            String string = (String)this.modeValue.get();
            boolean bl = false;
            if (string == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string1 = string.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
            string = string1;
            switch (string) {
               case "otherbox":
                  {
                     {}

                     RenderUtils.drawEntityBox(iEntity, color, false);
                     {}
                  }
                  break;
               case "box":
                  {
                     {}

                     RenderUtils.drawEntityBox(iEntity, color, true);
                     {}
                  }
            }
         }

         {}
      }
   }

   @EventTarget
   public final void onRender2D(@NotNull Render2DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      FramebufferShader framebufferShader1;
      if (StringsKt.equals((String)this.modeValue.get(), "shaderoutline", true)) {
         framebufferShader1 = OutlineShader.OUTLINE_SHADER;
         {}
      } else {
         if (StringsKt.equals((String)this.modeValue.get(), "shaderglow", true)) {
            framebufferShader1 = GlowShader.GLOW_SHADER;
            {}
         } else {
            framebufferShader1 = null;
         }

         framebufferShader1 = framebufferShader1;
      }

      if (framebufferShader1 != null) {
         if (-(94 ^ 68 ^ 173 ^ 179) <= 0) {
            FramebufferShader framebufferShader = framebufferShader1;
            float f = var1.getPartialTicks();
            framebufferShader.startDraw(f);

            try {
               IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
               if (iWorldClient == null) {
                  Intrinsics.throwNpe();
               }

               for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
                  if (!MinecraftInstance.classProvider.isEntityItem(iEntity) && !MinecraftInstance.classProvider.isEntityArrow(iEntity)) {
                     {}
                  } else {
                     MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity, var1.getPartialTicks(), true);
                  }

                  {}
               }
            } catch (Exception exception) {
               ClientUtils.getLogger().error("An error occurred while rendering all item entities for shader esp", exception);
            }

            framebufferShader.stopDraw(this.getColor(), ((Number)this.shaderRadiusValue.get()).floatValue(), 1.0F);
         }
      }
   }
}
