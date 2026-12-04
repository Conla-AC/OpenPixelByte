/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Lambda
 *  net.ccbluex.liquidbounce.api.minecraft.item.IItem
 *  net.ccbluex.liquidbounce.utils.MinecraftInstance
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "", "obj", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItem;", "invoke"})
public final class InvManager$findBetterItem$Recovered3
extends Lambda
implements Function1 {
    @NotNull
    public static final InvManager$findBetterItem$Recovered3 INSTANCE = new InvManager$findBetterItem$Recovered3();

    public InvManager$findBetterItem$Recovered3() {
        super(1);
    }

    @NotNull
    public final boolean invoke(@Nullable IItem item) {
        return MinecraftInstance.classProvider.isItemPickaxe((Object)item);
    }

    public Object invoke(Object x) { return Boolean.valueOf(invoke((IItem)x)); }
}
