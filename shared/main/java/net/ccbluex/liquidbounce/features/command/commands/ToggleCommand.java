/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/ToggleCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class ToggleCommand
extends Command {
    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void execute(@NotNull String[] stringArray) {
        String string;
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length <= 1) {
            this.chatSyntax("toggle <module> [on/off]");
            return;
        }
        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(stringArray[1]);
        if (module == null) {
            this.chat("Module '" + stringArray[1] + "' not found.");
            return;
        }
        if (stringArray.length > 2) {
            String string2 = stringArray[2];
            boolean bl = false;
            String string3 = string2;
            if (string3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string4 = string3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
            String string5 = string4;
            if (!Intrinsics.areEqual(string5, "on") && !Intrinsics.areEqual(string5, "off")) {
                this.chatSyntax("toggle <module> [on/off]");
                return;
            }
            module.setState(Intrinsics.areEqual(string5, "on"));
            {}
        } else {
            module.toggle();
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (module.getState()) {
            string = "Enabled";
            {}
        } else {
            string = "Disabled";
        }
        this.chat(stringBuilder.append(string).append(" module \u00a78").append(module.getName()).append("\u00a73.").toString());
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] stringArray) {
        List<String> list;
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
        object = stringArray[0];
        switch (stringArray.length) {
            case 1: {
                boolean bl3;
                Object object2;
                Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
                boolean bl4 = false;
                Iterable iterable2 = iterable;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                boolean bl5 = false;
                for (Object t : iterable2) {
                    object2 = (Module)t;
                    Collection collection2 = collection;
                    bl3 = false;
                    String string = ((Module)object2).getName();
                    collection2.add(string);
                    if (-"  ".length() <= 0) continue;
                    return null;
                }
                iterable = (List)collection;
                bl4 = false;
                iterable2 = iterable;
                collection = new ArrayList();
                bl5 = false;
                for (Object t : iterable2) {
                    object2 = (String)t;
                    bl3 = false;
                    if (!StringsKt.startsWith((String)object2, (String)object, true)) continue;
                    collection.add(t);
                    if (0 == 0) continue;
                    return null;
                }
                list = CollectionsKt.toList((List)collection);
                if (null == null) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public ToggleCommand() {
        super("toggle", "t");
    }
}

