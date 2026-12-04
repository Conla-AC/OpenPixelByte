/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.commands.AutoSettingsCommand;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotifyType;
import net.ccbluex.liquidbounce.utils.SettingsUtils;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0016\u00a2\u0006\u0002\u0010\fJ;\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0012\u0004\u0012\u00020\t0\u0013H\u0002\u00a2\u0006\u0002\u0010\u0015J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0016\u00a2\u0006\u0002\u0010\u0017R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/AutoSettingsCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "autoSettingFiles", "", "", "loadingLock", "Ljava/lang/Object;", "execute", "", "args", "", "([Ljava/lang/String;)V", "loadSettings", "useCached", "", "join", "", "callback", "Lkotlin/Function1;", "", "(ZLjava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "tabComplete", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class AutoSettingsCommand
extends Command {
    public final Object loadingLock = new Object();
    public List<String> autoSettingFiles;

    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length <= 1) {
            this.chatSyntax("settings <load/list>");
            return;
        }
        if (StringsKt.equals(stringArray[1], "load", true)) {
            String string;
            if (stringArray.length < 3) {
                this.chatSyntax("settings load <name/url>");
                return;
            }
            if (StringsKt.startsWith$default(stringArray[2], "http", false, 2, null)) {
                string = stringArray[2];
                {}
            } else {
                String string2 = stringArray[2];
                StringBuilder stringBuilder = new StringBuilder().append("https://cloud.liquidbounce.net/LiquidBounce/settings/");
                boolean bl = false;
                String string3 = string2;
                if (string3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string4 = string3.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
                String string5 = string4;
                string = stringBuilder.append(string5).toString();
            }
            final String string6 = string;
            AutoSettingsCommand.this.chat("Loading settings...");
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(){

                

                
                public final void recoveryUnitInvokePrimitive() {
                    try {
                        String string = HttpUtils.get(string6);
                        AutoSettingsCommand.this.chat("Applying settings...");
                        SettingsUtils.INSTANCE.executeScript(string);
                        AutoSettingsCommand.this.chat("\u00a76Settings applied successfully");
                        LiquidBounce.INSTANCE.getHud().addNotification(new Notification("Config", "Updated Settings", NotifyType.INFO, 0, 0, 24, null));
                        AutoSettingsCommand.this.playEdit();
                        {}
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                        AutoSettingsCommand.this.chat("Failed to fetch auto settings.");
                    }
                }
            
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}, 31, null);
            {}
        } else if (StringsKt.equals(stringArray[1], "list", true)) {
            AutoSettingsCommand.this.chat("Loading settings...");
            AutoSettingsCommand.loadSettings$default(this, false, null, new Function1<List<String>, Unit>() {
                @Override
                public Unit invoke(@NotNull List<String> list) {
                    Intrinsics.checkParameterIsNotNull(list, "it");
                    for (String settingName : list) {
                        AutoSettingsCommand.this.chat("> " + settingName);
                    }
                    return Unit.INSTANCE;
                }
            }, 2, null);
            {}
        }
    }

    public final void loadSettings(final boolean bl, Long l, final Function1<? super List<String>, Unit> function1) {
        Thread thread2 = ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(){

            

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            
            public final void recoveryUnitInvokePrimitive() {
                synchronized (loadingLock) {

                Object object = loadingLock;
                boolean bl5 = false;
                boolean bl2 = false;
                
                boolean bl3 = false;
                if (bl && autoSettingFiles != null) {
                    List<String> list = autoSettingFiles;
                    if (list == null) {
                        Intrinsics.throwNpe();
                    }
                    function1.invoke(list);
                    
                    return;
                }
                try {
                    JsonElement jsonElement = new JsonParser().parse(HttpUtils.get("https://api.github.com/repos/CCBlueX/LiquidCloud/contents/LiquidBounce/settings"));
                    boolean bl4 = false;
                    List<String> list = new ArrayList<String>();
                    if (jsonElement instanceof JsonArray) {
                        Iterator iterator2 = ((JsonArray)jsonElement).iterator();
                        while (iterator2.hasNext()) {
                            JsonElement bl42;
                            JsonElement jsonElement2 = bl42 = (JsonElement)iterator2.next();
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "setting");
                            JsonElement jsonElement3 = jsonElement2.getAsJsonObject().get("name");
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "setting.asJsonObject[\"name\"]");
                            String string = jsonElement3.getAsString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "setting.asJsonObject[\"name\"].asString");
                            list.add(string);
                            if ("  ".length() != 0) continue;
                            return;
                        }
                    }
                    function1.invoke(list);
                    autoSettingFiles = list;
                }
                catch (Exception jsonElement) {
                    AutoSettingsCommand.this.chat("Failed to fetch auto settings list.");
                }
                Unit unit = Unit.INSTANCE;
                
                if (-" ".length() <= "   ".length()) return;
            
                }
}
        
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}, 31, null);
        if (l != null) {
            try { thread2.join(l); } catch (InterruptedException failure) { AutoSettingsCommand.<RuntimeException>recoveryRethrow(failure); }
        }
    }

    public static void loadSettings$default(AutoSettingsCommand autoSettingsCommand, boolean bl, Long l, Function1 function1, int n, Object object) {
        if ((n & 2) != 0) {
            l = null;
        }
        autoSettingsCommand.loadSettings(bl, l, function1);
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] stringArray) {
        List list;
        boolean bl;
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        Object object = stringArray;
        boolean bl2 = false;
        if (((String[])object).length == 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            return CollectionsKt.emptyList();
        }
        switch (stringArray.length) {
            case 1: {
                object = CollectionsKt.listOf("list", "load");
                bl2 = false;
                Object object2 = object;
                Collection collection = new ArrayList();
                boolean bl3 = false;
                Iterator iterator2 = ((java.util.List)object2).iterator();
                while (iterator2.hasNext()) {
                    Object t = iterator2.next();
                    String string = (String)t;
                    boolean bl4 = false;
                    if (!StringsKt.startsWith(string, stringArray[0], true)) continue;
                    collection.add(t);
                    if (null == null) continue;
                    return null;
                }
                list = (List)collection;
                if ("  ".length() != 0) break;
                return null;
            }
            case 2: {
                if (StringsKt.equals(stringArray[0], "load", true)) {
                    if (this.autoSettingFiles == null) {
                        this.loadSettings(true, 500L, net.ccbluex.liquidbounce.features.command.commands.AutoSettingsCommand$tabComplete$Recovered1.INSTANCE);
                    }
                    if (this.autoSettingFiles != null) {
                        List<String> list2 = this.autoSettingFiles;
                        if (list2 == null) {
                            Intrinsics.throwNpe();
                        }
                        object = list2;
                        bl2 = false;
                        Object object3 = object;
                        Collection collection = new ArrayList();
                        boolean bl5 = false;
                        Iterator iterator3 = ((java.util.List)object3).iterator();
                        while (iterator3.hasNext()) {
                            Object t = iterator3.next();
                            String string = (String)t;
                            boolean bl6 = false;
                            if (!StringsKt.startsWith(string, stringArray[1], true)) continue;
                            collection.add(t);
                            if (" ".length() <= "  ".length()) continue;
                            return null;
                        }
                        return (List)collection;
                    }
                }
                return CollectionsKt.emptyList();
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public AutoSettingsCommand() {
        super("autosettings", "setting", "settings", "config", "autosetting");
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> void recoveryRethrow(Throwable failure) throws E { throw (E)failure; }
}

