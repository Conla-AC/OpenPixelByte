/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.CrossVersionUtilsKt;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.item.ArmorComparator;
import net.ccbluex.liquidbounce.utils.item.ArmorPiece;
import net.ccbluex.liquidbounce.utils.item.ItemUtils;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;

@ModuleInfo(name="AutoArmor", description="Automatically equips the best armor in your inventory.", category=ModuleCategory.COMBAT)
public class AutoArmor
extends Module {
    public static final ArmorComparator ARMOR_COMPARATOR = new ArmorComparator();
    public final IntegerValue minDelayValue = new IntegerValue("MinDelay", 100, 0, 400){

        @Override
        public void onChanged(Integer n, Integer n2) {
            int n3 = (Integer)AutoArmor.this.maxDelayValue.get();
            if (n3 < n2) {
                this.set(n3);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final IntegerValue maxDelayValue = new IntegerValue("MaxDelay", 200, 0, 400){

        @Override
        public void onChanged(Integer n, Integer n2) {
            int n3 = (Integer)AutoArmor.this.minDelayValue.get();
            if (n3 > n2) {
                this.set(n3);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final BoolValue invOpenValue = new BoolValue("InvOpen", false);
    public final BoolValue simulateInventory = new BoolValue("SimulateInventory", true);
    public final BoolValue noMoveValue = new BoolValue("NoMove", false);
    public final IntegerValue itemDelayValue = new IntegerValue("ItemDelay", 0, 0, 5000);
    public final BoolValue hotbarValue = new BoolValue("Hotbar", true);
    public long delay;
    public boolean locked = false;

    @EventTarget
    public void onRender3D(Render3DEvent render3DEvent) {
        if (!InventoryUtils.CLICK_TIMER.hasTimePassed(this.delay) || mc.getThePlayer() == null || mc.getThePlayer().getOpenContainer() != null && mc.getThePlayer().getOpenContainer().getWindowId() != 0) {
            return;
        }
        Map<Integer, List<ArmorPiece>> map = IntStream.range(0, 36).filter(n -> {
            boolean bl;
            IItemStack iItemStack = mc.getThePlayer().getInventory().getStackInSlot(n);
            if (iItemStack != null && classProvider.isItemArmor(iItemStack.getItem()) && (n < 9 || AutoArmor.QZlqiLGwnSTqielI(System.currentTimeMillis() - iItemStack.getItemDelay(), ((Integer)this.itemDelayValue.get()).intValue()) >= 0)) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            return bl;
        }).mapToObj(n -> new ArmorPiece(mc.getThePlayer().getInventory().getStackInSlot(n), n)).collect(Collectors.groupingBy(ArmorPiece::getArmorType));
        ArmorPiece[] armorPieceArray = new ArmorPiece[4];
        for (Map.Entry<Integer, List<ArmorPiece>> object : map.entrySet()) {
            armorPieceArray[object.getKey().intValue()] = object.getValue().stream().max(ARMOR_COMPARATOR).orElse(null);
            if ("  ".length() != 0) continue;
            return;
        }
        for (int i = 0; i < 4; ++i) {
            ArmorPiece armorPiece = armorPieceArray[i];
            if (armorPiece == null) {
                if (null == null) continue;
                return;
            }
            int n2 = 3 - i;
            ArmorPiece armorPiece2 = new ArmorPiece(mc.getThePlayer().getInventory().armorItemInSlot(n2), -1);
            if (!ItemUtils.isStackEmpty(armorPiece2.getItemStack()) && classProvider.isItemArmor(armorPiece2.getItemStack().getItem()) && ARMOR_COMPARATOR.compare(armorPiece2, armorPiece) >= 0) continue;
            if (!ItemUtils.isStackEmpty(armorPiece2.getItemStack()) && this.move(8 - (3 - n2), true)) {
                this.locked = true;
                return;
            }
            if (!ItemUtils.isStackEmpty(mc.getThePlayer().getInventory().armorItemInSlot(n2)) || !this.move(armorPiece.getSlot(), false)) continue;
            this.locked = true;
            return;
        }
        this.locked = false;
    }

    public boolean isLocked() {
        boolean bl;
        if (this.getState() && this.locked) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public boolean move(int n, boolean bl) {
        if (!bl && n < 9 && ((Boolean)this.hotbarValue.get()).booleanValue() && !classProvider.isGuiInventory(mc.getCurrentScreen())) {
            mc.getNetHandler().addToSendQueue(classProvider.createCPacketHeldItemChange(n));
            mc.getNetHandler().addToSendQueue(CrossVersionUtilsKt.createUseItemPacket(mc.getThePlayer().getInventoryContainer().getSlot(n).getStack(), WEnumHand.MAIN_HAND));
            mc.getNetHandler().addToSendQueue(classProvider.createCPacketHeldItemChange(mc.getThePlayer().getInventory().getCurrentItem()));
            this.delay = TimeUtils.randomDelay((Integer)this.minDelayValue.get(), (Integer)this.maxDelayValue.get());
            return true;
        }
        if (!(((Boolean)this.noMoveValue.get()).booleanValue() && MovementUtils.isMoving() || ((Boolean)this.invOpenValue.get()).booleanValue() && !classProvider.isGuiInventory(mc.getCurrentScreen()) || n == -1)) {
            boolean bl2;
            boolean bl3;
            boolean bl4;
            if (((Boolean)this.simulateInventory.get()).booleanValue() && !classProvider.isGuiInventory(mc.getCurrentScreen())) {
                bl4 = true;
                {}
            } else {
                bl4 = false;
            }
            if (bl3 = bl4) {
                mc.getNetHandler().addToSendQueue(CrossVersionUtilsKt.createOpenInventoryPacket());
            }
            if (bl2 = bl) {
                for (IItemStack iItemStack : mc.getThePlayer().getInventory().getMainInventory()) {
                    if (ItemUtils.isStackEmpty(iItemStack)) {
                        bl2 = false;
                        if (0 == 0) break;
                        return 0 != 0;
                    }
                    if (4 != 0) continue;
                    return (0x63 & (0x63 ^ -" ".length())) != 0;
                }
            }
            if (bl2) {
                mc.getPlayerController().windowClick(mc.getThePlayer().getInventoryContainer().getWindowId(), n, 1, 4, mc.getThePlayer());
                {}
            } else {
                int n2;
                IPlayerControllerMP iPlayerControllerMP = mc.getPlayerController();
                int n3 = mc.getThePlayer().getInventoryContainer().getWindowId();
                if (bl) {
                    n2 = n;
                    {}
                } else if (n < 9) {
                    n2 = n + 36;
                    {}
                } else {
                    n2 = n;
                }
                iPlayerControllerMP.windowClick(n3, n2, 0, 1, mc.getThePlayer());
            }
            this.delay = TimeUtils.randomDelay((Integer)this.minDelayValue.get(), (Integer)this.maxDelayValue.get());
            if (bl3) {
                mc.getNetHandler().addToSendQueue(classProvider.createCPacketCloseWindow());
            }
            return true;
        }
        return false;
    }

    private static int QZlqiLGwnSTqielI(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }
}

