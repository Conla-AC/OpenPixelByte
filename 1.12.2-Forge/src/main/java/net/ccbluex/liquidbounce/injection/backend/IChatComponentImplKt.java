/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.text.ITextComponent
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.injection.backend.IChatComponentImpl;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/util/text/ITextComponent;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IIChatComponent;", "wrap", "LiquidBounce"})
public final class IChatComponentImplKt {
    @NotNull
    public static final ITextComponent unwrap(@NotNull IIChatComponent iIChatComponent) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iIChatComponent, "$this$unwrap");
        return ((IChatComponentImpl)iIChatComponent).getWrapped();
    }

    @NotNull
    public static final IIChatComponent wrap(@NotNull ITextComponent iTextComponent) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iTextComponent, "$this$wrap");
        return new IChatComponentImpl(iTextComponent);
    }
}

