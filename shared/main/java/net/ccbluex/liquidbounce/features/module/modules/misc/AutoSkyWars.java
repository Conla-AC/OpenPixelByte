/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.play.server.SPacketChat
 *  net.minecraft.util.text.ITextComponent
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="AutoSkyWars", category=ModuleCategory.MISC, description="space.bilibili.com/500398541 \u4f5c\u8005\uff1a\u83dc\u7ea7\u73a9\u5bb6 https://www.bilibili.com/read/cv25755876 \u51fa\u5904\uff1abilibili")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/AutoSkyWars;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "TPtimes", "", "Times", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "X", "Y", "Z", "a", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "tag", "", "getTag", "()Ljava/lang/String;", "vanillaSpeedValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "handleEvents", "", "onPacket", "", "event", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class AutoSkyWars
extends Module {
    public final ListValue modeValue = new ListValue("mode", new String[]{"firework", "fly", "Off"}, "Off");
    public final IntegerValue X = new IntegerValue("posX", 0, -100, 100);
    public final IntegerValue Y = new IntegerValue("posY", 10, 2, 50);
    public final IntegerValue Z = new IntegerValue("posZ", 0, -100, 100);
    public final FloatValue vanillaSpeedValue = new FloatValue("FlySpeed", 4.0f, 0.0f, 10.0f);
    public final IntegerValue Times = new IntegerValue("TpTicks", 10, 0, 100);
    public int TPtimes = ((Number)this.Times.get()).intValue();
    public int a;

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        block6: {
            Object t;
            Object object;
            block7: {
                block8: {
                    Intrinsics.checkParameterIsNotNull(packetEvent, "event");
                    object = packetEvent.getPacket();
                    boolean bl = false;
                    IPacket iPacket = (IPacket)object;
                    if (iPacket == null) {
                        throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
                    }
                    t = ((PacketImpl)iPacket).getWrapped();
                    if (!(t instanceof SPacketChat)) break block6;
                    ITextComponent iTextComponent = ((SPacketChat)t).func_148915_c();
                    Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
                    object = iTextComponent.func_150260_c();
                    if (object == null) break block6;
                    ITextComponent iTextComponent2 = ((SPacketChat)t).func_148915_c();
                    Intrinsics.checkExpressionValueIsNotNull(iTextComponent2, "packet.chatComponent");
                    String string = iTextComponent2.func_150260_c();
                    Intrinsics.checkExpressionValueIsNotNull(string, "packet.chatComponent.unformattedText");
                    if (StringsKt.contains$default((CharSequence)string, ":", false, 2, null)) break block7;
                    if (StringsKt.contains((CharSequence)object, "\u606d\u559c", true)) break block8;
                    CharSequence charSequence = (CharSequence)object;
                    StringBuilder stringBuilder = new StringBuilder();
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!StringsKt.contains(charSequence, stringBuilder.append(iEntityPlayerSP.getName()).append(" \u5728\u5730\u56fe").toString(), true) || !StringsKt.contains((CharSequence)object, "\u53d6\u5f97\u4e86\u4e00\u573a\u6e38\u620f\u7684\u80dc\u5229", true)) break block7;
                }
                this.a = -20;
            }
            ITextComponent iTextComponent = ((SPacketChat)t).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
            String string = iTextComponent.func_150260_c();
            Intrinsics.checkExpressionValueIsNotNull(string, "packet.chatComponent.unformattedText");
            if (!StringsKt.contains$default((CharSequence)string, ":", false, 2, null) && StringsKt.contains((CharSequence)object, "\u6b63\u5728\u8fdb\u884c\u5339\u914d", true)) {
                this.a = 0;
            }
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block21: {
            block20: {
                IEntityPlayerSP iEntityPlayerSP;
                float f;
                block22: {
                    Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                    f = ((Number)this.vanillaSpeedValue.get()).floatValue();
                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iEntityPlayerSP = iEntityPlayerSP2;
                    ++this.a;
                    if (this.a < 0) {
                        return;
                    }
                    if (!iEntityPlayerSP.getCapabilities().isFlying()) break block20;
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
                        case "firework": {
                            {
                                {break;}
                                
                            }
                            
                        }
                        case "fly": {
                            
                            {}
                            break block22;
                        }
                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == -562711993 || string.hashCode() == 101491) {
                break block21;
            }
}
                    ClientUtils.displayChatMessage("[ PixelByte ][\u4fee\u6539\u7a7a\u5c9b\u51fa\u751f\u70b9]\u706b\u7bad\u53d1\u5c04\u5668\u30fe(\u273f\uff9f\u25bd\uff9f)\u30ce");
                    iEntityPlayerSP.setPositionAndRotation(iEntityPlayerSP.getPosX() + (double)(((Number)this.X.get()).intValue() / 2), iEntityPlayerSP.getPosY() + (double)(((Number)this.Y.get()).intValue() / 2), iEntityPlayerSP.getPosZ() + (double)(((Number)this.Z.get()).intValue() / 2), iEntityPlayerSP.getRotationYaw(), iEntityPlayerSP.getRotationPitch());
                    {}
                    break block21;
                }
                if (this.TPtimes == 0) {
                    iEntityPlayerSP.setMotionY(0.0);
                    iEntityPlayerSP.setMotionX(0.0);
                    iEntityPlayerSP.setMotionZ(0.0);
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                        IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
                        iEntityPlayerSP3.setMotionY(iEntityPlayerSP3.getMotionY() + (double)f);
                    }
                    if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                        IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
                        iEntityPlayerSP4.setMotionY(iEntityPlayerSP4.getMotionY() - (double)f);
                    }
                    MovementUtils.strafe(f);
                    {}
                } else {
                    ClientUtils.displayChatMessage("[ PixelByte ][\u4fee\u6539\u7a7a\u5c9b\u51fa\u751f\u70b9]\u829c\u6e56!\u8d77\u98de\uff01\uff01");
                    iEntityPlayerSP.setPositionAndRotation(iEntityPlayerSP.getPosX() + (double)(((Number)this.X.get()).intValue() / 2), iEntityPlayerSP.getPosY() + (double)(((Number)this.Y.get()).intValue() / 2), iEntityPlayerSP.getPosZ() + (double)(((Number)this.Z.get()).intValue() / 2), iEntityPlayerSP.getRotationYaw(), iEntityPlayerSP.getRotationPitch());
                    --this.TPtimes;
                    {}
                }
                break block21;
            }
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP != null) {
                {}
            } else {
                return;
            }
            IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
            iEntityPlayerSP5.getCapabilities().setFlying(false);
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            iEntityPlayerSP5.setSpeedInAir(0.02f);
            this.TPtimes = ((Number)this.Times.get()).intValue();
        }
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }
}

