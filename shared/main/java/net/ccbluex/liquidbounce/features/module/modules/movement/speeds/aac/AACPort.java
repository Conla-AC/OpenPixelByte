/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.aac;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/aac/AACPort;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "onMotion", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "LiquidBounce"})
public final class AACPort
extends SpeedMode {
    @Override
    public void onMotion() {
    }

    @Override
    public void onUpdate() {
        block12: {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP != null) {
                {}
            } else {
                return;
            }
            IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
            if (!MovementUtils.isMoving()) {
                return;
            }
            float f = iEntityPlayerSP2.getRotationYaw() * ((float)Math.PI / 180);
            double d = 0.2;
            do {
                Speed speed = (Speed)LiquidBounce.INSTANCE.getModuleManager().getModule(Speed.class);
                if (speed == null) {
                    Intrinsics.throwNpe();
                }
                if (AACPort.DfuBPNIqHaI(d, ((Number)speed.getPortMax().get()).doubleValue()) > 0) break block12;
                double d2 = iEntityPlayerSP2.getPosX();
                boolean bl = false;
                float f2 = (float)Math.sin(f);
                double d3 = d2 - (double)f2 * d;
                d2 = iEntityPlayerSP2.getPosZ();
                boolean bl2 = false;
                f2 = (float)Math.cos(f);
                double d4 = d2 + (double)f2 * d;
                if (AACPort.DfuBPNIqHaI(iEntityPlayerSP2.getPosY(), (double)((int)iEntityPlayerSP2.getPosY()) + 0.5) < 0) {
                    IBlock iBlock;
                    IBlock iBlock2;
                    WBlockPos wBlockPos = new WBlockPos(d3, iEntityPlayerSP2.getPosY(), d4);
                    IClassProvider iClassProvider = MinecraftInstance.classProvider;
                    boolean bl3 = false;
                    Object object = MinecraftInstance.mc.getTheWorld();
                    if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos)) != null) {
                        iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                        {}
                    } else {
                        iBlock2 = null;
                    }
                    if (!iClassProvider.isBlockAir(iBlock = iBlock2)) {
                        {}
                        break block12;
                    }
                }
                iEntityPlayerSP2.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d3, iEntityPlayerSP2.getPosY(), d4, true));
                d += 0.2;
            } while (null == null);
            return;
        }
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    public AACPort() {
        super("AACPort");
    }

    private static int DfuBPNIqHaI(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

