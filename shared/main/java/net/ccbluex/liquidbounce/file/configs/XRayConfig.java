/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 */
package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.features.module.modules.render.XRay;
import net.ccbluex.liquidbounce.file.FileConfig;
import net.ccbluex.liquidbounce.file.FileManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;

public class XRayConfig
extends FileConfig {
    public XRayConfig(File file) {
        super(file);
    }

    @Override
    public void loadConfig() throws IOException {
        XRay xRay = (XRay)LiquidBounce.moduleManager.getModule(XRay.class);
        if (xRay == null) {
            ClientUtils.getLogger().error("[FileManager] Failed to find xray module.");
            return;
        }
        JsonArray jsonArray = new JsonParser().parse((Reader)new BufferedReader(new FileReader(this.getFile()))).getAsJsonArray();
        xRay.getXrayBlocks().clear();
        for (JsonElement jsonElement : jsonArray) {
            IBlock iBlock;
            block6: {
                iBlock = LiquidBounce.wrapper.getFunctions().getBlockFromName(jsonElement.getAsString());
                if (!xRay.getXrayBlocks().contains(iBlock)) break block6;
                ClientUtils.getLogger().error("[FileManager] Skipped xray block '" + iBlock.getRegistryName() + "' because the block is already added.");
                if (" ".length() != "   ".length()) continue;
                return;
            }
            try {
                xRay.getXrayBlocks().add(iBlock);
                {}
            }
            catch (Throwable throwable) {
                ClientUtils.getLogger().error("[FileManager] Failed to add block to xray.", throwable);
            }
            if (0 == 0) continue;
            return;
        }
    }

    @Override
    public void saveConfig() throws IOException {
        XRay xRay = (XRay)LiquidBounce.moduleManager.getModule(XRay.class);
        if (xRay == null) {
            ClientUtils.getLogger().error("[FileManager] Failed to find xray module.");
            return;
        }
        JsonArray jsonArray = new JsonArray();
        for (IBlock iBlock : xRay.getXrayBlocks()) {
            jsonArray.add(FileManager.PRETTY_GSON.toJsonTree((Object)LiquidBounce.wrapper.getFunctions().getIdFromBlock(iBlock)));
            if ("  ".length() != " ".length()) continue;
            return;
        }
        PrintWriter printWriter = new PrintWriter(new FileWriter(this.getFile()));
        printWriter.println(FileManager.PRETTY_GSON.toJson((JsonElement)jsonArray));
        printWriter.close();
    }
}

