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
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.item.ItemUtils;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/GiveCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class GiveCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (MinecraftInstance.mc.getPlayerController().isNotCreative()) {
            this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
            return;
        }
        if (stringArray.length > 1) {
            int n;
            IItemStack iItemStack = ItemUtils.createItem(StringUtils.toCompleteString(stringArray, 1));
            if (iItemStack == null) {
                this.chatSyntaxError();
                return;
            }
            int n2 = -1;
            int n3 = 44;
            for (n = 36; n <= n3; ++n) {
                if (iEntityPlayerSP2.getInventoryContainer().getSlot(n).getStack() != null) continue;
                n2 = n;
                if (0 <= 0) break;
                return;
            }
            if (n2 == -1) {
                n3 = 44;
                for (n = 9; n <= n3; ++n) {
                    if (iEntityPlayerSP2.getInventoryContainer().getSlot(n).getStack() != null) continue;
                    n2 = n;
                    if (" ".length() > 0) break;
                    return;
                }
            }
            if (n2 != -1) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCreativeInventoryAction(n2, iItemStack));
                this.chat("\u00a77Given [\u00a78" + iItemStack.getDisplayName() + "\u00a77] * \u00a78" + iItemStack.getStackSize() + "\u00a77 to \u00a78" + MinecraftInstance.mc.getSession().getUsername() + "\u00a77.");
                {}
            } else {
                this.chat("Your inventory is full.");
            }
            return;
        }
        this.chatSyntax("give <item> [amount] [data] [datatag]");
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] stringArray) {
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
                boolean bl3;
                Object object2;
                Object t;
                object = MinecraftInstance.functions.getItemRegistryKeys();
                bl2 = false;
                Object object3 = object;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(((java.util.Collection)object), 10));
                boolean bl4 = false;
                Iterator iterator2 = ((java.util.Collection)object3).iterator();
                while (iterator2.hasNext()) {
                    String string;
                    t = iterator2.next();
                    object2 = (IResourceLocation)t;
                    Collection collection2 = collection;
                    bl3 = false;
                    String string2 = ((net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation)object2).getResourcePath();
                    boolean bl5 = false;
                    String string3 = string2;
                    if (string3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    string = string3.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string, "(this as java.lang.String).toLowerCase()");
                    collection2.add(string);
                    if (4 > 0) continue;
                    return null;
                }
                object = (List)collection;
                bl2 = false;
                object3 = object;
                collection = new ArrayList();
                bl4 = false;
                iterator2 = ((java.util.List)object3).iterator();
                while (iterator2.hasNext()) {
                    t = iterator2.next();
                    object2 = (String)t;
                    bl3 = false;
                    if (!StringsKt.startsWith((String)object2, stringArray[0], true)) continue;
                    collection.add(t);
                    if (-" ".length() < 4) continue;
                    return null;
                }
                return (List)collection;
            }
        }
        return CollectionsKt.emptyList();
    }

    public GiveCommand() {
        super("give", "item", "i", "get");
    }
}

