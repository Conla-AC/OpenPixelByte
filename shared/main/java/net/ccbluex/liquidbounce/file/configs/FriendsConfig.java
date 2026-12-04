/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonSyntaxException
 */
package net.ccbluex.liquidbounce.file.configs;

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

public class FriendsConfig
extends FileConfig {
    public final List<Friend> friends = new ArrayList<Friend>();

    public FriendsConfig(File file) {
        super(file);
    }

    @Override
    public void loadConfig() throws IOException {
        this.clearFriends();
        try {
            JsonElement jsonElement = new JsonParser().parse((Reader)new BufferedReader(new FileReader(this.getFile())));
            if (jsonElement instanceof JsonNull) {
                return;
            }
            for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                JsonObject jsonObject = jsonElement2.getAsJsonObject();
                this.addFriend(jsonObject.get("playerName").getAsString(), jsonObject.get("alias").getAsString());
                if (-" ".length() <= 0) continue;
                return;
            }
        }
        catch (JsonSyntaxException | IllegalStateException throwable) {
            String string;
            ClientUtils.getLogger().info("[FileManager] Try to load old Friends config...");
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.getFile()));
            while ((string = bufferedReader.readLine()) != null) {
                if (string.contains("{") || string.contains("}")) continue;
                if ((string = string.replace(" ", "").replace("\"", "").replace(",", "")).contains(":")) {
                    String[] stringArray = string.split(":");
                    this.addFriend(stringArray[0], stringArray[1]);
                    if (null == null) continue;
                    return;
                }
                this.addFriend(string);
                if (null == null) continue;
                return;
            }
            bufferedReader.close();
            ClientUtils.getLogger().info("[FileManager] Loaded old Friends config...");
            this.saveConfig();
            ClientUtils.getLogger().info("[FileManager] Saved Friends to new config...");
        }
        {}
    }

    @Override
    public void saveConfig() throws IOException {
        JsonArray jsonArray = new JsonArray();
        for (Friend friend : this.getFriends()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("playerName", friend.getPlayerName());
            jsonObject.addProperty("alias", friend.getAlias());
            jsonArray.add((JsonElement)jsonObject);
            if (0 == 0) continue;
            return;
        }
        PrintWriter printWriter = new PrintWriter(new FileWriter(this.getFile()));
        printWriter.println(FileManager.PRETTY_GSON.toJson((JsonElement)jsonArray));
        printWriter.close();
    }

    public boolean addFriend(String string) {
        return this.addFriend(string, string);
    }

    public boolean addFriend(String string, String string2) {
        if (this.isFriend(string)) {
            return false;
        }
        this.friends.add(new Friend(string, string2));
        return true;
    }

    public boolean removeFriend(String string) {
        if (!this.isFriend(string)) {
            return false;
        }
        this.friends.removeIf(friend -> friend.getPlayerName().equals(string));
        return true;
    }

    public boolean isFriend(String string) {
        for (Friend friend : this.friends) {
            if (friend.getPlayerName().equals(string)) {
                return true;
            }
            if ((0x20 & (0x20 ^ -" ".length())) != "   ".length()) continue;
            return (8 & (8 ^ -" ".length())) != 0;
        }
        return false;
    }

    public void clearFriends() {
        this.friends.clear();
    }

    public List<Friend> getFriends() {
        return this.friends;
    }

    public class Friend {
        public final String playerName;
        public final String alias;

        public Friend(String string, String string2) {
            this.playerName = string;
            this.alias = string2;
        }

        public String getPlayerName() {
            return this.playerName;
        }

        public String getAlias() {
            return this.alias;
        }
    }
}

