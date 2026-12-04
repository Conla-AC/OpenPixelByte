/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.jetbrains.annotations.Nullable
 *  org.json.JSONObject
 */
package net.ccbluex.liquidbounce.features.special;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.DiscordBuild;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.entities.pipe.PipeStatus;
import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/liquidbounce/features/special/ClientRichPresence;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "appID", "", "assets", "", "", "ipcClient", "Lcom/jagrosh/discordipc/IPCClient;", "running", "", "showRichPresenceValue", "getShowRichPresenceValue", "()Z", "setShowRichPresenceValue", "(Z)V", "timestamp", "Ljava/time/OffsetDateTime;", "kotlin.jvm.PlatformType", "loadConfiguration", "", "setup", "shutdown", "update", "LiquidBounce"})
public final class ClientRichPresence
extends MinecraftInstance {
    public boolean showRichPresenceValue = true;
    public IPCClient ipcClient;
    public long appID;
    public final Map<String, String> assets;
    public final OffsetDateTime timestamp;
    public boolean running;

    public final boolean getShowRichPresenceValue() {
        return this.showRichPresenceValue;
    }

    public final void setShowRichPresenceValue(boolean bl) {
        this.showRichPresenceValue = bl;
    }

    public final void setup() {
        try {
            this.running = true;
            this.loadConfiguration();
            IPCClient iPCClient = this.ipcClient = new IPCClient(this.appID);
            if (iPCClient != null) {
                iPCClient.setListener(new IPCListener(){

                    @Override
                    public void onReady(@Nullable IPCClient iPCClient) {
                        ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(){

                            

                            
                            public final void recoveryUnitInvokePrimitive() {
                                while (running) {
                                    ClientRichPresence.this.update();
                                    try {
                                        Thread.sleep(1000L);
                                        {}
                                    }
                                    catch (InterruptedException interruptedException) {
                                        // empty catch block
                                    }
                                    if (-" ".length() <= "   ".length()) continue;
                                    return;
                                }
                            }
                        
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}, 31, null);
                    }

                    @Override
                    public void onClose(@Nullable IPCClient iPCClient, @Nullable JSONObject jSONObject) {
                        running = false;
                    }
                });
                {}
            }
            IPCClient iPCClient2 = this.ipcClient;
            if (iPCClient2 != null) {
                iPCClient2.connect(new DiscordBuild[0]);
                {}
            } else {}
        }
        catch (Throwable throwable) {
            ClientUtils.getLogger().error("Failed to setup Discord RPC.", throwable);
        }
    }

    public final void update() {
        PipeStatus pipeStatus;
        RichPresence.Builder builder = new RichPresence.Builder();
        builder.setStartTimestamp(this.timestamp);
        if (this.assets.containsKey("logo")) {
            builder.setLargeImage(this.assets.get("logo"), "MC 1.12.2 - PixelByte b1");
        }
        if (MinecraftInstance.mc.getThePlayer() != null) {
            int n;
            String string;
            IServerData iServerData = MinecraftInstance.mc.getCurrentServerData();
            StringBuilder stringBuilder = new StringBuilder().append("Server: ");
            if (MinecraftInstance.mc.isIntegratedServerRunning() || iServerData == null) {
                string = "Singleplayer";
                {}
            } else {
                string = iServerData.getServerIP();
            }
            builder.setDetails(stringBuilder.append(string).toString());
            Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
            StringBuilder stringBuilder2 = new StringBuilder().append("Enabled ");
            RichPresence.Builder builder2 = builder;
            boolean bl = false;
            if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                n = 0;
                {}
            } else {
                int n2 = 0;
                for (Object t : iterable) {
                    Module module = (Module)t;
                    boolean bl2 = false;
                    if (module.getState()) {
                        int n3 = ++n2;
                        bl2 = false;
                        if (n3 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    if (0 == 0) continue;
                    return;
                }
                n = n2;
            }
            int n4 = n;
            builder2.setState(stringBuilder2.append(n4).append(" of ").append(LiquidBounce.INSTANCE.getModuleManager().getModules().size()).append(" modules").toString());
        }
        IPCClient iPCClient = this.ipcClient;
        if (iPCClient != null) {
            pipeStatus = iPCClient.getStatus();
            {}
        } else {
            pipeStatus = null;
        }
        if (pipeStatus == PipeStatus.CONNECTED) {
            IPCClient iPCClient2 = this.ipcClient;
            if (iPCClient2 != null) {
                iPCClient2.sendRichPresence(builder.build());
                {}
            }
        }
    }

    public final void shutdown() {
        PipeStatus pipeStatus;
        IPCClient iPCClient = this.ipcClient;
        if (iPCClient != null) {
            pipeStatus = iPCClient.getStatus();
            {}
        } else {
            pipeStatus = null;
        }
        if (pipeStatus != PipeStatus.CONNECTED) {
            return;
        }
        try {
            IPCClient iPCClient2 = this.ipcClient;
            if (iPCClient2 != null) {
                iPCClient2.close();
                {}
            } else {}
        }
        catch (Throwable throwable) {
            ClientUtils.getLogger().error("Failed to close Discord RPC.", throwable);
        }
    }

    public final void loadConfiguration() {
        try {
        JsonElement jsonElement = new JsonParser().parse(HttpUtils.get("https://cloud.liquidbounce.net/LiquidBounce/discord.json"));
        if (!(jsonElement instanceof JsonObject)) {
            return;
        }
        if (((JsonObject)jsonElement).has("appID")) {
            JsonElement jsonElement2 = ((JsonObject)jsonElement).get("appID");
            Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "json.get(\"appID\")");
            this.appID = jsonElement2.getAsLong();
        }
        JsonElement jsonElement3 = ((JsonObject)jsonElement).get("assets");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "json.get(\"assets\")");
        Iterator iterator2 = jsonElement3.getAsJsonObject().entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry;
            Map.Entry entry2 = entry = (Map.Entry)iterator2.next();
            boolean bl = false;
            String string = (String)entry2.getKey();
            entry2 = entry;
            bl = false;
            JsonElement jsonElement4 = (JsonElement)entry2.getValue();
            String string2 = string;
            Intrinsics.checkExpressionValueIsNotNull(string2, "key");
            JsonElement jsonElement5 = jsonElement4;
            Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "value");
            String string3 = jsonElement5.getAsString();
            Intrinsics.checkExpressionValueIsNotNull(string3, "value.asString");
            this.assets.put(string2, string3);
            if (4 != 0) continue;
            return;
        }
    
        } catch (Throwable recoveryFailure) {
            throw ClientRichPresence.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public ClientRichPresence() {
        Map map;
        ClientRichPresence clientRichPresence = this;
        boolean bl = false;
        this.assets = map = (Map)new LinkedHashMap();
        this.timestamp = OffsetDateTime.now();
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

