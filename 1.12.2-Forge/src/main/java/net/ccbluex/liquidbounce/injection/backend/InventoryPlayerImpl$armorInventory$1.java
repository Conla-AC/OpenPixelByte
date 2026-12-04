/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/minecraft/item/ItemStack;", "it", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "invoke"})
public final class InventoryPlayerImpl$armorInventory$1
extends Lambda
implements kotlin.jvm.functions.Function1 {

    public static final InventoryPlayerImpl$armorInventory$1 INSTANCE = new InventoryPlayerImpl$armorInventory$1();

    @Nullable
    public final ItemStack invoke(@Nullable IItemStack it) {
        ItemStack itemStack;
        IItemStack iItemStack = it;
        if (iItemStack != null) {
            IItemStack $this$unwrap$iv = iItemStack;
            boolean $i$f$unwrap = false;
            IItemStack iItemStack2 = $this$unwrap$iv;
            if (iItemStack2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ItemStackImpl");
            }
            itemStack = ((ItemStackImpl)iItemStack2).getWrapped();
            {}
        } else {
            itemStack = null;
        }
        return itemStack;
    }

    public InventoryPlayerImpl$armorInventory$1() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.ccbluex.liquidbounce.api.minecraft.item.IItemStack)p0); }
}
