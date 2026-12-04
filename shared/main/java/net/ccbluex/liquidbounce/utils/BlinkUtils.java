/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.INetHandlerPlayServer
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils;

import java.math.BigInteger;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.PacketUtils;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayServer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010'\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J&\u0010*\u001a\u00020+2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010,\u001a\u00020\u00072\b\b\u0002\u0010-\u001a\u00020\u0004J\u0012\u0010.\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020)H\u0002J\u0012\u0010/\u001a\u00020\u00072\n\u00100\u001a\u0006\u0012\u0002\b\u00030\"J0\u00101\u001a\u00020+2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010,\u001a\u00020\u00072\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u0004J\u0006\u00103\u001a\u00020+Jt\u00103\u001a\u00020+2\b\b\u0002\u00104\u001a\u00020\u00072\b\b\u0002\u00105\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u00020\u00072\b\b\u0002\u00107\u001a\u00020\u00072\b\b\u0002\u00108\u001a\u00020\u00072\b\b\u0002\u00109\u001a\u00020\u00072\b\b\u0002\u0010:\u001a\u00020\u00072\b\b\u0002\u0010;\u001a\u00020\u00072\b\b\u0002\u0010<\u001a\u00020\u00072\b\b\u0002\u0010=\u001a\u00020\u00072\b\b\u0002\u0010>\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000b\u00a8\u0006?"}, d2={"Lnet/ccbluex/liquidbounce/utils/BlinkUtils;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "Invalid_Type", "", "MisMatch_Type", "abilitiesStat", "", "getAbilitiesStat", "()Z", "setAbilitiesStat", "(Z)V", "actionStat", "getActionStat", "setActionStat", "interactStat", "getInteractStat", "setInteractStat", "invStat", "getInvStat", "setInvStat", "keepAliveStat", "getKeepAliveStat", "setKeepAliveStat", "movingPacketStat", "getMovingPacketStat", "setMovingPacketStat", "otherPacket", "getOtherPacket", "setOtherPacket", "packetToggleStat", "", "playerBuffer", "Ljava/util/LinkedList;", "Lnet/minecraft/network/Packet;", "Lnet/minecraft/network/play/INetHandlerPlayServer;", "transactionStat", "getTransactionStat", "setTransactionStat", "bufferSize", "packetType", "", "clearPacket", "", "onlySelected", "amount", "isBlacklisted", "pushPacket", "packets", "releasePacket", "minBuff", "setBlinkState", "off", "release", "all", "packetMoving", "packetTransaction", "packetKeepAlive", "packetAction", "packetAbilities", "packetInventory", "packetInteract", "other", "LiquidBounce"})
public final class BlinkUtils
extends MinecraftInstance {
    public static final LinkedList<Packet<INetHandlerPlayServer>> playerBuffer;
    public static final int Invalid_Type;
    public static final int MisMatch_Type;
    public static boolean movingPacketStat;
    public static boolean transactionStat;
    public static boolean keepAliveStat;
    public static boolean actionStat;
    public static boolean abilitiesStat;
    public static boolean invStat;
    public static boolean interactStat;
    public static boolean otherPacket;
    public static boolean[] packetToggleStat;
    public static final BlinkUtils INSTANCE;

    public final boolean getMovingPacketStat() {
        return movingPacketStat;
    }

    public final void setMovingPacketStat(boolean bl) {
        movingPacketStat = bl;
    }

    public final boolean getTransactionStat() {
        return transactionStat;
    }

    public final void setTransactionStat(boolean bl) {
        transactionStat = bl;
    }

    public final boolean getKeepAliveStat() {
        return keepAliveStat;
    }

    public final void setKeepAliveStat(boolean bl) {
        keepAliveStat = bl;
    }

    public final boolean getActionStat() {
        return actionStat;
    }

    public final void setActionStat(boolean bl) {
        actionStat = bl;
    }

    public final boolean getAbilitiesStat() {
        return abilitiesStat;
    }

    public final void setAbilitiesStat(boolean bl) {
        abilitiesStat = bl;
    }

    public final boolean getInvStat() {
        return invStat;
    }

    public final void setInvStat(boolean bl) {
        invStat = bl;
    }

    public final boolean getInteractStat() {
        return interactStat;
    }

    public final void setInteractStat(boolean bl) {
        interactStat = bl;
    }

    public final boolean getOtherPacket() {
        return otherPacket;
    }

    public final void setOtherPacket(boolean bl) {
        otherPacket = bl;
    }

    public final void releasePacket(@Nullable String string, boolean bl, int n, int n2) {
        int n3 = 0;
        String string2 = string;
        if (string2 == null) {
            n3 = -1;
            for (Packet packet : playerBuffer) {
                String string3 = packet.getClass().getSimpleName();
                Intrinsics.checkExpressionValueIsNotNull(string3, "packets.javaClass.simpleName");
                int n4 = 1;
                int n5 = new BigInteger(StringsKt.substring(string3, new IntRange(n4, 2)), 16).intValue();
                if (packetToggleStat[n5] || !bl) {
                    Packet packet2 = packet;
                    Intrinsics.checkExpressionValueIsNotNull(packet2, "packets");
                    PacketUtils.sendPacketNoEvent((Packet<INetHandlerPlayServer>)packet2);
                }
                if (-" ".length() == -" ".length()) continue;
                return;
            }
        } else {
            LinkedList<Packet> linkedList = new LinkedList<Packet>();
            for (Packet packet : playerBuffer) {
                String string4 = packet.getClass().getSimpleName();
                if (StringsKt.equals(string4, string, true)) {
                    linkedList.add(packet);
                }
                if ("  ".length() > -" ".length()) continue;
                return;
            }
            while (linkedList.size() > n2 && (n3 < n || n <= 0)) {
                Object e = linkedList.pop();
                Intrinsics.checkExpressionValueIsNotNull(e, "tempBuffer.pop()");
                PacketUtils.sendPacketNoEvent((Packet<INetHandlerPlayServer>)((Packet)e));
                ++n3;
                if (0 == 0) continue;
                return;
            }
        }
        this.clearPacket(string, bl, n3);
    }

    public static void releasePacket$default(BlinkUtils blinkUtils, String string, boolean bl, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = null;
        }
        if ((n3 & 2) != 0) {
            bl = false;
        }
        if ((n3 & 4) != 0) {
            n = -1;
        }
        if ((n3 & 8) != 0) {
            n2 = 0;
        }
        blinkUtils.releasePacket(string, bl, n, n2);
    }

    public final void clearPacket(@Nullable String string, boolean bl, int n) {
        String string2 = string;
        if (string2 == null) {
            LinkedList<Packet> linkedList = new LinkedList<Packet>();
            for (Packet packet : playerBuffer) {
                String string3 = packet.getClass().getSimpleName();
                Intrinsics.checkExpressionValueIsNotNull(string3, "packets.javaClass.simpleName");
                int n2 = 1;
                int n3 = new BigInteger(StringsKt.substring(string3, new IntRange(n2, 2)), 16).intValue();
                if (!packetToggleStat[n3] && bl) {
                    linkedList.add(packet);
                }
                if (-" ".length() < 0) continue;
                return;
            }
            playerBuffer.clear();
            for (Packet packet : linkedList) {
                playerBuffer.add((Packet<INetHandlerPlayServer>)packet);
                if (-" ".length() <= 4) continue;
                return;
            }
        } else {
            int n4 = 0;
            LinkedList<Packet> linkedList = new LinkedList<Packet>();
            for (Packet packet : playerBuffer) {
                String string4 = packet.getClass().getSimpleName();
                if (!StringsKt.equals(string4, string, true)) {
                    linkedList.add(packet);
                    {}
                } else if (++n4 > n) {
                    linkedList.add(packet);
                }
                if (4 == 4) continue;
                return;
            }
            playerBuffer.clear();
            for (Packet packet : linkedList) {
                playerBuffer.add((Packet<INetHandlerPlayServer>)packet);
                if (null == null) continue;
                return;
            }
        }
    }

    public static void clearPacket$default(BlinkUtils blinkUtils, String string, boolean bl, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = null;
        }
        if ((n2 & 2) != 0) {
            bl = false;
        }
        if ((n2 & 4) != 0) {
            n = -1;
        }
        blinkUtils.clearPacket(string, bl, n);
    }

    public final boolean pushPacket(@NotNull Packet<?> packet) {
        Intrinsics.checkParameterIsNotNull(packet, "packets");
        String string = packet.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(string, "packets.javaClass.simpleName");
        int n = 1;
        int n2 = new BigInteger(StringsKt.substring(string, new IntRange(n, 2)), 16).intValue();
        if (packetToggleStat[n2]) {
            String string2 = packet.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(string2, "packets.javaClass.simpleName");
            if (!this.isBlacklisted(string2)) {
                playerBuffer.add((Packet<INetHandlerPlayServer>)packet);
                return true;
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isBlacklisted(String string) {
        String string2 = string;
        switch (string2) {
            case "C01PacketEncryptionResponse": {
                
                {return true;}
                
            }
            case "C00PacketLoginStart": {
                
                {return true;}
                
            }
            case "C00PacketServerQuery": {
                
                {return true;}
                
            }
            case "C00Handshake": {
                
                {return true;}
                
            }
            case "C01PacketPing": {
                
                {return true;}
                
            }
            case "C01PacketChatMessage": {
                
                return true;
            }
        }
        return false;
    }

    public static boolean isBlacklisted$default(BlinkUtils blinkUtils, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = "";
        }
        return blinkUtils.isBlacklisted(string);
    }

    public final void setBlinkState() {
        BlinkUtils.setBlinkState$default(this, true, false, false, false, false, false, false, false, false, false, false, 2046, null);
        BlinkUtils.clearPacket$default(this, null, false, 0, 7, null);
    }

    public final void setBlinkState(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, boolean bl11) {
        boolean bl12;
        boolean bl13;
        boolean bl14;
        boolean bl15;
        boolean bl16;
        boolean bl17;
        boolean bl18;
        boolean bl19;
        if (bl2) {
            BlinkUtils.releasePacket$default(this, null, false, 0, 0, 15, null);
        }
        if (bl4 && !bl || bl3) {
            bl19 = true;
            {}
        } else {
            bl19 = movingPacketStat = false;
        }
        if (bl5 && !bl || bl3) {
            bl18 = true;
            {}
        } else {
            bl18 = transactionStat = false;
        }
        if (bl6 && !bl || bl3) {
            bl17 = true;
            {}
        } else {
            bl17 = keepAliveStat = false;
        }
        if (bl7 && !bl || bl3) {
            bl16 = true;
            {}
        } else {
            bl16 = actionStat = false;
        }
        if (bl8 && !bl || bl3) {
            bl15 = true;
            {}
        } else {
            bl15 = abilitiesStat = false;
        }
        if (bl9 && !bl || bl3) {
            bl14 = true;
            {}
        } else {
            bl14 = invStat = false;
        }
        if (bl10 && !bl || bl3) {
            bl13 = true;
            {}
        } else {
            bl13 = interactStat = false;
        }
        if (bl11 && !bl || bl3) {
            bl12 = true;
            {}
        } else {
            bl12 = otherPacket = false;
        }
        if (bl3) {
            int n = packetToggleStat.length;
            for (int i = 0; i < n; ++i) {
                BlinkUtils.packetToggleStat[i] = true;
                if (4 >= " ".length()) continue;
                return;
            }
        } else {
            int n = packetToggleStat.length;
            block11: for (int i = 0; i < n; ++i) {
                switch (i) {
                    case 0: {
                        BlinkUtils.packetToggleStat[i] = keepAliveStat;
                        if (-" ".length() != "   ".length()) continue block11;
                        return;
                    }
                    case 1: 
                    case 17: 
                    case 18: 
                    case 20: 
                    case 21: 
                    case 23: 
                    case 24: 
                    case 25: {
                        BlinkUtils.packetToggleStat[i] = otherPacket;
                        if (-" ".length() != "  ".length()) continue block11;
                        return;
                    }
                    case 3: 
                    case 4: 
                    case 5: 
                    case 6: {
                        BlinkUtils.packetToggleStat[i] = movingPacketStat;
                        if ("  ".length() > 0) continue block11;
                        return;
                    }
                    case 15: {
                        BlinkUtils.packetToggleStat[i] = transactionStat;
                        if ("   ".length() == "   ".length()) continue block11;
                        return;
                    }
                    case 2: 
                    case 9: 
                    case 10: 
                    case 11: {
                        BlinkUtils.packetToggleStat[i] = actionStat;
                        if (0 == 0) continue block11;
                        return;
                    }
                    case 12: 
                    case 19: {
                        BlinkUtils.packetToggleStat[i] = abilitiesStat;
                        if ("   ".length() <= "   ".length()) continue block11;
                        return;
                    }
                    case 13: 
                    case 14: 
                    case 16: 
                    case 22: {
                        BlinkUtils.packetToggleStat[i] = invStat;
                        if (null == null) continue block11;
                        return;
                    }
                    case 7: 
                    case 8: {
                        BlinkUtils.packetToggleStat[i] = interactStat;
                        if ("  ".length() <= "  ".length()) continue block11;
                        return;
                    }
                }
                if (null == null) continue;
                return;
            }
        }
    }

    public static void setBlinkState$default(BlinkUtils blinkUtils, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, boolean bl11, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            bl3 = false;
        }
        if ((n & 8) != 0) {
            bl4 = movingPacketStat;
        }
        if ((n & 0x10) != 0) {
            bl5 = transactionStat;
        }
        if ((n & 0x20) != 0) {
            bl6 = keepAliveStat;
        }
        if ((n & 0x40) != 0) {
            bl7 = actionStat;
        }
        if ((n & 0x80) != 0) {
            bl8 = abilitiesStat;
        }
        if ((n & 0x100) != 0) {
            bl9 = invStat;
        }
        if ((n & 0x200) != 0) {
            bl10 = interactStat;
        }
        if ((n & 0x400) != 0) {
            bl11 = otherPacket;
        }
        blinkUtils.setBlinkState(bl, bl2, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, bl11);
    }

    public final int bufferSize(@Nullable String string) {
        int n;
        String string2 = string;
        if (string2 == null) {
            n = playerBuffer.size();
            {}
        } else {
            int n2 = 0;
            boolean bl = false;
            for (Packet packet : playerBuffer) {
                String string3 = packet.getClass().getSimpleName();
                if (StringsKt.equals(string3, string, true)) {
                    bl = true;
                    ++n2;
                }
                if (0 == 0) continue;
                return 0;
            }
            if (bl) {
                n = n2;
                {}
            } else {
                n = -302;
            }
        }
        return n;
    }

    public static int bufferSize$default(BlinkUtils blinkUtils, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = null;
        }
        return blinkUtils.bufferSize(string);
    }

    static {
        BlinkUtils blinkUtils;
        MisMatch_Type = -302;
        Invalid_Type = -301;
        INSTANCE = blinkUtils = new BlinkUtils();
        playerBuffer = new LinkedList();
        packetToggleStat = new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
        BlinkUtils.setBlinkState$default(blinkUtils, true, true, false, false, false, false, false, false, false, false, false, 2044, null);
        BlinkUtils.clearPacket$default(blinkUtils, null, false, 0, 7, null);
    }
}

