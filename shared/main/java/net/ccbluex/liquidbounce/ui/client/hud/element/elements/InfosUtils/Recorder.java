/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.network.handshake.client.C00Handshake
 *  net.minecraft.network.play.server.SPacketChat
 *  net.minecraft.network.play.server.SPacketTitle
 *  net.minecraft.util.text.ITextComponent
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements.InfosUtils;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.network.play.server.SPacketTitle;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0003J\u0010\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020(H\u0003J\u0010\u0010)\u001a\u00020$2\u0006\u0010%\u001a\u00020*H\u0003R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b\u00a8\u0006+"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/InfosUtils/Recorder;", "Lnet/ccbluex/liquidbounce/event/Listenable;", "()V", "ban", "", "getBan", "()I", "setBan", "(I)V", "killCounts", "getKillCounts", "setKillCounts", "startTime", "", "getStartTime", "()J", "setStartTime", "(J)V", "syncEntity", "Lnet/minecraft/entity/EntityLivingBase;", "getSyncEntity", "()Lnet/minecraft/entity/EntityLivingBase;", "setSyncEntity", "(Lnet/minecraft/entity/EntityLivingBase;)V", "totalPlayed", "getTotalPlayed", "setTotalPlayed", "totalPlayed2", "getTotalPlayed2", "setTotalPlayed2", "win", "getWin", "setWin", "handleEvents", "", "onAttack", "", "event", "Lnet/ccbluex/liquidbounce/event/AttackEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Recorder
implements Listenable {
    @Nullable
    public static EntityLivingBase syncEntity;
    public static int killCounts;
    public static int totalPlayed;
    public static int totalPlayed2;
    public static int win;
    public static int ban;
    public static long startTime;
    public static final Recorder INSTANCE;

    @Nullable
    public final EntityLivingBase getSyncEntity() {
        return syncEntity;
    }

    public final void setSyncEntity(@Nullable EntityLivingBase entityLivingBase) {
        syncEntity = entityLivingBase;
    }

    public final int getKillCounts() {
        return killCounts;
    }

    public final void setKillCounts(int n) {
        killCounts = n;
    }

    public final int getTotalPlayed() {
        return totalPlayed;
    }

    public final void setTotalPlayed(int n) {
        totalPlayed = n;
    }

    public final int getTotalPlayed2() {
        return totalPlayed2;
    }

    public final void setTotalPlayed2(int n) {
        totalPlayed2 = n;
    }

    public final int getWin() {
        return win;
    }

    public final void setWin(int n) {
        win = n;
    }

    public final int getBan() {
        return ban;
    }

    public final void setBan(int n) {
        ban = n;
    }

    public final long getStartTime() {
        return startTime;
    }

    public final void setStartTime(long l) {
        startTime = l;
    }

    @EventTarget
    public final void onAttack(AttackEvent attackEvent) {
        syncEntity = (EntityLivingBase)attackEvent.getTargetEntity();
    }

    @EventTarget
    public final void onUpdate(UpdateEvent updateEvent) {
        if (syncEntity != null) {
            EntityLivingBase entityLivingBase = syncEntity;
            if (entityLivingBase == null) {
                Intrinsics.throwNpe();
            }
            if (entityLivingBase.field_70128_L) {
                ++killCounts;
                syncEntity = null;
            }
        }
    }

    @EventTarget
    public final void onPacket(PacketEvent packetEvent) {
        if (packetEvent.getPacket() instanceof C00Handshake) {
            startTime = System.currentTimeMillis();
        }
        IPacket iPacket = packetEvent.getPacket();
        if (iPacket == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketChat");
        }
        ITextComponent iTextComponent = ((SPacketChat)iPacket).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "(event.packet as SPacketChat).chatComponent");
        String string = iTextComponent.func_150260_c();
        IPacket iPacket2 = packetEvent.getPacket();
        if (iPacket2 instanceof SPacketTitle) {
            int n;
            String string2;
            ITextComponent iTextComponent2 = ((SPacketTitle)iPacket2).func_179805_b();
            if (iTextComponent2 != null) {
                {}
            } else {
                return;
            }
            String string3 = string2 = iTextComponent2.func_150254_d();
            Intrinsics.checkExpressionValueIsNotNull(string3, "title");
            if (StringsKt.startsWith$default(string3, "\u00a76\u00a7l", false, 2, null) && StringsKt.endsWith$default(string2, "\u00a7r", false, 2, null) || StringsKt.startsWith$default(string2, "\u00a7c\u00a7lYOU", false, 2, null) && StringsKt.endsWith$default(string2, "\u00a7r", false, 2, null) || StringsKt.startsWith$default(string2, "\u00a7c\u00a7lGame", false, 2, null) && StringsKt.endsWith$default(string2, "\u00a7r", false, 2, null) || StringsKt.startsWith$default(string2, "\u00a7c\u00a7lWITH", false, 2, null) && StringsKt.endsWith$default(string2, "\u00a7r", false, 2, null) || StringsKt.startsWith$default(string2, "\u00a7c\u00a7lYARR", false, 2, null) && StringsKt.endsWith$default(string2, "\u00a7r", false, 2, null)) {
                n = totalPlayed2;
                totalPlayed2 = n + 1;
            }
            if (StringsKt.startsWith$default(string2, "\u00a76\u00a7l", false, 2, null) && StringsKt.endsWith$default(string2, "\u00a7r", false, 2, null)) {
                n = win;
                win = n + 1;
            }
        }
        String string4 = string;
        Intrinsics.checkExpressionValueIsNotNull(string4, "message");
        if (StringsKt.contains$default((CharSequence)string4, "Reason", false, 2, null)) {
            int n = ban;
            ban = n + 1;
        }
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    static {
        Recorder recorder;
        INSTANCE = recorder = new Recorder();
        startTime = System.currentTimeMillis();
    }
}

