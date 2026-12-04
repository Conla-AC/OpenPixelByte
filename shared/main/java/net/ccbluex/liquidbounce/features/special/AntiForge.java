/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 */
package net.ccbluex.liquidbounce.features.special;

import io.netty.buffer.Unpooled;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

public class AntiForge
extends MinecraftInstance
implements Listenable {
    public static boolean enabled = true;
    public static boolean blockFML = true;
    public static boolean blockProxyPacket = true;
    public static boolean blockPayloadPackets = true;

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (enabled && !mc.isIntegratedServerRunning()) {
            try {
                if (blockProxyPacket && iPacket.getClass().getName().equals("net.minecraftforge.fml.common.network.internal.FMLProxyPacket")) {
                    packetEvent.cancelEvent();
                }
                if (blockPayloadPackets && classProvider.isCPacketCustomPayload(iPacket)) {
                    ICPacketCustomPayload iCPacketCustomPayload = iPacket.asCPacketCustomPayload();
                    if (!iCPacketCustomPayload.getChannelName().startsWith("MC|")) {
                        packetEvent.cancelEvent();
                        {}
                    } else if (iCPacketCustomPayload.getChannelName().equalsIgnoreCase("MC|Brand")) {
                        iCPacketCustomPayload.setData(classProvider.createPacketBuffer(Unpooled.buffer()).writeString("vanilla"));
                    }
                }
                {}
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    @Override
    public boolean handleEvents() {
        return true;
    }
}

