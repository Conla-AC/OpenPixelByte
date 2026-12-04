/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.input.Keyboard
 */
package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/BindsCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "LiquidBounce"})
public final class BindsCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length > 1 && StringsKt.equals(stringArray[1], "clear", true)) {
            for (Module module : LiquidBounce.INSTANCE.getModuleManager().getModules()) {
                module.setKeyBind(0);
                if (null == null) continue;
                return;
            }
            this.chat("Removed all binds.");
            return;
        }
        this.chat("\u00a7c\u00a7lBinds");
        Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection2 = new ArrayList();
        boolean bl2 = false;
        Iterator iterator2 = iterable2.iterator();
        while (iterator2.hasNext()) {
            boolean bl3;
            Object t = iterator2.next();
            Module module = (Module)t;
            boolean bl4 = false;
            if (module.getKeyBind() != 0) {
                bl3 = true;
                {}
            } else {
                bl3 = false;
            }
            if (!bl3) continue;
            collection2.add(t);
            if (-4 <= 0) continue;
            return;
        }
        iterable = (List)collection2;
        bl = false;
        for (Object moduleEntry : iterable) {
            Module module = (Module)moduleEntry;
            boolean bl5 = false;
            ClientUtils.displayChatMessage("\u00a76> \u00a7c" + module.getName() + ": \u00a7a\u00a7l" + Keyboard.getKeyName((int)module.getKeyBind()));
            if (4 != "   ".length()) continue;
            return;
        }
        this.chatSyntax("binds clear");
    }

    public BindsCommand() {
        super("binds", new String[0]);
    }
}

