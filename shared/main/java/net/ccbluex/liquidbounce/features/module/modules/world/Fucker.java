/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.player.AutoTool;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BlockValue;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Fucker", description="Destroys selected blocks around you. (aka.  IDNuker)", category=ModuleCategory.WORLD)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010$\u001a\u00020\u0006H\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020)2\u0006\u0010*\u001a\u00020-H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/world/Fucker;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "actionValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "blockHitDelay", "", "blockValue", "Lnet/ccbluex/liquidbounce/value/BlockValue;", "currentDamage", "", "getCurrentDamage", "()F", "setCurrentDamage", "(F)V", "instantValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "noHitValue", "oldPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "pos", "rangeValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "rotationsValue", "surroundingsValue", "swingValue", "switchTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "switchValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "tag", "", "getTag", "()Ljava/lang/String;", "throughWallsValue", "find", "targetID", "isHitable", "", "blockPos", "onRender3D", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Fucker
extends Module {
    public static final BlockValue blockValue;
    public static final ListValue throughWallsValue;
    public static final FloatValue rangeValue;
    public static final ListValue actionValue;
    public static final BoolValue instantValue;
    public static final IntegerValue switchValue;
    public static final BoolValue swingValue;
    public static final BoolValue rotationsValue;
    public static final BoolValue surroundingsValue;
    public static final BoolValue noHitValue;
    public static WBlockPos pos;
    public static WBlockPos oldPos;
    public static int blockHitDelay;
    public static final MSTimer switchTimer;
    public static float currentDamage;
    public static final Fucker INSTANCE;

    public final float getCurrentDamage() {
        return currentDamage;
    }

    public final void setCurrentDamage(float f) {
        currentDamage = f;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block74: {
            WBlockPos wBlockPos;
            IEntityPlayerSP iEntityPlayerSP;
            block71: {
                Object object;
                block72: {
                    block73: {
                        Object object2;
                        block70: {
                            int n;
                            block69: {
                                IBlock iBlock;
                                IBlock iBlock2;
                                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP2 != null) {
                                    {}
                                } else {
                                    return;
                                }
                                iEntityPlayerSP = iEntityPlayerSP2;
                                if (((Boolean)noHitValue.get()).booleanValue()) {
                                    Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
                                    if (module == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
                                    }
                                    KillAura killAura = (KillAura)module;
                                    if (killAura.getState() && killAura.getTarget() != null) {
                                        return;
                                    }
                                }
                                n = ((Number)blockValue.get()).intValue();
                                if (pos == null) break block69;
                                WBlockPos wBlockPos2 = pos;
                                if (wBlockPos2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                wBlockPos = wBlockPos2;
                                IExtractedFunctions iExtractedFunctions = MinecraftInstance.functions;
                                boolean bl = false;
                                Object object3 = MinecraftInstance.mc.getTheWorld();
                                if (object3 != null && (object3 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object3).getBlockState(wBlockPos)) != null) {
                                    iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object3).getBlock();
                                    {}
                                } else {
                                    iBlock2 = null;
                                }
                                IBlock iBlock3 = iBlock = iBlock2;
                                if (iBlock3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (iExtractedFunctions.getIdFromBlock(iBlock3) != n) break block69;
                                WBlockPos wBlockPos3 = pos;
                                if (wBlockPos3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (Fucker.rbXWjOEKaMqme(BlockUtils.getCenterDistance(wBlockPos3), ((Number)rangeValue.get()).doubleValue()) <= 0) break block70;
                            }
                            pos = this.find(n);
                        }
                        if (pos == null) {
                            currentDamage = 0.0f;
                            return;
                        }
                        WBlockPos wBlockPos4 = pos;
                        if (wBlockPos4 != null) {
                            {}
                        } else {
                            return;
                        }
                        wBlockPos = wBlockPos4;
                        VecRotation vecRotation = RotationUtils.faceBlock(wBlockPos);
                        if (vecRotation != null) {
                            {}
                        } else {
                            return;
                        }
                        VecRotation vecRotation2 = vecRotation;
                        boolean bl = false;
                        if (((Boolean)surroundingsValue.get()).booleanValue()) {
                            WBlockPos wBlockPos5;
                            object2 = iEntityPlayerSP.getPositionEyes(1.0f);
                            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                            if (iWorldClient == null) {
                                Intrinsics.throwNpe();
                            }
                            IMovingObjectPosition iMovingObjectPosition = iWorldClient.rayTraceBlocks((WVec3)object2, vecRotation2.getVec(), false, false, true);
                            if (iMovingObjectPosition != null) {
                                wBlockPos5 = iMovingObjectPosition.getBlockPos();
                                {}
                            } else {
                                wBlockPos5 = null;
                            }
                            if ((object = wBlockPos5) != null && !MinecraftInstance.classProvider.isBlockAir(object)) {
                                if (wBlockPos.getX() != ((WVec3i)object).getX() || wBlockPos.getY() != ((WVec3i)object).getY() || wBlockPos.getZ() != ((WVec3i)object).getZ()) {
                                    bl = true;
                                }
                                WBlockPos wBlockPos6 = pos = (WBlockPos)object;
                                if (wBlockPos6 != null) {
                                    {}
                                } else {
                                    return;
                                }
                                wBlockPos = wBlockPos6;
                                VecRotation vecRotation3 = RotationUtils.faceBlock(wBlockPos);
                                if (vecRotation3 != null) {
                                    {}
                                } else {
                                    return;
                                }
                                vecRotation2 = vecRotation3;
                            }
                        }
                        if (oldPos != null && Intrinsics.areEqual(oldPos, wBlockPos) ^ true) {
                            currentDamage = 0.0f;
                            switchTimer.reset();
                        }
                        oldPos = wBlockPos;
                        if (!switchTimer.hasTimePassed(((Number)switchValue.get()).intValue())) {
                            return;
                        }
                        if (blockHitDelay > 0) {
                            int n = blockHitDelay;
                            blockHitDelay = n + -1;
                            return;
                        }
                        if (((Boolean)rotationsValue.get()).booleanValue()) {
                            RotationUtils.setTargetRotation(vecRotation2.getRotation());
                        }
                        if (!StringsKt.equals((String)actionValue.get(), "destroy", true) && !bl) break block71;
                        Module module = LiquidBounce.INSTANCE.getModuleManager().get(AutoTool.class);
                        if (module == null) {
                            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.player.AutoTool");
                        }
                        object2 = (AutoTool)module;
                        if (((Module)object2).getState()) {
                            ((AutoTool)object2).switchSlot(wBlockPos);
                        }
                        if (((Boolean)instantValue.get()).booleanValue()) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                            if (((Boolean)swingValue.get()).booleanValue()) {
                                iEntityPlayerSP.swingItem();
                            }
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                            currentDamage = 0.0f;
                            return;
                        }
                        IBlock iBlock = wBlockPos.getBlock();
                        if (iBlock != null) {
                            {}
                        } else {
                            return;
                        }
                        object = iBlock;
                        if (Fucker.GDiJYjwKdpBlBYMPnV(currentDamage, 0.0f) != 0) break block72;
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                        if (iEntityPlayerSP.getCapabilities().isCreativeMode()) break block73;
                        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient == null) {
                            Intrinsics.throwNpe();
                        }
                        IWorld iWorld = iWorldClient;
                        WBlockPos wBlockPos7 = pos;
                        if (wBlockPos7 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (Fucker.jPoABWJpqDTxpTSBJL(((net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock)object).getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorld, wBlockPos7), 1.0f) < 0) break block72;
                    }
                    if (((Boolean)swingValue.get()).booleanValue()) {
                        iEntityPlayerSP.swingItem();
                    }
                    IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                    WBlockPos wBlockPos8 = pos;
                    if (wBlockPos8 == null) {
                        Intrinsics.throwNpe();
                    }
                    iPlayerControllerMP.onPlayerDestroyBlock(wBlockPos8, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                    currentDamage = 0.0f;
                    pos = null;
                    return;
                }
                if (((Boolean)swingValue.get()).booleanValue()) {
                    iEntityPlayerSP.swingItem();
                }
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                currentDamage += ((net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock)object).getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorldClient, wBlockPos);
                IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient2 == null) {
                    Intrinsics.throwNpe();
                }
                iWorldClient2.sendBlockBreakProgress(iEntityPlayerSP.getEntityId(), wBlockPos, (int)(currentDamage * 10.0f) - 1);
                if (Fucker.jPoABWJpqDTxpTSBJL(currentDamage, 1.0f) >= 0) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    MinecraftInstance.mc.getPlayerController().onPlayerDestroyBlock(wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN));
                    blockHitDelay = 4;
                    currentDamage = 0.0f;
                    pos = null;
                    {}
                }
                break block74;
            }
            if (StringsKt.equals((String)actionValue.get(), "use", true)) {
                IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
                if (iItemStack == null) {
                    Intrinsics.throwNpe();
                }
                WBlockPos wBlockPos9 = pos;
                if (wBlockPos9 == null) {
                    Intrinsics.throwNpe();
                }
                if (iPlayerControllerMP.onPlayerRightClick(iEntityPlayerSP, iWorldClient, iItemStack, wBlockPos9, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN), new WVec3(wBlockPos.getX(), wBlockPos.getY(), wBlockPos.getZ()))) {
                    if (((Boolean)swingValue.get()).booleanValue()) {
                        iEntityPlayerSP.swingItem();
                    }
                    blockHitDelay = 4;
                    currentDamage = 0.0f;
                    pos = null;
                    {}
                }
            }
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        WBlockPos wBlockPos = pos;
        if (wBlockPos != null) {
            {}
        } else {
            return;
        }
        RenderUtils.drawBlockBox(wBlockPos, Color.RED, true);
    }

    public final WBlockPos find(int n) {
        WBlockPos wBlockPos;
        block30: {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP != null) {
                {}
            } else {
                return null;
            }
            IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
            int n2 = (int)((Number)rangeValue.get()).floatValue() + 1;
            double d = DoubleCompanionObject.INSTANCE.getMAX_VALUE();
            wBlockPos = null;
            int n3 = n2;
            int n4 = -n2 + 1;
            if (n3 >= n4) {
                do {
                    block29: {
                        int n5;
                        int n6;
                        if ((n6 = n2) >= (n5 = -n2 + 1)) {
                            do {
                                block28: {
                                    int n7;
                                    int n8;
                                    if ((n8 = n2) >= (n7 = -n2 + 1)) {
                                        do {
                                            IBlock iBlock;
                                            WBlockPos wBlockPos2 = new WBlockPos((int)iEntityPlayerSP2.getPosX() + n3, (int)iEntityPlayerSP2.getPosY() + n6, (int)iEntityPlayerSP2.getPosZ() + n8);
                                            boolean bl = false;
                                            Object object = MinecraftInstance.mc.getTheWorld();
                                            if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos2)) != null) {
                                                iBlock = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                                                {}
                                            } else {
                                                iBlock = null;
                                            }
                                            if (iBlock == null) {
                                                {}
                                            } else {
                                                {}
                                                IBlock iBlock2 = iBlock;
                                                if (MinecraftInstance.functions.getIdFromBlock(iBlock2) != n) {
                                                    {}
                                                } else {
                                                    double d2 = BlockUtils.getCenterDistance(wBlockPos2);
                                                    if (Fucker.MmiRahxqmzWx(d2, ((Number)rangeValue.get()).doubleValue()) > 0) {
                                                        {}
                                                    } else if (Fucker.nLWNtRgDKKYQT(d, d2) < 0) {
                                                        {}
                                                    } else if (!this.isHitable(wBlockPos2) && !((Boolean)surroundingsValue.get()).booleanValue()) {
                                                        {}
                                                    } else {
                                                        d = d2;
                                                        wBlockPos = wBlockPos2;
                                                    }
                                                }
                                            }
                                            if (n8 == n7) break block28;
                                            --n8;
                                        } while ("   ".length() != 0);
                                        return null;
                                    }
                                }
                                if (n6 == n5) break block29;
                                --n6;
                            } while (" ".length() <= "   ".length());
                            return null;
                        }
                    }
                    if (n3 == n4) break block30;
                    --n3;
                } while (0 >= 0);
            }
        }
        return wBlockPos;
    }

    /*
     * WARNING - bad return control flow
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isHitable(WBlockPos wBlockPos) {
        boolean bl;
        block10: {
            IMovingObjectPosition iMovingObjectPosition;
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) return false;
            {}
            IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
            String string = (String)throughWallsValue.get();
            boolean bl2 = false;
            String string2 = string;
            if (string2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string3 = string2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
            string = string3;
            switch (string) {
                case "raycast": {
                    
                    {break;}
                    
                }
                case "around": {
                    
                    {}
                    break block10;
                }
            
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 988024425 || string.hashCode() == -1409235507) {
                return true;
            }
}
            WVec3 wVec3 = new WVec3(iEntityPlayerSP2.getPosX(), iEntityPlayerSP2.getEntityBoundingBox().getMinY() + (double)iEntityPlayerSP2.getEyeHeight(), iEntityPlayerSP2.getPosZ());
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            if ((iMovingObjectPosition = iWorldClient.rayTraceBlocks(wVec3, new WVec3((double)wBlockPos.getX() + 0.5, (double)wBlockPos.getY() + 0.5, (double)wBlockPos.getZ() + 0.5), false, true, false)) != null && Intrinsics.areEqual(iMovingObjectPosition.getBlockPos(), wBlockPos)) {
                bl = true;
                if (-" ".length() <= "  ".length()) return bl;
                return (0x18 & (0x18 ^ -" ".length())) != 0;
            }
            bl = false;
            if (" ".length() != 0) return bl;
            return (0x25 & (0x25 ^ -" ".length())) != 0;
        }
        if (!(BlockUtils.isFullBlock(wBlockPos.down()) && BlockUtils.isFullBlock(wBlockPos.up()) && BlockUtils.isFullBlock(wBlockPos.north()) && BlockUtils.isFullBlock(wBlockPos.east()) && BlockUtils.isFullBlock(wBlockPos.south()) && BlockUtils.isFullBlock(wBlockPos.west()))) {
            bl = true;
            if (-"  ".length() < 0) return bl;
            return 0 != 0;
        }
        bl = false;
        if (4 >= -" ".length()) return bl;
        return 0 != 0;
    }

    @Override
    @NotNull
    public String getTag() {
        return BlockUtils.getBlockName(((Number)blockValue.get()).intValue());
    }

    static {
        Fucker fucker;
        INSTANCE = fucker = new Fucker();
        blockValue = new BlockValue("Block", 26);
        throughWallsValue = new ListValue("ThroughWalls", new String[]{"None", "Raycast", "Around"}, "None");
        rangeValue = new FloatValue("Range", 5.0f, 1.0f, 7.0f);
        actionValue = new ListValue("Action", new String[]{"Destroy", "Use"}, "Destroy");
        instantValue = new BoolValue("Instant", false);
        switchValue = new IntegerValue("SwitchDelay", 250, 0, 1000);
        swingValue = new BoolValue("Swing", true);
        rotationsValue = new BoolValue("Rotations", true);
        surroundingsValue = new BoolValue("Surroundings", true);
        noHitValue = new BoolValue("NoHit", false);
        switchTimer = new MSTimer();
    }

    private static int jPoABWJpqDTxpTSBJL(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int GDiJYjwKdpBlBYMPnV(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int rbXWjOEKaMqme(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int MmiRahxqmzWx(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int nLWNtRgDKKYQT(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

