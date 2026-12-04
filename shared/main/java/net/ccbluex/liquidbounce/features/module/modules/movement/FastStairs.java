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
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="FastStairs", description="Allows you to climb up stairs faster.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/FastStairs;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "canJump", "", "longJumpValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "tag", "", "getTag", "()Ljava/lang/String;", "walkingDown", "onUpdate", "", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class FastStairs
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Step", "NCP", "AAC3.1.0", "AAC3.3.6", "AAC3.3.13"}, "NCP");
    public final BoolValue longJumpValue = new BoolValue("LongJump", false);
    public boolean canJump;
    public boolean walkingDown;

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IBlock iBlock;
        IBlock iBlock2;
        IBlock iBlock3;
        IEntityPlayerSP iEntityPlayerSP;
        block53: {
            block52: {
                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 != null) {
                    {}
                } else {
                    return;
                }
                iEntityPlayerSP = iEntityPlayerSP2;
                if (!MovementUtils.isMoving()) break block52;
                Module module = LiquidBounce.INSTANCE.getModuleManager().get(Speed.class);
                if (module == null) {
                    Intrinsics.throwNpe();
                }
                if (!module.getState()) break block53;
            }
            return;
        }
        if (FastStairs.HmlXWFacFfZlPhnviJYW(iEntityPlayerSP.getFallDistance(), 0.0f) > 0 && !this.walkingDown) {
            this.walkingDown = true;
            {}
        } else if (FastStairs.XWCYscAANAKvRfqcjU(iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPrevChasingPosY()) > 0) {
            this.walkingDown = false;
        }
        String string = (String)this.modeValue.get();
        if (!iEntityPlayerSP.getOnGround()) {
            return;
        }
        WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getEntityBoundingBox().getMinY(), iEntityPlayerSP.getPosZ());
        IClassProvider iClassProvider = MinecraftInstance.classProvider;
        boolean bl = false;
        Object object = MinecraftInstance.mc.getTheWorld();
        if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos)) != null) {
            iBlock3 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
            {}
        } else {
            iBlock3 = null;
        }
        if (iClassProvider.isBlockStairs(iBlock2 = iBlock3) && !this.walkingDown) {
            double d;
            iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.5, iEntityPlayerSP.getPosZ());
            if (StringsKt.equals(string, "NCP", true)) {
                d = 1.4;
                {}
            } else if (StringsKt.equals(string, "AAC3.1.0", true)) {
                d = 1.5;
                {}
            } else if (StringsKt.equals(string, "AAC3.3.13", true)) {
                d = 1.2;
                {}
            } else {
                d = 1.0;
            }
            double d2 = d;
            IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
            iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * d2);
            IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
            iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() * d2);
        }
        WBlockPos wBlockPos2 = wBlockPos.down();
        iClassProvider = MinecraftInstance.classProvider;
        boolean bl2 = false;
        Object object2 = MinecraftInstance.mc.getTheWorld();
        if (object2 != null && (object2 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object2).getBlockState(wBlockPos2)) != null) {
            iBlock = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object2).getBlock();
            {}
        } else {
            iBlock = null;
        }
        if (iClassProvider.isBlockStairs(iBlock2 = iBlock)) {
            double d;
            if (this.walkingDown) {
                if (StringsKt.equals(string, "NCP", true)) {
                    iEntityPlayerSP.setMotionY(-1.0);
                    {}
                } else if (StringsKt.equals(string, "AAC3.3.13", true)) {
                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
                    iEntityPlayerSP5.setMotionY(iEntityPlayerSP5.getMotionY() - 0.014);
                    {}
                }
                return;
            }
            if (StringsKt.equals(string, "NCP", true)) {
                d = 1.3;
                {}
            } else if (StringsKt.equals(string, "AAC3.1.0", true)) {
                d = 1.3;
                {}
            } else if (StringsKt.equals(string, "AAC3.3.6", true)) {
                d = 1.48;
                {}
            } else if (StringsKt.equals(string, "AAC3.3.13", true)) {
                d = 1.52;
                {}
            } else {
                d = 1.3;
            }
            double d3 = d;
            IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP;
            iEntityPlayerSP6.setMotionX(iEntityPlayerSP6.getMotionX() * d3);
            IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP;
            iEntityPlayerSP7.setMotionZ(iEntityPlayerSP7.getMotionZ() * d3);
            this.canJump = true;
            {}
        } else if (StringsKt.startsWith(string, "AAC", true) && this.canJump) {
            if (((Boolean)this.longJumpValue.get()).booleanValue()) {
                iEntityPlayerSP.jump();
                IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP;
                iEntityPlayerSP8.setMotionX(iEntityPlayerSP8.getMotionX() * 1.35);
                IEntityPlayerSP iEntityPlayerSP9 = iEntityPlayerSP;
                iEntityPlayerSP9.setMotionZ(iEntityPlayerSP9.getMotionZ() * 1.35);
            }
            this.canJump = false;
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }

    private static int HmlXWFacFfZlPhnviJYW(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int XWCYscAANAKvRfqcjU(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

