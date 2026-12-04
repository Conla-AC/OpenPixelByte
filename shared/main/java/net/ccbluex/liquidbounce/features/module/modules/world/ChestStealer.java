/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.client.CPacketClickWindow
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.world;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiChest;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IIInventory;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.player.InvManager;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.item.ItemUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketClickWindow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="ChestStealer", description="Automatically steals all items from a chest.", category=ModuleCategory.WORLD)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(H\u0007J\u0010\u0010)\u001a\u00020\"2\u0006\u0010'\u001a\u00020*H\u0003J\u0012\u0010+\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010,H\u0007J\u001b\u0010-\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u000201H\u0082\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/world/ChestStealer;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "autoCloseMaxDelayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "autoCloseMinDelayValue", "autoCloseTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "autoCloseValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "chestTitleValue", "closeOnFullValue", "contentReceived", "", "delayOnFirstValue", "delayTimer", "fullInventory", "", "getFullInventory", "()Z", "maxDelayValue", "minDelayValue", "nextCloseDelay", "", "nextDelay", "noCompassValue", "onlyItemsValue", "onlyground", "onlynomove", "takeRandomizedValue", "isEmpty", "chest", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/inventory/IGuiChest;", "move", "", "screen", "slot", "Lnet/ccbluex/liquidbounce/api/minecraft/inventory/ISlot;", "onMotion", "event", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onRender3D", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "shouldTake", "stack", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "InvManager", "Lnet/ccbluex/liquidbounce/features/module/modules/player/InvManager;", "LiquidBounce"})
public final class ChestStealer
extends Module {
    public final IntegerValue maxDelayValue = new IntegerValue("MaxDelay", 200, 0, 400){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)minDelayValue.get()).intValue();
            if (n3 > n2) {
                this.set(n3);
            }
            nextDelay = TimeUtils.randomDelay(((Number)minDelayValue.get()).intValue(), ((Number)this.get()).intValue());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final IntegerValue minDelayValue = new IntegerValue("MinDelay", 150, 0, 400){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)maxDelayValue.get()).intValue();
            if (n3 < n2) {
                this.set(n3);
            }
            nextDelay = TimeUtils.randomDelay(((Number)this.get()).intValue(), ((Number)maxDelayValue.get()).intValue());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final BoolValue delayOnFirstValue = new BoolValue("DelayOnFirst", false);
    public final BoolValue takeRandomizedValue = new BoolValue("TakeRandomized", false);
    public final BoolValue onlyItemsValue = new BoolValue("OnlyItems", false);
    public final BoolValue onlyground = new BoolValue("OnlyGround", true);
    public final BoolValue onlynomove = new BoolValue("OnlyNomove", false);
    public final BoolValue noCompassValue = new BoolValue("NoCompass", false);
    public final BoolValue autoCloseValue = new BoolValue("AutoClose", true);
    public final IntegerValue autoCloseMaxDelayValue = new IntegerValue("AutoCloseMaxDelay", 0, 0, 400){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)autoCloseMinDelayValue.get()).intValue();
            if (n3 > n2) {
                this.set(n3);
            }
            nextCloseDelay = TimeUtils.randomDelay(((Number)autoCloseMinDelayValue.get()).intValue(), ((Number)this.get()).intValue());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final IntegerValue autoCloseMinDelayValue = new IntegerValue("AutoCloseMinDelay", 0, 0, 400){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)autoCloseMaxDelayValue.get()).intValue();
            if (n3 < n2) {
                this.set(n3);
            }
            nextCloseDelay = TimeUtils.randomDelay(((Number)this.get()).intValue(), ((Number)autoCloseMaxDelayValue.get()).intValue());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final BoolValue closeOnFullValue = new BoolValue("CloseOnFull", true);
    public final BoolValue chestTitleValue = new BoolValue("ChestTitle", false);
    public final MSTimer delayTimer = new MSTimer();
    public long nextDelay = TimeUtils.randomDelay(((Number)this.minDelayValue.get()).intValue(), ((Number)this.maxDelayValue.get()).intValue());
    public final MSTimer autoCloseTimer = new MSTimer();
    public long nextCloseDelay = TimeUtils.randomDelay(((Number)this.autoCloseMinDelayValue.get()).intValue(), ((Number)this.autoCloseMaxDelayValue.get()).intValue());
    public int contentReceived;

    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        IGuiChest iGuiChest;
        IEntityPlayerSP iEntityPlayerSP;
        block32: {
            block33: {
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                iEntityPlayerSP = iEntityPlayerSP2;
                if (!MinecraftInstance.classProvider.isGuiChest(MinecraftInstance.mc.getCurrentScreen()) || MinecraftInstance.mc.getCurrentScreen() == null) {
                    if (((Boolean)this.delayOnFirstValue.get()).booleanValue()) {
                        this.delayTimer.reset();
                    }
                    this.autoCloseTimer.reset();
                    return;
                }
                if (!this.delayTimer.hasTimePassed(this.nextDelay)) {
                    this.autoCloseTimer.reset();
                    return;
                }
                IGuiScreen iGuiScreen = MinecraftInstance.mc.getCurrentScreen();
                if (iGuiScreen == null) {
                    Intrinsics.throwNpe();
                }
                iGuiChest = iGuiScreen.asGuiChest();
                if (((Boolean)this.noCompassValue.get()).booleanValue()) {
                    String string;
                    Object object = iEntityPlayerSP.getInventory().getCurrentItemInHand();
                    if (object != null && (object = ((IItemStack)object).getItem()) != null) {
                        string = ((net.ccbluex.liquidbounce.api.minecraft.item.IItem)object).getUnlocalizedName();
                        {}
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, "item.compass")) {
                        return;
                    }
                }
                if (!((Boolean)this.chestTitleValue.get()).booleanValue()) break block32;
                if (iGuiChest.getLowerChestInventory() == null) break block33;
                IIInventory iIInventory = iGuiChest.getLowerChestInventory();
                if (iIInventory == null) {
                    Intrinsics.throwNpe();
                }
                CharSequence charSequence = iIInventory.getName();
                IItem iItem = MinecraftInstance.functions.getObjectFromItemRegistry(MinecraftInstance.classProvider.createResourceLocation("\u81ea\u52a8\u62ff\u7bb1\u5b50\u4e2d..."));
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                if (StringsKt.contains$default(charSequence, MinecraftInstance.classProvider.createItemStack(iItem).getDisplayName(), false, 2, null)) break block32;
            }
            return;
        }
        Module module = LiquidBounce.INSTANCE.getModuleManager().get(InvManager.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.player.InvManager");
        }
        InvManager invManager = (InvManager)module;
        if (!(this.isEmpty(iGuiChest) || ((Boolean)this.closeOnFullValue.get()).booleanValue() && this.getFullInventory())) {
            this.autoCloseTimer.reset();
            if (((Boolean)this.takeRandomizedValue.get()).booleanValue()) {
                boolean bl;
                do {
                    Object object;
                    int n = 0;
                    List list = new ArrayList();
                    int n2 = iGuiChest.getInventoryRows() * 9;
                    for (n = 0; n < n2; ++n) {
                        IItemStack iItemStack;
                        IContainer iContainer = iGuiChest.getInventorySlots();
                        if (iContainer == null) {
                            Intrinsics.throwNpe();
                        }
                        if ((iItemStack = ((net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot)(object = iContainer.getSlot(n))).getStack()) == null || ((Boolean)this.onlyItemsValue.get()).booleanValue() && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem()) || invManager.getState() && !invManager.isUseful(iItemStack, -1)) continue;
                        list.add(object);
                        if (-" ".length() < 0) continue;
                        return;
                    }
                    n = Random.Default.nextInt(list.size());
                    ISlot iSlot = (ISlot)list.get(n);
                    this.move(iGuiChest, iSlot);
                    if (!this.delayTimer.hasTimePassed(this.nextDelay)) break;
                    object = list;
                    boolean bl2 = false;
                    if (!((java.util.List)object).isEmpty()) {
                        bl = true;
                        if ("  ".length() >= " ".length()) continue;
                        return;
                    }
                    bl = false;
                } while (bl);
                return;
            }
            int n = iGuiChest.getInventoryRows() * 9;
            for (int i = 0; i < n; ++i) {
                boolean bl;
                IContainer iContainer = iGuiChest.getInventorySlots();
                if (iContainer == null) {
                    Intrinsics.throwNpe();
                }
                ISlot iSlot = iContainer.getSlot(i);
                IItemStack iItemStack = iSlot.getStack();
                if (!this.delayTimer.hasTimePassed(this.nextDelay)) continue;
                ChestStealer chestStealer = this;
                boolean bl3 = false;
                if (!(iItemStack == null || ItemUtils.isStackEmpty(iItemStack) || ((Boolean)chestStealer.onlyItemsValue.get()).booleanValue() && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem()) || invManager.getState() && !invManager.isUseful(iItemStack, -1))) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                if (!bl) continue;
                this.move(iGuiChest, iSlot);
                if ((0x12 & (0x12 ^ -" ".length())) >= 0) continue;
                return;
            }
        } else if (((Boolean)this.autoCloseValue.get()).booleanValue()) {
            IContainer iContainer = iGuiChest.getInventorySlots();
            if (iContainer == null) {
                Intrinsics.throwNpe();
            }
            if (iContainer.getWindowId() == this.contentReceived && this.autoCloseTimer.hasTimePassed(this.nextCloseDelay)) {
                iEntityPlayerSP.closeScreen();
                this.nextCloseDelay = TimeUtils.randomDelay(((Number)this.autoCloseMinDelayValue.get()).intValue(), ((Number)this.autoCloseMaxDelayValue.get()).intValue());
            }
        }
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "event");
        if (((Boolean)this.onlyground.get()).booleanValue()) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (!iEntityPlayerSP.getOnGround()) {
                return;
            }
        }
        if (((Boolean)this.onlynomove.get()).booleanValue() && MovementUtils.isMoving()) {
            return;
        }
    }

    @EventTarget
    public final void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (MinecraftInstance.classProvider.isSPacketWindowItems(iPacket)) {
            this.contentReceived = iPacket.asSPacketWindowItems().getWindowId();
        }
    }

    public final boolean shouldTake(IItemStack iItemStack, InvManager invManager) {
        boolean bl;
        int n = 0;
        if (!(iItemStack == null || ItemUtils.isStackEmpty(iItemStack) || ((Boolean)this.onlyItemsValue.get()).booleanValue() && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem()) || invManager.getState() && !invManager.isUseful(iItemStack, -1))) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public final void move(IGuiChest iGuiChest, ISlot iSlot) {
        Minecraft minecraft = MinecraftInstance.mc2;
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "mc2");
        NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(netHandlerPlayClient, "mc2.connection!!");
        NetworkManager networkManager = netHandlerPlayClient.func_147298_b();
        IContainer iContainer = iGuiChest.getInventorySlots();
        if (iContainer == null) {
            Intrinsics.throwNpe();
        }
        int n = iContainer.getWindowId();
        int n2 = iSlot.getSlotNumber();
        IItemStack iItemStack = iSlot.getStack();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack2 = iItemStack;
        ClickType clickType = ClickType.QUICK_MOVE;
        int n3 = 0;
        int n4 = n2;
        int n5 = n;
        NetworkManager networkManager2 = networkManager;
        boolean bl = false;
        IItemStack iItemStack3 = iItemStack2;
        if (iItemStack3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ItemStackImpl");
        }
        ItemStack itemStack = ((ItemStackImpl)iItemStack3).getWrapped();
        short s = 0;
        ItemStack itemStack2 = itemStack;
        ClickType clickType2 = clickType;
        int n6 = n3;
        int n7 = n4;
        int n8 = n5;
        networkManager2.func_179290_a((Packet)new CPacketClickWindow(n8, n7, n6, clickType2, itemStack2, s));
        this.delayTimer.reset();
        this.nextDelay = TimeUtils.randomDelay(((Number)this.minDelayValue.get()).intValue(), ((Number)this.maxDelayValue.get()).intValue());
    }

    public final boolean isEmpty(IGuiChest iGuiChest) {
        Module module = LiquidBounce.INSTANCE.getModuleManager().get(InvManager.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.player.InvManager");
        }
        InvManager invManager = (InvManager)module;
        int n = iGuiChest.getInventoryRows() * 9;
        for (int i = 0; i < n; ++i) {
            boolean bl;
            IContainer iContainer = iGuiChest.getInventorySlots();
            if (iContainer == null) {
                Intrinsics.throwNpe();
            }
            ISlot iSlot = iContainer.getSlot(i);
            IItemStack iItemStack = iSlot.getStack();
            ChestStealer chestStealer = this;
            boolean bl2 = false;
            if (!(iItemStack == null || ItemUtils.isStackEmpty(iItemStack) || ((Boolean)chestStealer.onlyItemsValue.get()).booleanValue() && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem()) || invManager.getState() && !invManager.isUseful(iItemStack, -1))) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            if (!bl) continue;
            return false;
        }
        return true;
    }

    public final boolean getFullInventory() {
        boolean bl;
        block8: {
            Object object = MinecraftInstance.mc.getThePlayer();
            if (object != null && (object = ((IEntityPlayerSP)object).getInventory()) != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer)object).getMainInventory()) != null) {
                Iterable iterable = (Iterable)object;
                boolean bl2 = false;
                if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                    bl = true;
                    {}
                } else {
                    for (Object t : iterable) {
                        IItemStack iItemStack = (IItemStack)t;
                        boolean bl3 = false;
                        if (!ItemUtils.isStackEmpty(iItemStack)) continue;
                        bl = false;
                        {}
                        break block8;
                    }
                    bl = true;
                    {}
                }
            } else {
                bl = false;
            }
        }
        return bl;
    }

    public static final long access$getNextDelay$p(ChestStealer chestStealer) {
        return chestStealer.nextDelay;
    }

    public static final long access$getNextCloseDelay$p(ChestStealer chestStealer) {
        return chestStealer.nextCloseDelay;
    }
}

