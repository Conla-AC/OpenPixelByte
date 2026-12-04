/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement.speeds.ncp;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.features.module.modules.movement.speeds.SpeedMode;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/ncp/Boost;", "Lnet/ccbluex/liquidbounce/features/module/modules/movement/speeds/SpeedMode;", "()V", "ground", "", "motionDelay", "", "onMotion", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "shouldSpeedUp", "", "LiquidBounce"})
public final class Boost
extends SpeedMode {
    public int motionDelay;
    public float ground;

    @Override
    public void onMotion() {
        boolean bl;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        double d = 3.1981;
        double d2 = 4.69;
        boolean bl2 = true;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        Collection<IAxisAlignedBB> collection = iWorldClient.getCollidingBoundingBoxes(iEntityPlayerSP2, iEntityPlayerSP2.getEntityBoundingBox().offset(iEntityPlayerSP2.getMotionX() / d2, 0.0, iEntityPlayerSP2.getMotionZ() / d2));
        boolean bl3 = false;
        if (!collection.isEmpty()) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            bl2 = false;
        }
        if (iEntityPlayerSP2.getOnGround() && Boost.WzARVMBrsWJwb(this.ground, 1.0f) < 0) {
            this.ground += 0.2f;
        }
        if (!iEntityPlayerSP2.getOnGround()) {
            this.ground = 0.0f;
        }
        if (Boost.WzARVMBrsWJwb(this.ground, 1.0f) == 0 && this.shouldSpeedUp()) {
            if (!iEntityPlayerSP2.getSprinting()) {
                d2 += 0.8;
            }
            if (Boost.WzARVMBrsWJwb(iEntityPlayerSP2.getMoveStrafing(), 0.0f) != 0) {
                d -= 0.1;
                d2 += 0.5;
            }
            if (iEntityPlayerSP2.isInWater()) {
                d -= 0.1;
            }
            ++this.motionDelay;
            switch (this.motionDelay) {
                case 1: {
                    IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                    iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * d);
                    IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
                    iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() * d);
                    if (0 <= "  ".length()) break;
                    return;
                }
                case 2: {
                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP2;
                    iEntityPlayerSP5.setMotionX(iEntityPlayerSP5.getMotionX() / 1.458);
                    IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP2;
                    iEntityPlayerSP6.setMotionZ(iEntityPlayerSP6.getMotionZ() / 1.458);
                    if (" ".length() < "   ".length()) break;
                    return;
                }
                case 4: {
                    if (bl2) {
                        iEntityPlayerSP2.setPosition(iEntityPlayerSP2.getPosX() + iEntityPlayerSP2.getMotionX() / d2, iEntityPlayerSP2.getPosY(), iEntityPlayerSP2.getPosZ() + iEntityPlayerSP2.getMotionZ() / d2);
                    }
                    this.motionDelay = 0;
                    if (" ".length() >= " ".length()) break;
                    return;
                }
            }
        }
    }

    @Override
    public void onUpdate() {
    }

    @Override
    public void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean shouldSpeedUp() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (iEntityPlayerSP.isInLava()) return false;
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        if (iEntityPlayerSP2.isOnLadder()) return false;
        IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
        }
        if (iEntityPlayerSP3.isSneaking()) return false;
        if (!MovementUtils.isMoving()) return false;
        boolean bl = true;
        if (-"   ".length() <= 0) return bl;
        return (0x51 & (0x51 ^ -" ".length())) != 0;
    }

    public Boost() {
        super("Boost");
    }

    private static int WzARVMBrsWJwb(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

