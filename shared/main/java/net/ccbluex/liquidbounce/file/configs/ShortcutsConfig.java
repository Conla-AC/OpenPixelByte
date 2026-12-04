/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.shortcuts.Shortcut;
import net.ccbluex.liquidbounce.file.FileConfig;
import net.ccbluex.liquidbounce.file.FileManager;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0014\u00a8\u0006\b"}, d2={"Lnet/ccbluex/liquidbounce/file/configs/ShortcutsConfig;", "Lnet/ccbluex/liquidbounce/file/FileConfig;", "file", "Ljava/io/File;", "(Ljava/io/File;)V", "loadConfig", "", "saveConfig", "LiquidBounce"})
public final class ShortcutsConfig
extends FileConfig {
    @Override
    public void loadConfig() {
        JsonParser jsonParser = new JsonParser();
        File file = this.getFile();
        Intrinsics.checkExpressionValueIsNotNull(file, "file");
        JsonElement jsonElement = jsonParser.parse(FilesKt.readText$default(file, null, 1, null));
        if (!(jsonElement instanceof JsonArray)) {
            return;
        }
        for (JsonElement jsonElement2 : (JsonArray)jsonElement) {
            if (!(jsonElement2 instanceof JsonObject)) {
                {}
            } else {
                Object object = ((JsonObject)jsonElement2).get("name");
                if (object == null || (object = ((JsonElement)object).getAsString()) == null) {
                    {}
                } else {
                    {}
                    Object object2 = object;
                    JsonElement jsonElement3 = ((JsonObject)jsonElement2).get("script");
                    if (jsonElement3 == null || (jsonElement3 = jsonElement3.getAsJsonArray()) == null) {
                        {}
                    } else {
                        {}
                        JsonElement jsonElement4 = jsonElement3;
                        boolean bl = false;
                        List list = new ArrayList();
                        for (JsonElement jsonElement5 : (JsonArray)jsonElement4) {
                            if (!(jsonElement5 instanceof JsonObject)) {
                                {}
                            } else {
                                Object object3 = ((JsonObject)jsonElement5).get("name");
                                if (object3 == null || (object3 = ((JsonElement)object3).getAsString()) == null) {
                                    {}
                                } else {
                                    {}
                                    Object object4 = object3;
                                    JsonElement jsonElement6 = ((JsonObject)jsonElement5).get("arguments");
                                    if (jsonElement6 == null || (jsonElement6 = jsonElement6.getAsJsonArray()) == null) {
                                        {}
                                    } else {
                                        {}
                                        JsonElement jsonElement7 = jsonElement6;
                                        Command resolvedCommand = LiquidBounce.INSTANCE.getCommandManager().getCommand((String)object4);
                                        if (resolvedCommand == null) {
                                            {}
                                        } else {
                                            Collection<String> collection;
                                            Command command = resolvedCommand;
                                            {}
                                            Iterable iterable = (Iterable)jsonElement7;
                                            Command command2 = command;
                                            List list2 = list;
                                            boolean bl2 = false;
                                            Iterable iterable2 = iterable;
                                            Collection collection2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                            boolean bl3 = false;
                                            for (Object t : iterable2) {
                                                JsonElement jsonElement8 = (JsonElement)t;
                                                collection = collection2;
                                                boolean bl4 = false;
                                                JsonElement jsonElement9 = jsonElement8;
                                                Intrinsics.checkExpressionValueIsNotNull(jsonElement9, "it");
                                                String string = jsonElement9.getAsString();
                                                collection.add(string);
                                                if (" ".length() >= " ".length()) continue;
                                                return;
                                            }
                                            collection = (List)collection2;
                                            iterable = collection;
                                            bl2 = false;
                                            iterable2 = iterable;
                                            String[] stringArray = (String[])((Collection)iterable2).toArray(new String[0]);
                                            if (stringArray == null) {
                                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                            String[] collection3 = stringArray;
                                            Command command3 = command2;
                                            list2.add(new Pair(command3, collection3));
                                        }
                                    }
                                }
                            }
                            if (-" ".length() == -" ".length()) continue;
                            return;
                        }
                        LiquidBounce.INSTANCE.getCommandManager().registerCommand(new Shortcut((String)object2, list));
                    }
                }
            }
            if ((0x45 & (0x45 ^ -" ".length())) == 0) continue;
            return;
        }
    }

    @Override
    public void saveConfig() {
        JsonArray jsonArray = new JsonArray();
        for (Command command : LiquidBounce.INSTANCE.getCommandManager().getCommands()) {
            if (!(command instanceof Shortcut)) {
                {}
            } else {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("name", command.getCommand());
                JsonArray jsonArray2 = new JsonArray();
                for (Pair<Command, String[]> pair : ((Shortcut)command).getScript()) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("name", pair.getFirst().getCommand());
                    JsonArray jsonArray3 = new JsonArray();
                    for (String string : pair.getSecond()) {
                        jsonArray3.add(string);
                        if (-" ".length() <= -" ".length()) continue;
                        return;
                    }
                    jsonObject2.add("arguments", (JsonElement)jsonArray3);
                    jsonArray2.add((JsonElement)jsonObject2);
                    if ((0x11 & (0x11 ^ -" ".length())) == 0) continue;
                    return;
                }
                jsonObject.add("script", (JsonElement)jsonArray2);
                jsonArray.add((JsonElement)jsonObject);
            }
            if ((0x61 & (0x61 ^ -" ".length())) != " ".length()) continue;
            return;
        }
        File file = this.getFile();
        Intrinsics.checkExpressionValueIsNotNull(file, "file");
        String string = FileManager.PRETTY_GSON.toJson((JsonElement)jsonArray);
        Intrinsics.checkExpressionValueIsNotNull(string, "FileManager.PRETTY_GSON.toJson(jsonArray)");
        FilesKt.writeText$default(file, string, null, 2, null);
    }

    public ShortcutsConfig(@NotNull File file) {
        super(recoveryCheckedConstructor1(file, file));
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "file");
        return result;
    }
}

