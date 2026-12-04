/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntityVelocity;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Velocity", description="Allows you to modify the amount of knockback you take.", category=ModuleCategory.COMBAT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020 H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/Velocity;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "aacPushXZReducerValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "aacPushYReducerValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "aacv4MotionReducerValue", "horizontalValue", "jump", "", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "reverse2StrengthValue", "reverseHurt", "reverseStrengthValue", "tag", "", "getTag", "()Ljava/lang/String;", "velocityInput", "velocityTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "verticalValue", "onDisable", "", "onJump", "event", "Lnet/ccbluex/liquidbounce/event/JumpEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Velocity
extends Module {
    public final FloatValue horizontalValue = new FloatValue("Horizontal", 0.0f, 0.0f, 1.0f);
    public final FloatValue verticalValue = new FloatValue("Vertical", 0.0f, 0.0f, 1.0f);
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Simple", "AAC", "AACPush", "AACZero", "AACv4", "Reverse", "SmoothReverse", "Jump", "Glitch"}, "Simple");
    public final FloatValue reverseStrengthValue = new FloatValue("ReverseStrength", 1.0f, 0.1f, 1.0f);
    public final FloatValue reverse2StrengthValue = new FloatValue("SmoothReverseStrength", 0.05f, 0.02f, 0.1f);
    public final FloatValue aacPushXZReducerValue = new FloatValue("AACPushXZReducer", 2.0f, 1.0f, 3.0f);
    public final BoolValue aacPushYReducerValue = new BoolValue("AACPushYReducer", true);
    public final FloatValue aacv4MotionReducerValue = new FloatValue("AACv4MotionReducer", 0.62f, 0.0f, 1.0f);
    public MSTimer velocityTimer = new MSTimer();
    public boolean velocityInput;
    public boolean reverseHurt;
    public boolean jump;

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            iEntityPlayerSP.setSpeedInAir(0.02f);
            {}
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block40: {
            block41: {
                block39: {
                    block37: {
                        block43: {
                            block42: {
                                block38: {
                                    Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP2 == null) return;
                                    {}
                                    iEntityPlayerSP = iEntityPlayerSP2;
                                    if (iEntityPlayerSP.isInWater() || iEntityPlayerSP.isInLava() || iEntityPlayerSP.isInWeb()) {
                                        return;
                                    }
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
                                        case "aac": {
                                            
                                            {}
                                            break block37;
                                        }
                                        case "glitch": {
                                            
                                            {}
                                            break block38;
                                        }
                                        case "aacv4": {
                                            
                                            {}
                                            break block39;
                                        }
                                        case "aaczero": {
                                            
                                            {}
                                            break block40;
                                        }
                                        case "aacpush": {
                                            
                                            {}
                                            break block41;
                                        }
                                        case "reverse": {
                                            
                                            {}
                                            break block42;
                                        }
                                        case "jump": {
                                            
                                            {break;}
                                            
                                        }
                                        case "smoothreverse": {
                                            
                                            {}
                                            break block43;
                                        }
                                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 96323 || string.hashCode() == -1243181771 || string.hashCode() == 92570113 || string.hashCode() == -1234264725 || string.hashCode() == -1234547235 || string.hashCode() == 1099846370 || string.hashCode() == 3273774 || string.hashCode() == -1970553484) {
                return;
            }
}
                                    if (iEntityPlayerSP.getHurtTime() != 9 || !iEntityPlayerSP.getOnGround()) return;
                                    iEntityPlayerSP.jump();
                                    if (" ".length() <= 4) return;
                                    return;
                                }
                                iEntityPlayerSP.setNoClip(this.velocityInput);
                                if (iEntityPlayerSP.getHurtTime() == 7) {
                                    iEntityPlayerSP.setMotionY(0.4);
                                }
                                this.velocityInput = false;
                                if ("  ".length() > " ".length()) return;
                                return;
                            }
                            if (!this.velocityInput) {
                                return;
                            }
                            if (!iEntityPlayerSP.getOnGround()) {
                                MovementUtils.strafe(MovementUtils.INSTANCE.getSpeed() * ((Number)this.reverseStrengthValue.get()).floatValue());
                                if ("  ".length() > 0) return;
                                return;
                            }
                            if (!this.velocityTimer.hasTimePassed(80L)) return;
                            this.velocityInput = false;
                            if (0 <= 0) return;
                            return;
                        }
                        if (!this.velocityInput) {
                            iEntityPlayerSP.setSpeedInAir(0.02f);
                            return;
                        }
                        if (iEntityPlayerSP.getHurtTime() > 0) {
                            this.reverseHurt = true;
                        }
                        if (!iEntityPlayerSP.getOnGround()) {
                            if (!this.reverseHurt) return;
                            iEntityPlayerSP.setSpeedInAir(((Number)this.reverse2StrengthValue.get()).floatValue());
                            if ("   ".length() != -" ".length()) return;
                            return;
                        }
                        if (this.velocityTimer.hasTimePassed(80L)) {
                            this.velocityInput = false;
                            this.reverseHurt = false;
                        }
                        if ("  ".length() >= "  ".length()) return;
                        return;
                    }
                    if (!this.velocityInput || !this.velocityTimer.hasTimePassed(80L)) return;
                    IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
                    iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * ((Number)this.horizontalValue.get()).doubleValue());
                    IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
                    iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() * ((Number)this.horizontalValue.get()).doubleValue());
                    this.velocityInput = false;
                    if (null == null) return;
                    return;
                }
                if (iEntityPlayerSP.getHurtTime() <= 0 || iEntityPlayerSP.getOnGround()) return;
                float f = ((Number)this.aacv4MotionReducerValue.get()).floatValue();
                IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
                iEntityPlayerSP5.setMotionX(iEntityPlayerSP5.getMotionX() * (double)f);
                IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP;
                iEntityPlayerSP6.setMotionZ(iEntityPlayerSP6.getMotionZ() * (double)f);
                if (0 <= "  ".length()) return;
                return;
            }
            if (this.jump) {
                if (iEntityPlayerSP.getOnGround()) {
                    this.jump = false;
                    {}
                }
            } else {
                if (iEntityPlayerSP.getHurtTime() > 0 && Velocity.QAJbeYMYLvUcMKrhs(iEntityPlayerSP.getMotionX(), 0.0) != 0 && Velocity.QAJbeYMYLvUcMKrhs(iEntityPlayerSP.getMotionZ(), 0.0) != 0) {
                    iEntityPlayerSP.setOnGround(true);
                }
                if (iEntityPlayerSP.getHurtResistantTime() > 0 && ((Boolean)this.aacPushYReducerValue.get()).booleanValue()) {
                    Module module = LiquidBounce.INSTANCE.getModuleManager().get(Speed.class);
                    if (module == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!module.getState()) {
                        IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP;
                        iEntityPlayerSP7.setMotionY(iEntityPlayerSP7.getMotionY() - 0.014999993);
                    }
                }
            }
            if (iEntityPlayerSP.getHurtResistantTime() < 19) return;
            float f = ((Number)this.aacPushXZReducerValue.get()).floatValue();
            IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP;
            iEntityPlayerSP8.setMotionX(iEntityPlayerSP8.getMotionX() / (double)f);
            IEntityPlayerSP iEntityPlayerSP9 = iEntityPlayerSP;
            iEntityPlayerSP9.setMotionZ(iEntityPlayerSP9.getMotionZ() / (double)f);
            if (" ".length() <= "   ".length()) return;
            return;
        }
        if (iEntityPlayerSP.getHurtTime() > 0) {
            if (!this.velocityInput || iEntityPlayerSP.getOnGround() || Velocity.JUdaRMZpACzLnoBb(iEntityPlayerSP.getFallDistance(), 2.0f) > 0) {
                return;
            }
            IEntityPlayerSP iEntityPlayerSP10 = iEntityPlayerSP;
            iEntityPlayerSP10.setMotionY(iEntityPlayerSP10.getMotionY() - 1.0);
            iEntityPlayerSP.setAirBorne(true);
            iEntityPlayerSP.setOnGround(true);
            if (4 == 4) return;
            return;
        }
        this.velocityInput = false;
        if ("   ".length() != " ".length()) return;
        return;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        block30: {
            IPacket iPacket;
            block29: {
                IEntityPlayerSP iEntityPlayerSP;
                block32: {
                    block31: {
                        Intrinsics.checkParameterIsNotNull(packetEvent, "event");
                        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP2 != null) {
                            {}
                        } else {
                            return;
                        }
                        iEntityPlayerSP = iEntityPlayerSP2;
                        iPacket = packetEvent.getPacket();
                        if (!MinecraftInstance.classProvider.isSPacketEntityVelocity(iPacket)) break block29;
                        ISPacketEntityVelocity iSPacketEntityVelocity = iPacket.asSPacketEntityVelocity();
                        Object object = MinecraftInstance.mc.getTheWorld();
                        if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getEntityByID(iSPacketEntityVelocity.getEntityID())) != null) {
                            {}
                        } else {
                            return;
                        }
                        if (Intrinsics.areEqual(object, iEntityPlayerSP) ^ true) {
                            return;
                        }
                        this.velocityTimer.reset();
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
                            case "aac": {
                                
                                {}
                                break block31;
                            }
                            case "glitch": {
                                
                                {}
                                break block32;
                            }
                            case "aaczero": {
                                
                                {}
                                break block31;
                            }
                            case "simple": {
                                {
                                    {break;}
                                    
                                }
                                
                            }
                            case "reverse": {
                                
                                {}
                                break block31;
                            }
                            case "smoothreverse": {
                                
                                {}
                                break block31;
                            }
                        
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 96323 || string.hashCode() == -1243181771 || string.hashCode() == -1234264725 || string.hashCode() == -902286926 || string.hashCode() == 1099846370 || string.hashCode() == -1970553484) {
                break block30;
            }
}
                        float f = ((Number)this.horizontalValue.get()).floatValue();
                        float f2 = ((Number)this.verticalValue.get()).floatValue();
                        if (Velocity.EYhVPdsVNeIiUFl(f, 0.0f) == 0 && Velocity.EYhVPdsVNeIiUFl(f2, 0.0f) == 0) {
                            packetEvent.cancelEvent();
                        }
                        iSPacketEntityVelocity.setMotionX((int)((float)iSPacketEntityVelocity.getMotionX() * f));
                        iSPacketEntityVelocity.setMotionY((int)((float)iSPacketEntityVelocity.getMotionY() * f2));
                        iSPacketEntityVelocity.setMotionZ((int)((float)iSPacketEntityVelocity.getMotionZ() * f));
                        {}
                        break block30;
                    }
                    this.velocityInput = true;
                    {}
                    break block30;
                }
                if (!iEntityPlayerSP.getOnGround()) {
                    return;
                }
                this.velocityInput = true;
                packetEvent.cancelEvent();
                {}
                break block30;
            }
            if (MinecraftInstance.classProvider.isSPacketExplosion(iPacket)) {
                packetEvent.cancelEvent();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkParameterIsNotNull(jumpEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null || iEntityPlayerSP.isInWater() || iEntityPlayerSP.isInLava() || iEntityPlayerSP.isInWeb()) {
            return;
        }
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
            case "aaczero": {
                
                {break;}
                
            }
            case "aacpush": {
                
                this.jump = true;
                if (iEntityPlayerSP.isCollidedVertically()) return;
                jumpEvent.cancelEvent();
                {return;}
                
            }
        
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == -1234264725 || string.hashCode() == -1234547235) {
                return;
            }
}
        if (iEntityPlayerSP.getHurtTime() <= 0) return;
        jumpEvent.cancelEvent();
        if (null == null) return;
        return;
    }

    private static int JUdaRMZpACzLnoBb(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int QAJbeYMYLvUcMKrhs(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int EYhVPdsVNeIiUFl(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

