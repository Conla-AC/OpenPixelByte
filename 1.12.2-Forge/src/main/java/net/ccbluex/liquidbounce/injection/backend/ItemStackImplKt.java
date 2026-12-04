/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/item/ItemStack;", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "wrap", "LiquidBounce"})
public final class ItemStackImplKt {
    @NotNull
    public static final ItemStack unwrap(@NotNull IItemStack iItemStack) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iItemStack, "$this$unwrap");
        return ((ItemStackImpl)iItemStack).getWrapped();
    }

    @NotNull
    public static final IItemStack wrap(@NotNull ItemStack itemStack) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(itemStack, "$this$wrap");
        return new ItemStackImpl(itemStack);
    }
}

