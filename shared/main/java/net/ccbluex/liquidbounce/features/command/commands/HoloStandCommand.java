/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/HoloStandCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "LiquidBounce"})
public final class HoloStandCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        if (stringArray.length > 4) {
            if (MinecraftInstance.mc.getPlayerController().isNotCreative()) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
                return;
            }
            try {
                String string = stringArray[1];
                boolean bl = false;
                double d = Double.parseDouble(string);
                String string2 = stringArray[2];
                boolean bl2 = false;
                double d2 = Double.parseDouble(string2);
                String string3 = stringArray[3];
                boolean bl3 = false;
                double d3 = Double.parseDouble(string3);
                string3 = StringUtils.toCompleteString(stringArray, 4);
                IItemStack iItemStack = MinecraftInstance.classProvider.createItemStack(MinecraftInstance.classProvider.getItemEnum(ItemType.ARMOR_STAND));
                INBTTagCompound iNBTTagCompound = MinecraftInstance.classProvider.createNBTTagCompound();
                INBTTagCompound iNBTTagCompound2 = MinecraftInstance.classProvider.createNBTTagCompound();
                iNBTTagCompound2.setInteger("Invisible", 1);
                String string4 = string3;
                Intrinsics.checkExpressionValueIsNotNull(string4, "message");
                iNBTTagCompound2.setString("CustomName", string4);
                iNBTTagCompound2.setInteger("CustomNameVisible", 1);
                iNBTTagCompound2.setInteger("NoGravity", 1);
                INBTTagList iNBTTagList = MinecraftInstance.classProvider.createNBTTagList();
                iNBTTagList.appendTag(MinecraftInstance.classProvider.createNBTTagDouble(d));
                iNBTTagList.appendTag(MinecraftInstance.classProvider.createNBTTagDouble(d2));
                iNBTTagList.appendTag(MinecraftInstance.classProvider.createNBTTagDouble(d3));
                iNBTTagCompound2.setTag("Pos", iNBTTagList);
                iNBTTagCompound.setTag("EntityTag", iNBTTagCompound2);
                iItemStack.setTagCompound(iNBTTagCompound);
                iItemStack.setStackDisplayName("\u00a7c\u00a7lHolo\u00a7eStand");
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCreativeInventoryAction(36, iItemStack));
                this.chat("The HoloStand was successfully added to your inventory.");
                {}
            }
            catch (NumberFormatException numberFormatException) {
                this.chatSyntaxError();
            }
            return;
        }
        this.chatSyntax("holostand <x> <y> <z> <message...>");
    }

    public HoloStandCommand() {
        super("holostand", new String[0]);
    }
}

