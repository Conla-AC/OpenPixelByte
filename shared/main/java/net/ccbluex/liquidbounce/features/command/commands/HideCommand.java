/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/HideCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class HideCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length > 1) {
            String string;
            boolean bl;
            if (StringsKt.equals(stringArray[1], "list", true)) {
                this.chat("\u00a7c\u00a7lHidden");
                Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
                boolean bl2 = false;
                Iterable iterable2 = iterable;
                Collection collection2 = new ArrayList();
                boolean bl3 = false;
                Iterator iterator2 = iterable2.iterator();
                while (iterator2.hasNext()) {
                    boolean bl4;
                    Object t = iterator2.next();
                    Module module = (Module)t;
                    boolean bl5 = false;
                    if (!module.getArray()) {
                        bl4 = true;
                        {}
                    } else {
                        bl4 = false;
                    }
                    if (!bl4) continue;
                    collection2.add(t);
                    if (null == null) continue;
                    return;
                }
                iterable = (List)collection2;
                bl2 = false;
                for (Object moduleEntry : iterable) {
                    Module module = (Module)moduleEntry;
                    boolean bl6 = false;
                    ClientUtils.displayChatMessage("\u00a76> \u00a7c" + module.getName());
                    if (0 == 0) continue;
                    return;
                }
                return;
            }
            if (StringsKt.equals(stringArray[1], "clear", true)) {
                for (Module module : LiquidBounce.INSTANCE.getModuleManager().getModules()) {
                    module.setArray(true);
                    if ("  ".length() != 0) continue;
                    return;
                }
                this.chat("Cleared hidden modules.");
                return;
            }
            if (StringsKt.equals(stringArray[1], "reset", true)) {
                for (Module module : LiquidBounce.INSTANCE.getModuleManager().getModules()) {
                    module.setArray(module.getClass().getAnnotation(ModuleInfo.class).array());
                    if ("   ".length() >= " ".length()) continue;
                    return;
                }
                this.chat("Reset hidden modules.");
                return;
            }
            Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(stringArray[1]);
            if (module == null) {
                this.chat("Module \u00a7a\u00a7l" + stringArray[1] + "\u00a73 not found.");
                return;
            }
            if (!module.getArray()) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            module.setArray(bl);
            StringBuilder stringBuilder = new StringBuilder().append("Module \u00a7a\u00a7l").append(module.getName()).append("\u00a73 is now \u00a7a\u00a7l");
            if (module.getArray()) {
                string = "visible";
                {}
            } else {
                string = "invisible";
            }
            this.chat(stringBuilder.append(string).append("\u00a73 on the array list.").toString());
            this.playEdit();
            return;
        }
        this.chatSyntax("hide <module/list/clear/reset>");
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
                    if (-5 < 0) continue;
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
                    if ("   ".length() <= 4) continue;
                    return null;
                }
                list = CollectionsKt.toList((List)collection);
                if (" ".length() > 0) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public HideCommand() {
        super("hide", new String[0]);
    }
}

