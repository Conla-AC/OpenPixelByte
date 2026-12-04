package net.ccbluex.liquidbounce.features.module.modules.world;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.SafeWalk;
import net.ccbluex.liquidbounce.recovered.custom.Scaffold;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "ScaffoldHelper", description = "ScaffoldHelper", category = ModuleCategory.WORLD)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0019",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/world/ScaffoldHelper;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "AutoJumpMode",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "getAutoJumpMode",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "Rotation",
         "getRotation",
         "Telly",
         "getTelly",
         "message",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "getMessage",
         "()Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "modeValue",
         "getModeValue",
         "safewalkValue",
         "getSafewalkValue",
         "onDisable",
         "",
         "onEnable",
         "onUpdate",
         "event",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class ScaffoldHelper extends Module {
   @NotNull
   public final ListValue modeValue = new ListValue("Mode", new String[]{"scaffold"}, "scaffold");
   @NotNull
   public final ListValue AutoJumpMode = new ListValue("AutoJumpMode", new String[]{"packour", "ground", "off"}, "ground");
   @NotNull
   public final ListValue Telly = new ListValue("TellyMode", new String[]{"groundTelly", "normal", "off"}, "ground");
   @NotNull
   public final ListValue Rotation = new ListValue("KeepRotationMode", new String[]{"lock", "new", "off"}, "ground");
   @NotNull
   public final BoolValue safewalkValue = new BoolValue("SafeWalk", true);
   @NotNull
   public final BoolValue message = new BoolValue("message", true);

   @NotNull
   public final ListValue getModeValue() {
      return this.modeValue;
   }

   @NotNull
   public final ListValue getAutoJumpMode() {
      return this.AutoJumpMode;
   }

   @NotNull
   public final ListValue getTelly() {
      return this.Telly;
   }

   @NotNull
   public final ListValue getRotation() {
      return this.Rotation;
   }

   @NotNull
   public final BoolValue getSafewalkValue() {
      return this.safewalkValue;
   }

   @NotNull
   public final BoolValue getMessage() {
      return this.message;
   }

   @Override
   public void onEnable() {
      if ((Boolean)this.message.get()) {
         ClientUtils.displayChatMessage(
            "如果您的autojump模式为ground 请手动关闭scaffoldhelper里面的safewalk 和 搭路里面的safewalk 如果您的tellymode为noraml，搭路里面的samey将自动开启，如果为groundtelly，则samey自动关闭，如果为off，则手动设置开关 "
         );
      }
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(Scaffold.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.world.Scaffold");
      }

      Scaffold scaffold = (Scaffold)module;
      module = LiquidBounce.INSTANCE.getModuleManager().getModule(SafeWalk.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.movement.SafeWalk");
      }

      SafeWalk safeWalk = (SafeWalk)module;
      safeWalk.setState((Boolean)this.safewalkValue.get());
      String string = (String)this.Telly.get();
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "normal":
            {
               {}

               scaffold.sameYValue.set(true);
               {}
            }
            break;
         case "groundTelly":
            {
               scaffold.sameYValue.set(false);
               {}
            }
      }

      string = (String)this.AutoJumpMode.get();
      bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string2 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
      string = string2;
      switch (string) {
         case "ground":
            {
               IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP3 == null) {
                  Intrinsics.throwNpe();
               }

               if (iEntityPlayerSP3.getOnGround() && MovementUtils.isMoving()) {
                  IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP4 == null) {
                     Intrinsics.throwNpe();
                  }

                  if (iEntityPlayerSP4.getSprinting()) {
                     IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP5 == null) {
                        Intrinsics.throwNpe();
                     }

                     iEntityPlayerSP5.jump();
                     {}
                  }
               }
            }
            break;
         case "packour":
            {
               {}

               if (MovementUtils.isMoving()) {
                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  if (iEntityPlayerSP.getOnGround()) {
                     IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     if (!iEntityPlayerSP1.isSneaking()
                        && !MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()
                        && !MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntity iEntity = MinecraftInstance.mc.getThePlayer();
                        if (iEntity == null) {
                           Intrinsics.throwNpe();
                        }

                        iEntity = iEntity;
                        IEntityPlayerSP iEntityPlayerSP18 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP18 == null) {
                           Intrinsics.throwNpe();
                        }

                        if (iWorldClient.getCollidingBoundingBoxes(
                              iEntity, iEntityPlayerSP18.getEntityBoundingBox().offset(0.0, -0.5, 0.0).expand(-0.001, 0.0, -0.001)
                           )
                           .isEmpty()) {
                           IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                           if (iEntityPlayerSP2 == null) {
                              Intrinsics.throwNpe();
                           }

                           iEntityPlayerSP2.jump();
                           {}
                        }
                     }
                  }
               }
            }
      }

      string = (String)this.Rotation.get();
      bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string3 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
      string = string3;
      switch (string) {
         case "new":
            {
               {}

               Rotation rotation1;
               IEntityPlayerSP iEntityPlayerSP17 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP17 == null) {
                  Intrinsics.throwNpe();
               }

               rotation1 = new Rotation(iEntityPlayerSP17.getRotationYaw(), 23.0F);
               Rotation rotation = rotation1;
               IEntityPlayerSP iEntityPlayerSP15 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP15 == null) {
                  Intrinsics.throwNpe();
               }

               rotation.toPlayer(iEntityPlayerSP15);
               boolean bl1 = false;
               IEntityPlayerSP iEntityPlayerSP14 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP14 == null) {
                  Intrinsics.throwNpe();
               }

               float f = iEntityPlayerSP14.getRotationYaw();
               if (VmhhbzHKFAGGDVhCJFwf(f, -22.5) >= 0 && jabXAjnwrknUFpZ(f, 22.5) < 0) {
                  bl1 = false;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, 22.5) >= 0 && jabXAjnwrknUFpZ(f, 67.5) < 0) {
                  bl1 = true;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, 67.5) >= 0 && jabXAjnwrknUFpZ(f, 112.5) < 0) {
                  bl1 = false;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, 112.5) >= 0 && jabXAjnwrknUFpZ(f, 157.5) < 0) {
                  bl1 = true;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, 157.5) >= 0 || jabXAjnwrknUFpZ(f, -157.5) < 0) {
                  bl1 = false;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, -157.5) >= 0 && jabXAjnwrknUFpZ(f, -112.5) < 0) {
                  bl1 = true;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, -112.5) >= 0 && jabXAjnwrknUFpZ(f, -67.5) < 0) {
                  bl1 = false;
                  {}
               } else if (VmhhbzHKFAGGDVhCJFwf(f, -67.5) >= 0 && jabXAjnwrknUFpZ(f, -22.5) < 0) {
                  bl1 = true;
               }

               if (bl1) {
                  scaffold.rotationModeValue.set("Normal");
                  {}
               } else {
                  scaffold.rotationModeValue.set("StaticYaw");
                  {}
               }
            }
            break;
         case "lock":
            {
               {}

               IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP6 == null) {
                  Intrinsics.throwNpe();
               }

               if (VmhhbzHKFAGGDVhCJFwf(iEntityPlayerSP6.getMotionZ(), 0.1) > 0) {
                  IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP7 == null) {
                     Intrinsics.throwNpe();
                  }

                  iEntityPlayerSP7.setRotationYaw(0.0F);
               }

               IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP8 == null) {
                  Intrinsics.throwNpe();
               }

               if (jabXAjnwrknUFpZ(iEntityPlayerSP8.getMotionZ(), -0.1) < 0) {
                  IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP9 == null) {
                     Intrinsics.throwNpe();
                  }

                  iEntityPlayerSP9.setRotationYaw(180.0F);
               }

               IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP10 == null) {
                  Intrinsics.throwNpe();
               }

               if (VmhhbzHKFAGGDVhCJFwf(iEntityPlayerSP10.getMotionX(), 0.1) > 0) {
                  IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP11 == null) {
                     Intrinsics.throwNpe();
                  }

                  iEntityPlayerSP11.setRotationYaw(-90.0F);
               }

               IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP12 == null) {
                  Intrinsics.throwNpe();
               }

               if (jabXAjnwrknUFpZ(iEntityPlayerSP12.getMotionX(), -0.1) < 0) {
                  IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP13 == null) {
                     Intrinsics.throwNpe();
                  }

                  iEntityPlayerSP13.setRotationYaw(90.0F);
                  {}
               }
            }
      }

      string = (String)this.modeValue.get();
      bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string4 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
      string = string4;
      switch (string) {
         case "scaffold":
            {
               IEntityPlayerSP iEntityPlayerSP16 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP16 == null) {
                  Intrinsics.throwNpe();
               }

               boolean bl2;
               if (!iEntityPlayerSP16.getOnGround()) {
                  bl2 = true;
                  {}
               } else {
                  bl2 = false;
               }

               scaffold.setState(bl2);
               {}
            }
      }
   }

   @Override
   public void onDisable() {
      Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(Scaffold.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.world.Scaffold");
      }

      Scaffold scaffold = (Scaffold)module;
      module = LiquidBounce.INSTANCE.getModuleManager().getModule(SafeWalk.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.movement.SafeWalk");
      }

      SafeWalk safeWalk = (SafeWalk)module;
      scaffold.setState(false);
      safeWalk.setState(false);
   }

   private static int VmhhbzHKFAGGDVhCJFwf(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int jabXAjnwrknUFpZ(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }
}
