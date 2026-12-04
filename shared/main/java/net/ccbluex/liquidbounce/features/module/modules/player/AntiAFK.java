/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="AntiAFK", description="Prevents you from getting kicked for being AFK.", category=ModuleCategory.PLAYER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/player/AntiAFK;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "delayTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "jumpValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "moveValue", "randomTimerDelay", "", "rotateValue", "rotationAngleValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "rotationDelayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "shouldMove", "", "swingDelayTimer", "swingDelayValue", "swingValue", "getRandomMoveKeyBind", "Lnet/ccbluex/liquidbounce/api/minecraft/client/settings/IKeyBinding;", "onDisable", "", "onUpdate", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class AntiAFK
extends Module {
    public final MSTimer swingDelayTimer = new MSTimer();
    public final MSTimer delayTimer = new MSTimer();
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Old", "Random", "Custom"}, "Random");
    public final IntegerValue swingDelayValue = new IntegerValue("SwingDelay", 100, 0, 1000);
    public final IntegerValue rotationDelayValue = new IntegerValue("RotationDelay", 100, 0, 1000);
    public final FloatValue rotationAngleValue = new FloatValue("RotationAngle", 1.0f, -180.0f, 180.0f);
    public final BoolValue jumpValue = new BoolValue("Jump", true);
    public final BoolValue moveValue = new BoolValue("Move", true);
    public final BoolValue rotateValue = new BoolValue("Rotate", true);
    public final BoolValue swingValue = new BoolValue("Swing", true);
    public boolean shouldMove;
    public long randomTimerDelay = 500L;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block27: {
            block26: {
                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) return;
                {}
                iEntityPlayerSP = iEntityPlayerSP2;
                String string = (String)this.modeValue.get();
                boolean bl = false;
                String string2 = string;
                if (string2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string3 = string2.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                string = string3;
                switch (string) {
                    case "random": {
                        
                        {}
                        break block26;
                    }
                    case "old": {
                        
                        {break;}
                        
                    }
                    case "custom": {
                        
                        {}
                        break block27;
                    }
                
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == -938285885 || string.hashCode() == 110119 || string.hashCode() == -1349088399) {
                return;
            }
}
                MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(true);
                if (!this.delayTimer.hasTimePassed(500L)) return;
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
                iEntityPlayerSP3.setRotationYaw(iEntityPlayerSP3.getRotationYaw() + 180.0f);
                this.delayTimer.reset();
                if ("  ".length() < "   ".length()) return;
                return;
            }
            IKeyBinding iKeyBinding = this.getRandomMoveKeyBind();
            if (iKeyBinding == null) {
                Intrinsics.throwNpe();
            }
            iKeyBinding.setPressed(this.shouldMove);
            if (!this.delayTimer.hasTimePassed(this.randomTimerDelay)) {
                return;
            }
            this.shouldMove = false;
            this.randomTimerDelay = 500L;
            switch (RandomUtils.nextInt(0, 6)) {
                case 0: {
                    if (iEntityPlayerSP.getOnGround()) {
                        iEntityPlayerSP.jump();
                    }
                    this.delayTimer.reset();
                    if ("  ".length() >= 0) return;
                    return;
                }
                case 1: {
                    if (!iEntityPlayerSP.isSwingInProgress()) {
                        iEntityPlayerSP.swingItem();
                    }
                    this.delayTimer.reset();
                    if (-5 < 0) return;
                    return;
                }
                case 2: {
                    this.randomTimerDelay = RandomUtils.nextInt(0, 1000);
                    this.shouldMove = true;
                    this.delayTimer.reset();
                    if (5 > 0) return;
                    return;
                }
                case 3: {
                    iEntityPlayerSP.getInventory().setCurrentItem(RandomUtils.nextInt(0, 9));
                    MinecraftInstance.mc.getPlayerController().updateController();
                    this.delayTimer.reset();
                    if ((0x63 & (0x63 ^ -" ".length())) == 0) return;
                    return;
                }
                case 4: {
                    IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
                    iEntityPlayerSP4.setRotationYaw(iEntityPlayerSP4.getRotationYaw() + RandomUtils.INSTANCE.nextFloat(-180.0f, 180.0f));
                    this.delayTimer.reset();
                    if (-" ".length() < 0) return;
                    return;
                }
                case 5: {
                    if (AntiAFK.WLnpdDFNqxDXhNzC(iEntityPlayerSP.getRotationPitch(), -90) <= 0 || AntiAFK.axdfFLiKTTFBG(iEntityPlayerSP.getRotationPitch(), 90) >= 0) {
                        iEntityPlayerSP.setRotationPitch(0.0f);
                    }
                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
                    iEntityPlayerSP5.setRotationPitch(iEntityPlayerSP5.getRotationPitch() + RandomUtils.INSTANCE.nextFloat(-10.0f, 10.0f));
                    this.delayTimer.reset();
                    if (-"  ".length() <= 0) return;
                    return;
                }
            }
            if (null == null) return;
            return;
        }
        if (((Boolean)this.moveValue.get()).booleanValue()) {
            MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(true);
        }
        if (((Boolean)this.jumpValue.get()).booleanValue() && iEntityPlayerSP.getOnGround()) {
            iEntityPlayerSP.jump();
        }
        if (((Boolean)this.rotateValue.get()).booleanValue() && this.delayTimer.hasTimePassed(((Number)this.rotationDelayValue.get()).intValue())) {
            IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP;
            iEntityPlayerSP6.setRotationYaw(iEntityPlayerSP6.getRotationYaw() + ((Number)this.rotationAngleValue.get()).floatValue());
            if (AntiAFK.WLnpdDFNqxDXhNzC(iEntityPlayerSP.getRotationPitch(), -90) <= 0 || AntiAFK.axdfFLiKTTFBG(iEntityPlayerSP.getRotationPitch(), 90) >= 0) {
                iEntityPlayerSP.setRotationPitch(0.0f);
            }
            IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP;
            iEntityPlayerSP7.setRotationPitch(iEntityPlayerSP7.getRotationPitch() + (RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f) * 2.0f - 1.0f));
            this.delayTimer.reset();
        }
        if (!((Boolean)this.swingValue.get()).booleanValue() || iEntityPlayerSP.isSwingInProgress() || !this.swingDelayTimer.hasTimePassed(((Number)this.swingDelayValue.get()).intValue())) return;
        iEntityPlayerSP.swingItem();
        this.swingDelayTimer.reset();
        if ("  ".length() < "   ".length()) return;
        return;
    }

    public final IKeyBinding getRandomMoveKeyBind() {
        switch (RandomUtils.nextInt(0, 4)) {
            case 0: {
                return MinecraftInstance.mc.getGameSettings().getKeyBindRight();
            }
            case 1: {
                return MinecraftInstance.mc.getGameSettings().getKeyBindLeft();
            }
            case 2: {
                return MinecraftInstance.mc.getGameSettings().getKeyBindBack();
            }
            case 3: {
                return MinecraftInstance.mc.getGameSettings().getKeyBindForward();
            }
        }
        return null;
    }

    @Override
    public void onDisable() {
        if (!MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindForward())) {
            MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(false);
        }
    }

    private static int axdfFLiKTTFBG(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int WLnpdDFNqxDXhNzC(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

