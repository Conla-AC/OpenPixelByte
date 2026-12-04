package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.item.ItemUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "AutoWeapon", description = "Automatically selects the best weapon in your hotbar.", category = ModuleCategory.COMBAT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/combat/AutoWeapon;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "attackEnemy",
         "",
         "silentValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "spoofedSlot",
         "",
         "ticksValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "onAttack",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/AttackEvent;",
         "onPacket",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "onUpdate",
         "update",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class AutoWeapon extends Module {
   public final BoolValue silentValue = new BoolValue("SpoofItem", false);
   public final IntegerValue ticksValue = new IntegerValue("SpoofTicks", 10, 1, 20);
   public boolean attackEnemy;
   public int spoofedSlot;

   @EventTarget
   public final void onAttack(@NotNull AttackEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      this.attackEnemy = true;
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (MinecraftInstance.classProvider.isCPacketUseEntity(var1.getPacket())) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 != null) {
            if (-(2 ^ 7) < 0) {
               IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
               ICPacketUseEntity iCPacketUseEntity = var1.getPacket().asCPacketUseEntity();
               if (iCPacketUseEntity.getAction() == ICPacketUseEntity.WAction.ATTACK && this.attackEnemy) {
                  this.attackEnemy = false;
                  byte b = 0;
                  Iterable iterable1 = new IntRange(b, 8);
                  int j = 0;
                  Iterable iterable = iterable1;
                  ArrayList collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable1, 10));
                  int k = 0;
                  Iterator iterator = iterable.iterator();

                  while (iterator.hasNext()) {
                     int l = ((IntIterator)iterator).nextInt();
                     int m = l;
                     Collection collection1 = collection;
                     int n = 0;
                     Pair pair1 = new Pair(m, iEntityPlayerSP.getInventory().getStackInSlot(m));
                     collection1.add(pair1);
                     {}
                  }

                  List iterable2 = (Iterable & List)collection;
                  j = 0;
                  iterable = iterable2;
                  collection = new ArrayList();
                  k = 0;

                  for (Object object2 : iterable) {
                     boolean bl;
                     label144: {
                        Pair pair4 = (Pair)object2;
                        int q = 0;
                        label108:
                        if (pair4.getSecond() != null) {
                           IClassProvider iClassProvider = MinecraftInstance.classProvider;
                           IItemStack iItemStack = (IItemStack)pair4.getSecond();
                           IItem iItem;
                           if (iItemStack != null) {
                              iItem = iItemStack.getItem();
                              {}
                           } else {
                              iItem = null;
                           }

                           if (!iClassProvider.isItemSword(iItem)) {
                              IClassProvider iClassProvider1 = MinecraftInstance.classProvider;
                              iItemStack = (IItemStack)pair4.getSecond();
                              IItem iItem1;
                              if (iItemStack != null) {
                                 iItem1 = iItemStack.getItem();
                                 {}
                              } else {
                                 iItem1 = null;
                              }

                              if (!iClassProvider1.isItemTool(iItem1)) {
                                 break label108;
                              }
                           }

                           bl = true;
                           {}
                           break label144;
                        }

                        bl = false;
                     }

                     if (bl) {
                        collection.add(object2);
                        {}
                     }
                  }

                  List iterable3 = (Iterable & List)collection;
                  j = 0;
                  Iterator iterator1 = iterable3.iterator();
                  Object object3;
                  if (!iterator1.hasNext()) {
                     object3 = null;
                     {}
                  } else {
                     Object object = iterator1.next();
                     if (!iterator1.hasNext()) {
                        object3 = (Pair)object;
                        {}
                     } else {
                        Pair pair2 = (Pair)object;
                        int o = 0;
                        object3 = pair2.getSecond();
                        if (object3 == null) {
                           Intrinsics.throwNpe();
                        }

                        double d = ((IAttributeModifier)CollectionsKt.first(((IItemStack)object3).getAttributeModifier("generic.attackDamage"))).getAmount()
                           + 1.25
                              * ItemUtils.getEnchantment(
                                 (IItemStack)pair2.getSecond(), MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS)
                              );

                        do {
                           Object object1 = iterator1.next();
                           Pair pair3 = (Pair)object1;
                           int p = 0;
                           object3 = pair3.getSecond();
                           if (object3 == null) {
                              Intrinsics.throwNpe();
                           }

                           double e = ((IAttributeModifier)CollectionsKt.first(((IItemStack)object3).getAttributeModifier("generic.attackDamage"))).getAmount()
                              + 1.25
                                 * ItemUtils.getEnchantment(
                                    (IItemStack)pair3.getSecond(), MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS)
                                 );
                           if (Double.compare(d, e) < 0) {
                              object = object1;
                              d = e;
                           }
                        } while (iterator1.hasNext());

                        object3 = (Pair)object;
                     }
                  }

                  object3 = object3;
                  if (object3 == null) {
                     return;
                  }

                  {}

                  Pair pair = (Pair)object3;
                  int i = ((Number)pair.component1()).intValue();
                  if (i == iEntityPlayerSP.getInventory().getCurrentItem()) {
                     return;
                  }

                  if ((Boolean)this.silentValue.get()) {
                     MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(i));
                     this.spoofedSlot = ((Number)this.ticksValue.get()).intValue();
                     {}
                  } else {
                     iEntityPlayerSP.getInventory().setCurrentItem(i);
                     MinecraftInstance.mc.getPlayerController().updateController();
                  }

                  MinecraftInstance.mc.getNetHandler().addToSendQueue(iCPacketUseEntity);
                  var1.cancelEvent();
               }
            }
         }
      }
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "update");
      if (this.spoofedSlot > 0) {
         if (this.spoofedSlot == 1) {
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IClassProvider iClassProvider = MinecraftInstance.classProvider;
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            iINetHandlerPlayClient.addToSendQueue(iClassProvider.createCPacketHeldItemChange(iEntityPlayerSP.getInventory().getCurrentItem()));
         }

         int i = this.spoofedSlot;
         this.spoofedSlot += -1;
      }
   }

   static {}
}
