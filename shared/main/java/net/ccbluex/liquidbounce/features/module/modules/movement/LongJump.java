package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "LongJump", description = "Allows you to jump further.", category = ModuleCategory.MOVEMENT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0007J\u0012\u0010\u0018\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0019H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/LongJump;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "autoJumpValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "canBoost",
         "",
         "canMineplexBoost",
         "jumped",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "ncpBoostValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "teleported",
         "onJump",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/JumpEvent;",
         "onMove",
         "Lnet/ccbluex/liquidbounce/event/MoveEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class LongJump extends Module {
   public final ListValue modeValue = new ListValue(
      "Mode", new String[]{"NCP", "AACv1", "AACv2", "AACv3", "Mineplex", "Mineplex2", "Mineplex3", "Redesky"}, "NCP"
   );
   public final FloatValue ncpBoostValue = new FloatValue("NCPBoost", 4.25F, 1.0F, 10.0F);
   public final BoolValue autoJumpValue = new BoolValue("AutoJump", false);
   public boolean jumped;
   public boolean canBoost;
   public boolean teleported;
   public boolean canMineplexBoost;

   @EventTarget
   public final void onUpdate(@Nullable UpdateEvent var1) {
      if (LadderJump.jumped) {
         MovementUtils.strafe(MovementUtils.INSTANCE.getSpeed() * 1.08F);
      }

      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (-"  ".length() <= 0) {
            IEntityPlayerSP iEntityPlayerSP;
            iEntityPlayerSP = iEntityPlayerSP1;
            label154:
            if (this.jumped) {
               String string = (String)this.modeValue.get();
               if (iEntityPlayerSP.getOnGround() || iEntityPlayerSP.getCapabilities().isFlying()) {
                  this.jumped = false;
                  this.canMineplexBoost = false;
                  if (StringsKt.equals(string, "NCP", true)) {
                     iEntityPlayerSP.setMotionX(0.0);
                     iEntityPlayerSP.setMotionZ(0.0);
                  }

                  return;
               }

               LongJump longJump = this;
               boolean bl = false;
               boolean bl1 = false;
               LongJump longJump1 = longJump;
               int i = 0;
               String string1 = string;
               boolean bl2 = false;
               if (string1 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string2 = string1.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
               string1 = string2;
               switch (string1) {
                  case "mineplex":
                     {
                        {}

                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.01321);
                        iEntityPlayerSP.setJumpMovementFactor(0.08F);
                        MovementUtils.strafe$default(0.0F, 1, null);
                        {}
                     }
                     break label154;
                  case "ncp":
                     {
                        {}

                        float g = MovementUtils.INSTANCE.getSpeed();
                        float h;
                        if (longJump1.canBoost) {
                           h = ((Number)longJump1.ncpBoostValue.get()).floatValue();
                           {}
                        } else {
                           h = 1.0F;
                        }

                        MovementUtils.strafe(g * h);
                        longJump1.canBoost = false;
                        {}
                     }
                     break label154;
                  case "aacv1":
                     {
                        {}

                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.05999);
                        MovementUtils.strafe(MovementUtils.INSTANCE.getSpeed() * 1.08F);
                        {}
                     }
                     break label154;
                  case "aacv2":
                     

                     {}
                     break;
                  case "aacv3":
                     {
                        {}

                        if (woGqOxpIYjxXNlftLzf(iEntityPlayerSP.getFallDistance(), 0.5F) > 0 && !longJump1.teleported) {
                           double d = 3.0;
                           IEnumFacing iEnumFacing = iEntityPlayerSP.getHorizontalFacing();
                           double e = 0.0;
                           double f = 0.0;
                           if (iEnumFacing.isNorth()) {
                              f = -d;
                              {}
                           } else if (iEnumFacing.isEast()) {
                              e = d;
                              {}
                           } else if (iEnumFacing.isSouth()) {
                              f = d;
                              {}
                           } else if (iEnumFacing.isWest()) {
                              e = -d;
                              {}
                           }

                           iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX() + e, iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ() + f);
                           longJump1.teleported = true;
                           {}
                        }
                     }
                     break label154;
                  case "mineplex2":
                     {
                        {}

                        if (!longJump1.canMineplexBoost) {
                           {}
                        } else {
                           iEntityPlayerSP.setJumpMovementFactor(0.1F);
                           if (woGqOxpIYjxXNlftLzf(iEntityPlayerSP.getFallDistance(), 1.5F) > 0) {
                              iEntityPlayerSP.setJumpMovementFactor(0.0F);
                              iEntityPlayerSP.setMotionY(-10.0F);
                           }

                           MovementUtils.strafe$default(0.0F, 1, null);
                           {}
                        }
                     }
                     break label154;
                  case "mineplex3":
                     

                     {}
                     break;
                  case "redesky":
                     {
                        {}

                        iEntityPlayerSP.setJumpMovementFactor(0.15F);
                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.05F);
                     }
                  default:
                     break label154;
               }

               iEntityPlayerSP.setJumpMovementFactor(0.09F);
               iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.01321);
               iEntityPlayerSP.setJumpMovementFactor(0.08F);
               MovementUtils.strafe$default(0.0F, 1, null);
               {}
            }

            if ((Boolean)this.autoJumpValue.get() && iEntityPlayerSP.getOnGround() && MovementUtils.isMoving()) {
               this.jumped = true;
               iEntityPlayerSP.jump();
            }
         }
      }
   }

   @EventTarget
   public final void onMove(@NotNull MoveEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (-"  ".length() < 0) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            String string = (String)this.modeValue.get();
            if (StringsKt.equals(string, "mineplex3", true)) {
               if (cSsVPfWBllhsfSHvjETj(iEntityPlayerSP.getFallDistance(), 0.0F) != 0) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.037);
                  {}
               }
            } else if (StringsKt.equals(string, "ncp", true) && !MovementUtils.isMoving() && this.jumped) {
               iEntityPlayerSP.setMotionX(0.0);
               iEntityPlayerSP.setMotionZ(0.0);
               var1.zeroXZ();
            }
         }
      }
   }

   @EventTarget(ignoreCondition = true)
   public final void onJump(@NotNull JumpEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      this.jumped = true;
      this.canBoost = true;
      this.teleported = false;
      if (this.getState()) {
         String string = (String)this.modeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         string = string1;
         switch (string) {
            case "mineplex":
               {
                  var1.setMotion(var1.getMotion() * 4.08F);
                  {}
               }
               break;
            case "mineplex2":
               {
                  {}

                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  if (iEntityPlayerSP.isCollidedHorizontally()) {
                     var1.setMotion(2.31F);
                     this.canMineplexBoost = true;
                     IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     iEntityPlayerSP1.setOnGround(false);
                     {}
                  }
               }
         }
      }
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }

   private static int woGqOxpIYjxXNlftLzf(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int cSsVPfWBllhsfSHvjETj(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
