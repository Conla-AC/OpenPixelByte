/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.text.event.ClickEvent
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.injection.backend.ClickEventImpl;
import net.minecraft.util.text.event.ClickEvent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/util/text/event/ClickEvent;", "Lnet/ccbluex/liquidbounce/api/minecraft/event/IClickEvent;", "wrap", "LiquidBounce"})
public final class ClickEventImplKt {
    @NotNull
    public static final ClickEvent unwrap(@NotNull IClickEvent iClickEvent) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iClickEvent, "$this$unwrap");
        return ((ClickEventImpl)iClickEvent).getWrapped();
    }

    @NotNull
    public static final IClickEvent wrap(@NotNull ClickEvent clickEvent) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(clickEvent, "$this$wrap");
        return new ClickEventImpl(clickEvent);
    }
}

