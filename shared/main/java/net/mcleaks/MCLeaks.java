/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.mcleaks;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import net.mcleaks.Callback;
import net.mcleaks.RedeemResponse;
import net.mcleaks.Session;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public class MCLeaks {
    public static Session session;
    public static final ExecutorService EXECUTOR_SERVICE;
    public static final Gson gson;

    public static boolean isAltActive() {
        boolean bl;
        if (session != null) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public static Session getSession() {
        return session;
    }

    public static void refresh(Session session) {
        MCLeaks.session = session;
    }

    public static void remove() {
        session = null;
    }

    public static void redeem(String string, Callback<Object> callback) {
        EXECUTOR_SERVICE.execute(() -> {
            URLConnection uRLConnection = MCLeaks.preparePostRequest("{\"token\":\"" + string + "\"}");
            if (uRLConnection == null) {
                callback.done("An error occurred! [R1]");
                return;
            }
            Object object = MCLeaks.getResult(uRLConnection);
            if (object instanceof String) {
                callback.done(object);
                return;
            }
            JsonObject jsonObject = (JsonObject)object;
            if (jsonObject == null) {
                return;
            }
            if (!jsonObject.has("mcname") || !jsonObject.has("session")) {
                callback.done("An error occurred! [R2]");
                return;
            }
            callback.done(new RedeemResponse(jsonObject.get("mcname").getAsString(), jsonObject.get("session").getAsString()));
        });
    }

    public static URLConnection preparePostRequest(String string) {
        try {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL("https://auth.mcleaks.net/v1/redeem").openConnection();
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setReadTimeout(10000);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows; U; Windows NT 6.1; rv:2.2) Gecko/20110201");
            httpsURLConnection.setDoOutput(true);
            DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
            dataOutputStream.write(string.getBytes(StandardCharsets.UTF_8));
            dataOutputStream.flush();
            dataOutputStream.close();
            return httpsURLConnection;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static Object getResult(URLConnection uRLConnection) {
        try {
            JsonObject jsonObject;
            String string;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream()));
            StringBuilder stringBuilder = new StringBuilder();
            while ((string = bufferedReader.readLine()) != null) {
                stringBuilder.append(string);
                if (-" ".length() <= "   ".length()) continue;
                return null;
            }
            bufferedReader.close();
            JsonElement jsonElement = (JsonElement)gson.fromJson(stringBuilder.toString(), JsonElement.class);
            if (!jsonElement.isJsonObject() || !jsonElement.getAsJsonObject().has("success")) {
                return "An error occurred! [G1]";
            }
            if (!jsonElement.getAsJsonObject().get("success").getAsBoolean()) {
                String string2;
                if (jsonElement.getAsJsonObject().has("errorMessage")) {
                    string2 = jsonElement.getAsJsonObject().get("errorMessage").getAsString();
                    {}
                } else {
                    string2 = "An error occurred! [G4]";
                }
                return string2;
            }
            if (!jsonElement.getAsJsonObject().has("result")) {
                return "An error occurred! [G3]";
            }
            if (jsonElement.getAsJsonObject().get("result").isJsonObject()) {
                jsonObject = jsonElement.getAsJsonObject().get("result").getAsJsonObject();
                {}
            } else {
                jsonObject = null;
            }
            return jsonObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "An error occurred! [G2]";
        }
    }

    static {
        EXECUTOR_SERVICE = Executors.newCachedThreadPool();
        gson = new Gson();
    }
}

