/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client.hud;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0003R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/Config;", "", "config", "", "(Ljava/lang/String;)V", "hud", "Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;", "(Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;)V", "jsonArray", "Lcom/google/gson/JsonArray;", "toHUD", "toJson", "LiquidBounce"})
public final class Config {
    public JsonArray jsonArray;

    @NotNull
    public final String toJson() {
        String string = new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)this.jsonArray);
        Intrinsics.checkExpressionValueIsNotNull(string, "GsonBuilder().setPrettyP\u2026reate().toJson(jsonArray)");
        return string;
    }

    @NotNull
    public final HUD toHUD() {
        HUD hUD = new HUD();
        try {
            Element element;
            for (JsonElement object : this.jsonArray) {
                block25: {
                    try {
                        if (!(object instanceof JsonObject)) {
                            {}
                            break block25;
                        }
                        if (!((JsonObject)object).has("Type")) {
                            {}
                            break block25;
                        }
                        JsonElement jsonElement = ((JsonObject)object).get("Type");
                        Intrinsics.checkExpressionValueIsNotNull(jsonElement, "jsonObject[\"Type\"]");
                        String string = jsonElement.getAsString();
                        for (Class<? extends Element> clazz : HUD.Companion.getElements()) {
                            Object object2 = clazz.getAnnotation(ElementInfo.class).name();
                            if (!Intrinsics.areEqual(object2, string)) continue;
                            element = clazz.newInstance();
                            JsonElement jsonElement2 = ((JsonObject)object).get("X");
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "jsonObject[\"X\"]");
                            element.setX(jsonElement2.getAsInt());
                            JsonElement jsonElement3 = ((JsonObject)object).get("Y");
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "jsonObject[\"Y\"]");
                            element.setY(jsonElement3.getAsInt());
                            JsonElement jsonElement4 = ((JsonObject)object).get("Scale");
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement4, "jsonObject[\"Scale\"]");
                            element.setScale(jsonElement4.getAsFloat());
                            JsonElement jsonElement5 = ((JsonObject)object).get("HorizontalFacing");
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "jsonObject[\"HorizontalFacing\"]");
                            String string2 = jsonElement5.getAsString();
                            Intrinsics.checkExpressionValueIsNotNull(string2, "jsonObject[\"HorizontalFacing\"].asString");
                            Side.Horizontal horizontal = Side.Horizontal.Companion.getByName(string2);
                            if (horizontal == null) {
                                Intrinsics.throwNpe();
                            }
                            JsonElement jsonElement6 = ((JsonObject)object).get("VerticalFacing");
                            Intrinsics.checkExpressionValueIsNotNull(jsonElement6, "jsonObject[\"VerticalFacing\"]");
                            String string3 = jsonElement6.getAsString();
                            Intrinsics.checkExpressionValueIsNotNull(string3, "jsonObject[\"VerticalFacing\"].asString");
                            Side.Vertical vertical = Side.Vertical.Companion.getByName(string3);
                            if (vertical == null) {
                                Intrinsics.throwNpe();
                            }
                            element.setSide(new Side(horizontal, vertical));
                            for (Value<?> value : element.getValues()) {
                                if (((JsonObject)object).has(value.getName())) {
                                    JsonElement jsonElement7 = ((JsonObject)object).get(value.getName());
                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement7, "jsonObject[value.name]");
                                    value.fromJson(jsonElement7);
                                }
                                if (null == null) continue;
                                return null;
                            }
                            if (((JsonObject)object).has("font")) {
                                Object v11;
                                block26: {
                                    java.util.List<Value<?>> value = element.getValues();
                                    boolean bl = false;
                                    java.util.List<Value<?>> value2 = value;
                                    boolean bl2 = false;
                                    Iterator iterator2 = value2.iterator();
                                    while (iterator2.hasNext()) {
                                        Object t = iterator2.next();
                                        Value value3 = (Value)t;
                                        boolean bl3 = false;
                                        if (!(value3 instanceof FontValue)) continue;
                                        v11 = t;
                                        {}
                                        break block26;
                                    }
                                    v11 = null;
                                }
                                Value value = (Value)v11;
                                if (value != null) {
                                    JsonElement jsonElement8 = ((JsonObject)object).get("font");
                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement8, "jsonObject[\"font\"]");
                                    value.fromJson(jsonElement8);
                                    {}
                                }
                            }
                            Element element2 = element;
                            Intrinsics.checkExpressionValueIsNotNull(element2, "element");
                            hUD.addElement(element2);
                            if (-4 < 0) break;
                            return null;
                        }
                    }
                    catch (Exception exception) {
                        ClientUtils.getLogger().error("Error while loading custom hud element from config.", (Throwable)exception);
                    }
                }
                if (" ".length() == " ".length()) continue;
                return null;
            }
            for (Class<? extends Element> clazz : HUD.Companion.getElements()) {
                boolean bl;
                block27: {
                    if (!clazz.getAnnotation(ElementInfo.class).force()) continue;
                    Iterable iterable = hUD.getElements();
                    boolean bl4 = false;
                    if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                        bl = true;
                        {}
                    } else {
                        for (Object object2 : iterable) {
                            element = (Element)object2;
                            boolean bl5 = false;
                            if (!Intrinsics.areEqual(element.getClass(), clazz)) continue;
                            bl = false;
                            {}
                            break block27;
                        }
                        bl = true;
                    }
                }
                if (!bl) continue;
                Element element3 = clazz.newInstance();
                Intrinsics.checkExpressionValueIsNotNull(element3, "elementClass.newInstance()");
                hUD.addElement(element3);
                if (-" ".length() < "   ".length()) continue;
                return null;
            }
        }
        catch (Exception exception) {
            ClientUtils.getLogger().error("Error while loading custom hud config.", (Throwable)exception);
            return HUD.Companion.createDefault();
        }
        return hUD;
    }

    public Config(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "config");
        this.jsonArray = new JsonArray();
        Object object = new Gson().fromJson(string, JsonArray.class);
        Intrinsics.checkExpressionValueIsNotNull(object, "Gson().fromJson(config, JsonArray::class.java)");
        this.jsonArray = (JsonArray)object;
    }

    public Config(@NotNull HUD hUD) {
        Intrinsics.checkParameterIsNotNull(hUD, "hud");
        this.jsonArray = new JsonArray();
        for (Element element : hUD.getElements()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("Type", element.getName());
            jsonObject.addProperty("X", (Number)element.getX());
            jsonObject.addProperty("Y", (Number)element.getY());
            jsonObject.addProperty("Scale", (Number)Float.valueOf(element.getScale()));
            jsonObject.addProperty("HorizontalFacing", element.getSide().getHorizontal().getSideName());
            jsonObject.addProperty("VerticalFacing", element.getSide().getVertical().getSideName());
            for (Value<?> value : element.getValues()) {
                jsonObject.add(value.getName(), value.toJson());
                if (" ".length() >= -" ".length()) continue;
                throw null;
            }
            this.jsonArray.add((JsonElement)jsonObject);
            if (5 != 0) continue;
            throw null;
        }
    }
}

