/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="AirLadder", description="Allows you to climb up ladders/vines without touching them.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/AirLadder;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "onUpdate", "", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class AirLadder
extends Module {
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block17: {
            IEntityPlayerSP iEntityPlayerSP;
            block16: {
                IBlock iBlock;
                IBlock iBlock2;
                IBlock iBlock3;
                IBlock iBlock4;
                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 != null) {
                    {}
                } else {
                    return;
                }
                iEntityPlayerSP = iEntityPlayerSP2;
                WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.0, iEntityPlayerSP.getPosZ());
                IClassProvider iClassProvider = MinecraftInstance.classProvider;
                boolean bl = false;
                Object object = MinecraftInstance.mc.getTheWorld();
                if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos)) != null) {
                    iBlock4 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                    {}
                } else {
                    iBlock4 = null;
                }
                if (iClassProvider.isBlockLadder(iBlock3 = iBlock4) && iEntityPlayerSP.isCollidedHorizontally()) break block16;
                wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ());
                iClassProvider = MinecraftInstance.classProvider;
                bl = false;
                Object object2 = MinecraftInstance.mc.getTheWorld();
                if (object2 != null && (object2 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object2).getBlockState(wBlockPos)) != null) {
                    iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object2).getBlock();
                    {}
                } else {
                    iBlock2 = null;
                }
                if (iClassProvider.isBlockVine(iBlock3 = iBlock2)) break block16;
                wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.0, iEntityPlayerSP.getPosZ());
                iClassProvider = MinecraftInstance.classProvider;
                bl = false;
                Object object3 = MinecraftInstance.mc.getTheWorld();
                if (object3 != null && (object3 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object3).getBlockState(wBlockPos)) != null) {
                    iBlock = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object3).getBlock();
                    {}
                } else {
                    iBlock = null;
                }
                if (!iClassProvider.isBlockVine(iBlock3 = iBlock)) break block17;
            }
            iEntityPlayerSP.setMotionY(0.15);
            iEntityPlayerSP.setMotionX(0.0);
            iEntityPlayerSP.setMotionZ(0.0);
        }
    }
}

