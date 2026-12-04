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
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/TargetCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class TargetCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length > 1) {
            if (StringsKt.equals(stringArray[1], "players", true)) {
                String string;
                boolean bl;
                if (!EntityUtils.targetPlayer) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                EntityUtils.targetPlayer = bl;
                StringBuilder stringBuilder = new StringBuilder().append("\u00a77Target player toggled ");
                if (EntityUtils.targetPlayer) {
                    string = "on";
                    {}
                } else {
                    string = "off";
                }
                this.chat(stringBuilder.append(string).append('.').toString());
                this.playEdit();
                return;
            }
            if (StringsKt.equals(stringArray[1], "mobs", true)) {
                String string;
                boolean bl;
                if (!EntityUtils.targetMobs) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                EntityUtils.targetMobs = bl;
                StringBuilder stringBuilder = new StringBuilder().append("\u00a77Target mobs toggled ");
                if (EntityUtils.targetMobs) {
                    string = "on";
                    {}
                } else {
                    string = "off";
                }
                this.chat(stringBuilder.append(string).append('.').toString());
                this.playEdit();
                return;
            }
            if (StringsKt.equals(stringArray[1], "animals", true)) {
                String string;
                boolean bl;
                if (!EntityUtils.targetAnimals) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                EntityUtils.targetAnimals = bl;
                StringBuilder stringBuilder = new StringBuilder().append("\u00a77Target animals toggled ");
                if (EntityUtils.targetAnimals) {
                    string = "on";
                    {}
                } else {
                    string = "off";
                }
                this.chat(stringBuilder.append(string).append('.').toString());
                this.playEdit();
                return;
            }
            if (StringsKt.equals(stringArray[1], "invisible", true)) {
                String string;
                boolean bl;
                if (!EntityUtils.targetInvisible) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                EntityUtils.targetInvisible = bl;
                StringBuilder stringBuilder = new StringBuilder().append("\u00a77Target Invisible toggled ");
                if (EntityUtils.targetInvisible) {
                    string = "on";
                    {}
                } else {
                    string = "off";
                }
                this.chat(stringBuilder.append(string).append('.').toString());
                this.playEdit();
                return;
            }
        }
        this.chatSyntax("target <players/mobs/animals/invisible>");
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
                object = CollectionsKt.listOf("players", "mobs", "animals", "invisible");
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
                    if (-4 <= 0) continue;
                    return null;
                }
                list = (List)collection;
                if (-" ".length() < " ".length()) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public TargetCommand() {
        super("target", new String[0]);
    }
}

