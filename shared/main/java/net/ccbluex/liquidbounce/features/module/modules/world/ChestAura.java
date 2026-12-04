/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.world;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.player.Blink;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestAura$WhenMappings;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.extensions.BlockExtensionKt;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BlockValue;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="ChestAura", description="Automatically opens chests around you.", category=ModuleCategory.WORLD)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/world/ChestAura;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "chestValue", "Lnet/ccbluex/liquidbounce/value/BlockValue;", "clickedBlocks", "", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "getClickedBlocks", "()Ljava/util/List;", "currentBlock", "delayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "rangeValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "rotationsValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "throughWallsValue", "timer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "visualSwing", "onDisable", "", "onMotion", "event", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "LiquidBounce"})
public final class ChestAura
extends Module {
    public static final FloatValue rangeValue;
    public static final IntegerValue delayValue;
    public static final BoolValue throughWallsValue;
    public static final BoolValue visualSwing;
    public static final BlockValue chestValue;
    public static final BoolValue rotationsValue;
    public static WBlockPos currentBlock;
    public static final MSTimer timer;
    @NotNull
    public static final List<WBlockPos> clickedBlocks;
    public static final ChestAura INSTANCE;

    @NotNull
    public final List<WBlockPos> getClickedBlocks() {
        return clickedBlocks;
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        block49: {
            block48: {
                Intrinsics.checkParameterIsNotNull(motionEvent, "event");
                if (LiquidBounce.INSTANCE.getModuleManager().get(Blink.class).getState()) break block48;
                Module module = LiquidBounce.INSTANCE.getModuleManager().get(KillAura.class);
                if (module == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
                }
                if (!((KillAura)module).isBlockingChestAura()) break block49;
            }
            return;
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IWorldClient iWorldClient2 = iWorldClient;
        switch (ChestAura$WhenMappings.$EnumSwitchMapping$0[motionEvent.getEventState().ordinal()]) {
            case 1: {
                WBlockPos wBlockPos;
                Object map;
                boolean bl;
                Map.Entry<WBlockPos, IBlock> entry;
                Map.Entry<WBlockPos, IBlock> entry2;
                if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                    timer.reset();
                }
                float f = ((Number)rangeValue.get()).floatValue() + 1.0f;
                WVec3 wVec3 = new WVec3(iEntityPlayerSP2.getPosX(), iEntityPlayerSP2.getEntityBoundingBox().getMinY() + (double)iEntityPlayerSP2.getEyeHeight(), iEntityPlayerSP2.getPosZ());
                Map map2 = BlockUtils.searchBlocks((int)f);
                boolean bl2 = false;
                Object object = map2;
                Map map3 = new LinkedHashMap();
                boolean bl3 = false;
                Map map4 = (Map)object;
                boolean bl4 = false;
                Iterator<Map.Entry<WBlockPos, IBlock>> iterator2 = map4.entrySet().iterator();
                while (iterator2.hasNext()) {
                    boolean bl5;
                    entry = entry2 = iterator2.next();
                    bl = false;
                    if (MinecraftInstance.functions.getIdFromBlock(entry.getValue()) == ((Number)chestValue.get()).intValue() && !clickedBlocks.contains(entry.getKey()) && ChestAura.jSChbzqctMuohuLpwHq(BlockUtils.getCenterDistance(entry.getKey()), ((Number)rangeValue.get()).doubleValue()) < 0) {
                        bl5 = true;
                        {}
                    } else {
                        bl5 = false;
                    }
                    if (bl5) {
                        map3.put(entry2.getKey(), entry2.getValue());
                    }
                    if (" ".length() > (0xA & (0xA ^ -" ".length()))) continue;
                    return;
                }
                map2 = map3;
                bl2 = false;
                object = map2;
                map3 = new LinkedHashMap();
                bl3 = false;
                map4 = (Map)object;
                bl4 = false;
                iterator2 = map4.entrySet().iterator();
                while (iterator2.hasNext()) {
                    boolean bl6;
                    entry = entry2 = iterator2.next();
                    bl = false;
                    if (((Boolean)throughWallsValue.get()).booleanValue()) {
                        bl6 = true;
                        {}
                    } else {
                        WBlockPos wBlockPos2 = entry.getKey();
                        IMovingObjectPosition iMovingObjectPosition = iWorldClient2.rayTraceBlocks(wVec3, BlockExtensionKt.getVec(wBlockPos2), false, true, false);
                        if (iMovingObjectPosition != null && Intrinsics.areEqual(iMovingObjectPosition.getBlockPos(), wBlockPos2)) {
                            bl6 = true;
                            {}
                        } else {
                            bl6 = false;
                        }
                    }
                    if (bl6) {
                        map3.put(entry2.getKey(), entry2.getValue());
                    }
                    if (4 > 0) continue;
                    return;
                }
                map2 = map3;
                bl2 = false;
                object = map2.entrySet();
                boolean bl7 = false;
                Iterator iterator3 = ((java.util.Set)object).iterator();
                Object nearestEntry;
                if (!iterator3.hasNext()) {
                    map = null;
                    {}
                } else {
                    nearestEntry = iterator3.next();
                    if (!iterator3.hasNext()) {
                        map = nearestEntry;
                        {}
                    } else {
                        Map.Entry entry3 = (Map.Entry)((Object)nearestEntry);
                        boolean bl8 = false;
                        double d = BlockUtils.getCenterDistance((WBlockPos)entry3.getKey());
                        do {
                            Object t = iterator3.next();
                            Map.Entry entry4 = (Map.Entry)t;
                            boolean bl9 = false;
                            double d2 = BlockUtils.getCenterDistance((WBlockPos)entry4.getKey());
                            if (Double.compare(d, d2) <= 0) continue;
                            nearestEntry = t;
                            d = d2;
                        } while (iterator3.hasNext());
                        map = nearestEntry;
                    }
                }
                Map.Entry entry5 = (Map.Entry)((Object)map);
                if (entry5 != null) {
                    wBlockPos = (WBlockPos)entry5.getKey();
                    {}
                } else {
                    wBlockPos = currentBlock = null;
                }
                if (!((Boolean)rotationsValue.get()).booleanValue()) break;
                WBlockPos wBlockPos3 = currentBlock;
                if (wBlockPos3 != null) {
                    {}
                } else {
                    return;
                }
                VecRotation vecRotation = RotationUtils.faceBlock(wBlockPos3);
                if (vecRotation != null) {
                    {}
                } else {
                    return;
                }
                RotationUtils.setTargetRotation(vecRotation.getRotation());
                if (-" ".length() < " ".length()) break;
                return;
            }
            case 2: {
                if (currentBlock == null || !timer.hasTimePassed(((Number)delayValue.get()).intValue())) break;
                IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient3 == null) {
                    Intrinsics.throwNpe();
                }
                IItemStack iItemStack = iEntityPlayerSP2.getHeldItem();
                WBlockPos wBlockPos = currentBlock;
                if (wBlockPos == null) {
                    Intrinsics.throwNpe();
                }
                IEnumFacing iEnumFacing = MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN);
                WBlockPos wBlockPos4 = currentBlock;
                if (wBlockPos4 == null) {
                    Intrinsics.throwNpe();
                }
                if (!iPlayerControllerMP.onPlayerRightClick(iEntityPlayerSP2, iWorldClient3, iItemStack, wBlockPos, iEnumFacing, BlockExtensionKt.getVec(wBlockPos4))) break;
                if (((Boolean)visualSwing.get()).booleanValue()) {
                    iEntityPlayerSP2.swingItem();
                    {}
                } else {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                }
                WBlockPos wBlockPos5 = currentBlock;
                if (wBlockPos5 == null) {
                    Intrinsics.throwNpe();
                }
                clickedBlocks.add(wBlockPos5);
                currentBlock = null;
                timer.reset();
                if (null == null) break;
                return;
            }
        }
    }

    @Override
    public void onDisable() {
        clickedBlocks.clear();
    }

    static {
        ChestAura chestAura;
        INSTANCE = chestAura = new ChestAura();
        rangeValue = new FloatValue("Range", 5.0f, 1.0f, 6.0f);
        delayValue = new IntegerValue("Delay", 100, 50, 200);
        throughWallsValue = new BoolValue("ThroughWalls", true);
        visualSwing = new BoolValue("VisualSwing", true);
        chestValue = new BlockValue("Chest", MinecraftInstance.functions.getIdFromBlock(MinecraftInstance.classProvider.getBlockEnum(BlockType.CHEST)));
        rotationsValue = new BoolValue("Rotations", true);
        timer = new MSTimer();
        boolean bl = false;
        clickedBlocks = new ArrayList();
    }

    private static int jSChbzqctMuohuLpwHq(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

