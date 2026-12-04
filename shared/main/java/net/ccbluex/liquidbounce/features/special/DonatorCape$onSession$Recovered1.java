/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.StatusLine
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpPatch
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.entity.StringEntity
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.http.impl.client.HttpClients
 *  org.apache.http.message.BasicHeader
 *  org.apache.logging.log4j.Logger
 *  org.json.JSONObject
 */
package net.ccbluex.liquidbounce.features.special;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.GuiDonatorCape;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2={"<anonymous>", "", "invoke"})
public final class DonatorCape$onSession$Recovered1
extends Lambda
implements kotlin.jvm.functions.Function0 {

    public static final DonatorCape$onSession$Recovered1 INSTANCE = new DonatorCape$onSession$Recovered1();

    public final void recoveryUnitInvokePrimitive() {
        try {
        String string;
        CloseableHttpResponse response;
        String uuid = MinecraftInstance.mc.getSession().getPlayerId();
        String username = MinecraftInstance.mc.getSession().getUsername();
        CloseableHttpClient httpClient = HttpClients.createDefault();
        BasicHeader[] headers = new BasicHeader[]{new BasicHeader("Content-Type", "application/json"), new BasicHeader("Authorization", GuiDonatorCape.Companion.getTransferCode())};
        HttpPatch request = new HttpPatch("http://capes.liquidbounce.net/api/v1/cape/self");
        request.setHeaders((Header[])headers);
        JSONObject body = new JSONObject();
        body.put("uuid", (Object)uuid);
        request.setEntity((HttpEntity)new StringEntity(body.toString()));
        CloseableHttpResponse closeableHttpResponse = response = httpClient.execute((HttpUriRequest)request);
        Intrinsics.checkExpressionValueIsNotNull(closeableHttpResponse, "response");
        StatusLine statusLine = closeableHttpResponse.getStatusLine();
        Intrinsics.checkExpressionValueIsNotNull(statusLine, "response.statusLine");
        int statusCode = statusLine.getStatusCode();
        Logger logger = ClientUtils.getLogger();
        if (statusCode == 204) {
            string = "[Donator Cape] Successfully transferred cape to " + uuid + " (" + username + ')';
            {}
        } else {
            string = "[Donator Cape] Failed to transfer cape (" + statusCode + ')';
        }
        logger.info(string);
        } catch (Throwable failure) {
            DonatorCape$onSession$Recovered1.<RuntimeException>recoveryRethrow(failure);
        }
    }

    public DonatorCape$onSession$Recovered1() { super(0); }
    public Object invoke() { this.recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> void recoveryRethrow(Throwable failure) throws E { throw (E)failure; }
}
