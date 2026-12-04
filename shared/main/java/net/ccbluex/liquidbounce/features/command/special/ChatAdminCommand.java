/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.special;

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
import net.ccbluex.liquidbounce.features.module.modules.misc.LiquidChat;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0002\u0010\fJ!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0002\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/liquidbounce/features/command/special/ChatAdminCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "lChat", "Lnet/ccbluex/liquidbounce/features/module/modules/misc/LiquidChat;", "getLChat", "()Lnet/ccbluex/liquidbounce/features/module/modules/misc/LiquidChat;", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class ChatAdminCommand
extends Command {
    @NotNull
    public final LiquidChat lChat;

    @NotNull
    public final LiquidChat getLChat() {
        return this.lChat;
    }

    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (!this.lChat.getState()) {
            this.chat("\u00a7cError: \u00a77LiquidChat is disabled!");
            return;
        }
        if (stringArray.length > 1) {
            if (StringsKt.equals(stringArray[1], "ban", true)) {
                if (stringArray.length > 2) {
                    this.lChat.getClient().banUser(stringArray[2]);
                    {}
                } else {
                    this.chatSyntax("chatadmin ban <username>");
                    {}
                }
            } else if (StringsKt.equals(stringArray[1], "unban", true)) {
                if (stringArray.length > 2) {
                    this.lChat.getClient().unbanUser(stringArray[2]);
                    {}
                } else {
                    this.chatSyntax("chatadmin unban <username>");
                    {}
                }
            } else {}
        } else {
            this.chatSyntax("chatadmin <ban/unban>");
        }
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
                object = new String[]{"ban", "unban"};
                bl2 = false;
                String[] stringArray2 = (String[])object;
                Collection collection = new ArrayList(((String[])object).length);
                boolean bl3 = false;
                String[] stringArray3 = stringArray2;
                int n = stringArray3.length;
                for (int i = 0; i < n; ++i) {
                    String string;
                    String string2;
                    String string3 = string2 = stringArray3[i];
                    Collection collection2 = collection;
                    boolean bl4 = false;
                    String string4 = string3;
                    boolean bl5 = false;
                    String string5 = string4;
                    if (string5 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    string = string5.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string, "(this as java.lang.String).toLowerCase()");
                    collection2.add(string);
                    if (5 > 0) continue;
                    return null;
                }
                object = (List)collection;
                bl2 = false;
                stringArray2 = (String[])object;
                collection = new ArrayList();
                bl3 = false;
                for (Object e : stringArray2) {
                    String string = (String)e;
                    boolean bl6 = false;
                    if (!StringsKt.startsWith(string, stringArray[0], true)) continue;
                    collection.add(e);
                    if (null == null) continue;
                    return null;
                }
                list = (List)collection;
                if ("  ".length() == "  ".length()) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public ChatAdminCommand() {
        super("chatadmin", new String[0]);
        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(LiquidChat.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.misc.LiquidChat");
        }
        this.lChat = (LiquidChat)module;
    }
}

