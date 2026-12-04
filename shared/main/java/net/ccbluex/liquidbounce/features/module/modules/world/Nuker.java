/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoTool;
import net.ccbluex.liquidbounce.features.module.modules.world.FastBreak;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.timer.TickTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Nuker", description="Breaks all blocks around you.", category=ModuleCategory.WORLD)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/world/Nuker;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "attackedBlocks", "Ljava/util/ArrayList;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "Lkotlin/collections/ArrayList;", "blockHitDelay", "", "currentBlock", "hitDelayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "layerValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "nuke", "nukeDelay", "nukeTimer", "Lnet/ccbluex/liquidbounce/utils/timer/TickTimer;", "nukeValue", "priorityValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "radiusValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "rotationsValue", "throughWallsValue", "onRender3D", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "validBlock", "", "block", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "Companion", "LiquidBounce"})
public final class Nuker
extends Module {
    public final FloatValue radiusValue = new FloatValue("Radius", 5.2f, 1.0f, 6.0f);
    public final BoolValue throughWallsValue = new BoolValue("ThroughWalls", false);
    public final ListValue priorityValue = new ListValue("Priority", new String[]{"Distance", "Hardness"}, "Distance");
    public final BoolValue rotationsValue = new BoolValue("Rotations", true);
    public final BoolValue layerValue = new BoolValue("Layer", false);
    public final IntegerValue hitDelayValue = new IntegerValue("HitDelay", 4, 0, 20);
    public final IntegerValue nukeValue = new IntegerValue("Nuke", 1, 1, 20);
    public final IntegerValue nukeDelay = new IntegerValue("NukeDelay", 1, 1, 20);
    public final ArrayList<WBlockPos> attackedBlocks;
    public WBlockPos currentBlock;
    public int blockHitDelay;
    public TickTimer nukeTimer;
    public int nuke;
    public static float currentDamage;
    public static final Companion Companion;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IItem iItem;
        IEntityPlayerSP iEntityPlayerSP;
        block86: {
            Object object;
            Object object2;
            Object object3;
            Intrinsics.checkParameterIsNotNull(updateEvent, "event");
            if (this.blockHitDelay > 0) {
                Module module = LiquidBounce.INSTANCE.getModuleManager().get(FastBreak.class);
                if (module == null) {
                    Intrinsics.throwNpe();
                }
                if (!module.getState()) {
                    int n = this.blockHitDelay;
                    this.blockHitDelay = n + -1;
                    return;
                }
            }
            this.nukeTimer.update();
            if (this.nukeTimer.hasTimePassed(((Number)this.nukeDelay.get()).intValue())) {
                this.nuke = 0;
                this.nukeTimer.reset();
            }
            this.attackedBlocks.clear();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            iEntityPlayerSP = iEntityPlayerSP2;
            if (MinecraftInstance.mc.getPlayerController().isInCreativeMode()) break block86;
            Object object4 = BlockUtils.searchBlocks(MathKt.roundToInt(((Number)this.radiusValue.get()).floatValue()) + 1);
            boolean bl = false;
            Object object5 = object4;
            Map<WBlockPos, IBlock> map = new LinkedHashMap();
            boolean bl2 = false;
            Map<WBlockPos, IBlock> map2 = (Map<WBlockPos, IBlock>)object5;
            boolean bl3 = false;
            for (Map.Entry<WBlockPos, IBlock> entry : map2.entrySet()) {
                boolean bl4;
                object3 = entry;
                boolean bl5 = false;
                object2 = object3;
                boolean bl6 = false;
                WBlockPos wBlockPos = (WBlockPos)((Map.Entry)object2).getKey();
                object2 = object3;
                bl6 = false;
                object = ((Map.Entry)object2).getValue();
                if (Nuker.WlZDubNQZVgJT(BlockUtils.getCenterDistance(wBlockPos), ((Number)this.radiusValue.get()).doubleValue()) <= 0 && this.validBlock((IBlock)object)) {
                    if (((Boolean)this.layerValue.get()).booleanValue() && Nuker.WlZDubNQZVgJT(wBlockPos.getY(), iEntityPlayerSP.getPosY()) < 0) {
                        bl4 = false;
                        {}
                    } else if (!((Boolean)this.throughWallsValue.get()).booleanValue()) {
                        IMovingObjectPosition iMovingObjectPosition;
                        object2 = new WVec3(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getEntityBoundingBox().getMinY() + (double)iEntityPlayerSP.getEyeHeight(), iEntityPlayerSP.getPosZ());
                        WVec3 wVec3 = new WVec3((double)wBlockPos.getX() + 0.5, (double)wBlockPos.getY() + 0.5, (double)wBlockPos.getZ() + 0.5);
                        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient == null) {
                            Intrinsics.throwNpe();
                        }
                        if ((iMovingObjectPosition = iWorldClient.rayTraceBlocks((WVec3)object2, wVec3, false, true, false)) != null && Intrinsics.areEqual(iMovingObjectPosition.getBlockPos(), wBlockPos)) {
                            bl4 = true;
                            {}
                        } else {
                            bl4 = false;
                            {}
                        }
                    } else {
                        bl4 = true;
                        {}
                    }
                } else {
                    bl4 = false;
                }
                if (bl4) {
                    map.put(entry.getKey(), entry.getValue());
                }
                if ((0xC & (0xC ^ -" ".length())) == 0) continue;
                return;
            }
            Map<WBlockPos, IBlock> map3 = MapsKt.toMutableMap(map);
            do {
                Map.Entry<WBlockPos, IBlock> entry;
                block87: {
                    Object object6;
                    WBlockPos wBlockPos;
                    double d;
                    IBlock iBlock;
                    WBlockPos wBlockPos2;
                    WBlockPos wBlockPos3;
                    double d2;
                    boolean bl7;
                    Iterable iterable;
                    boolean bl8;
                    Map<WBlockPos, IBlock> map4;
                    String priority = (String)this.priorityValue.get();
                    switch (priority) {
                        case "Hardness": {
                            
                            {break;}
                            
                        }
                        case "Distance": {
                            Map.Entry<WBlockPos, IBlock> entry2;
                            
                            map4 = map3;
                            bl8 = false;
                            iterable = map4.entrySet();
                            boolean bl9 = false;
                            Iterator iterator2 = iterable.iterator();
                            if (!iterator2.hasNext()) {
                                entry2 = null;
                                {}
                            } else {
                                object3 = iterator2.next();
                                if (!iterator2.hasNext()) {
                                    entry2 = (Map.Entry<WBlockPos, IBlock>)object3;
                                    {}
                                } else {
                                    double d3;
                                    Map.Entry<WBlockPos, IBlock> entry3 = (Map.Entry<WBlockPos, IBlock>)object3;
                                    boolean bl10 = false;
                                    Map.Entry<WBlockPos, IBlock> entry4 = entry3;
                                    bl7 = false;
                                    object = entry4.getKey();
                                    entry4 = entry3;
                                    bl7 = false;
                                    IBlock iBlock2 = entry4.getValue();
                                    d2 = BlockUtils.getCenterDistance((WBlockPos)object);
                                    wBlockPos3 = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 1.0, iEntityPlayerSP.getPosZ());
                                    if (((WVec3i)object).getX() == wBlockPos3.getX() && wBlockPos3.getY() <= ((WVec3i)object).getY() && ((WVec3i)object).getZ() == wBlockPos3.getZ()) {
                                        d3 = DoubleCompanionObject.INSTANCE.getMAX_VALUE() - d2;
                                        {}
                                    } else {
                                        d3 = d2;
                                    }
                                    double d4 = d3;
                                    do {
                                        double d5;
                                        double d6;
                                        object2 = iterator2.next();
                                        Map.Entry entry5 = (Map.Entry)object2;
                                        bl7 = false;
                                        object = entry5;
                                        boolean bl11 = false;
                                        wBlockPos2 = (WBlockPos)((Map.Entry)object).getKey();
                                        object = entry5;
                                        bl11 = false;
                                        iBlock = (IBlock)((Map.Entry)object).getValue();
                                        d = BlockUtils.getCenterDistance(wBlockPos2);
                                        wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 1.0, iEntityPlayerSP.getPosZ());
                                        if (wBlockPos2.getX() == wBlockPos.getX() && wBlockPos.getY() <= wBlockPos2.getY() && wBlockPos2.getZ() == wBlockPos.getZ()) {
                                            d6 = DoubleCompanionObject.INSTANCE.getMAX_VALUE() - d;
                                            {}
                                        } else {
                                            d6 = d;
                                        }
                                        if (Double.compare(d4, d5 = d6) <= 0) continue;
                                        object3 = object2;
                                        d4 = d5;
                                    } while (iterator2.hasNext());
                                    entry2 = (Map.Entry<WBlockPos, IBlock>)object3;
                                }
                            }
                            {}
                            entry = entry2;
                            break block87;
                        }
                        default: return;
                    }
                    map4 = map3;
                    bl8 = false;
                    iterable = map4.entrySet();
                    boolean bl12 = false;
                    Iterator iterator3 = iterable.iterator();
                    if (!iterator3.hasNext()) {
                        object6 = null;
                        {}
                    } else {
                        object3 = iterator3.next();
                        if (!iterator3.hasNext()) {
                            object6 = object3;
                            {}
                        } else {
                            double d7;
                            Map.Entry<WBlockPos, IBlock> entry6 = (Map.Entry<WBlockPos, IBlock>)object3;
                            boolean bl13 = false;
                            Map.Entry<WBlockPos, IBlock> entry7 = entry6;
                            bl7 = false;
                            object = entry7.getKey();
                            entry7 = entry6;
                            bl7 = false;
                            IBlock iBlock3 = entry7.getValue();
                            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                            if (iWorldClient == null) {
                                Intrinsics.throwNpe();
                            }
                            d2 = iBlock3.getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorldClient, (WBlockPos)object);
                            wBlockPos3 = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 1.0, iEntityPlayerSP.getPosZ());
                            if (((WVec3i)object).getX() == wBlockPos3.getX() && wBlockPos3.getY() <= ((WVec3i)object).getY() && ((WVec3i)object).getZ() == wBlockPos3.getZ()) {
                                d7 = DoubleCompanionObject.INSTANCE.getMIN_VALUE() + d2;
                                {}
                            } else {
                                d7 = d2;
                            }
                            double d8 = d7;
                            do {
                                double d9;
                                double d10;
                                object2 = iterator3.next();
                                Map.Entry entry8 = (Map.Entry)object2;
                                bl7 = false;
                                object = entry8;
                                boolean bl14 = false;
                                wBlockPos2 = (WBlockPos)((Map.Entry)object).getKey();
                                object = entry8;
                                bl14 = false;
                                iBlock = (IBlock)((Map.Entry)object).getValue();
                                IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
                                if (iWorldClient2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                d = iBlock.getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorldClient2, wBlockPos2);
                                wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 1.0, iEntityPlayerSP.getPosZ());
                                if (wBlockPos2.getX() == wBlockPos.getX() && wBlockPos.getY() <= wBlockPos2.getY() && wBlockPos2.getZ() == wBlockPos.getZ()) {
                                    d10 = DoubleCompanionObject.INSTANCE.getMIN_VALUE() + d;
                                    {}
                                } else {
                                    d10 = d;
                                }
                                if (Double.compare(d8, d9 = d10) >= 0) continue;
                                object3 = object2;
                                d8 = d9;
                            } while (iterator3.hasNext());
                            object6 = object3;
                        }
                    }
                    entry = (Map.Entry<WBlockPos, IBlock>)object6;
                    {}
                    break block87;
                }
                if (entry == null) return;
                {}
                object5 = entry;
                Map.Entry selectedEntry = (Map.Entry)object5;
                bl2 = false;
                object4 = (WBlockPos)selectedEntry.getKey();
                selectedEntry = (Map.Entry)object5;
                bl2 = false;
                IBlock iBlock = (IBlock)selectedEntry.getValue();
                if (Intrinsics.areEqual(object4, this.currentBlock) ^ true) {
                    currentDamage = 0.0f;
                }
                if (((Boolean)this.rotationsValue.get()).booleanValue()) {
                    VecRotation vecRotation = RotationUtils.faceBlock((WBlockPos)object4);
                    if (vecRotation == null) return;
                    {}
                    object5 = vecRotation;
                    RotationUtils.setTargetRotation(((VecRotation)object5).getRotation());
                }
                this.currentBlock = (WBlockPos)object4;
                this.attackedBlocks.add((WBlockPos)object4);
                Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(AutoTool.class);
                if (module == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.player.AutoTool");
                }
                object5 = (AutoTool)module;
                if (((Module)object5).getState()) {
                    ((AutoTool)object5).switchSlot((WBlockPos)object4);
                }
                if (Nuker.dOCtgWcsCFkWLLf(currentDamage, 0.0f) == 0) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK, (WBlockPos)object4, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                    if (iWorldClient == null) {
                        Intrinsics.throwNpe();
                    }
                    if (Nuker.gbLamAbJymvAXfQFkN(iBlock.getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorldClient, (WBlockPos)object4), 1.0f) >= 0) {
                        currentDamage = 0.0f;
                        iEntityPlayerSP.swingItem();
                        MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock((WBlockPos)object4, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                        this.blockHitDelay = ((Number)this.hitDelayValue.get()).intValue();
                        map = map3;
                        bl2 = false;
                        map.remove(object4);
                        int n = this.nuke;
                        this.nuke = n + 1;
                        if (("  ".length() & ~"  ".length()) == 0) continue;
                        return;
                    }
                }
                iEntityPlayerSP.swingItem();
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                currentDamage += iBlock.getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorldClient, (WBlockPos)object4);
                IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient3 == null) {
                    Intrinsics.throwNpe();
                }
                iWorldClient3.sendBlockBreakProgress(iEntityPlayerSP.getEntityId(), (WBlockPos)object4, (int)(currentDamage * 10.0f) - 1);
                if (Nuker.gbLamAbJymvAXfQFkN(currentDamage, 1.0f) < 0) return;
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, (WBlockPos)object4, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock((WBlockPos)object4, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                this.blockHitDelay = ((Number)this.hitDelayValue.get()).intValue();
                currentDamage = 0.0f;
                return;
            } while (this.nuke < ((Number)this.nukeValue.get()).intValue());
            if ("  ".length() > " ".length()) return;
            return;
        }
        IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
        if (iItemStack != null) {
            iItem = iItemStack.getItem();
            {}
        } else {
            iItem = null;
        }
        if (MinecraftInstance.classProvider.isItemSword(iItem)) {
            return;
        }
        Map map = BlockUtils.searchBlocks(MathKt.roundToInt(((Number)this.radiusValue.get()).floatValue()) + 1);
        boolean bl = false;
        Map map5 = map;
        Map map6 = new LinkedHashMap();
        boolean bl15 = false;
        Object object = map5;
        boolean bl16 = false;
        Iterator<Map.Entry<WBlockPos, IBlock>> iterator4 = ((Map<WBlockPos, IBlock>)object).entrySet().iterator();
        while (iterator4.hasNext()) {
            boolean bl17;
            Map.Entry<WBlockPos, IBlock> entry;
            Map.Entry<WBlockPos, IBlock> entry9 = entry = iterator4.next();
            boolean bl18 = false;
            Object object7 = entry9;
            boolean bl19 = false;
            WBlockPos wBlockPos = (WBlockPos)((Map.Entry)object7).getKey();
            object7 = entry9;
            bl19 = false;
            IBlock iBlock = (IBlock)((Map.Entry)object7).getValue();
            if (Nuker.WlZDubNQZVgJT(BlockUtils.getCenterDistance(wBlockPos), ((Number)this.radiusValue.get()).doubleValue()) <= 0 && this.validBlock(iBlock)) {
                if (((Boolean)this.layerValue.get()).booleanValue() && Nuker.WlZDubNQZVgJT(wBlockPos.getY(), iEntityPlayerSP.getPosY()) < 0) {
                    bl17 = false;
                    {}
                } else if (!((Boolean)this.throughWallsValue.get()).booleanValue()) {
                    IMovingObjectPosition iMovingObjectPosition;
                    object7 = new WVec3(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getEntityBoundingBox().getMinY() + (double)iEntityPlayerSP.getEyeHeight(), iEntityPlayerSP.getPosZ());
                    WVec3 wVec3 = new WVec3((double)wBlockPos.getX() + 0.5, (double)wBlockPos.getY() + 0.5, (double)wBlockPos.getZ() + 0.5);
                    IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                    if (iWorldClient == null) {
                        Intrinsics.throwNpe();
                    }
                    if ((iMovingObjectPosition = iWorldClient.rayTraceBlocks((WVec3)object7, wVec3, false, true, false)) != null && Intrinsics.areEqual(iMovingObjectPosition.getBlockPos(), wBlockPos)) {
                        bl17 = true;
                        {}
                    } else {
                        bl17 = false;
                        {}
                    }
                } else {
                    bl17 = true;
                    {}
                }
            } else {
                bl17 = false;
            }
            if (bl17) {
                map6.put(entry.getKey(), entry.getValue());
            }
            if (null == null) continue;
            return;
        }
        map = map6;
        bl = false;
        map5 = map;
        boolean bl20 = false;
        Iterator iterator5 = map5.entrySet().iterator();
        while (iterator5.hasNext()) {
            Object object8 = object = iterator5.next();
            boolean bl21 = false;
            Object object9 = object8;
            boolean bl22 = false;
            WBlockPos wBlockPos = (WBlockPos)((Map.Entry)object9).getKey();
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
            iEntityPlayerSP.swingItem();
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
            this.attackedBlocks.add(wBlockPos);
            if (-" ".length() <= 0) continue;
            return;
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        if (!((Boolean)this.layerValue.get()).booleanValue()) {
            IBlock renderBlock;
            IBlock iBlock;
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            double d = iEntityPlayerSP.getPosX();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            double d2 = iEntityPlayerSP2.getPosY() - 1.0;
            IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP3 == null) {
                Intrinsics.throwNpe();
            }
            WBlockPos wBlockPos = new WBlockPos(d, d2, iEntityPlayerSP3.getPosZ());
            boolean bl = false;
            Object object = MinecraftInstance.mc.getTheWorld();
            if (object != null && (object = ((IWorldClient)object).getBlockState(wBlockPos)) != null) {
                iBlock = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                {}
            } else {
                iBlock = null;
            }
            if ((renderBlock = iBlock) != null && this.validBlock(renderBlock)) {
                RenderUtils.drawBlockBox(wBlockPos, Color.GREEN, true);
            }
        }
        for (WBlockPos wBlockPos : this.attackedBlocks) {
            RenderUtils.drawBlockBox(wBlockPos, Color.RED, true);
            if (4 > "   ".length()) continue;
            return;
        }
    }

    public final boolean validBlock(IBlock iBlock) {
        boolean bl;
        if (!(MinecraftInstance.classProvider.isBlockAir(iBlock) || MinecraftInstance.classProvider.isBlockLiquid(iBlock) || MinecraftInstance.classProvider.isBlockBedrock(iBlock))) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public Nuker() {
        Nuker nuker = this;
        boolean bl = false;
        ArrayList arrayList = new ArrayList();
        this.attackedBlocks = arrayList;
        this.nukeTimer = new TickTimer();
    }

    static {
        Companion = new Companion(null);
    }

    public static final float access$getCurrentDamage$cp() { return currentDamage; }

    public static final void access$setCurrentDamage$cp(float value) { currentDamage = value; }

    private static int gbLamAbJymvAXfQFkN(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int dOCtgWcsCFkWLLf(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int WlZDubNQZVgJT(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/world/Nuker$Companion;", "", "()V", "currentDamage", "", "getCurrentDamage", "()F", "setCurrentDamage", "(F)V", "LiquidBounce"})
    public static final class Companion {
        static {}
        public final float getCurrentDamage() {
            return currentDamage;
        }

        public final void setCurrentDamage(float f) {
            currentDamage = f;
        }

        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

