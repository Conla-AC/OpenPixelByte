/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.minecraft.IArmorMaterial;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/ArmorMaterialImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/minecraft/IArmorMaterial;", "wrapped", "Lnet/minecraft/item/ItemArmor$ArmorMaterial;", "(Lnet/minecraft/item/ItemArmor$ArmorMaterial;)V", "enchantability", "", "getEnchantability", "()I", "getWrapped", "()Lnet/minecraft/item/ItemArmor$ArmorMaterial;", "equals", "", "other", "", "getDamageReductionAmount", "type", "getDurability", "LiquidBounce"})
public final class ArmorMaterialImpl
implements IArmorMaterial {
    @NotNull
    final private ItemArmor.ArmorMaterial wrapped;

    @Override
    public int getEnchantability() {
        return this.wrapped.func_78045_a();
    }

    @Override
    public int getDamageReductionAmount(int n) {
        EntityEquipmentSlot entityEquipmentSlot;
        int n2 = n;
        ItemArmor.ArmorMaterial armorMaterial = this.wrapped;
        boolean bl = false;
        switch (n2) {
            case 0: {
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                if ((0x11 & (0x11 ^ -" ".length())) == 0) break;
                return 0x63 & (0x63 ^ -" ".length());
            }
            case 1: {
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                if ((0x53 & (0x53 ^ -" ".length())) < "  ".length()) break;
                return 0x50 & (0x50 ^ -" ".length());
            }
            case 2: {
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                if ("  ".length() == "  ".length()) break;
                return (0x14 ^ " ".length()) & (0x15 ^ -" ".length());
            }
            case 3: {
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                if ((0x3E & (0x3E ^ -" ".length())) == 0) break;
                return 0x18 & (0x18 ^ -" ".length());
            }
            case 4: {
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                if (4 >= 0) break;
                return 0;
            }
            case 5: {
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                if (4 > "  ".length()) break;
                return 0x13 & (0x13 ^ -" ".length());
            }
            default: {
                throw (new IllegalArgumentException("Invalid armorType " + n2));
            }
        }
        EntityEquipmentSlot entityEquipmentSlot2 = entityEquipmentSlot;
        return armorMaterial.func_78044_b(entityEquipmentSlot2);
    }

    @Override
    public int getDurability(int n) {
        EntityEquipmentSlot entityEquipmentSlot;
        int n2 = n;
        ItemArmor.ArmorMaterial armorMaterial = this.wrapped;
        boolean bl = false;
        switch (n2) {
            case 0: {
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                if (-5 < 0) break;
                return 0;
            }
            case 1: {
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                if ("   ".length() == "   ".length()) break;
                return 0;
            }
            case 2: {
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                if (-" ".length() <= (0x31 & (0x31 ^ -" ".length()))) break;
                return 0x44 & (0x44 ^ -" ".length());
            }
            case 3: {
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                if (-" ".length() < 0) break;
                return 0;
            }
            case 4: {
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                if (-" ".length() < 0) break;
                return 0xB & (0xB ^ -" ".length());
            }
            case 5: {
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                if ("   ".length() > "  ".length()) break;
                return 0x45 & (0x45 ^ -" ".length());
            }
            default: {
                throw (new IllegalArgumentException("Invalid armorType " + n2));
            }
        }
        EntityEquipmentSlot entityEquipmentSlot2 = entityEquipmentSlot;
        return armorMaterial.func_78046_a(entityEquipmentSlot2);
    }

    public boolean equals(@Nullable Object object) {
        boolean bl;
        if (object instanceof ArmorMaterialImpl && ((ArmorMaterialImpl)object).wrapped == this.wrapped) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final ItemArmor.ArmorMaterial getWrapped() {
        return this.wrapped;
    }

    public ArmorMaterialImpl(@NotNull ItemArmor.ArmorMaterial armorMaterial) {
        Intrinsics.checkParameterIsNotNull(armorMaterial, "wrapped");
        this.wrapped = armorMaterial;
    }
}

