/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.utils.item;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.item.ArmorPiece;
import net.ccbluex.liquidbounce.utils.item.ItemUtils;

public class ArmorComparator
extends MinecraftInstance
implements Comparator<ArmorPiece> {
    public static double round(double d, int n) {
        if (n < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal bigDecimal = BigDecimal.valueOf(d);
        bigDecimal = bigDecimal.setScale(n, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    @Override
    public int compare(ArmorPiece armorPiece, ArmorPiece armorPiece2) {
        IItemArmor iItemArmor = armorPiece.getItemStack().getItem().asItemArmor();
        IItemArmor iItemArmor2 = armorPiece2.getItemStack().getItem().asItemArmor();
        int n = Integer.compare(iItemArmor.getArmorMaterial().getDurability(iItemArmor.getArmorType()), iItemArmor2.getArmorMaterial().getDurability(iItemArmor2.getArmorType()));
        if (n != 0) {
            return n;
        }
        if (iItemArmor.getArmorMaterial() != iItemArmor2.getArmorMaterial()) {
            return 0;
        }
        int n2 = Integer.compare(ItemUtils.getEnchantmentCount(armorPiece.getItemStack()), ItemUtils.getEnchantmentCount(armorPiece2.getItemStack()));
        if (n2 != 0) {
            return n2;
        }
        return 0;
    }

    
}

