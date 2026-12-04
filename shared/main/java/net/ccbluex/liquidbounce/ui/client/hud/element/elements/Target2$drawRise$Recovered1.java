/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Lambda
 *  net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils
 *  net.ccbluex.liquidbounce.utils.render.ColorUtils
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0005"}, d2={"renderSideway", "", "x", "", "x1", "invoke"})
public final class Target2$drawRise$Recovered1
extends Lambda
implements Function2 {
    @NotNull
    public static final Target2$drawRise$Recovered1 INSTANCE = new Target2$drawRise$Recovered1();

    public Target2$drawRise$Recovered1() {
        super(2);
    }

    public final void invoke(int start, int end) {
        RenderUtils.quickDrawGradientSideways((double)start, (double)39.0, (double)end, (double)45.0, (int)ColorUtils.hslRainbow$default(ColorUtils.INSTANCE, start, 0.0f, 0.0f, 10, 0, 22, null).getRGB(), (int)ColorUtils.hslRainbow$default(ColorUtils.INSTANCE, end, 0.0f, 0.0f, 10, 0, 22, null).getRGB());
    }

    public Object invoke(Object a,Object b){invoke(((Number)a).intValue(),((Number)b).intValue());return Unit.INSTANCE;}
}
