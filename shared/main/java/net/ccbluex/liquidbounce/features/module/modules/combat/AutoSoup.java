/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="AutoSoup", description="Makes you automatically eat soup whenever your health is low.", category=ModuleCategory.COMBAT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/AutoSoup;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "bowlValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "delayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "healthValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "openInventoryValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "simulateInventoryValue", "tag", "", "getTag", "()Ljava/lang/String;", "timer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "onUpdate", "", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class AutoSoup
extends Module {
    public final FloatValue healthValue = new FloatValue("Health", 15.0f, 0.0f, 20.0f);
    public final IntegerValue delayValue = new IntegerValue("Delay", 150, 0, 500);
    public final BoolValue openInventoryValue = new BoolValue("OpenInv", false);
    public final BoolValue simulateInventoryValue = new BoolValue("SimulateInventory", true);
    public final ListValue bowlValue = new ListValue("Bowl", new String[]{"Drop", "Move", "Stay"}, "Drop");
    public final MSTimer timer = new MSTimer();

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(((Number)this.healthValue.get()).floatValue());
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IPacket iPacket;
        IINetHandlerPlayClient iINetHandlerPlayClient;
        int n;
        int n2;
        int n3;
        if (!this.timer.hasTimePassed(((Number)this.delayValue.get()).intValue())) {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        int n4 = InventoryUtils.findItem(36, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.MUSHROOM_STEW));
        if (AutoSoup.DoKpTBTlMUqBgCVgCzSz(iEntityPlayerSP2.getHealth(), ((Number)this.healthValue.get()).floatValue()) <= 0 && n4 != -1) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(n4 - 36));
            IItemStack iItemStack = iEntityPlayerSP2.getInventory().getStackInSlot(n4);
            WEnumHand wEnumHand = WEnumHand.MAIN_HAND;
            IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
            boolean bl = false;
            IPacket iPacket2 = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
            iINetHandlerPlayClient2.addToSendQueue(iPacket2);
            if (StringsKt.equals((String)this.bowlValue.get(), "Drop", true)) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.DROP_ITEM, WBlockPos.Companion.getORIGIN(), MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
            }
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(iEntityPlayerSP2.getInventory().getCurrentItem()));
            this.timer.reset();
            return;
        }
        int n5 = InventoryUtils.findItem(36, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.BOWL));
        if (StringsKt.equals((String)this.bowlValue.get(), "Move", true) && n5 != -1) {
            if (((Boolean)this.openInventoryValue.get()).booleanValue() && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                return;
            }
            n3 = 0;
            n2 = 36;
            for (n = 9; n <= n2; ++n) {
                IItemStack iItemStack = iEntityPlayerSP2.getInventory().getStackInSlot(n);
                if (iItemStack == null) {
                    n3 = 1;
                    if (5 > 0) break;
                    return;
                }
                if (!Intrinsics.areEqual(iItemStack.getItem(), MinecraftInstance.classProvider.getItemEnum(ItemType.BOWL)) || iItemStack.getStackSize() >= 64) continue;
                n3 = 1;
                if (null == null) break;
                return;
            }
            if (n3 != 0) {
                int n6;
                if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen()) && ((Boolean)this.simulateInventoryValue.get()).booleanValue()) {
                    n6 = 1;
                    {}
                } else {
                    n6 = 0;
                }
                if ((n = n6) != 0) {
                    iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                    n2 = 0;
                    IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();
                    IEntityPlayerSP iEntityPlayerSP3 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                    if (iEntityPlayerSP3 == null) {
                        Intrinsics.throwNpe();
                    }
                    iPacket = iClassProvider.createCPacketEntityAction(iEntityPlayerSP3, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                    iINetHandlerPlayClient.addToSendQueue(iPacket);
                }
                MinecraftInstance.mc.getPlayerController().windowClick(0, n5, 0, 1, iEntityPlayerSP2);
            }
        }
        if ((n3 = InventoryUtils.findItem(9, 36, MinecraftInstance.classProvider.getItemEnum(ItemType.MUSHROOM_STEW))) != -1 && InventoryUtils.hasSpaceHotbar()) {
            int n7;
            if (((Boolean)this.openInventoryValue.get()).booleanValue() && !MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                return;
            }
            if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen()) && ((Boolean)this.simulateInventoryValue.get()).booleanValue()) {
                n7 = 1;
                {}
            } else {
                n7 = 0;
            }
            if ((n = n7) != 0) {
                iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                n2 = 0;
                IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();
                IEntityPlayerSP iEntityPlayerSP4 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                if (iEntityPlayerSP4 == null) {
                    Intrinsics.throwNpe();
                }
                iPacket = iClassProvider.createCPacketEntityAction(iEntityPlayerSP4, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                iINetHandlerPlayClient.addToSendQueue(iPacket);
            }
            MinecraftInstance.mc.getPlayerController().windowClick(0, n3, 0, 1, iEntityPlayerSP2);
            if (n != 0) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
            }
            this.timer.reset();
        }
    }

    private static int DoKpTBTlMUqBgCVgCzSz(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

