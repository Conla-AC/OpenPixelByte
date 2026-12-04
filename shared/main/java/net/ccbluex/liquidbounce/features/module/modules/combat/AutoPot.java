package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemPotion;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.misc.FallingPlayer;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "AutoPot", description = "Automatically throws healing potions.", category = ModuleCategory.COMBAT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/combat/AutoPot;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "delayValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "groundDistanceValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "healthValue",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "msTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "openInventoryValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "potion",
         "",
         "simulateInventory",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "findPotion",
         "startSlot",
         "endSlot",
         "onMotion",
         "",
         "motionEvent",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "LiquidBounce"
   }
)
public final class AutoPot extends Module {
   public final FloatValue healthValue = new FloatValue("Health", 15.0F, 1.0F, 20.0F);
   public final IntegerValue delayValue = new IntegerValue("Delay", 500, 500, 1000);
   public final BoolValue openInventoryValue = new BoolValue("OpenInv", false);
   public final BoolValue simulateInventory = new BoolValue("SimulateInventory", true);
   public final FloatValue groundDistanceValue = new FloatValue("GroundDistance", 2.0F, 0.0F, 5.0F);
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Normal", "Jump", "Port"}, "Normal");
   public final MSTimer msTimer = new MSTimer();
   public int potion = -1;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "motionEvent");
      if (this.msTimer.hasTimePassed(((Number)this.delayValue.get()).intValue()) && !MinecraftInstance.mc.getPlayerController().isInCreativeMode()) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 != null) {
            if (-(66 ^ 70) <= 0) {
               IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
               switch (var1.getEventState()) {
                  case PRE:
                     int k = this.findPotion(36, 45);
                     if (QVfCSTVtroOjrqShm(iEntityPlayerSP.getHealth(), ((Number)this.healthValue.get()).floatValue()) <= 0 && k != -1) {
                        if (iEntityPlayerSP.getOnGround()) {
                           String string = (String)this.modeValue.get();
                           boolean bl1 = false;
                           if (string == null) {
                              throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                           }

                           String string1 = string.toLowerCase();
                           Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
                           string = string1;
                           switch (string) {
                              case "jump":
                                 {
                                    iEntityPlayerSP.jump();
                                    {}
                                 }
                                 break;
                              case "port":
                                 {
                                    {}

                                    iEntityPlayerSP.moveEntity(0.0, 0.42, 0.0);
                                    {}
                                 }
                           }
                        }

                        FallingPlayer fallingPlayer = new FallingPlayer(
                           iEntityPlayerSP.getPosX(),
                           iEntityPlayerSP.getPosY(),
                           iEntityPlayerSP.getPosZ(),
                           iEntityPlayerSP.getMotionX(),
                           iEntityPlayerSP.getMotionY(),
                           iEntityPlayerSP.getMotionZ(),
                           iEntityPlayerSP.getRotationYaw(),
                           iEntityPlayerSP.getMoveStrafing(),
                           iEntityPlayerSP.getMoveForward()
                        );
                        FallingPlayer.CollisionResult collisionResult = fallingPlayer.findCollision(20);
                        WBlockPos wBlockPos1;
                        if (collisionResult != null) {
                           wBlockPos1 = collisionResult.getPos();
                           {}
                        } else {
                           wBlockPos1 = null;
                        }

                        WBlockPos wBlockPos = wBlockPos1;
                        double d = iEntityPlayerSP.getPosY();
                        int m;
                        if (wBlockPos != null) {
                           m = wBlockPos.getY();
                           {}
                        } else {
                           m = 0;
                        }

                        if (WrGlaIeCCdtrHPEOm(d - m, ((Number)this.groundDistanceValue.get()).doubleValue()) >= 0) {
                           return;
                        }

                        this.potion = k;
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(this.potion - 36));
                        if (QVfCSTVtroOjrqShm(iEntityPlayerSP.getRotationPitch(), 80.0F) <= 0) {
                           RotationUtils.setTargetRotation(new Rotation(iEntityPlayerSP.getRotationYaw(), RandomUtils.INSTANCE.nextFloat(80.0F, 90.0F)));
                        }

                        return;
                     }

                     int l = this.findPotion(9, 36);
                     if (l != -1 && InventoryUtils.hasSpaceHotbar()) {
                        if ((Boolean)this.openInventoryValue.get() && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                           return;
                        }

                        boolean bl2;
                        if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen()) && (Boolean)this.simulateInventory.get()) {
                           bl2 = true;
                           {}
                        } else {
                           bl2 = false;
                        }

                        boolean bl = bl2;
                        if (bl) {
                           IINetHandlerPlayClient iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
                           int j = 0;
                           IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();
                           IEntityPlayerSP iEntityPlayerSP2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                           if (iEntityPlayerSP2 == null) {
                              Intrinsics.throwNpe();
                           }

                           IPacket iPacket1 = iClassProvider.createCPacketEntityAction(iEntityPlayerSP2, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                           iINetHandlerPlayClient1.addToSendQueue(iPacket1);
                        }

                        MinecraftInstance.mc.getPlayerController().windowClick(0, l, 0, 1, iEntityPlayerSP);
                        if (bl) {
                           MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
                        }

                        this.msTimer.reset();
                        {}
                     }
                     break;
                  case POST:
                     if (this.potion >= 0 && lLHxDUixEPU(RotationUtils.serverRotation.getPitch(), 75.0F) >= 0) {
                        IItemStack iItemStack = iEntityPlayerSP.getInventory().getStackInSlot(this.potion);
                        if (iItemStack != null) {
                           IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                           WEnumHand wEnumHand = WEnumHand.MAIN_HAND;
                           IINetHandlerPlayClient iINetHandlerPlayClient = iINetHandlerPlayClient2;
                           int i = 0;
                           IPacket iPacket = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                           iINetHandlerPlayClient.addToSendQueue(iPacket);
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(iEntityPlayerSP.getInventory().getCurrentItem()));
                           this.msTimer.reset();
                        }

                        this.potion = -1;
                        {}
                     }
               }
            }
         }
      }
   }

   public final int findPotion(int var1, int var2) {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      int i = var1;
      int j = var2;

      while (i < j) {
         IItemStack iItemStack = iEntityPlayerSP.getInventoryContainer().getSlot(i).getStack();
         if (iItemStack != null && MinecraftInstance.classProvider.isItemPotion(iItemStack.getItem()) && iItemStack.isSplash()) {
            IItem iItem = iItemStack.getItem();
            if (iItem == null) {
               Intrinsics.throwNpe();
            }

            IItemPotion iItemPotion = iItem.asItemPotion();

            for (IPotionEffect iPotionEffect : iItemPotion.getEffects(iItemStack)) {
               if (iPotionEffect.getPotionID() == MinecraftInstance.classProvider.getPotionEnum(PotionType.HEAL).getId()) {
                  return i;
               }

               {}
            }

            if (!iEntityPlayerSP.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION))) {
               for (IPotionEffect iPotionEffect1 : iItemPotion.getEffects(iItemStack)) {
                  if (iPotionEffect1.getPotionID() == MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION).getId()) {
                     return i;
                  }

                  {}
               }
            }
         } else {}

         i++;
         {}
      }

      return -1;
   }

   @Nullable
   @Override
   public String getTag() {
      return String.valueOf(((Number)this.healthValue.get()).floatValue());
   }

   private static int lLHxDUixEPU(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int QVfCSTVtroOjrqShm(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int WrGlaIeCCdtrHPEOm(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }
}
