/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.injection.backend.EnchantmentImpl;
import net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTBaseImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagCompoundImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagListImpl;
import net.ccbluex.liquidbounce.injection.implementations.IMixinItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0012H\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00105\u001a\u00020\u0006H\u0016J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010=\u001a\u00020.2\u0006\u00105\u001a\u00020\u00062\u0006\u0010>\u001a\u00020?H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0014\u0010!\u001a\u00020\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0015R(\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0011\u001a\u0004\u0018\u00010#8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,\u00a8\u0006@"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/ItemStackImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "wrapped", "Lnet/minecraft/item/ItemStack;", "(Lnet/minecraft/item/ItemStack;)V", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "enchantmentTagList", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagList;", "getEnchantmentTagList", "()Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagList;", "item", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItem;", "getItem", "()Lnet/ccbluex/liquidbounce/api/minecraft/item/IItem;", "value", "", "itemDamage", "getItemDamage", "()I", "setItemDamage", "(I)V", "itemDelay", "", "getItemDelay", "()J", "maxDamage", "getMaxDamage", "setMaxDamage", "maxItemUseDuration", "getMaxItemUseDuration", "stackSize", "getStackSize", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagCompound;", "tagCompound", "getTagCompound", "()Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagCompound;", "setTagCompound", "(Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagCompound;)V", "unlocalizedName", "getUnlocalizedName", "getWrapped", "()Lnet/minecraft/item/ItemStack;", "addEnchantment", "", "enchantment", "Lnet/ccbluex/liquidbounce/api/minecraft/enchantments/IEnchantment;", "level", "getAttributeModifier", "", "Lnet/ccbluex/liquidbounce/api/minecraft/entity/ai/attributes/IAttributeModifier;", "key", "getStrVsBlock", "", "block", "Lnet/ccbluex/liquidbounce/api/minecraft/block/state/IIBlockState;", "isSplash", "", "setStackDisplayName", "setTagInfo", "nbt", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTBase;", "LiquidBounce"})
public final class ItemStackImpl
implements IItemStack {
    @NotNull
    final private ItemStack wrapped;

    @Override
    public float getStrVsBlock(@NotNull IIBlockState iIBlockState) {
        Intrinsics.checkParameterIsNotNull(iIBlockState, "block");
        IIBlockState iIBlockState2 = iIBlockState;
        ItemStack itemStack = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)iIBlockState2).getWrapped();
        return itemStack.func_150997_a(iBlockState);
    }

    @Override
    public void setTagInfo(@NotNull String string, @NotNull INBTBase iNBTBase) {
        Intrinsics.checkParameterIsNotNull(string, "key");
        Intrinsics.checkParameterIsNotNull(iNBTBase, "nbt");
        INBTBase iNBTBase2 = iNBTBase;
        String string2 = string;
        ItemStack itemStack = this.wrapped;
        boolean bl = false;
        net.minecraft.nbt.NBTBase t = ((NBTBaseImpl)iNBTBase2).getWrapped();
        itemStack.func_77983_a(string2, t);
    }

    @Override
    @NotNull
    public IItemStack setStackDisplayName(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "displayName");
        ItemStack itemStack = this.wrapped.func_151001_c(string);
        Intrinsics.checkExpressionValueIsNotNull(itemStack, "wrapped.setStackDisplayName(displayName)");
        ItemStack itemStack2 = itemStack;
        boolean bl = false;
        return new ItemStackImpl(itemStack2);
    }

    @Override
    public void addEnchantment(@NotNull IEnchantment iEnchantment, int n) {
        Intrinsics.checkParameterIsNotNull(iEnchantment, "enchantment");
        IEnchantment iEnchantment2 = iEnchantment;
        ItemStack itemStack = this.wrapped;
        boolean bl = false;
        Enchantment enchantment = ((EnchantmentImpl)iEnchantment2).getWrapped();
        itemStack.func_77966_a(enchantment, n);
    }

    @Override
    @NotNull
    public Collection<IAttributeModifier> getAttributeModifier(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "key");
        return new WrappedCollection(this.wrapped.func_111283_C(EntityEquipmentSlot.MAINHAND).get(string), net.ccbluex.liquidbounce.injection.backend.ItemStackImpl$getAttributeModifier$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.ItemStackImpl$getAttributeModifier$2.INSTANCE);
    }

    @Override
    public boolean isSplash() {
        return Intrinsics.areEqual(this.wrapped.func_77973_b(), Items.field_185155_bH);
    }

    @Override
    @NotNull
    public String getDisplayName() {
        String string = this.wrapped.func_82833_r();
        Intrinsics.checkExpressionValueIsNotNull(string, "wrapped.displayName");
        return string;
    }

    @Override
    public int getMaxDamage() {
        return this.wrapped.func_77958_k();
    }

    @Override
    public void setMaxDamage(int n) {
    }

    @Override
    @NotNull
    public String getUnlocalizedName() {
        String string = this.wrapped.func_77977_a();
        Intrinsics.checkExpressionValueIsNotNull(string, "wrapped.unlocalizedName");
        return string;
    }

    @Override
    public int getMaxItemUseDuration() {
        return this.wrapped.func_77988_m();
    }

    @Override
    @Nullable
    public INBTTagList getEnchantmentTagList() {
        INBTTagList iNBTTagList;
        NBTTagList nBTTagList = this.wrapped.func_77986_q();
        if (nBTTagList != null) {
            NBTTagList nBTTagList2 = nBTTagList;
            boolean bl = false;
            iNBTTagList = new NBTTagListImpl(nBTTagList2);
            {}
        } else {
            iNBTTagList = null;
        }
        return iNBTTagList;
    }

    @Override
    @Nullable
    public INBTTagCompound getTagCompound() {
        INBTTagCompound iNBTTagCompound;
        NBTTagCompound nBTTagCompound = this.wrapped.func_77978_p();
        if (nBTTagCompound != null) {
            NBTTagCompound nBTTagCompound2 = nBTTagCompound;
            boolean bl = false;
            iNBTTagCompound = new NBTTagCompoundImpl(nBTTagCompound2);
            {}
        } else {
            iNBTTagCompound = null;
        }
        return iNBTTagCompound;
    }

    @Override
    public void setTagCompound(@Nullable INBTTagCompound iNBTTagCompound) {
        NBTTagCompound nBTTagCompound;
        ItemStack itemStack = this.wrapped;
        INBTTagCompound iNBTTagCompound2 = iNBTTagCompound;
        if (iNBTTagCompound2 != null) {
            INBTTagCompound iNBTTagCompound3 = iNBTTagCompound2;
            ItemStack itemStack2 = itemStack;
            boolean bl = false;
            INBTTagCompound iNBTTagCompound4 = iNBTTagCompound3;
            if (iNBTTagCompound4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.NBTTagCompoundImpl");
            }
            NBTTagCompound nBTTagCompound2 = (NBTTagCompound)((NBTTagCompoundImpl)iNBTTagCompound4).getWrapped();
            itemStack = itemStack2;
            nBTTagCompound = nBTTagCompound2;
            {}
        } else {
            nBTTagCompound = null;
        }
        itemStack.func_77982_d(nBTTagCompound);
    }

    @Override
    public int getStackSize() {
        return this.wrapped.field_77994_a;
    }

    @Override
    public int getItemDamage() {
        return this.wrapped.func_77952_i();
    }

    @Override
    public void setItemDamage(int n) {
        this.wrapped.func_77964_b(n);
    }

    @Override
    @Nullable
    public IItem getItem() {
        IItem iItem;
        Item item = this.wrapped.func_77973_b();
        if (item != null) {
            Item item2 = item;
            boolean bl = false;
            iItem = new ItemImpl<Item>(item2);
            {}
        } else {
            iItem = null;
        }
        return iItem;
    }

    @Override
    public long getItemDelay() {
        ItemStack itemStack = this.wrapped;
        if (itemStack == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinItemStack");
        }
        return ((IMixinItemStack)(Object)itemStack).getItemDelay();
    }

    @NotNull
    public final ItemStack getWrapped() {
        return this.wrapped;
    }

    public ItemStackImpl(@NotNull ItemStack itemStack) {
        Intrinsics.checkParameterIsNotNull(itemStack, "wrapped");
        this.wrapped = itemStack;
    }
}

