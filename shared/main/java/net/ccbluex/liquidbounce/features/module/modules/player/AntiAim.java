package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "AntiAim", description = "狂笑的蛇将写散文", category = ModuleCategory.PLAYER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/player/AntiAim;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "pitch",
         "",
         "pitchMode",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "rotateValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "yaw",
         "yawMode",
         "onUpdate",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class AntiAim extends Module {
   public final ListValue yawMode = new ListValue("YawMove", new String[]{"Jitter", "Spin", "Back", "BackJitter"}, "Spin");
   public final ListValue pitchMode = new ListValue("PitchMode", new String[]{"Down", "Up", "Jitter", "AnotherJitter"}, "Down");
   public final BoolValue rotateValue = new BoolValue("SilentRotate", true);
   public float yaw;
   public float pitch;

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      String string = (String)this.yawMode.get();
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "backjitter":
            {
               {}

               IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP3 == null) {
                  Intrinsics.throwNpe();
               }

               this.yaw = iEntityPlayerSP3.getRotationYaw() + 180.0F + (float)RandomUtils.INSTANCE.nextDouble(-3.0, 3.0);
               {}
            }
            break;
         case "jitter":
            {
               {}

               IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               float f = iEntityPlayerSP2.getRotationYaw();
               IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP5 == null) {
                  Intrinsics.throwNpe();
               }

               float g;
               if (iEntityPlayerSP5.getTicksExisted() % 2 == 0) {
                  g = 90.0F;
                  {}
               } else {
                  g = -90.0F;
               }

               this.yaw = f + g;
               {}
            }
            break;
         case "back":
            {
               {}

               IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP4 == null) {
                  Intrinsics.throwNpe();
               }

               this.yaw = iEntityPlayerSP4.getRotationYaw() + 180.0F;
               {}
            }
            break;
         case "spin":
            {
               {}

               this.yaw += 20.0F;
               if (EBvEegPwjRD(this.yaw, 180.0F) > 0) {
                  this.yaw = -180.0F;
                  {}
               } else {
                  if (YSMBrqLirDYevmhr(this.yaw, -180.0F) < 0) {
                     this.yaw = 180.0F;
                  }

                  {}
               }
            }
      }

      string = (String)this.pitchMode.get();
      bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "jitter":
            {
               {}

               this.pitch += 30.0F;
               if (EBvEegPwjRD(this.pitch, 90.0F) > 0) {
                  this.pitch = -90.0F;
                  {}
               } else {
                  if (YSMBrqLirDYevmhr(this.pitch, -90.0F) < 0) {
                     this.pitch = 90.0F;
                  }

                  {}
               }
            }
            break;
         case "up":
            {
               {}

               this.pitch = -90.0F;
               {}
            }
            break;
         case "down":
            {
               {}

               this.pitch = 90.0F;
               {}
            }
            break;
         case "anotherjitter":
            {
               {}

               this.pitch = 60.0F + (float)RandomUtils.INSTANCE.nextDouble(-3.0, 3.0);
               {}
            }
      }

      if ((Boolean)this.rotateValue.get()) {
         RotationUtils.setTargetRotation(new Rotation(this.yaw, this.pitch));
         {}
      } else {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         iEntityPlayerSP.setRotationYaw(this.yaw);
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         iEntityPlayerSP1.setRotationPitch(this.pitch);
      }
   }

   private static int EBvEegPwjRD(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int YSMBrqLirDYevmhr(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
