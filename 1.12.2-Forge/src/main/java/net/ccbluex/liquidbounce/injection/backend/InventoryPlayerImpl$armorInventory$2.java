/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005"}, d2={"<anonymous>", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "it", "Lnet/minecraft/item/ItemStack;", "kotlin.jvm.PlatformType", "invoke"})
public final class InventoryPlayerImpl$armorInventory$2
extends Lambda
implements kotlin.jvm.functions.Function1 {

    public static final InventoryPlayerImpl$armorInventory$2 INSTANCE = new InventoryPlayerImpl$armorInventory$2();

    @Nullable
    public final IItemStack invoke(ItemStack it) {
        IItemStack iItemStack;
        ItemStack itemStack = it;
        if (itemStack != null) {
            ItemStack $this$wrap$iv = itemStack;
            boolean $i$f$wrap = false;
            iItemStack = new ItemStackImpl($this$wrap$iv);
            {}
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    public InventoryPlayerImpl$armorInventory$2() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.minecraft.item.ItemStack)p0); }
}
