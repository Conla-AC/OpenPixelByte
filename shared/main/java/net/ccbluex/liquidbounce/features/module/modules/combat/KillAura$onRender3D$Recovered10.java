/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Lambda
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003"}, d2={"easeInOutQuart", "", "x", "invoke"})
public final class KillAura$onRender3D$Recovered10
extends Lambda
implements Function1 {
    @NotNull
    public static final KillAura$onRender3D$Recovered10 INSTANCE = new KillAura$onRender3D$Recovered10();

    public KillAura$onRender3D$Recovered10() {
        super(1);
    }

    @NotNull
    public final double invoke(double x) {
        return x < 0.5 ? 8.0 * x * x * x * x : 1.0 - Math.pow(-2.0 * x + 2.0, 4.0) / 2.0;
    }

    public Object invoke(Object x) { return Double.valueOf(invoke(((Number)x).doubleValue())); }

    private static int PLrvjxIsbcMuFoV(double a, double b) { return a == b ? 0 : (a < b ? -1 : 1); }
}
