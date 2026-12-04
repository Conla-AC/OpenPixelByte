/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.play.server.SPacketChat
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
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.recovered.custom.SoundPlayer;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.InfosUtils.Recorder;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotifyType;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="AutoGG", category=ModuleCategory.MISC, description="\u81ea\u52a8GG")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/AutoGG;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "WinSound", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "ggMsgValue", "Lnet/ccbluex/liquidbounce/value/TextValue;", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "tag", "", "getTag", "()Ljava/lang/String;", "handleEvents", "", "onPacket", "", "event", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "LiquidBounce"})
public final class AutoGG
extends Module {
    public final ListValue modeValue = new ListValue("Server", new String[]{"4v4", "off", "sw"}, "4v4");
    public final BoolValue WinSound = new BoolValue("WinSound", false);
    public final TextValue ggMsgValue = new TextValue("GGMsg", "[PixelByte]GG");

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Object t;
        Object object;
        block11: {
            Intrinsics.checkParameterIsNotNull(packetEvent, "event");
            object = packetEvent.getPacket();
            boolean bl = false;
            IPacket iPacket = (IPacket)object;
            if (iPacket == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
            }
            t = ((PacketImpl)iPacket).getWrapped();
            if (!(t instanceof SPacketChat)) return;
            ITextComponent iTextComponent = ((SPacketChat)t).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
            object = iTextComponent.func_150260_c();
            String string = (String)this.modeValue.get();
            int n = 0;
            String string2 = string;
            if (string2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string3 = string2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
            string = string3;
            switch (string) {
                case "4v4": {
                    
                    {break;}
                    
                }
                case "sw": {
                    
                    {}
                    break block11;
                }
            
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 53682 || string.hashCode() == 3684) {
                return;
            }
}
            Object object2 = object;
            Intrinsics.checkExpressionValueIsNotNull(object2, "text");
            if (!StringsKt.contains((CharSequence)object2, "\u8bbe\u7f6e\u4e00\u4e2a\u65b0\u7684\u8bb0\u5f55", true)) return;
            LiquidBounce.INSTANCE.getHud().addNotification(new Notification(this.getName(), "GG", NotifyType.WARNING, 0, 0, 24, null));
            if (((Boolean)this.WinSound.get()).booleanValue()) {
                new SoundPlayer().playSound(SoundPlayer.SoundType.VICTORY, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
            }
            ClientUtils.displayChatMessage("\u00a7c[PixelByte]\u606d\u559c\u80dc\u5229\uff01");
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            iEntityPlayerSP.sendChatMessage("@" + (String)this.ggMsgValue.get());
            Recorder recorder = Recorder.INSTANCE;
            n = recorder.getTotalPlayed();
            recorder.setTotalPlayed(n + 1);
            if (null == null) return;
            return;
        }
        Pattern pattern = Pattern.compile("\u4f60\u5728\u5730\u56fe (.*?)\\(");
        ITextComponent iTextComponent = ((SPacketChat)t).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
        Matcher matcher = pattern.matcher(iTextComponent.func_150260_c());
        Object object3 = object;
        Intrinsics.checkExpressionValueIsNotNull(object3, "text");
        if (!StringsKt.contains((CharSequence)object3, "\u4f60\u73b0\u5728\u662f\u89c2\u5bdf\u8005\u72b6\u6001. \u6309E\u6253\u5f00\u83dc\u5355.", true)) return;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        iEntityPlayerSP.sendChatMessage("@" + (String)this.ggMsgValue.get());
        ClientUtils.displayChatMessage("\u00a7c[PixelByte]\u606d\u559c\u80dc\u5229\uff01");
        if (((Boolean)this.WinSound.get()).booleanValue()) {
            new SoundPlayer().playSound(SoundPlayer.SoundType.VICTORY, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
        }
        LiquidBounce.INSTANCE.getHud().addNotification(new Notification("game over", "GG", NotifyType.WARNING, 0, 0, 24, null));
        if (" ".length() != 4) return;
        return;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }

    @Override
    public boolean handleEvents() {
        return true;
    }
}

