/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  net.minecraft.client.network.NetHandlerLoginClient
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.login.server.SPacketEncryptionRequest
 *  net.minecraft.util.CryptManager
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.ccbluex.liquidbounce.injection.forge.mixins.network;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.ccbluex.liquidbounce.injection.backend.ISPacketEncryptionRequestKt;
import net.ccbluex.liquidbounce.injection.backend.NetworkManagerImplKt;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.mcleaks.MCLeaks;
import net.mcleaks.Session;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.server.SPacketEncryptionRequest;
import net.minecraft.util.CryptManager;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(value=Side.CLIENT)
@Mixin(value={NetHandlerLoginClient.class})
public class MixinNetHandlerLoginClient {
    @Shadow
    @Final
    private NetworkManager field_147393_d;

    @Inject(method={"handleEncryptionRequest"}, at={@At(value="HEAD")}, cancellable=true)
    private void handleEncryptionRequest(SPacketEncryptionRequest sPacketEncryptionRequest, CallbackInfo callbackInfo) {
        if (MCLeaks.isAltActive()) {
            SecretKey secretKey = CryptManager.func_75890_a();
            String string = sPacketEncryptionRequest.func_149609_c();
            PublicKey publicKey = sPacketEncryptionRequest.func_149608_d();
            String string2 = new BigInteger(CryptManager.func_75895_a((String)string, (PublicKey)publicKey, (SecretKey)secretKey)).toString(16);
            Session session = MCLeaks.getSession();
            String string3 = ((InetSocketAddress)this.field_147393_d.func_74430_c()).getHostName() + ":" + ((InetSocketAddress)this.field_147393_d.func_74430_c()).getPort();
            try {
                String string4;
                String string5 = "{\"session\":\"" + session.getToken() + "\",\"mcname\":\"" + session.getUsername() + "\",\"serverhash\":\"" + string2 + "\",\"server\":\"" + string3 + "\"}";
                HttpURLConnection httpURLConnection = (HttpURLConnection)new URL("https://auth.mcleaks.net/v1/joinserver").openConnection();
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
                httpURLConnection.setDoOutput(true);
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.write(string5.getBytes(StandardCharsets.UTF_8));
                dataOutputStream.flush();
                dataOutputStream.close();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuilder stringBuilder = new StringBuilder();
                while ((string4 = bufferedReader.readLine()) != null) {
                    stringBuilder.append(string4);
                }
                bufferedReader.close();
                JsonElement jsonElement = (JsonElement)new Gson().fromJson(stringBuilder.toString(), JsonElement.class);
                if (!jsonElement.isJsonObject() || !jsonElement.getAsJsonObject().has("success")) {
                    this.field_147393_d.func_150718_a((ITextComponent)new TextComponentString("Invalid response from MCLeaks API"));
                    callbackInfo.cancel();
                    return;
                }
                if (!jsonElement.getAsJsonObject().get("success").getAsBoolean()) {
                    String string6 = "Received success=false from MCLeaks API";
                    if (jsonElement.getAsJsonObject().has("errorMessage")) {
                        string6 = jsonElement.getAsJsonObject().get("errorMessage").getAsString();
                    }
                    this.field_147393_d.func_150718_a((ITextComponent)new TextComponentString(string6));
                    callbackInfo.cancel();
                    return;
                }
            }
            catch (Exception exception) {
                this.field_147393_d.func_150718_a((ITextComponent)new TextComponentString("Error whilst contacting MCLeaks API: " + exception.toString()));
                callbackInfo.cancel();
                return;
            }
            ClientUtils.sendEncryption(NetworkManagerImplKt.wrap(this.field_147393_d), secretKey, publicKey, ISPacketEncryptionRequestKt.wrap(sPacketEncryptionRequest));
            callbackInfo.cancel();
        }
    }
}

