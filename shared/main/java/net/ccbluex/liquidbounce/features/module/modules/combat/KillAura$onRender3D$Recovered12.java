/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function9
 *  kotlin.jvm.internal.Lambda
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\r"}, d2={"drawCircle", "", "x", "", "y", "z", "width", "", "radius", "red", "green", "blue", "alp", "invoke"})
public final class KillAura$onRender3D$Recovered12
extends Lambda
implements Function9 {
    @NotNull
    public static final KillAura$onRender3D$Recovered12 INSTANCE = new KillAura$onRender3D$Recovered12();

    public KillAura$onRender3D$Recovered12() {
        super(9);
    }

    public final void invoke(double x, double y, double z, float width, double radius, float red, float green, float blue, float alpha) {
        GL11.glLineWidth((float)width);
        GL11.glBegin((int)2);
        GL11.glColor4f((float)red, (float)green, (float)blue, (float)alpha);
        for (int index = 0; index < 361; ++index) {
            double angle = (double)index * Math.PI / 180.0;
            GL11.glVertex3d((double)(x - Math.sin(angle) * radius), (double)y, (double)(z + Math.cos(angle) * radius));
        }
        GL11.glEnd();
    }

    public Object invoke(Object a,Object b,Object c,Object d,Object e,Object f,Object g,Object h,Object i){invoke(((Number)a).doubleValue(),((Number)b).doubleValue(),((Number)c).doubleValue(),((Number)d).floatValue(),((Number)e).doubleValue(),((Number)f).floatValue(),((Number)g).floatValue(),((Number)h).floatValue(),((Number)i).floatValue());return Unit.INSTANCE;}
}
