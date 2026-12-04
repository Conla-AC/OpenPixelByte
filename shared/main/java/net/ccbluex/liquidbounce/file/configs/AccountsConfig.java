/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonSyntaxException
 */
package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.file.FileConfig;
import net.ccbluex.liquidbounce.file.FileManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.login.MinecraftAccount;

public class AccountsConfig
extends FileConfig {
    public final List<MinecraftAccount> accounts = new ArrayList<MinecraftAccount>();

    public AccountsConfig(File file) {
        super(file);
    }

    @Override
    public void loadConfig() throws IOException {
        this.clearAccounts();
        try {
            JsonElement jsonElement = new JsonParser().parse((Reader)new BufferedReader(new FileReader(this.getFile())));
            if (jsonElement instanceof JsonNull) {
                return;
            }
            for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                JsonObject jsonObject = jsonElement2.getAsJsonObject();
                JsonElement jsonElement3 = jsonObject.get("name");
                JsonElement jsonElement4 = jsonObject.get("password");
                JsonElement jsonElement5 = jsonObject.get("inGameName");
                if (jsonElement5 == null || jsonElement5.isJsonNull()) {
                    this.addAccount(jsonElement3.getAsString(), jsonElement4.getAsString());
                    {}
                } else if (jsonElement5.isJsonNull() && jsonElement4.isJsonNull()) {
                    this.addAccount(jsonElement3.getAsString());
                    {}
                } else {
                    this.addAccount(jsonElement3.getAsString(), jsonObject.get("password").getAsString(), jsonObject.get("inGameName").getAsString());
                }
                if (null == null) continue;
                return;
            }
        }
        catch (JsonSyntaxException | IllegalStateException throwable) {
            ClientUtils.getLogger().info("[FileManager] Try to load old Accounts config...");
            List list = (List)new Gson().fromJson((Reader)new BufferedReader(new FileReader(this.getFile())), List.class);
            if (list == null) {
                return;
            }
            this.accounts.clear();
            for (String string : (List<String>)list) {
                String[] stringArray = string.split(":");
                if (stringArray.length >= 3) {
                    this.accounts.add(new MinecraftAccount(stringArray[0], stringArray[1], stringArray[2]));
                    {}
                } else if (stringArray.length == 2) {
                    this.accounts.add(new MinecraftAccount(stringArray[0], stringArray[1]));
                    {}
                } else {
                    this.accounts.add(new MinecraftAccount(stringArray[0]));
                }
                if (-4 < 0) continue;
                return;
            }
            ClientUtils.getLogger().info("[FileManager] Loaded old Accounts config...");
            this.saveConfig();
            ClientUtils.getLogger().info("[FileManager] Saved Accounts to new config...");
        }
        {}
    }

    @Override
    public void saveConfig() throws IOException {
        JsonArray jsonArray = new JsonArray();
        for (MinecraftAccount minecraftAccount : this.accounts) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", minecraftAccount.getName());
            jsonObject.addProperty("password", minecraftAccount.getPassword());
            jsonObject.addProperty("inGameName", minecraftAccount.getAccountName());
            jsonArray.add((JsonElement)jsonObject);
            if (-" ".length() < 4) continue;
            return;
        }
        PrintWriter printWriter = new PrintWriter(new FileWriter(this.getFile()));
        printWriter.println(FileManager.PRETTY_GSON.toJson((JsonElement)jsonArray));
        printWriter.close();
    }

    public void addAccount(String string) {
        if (this.accountExists(string)) {
            return;
        }
        this.accounts.add(new MinecraftAccount(string));
    }

    public void addAccount(String string, String string2) {
        if (this.accountExists(string)) {
            return;
        }
        this.accounts.add(new MinecraftAccount(string, string2));
    }

    public void addAccount(String string, String string2, String string3) {
        if (this.accountExists(string)) {
            return;
        }
        this.accounts.add(new MinecraftAccount(string, string2, string3));
    }

    public void removeAccount(int n) {
        this.accounts.remove(n);
    }

    public void removeAccount(MinecraftAccount minecraftAccount) {
        this.accounts.remove(minecraftAccount);
    }

    public boolean accountExists(String string) {
        for (MinecraftAccount minecraftAccount : this.accounts) {
            if (minecraftAccount.getName().equals(string)) {
                return true;
            }
            if (5 > 0) continue;
            return 0 != 0;
        }
        return false;
    }

    public void clearAccounts() {
        this.accounts.clear();
    }

    public List<MinecraftAccount> getAccounts() {
        return this.accounts;
    }
}

