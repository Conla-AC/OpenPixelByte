package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Random;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "AutoLeave", description = "Automatically makes you leave the server whenever your health is low.", category = ModuleCategory.COMBAT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/combat/AutoLeave;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "healthValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "onUpdate",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class AutoLeave extends Module {
   public final FloatValue healthValue = new FloatValue("Health", 8.0F, 0.0F, 20.0F);
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Quit", "InvalidPacket", "SelfHurt", "IllegalChat"}, "Quit");

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if ("  ".length() <= "  ".length()) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            if (uDPgjqKszeSFHtm(iEntityPlayerSP.getHealth(), ((Number)this.healthValue.get()).floatValue()) <= 0
               && !iEntityPlayerSP.getCapabilities().isCreativeMode()
               && !MinecraftInstance.mc.isIntegratedServerRunning()) {
               String string = (String)this.modeValue.get();
               boolean bl = false;
               if (string == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string1 = string.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
               string = string1;
               switch (string) {
                  case "illegalchat":
                     {
                        {}

                        iEntityPlayerSP.sendChatMessage(new Random().nextInt() + "§§§" + new Random().nextInt());
                        {}
                     }
                     break;
                  case "invalidpacket":
                     {
                        {}

                        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                        IClassProvider iClassProvider = MinecraftInstance.classProvider;
                        double d = DoubleCompanionObject.INSTANCE.getNaN();
                        double e = DoubleCompanionObject.INSTANCE.getNEGATIVE_INFINITY();
                        double f = DoubleCompanionObject.INSTANCE.getPOSITIVE_INFINITY();
                        boolean bl1;
                        if (!iEntityPlayerSP.getOnGround()) {
                           bl1 = true;
                           {}
                        } else {
                           bl1 = false;
                        }

                        iINetHandlerPlayClient.addToSendQueue(iClassProvider.createCPacketPlayerPosition(d, e, f, bl1));
                        {}
                     }
                     break;
                  case "quit":
                     {
                        {}

                        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient == null) {
                           Intrinsics.throwNpe();
                        }

                        iWorldClient.sendQuittingDisconnectingPacket();
                        {}
                     }
                     break;
                  case "selfhurt":
                     {
                        {}

                        MinecraftInstance.mc
                           .getNetHandler()
                           .addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(iEntityPlayerSP, ICPacketUseEntity.WAction.ATTACK));
                        {}
                     }
               }

               this.setState(false);
            }
         }
      }
   }

   private static int uDPgjqKszeSFHtm(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
