/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  joptsimple.internal.Strings
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import java.util.Comparator;
import java.util.List;
import joptsimple.internal.Strings;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/HelpCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "LiquidBounce"})
public final class HelpCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        int n;
        int n2;
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        int n3 = 1;
        if (stringArray.length > 1) {
            try {
                String string = stringArray[1];
                boolean bl = false;
                n3 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                this.chatSyntaxError();
            }
            {}
        }
        if (n3 <= 0) {
            this.chat("The number you have entered is too low, it must be over 0");
            return;
        }
        double d = (double)LiquidBounce.INSTANCE.getCommandManager().getCommands().size() / 8.0;
        if (HelpCommand.IgAqMkMvoWTb(d, (int)d) > 0) {
            n2 = (int)d + 1;
            {}
        } else {
            n2 = (int)d;
        }
        if (n3 > (n = n2)) {
            this.chat("The number you have entered is too big, it must be under " + n + '.');
            return;
        }
        this.chat("\u00a7c\u00a7lHelp");
        ClientUtils.displayChatMessage("\u00a77> Page: \u00a78" + n3 + " / " + n);
        List commandList = LiquidBounce.INSTANCE.getCommandManager().getCommands();
        boolean bl = false;
        Iterable commandsToSort = commandList;
        boolean bl2 = false;
        Comparator comparator = new HelpCommand$execute$Recovered1();
        List list = CollectionsKt.sortedWith(commandsToSort, comparator);
        for (int i = 8 * (n3 - 1); i < 8 * n3 && i < list.size(); ++i) {
            String string;
            boolean bl3;
            boolean bl4;
            Command command = (Command)list.get(i);
            String[] stringArray3 = command.getAlias();
            StringBuilder stringBuilder = new StringBuilder().append("\u00a76> \u00a77").append(LiquidBounce.INSTANCE.getCommandManager().getPrefix()).append(command.getCommand());
            bl2 = false;
            if (stringArray3.length == 0) {
                bl4 = true;
                {}
            } else {
                bl4 = false;
            }
            if (bl3 = bl4) {
                string = "";
                {}
            } else {
                string = " \u00a77(\u00a78" + Strings.join((String[])command.getAlias(), (String)"\u00a77, \u00a78") + "\u00a77)";
            }
            ClientUtils.displayChatMessage(stringBuilder.append(string).toString());
            if (0 <= 4) continue;
            return;
        }
        ClientUtils.displayChatMessage("\u00a7a------------\n\u00a77> \u00a7c" + LiquidBounce.INSTANCE.getCommandManager().getPrefix() + "help \u00a78<\u00a77\u00a7lpage\u00a78>");
    }

    public HelpCommand() {
        super("help", new String[0]);
    }

    private static int IgAqMkMvoWTb(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

