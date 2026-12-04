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
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/EnchantCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class EnchantCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        block17: {
            int n;
            int n2;
            IEnchantment iEnchantment;
            Object object;
            int n3;
            int n4;
            IItem iItem;
            IItemStack iItemStack;
            IItemStack iItemStack2;
            Intrinsics.checkParameterIsNotNull(stringArray, "args");
            if (stringArray.length <= 2) break block17;
            if (MinecraftInstance.mc.getPlayerController().isNotCreative()) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
                return;
            }
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP != null) {
                iItemStack2 = iEntityPlayerSP.getHeldItem();
                {}
            } else {
                iItemStack2 = null;
            }
            IItemStack iItemStack3 = iItemStack = iItemStack2;
            if (iItemStack3 != null) {
                iItem = iItemStack3.getItem();
                {}
            } else {
                iItem = null;
            }
            if (iItem == null) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to hold an item.");
                return;
            }
            try {
                String string = stringArray[1];
                n4 = 0;
                n3 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                object = MinecraftInstance.functions.getEnchantmentByLocation(stringArray[1]);
                if (object == null) {
                    this.chat("There is no enchantment with the name '" + stringArray[1] + '\'');
                    return;
                }
                n3 = ((net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment)object).getEffectId();
            }
            {}
            if ((iEnchantment = MinecraftInstance.functions.getEnchantmentById(n2 = n3)) == null) {
                this.chat("There is no enchantment with the ID '" + n2 + '\'');
                return;
            }
            try {
                object = stringArray[2];
                boolean bl = false;
                n = Integer.parseInt((String)object);
            }
            catch (NumberFormatException numberFormatException) {
                this.chatSyntaxError();
                return;
            }
            {}
            n4 = n;
            iItemStack.addEnchantment(iEnchantment, n4);
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketCreativeInventoryAction(36 + iEntityPlayerSP2.getInventory().getCurrentItem(), iItemStack));
            this.chat(iEnchantment.getTranslatedName(n4) + " added to " + iItemStack.getDisplayName() + '.');
            return;
        }
        this.chatSyntax("enchant <type> [level]");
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
                object = MinecraftInstance.functions.getEnchantments();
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
                    if (-"  ".length() <= 0) continue;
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
                    if ("  ".length() == "  ".length()) continue;
                    return null;
                }
                return (List)collection;
            }
        }
        return CollectionsKt.emptyList();
    }

    public EnchantCommand() {
        super("enchant", new String[0]);
    }
}

