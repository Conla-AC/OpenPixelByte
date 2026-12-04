package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "Sneak", description = "Automatically sneaks all the time.", category = ModuleCategory.MOVEMENT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/Sneak;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "sneaking",
         "",
         "stopMoveValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "onDisable",
         "",
         "onMotion",
         "event",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "onWorld",
         "worldEvent",
         "Lnet/ccbluex/liquidbounce/event/WorldEvent;",
         "LiquidBounce"
   }
)
public final class Sneak extends Module {
   @JvmField
   @NotNull
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Legit", "Vanilla", "Switch", "MineSecure"}, "MineSecure");
   @JvmField
   @NotNull
   public final BoolValue stopMoveValue = new BoolValue("StopMove", false);
   public boolean sneaking;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.stopMoveValue.get() && MovementUtils.isMoving()) {
         if (this.sneaking) {
            this.onDisable();
         }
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
            case "switch":
               {
                  {}

                  switch (var1.getEventState()) {
                     case PRE:
                        IINetHandlerPlayClient iINetHandlerPlayClient4 = MinecraftInstance.mc.getNetHandler();
                        IClassProvider iClassProvider2 = MinecraftInstance.classProvider;
                        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP2 == null) {
                           Intrinsics.throwNpe();
                        }

                        iINetHandlerPlayClient4.addToSendQueue(
                           iClassProvider2.createCPacketEntityAction(iEntityPlayerSP2, ICPacketEntityAction.WAction.START_SNEAKING)
                        );
                        IINetHandlerPlayClient iINetHandlerPlayClient5 = MinecraftInstance.mc.getNetHandler();
                        iClassProvider2 = MinecraftInstance.classProvider;
                        iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP2 == null) {
                           Intrinsics.throwNpe();
                        }

                        iINetHandlerPlayClient5.addToSendQueue(
                           iClassProvider2.createCPacketEntityAction(iEntityPlayerSP2, ICPacketEntityAction.WAction.STOP_SNEAKING)
                        );
                        {}
                        break;
                     case POST:
                        IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                        IClassProvider iClassProvider1 = MinecraftInstance.classProvider;
                        IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP1 == null) {
                           Intrinsics.throwNpe();
                        }

                        iINetHandlerPlayClient2.addToSendQueue(
                           iClassProvider1.createCPacketEntityAction(iEntityPlayerSP1, ICPacketEntityAction.WAction.STOP_SNEAKING)
                        );
                        IINetHandlerPlayClient iINetHandlerPlayClient3 = MinecraftInstance.mc.getNetHandler();
                        iClassProvider1 = MinecraftInstance.classProvider;
                        iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP1 == null) {
                           Intrinsics.throwNpe();
                        }

                        iINetHandlerPlayClient3.addToSendQueue(
                           iClassProvider1.createCPacketEntityAction(iEntityPlayerSP1, ICPacketEntityAction.WAction.START_SNEAKING)
                        );
                        {}
                        break;
                     default:
                        {}
                  }
               }
               break;
            case "legit":
               {
                  {}

                  MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(true);
                  {}
               }
               break;
            case "vanilla":
               {
                  {}

                  if (this.sneaking) {
                     return;
                  }

                  IINetHandlerPlayClient iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
                  IClassProvider iClassProvider = MinecraftInstance.classProvider;
                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  iINetHandlerPlayClient1.addToSendQueue(iClassProvider.createCPacketEntityAction(iEntityPlayerSP, ICPacketEntityAction.WAction.START_SNEAKING));
                  {}
               }
               break;
            case "minesecure":
               {
                  {}

                  if (var1.getEventState() == EventState.PRE) {
                     return;
                  }

                  IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                  IClassProvider iClassProvider3 = MinecraftInstance.classProvider;
                  IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP3 == null) {
                     Intrinsics.throwNpe();
                  }

                  iINetHandlerPlayClient.addToSendQueue(
                     iClassProvider3.createCPacketEntityAction(iEntityPlayerSP3, ICPacketEntityAction.WAction.START_SNEAKING)
                  );
                  {}
               }
         }
      }
   }

   @EventTarget
   public final void onWorld(@NotNull WorldEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "worldEvent");
      this.sneaking = false;
   }

   @Override
   public void onDisable() {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (" ".length() >= 0) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            String string = (String)this.modeValue.get();
            boolean bl = false;
            if (string == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            label49: {
               String string1 = string.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
               string = string1;
               switch (string) {
                  case "switch":
                     

                     {}
                     break;
                  case "legit":
                     {
                        {}

                        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindSneak())) {
                           MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(false);
                           {}
                        }
                     }
                     break label49;
                  case "vanilla":
                     

                     {}
                     break;
                  case "minesecure":
                     {
                        {}
                        break;
                     }
                  default:
                     break label49;
               }

               MinecraftInstance.mc
                  .getNetHandler()
                  .addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(iEntityPlayerSP, ICPacketEntityAction.WAction.STOP_SNEAKING));
               {}
            }

            this.sneaking = false;
         }
      }
   }
}
