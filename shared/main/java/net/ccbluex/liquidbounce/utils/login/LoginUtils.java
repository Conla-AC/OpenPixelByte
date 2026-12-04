/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 *  com.mojang.authlib.Agent
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.UserAuthentication
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils.login;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.UserAuthentication;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.SessionEvent;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.login.UserUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0007\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/utils/login/LoginUtils;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "login", "Lnet/ccbluex/liquidbounce/utils/login/LoginUtils$LoginResult;", "username", "", "password", "loginCracked", "", "loginSessionId", "sessionId", "LoginResult", "LiquidBounce"})
public final class LoginUtils
extends MinecraftInstance {
    public static final LoginUtils INSTANCE;

    @JvmStatic
    @NotNull
    public static final LoginResult login(@Nullable String string, @Nullable String string2) {
        LoginResult loginResult;
        UserAuthentication userAuthentication = new YggdrasilAuthenticationService(Proxy.NO_PROXY, "").createUserAuthentication(Agent.MINECRAFT);
        if (userAuthentication == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication");
        }
        YggdrasilUserAuthentication yggdrasilUserAuthentication = (YggdrasilUserAuthentication)userAuthentication;
        yggdrasilUserAuthentication.setUsername(string);
        yggdrasilUserAuthentication.setPassword(string2);
        try {
            yggdrasilUserAuthentication.logIn();
            GameProfile gameProfile = yggdrasilUserAuthentication.getSelectedProfile();
            Intrinsics.checkExpressionValueIsNotNull(gameProfile, "userAuthentication.selectedProfile");
            String string3 = gameProfile.getName();
            Intrinsics.checkExpressionValueIsNotNull(string3, "userAuthentication.selectedProfile.name");
            GameProfile gameProfile2 = yggdrasilUserAuthentication.getSelectedProfile();
            Intrinsics.checkExpressionValueIsNotNull(gameProfile2, "userAuthentication.selectedProfile");
            String string4 = gameProfile2.getId().toString();
            Intrinsics.checkExpressionValueIsNotNull(string4, "userAuthentication.selectedProfile.id.toString()");
            String string5 = yggdrasilUserAuthentication.getAuthenticatedToken();
            Intrinsics.checkExpressionValueIsNotNull(string5, "userAuthentication.authenticatedToken");
            MinecraftInstance.mc.setSession(MinecraftInstance.classProvider.createSession(string3, string4, string5, "mojang"));
            LiquidBounce.INSTANCE.getEventManager().callEvent(new SessionEvent());
            loginResult = LoginResult.LOGGED;
        }
        catch (AuthenticationUnavailableException authenticationUnavailableException) {
            loginResult = LoginResult.NO_CONTACT;
            {}
        }
        catch (AuthenticationException authenticationException) {
            LoginResult loginResult2;
            String string6 = authenticationException.getMessage();
            if (string6 == null) {
                Intrinsics.throwNpe();
            }
            String string7 = string6;
            if (StringsKt.contains((CharSequence)string7, "invalid username or password.", true)) {
                loginResult2 = loginResult = LoginResult.INVALID_ACCOUNT_DATA;
                {}
            } else if (StringsKt.contains((CharSequence)string7, "account migrated", true)) {
                loginResult2 = loginResult = LoginResult.MIGRATED;
                {}
            } else {
                loginResult2 = loginResult = LoginResult.NO_CONTACT;
            }
            {}
        }
        catch (NullPointerException nullPointerException) {
            loginResult = LoginResult.WRONG_PASSWORD;
        }
        {}
        return loginResult;
    }

    @JvmStatic
    public static final void loginCracked(@Nullable String string) {
        String string2 = string;
        if (string2 == null) {
            Intrinsics.throwNpe();
        }
        MinecraftInstance.mc.setSession(MinecraftInstance.classProvider.createSession(string2, UserUtils.INSTANCE.getUUID(string), "-", "legacy"));
        LiquidBounce.INSTANCE.getEventManager().callEvent(new SessionEvent());
    }

    @JvmStatic
    @NotNull
    public static final LoginResult loginSessionId(@NotNull String string) {
        String string2;
        Object object;
        Object object2;
        Intrinsics.checkParameterIsNotNull(string, "sessionId");
        try {
            byte[] byArray = Base64.getDecoder().decode((String)StringsKt.split$default((CharSequence)string, new String[]{"."}, false, 0, 6, null).get(1));
            Intrinsics.checkExpressionValueIsNotNull(byArray, "Base64.getDecoder().deco\u2026(sessionId.split(\".\")[1])");
            object2 = byArray;
            object = Charsets.UTF_8;
            boolean bl = false;
            object2 = new String((byte[])object2, (Charset)object);
        }
        catch (Exception exception) {
            return LoginResult.FAILED_PARSE_TOKEN;
        }
        {}
        Object object3 = object2;
        try {
            JsonElement jsonElement = new JsonParser().parse((String)object3);
            Intrinsics.checkExpressionValueIsNotNull(jsonElement, "JsonParser().parse(decodedSessionData)");
            object = jsonElement.getAsJsonObject();
            {}
        }
        catch (Exception exception) {
            return LoginResult.FAILED_PARSE_TOKEN;
        }
        object2 = object;
        JsonElement jsonElement = ((com.google.gson.JsonObject)object2).get("spr");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement, "sessionObject.get(\"spr\")");
        object = jsonElement.getAsString();
        JsonElement jsonElement2 = ((com.google.gson.JsonObject)object2).get("yggt");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "sessionObject.get(\"yggt\")");
        String string3 = string2 = jsonElement2.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(string3, "accessToken");
        if (!UserUtils.INSTANCE.isValidToken(string3)) {
            return LoginResult.INVALID_ACCOUNT_DATA;
        }
        Object object4 = object;
        Intrinsics.checkExpressionValueIsNotNull(object4, "uuid");
        String string4 = UserUtils.INSTANCE.getUsername((String)object4);
        if (string4 != null) {
            {}
        } else {
            return LoginResult.INVALID_ACCOUNT_DATA;
        }
        String string5 = string4;
        MinecraftInstance.mc.setSession(MinecraftInstance.classProvider.createSession(string5, (String)object, string2, "mojang"));
        LiquidBounce.INSTANCE.getEventManager().callEvent(new SessionEvent());
        return LoginResult.LOGGED;
    }

    static {
        LoginUtils loginUtils;
        INSTANCE = loginUtils = new LoginUtils();
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/utils/login/LoginUtils$LoginResult;", "", "(Ljava/lang/String;I)V", "WRONG_PASSWORD", "NO_CONTACT", "INVALID_ACCOUNT_DATA", "MIGRATED", "LOGGED", "FAILED_PARSE_TOKEN", "LiquidBounce"})
    public static enum LoginResult {
        WRONG_PASSWORD,
        NO_CONTACT,
        INVALID_ACCOUNT_DATA,
        MIGRATED,
        LOGGED,
        FAILED_PARSE_TOKEN;


        




    }
}

