/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.StatusLine
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpPost
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.entity.StringEntity
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.http.impl.client.HttpClients
 *  org.apache.http.message.BasicHeader
 *  org.apache.http.util.EntityUtils
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils.login;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.util.EntityUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/utils/login/UserUtils;", "", "()V", "getUUID", "", "username", "getUsername", "uuid", "isValidToken", "", "token", "isValidTokenOffline", "LiquidBounce"})
public final class UserUtils {
    public static final UserUtils INSTANCE;

    public final boolean isValidTokenOffline(@NotNull String string) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(string, "token");
        if (string.length() >= 32) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public final boolean isValidToken(@NotNull String string) {
        try {
        boolean bl;
        CloseableHttpResponse closeableHttpResponse;
        Intrinsics.checkParameterIsNotNull(string, "token");
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        BasicHeader[] basicHeaderArray = new BasicHeader[]{new BasicHeader("Content-Type", "application/json")};
        HttpPost httpPost = new HttpPost("https://authserver.mojang.com/validate");
        httpPost.setHeaders((Header[])basicHeaderArray);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("accessToken", string);
        httpPost.setEntity((HttpEntity)new StringEntity(new Gson().toJson((JsonElement)jsonObject)));
        CloseableHttpResponse closeableHttpResponse2 = closeableHttpResponse = closeableHttpClient.execute((HttpUriRequest)httpPost);
        Intrinsics.checkExpressionValueIsNotNull(closeableHttpResponse2, "response");
        StatusLine statusLine = closeableHttpResponse2.getStatusLine();
        Intrinsics.checkExpressionValueIsNotNull(statusLine, "response.statusLine");
        if (statusLine.getStatusCode() == 204) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    
        } catch (Throwable recoveryFailure) {
            throw UserUtils.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    @Nullable
    public final String getUsername(@NotNull String string) {
        try {
        CloseableHttpResponse closeableHttpResponse;
        Intrinsics.checkParameterIsNotNull(string, "uuid");
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet("https://api.mojang.com/user/profiles/" + string + "/names");
        CloseableHttpResponse closeableHttpResponse2 = closeableHttpResponse = closeableHttpClient.execute((HttpUriRequest)httpGet);
        Intrinsics.checkExpressionValueIsNotNull(closeableHttpResponse2, "response");
        StatusLine statusLine = closeableHttpResponse2.getStatusLine();
        Intrinsics.checkExpressionValueIsNotNull(statusLine, "response.statusLine");
        if (statusLine.getStatusCode() != 200) {
            return null;
        }
        JsonElement jsonElement = new JsonParser().parse(EntityUtils.toString((HttpEntity)closeableHttpResponse.getEntity()));
        Intrinsics.checkExpressionValueIsNotNull(jsonElement, "JsonParser().parse(Entit\u2026oString(response.entity))");
        JsonArray jsonArray = jsonElement.getAsJsonArray();
        JsonElement jsonElement2 = jsonArray.get(jsonArray.size() - 1);
        Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "names.get(names.size() - 1)");
        JsonElement jsonElement3 = jsonElement2.getAsJsonObject().get("name");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "names.get(names.size() -\u2026.asJsonObject.get(\"name\")");
        return jsonElement3.getAsString();
    
        } catch (Throwable recoveryFailure) {
            throw UserUtils.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final String getUUID(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "username");
        try {
            URLConnection uRLConnection = new URL("https://api.mojang.com/users/profiles/minecraft/" + string).openConnection();
            if (uRLConnection == null) {
                throw new TypeCastException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            }
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)uRLConnection;
            httpsURLConnection.setConnectTimeout(2000);
            httpsURLConnection.setReadTimeout(2000);
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
            HttpURLConnection.setFollowRedirects(true);
            httpsURLConnection.setDoOutput(true);
            if (httpsURLConnection.getResponseCode() != 200) {
                return "";
            }
            Closeable closeable = new InputStreamReader(httpsURLConnection.getInputStream());
            boolean bl = false;
            Throwable throwable = null;
            try {
                JsonElement jsonElement;
                Object object = (InputStreamReader)closeable;
                boolean bl2 = false;
                JsonElement jsonElement2 = jsonElement = new JsonParser().parse((Reader)object);
                Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "jsonElement");
                if (jsonElement2.isJsonObject()) {
                    JsonElement jsonElement3 = jsonElement.getAsJsonObject().get("id");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "jsonElement.asJsonObject.get(\"id\")");
                    String string2 = jsonElement3.getAsString();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "jsonElement.asJsonObject.get(\"id\").asString");
                    String string3 = string2;
                    return string3;
                }
                object = Unit.INSTANCE;
                {}
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally(closeable, throwable);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "";
    }

    static {
        UserUtils userUtils;
        INSTANCE = userUtils = new UserUtils();
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

