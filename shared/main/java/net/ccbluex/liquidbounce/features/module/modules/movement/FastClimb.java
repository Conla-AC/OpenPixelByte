/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.FastClimb;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="FastClimb", description="Allows you to climb up ladders and vines faster.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0012H\u0007R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/FastClimb;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "getModeValue", "()Lnet/ccbluex/liquidbounce/value/ListValue;", "speedValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "tag", "", "getTag", "()Ljava/lang/String;", "onBlockBB", "", "event", "Lnet/ccbluex/liquidbounce/event/BlockBBEvent;", "onMove", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "LiquidBounce"})
public final class FastClimb
extends Module {
    @NotNull
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Vanilla", "Clip", "AAC3.0.0", "AAC3.0.5", "SAAC3.1.2", "AAC3.1.2"}, "Vanilla");
    public final FloatValue speedValue = new FloatValue("Speed", 0.2872f, 0.01f, 5.0f);

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        block51: {
            int n;
            int n2;
            Intrinsics.checkParameterIsNotNull(moveEvent, "event");
            String string = (String)this.modeValue.get();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP != null) {
                {}
            } else {
                return;
            }
            IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
            if (StringsKt.equals(string, "Vanilla", true) && iEntityPlayerSP2.isCollidedHorizontally() && iEntityPlayerSP2.isOnLadder()) {
                moveEvent.setY(((Number)this.speedValue.get()).floatValue());
                iEntityPlayerSP2.setMotionY(0.0);
                {}
            } else if (StringsKt.equals(string, "AAC3.0.0", true) && iEntityPlayerSP2.isCollidedHorizontally()) {
                IBlock iBlock;
                IBlock iBlock2;
                double d = 0.0;
                double d2 = 0.0;
                IEnumFacing iEnumFacing = iEntityPlayerSP2.getHorizontalFacing();
                if (iEnumFacing.isNorth()) {
                    d2 = -0.99;
                    {}
                } else if (iEnumFacing.isEast()) {
                    d = 0.99;
                    {}
                } else if (iEnumFacing.isSouth()) {
                    d2 = 0.99;
                    {}
                } else if (iEnumFacing.isWest()) {
                    d = -0.99;
                    {}
                }
                WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP2.getPosX() + d, iEntityPlayerSP2.getPosY(), iEntityPlayerSP2.getPosZ() + d2);
                boolean bl = false;
                Object object = MinecraftInstance.mc.getTheWorld();
                if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos)) != null) {
                    iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                    {}
                } else {
                    iBlock2 = null;
                }
                if (MinecraftInstance.classProvider.isBlockLadder(iBlock = iBlock2) || MinecraftInstance.classProvider.isBlockVine(iBlock)) {
                    moveEvent.setY(0.5);
                    iEntityPlayerSP2.setMotionY(0.0);
                    {}
                }
            } else if (StringsKt.equals(string, "AAC3.0.5", true) && MinecraftInstance.mc.getGameSettings().getKeyBindForward().isKeyDown() && BlockUtils.collideBlockIntersects(iEntityPlayerSP2.getEntityBoundingBox(), net.ccbluex.liquidbounce.features.module.modules.movement.FastClimb$onMove$Recovered1.INSTANCE)) {
                moveEvent.setX(0.0);
                moveEvent.setY(0.5);
                moveEvent.setZ(0.0);
                iEntityPlayerSP2.setMotionX(0.0);
                iEntityPlayerSP2.setMotionY(0.0);
                iEntityPlayerSP2.setMotionZ(0.0);
                {}
            } else if (StringsKt.equals(string, "SAAC3.1.2", true) && iEntityPlayerSP2.isCollidedHorizontally() && iEntityPlayerSP2.isOnLadder()) {
                moveEvent.setY(0.1649);
                iEntityPlayerSP2.setMotionY(0.0);
                {}
            } else if (StringsKt.equals(string, "AAC3.1.2", true) && iEntityPlayerSP2.isCollidedHorizontally() && iEntityPlayerSP2.isOnLadder()) {
                moveEvent.setY(0.1699);
                iEntityPlayerSP2.setMotionY(0.0);
                {}
            } else if (StringsKt.equals(string, "Clip", true) && iEntityPlayerSP2.isOnLadder() && MinecraftInstance.mc.getGameSettings().getKeyBindForward().isKeyDown() && (n2 = (int)iEntityPlayerSP2.getPosY()) <= (n = (int)iEntityPlayerSP2.getPosY() + 8)) {
                do {
                    IBlock iBlock;
                    IBlock iBlock3;
                    WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP2.getPosX(), (double)n2, iEntityPlayerSP2.getPosZ());
                    boolean bl = false;
                    Object object = MinecraftInstance.mc.getTheWorld();
                    if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos)) != null) {
                        iBlock3 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                        {}
                    } else {
                        iBlock3 = null;
                    }
                    if (!MinecraftInstance.classProvider.isBlockLadder(iBlock = iBlock3)) {
                        double d = 0.0;
                        double d3 = 0.0;
                        IEnumFacing iEnumFacing = iEntityPlayerSP2.getHorizontalFacing();
                        if (iEnumFacing.isNorth()) {
                            d3 = -1.0;
                            {}
                        } else if (iEnumFacing.isEast()) {
                            d = 1.0;
                            {}
                        } else if (iEnumFacing.isSouth()) {
                            d3 = 1.0;
                            {}
                        } else if (iEnumFacing.isWest()) {
                            d = -1.0;
                            {}
                        }
                        iEntityPlayerSP2.setPosition(iEntityPlayerSP2.getPosX() + d, n2, iEntityPlayerSP2.getPosZ() + d3);
                        {}
                        break block51;
                    }
                    iEntityPlayerSP2.setPosition(iEntityPlayerSP2.getPosX(), n2, iEntityPlayerSP2.getPosZ());
                    if (n2 == n) break block51;
                    ++n2;
                } while (0 < "   ".length());
                return;
            }
        }
    }

    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        Intrinsics.checkParameterIsNotNull(blockBBEvent, "event");
        if (MinecraftInstance.mc.getThePlayer() != null && (MinecraftInstance.classProvider.isBlockLadder(blockBBEvent.getBlock()) || MinecraftInstance.classProvider.isBlockVine(blockBBEvent.getBlock())) && StringsKt.equals((String)this.modeValue.get(), "AAC3.0.5", true)) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (iEntityPlayerSP.isOnLadder()) {
                blockBBEvent.setBoundingBox(null);
            }
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }
}

