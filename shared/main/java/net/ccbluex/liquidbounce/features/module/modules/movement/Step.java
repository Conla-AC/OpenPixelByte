/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.StatType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.StepConfirmEvent;
import net.ccbluex.liquidbounce.event.StepEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.exploit.Phase;
import net.ccbluex.liquidbounce.features.module.modules.movement.Fly;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Step", description="Allows you to step up blocks.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020$H\u0007J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020(H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/Step;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "delayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "heightValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "isAACStep", "", "isStep", "jumpHeightValue", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "ncpNextStep", "", "spartanSwitch", "stepX", "", "stepY", "stepZ", "tag", "", "getTag", "()Ljava/lang/String;", "timer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "couldStep", "fakeJump", "", "onDisable", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onStep", "Lnet/ccbluex/liquidbounce/event/StepEvent;", "onStepConfirm", "Lnet/ccbluex/liquidbounce/event/StepConfirmEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Step
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Vanilla", "Jump", "NCP", "MotionNCP", "OldNCP", "AAC", "LAAC", "AAC3.3.4", "Spartan", "Rewinside"}, "NCP");
    public final FloatValue heightValue = new FloatValue("Height", 1.0f, 0.6f, 10.0f);
    public final FloatValue jumpHeightValue = new FloatValue("JumpHeight", 0.42f, 0.37f, 0.42f);
    public final IntegerValue delayValue = new IntegerValue("Delay", 0, 0, 500);
    public boolean isStep;
    public double stepX;
    public double stepY;
    public double stepZ;
    public int ncpNextStep;
    public boolean spartanSwitch;
    public boolean isAACStep;
    public final MSTimer timer = new MSTimer();

    @Override
    public void onDisable() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        iEntityPlayerSP2.setStepHeight(0.5f);
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "event");
        String string = (String)this.modeValue.get();
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (StringsKt.equals(string, "jump", true) && iEntityPlayerSP2.isCollidedHorizontally() && iEntityPlayerSP2.getOnGround() && !MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            this.fakeJump();
            iEntityPlayerSP2.setMotionY(((Number)this.jumpHeightValue.get()).floatValue());
            {}
        } else if (StringsKt.equals(string, "laac", true)) {
            if (!(!iEntityPlayerSP2.isCollidedHorizontally() || iEntityPlayerSP2.isOnLadder() || iEntityPlayerSP2.isInWater() || iEntityPlayerSP2.isInLava() || iEntityPlayerSP2.isInWeb())) {
                if (iEntityPlayerSP2.getOnGround() && this.timer.hasTimePassed(((Number)this.delayValue.get()).intValue())) {
                    this.isStep = true;
                    this.fakeJump();
                    IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                    iEntityPlayerSP3.setMotionY(iEntityPlayerSP3.getMotionY() + 0.620000001490116);
                    float f = iEntityPlayerSP2.getRotationYaw() * ((float)Math.PI / 180);
                    IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
                    double d = iEntityPlayerSP4.getMotionX();
                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP4;
                    boolean bl = false;
                    float f2 = (float)Math.sin(f);
                    iEntityPlayerSP5.setMotionX(d - (double)f2 * 0.2);
                    IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP2;
                    d = iEntityPlayerSP6.getMotionZ();
                    iEntityPlayerSP5 = iEntityPlayerSP6;
                    bl = false;
                    f2 = (float)Math.cos(f);
                    iEntityPlayerSP5.setMotionZ(d + (double)f2 * 0.2);
                    this.timer.reset();
                }
                iEntityPlayerSP2.setOnGround(true);
                {}
            } else {
                this.isStep = false;
                {}
            }
        } else if (StringsKt.equals(string, "aac3.3.4", true)) {
            if (iEntityPlayerSP2.isCollidedHorizontally() && MovementUtils.isMoving()) {
                if (iEntityPlayerSP2.getOnGround() && this.couldStep()) {
                    IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP2;
                    iEntityPlayerSP7.setMotionX(iEntityPlayerSP7.getMotionX() * 1.26);
                    IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP2;
                    iEntityPlayerSP8.setMotionZ(iEntityPlayerSP8.getMotionZ() * 1.26);
                    iEntityPlayerSP2.jump();
                    this.isAACStep = true;
                }
                if (this.isAACStep) {
                    IEntityPlayerSP iEntityPlayerSP9 = iEntityPlayerSP2;
                    iEntityPlayerSP9.setMotionY(iEntityPlayerSP9.getMotionY() - 0.015);
                    if (!iEntityPlayerSP2.isUsingItem() && Step.fqMTIKWkdxAaWE(iEntityPlayerSP2.getMovementInput().getMoveStrafe(), 0.0f) == 0) {
                        iEntityPlayerSP2.setJumpMovementFactor(0.3f);
                        {}
                    }
                }
            } else {
                this.isAACStep = false;
                {}
            }
        }
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
        String string = (String)this.modeValue.get();
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (StringsKt.equals(string, "motionncp", true) && iEntityPlayerSP2.isCollidedHorizontally() && !MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
            if (iEntityPlayerSP2.getOnGround() && this.couldStep()) {
                this.fakeJump();
                iEntityPlayerSP2.setMotionY(0.0);
                moveEvent.setY(0.41999998688698);
                this.ncpNextStep = 1;
                {}
            } else if (this.ncpNextStep == 1) {
                moveEvent.setY(0.33319999363422);
                this.ncpNextStep = 2;
                {}
            } else if (this.ncpNextStep == 2) {
                double d = MovementUtils.getDirection();
                moveEvent.setY(0.24813599859094704);
                MoveEvent moveEvent2 = moveEvent;
                boolean bl = false;
                double d2 = Math.sin(d);
                moveEvent2.setX(-d2 * 0.7);
                moveEvent2 = moveEvent;
                bl = false;
                d2 = Math.cos(d);
                moveEvent2.setZ(d2 * 0.7);
                this.ncpNextStep = 0;
                {}
            } else {}
        }
    }

    @EventTarget
    public final void onStep(@NotNull StepEvent stepEvent) {
        String string;
        Intrinsics.checkParameterIsNotNull(stepEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        Module module = LiquidBounce.INSTANCE.getModuleManager().get(Phase.class);
        if (module == null) {
            Intrinsics.throwNpe();
        }
        if (module.getState()) {
            stepEvent.setStepHeight(0.0f);
            return;
        }
        Module module2 = LiquidBounce.INSTANCE.getModuleManager().get(Fly.class);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.movement.Fly");
        }
        Fly fly = (Fly)module2;
        if (fly.getState() && (StringsKt.equals(string = (String)fly.getModeValue().get(), "Hypixel", true) || StringsKt.equals(string, "OtherHypixel", true) || StringsKt.equals(string, "LatestHypixel", true) || StringsKt.equals(string, "Rewinside", true) || StringsKt.equals(string, "Mineplex", true) && iEntityPlayerSP2.getInventory().getCurrentItemInHand() == null)) {
            stepEvent.setStepHeight(0.0f);
            return;
        }
        string = (String)this.modeValue.get();
        if (!iEntityPlayerSP2.getOnGround() || !this.timer.hasTimePassed(((Number)this.delayValue.get()).intValue()) || StringsKt.equals(string, "Jump", true) || StringsKt.equals(string, "MotionNCP", true) || StringsKt.equals(string, "LAAC", true) || StringsKt.equals(string, "AAC3.3.4", true)) {
            iEntityPlayerSP2.setStepHeight(0.5f);
            stepEvent.setStepHeight(0.5f);
            return;
        }
        float f = ((Number)this.heightValue.get()).floatValue();
        iEntityPlayerSP2.setStepHeight(f);
        stepEvent.setStepHeight(f);
        if (Step.EZQzFXAdLATPKTkEs(stepEvent.getStepHeight(), 0.5f) > 0) {
            this.isStep = true;
            this.stepX = iEntityPlayerSP2.getPosX();
            this.stepY = iEntityPlayerSP2.getPosY();
            this.stepZ = iEntityPlayerSP2.getPosZ();
        }
    }

    @EventTarget(ignoreCondition=true)
    public final void onStepConfirm(@NotNull StepConfirmEvent stepConfirmEvent) {
        Intrinsics.checkParameterIsNotNull(stepConfirmEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null || !this.isStep) {
            return;
        }
        if (Step.VxSiAMxjQsRgtd(iEntityPlayerSP.getEntityBoundingBox().getMinY() - this.stepY, 0.5) > 0) {
            String string = (String)this.modeValue.get();
            if (StringsKt.equals(string, "NCP", true) || StringsKt.equals(string, "AAC", true)) {
                this.fakeJump();
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.41999998688698, this.stepZ, false));
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.7531999805212, this.stepZ, false));
                this.timer.reset();
                {}
            } else if (StringsKt.equals(string, "Spartan", true)) {
                boolean bl;
                this.fakeJump();
                if (this.spartanSwitch) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.41999998688698, this.stepZ, false));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.7531999805212, this.stepZ, false));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 1.001335979112147, this.stepZ, false));
                    {}
                } else {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.6, this.stepZ, false));
                }
                if (!this.spartanSwitch) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                this.spartanSwitch = bl;
                this.timer.reset();
                {}
            } else if (StringsKt.equals(string, "Rewinside", true)) {
                this.fakeJump();
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.41999998688698, this.stepZ, false));
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 0.7531999805212, this.stepZ, false));
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(this.stepX, this.stepY + 1.001335979112147, this.stepZ, false));
                this.timer.reset();
                {}
            }
        }
        this.isStep = false;
        this.stepX = 0.0;
        this.stepY = 0.0;
        this.stepZ = 0.0;
    }

    @EventTarget(ignoreCondition=true)
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "event");
        IPacket iPacket = packetEvent.getPacket();
        if (MinecraftInstance.classProvider.isCPacketPlayer(iPacket) && this.isStep && StringsKt.equals((String)this.modeValue.get(), "OldNCP", true)) {
            ICPacketPlayer iCPacketPlayer = iPacket.asCPacketPlayer();
            iCPacketPlayer.setY(iCPacketPlayer.getY() + 0.07);
            this.isStep = false;
        }
    }

    public final void fakeJump() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        iEntityPlayerSP2.setAirBorne(true);
        iEntityPlayerSP2.triggerAchievement(MinecraftInstance.classProvider.getStatEnum(StatType.JUMP_STAT));
    }

    public final boolean couldStep() {
        double d = MovementUtils.getDirection();
        boolean bl = false;
        double d2 = -Math.sin(d) * 0.4;
        boolean bl2 = false;
        double d3 = Math.cos(d) * 0.4;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        return iWorldClient.getCollisionBoxes(iEntityPlayerSP.getEntityBoundingBox().offset(d2, 1.001335979112147, d3)).isEmpty();
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }

    private static int fqMTIKWkdxAaWE(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int EZQzFXAdLATPKTkEs(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int VxSiAMxjQsRgtd(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

