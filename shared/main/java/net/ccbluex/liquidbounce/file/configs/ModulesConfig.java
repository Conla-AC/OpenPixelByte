/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.Map;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.file.FileConfig;
import net.ccbluex.liquidbounce.file.FileManager;

public class ModulesConfig
extends FileConfig {
    public ModulesConfig(File file) {
        super(file);
    }

    @Override
    public void loadConfig() throws IOException {
        JsonElement jsonElement = new JsonParser().parse((Reader)new BufferedReader(new FileReader(this.getFile())));
        if (jsonElement instanceof JsonNull) {
            return;
        }
        for (Map.Entry entry : jsonElement.getAsJsonObject().entrySet()) {
            Module module = LiquidBounce.moduleManager.getModule((String)entry.getKey());
            if (module != null) {
                JsonObject jsonObject = (JsonObject)entry.getValue();
                module.setState(jsonObject.get("State").getAsBoolean());
                module.setKeyBind(jsonObject.get("KeyBind").getAsInt());
                if (jsonObject.has("Array")) {
                    module.setArray(jsonObject.get("Array").getAsBoolean());
                }
            }
            if ("   ".length() > (0x61 & (0x61 ^ -" ".length()))) continue;
            return;
        }
    }

    @Override
    public void saveConfig() throws IOException {
        JsonObject jsonObject = new JsonObject();
        for (Module module : LiquidBounce.moduleManager.getModules()) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("State", Boolean.valueOf(module.getState()));
            jsonObject2.addProperty("KeyBind", (Number)module.getKeyBind());
            jsonObject2.addProperty("Array", Boolean.valueOf(module.getArray()));
            jsonObject.add(module.getName(), (JsonElement)jsonObject2);
            if ("  ".length() < 4) continue;
            return;
        }
        PrintWriter printWriter = new PrintWriter(new FileWriter(this.getFile()));
        printWriter.println(FileManager.PRETTY_GSON.toJson((JsonElement)jsonObject));
        printWriter.close();
    }
}

