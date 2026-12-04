/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.text.event.ClickEvent
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.minecraft.util.text.event.ClickEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/ClickEventImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/event/IClickEvent;", "wrapped", "Lnet/minecraft/util/text/event/ClickEvent;", "(Lnet/minecraft/util/text/event/ClickEvent;)V", "getWrapped", "()Lnet/minecraft/util/text/event/ClickEvent;", "equals", "", "other", "", "LiquidBounce"})
public final class ClickEventImpl
implements IClickEvent {
    @NotNull
    final private ClickEvent wrapped;

    public boolean equals(@Nullable Object object) {
        boolean bl;
        if (object instanceof ClickEventImpl && Intrinsics.areEqual(((ClickEventImpl)object).wrapped, this.wrapped)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final ClickEvent getWrapped() {
        return this.wrapped;
    }

    public ClickEventImpl(@NotNull ClickEvent clickEvent) {
        Intrinsics.checkParameterIsNotNull(clickEvent, "wrapped");
        this.wrapped = clickEvent;
    }
}

