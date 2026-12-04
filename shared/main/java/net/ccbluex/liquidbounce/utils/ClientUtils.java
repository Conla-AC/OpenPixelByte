/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.ccbluex.liquidbounce.utils;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.network.login.server.ISPacketEncryptionRequest;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SideOnly(value=Side.CLIENT)
public final class ClientUtils
extends MinecraftInstance {
    public static final Logger logger = LogManager.getLogger((String)"LiquidBounce");

    public static Logger getLogger() {
        return logger;
    }

    public static void disableFastRender() {
        LiquidBounce.wrapper.getFunctions().disableFastRender();
    }

    public static void sendEncryption(INetworkManager iNetworkManager, SecretKey secretKey, PublicKey publicKey, ISPacketEncryptionRequest iSPacketEncryptionRequest) {
        iNetworkManager.sendPacket(classProvider.createCPacketEncryptionResponse(secretKey, publicKey, iSPacketEncryptionRequest.getVerifyToken()), () -> {
            iNetworkManager.enableEncryption(secretKey);
            return null;
        });
    }

    public static int reAlpha(int n, float f) {
        Color color = new Color(n);
        float f2 = 0.003921569f * (float)color.getRed();
        float f3 = 0.003921569f * (float)color.getGreen();
        float f4 = 0.003921569f * (float)color.getBlue();
        return new Color(f2, f3, f4, f).getRGB();
    }

    public static void displayChatMessage(String string) {
        if (mc.getThePlayer() == null) {
            ClientUtils.getLogger().info("(MCChat)" + string);
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("text", string);
        mc.getThePlayer().addChatMessage(LiquidBounce.wrapper.getFunctions().jsonToComponent(jsonObject.toString()));
    }
}

