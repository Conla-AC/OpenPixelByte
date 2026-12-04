/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.script.api;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001b\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003`\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/liquidbounce/script/api/ScriptCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "commandObject", "Ljdk/nashorn/api/scripting/JSObject;", "(Ljdk/nashorn/api/scripting/JSObject;)V", "events", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "execute", "", "args", "", "([Ljava/lang/String;)V", "on", "eventName", "handler", "LiquidBounce"})
public final class ScriptCommand
extends Command {
    public final HashMap<String, JSObject> events;
    public final JSObject commandObject;

    public final void on(@NotNull String string, @NotNull JSObject jSObject) {
        Intrinsics.checkParameterIsNotNull(string, "eventName");
        Intrinsics.checkParameterIsNotNull(jSObject, "handler");
        ((Map)this.events).put(string, jSObject);
    }

    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        try {
            JSObject jSObject = this.events.get("execute");
            if (jSObject != null) {
                jSObject.call(this.commandObject, new Object[]{stringArray});
                {}
            } else {}
        }
        catch (Throwable throwable) {
            ClientUtils.getLogger().error("[ScriptAPI] Exception in command '" + this.getCommand() + "'!", throwable);
        }
    }

    public ScriptCommand(@NotNull JSObject commandObject) {
        this(commandObject, prepareCommandArguments(commandObject));
    }

    private ScriptCommand(JSObject commandObject, Object[] arguments) {
        super((String)arguments[0], (String[])arguments[1]);
        this.commandObject = commandObject;
        this.events = new HashMap();
    }

    private static Object[] prepareCommandArguments(JSObject commandObject) {
        Intrinsics.checkParameterIsNotNull(commandObject, "commandObject");
        Object name = commandObject.getMember("name");
        if (name == null) throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        Object aliases = ScriptUtils.convert(commandObject.getMember("aliases"), String[].class);
        if (aliases == null) throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<out kotlin.String>");
        String[] array = (String[])aliases;
        String typedName = (String)name;
        return new Object[]{typedName, Arrays.copyOf(array, array.length)};
    }

}

