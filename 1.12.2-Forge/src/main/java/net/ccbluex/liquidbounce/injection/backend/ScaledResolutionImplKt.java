/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.ScaledResolution
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.injection.backend.ScaledResolutionImpl;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/client/gui/ScaledResolution;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IScaledResolution;", "wrap", "LiquidBounce"})
public final class ScaledResolutionImplKt {
    @NotNull
    public static final ScaledResolution unwrap(@NotNull IScaledResolution iScaledResolution) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iScaledResolution, "$this$unwrap");
        return ((ScaledResolutionImpl)iScaledResolution).getWrapped();
    }

    @NotNull
    public static final IScaledResolution wrap(@NotNull ScaledResolution scaledResolution) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(scaledResolution, "$this$wrap");
        return new ScaledResolutionImpl(scaledResolution);
    }
}

