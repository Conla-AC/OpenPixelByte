/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.special;

import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.chat.packet.packets.ServerRequestJWTPacket;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.misc.LiquidChat;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016\u00a2\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/liquidbounce/features/command/special/ChatTokenCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "lChat", "Lnet/ccbluex/liquidbounce/features/module/modules/misc/LiquidChat;", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class ChatTokenCommand
extends Command {
    public final LiquidChat lChat;

    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length > 1) {
            if (StringsKt.equals(stringArray[1], "set", true)) {
                if (stringArray.length > 2) {
                    String string = StringUtils.toCompleteString(stringArray, 2);
                    Intrinsics.checkExpressionValueIsNotNull(string, "StringUtils.toCompleteString(args, 2)");
                    LiquidChat.Companion.setJwtToken(string);
                    this.lChat.getJwtValue().set(true);
                    if (this.lChat.getState()) {
                        this.lChat.setState(false);
                        this.lChat.setState(true);
                        {}
                    }
                } else {
                    this.chatSyntax("chattoken set <token>");
                    {}
                }
            } else if (StringsKt.equals(stringArray[1], "generate", true)) {
                if (!this.lChat.getState()) {
                    this.chat("\u00a7cError: \u00a77LiquidChat is disabled!");
                    return;
                }
                this.lChat.getClient().sendPacket(new ServerRequestJWTPacket());
                {}
            } else if (StringsKt.equals(stringArray[1], "copy", true)) {
                boolean bl;
                Object object = LiquidChat.Companion.getJwtToken();
                boolean bl2 = false;
                if (((String)object).length() == 0) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                if (bl) {
                    this.chat("\u00a7cError: \u00a77No token set! Generate one first using '" + LiquidBounce.INSTANCE.getCommandManager().getPrefix() + "chattoken generate'.");
                    return;
                }
                object = new StringSelection(LiquidChat.Companion.getJwtToken());
                Toolkit toolkit = Toolkit.getDefaultToolkit();
                Intrinsics.checkExpressionValueIsNotNull(toolkit, "Toolkit.getDefaultToolkit()");
                toolkit.getSystemClipboard().setContents((Transferable)object, (ClipboardOwner)object);
                this.chat("\u00a7aCopied to clipboard!");
                {}
            } else {}
        } else {
            this.chatSyntax("chattoken <set/copy/generate>");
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
                object = new String[]{"set", "generate", "copy"};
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
                    if (-5 < 0) continue;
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
                    if (" ".length() >= 0) continue;
                    return null;
                }
                list = (List)collection;
                if (("   ".length() & ~"   ".length()) != "   ".length()) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public ChatTokenCommand() {
        super("chattoken", new String[0]);
        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(LiquidChat.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.misc.LiquidChat");
        }
        this.lChat = (LiquidChat)module;
    }
}

