/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.stats.StatBase
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.ccbluex.liquidbounce.injection.backend.StatBaseImpl;
import net.minecraft.stats.StatBase;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/stats/StatBase;", "Lnet/ccbluex/liquidbounce/api/minecraft/stats/IStatBase;", "wrap", "LiquidBounce"})
public final class StatBaseImplKt {
    @NotNull
    public static final StatBase unwrap(@NotNull IStatBase iStatBase) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iStatBase, "$this$unwrap");
        return ((StatBaseImpl)iStatBase).getWrapped();
    }

    @NotNull
    public static final IStatBase wrap(@NotNull StatBase statBase) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(statBase, "$this$wrap");
        return new StatBaseImpl(statBase);
    }
}

