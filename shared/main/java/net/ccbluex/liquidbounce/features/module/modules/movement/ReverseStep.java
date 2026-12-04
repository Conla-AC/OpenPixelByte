/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="ReverseStep", description="Allows you to step down blocks faster.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/ReverseStep;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "jumped", "", "motionValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "onJump", "", "event", "Lnet/ccbluex/liquidbounce/event/JumpEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class ReverseStep
extends Module {
    public final FloatValue motionValue = new FloatValue("Motion", 1.0f, 0.21f, 1.0f);
    public boolean jumped;

    @EventTarget(ignoreCondition=true)
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2.getOnGround()) {
            this.jumped = false;
        }
        if (ReverseStep.jawqJGrCqhLG(iEntityPlayerSP2.getMotionY(), 0.0) > 0) {
            this.jumped = true;
        }
        if (!this.getState()) {
            return;
        }
        if (BlockUtils.collideBlock(iEntityPlayerSP2.getEntityBoundingBox(), (Function1<? super IBlock, Boolean>)new net.ccbluex.liquidbounce.features.module.modules.movement.ReverseStep$onUpdate$Recovered1(MinecraftInstance.classProvider)) || BlockUtils.collideBlock(MinecraftInstance.classProvider.createAxisAlignedBB(iEntityPlayerSP2.getEntityBoundingBox().getMaxX(), iEntityPlayerSP2.getEntityBoundingBox().getMaxY(), iEntityPlayerSP2.getEntityBoundingBox().getMaxZ(), iEntityPlayerSP2.getEntityBoundingBox().getMinX(), iEntityPlayerSP2.getEntityBoundingBox().getMinY() - 0.01, iEntityPlayerSP2.getEntityBoundingBox().getMinZ()), (Function1<? super IBlock, Boolean>)new net.ccbluex.liquidbounce.features.module.modules.movement.ReverseStep$onUpdate$Recovered2(MinecraftInstance.classProvider))) {
            return;
        }
        if (!(MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown() || iEntityPlayerSP2.getOnGround() || iEntityPlayerSP2.getMovementInput().getJump() || ReverseStep.kEcyKxkAqFitWuk(iEntityPlayerSP2.getMotionY(), 0.0) > 0 || ReverseStep.BCtBLWUIbqlRQsZjuW(iEntityPlayerSP2.getFallDistance(), 1.0f) > 0 || this.jumped)) {
            iEntityPlayerSP2.setMotionY(-((Number)this.motionValue.get()).floatValue());
        }
    }

    @EventTarget(ignoreCondition=true)
    public final void onJump(@Nullable JumpEvent jumpEvent) {
        this.jumped = true;
    }

    private static int BCtBLWUIbqlRQsZjuW(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int jawqJGrCqhLG(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int kEcyKxkAqFitWuk(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

