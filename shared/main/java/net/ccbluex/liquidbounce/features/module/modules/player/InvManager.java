package net.ccbluex.liquidbounce.features.module.modules.player;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.AutoArmor;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.item.ArmorPiece;
import net.ccbluex.liquidbounce.utils.item.ItemUtils;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "InvManager", description = "Automatically throws away useless items.", category = ModuleCategory.PLAYER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J!\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\"J(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020%0+2\b\b\u0002\u0010,\u001a\u00020\"2\b\b\u0002\u0010-\u001a\u00020\"H\u0002J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0007J\u0010\u00102\u001a\u00020/2\u0006\u00100\u001a\u000203H\u0007J\b\u00104\u001a\u00020/H\u0002J\u0010\u00105\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/player/InvManager;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "delay",
         "",
         "hotbarValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "ignoreVehiclesValue",
         "invOpenValue",
         "itemDelayValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "items",
         "",
         "",
         "[Ljava/lang/String;",
         "maxDelayValue",
         "minDelayValue",
         "noMoveValue",
         "onlyground",
         "onlynomove",
         "randomSlotValue",
         "simulateInventory",
         "sortSlot1Value",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "sortSlot2Value",
         "sortSlot3Value",
         "sortSlot4Value",
         "sortSlot5Value",
         "sortSlot6Value",
         "sortSlot7Value",
         "sortSlot8Value",
         "sortSlot9Value",
         "sortValue",
         "findBetterItem",
         "",
         "targetSlot",
         "slotStack",
         "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;",
         "(ILnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;)Ljava/lang/Integer;",
         "isUseful",
         "",
         "itemStack",
         "slot",
         "",
         "start",
         "end",
         "onMotion",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "sortHotbar",
         "type",
         "LiquidBounce"
   }
)
public final class InvManager extends Module {
   public final IntegerValue maxDelayValue = new IntegerValue("MaxDelay", 600, 0, 1000) {
      public void onChanged(int var1, int var2) {
         int i = ((Number)InvManager.this.minDelayValue.get()).intValue();
         if (i > var2) {
            this.set(i);
         }
      }
   };
   public final IntegerValue minDelayValue = new IntegerValue("MinDelay", 400, 0, 1000) {
      public void onChanged(int var1, int var2) {
         int i = ((Number)InvManager.this.maxDelayValue.get()).intValue();
         if (i < var2) {
            this.set(i);
         }
      }
   };
   public final BoolValue invOpenValue = new BoolValue("InvOpen", false);
   public final BoolValue simulateInventory = new BoolValue("SimulateInventory", true);
   public final BoolValue noMoveValue = new BoolValue("NoMove", false);
   public final BoolValue ignoreVehiclesValue = new BoolValue("IgnoreVehicles", false);
   public final BoolValue hotbarValue = new BoolValue("Hotbar", true);
   public final BoolValue randomSlotValue = new BoolValue("RandomSlot", false);
   public final BoolValue sortValue = new BoolValue("Sort", true);
   public final IntegerValue itemDelayValue = new IntegerValue("ItemDelay", 0, 0, 5000);
   public final BoolValue onlyground = new BoolValue("OnlyGround", true);
   public final BoolValue onlynomove = new BoolValue("OnlyNomove", false);
   public final String[] items = new String[]{"None", "Ignore", "Sword", "Bow", "Pickaxe", "Axe", "Food", "Block", "Water", "Gapple", "Pearl"};
   public final ListValue sortSlot1Value = new ListValue("SortSlot-1", this.items, "Sword");
   public final ListValue sortSlot2Value = new ListValue("SortSlot-2", this.items, "Bow");
   public final ListValue sortSlot3Value = new ListValue("SortSlot-3", this.items, "Pickaxe");
   public final ListValue sortSlot4Value = new ListValue("SortSlot-4", this.items, "Axe");
   public final ListValue sortSlot5Value = new ListValue("SortSlot-5", this.items, "None");
   public final ListValue sortSlot6Value = new ListValue("SortSlot-6", this.items, "None");
   public final ListValue sortSlot7Value = new ListValue("SortSlot-7", this.items, "Food");
   public final ListValue sortSlot8Value = new ListValue("SortSlot-8", this.items, "Block");
   public final ListValue sortSlot9Value = new ListValue("SortSlot-9", this.items, "Block");
   public long delay;

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if ((124 ^ 12 ^ 199 ^ 179) >= 0) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            if (InventoryUtils.CLICK_TIMER.hasTimePassed(this.delay)
               && (MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen()) || !(Boolean)this.invOpenValue.get())
               && (!(Boolean)this.noMoveValue.get() || !MovementUtils.isMoving())) {
               if (iEntityPlayerSP.getOpenContainer() != null) {
                  IContainer iContainer = iEntityPlayerSP.getOpenContainer();
                  if (iContainer == null) {
                     Intrinsics.throwNpe();
                  }

                  if (iContainer.getWindowId() != 0) {
                     return;
                  }
               }

               if ((Boolean)this.sortValue.get()) {
                  this.sortHotbar();
               }

               while (InventoryUtils.CLICK_TIMER.hasTimePassed(this.delay)) {
                  byte b;
                  if ((Boolean)this.hotbarValue.get()) {
                     b = 45;
                     {}
                  } else {
                     b = 36;
                  }

                  Map map = this.items(9, b);
                  int i = 0;
                  Map map1 = map;
                  Map map2 = new LinkedHashMap();
                  int j = 0;
                  Map map3 = map1;
                  boolean bl = false;

                  for (Entry entry : ((java.util.Map<?, ?>)map3).entrySet()) {
                     Entry entry1 = entry;
                     int k = 0;
                     boolean bl3;
                     if (!this.isUseful((IItemStack)entry1.getValue(), ((Number)entry1.getKey()).intValue())) {
                        bl3 = true;
                        {}
                     } else {
                        bl3 = false;
                     }

                     if (bl3) {
                        map2.put(entry.getKey(), entry.getValue());
                     }

                     {}
                  }

                  List list = CollectionsKt.toMutableList(map2.keySet());
                  if ((Boolean)this.randomSlotValue.get()) {
                     List list1 = list;
                     boolean bl1 = false;
                     Collections.shuffle(list1);
                  }

                  Integer integer = (Integer)CollectionsKt.firstOrNull(list);
                  if (integer == null) {
                     {}
                     break;
                  }

                  int n = integer;
                  {}

                  int l = n;
                  boolean bl4;
                  if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen()) && (Boolean)this.simulateInventory.get()) {
                     bl4 = true;
                     {}
                  } else {
                     bl4 = false;
                  }

                  boolean bl2 = bl4;
                  if (bl2) {
                     IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                     int m = 0;
                     IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();
                     IEntityPlayerSP iEntityPlayerSP2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                     if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                     }

                     IPacket iPacket = iClassProvider.createCPacketEntityAction(iEntityPlayerSP2, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                     iINetHandlerPlayClient.addToSendQueue(iPacket);
                  }

                  IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                  IContainer iContainer1 = iEntityPlayerSP.getOpenContainer();
                  if (iContainer1 == null) {
                     Intrinsics.throwNpe();
                  }

                  iPlayerControllerMP.windowClick(iContainer1.getWindowId(), l, 1, 4, iEntityPlayerSP);
                  if (bl2) {
                     MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
                  }

                  this.delay = TimeUtils.randomDelay(((Number)this.minDelayValue.get()).intValue(), ((Number)this.maxDelayValue.get()).intValue());
                  {}
               }
            }
         }
      }
   }

   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.onlyground.get()) {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         if (!iEntityPlayerSP.getOnGround()) {
            return;
         }
      }

      if (!(Boolean)this.onlynomove.get() || !MovementUtils.isMoving()) {
         ;
      }
   }

   public final boolean isUseful(@NotNull IItemStack var1, int var2) {
      Intrinsics.checkParameterIsNotNull(var1, "itemStack");

      byte b;
      try {
         IItem iItem = var1.getItem();
         byte f;
         if (!MinecraftInstance.classProvider.isItemSword(iItem) && !MinecraftInstance.classProvider.isItemTool(iItem)) {
            if (MinecraftInstance.classProvider.isItemBow(iItem)) {
               int l = ItemUtils.getEnchantment(var1, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER));
               Map map4 = items$default(this, 0, 0, 3, null);
               int p = 0;
               if (map4.isEmpty()) {
                  f = 1;
                  {}
               } else {
                  Map map7 = map4;
                  boolean bl4 = false;
                  Iterator iterator3 = map7.entrySet().iterator();

                  while (true) {
                     if (!iterator3.hasNext()) {
                        f = 1;
                        {}
                        break;
                     }

                     Entry entry6 = (Entry)iterator3.next();
                     Entry entry8 = entry6;
                     int s = 0;
                     Entry entry11 = entry8;
                     boolean bl7 = false;
                     IItemStack iItemStack2 = (IItemStack)entry11.getValue();
                     boolean bl11;
                     if (Intrinsics.areEqual(var1, iItemStack2) ^ true
                        && MinecraftInstance.classProvider.isItemBow(iItemStack2.getItem())
                        && l < ItemUtils.getEnchantment(iItemStack2, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER))) {
                        bl11 = true;
                        {}
                     } else {
                        bl11 = false;
                     }

                     if (bl11) {
                        f = 0;
                        {}
                        break;
                     }
                  }
               }
            } else if (MinecraftInstance.classProvider.isItemArmor(iItem)) {
               ArmorPiece armorPiece = new ArmorPiece(var1, var2);
               Map map3 = items$default(this, 0, 0, 3, null);
               int o = 0;
               if (map3.isEmpty()) {
                  f = 1;
                  {}
               } else {
                  Map map6 = map3;
                  boolean bl3 = false;
                  Iterator iterator2 = map6.entrySet().iterator();

                  while (true) {
                     if (!iterator2.hasNext()) {
                        f = 1;
                        {}
                        break;
                     }

                     Entry entry5 = (Entry)iterator2.next();
                     Entry entry7 = entry5;
                     int r = 0;
                     Entry entry10 = entry7;
                     boolean bl6 = false;
                     int t = ((Number)entry10.getKey()).intValue();
                     entry10 = entry7;
                     bl6 = false;
                     IItemStack iItemStack3 = (IItemStack)entry10.getValue();
                     boolean bl10;
                     if (Intrinsics.areEqual(iItemStack3, var1) ^ true && MinecraftInstance.classProvider.isItemArmor(iItemStack3.getItem())) {
                        ArmorPiece armorPiece1 = new ArmorPiece(iItemStack3, t);
                        if (armorPiece1.getArmorType() != armorPiece.getArmorType()) {
                           bl10 = false;
                           {}
                        } else {
                           if (AutoArmor.ARMOR_COMPARATOR.compare(armorPiece, armorPiece1) <= 0) {
                              bl10 = true;
                              {}
                           } else {
                              bl10 = false;
                           }

                           {}
                        }
                     } else {
                        bl10 = false;
                     }

                     if (bl10) {
                        f = 0;
                        {}
                        break;
                     }
                  }
               }
            } else if (Intrinsics.areEqual(var1.getUnlocalizedName(), "item.compass")) {
               Map map2 = this.items(0, 45);
               int n = 0;
               if (map2.isEmpty()) {
                  f = 1;
                  {}
               } else {
                  Map map5 = map2;
                  boolean bl2 = false;
                  Iterator iterator1 = map5.entrySet().iterator();

                  while (true) {
                     if (!iterator1.hasNext()) {
                        f = 1;
                        {}
                        break;
                     }

                     Entry entry3 = (Entry)iterator1.next();
                     Entry entry4 = entry3;
                     int q = 0;
                     Entry entry9 = entry4;
                     boolean bl5 = false;
                     IItemStack iItemStack1 = (IItemStack)entry9.getValue();
                     boolean bl9;
                     if (Intrinsics.areEqual(var1, iItemStack1) ^ true && Intrinsics.areEqual(iItemStack1.getUnlocalizedName(), "item.compass")) {
                        bl9 = true;
                        {}
                     } else {
                        bl9 = false;
                     }

                     if (bl9) {
                        f = 0;
                        {}
                        break;
                     }
                  }
               }
            } else {
               label334: {
                  label261:
                  if (!MinecraftInstance.classProvider.isItemFood(iItem) && !Intrinsics.areEqual(var1.getUnlocalizedName(), "item.arrow")) {
                     if (MinecraftInstance.classProvider.isItemBlock(iItem)) {
                        IBlock iBlock;
                        label267: {
                           if (iItem != null) {
                              IItemBlock iItemBlock = iItem.asItemBlock();
                              if (iItemBlock != null) {
                                 iBlock = iItemBlock.getBlock();
                                 {}
                                 break label267;
                              }
                           }

                           iBlock = null;
                        }

                        if (!MinecraftInstance.classProvider.isBlockBush(iBlock)) {
                           break label261;
                        }
                     }

                     if (!MinecraftInstance.classProvider.isItemBed(iItem)
                        && !Intrinsics.areEqual(var1.getUnlocalizedName(), "item.diamond")
                        && !Intrinsics.areEqual(var1.getUnlocalizedName(), "item.ingotIron")
                        && !MinecraftInstance.classProvider.isItemPotion(iItem)
                        && !MinecraftInstance.classProvider.isItemEnderPearl(iItem)
                        && !MinecraftInstance.classProvider.isItemEnchantedBook(iItem)
                        && !MinecraftInstance.classProvider.isItemBucket(iItem)
                        && !Intrinsics.areEqual(var1.getUnlocalizedName(), "item.stick")
                        && (
                           !(Boolean)this.ignoreVehiclesValue.get()
                              || !MinecraftInstance.classProvider.isItemBoat(iItem) && !MinecraftInstance.classProvider.isItemMinecart(iItem)
                        )) {
                        f = 0;
                        break label334;
                     }
                  }

                  f = 1;
                  {}
               }
            }
         } else {
            IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP1 == null) {
               return true;
            }

            {}

            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            if (var2 >= 36) {
               Integer integer = this.findBetterItem(var2 - 36, iEntityPlayerSP.getInventory().getStackInSlot(var2 - 36));
               int i = var2 - 36;
               if (integer == null) {
                  {}
               } else if (integer == i) {
                  return true;
               }
            }

            int m = 0;
            byte c = 8;

            while (m <= c) {
               if ((
                     StringsKt.equals(this.type(m), "sword", true) && MinecraftInstance.classProvider.isItemSword(iItem)
                        || StringsKt.equals(this.type(m), "pickaxe", true) && MinecraftInstance.classProvider.isItemPickaxe(iItem)
                        || StringsKt.equals(this.type(m), "axe", true) && MinecraftInstance.classProvider.isItemAxe(iItem)
                  )
                  && this.findBetterItem(m, iEntityPlayerSP.getInventory().getStackInSlot(m)) == null) {
                  return true;
               }

               m++;
               {}
            }

            IAttributeModifier iAttributeModifier = (IAttributeModifier)CollectionsKt.firstOrNull(var1.getAttributeModifier("generic.attackDamage"));
            double e;
            if (iAttributeModifier != null) {
               e = iAttributeModifier.getAmount();
               {}
            } else {
               e = 0.0;
            }

            double d = e + 1.25 * ItemUtils.getEnchantment(var1, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));
            Map map = this.items(0, 45);
            int j = 0;
            if (map.isEmpty()) {
               f = 1;
               {}
            } else {
               Map map1 = map;
               boolean bl = false;
               Iterator iterator = map1.entrySet().iterator();

               while (true) {
                  boolean bl8;
                  if (!iterator.hasNext()) {
                     f = 1;
                     {}
                     break;
                  }

                  label284: {
                     Entry entry = (Entry)iterator.next();
                     Entry entry1 = entry;
                     int k = 0;
                     Entry entry2 = entry1;
                     boolean bl1 = false;
                     IItemStack iItemStack = (IItemStack)entry2.getValue();
                     if (Intrinsics.areEqual(iItemStack, var1) ^ true && Intrinsics.areEqual(iItemStack.getClass(), var1.getClass())) {
                        IAttributeModifier iAttributeModifier1 = (IAttributeModifier)CollectionsKt.firstOrNull(
                           iItemStack.getAttributeModifier("generic.attackDamage")
                        );
                        double g;
                        if (iAttributeModifier1 != null) {
                           g = iAttributeModifier1.getAmount();
                           {}
                        } else {
                           g = 0.0;
                        }

                        if (jxpHebRZZRsg(
                              d, g + 1.25 * ItemUtils.getEnchantment(iItemStack, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS))
                           )
                           < 0) {
                           bl8 = true;
                           {}
                           break label284;
                        }
                     }

                     bl8 = false;
                  }

                  if (bl8) {
                     f = 0;
                     {}
                     break;
                  }
               }
            }
         }

         b = f;
      } catch (Exception exception) {
         ClientUtils.getLogger().error("(InventoryCleaner) Failed to check item: " + var1.getUnlocalizedName() + '.', exception);
         return true;
      }

      return (boolean)(((97 ^ 71) & ~(141 ^ 171)) == -" ".length() ? (false ^ true) & (true ^ true ^ true) : b);
   }

   public final void sortHotbar() {
      int i = 0;
      byte b = 8;

      while (i <= b) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            return;
         }

         {}

         IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
         Integer integer = this.findBetterItem(i, iEntityPlayerSP.getInventory().getStackInSlot(i));
         if (integer != null) {
            int l = integer;
            {}

            int j = l;
            if (j != i) {
               boolean bl1;
               if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen()) && (Boolean)this.simulateInventory.get()) {
                  bl1 = true;
                  {}
               } else {
                  bl1 = false;
               }

               boolean bl = bl1;
               if (bl) {
                  IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                  int k = 0;
                  IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();
                  IEntityPlayerSP iEntityPlayerSP2 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                  if (iEntityPlayerSP2 == null) {
                     Intrinsics.throwNpe();
                  }

                  IPacket iPacket = iClassProvider.createCPacketEntityAction(iEntityPlayerSP2, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                  iINetHandlerPlayClient.addToSendQueue(iPacket);
               }

               IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
               int m;
               if (j < 9) {
                  m = j + 36;
                  {}
               } else {
                  m = j;
               }

               iPlayerControllerMP.windowClick(0, m, i, 2, iEntityPlayerSP);
               if (bl) {
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
               }

               this.delay = TimeUtils.randomDelay(((Number)this.minDelayValue.get()).intValue(), ((Number)this.maxDelayValue.get()).intValue());
               {}
               break;
            }
         } else {}

         i++;
         {}
      }
   }

   public final Integer findBetterItem(int var1, IItemStack var2) {
      String string = this.type(var1);
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         return null;
      }

      {}

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      String string1 = string;
      int i = 0;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string2 = string1.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
      string1 = string2;
      switch (string1) {
         case "gapple":
            {
               {}

               Iterable iterable4 = iEntityPlayerSP.getInventory().getMainInventory();
               int v = 0;
               int z = 0;

               for (Object object4 : iterable4) {
                  int bh = z++;
                  boolean bl5 = false;
                  if (bh < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int bo = bh;
                  IItemStack iItemStack5 = (IItemStack)object4;
                  int bu = bo;
                  int by = 0;
                  if (iItemStack5 != null) {
                     IItem iItem7 = iItemStack5.getItem();
                     if (iItem7 == null) {
                        Intrinsics.throwNpe();
                     }

                     IItem iItem4 = iItem7;
                     if (MinecraftInstance.classProvider.isItemAppleGold(iItem4) && !StringsKt.equals(this.type(bu), "Gapple", true)) {
                        boolean bl16;
                        label433: {
                           if (!ItemUtils.isStackEmpty(var2)) {
                              IItem iItem10;
                              if (var2 != null) {
                                 iItem10 = var2.getItem();
                                 {}
                              } else {
                                 iItem10 = null;
                              }

                              if (MinecraftInstance.classProvider.isItemAppleGold(iItem10)) {
                                 bl16 = false;
                                 break label433;
                              }
                           }

                           bl16 = true;
                           {}
                        }

                        boolean bl11 = bl16;
                        Integer integer6;
                        if (bl11) {
                           integer6 = bu;
                           {}
                        } else {
                           integer6 = null;
                        }

                        return integer6;
                     }
                  }

                  {}
               }

               {}
            }

            return null;
         case "pickaxe":
            

            {}
            break;
         case "axe":
            

            {}
            break;
         case "bow":
            {
               {}

               IItem iItem8;
               if (var2 != null) {
                  iItem8 = var2.getItem();
                  {}
               } else {
                  iItem8 = null;
               }

               int cd;
               if (MinecraftInstance.classProvider.isItemBow(iItem8)) {
                  cd = var1;
                  {}
               } else {
                  cd = -1;
               }

               i = cd;
               int ce;
               if (i != -1) {
                  ce = ItemUtils.getEnchantment(var2, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER));
                  {}
               } else {
                  ce = 0;
               }

               int t = ce;
               Iterable iterable5 = iEntityPlayerSP.getInventory().getMainInventory();
               int ba = 0;
               int bc = 0;

               for (Object object5 : iterable5) {
                  int bm = bc++;
                  boolean bl6 = false;
                  if (bm < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int bs = bm;
                  IItemStack iItemStack6 = (IItemStack)object5;
                  int bz = bs;
                  int cb = 0;
                  if (iItemStack6 != null) {
                     iItem8 = iItemStack6.getItem();
                     {}
                  } else {
                     iItem8 = null;
                  }

                  if (MinecraftInstance.classProvider.isItemBow(iItem8) && !StringsKt.equals(this.type(bz), string, true)) {
                     if (i == -1) {
                        i = bz;
                        {}
                     } else {
                        int p = ItemUtils.getEnchantment(iItemStack6, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER));
                        if (ItemUtils.getEnchantment(iItemStack6, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.POWER)) > t) {
                           i = bz;
                           t = p;
                        }
                     }
                  }

                  {}
               }

               Integer integer4;
               if (i != -1) {
                  integer4 = i;
                  {}
               } else {
                  integer4 = null;
               }

               return integer4;
            }

            
         case "food":
            {
               {}

               Iterable iterable3 = iEntityPlayerSP.getInventory().getMainInventory();
               int s = 0;
               int y = 0;

               for (Object object3 : iterable3) {
                  int bg = y++;
                  boolean bl4 = false;
                  if (bg < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int bk = bg;
                  IItemStack iItemStack4 = (IItemStack)object3;
                  int br = bk;
                  int bx = 0;
                  if (iItemStack4 != null) {
                     IItem iItem3 = iItemStack4.getItem();
                     if (MinecraftInstance.classProvider.isItemFood(iItem3)
                        && !MinecraftInstance.classProvider.isItemAppleGold(iItem3)
                        && !StringsKt.equals(this.type(br), "Food", true)) {
                        boolean bl15;
                        if (!ItemUtils.isStackEmpty(var2) && MinecraftInstance.classProvider.isItemFood(iItem3)) {
                           bl15 = false;
                        } else {
                           bl15 = true;
                           {}
                        }

                        boolean bl10 = bl15;
                        Integer integer3;
                        if (bl10) {
                           integer3 = br;
                           {}
                        } else {
                           integer3 = null;
                        }

                        return integer3;
                     }
                  }

                  {}
               }

               {}
            }

            return null;
         case "block":
            {
               {}

               Iterable iterable2 = iEntityPlayerSP.getInventory().getMainInventory();
               int r = 0;
               int x = 0;

               for (Object object2 : iterable2) {
                  int bf = x++;
                  boolean bl3 = false;
                  if (bf < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int bj = bf;
                  IItemStack iItemStack3 = (IItemStack)object2;
                  int bq = bj;
                  int bw = 0;
                  if (iItemStack3 != null) {
                     IItem iItem6 = iItemStack3.getItem();
                     if (iItem6 == null) {
                        Intrinsics.throwNpe();
                     }

                     IItem iItem2 = iItem6;
                     if (MinecraftInstance.classProvider.isItemBlock(iItem2)
                        && !InventoryUtils.BLOCK_BLACKLIST.contains(iItem2.asItemBlock().getBlock())
                        && !StringsKt.equals(this.type(bq), "Block", true)) {
                        boolean bl14;
                        if (!ItemUtils.isStackEmpty(var2) && MinecraftInstance.classProvider.isItemBlock(iItem2)) {
                           bl14 = false;
                        } else {
                           bl14 = true;
                           {}
                        }

                        boolean bl9 = bl14;
                        Integer integer2;
                        if (bl9) {
                           integer2 = bq;
                           {}
                        } else {
                           integer2 = null;
                        }

                        return integer2;
                     }
                  }

                  {}
               }

               {}
            }

            return null;
         case "pearl":
            {
               {}

               Iterable iterable1 = iEntityPlayerSP.getInventory().getMainInventory();
               int q = 0;
               int w = 0;

               for (Object object1 : iterable1) {
                  int be = w++;
                  boolean bl2 = false;
                  if (be < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int bi = be;
                  IItemStack iItemStack2 = (IItemStack)object1;
                  int bp = bi;
                  int bv = 0;
                  if (iItemStack2 != null) {
                     IItem iItem1 = iItemStack2.getItem();
                     if (MinecraftInstance.classProvider.isItemEnderPearl(iItem1) && !StringsKt.equals(this.type(bp), "Pearl", true)) {
                        boolean bl13;
                        label379: {
                           if (!ItemUtils.isStackEmpty(var2)) {
                              IItem iItem11;
                              if (var2 != null) {
                                 iItem11 = var2.getItem();
                                 {}
                              } else {
                                 iItem11 = null;
                              }

                              if (MinecraftInstance.classProvider.isItemEnderPearl(iItem11)) {
                                 bl13 = false;
                                 break label379;
                              }
                           }

                           bl13 = true;
                           {}
                        }

                        boolean bl8 = bl13;
                        Integer integer1;
                        if (bl8) {
                           integer1 = bp;
                           {}
                        } else {
                           integer1 = null;
                        }

                        return integer1;
                     }
                  }

                  {}
               }

               {}
            }

            return null;
         case "sword":
            

            {}
            break;
         case "water":
            {
               {}

               Iterable iterable = iEntityPlayerSP.getInventory().getMainInventory();
               int j = 0;
               int k = 0;

               for (Object object : iterable) {
                  int l = k++;
                  boolean bl = false;
                  if (l < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  int m = l;
                  IItemStack iItemStack = (IItemStack)object;
                  int n = m;
                  int o = 0;
                  if (iItemStack != null) {
                     IItem iItem5 = iItemStack.getItem();
                     if (iItem5 == null) {
                        Intrinsics.throwNpe();
                     }

                     IItem iItem = iItem5;
                     if (MinecraftInstance.classProvider.isItemBucket(iItem)
                        && Intrinsics.areEqual(iItem.asItemBucket().isFull(), MinecraftInstance.classProvider.getBlockEnum(BlockType.FLOWING_WATER))
                        && !StringsKt.equals(this.type(n), "Water", true)) {
                        boolean bl12;
                        if (!ItemUtils.isStackEmpty(var2)
                           && MinecraftInstance.classProvider.isItemBucket(iItem)
                           && !(
                              Intrinsics.areEqual(iItem.asItemBucket().isFull(), MinecraftInstance.classProvider.getBlockEnum(BlockType.FLOWING_WATER)) ^ true
                           )) {
                           bl12 = false;
                        } else {
                           bl12 = true;
                           {}
                        }

                        boolean bl1 = bl12;
                        Integer integer;
                        if (bl1) {
                           integer = n;
                           {}
                        } else {
                           integer = null;
                        }

                        return integer;
                     }
                  }

                  {}
               }

               {}
            }

            return null;
         default:
            return null;
      }

      Function1 function11;
      if (StringsKt.equals(string, "Sword", true)) {
         function11 = InvManager$findBetterItem$Recovered1.INSTANCE;
         {}
      } else if (StringsKt.equals(string, "Pickaxe", true)) {
         function11 = InvManager$findBetterItem$Recovered3.INSTANCE;
         {}
      } else {
         if (!StringsKt.equals(string, "Axe", true)) {
            return null;
         }

         function11 = InvManager$findBetterItem$Recovered2.INSTANCE;
         {}
      }

      Function1 function1 = function11;
      IItem iItem9;
      if (var2 != null) {
         iItem9 = var2.getItem();
         {}
      } else {
         iItem9 = null;
      }

      int cf;
      if ((Boolean)function1.invoke(iItem9)) {
         cf = var1;
         {}
      } else {
         cf = -1;
      }

      int u = cf;
      Iterable iterable6 = iEntityPlayerSP.getInventory().getMainInventory();
      int bb = 0;
      int bd = 0;

      for (Object object6 : iterable6) {
         int bn = bd++;
         boolean bl7 = false;
         if (bn < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         int bt = bn;
         IItemStack iItemStack7 = (IItemStack)object6;
         int ca = bt;
         int cc = 0;
         if (iItemStack7 != null && (Boolean)function1.invoke(iItemStack7.getItem()) && !StringsKt.equals(this.type(ca), string, true)) {
            if (u == -1) {
               u = ca;
               {}
            } else {
               IAttributeModifier iAttributeModifier = (IAttributeModifier)CollectionsKt.firstOrNull(iItemStack7.getAttributeModifier("generic.attackDamage"));
               double f;
               if (iAttributeModifier != null) {
                  f = iAttributeModifier.getAmount();
                  {}
               } else {
                  f = 0.0;
               }

               double e = f + 1.25 * ItemUtils.getEnchantment(iItemStack7, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));
               IItemStack iItemStack8 = iEntityPlayerSP.getInventory().getStackInSlot(u);
               if (iItemStack8 == null) {
                  {}
                  continue;
               }

               {}

               IItemStack iItemStack1 = iItemStack8;
               IAttributeModifier iAttributeModifier1 = (IAttributeModifier)CollectionsKt.firstOrNull(iItemStack1.getAttributeModifier("generic.attackDamage"));
               double g;
               if (iAttributeModifier1 != null) {
                  g = iAttributeModifier1.getAmount();
                  {}
               } else {
                  g = 0.0;
               }

               double d = g + 1.25 * ItemUtils.getEnchantment(iItemStack1, MinecraftInstance.classProvider.getEnchantmentEnum(EnchantmentType.SHARPNESS));
               if (WOmOQlOnPaA(d, e) < 0) {
                  u = ca;
               }
            }
         }

         {}
      }

      Integer integer5;
      if (u == -1 && u != var1) {
         integer5 = null;
      } else {
         integer5 = u;
         {}
      }

      return integer5;
   }

   public final Map items(int var1, int var2) {
      int i = 0;
      Map map = new LinkedHashMap();
      i = var2 - 1;
      int j = var1;
      if (i >= j) {
         while (true) {
            label53: {
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP != null) {
                  IContainer iContainer = iEntityPlayerSP.getInventoryContainer();
                  if (iContainer != null) {
                     ISlot iSlot = iContainer.getSlot(i);
                     if (iSlot != null) {
                        IItemStack iItemStack1 = iSlot.getStack();
                        if (iItemStack1 != null) {
                           {}

                           IItemStack iItemStack = iItemStack1;
                           if (ItemUtils.isStackEmpty(iItemStack)) {
                              {}
                           } else {
                              int k = i;
                              if (36 > k) {
                                 {}
                              } else if (44 >= k && StringsKt.equals(this.type(i), "Ignore", true)) {
                                 {}
                                 break label53;
                              }

                              if (tTiqbJOFQX(System.currentTimeMillis() - iItemStack.getItemDelay(), ((Number)this.itemDelayValue.get()).longValue()) >= 0) {
                                 map.put(i, iItemStack);
                              }
                           }
                           break label53;
                        }
                     }
                  }
               }

               {}
            }

            if (i == j) {
               break;
            }

            i--;
            {}
         }
      }

      return map;
   }

   public final String type(int var1) {
      String string;
      switch (var1) {
         case 0:
            string = (String)this.sortSlot1Value.get();
            {}
            break;
         case 1:
            string = (String)this.sortSlot2Value.get();
            {}
            break;
         case 2:
            string = (String)this.sortSlot3Value.get();
            {}
            break;
         case 3:
            string = (String)this.sortSlot4Value.get();
            {}
            break;
         case 4:
            string = (String)this.sortSlot5Value.get();
            {}
            break;
         case 5:
            string = (String)this.sortSlot6Value.get();
            {}
            break;
         case 6:
            string = (String)this.sortSlot7Value.get();
            {}
            break;
         case 7:
            string = (String)this.sortSlot8Value.get();
            {}
            break;
         case 8:
            string = (String)this.sortSlot9Value.get();
            {}
            break;
         default:
            string = "";
      }

      return string;
   }

   private static int jxpHebRZZRsg(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int WOmOQlOnPaA(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int tTiqbJOFQX(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

    public static java.util.Map items$default(InvManager receiver, int start, int end, int mask, Object marker) {
        if ((mask & 1) != 0) start = 0;
        if ((mask & 2) != 0) end = 45;
        return receiver.items(start, end);
    }
}
