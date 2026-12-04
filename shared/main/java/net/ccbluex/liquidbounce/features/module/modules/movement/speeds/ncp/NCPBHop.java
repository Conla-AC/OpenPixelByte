package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.ncp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovementInput;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/ncp/NCPBHop;",
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;",
         "()V",
         "baseMoveSpeed",
         "",
         "getBaseMoveSpeed",
         "()D",
         "lastDist",
         "level",
         "",
         "moveSpeed",
         "timerDelay",
         "onDisable",
         "",
         "onEnable",
         "onMotion",
         "onMove",
         "event",
         "Lnet/ccbluex/liquidbounce/event/MoveEvent;",
         "onUpdate",
         "round",
         "value",
         "LiquidBounce"
   }
)
public final class NCPBHop extends SpeedMode {
   public int level = 1;
   public double moveSpeed = 0.2873;
   public double lastDist;
   public int timerDelay;

   @Override
   public void onEnable() {
      MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient == null) {
         Intrinsics.throwNpe();
      }

      IEntity iEntity = MinecraftInstance.mc.getThePlayer();
      if (iEntity == null) {
         Intrinsics.throwNpe();
      }

      iEntity = iEntity;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP1.getEntityBoundingBox();
      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      int b;
      label28: {
         if (iWorldClient.getCollidingBoundingBoxes(iEntity, iAxisAlignedBB.offset(0.0, iEntityPlayerSP2.getMotionY(), 0.0)).size() <= 0) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (!iEntityPlayerSP.isCollidedVertically()) {
               b = 4;
               break label28;
            }
         }

         b = 1;
         {}
      }

      this.level = b;
   }

   @Override
   public void onDisable() {
      MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
      this.moveSpeed = this.getBaseMoveSpeed();
      this.level = 0;
   }

   @Override
   public void onMotion() {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double f = iEntityPlayerSP.getPosX();
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double d = f - iEntityPlayerSP1.getPrevPosX();
      iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double g = iEntityPlayerSP.getPosZ();
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double e = g - iEntityPlayerSP1.getPrevPosZ();
      this.lastDist = Math.sqrt(d * d + e * e);
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onMove(@NotNull MoveEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      this.timerDelay++;
      this.timerDelay %= 5;
      if (this.timerDelay != 0) {
         MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
         {}
      } else {
         if (MovementUtils.isMoving()) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(32767.0F);
         }

         if (MovementUtils.isMoving()) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.3F);
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
               Intrinsics.throwNpe();
            }

            iEntityPlayerSP2.setMotionX(iEntityPlayerSP2.getMotionX() * 1.02F);
            iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
               Intrinsics.throwNpe();
            }

            iEntityPlayerSP2.setMotionZ(iEntityPlayerSP2.getMotionZ() * 1.02F);
         }
      }

      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      if (iEntityPlayerSP1.getOnGround() && MovementUtils.isMoving()) {
         this.level = 2;
      }

      IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP3 == null) {
         Intrinsics.throwNpe();
      }

      double n = iEntityPlayerSP3.getPosY();
      IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP4 == null) {
         Intrinsics.throwNpe();
      }

      if (hxWkbRRAZOjfHBxZc(this.round(n - (int)iEntityPlayerSP4.getPosY()), this.round(0.138)) == 0) {
         iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
         iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() - 0.08);
         var1.setY(var1.getY() - 0.09316090325960147);
         iEntityPlayerSP.setPosY(iEntityPlayerSP.getPosY() - 0.09316090325960147);
      }

      label177: {
         label176: {
            if (this.level == 1) {
               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               if (LKvdYJtnTgaFTyPuSSU(iEntityPlayerSP1.getMoveForward(), 0.0F) != 0) {
                  break label176;
               }

               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               if (LKvdYJtnTgaFTyPuSSU(iEntityPlayerSP1.getMoveStrafing(), 0.0F) != 0) {
                  break label176;
               }
            }

            if (this.level == 2) {
               this.level = 3;
               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP1.setMotionY(0.3994F);
               var1.setY(0.3994F);
               this.moveSpeed *= 2.149;
               {}
            } else if (this.level == 3) {
               this.level = 4;
               double h = 0.66 * (this.lastDist - this.getBaseMoveSpeed());
               this.moveSpeed = this.lastDist - h;
               {}
            } else {
               IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
               if (iWorldClient == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP3 == null) {
                  Intrinsics.throwNpe();
               }

               IEntity iEntity = iEntityPlayerSP3;
               iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP4 == null) {
                  Intrinsics.throwNpe();
               }

               IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP4.getEntityBoundingBox();
               IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP5 == null) {
                  Intrinsics.throwNpe();
               }

               Collection collection = iWorldClient.getCollidingBoundingBoxes(iEntity, iAxisAlignedBB.offset(0.0, iEntityPlayerSP5.getMotionY(), 0.0));
               boolean bl = false;
               boolean bl4;
               if (!collection.isEmpty()) {
                  bl4 = true;
                  {}
               } else {
                  bl4 = false;
               }

               label157: {
                  if (!bl4) {
                     iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     if (!iEntityPlayerSP1.isCollidedVertically()) {
                        break label157;
                     }
                  }

                  this.level = 1;
               }

               this.moveSpeed = this.lastDist - this.lastDist / 159.0;
            }
            break label177;
         }

         this.level = 2;
         this.moveSpeed = 1.35 * this.getBaseMoveSpeed() - 0.01;
         {}
      }

      double i = this.moveSpeed;
      double d = this.getBaseMoveSpeed();
      NCPBHop nCPBHop = this;
      boolean bl1 = false;
      double g = Math.max(i, d);
      nCPBHop.moveSpeed = g;
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IMovementInput iMovementInput = iEntityPlayerSP1.getMovementInput();
      float j = iMovementInput.getMoveForward();
      float k = iMovementInput.getMoveStrafe();
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      float f = iEntityPlayerSP1.getRotationYaw();
      if (LKvdYJtnTgaFTyPuSSU(j, 0.0F) == 0 && LKvdYJtnTgaFTyPuSSU(k, 0.0F) == 0) {
         var1.setX(0.0);
         var1.setZ(0.0);
         {}
      } else if (LKvdYJtnTgaFTyPuSSU(j, 0.0F) != 0) {
         if (PuYQUiHqGgaDKc(k, 1.0F) >= 0) {
            byte b;
            if (PuYQUiHqGgaDKc(j, 0.0F) > 0) {
               b = -45;
               {}
            } else {
               b = 45;
            }

            f += b;
            k = 0.0F;
            {}
         } else if (LKvdYJtnTgaFTyPuSSU(k, -1.0F) <= 0) {
            byte c;
            if (PuYQUiHqGgaDKc(j, 0.0F) > 0) {
               c = 45;
               {}
            } else {
               c = -45;
            }

            f += c;
            k = 0.0F;
         }

         if (PuYQUiHqGgaDKc(j, 0.0F) > 0) {
            j = 1.0F;
            {}
         } else if (LKvdYJtnTgaFTyPuSSU(j, 0.0F) < 0) {
            j = -1.0F;
         }
      }

      double e = Math.toRadians((double)f + 90.0F);
      boolean bl2 = false;
      double l = Math.cos(e);
      double m = Math.toRadians((double)f + 90.0F);
      boolean bl3 = false;
      e = Math.sin(m);
      var1.setX(j * this.moveSpeed * l + k * this.moveSpeed * e);
      var1.setZ(j * this.moveSpeed * e - k * this.moveSpeed * l);
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      iEntityPlayerSP1.setStepHeight(0.6F);
      if (LKvdYJtnTgaFTyPuSSU(j, 0.0F) == 0 && LKvdYJtnTgaFTyPuSSU(k, 0.0F) == 0) {
         var1.setX(0.0);
         var1.setZ(0.0);
      }
   }

   public final double getBaseMoveSpeed() {
      double d = 0.2873;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      if (iEntityPlayerSP.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         IPotionEffect iPotionEffect = iEntityPlayerSP1.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED));
         if (iPotionEffect == null) {
            Intrinsics.throwNpe();
         }

         d *= 1.0 + 0.2 * iPotionEffect.getAmplifier() + 1;
      }

      return d;
   }

   public final double round(double var1) {
      BigDecimal bigDecimal = new BigDecimal(var1);
      BigDecimal bigDecimal1 = bigDecimal.setScale(3, RoundingMode.HALF_UP);
      Intrinsics.checkExpressionValueIsNotNull(bigDecimal1, "bigDecimal.setScale(3, RoundingMode.HALF_UP)");
      bigDecimal = bigDecimal1;
      return bigDecimal.doubleValue();
   }

   public NCPBHop() {
      super("NCPBHop");
   }

   private static int PuYQUiHqGgaDKc(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int LKvdYJtnTgaFTyPuSSU(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int hxWkbRRAZOjfHBxZc(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }
}
