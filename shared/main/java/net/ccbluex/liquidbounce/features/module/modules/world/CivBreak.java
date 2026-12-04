/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.init.Blocks
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.client.CPacketConfirmTransaction
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.ClickBlockEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.world.CivBreak$WhenMappings;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="CivBreak", description="kid.", category=ModuleCategory.WORLD)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0018H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/world/CivBreak;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "blockPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "breakDamage", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "breaking", "", "range", "speed", "", "onBlockClick", "", "event", "Lnet/ccbluex/liquidbounce/event/ClickBlockEvent;", "onEnable", "onMotion", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onRender3D", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class CivBreak
extends Module {
    public final FloatValue breakDamage = new FloatValue("BreakDamage", 0.0f, 0.0f, 2.0f);
    public final FloatValue range = new FloatValue("Range", 5.0f, 1.0f, 6.0f);
    public WBlockPos blockPos;
    public boolean breaking;
    public float speed;

    @Override
    public void onEnable() {
        this.blockPos = null;
        this.breaking = false;
        this.speed = 0.0f;
    }

    @EventTarget
    public final void onBlockClick(@NotNull ClickBlockEvent clickBlockEvent) {
        IBlock iBlock;
        Intrinsics.checkParameterIsNotNull(clickBlockEvent, "event");
        IClassProvider iClassProvider = MinecraftInstance.classProvider;
        WBlockPos wBlockPos = clickBlockEvent.getClickedBlock();
        if (wBlockPos != null) {
            IBlock iBlock2;
            WBlockPos wBlockPos2 = wBlockPos;
            IClassProvider iClassProvider2 = iClassProvider;
            boolean bl = false;
            boolean bl2 = false;
            WBlockPos wBlockPos3 = wBlockPos2;
            boolean bl3 = false;
            boolean bl4 = false;
            Object object = MinecraftInstance.mc.getTheWorld();
            if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos3)) != null) {
                iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                {}
            } else {
                iBlock2 = null;
            }
            IBlock iBlock3 = iBlock2;
            iClassProvider = iClassProvider2;
            iBlock = iBlock3;
            {}
        } else {
            iBlock = null;
        }
        if (iClassProvider.isBlockBedrock(iBlock)) {
            return;
        }
        this.blockPos = clickBlockEvent.getClickedBlock();
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block14: {
            float f;
            float f2;
            Intrinsics.checkParameterIsNotNull(updateEvent, "event");
            if (!this.breaking) break block14;
            CivBreak civBreak = this;
            float f3 = civBreak.speed;
            CivBreak civBreak2 = civBreak;
            try {
                CivBreak civBreak3 = civBreak2;
                f2 = f3;
                WBlockPos wBlockPos = this.blockPos;
                if (wBlockPos == null) {
                    Intrinsics.throwNpe();
                }
                IBlock iBlock = wBlockPos.getBlock();
                if (iBlock == null) {
                    Intrinsics.throwNpe();
                }
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                IWorld iWorld = iWorldClient;
                WBlockPos wBlockPos2 = this.blockPos;
                if (wBlockPos2 == null) {
                    Intrinsics.throwNpe();
                }
                f = iBlock.getPlayerRelativeBlockHardness(iEntityPlayerSP, iWorld, wBlockPos2);
                {}
            }
            catch (Exception exception) {
                CivBreak civBreak4 = civBreak2;
                float f4 = f3;
                exception.printStackTrace();
                return;
            }
            civBreak2.speed = f2 + f;
            if (CivBreak.hgAhpmcXdFJfmtM(this.speed, ((Number)this.breakDamage.get()).floatValue()) <= 0) break block14;
            WBlockPos wBlockPos = this.blockPos;
            if (wBlockPos == null) {
                Intrinsics.throwNpe();
            }
            if (CivBreak.kiYryIpXkOHWuUF(BlockUtils.getCenterDistance(wBlockPos), ((Number)this.range.get()).doubleValue()) > 0) break block14;
            try {
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                Block block = Blocks.field_150350_a;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.AIR");
                iWorldClient.setBlockState(this.blockPos, block.func_176223_P(), 11);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return;
            }
            {}
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            WBlockPos wBlockPos3 = this.blockPos;
            if (wBlockPos3 == null) {
                Intrinsics.throwNpe();
            }
            iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerDigging(ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK, wBlockPos3, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "event");
        IPacket iPacket = packetEvent.getPacket();
        if (MinecraftInstance.classProvider.isCPacketPlayerDigging(iPacket)) {
            if (iPacket.asCPacketPlayerDigging().getAction() == ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK) {
                this.breaking = true;
                this.speed = 0.0f;
            }
            if (iPacket.asCPacketPlayerDigging().getAction() == ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK) {
                this.blockPos = null;
                this.breaking = false;
                this.speed = 0.0f;
            }
        }
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "event");
        switch (CivBreak$WhenMappings.$EnumSwitchMapping$0[motionEvent.getEventState().ordinal()]) {
            case 1: {
                if (!this.breaking) break;
                Minecraft minecraft = MinecraftInstance.mc2;
                Intrinsics.checkExpressionValueIsNotNull(minecraft, "mc2");
                NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
                if (netHandlerPlayClient != null) {
                    netHandlerPlayClient.func_147297_a((Packet)new CPacketConfirmTransaction(0, (short)0, true));
                    {}
                }
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                if (-"   ".length() <= 0) break;
                return;
            }
        }
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        WBlockPos wBlockPos = this.blockPos;
        if (wBlockPos != null) {
            {}
        } else {
            return;
        }
        RenderUtils.drawBlockBox(wBlockPos, Color.RED, true);
    }

    private static int hgAhpmcXdFJfmtM(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int kiYryIpXkOHWuUF(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

