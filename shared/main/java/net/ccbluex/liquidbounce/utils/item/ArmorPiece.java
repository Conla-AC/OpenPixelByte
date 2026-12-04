/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.item;

import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;

public class ArmorPiece {
    public final IItemStack itemStack;
    public final int slot;

    public ArmorPiece(IItemStack iItemStack, int n) {
        this.itemStack = iItemStack;
        this.slot = n;
    }

    public int getArmorType() {
        return this.itemStack.getItem().asItemArmor().getArmorType();
    }

    public int getSlot() {
        return this.slot;
    }

    public IItemStack getItemStack() {
        return this.itemStack;
    }
}

