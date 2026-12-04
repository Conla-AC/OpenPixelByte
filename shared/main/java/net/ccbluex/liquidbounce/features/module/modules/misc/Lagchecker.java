/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.play.server.SPacketChat
 *  net.minecraft.network.play.server.SPacketPlayerPosLook
 *  net.minecraft.util.text.ITextComponent
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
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
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Lagchecker", category=ModuleCategory.MISC, description="Lagchecker")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0010H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/Lagchecker;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "Debug", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "FlagValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "a", "", "b", "onDisable", "", "onPacket", "event", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Lagchecker
extends Module {
    public final IntegerValue FlagValue = new IntegerValue("FlagValue", 10, 1, 100);
    public final BoolValue Debug = new BoolValue("Debug", true);
    public int a;
    public int b;

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Object t;
        block9: {
            Object object;
            IPacket iPacket;
            net.minecraft.network.Packet<?> chatPacket;
            block10: {
                Intrinsics.checkParameterIsNotNull(packetEvent, "event");
                iPacket = packetEvent.getPacket();
                boolean bl = false;
                IPacket iPacket2 = iPacket;
                if (iPacket2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
                }
                t = ((PacketImpl)iPacket2).getWrapped();
                object = packetEvent.getPacket();
                boolean bl2 = false;
                IPacket iPacket3 = (IPacket)object;
                if (iPacket3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
                }
                chatPacket = ((PacketImpl)iPacket3).getWrapped();
                if (!(chatPacket instanceof SPacketChat)) break block9;
                ITextComponent iTextComponent = ((SPacketChat)chatPacket).func_148915_c();
                Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
                String string = iTextComponent.func_150260_c();
                Intrinsics.checkExpressionValueIsNotNull(string, "packet.chatComponent.unformattedText");
                if (StringsKt.contains$default((CharSequence)string, ":", false, 2, null)) break block9;
                ITextComponent iTextComponent2 = ((SPacketChat)chatPacket).func_148915_c();
                Intrinsics.checkExpressionValueIsNotNull(iTextComponent2, "packet.chatComponent");
                String string2 = iTextComponent2.func_150260_c();
                Intrinsics.checkExpressionValueIsNotNull(string2, "packet.chatComponent.unformattedText");
                if (StringsKt.startsWith$default(string2, "\u8d77\u5e8a\u6218\u4e89", false, 2, null)) break block10;
                ITextComponent iTextComponent3 = ((SPacketChat)chatPacket).func_148915_c();
                Intrinsics.checkExpressionValueIsNotNull(iTextComponent3, "packet.chatComponent");
                String string3 = iTextComponent3.func_150260_c();
                Intrinsics.checkExpressionValueIsNotNull(string3, "packet.chatComponent.unformattedText");
                if (StringsKt.startsWith$default(string3, "[\u8d77\u5e8a\u6218\u4e89", false, 2, null)) break block10;
                ITextComponent iTextComponent4 = ((SPacketChat)chatPacket).func_148915_c();
                Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "packet.chatComponent");
                String string4 = iTextComponent4.func_150260_c();
                Intrinsics.checkExpressionValueIsNotNull(string4, "packet.chatComponent.unformattedText");
                if (!StringsKt.startsWith$default(string4, "\u82b1\u96e8\u5ead", false, 2, null)) break block9;
            }
            ITextComponent iTextComponent = ((SPacketChat)chatPacket).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
            object = iTextComponent.func_150260_c();
            Matcher matcher = Pattern.compile("\u6e38\u620f\u5f00\u59cb").matcher((CharSequence)object);
            Matcher matcher2 = Pattern.compile("\u606d\u559c").matcher((CharSequence)object);
            if (matcher.find() || matcher2.find()) {
                this.b = 0;
                this.a = 0;
                if (((Boolean)this.Debug.get()).booleanValue()) {
                    ClientUtils.displayChatMessage("\u00a78[\u00a7c\u00a7PixelByte\u00a78]\u00a7c\u00a7dFlag\u6e05\u9664");
                }
            }
        }
        if (t instanceof SPacketPlayerPosLook && this.b >= 20) {
            ++this.a;
            if (((Boolean)this.Debug.get()).booleanValue()) {
                ClientUtils.displayChatMessage("\u00a78[\u00a7c\u00a7PixelByte\u00a78]\u00a7c\u00a7dFlag:" + this.a);
            }
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block9: {
            block8: {
                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                ++this.b;
                if (this.a == ((Number)this.FlagValue.get()).intValue()) {
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    iEntityPlayerSP.sendChatMessage("/hub");
                    this.a = 0;
                    if (((Boolean)this.Debug.get()).booleanValue()) {
                        ClientUtils.displayChatMessage("\u00a78[\u00a7c\u00a7PixelByte\u00a78]\u00a7c\u00a7dFlag\u6e05\u9664");
                    }
                }
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (Lagchecker.EoFCaxlpTWIRQmYh(iEntityPlayerSP.getHealth(), 0.0f) <= 0) break block8;
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                if (!iEntityPlayerSP2.isDead()) break block9;
            }
            this.b = -100;
        }
    }

    @Override
    public void onDisable() {
        this.a = 0;
        this.b = 0;
    }

    private static int EoFCaxlpTWIRQmYh(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

