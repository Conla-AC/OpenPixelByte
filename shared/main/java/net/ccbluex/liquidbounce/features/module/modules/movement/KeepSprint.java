package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketEntityAction.Action;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "KeepSprint", category = ModuleCategory.MOVEMENT, description = "das")
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0012",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/KeepSprint;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "motionValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "onAttack",
         "",
         "attackEvent",
         "Lnet/ccbluex/liquidbounce/event/AttackEvent;",
         "onPacket",
         "event",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "LiquidBounce"
   }
)
public final class KeepSprint extends Module {
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Vanilla", "Motion"}, "Vanilla");
   public final FloatValue motionValue = new FloatValue("SlowDown", 100.0F, 20.0F, 100.0F);

   @EventTarget
   public final void onAttack(@NotNull AttackEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "attackEvent");
      IEntityLivingBase iEntityLivingBase1;
      if (var1.getTargetEntity() instanceof IEntityLivingBase) {
         iEntityLivingBase1 = (IEntityLivingBase)var1.getTargetEntity();
         {}
      } else {
         iEntityLivingBase1 = null;
      }

      IEntityLivingBase iEntityLivingBase = iEntityLivingBase1;
      if (!((String)this.modeValue.get()).equals("Vanilla")) {
         if (iEntityLivingBase != null) {
            double d = 0.0;
            iEntityLivingBase1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityLivingBase1 == null) {
               Intrinsics.throwNpe();
            }

            if (!((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP)iEntityLivingBase1).getCapabilities().isCreativeMode()) {
               IMovingObjectPosition iMovingObjectPosition = MinecraftInstance.mc.getObjectMouseOver();
               if (iMovingObjectPosition == null) {
                  Intrinsics.throwNpe();
               }

               WVec3 wVec3 = iMovingObjectPosition.getHitVec();
               IEntity iEntity = MinecraftInstance.mc.getRenderViewEntity();
               if (iEntity == null) {
                  Intrinsics.throwNpe();
               }

               d = wVec3.distanceTo(iEntity.getPositionEyes(1.0F));
               double e = 0.0;
               double f;
               if (AksTUdzOHjL(d, 3.0) > 0) {
                  f = (100.0 - ((Number)this.motionValue.get()).doubleValue()) / 100.0;
                  {}
               } else {
                  f = 0.6;
               }

               e = f;
               iEntityLivingBase1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityLivingBase1 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityLivingBase1.setMotionX(iEntityLivingBase1.getMotionX() * e);
               iEntityLivingBase1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityLivingBase1 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityLivingBase1.setMotionZ(iEntityLivingBase1.getMotionZ() * e);
               {}
            } else {
               d = (100.0 - ((Number)this.motionValue.get()).doubleValue()) / 100.0;
               iEntityLivingBase1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityLivingBase1 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityLivingBase1.setMotionX(iEntityLivingBase1.getMotionX() * d);
               iEntityLivingBase1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityLivingBase1 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityLivingBase1.setMotionZ(iEntityLivingBase1.getMotionZ() * d);
            }
         }
      }
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IPacket iPacket = var1.getPacket();
      int i = 0;
      if (iPacket == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
      }

      Packet packet = ((PacketImpl)iPacket).getWrapped();
      if (((String)this.modeValue.get()).equals("Vanilla")) {
         if (packet instanceof CPacketEntityAction && ((CPacketEntityAction)packet).func_180764_b() == Action.STOP_SPRINTING) {
            var1.cancelEvent();
         }
      }
   }

   @NotNull
   @Override
   public String getTag() {
      String string = (String)this.modeValue.get();
      Locale locale1 = Locale.getDefault();
      Intrinsics.checkExpressionValueIsNotNull(locale1, "Locale.getDefault()");
      Locale locale = locale1;
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase(locale);
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase(locale)");
      string = string1;
      switch (string) {
         case "motion":
            {
               {}

               String string2 = "% " + ((Number)this.motionValue.get()).floatValue();
               {}

               return string2;
            }
            
         case "vanilla":
            {
               {}

               return "Vanilla";
            }
      }

      return (String)this.modeValue.get();
   }

   private static int AksTUdzOHjL(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }
}
