package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.other;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/other/Mineplex;",
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;",
         "()V",
         "fallDistance",
         "",
         "speed1",
         "speed2",
         "wfg",
         "",
         "onDisable",
         "",
         "onMotion",
         "onMove",
         "event",
         "Lnet/ccbluex/liquidbounce/event/MoveEvent;",
         "onUpdate",
         "LiquidBounce"
   }
)
public final class Mineplex extends SpeedMode {
   public float speed1;
   public float speed2;
   public boolean wfg;
   public float fallDistance;

   @Override
   public void onUpdate() {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double i = iEntityPlayerSP.getPosX();
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double d = i - iEntityPlayerSP1.getPrevPosX();
      iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double j = iEntityPlayerSP.getPosZ();
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      label56: {
         double e = j - iEntityPlayerSP1.getPrevPosZ();
         double f = Math.hypot(d, e);
         if (MovementUtils.isMoving()) {
            iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (iEntityPlayerSP.getOnGround()) {
               iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP.setMotionY(0.4052393);
               this.wfg = true;
               this.speed2 = this.speed1;
               this.speed1 = 0.0F;
               {}
               break label56;
            }
         }

         if (this.wfg) {
            this.speed1 = this.speed2 + 0.46532F * Math.min(this.fallDistance, 1.0F);
            this.wfg = false;
            {}
         } else {
            this.speed1 = (float)(f * 0.936F);
         }

         iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         this.fallDistance = iEntityPlayerSP1.getFallDistance();
      }

      float g = 0.0F;
      if (!this.wfg) {
         g = 0.3999001F;
      }

      float h = Math.max(Math.min(this.speed1, 2.0F), g);
      MovementUtils.strafe(h);
   }

   @Override
   public void onMotion() {
   }

   @Override
   public void onMove(@NotNull MoveEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
   }

   @Override
   public void onDisable() {
      this.speed1 = 0.0F;
      this.speed2 = 0.0F;
      this.wfg = false;
      this.fallDistance = 0.0F;
   }

   public Mineplex() {
      super("Mineplex");
   }
}
