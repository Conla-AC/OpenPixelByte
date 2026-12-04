package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "KeepAlive", description = "Tries to prevent you from dying.", category = ModuleCategory.PLAYER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/player/KeepAlive;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "getModeValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "runOnce",
         "",
         "onMotion",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "LiquidBounce"
   }
)
public final class KeepAlive extends Module {
   @NotNull
   public final ListValue modeValue = new ListValue("Mode", new String[]{"/heal", "Soup"}, "/heal");
   public boolean runOnce;

   @NotNull
   public final ListValue getModeValue() {
      return this.modeValue;
   }

   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (" ".length() <= "   ".length()) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            if (!iEntityPlayerSP.isDead() && WmJvoUfzKXVTopZkbTxU(iEntityPlayerSP.getHealth(), 0) > 0) {
               this.runOnce = false;
            } else {
               if (this.runOnce) {
                  return;
               }

               String string = (String)this.modeValue.get();
               int i = 0;
               if (string == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string1 = string.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
               string = string1;
               switch (string) {
                  case "soup":
                     {
                        {}

                        i = InventoryUtils.findItem(36, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.MUSHROOM_STEW));
                        if (i != -1) {
                           MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(i - 36));
                           IINetHandlerPlayClient iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
                           IItemStack iItemStack = iEntityPlayerSP.getInventory().getStackInSlot(i);
                           WEnumHand wEnumHand = WEnumHand.MAIN_HAND;
                           IINetHandlerPlayClient iINetHandlerPlayClient = iINetHandlerPlayClient1;
                           int j = 0;
                           IPacket iPacket = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                           iINetHandlerPlayClient.addToSendQueue(iPacket);
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(iEntityPlayerSP.getInventory().getCurrentItem()));
                           {}
                        }
                     }
                     break;
                  case "/heal":
                     {
                        {}

                        iEntityPlayerSP.sendChatMessage("/heal");
                        {}
                     }
               }

               this.runOnce = true;
               {}
            }
         }
      }
   }

   private static int WmJvoUfzKXVTopZkbTxU(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }
}
