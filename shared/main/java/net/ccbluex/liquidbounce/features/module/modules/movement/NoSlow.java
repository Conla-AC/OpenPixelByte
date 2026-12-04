/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.INetHandlerPlayServer
 *  net.minecraft.network.play.client.CPacketPlayer
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.SlowDownEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.PacketUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.CPacketPlayer;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="NoSlow", description="Cancels slowness effects caused by soulsand and using items.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$H\u0007J\u0010\u0010%\u001a\u00020!2\u0006\u0010#\u001a\u00020&H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/NoSlow;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "msTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "nextTemp", "", "packet", "", "packetBuf", "Ljava/util/LinkedList;", "Lnet/minecraft/network/Packet;", "Lnet/minecraft/network/play/INetHandlerPlayServer;", "pendingFlagApplyPacket", "sendBuf", "soulsandValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "getSoulsandValue", "()Lnet/ccbluex/liquidbounce/value/BoolValue;", "tag", "", "getTag", "()Ljava/lang/String;", "timer", "waitC03", "getMultiplier", "", "item", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItem;", "isForward", "onDisable", "", "onMotion", "event", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "onSlowDown", "Lnet/ccbluex/liquidbounce/event/SlowDownEvent;", "LiquidBounce"})
public final class NoSlow
extends Module {
    public final ListValue modeValue = new ListValue("PacketMode", new String[]{"Hyt-Normal", "Hyt-Fast", "Hyt-Legit"}, "Hyt-Legit");
    @NotNull
    public final BoolValue soulsandValue = new BoolValue("Soulsand", true);
    public final MSTimer timer = new MSTimer();
    public boolean pendingFlagApplyPacket;
    public final MSTimer msTimer = new MSTimer();
    public boolean sendBuf;
    public LinkedList<Packet<INetHandlerPlayServer>> packetBuf = new LinkedList();
    public boolean nextTemp;
    public boolean waitC03;
    public int packet;

    @NotNull
    public final BoolValue getSoulsandValue() {
        return this.soulsandValue;
    }

    @Override
    public void onDisable() {
        this.timer.reset();
        this.msTimer.reset();
        this.pendingFlagApplyPacket = false;
        this.sendBuf = false;
        this.packetBuf.clear();
        this.nextTemp = false;
        this.waitC03 = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        block75: {
            block82: {
                block81: {
                    block80: {
                        block76: {
                            block79: {
                                block78: {
                                    block77: {
                                        Intrinsics.checkParameterIsNotNull(motionEvent, "event");
                                        if (!MovementUtils.isMoving()) {
                                            return;
                                        }
                                        String string = (String)this.modeValue.get();
                                        boolean bl = false;
                                        String string2 = string;
                                        if (string2 == null) {
                                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                        }
                                        String string3 = string2.toLowerCase();
                                        Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                                        string = string3;
                                        switch (string) {
                                            case "hyt-normal": {
                                                
                                                {break;}
                                                
                                            }
                                            case "hyt-legit": {
                                                
                                                {}
                                                break block75;
                                            }
                                            case "hyt-fast": {
                                                
                                                {}
                                                break block76;
                                            }
                                        
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 1924524145 || string.hashCode() == -1602642193 || string.hashCode() == -51880346) {
                return;
            }
}
                                        if (motionEvent.getEventState() != EventState.PRE) break block77;
                                        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                        if (iEntityPlayerSP == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        if (iEntityPlayerSP.getItemInUse() == null) break block77;
                                        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                                        if (iEntityPlayerSP2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        IItemStack iItemStack = iEntityPlayerSP2.getItemInUse();
                                        if (iItemStack == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        if (iItemStack.getItem() == null) break block77;
                                        IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                                        if (iEntityPlayerSP3 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        if (iEntityPlayerSP3.isBlocking()) break block77;
                                        IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                                        if (iEntityPlayerSP4 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        IItemStack iItemStack2 = iEntityPlayerSP4.getHeldItem();
                                        if (iItemStack2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        if (MinecraftInstance.classProvider.isItemFood(iItemStack2.getItem())) break block78;
                                    }
                                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
                                    if (iItemStack == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (!MinecraftInstance.classProvider.isItemPotion(iItemStack.getItem())) break block79;
                                }
                                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (iEntityPlayerSP.getOnGround()) {
                                    IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP5 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (iEntityPlayerSP5.isUsingItem()) {
                                        IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                                        if (iEntityPlayerSP6 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        if (iEntityPlayerSP6.getItemInUseCount() >= 1) {
                                            IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                            if (iEntityPlayerSP7 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            if (iEntityPlayerSP7.getSprinting()) {
                                                IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                                                if (iEntityPlayerSP8 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                if (!iEntityPlayerSP8.getOnGround()) {
                                                    IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                                                    if (iEntityPlayerSP9 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    iEntityPlayerSP9.setSprinting(false);
                                                }
                                            }
                                            IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
                                            if (iEntityPlayerSP10 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            if (iEntityPlayerSP10.getTicksExisted() % 2 == 0) {
                                                IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                                                if (iEntityPlayerSP11 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                iEntityPlayerSP11.setSprinting(false);
                                                if (null == null) return;
                                                return;
                                            }
                                            IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
                                            if (iEntityPlayerSP12 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            iEntityPlayerSP12.setSprinting(true);
                                            return;
                                        }
                                    }
                                }
                            }
                            if (motionEvent.getEventState() != EventState.PRE) return;
                            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP == null) {
                                Intrinsics.throwNpe();
                            }
                            IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
                            if (iItemStack == null) {
                                Intrinsics.throwNpe();
                            }
                            if (!MinecraftInstance.classProvider.isItemSword(iItemStack.getItem())) return;
                            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM, WBlockPos.Companion.getORIGIN(), MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                            IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP13 == null) {
                                Intrinsics.throwNpe();
                            }
                            IItemStack iItemStack3 = iEntityPlayerSP13.getInventory().getCurrentItemInHand();
                            if (iItemStack3 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.item.IItemStack");
                            }
                            iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(iItemStack3));
                            if (null == null) return;
                            return;
                        }
                        if (motionEvent.getEventState() != EventState.PRE) break block80;
                        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP == null) {
                            Intrinsics.throwNpe();
                        }
                        if (iEntityPlayerSP.getItemInUse() == null) break block80;
                        IEntityPlayerSP iEntityPlayerSP14 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP14 == null) {
                            Intrinsics.throwNpe();
                        }
                        IItemStack iItemStack = iEntityPlayerSP14.getItemInUse();
                        if (iItemStack == null) {
                            Intrinsics.throwNpe();
                        }
                        if (iItemStack.getItem() == null) break block80;
                        IEntityPlayerSP iEntityPlayerSP15 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP15 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (iEntityPlayerSP15.isBlocking()) break block80;
                        IEntityPlayerSP iEntityPlayerSP16 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP16 == null) {
                            Intrinsics.throwNpe();
                        }
                        IItemStack iItemStack4 = iEntityPlayerSP16.getHeldItem();
                        if (iItemStack4 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (MinecraftInstance.classProvider.isItemFood(iItemStack4.getItem())) break block81;
                    }
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
                    if (iItemStack == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!MinecraftInstance.classProvider.isItemPotion(iItemStack.getItem())) break block82;
                }
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP.isUsingItem()) {
                    IEntityPlayerSP iEntityPlayerSP17 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP17 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP17.getItemInUseCount() >= 1) {
                        IEntityPlayerSP iEntityPlayerSP18 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP18 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (iEntityPlayerSP18.getSprinting()) {
                            IEntityPlayerSP iEntityPlayerSP19 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP19 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (!iEntityPlayerSP19.getOnGround()) {
                                IEntityPlayerSP iEntityPlayerSP20 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP20 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP20.setSprinting(false);
                            }
                        }
                        if (this.packet != 16) {
                            IEntityPlayerSP iEntityPlayerSP21 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP21 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (iEntityPlayerSP21.getTicksExisted() % 2 == 0) {
                                IEntityPlayerSP iEntityPlayerSP22 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP22 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP22.setSprinting(false);
                                MinecraftInstance.mc.getTimer().setTimerSpeed(0.33f);
                                {}
                            } else {
                                IEntityPlayerSP iEntityPlayerSP23 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP23 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP23.setSprinting(true);
                                MinecraftInstance.mc.getTimer().setTimerSpeed(0.9f);
                            }
                            PacketUtils.sendPacketNoEvent((Packet<INetHandlerPlayServer>)((Packet)new CPacketPlayer(true)));
                            return;
                        }
                    }
                }
            }
            if (motionEvent.getEventState() != EventState.PRE) return;
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
            if (iItemStack == null) {
                Intrinsics.throwNpe();
            }
            if (!MinecraftInstance.classProvider.isItemSword(iItemStack.getItem())) return;
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM, WBlockPos.Companion.getORIGIN(), MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP iEntityPlayerSP24 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP24 == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack5 = iEntityPlayerSP24.getInventory().getCurrentItemInHand();
            if (iItemStack5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.item.IItemStack");
            }
            iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(iItemStack5));
            if ("   ".length() != 0) return;
            return;
        }
        if (motionEvent.getEventState() != EventState.PRE) return;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        if (!MinecraftInstance.classProvider.isItemSword(iItemStack.getItem())) return;
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM, WBlockPos.Companion.getORIGIN(), MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP iEntityPlayerSP25 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP25 == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack6 = iEntityPlayerSP25.getInventory().getCurrentItemInHand();
        if (iItemStack6 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.item.IItemStack");
        }
        iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(iItemStack6));
        if ("   ".length() >= 0) return;
        return;
    }

    @EventTarget
    public final void onSlowDown(@NotNull SlowDownEvent slowDownEvent) {
        IItem iItem;
        Intrinsics.checkParameterIsNotNull(slowDownEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
        if (iItemStack != null) {
            iItem = iItemStack.getItem();
            {}
        } else {
            iItem = null;
        }
        IItem iItem2 = iItem;
        slowDownEvent.setForward(this.getMultiplier(iItem2, true));
        slowDownEvent.setStrafe(this.getMultiplier(iItem2, false));
    }

    public final float getMultiplier(IItem iItem, boolean bl) {
        float f;
        if (Intrinsics.areEqual((String)this.modeValue.get(), "Hyt-Legit")) {
            float f2;
            if (MinecraftInstance.classProvider.isItemSword(iItem)) {
                if (bl) {
                    f2 = 1.0f;
                    {}
                } else {
                    f2 = 1.0f;
                    {}
                }
            } else {
                f2 = 0.2f;
            }
            return f2;
        }
        if (Intrinsics.areEqual((String)this.modeValue.get(), "Hyt-Normal")) {
            float f3;
            if (MinecraftInstance.classProvider.isItemSword(iItem)) {
                if (bl) {
                    f3 = 1.0f;
                    {}
                } else {
                    f3 = 1.0f;
                    {}
                }
            } else {
                f3 = 0.6f;
            }
            return f3;
        }
        if (Intrinsics.areEqual((String)this.modeValue.get(), "Hyt-Fast")) {
            float f4;
            if (MinecraftInstance.classProvider.isItemSword(iItem)) {
                if (bl) {
                    f4 = 1.0f;
                    {}
                } else {
                    f4 = 1.0f;
                    {}
                }
            } else {
                f4 = 0.79f;
            }
            return f4;
        }
        if (MinecraftInstance.classProvider.isItemSword(iItem)) {
            if (bl) {
                f = 1.0f;
                {}
            } else {
                f = 1.0f;
                {}
            }
        } else {
            f = 0.0f;
        }
        return f;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }
}

