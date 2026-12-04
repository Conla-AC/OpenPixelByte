package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Fly;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "Criticals", description = "Automatically deals critical hits.", category = ModuleCategory.COMBAT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001aH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/combat/Criticals;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "delayValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "getDelayValue",
         "()Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "hurtTimeValue",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "getModeValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "msTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "getMsTimer",
         "()Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "onAttack",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/AttackEvent;",
         "onEnable",
         "onPacket",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "LiquidBounce"
   }
)
public final class Criticals extends Module {
   @NotNull
   public final ListValue modeValue = new ListValue(
      "Mode", new String[]{"Packet", "NcpPacket", "NoGround", "Hop", "TPHop", "Jump", "LowJump", "Visual"}, "Packet"
   );
   @NotNull
   public final IntegerValue delayValue = new IntegerValue("Delay", 0, 0, 500);
   public final IntegerValue hurtTimeValue = new IntegerValue("HurtTime", 10, 0, 10);
   @NotNull
   public final MSTimer msTimer = new MSTimer();

   @NotNull
   public final ListValue getModeValue() {
      return this.modeValue;
   }

   @NotNull
   public final IntegerValue getDelayValue() {
      return this.delayValue;
   }

   @NotNull
   public final MSTimer getMsTimer() {
      return this.msTimer;
   }

   @Override
   public void onEnable() {
      if (StringsKt.equals((String)this.modeValue.get(), "NoGround", true)) {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         iEntityPlayerSP.jump();
      }
   }

   @EventTarget
   public final void onAttack(@NotNull AttackEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (MinecraftInstance.classProvider.isEntityLivingBase(var1.getTargetEntity())) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            return;
         }

         {}

         IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
         IEntity iEntity = var1.getTargetEntity();
         if (iEntity == null) {
            Intrinsics.throwNpe();
         }

         IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
         if (!iEntityPlayerSP.getOnGround()
            || iEntityPlayerSP.isOnLadder()
            || iEntityPlayerSP.isInWeb()
            || iEntityPlayerSP.isInWater()
            || iEntityPlayerSP.isInLava()
            || iEntityPlayerSP.getRidingEntity() != null
            || iEntityLivingBase.getHurtTime() > ((Number)this.hurtTimeValue.get()).intValue()
            || LiquidBounce.INSTANCE.getModuleManager().get(Fly.class).getState()
            || !this.msTimer.hasTimePassed(((Number)this.delayValue.get()).intValue())) {
            return;
         }

         double d = iEntityPlayerSP.getPosX();
         double e = iEntityPlayerSP.getPosY();
         double f = iEntityPlayerSP.getPosZ();
         String string = (String)this.modeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         string = string1;
         switch (string) {
            case "packet":
               {
                  {}

                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.0625, f, true));
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, f, false));
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 1.1E-5, f, false));
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, f, false));
                  iEntityPlayerSP.onCriticalHit(iEntityLivingBase);
                  {}
               }
               break;
            case "ncppacket":
               {
                  {}

                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.11, f, false));
                  MinecraftInstance.mc
                     .getNetHandler()
                     .addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.1100013579, f, false));
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 1.3579E-6, f, false));
                  iEntityPlayerSP.onCriticalHit(iEntityLivingBase);
                  {}
               }
               break;
            case "visual":
               {
                  {}

                  iEntityPlayerSP.onCriticalHit(iEntityLivingBase);
                  {}
               }
               break;
            case "hop":
               {
                  {}

                  iEntityPlayerSP.setMotionY(0.1);
                  iEntityPlayerSP.setFallDistance(0.1F);
                  iEntityPlayerSP.setOnGround(false);
                  {}
               }
               break;
            case "jump":
               {
                  {}

                  iEntityPlayerSP.setMotionY(0.42);
                  {}
               }
               break;
            case "tphop":
               {
                  {}

                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.02, f, false));
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.01, f, false));
                  iEntityPlayerSP.setPosition(d, e + 0.01, f);
                  {}
               }
               break;
            case "lowjump":
               {
                  {}

                  iEntityPlayerSP.setMotionY(0.3425);
                  {}
               }
         }

         this.msTimer.reset();
      }
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IPacket iPacket = var1.getPacket();
      if (MinecraftInstance.classProvider.isCPacketPlayer(iPacket) && StringsKt.equals((String)this.modeValue.get(), "NoGround", true)) {
         iPacket.asCPacketPlayer().setOnGround(false);
      }
   }

   @Nullable
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }
}
