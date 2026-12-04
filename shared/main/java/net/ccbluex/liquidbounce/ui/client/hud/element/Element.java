/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.ui.client.hud.element;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element$WhenMappings;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\b\u0010>\u001a\u00020\u0011H\u0016J\b\u0010?\u001a\u00020@H\u0016J\n\u0010A\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010B\u001a\u00020@2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0016J \u0010G\u001a\u00020@2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010H\u001a\u00020FH\u0016J\u0018\u0010I\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010J\u001a\u00020@H\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00038F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00038F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R&\u0010\u0005\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000307068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b8\u00109R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010)\"\u0004\b=\u0010+\u00a8\u0006K"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;", "(DDFLnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V", "border", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "getBorder", "()Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "setBorder", "(Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;)V", "drag", "", "getDrag", "()Z", "setDrag", "(Z)V", "info", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/ElementInfo;", "getInfo", "()Lnet/ccbluex/liquidbounce/ui/client/hud/element/ElementInfo;", "name", "", "getName", "()Ljava/lang/String;", "prevMouseX", "getPrevMouseX", "()F", "setPrevMouseX", "(F)V", "prevMouseY", "getPrevMouseY", "setPrevMouseY", "value", "renderX", "getRenderX", "()D", "setRenderX", "(D)V", "renderY", "getRenderY", "setRenderY", "getScale", "setScale", "getSide", "()Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;", "setSide", "(Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V", "values", "", "Lnet/ccbluex/liquidbounce/value/Value;", "getValues", "()Ljava/util/List;", "getX", "setX", "getY", "setY", "createElement", "destroyElement", "", "drawElement", "handleKey", "c", "", "keyCode", "", "handleMouseClick", "mouseButton", "isInBorder", "updateElement", "LiquidBounce"})
public abstract class Element
extends MinecraftInstance {
    @NotNull
    public final ElementInfo info;
    public float scale;
    @Nullable
    public Border border;
    public boolean drag;
    public float prevMouseX;
    public float prevMouseY;
    public double x;
    public double y;
    @NotNull
    public Side side;

    @NotNull
    public final ElementInfo getInfo() {
        return this.info;
    }

    public final float getScale() {
        if (this.info.disableScale()) {
            return 1.0f;
        }
        return this.scale;
    }

    public final void setScale(float f) {
        if (this.info.disableScale()) {
            return;
        }
        this.scale = f;
    }

    @NotNull
    public final String getName() {
        return this.info.name();
    }

    public final double getRenderX() {
        double d;
        switch (Element$WhenMappings.$EnumSwitchMapping$0[this.side.getHorizontal().ordinal()]) {
            case 1: {
                d = this.x;
                if (4 > -" ".length()) break;
                return 0.0;
            }
            case 2: {
                IMinecraft iMinecraft = MinecraftInstance.mc;
                Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                d = (double)(MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledWidth() / 2) - this.x;
                if (5 != 0) break;
                return 0.0;
            }
            case 3: {
                IMinecraft iMinecraft = MinecraftInstance.mc;
                Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                d = (double)MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledWidth() - this.x;
                if (null == null) break;
                return 0.0;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return d;
    }

    public final void setRenderX(double d) {
        switch (Element$WhenMappings.$EnumSwitchMapping$1[this.side.getHorizontal().ordinal()]) {
            case 1: {
                this.x += d;
                if ("   ".length() == "   ".length()) break;
                return;
            }
            case 2: 
            case 3: {
                this.x -= d;
                if (null == null) break;
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final double getRenderY() {
        double d;
        switch (Element$WhenMappings.$EnumSwitchMapping$2[this.side.getVertical().ordinal()]) {
            case 1: {
                d = this.y;
                if ("  ".length() == "  ".length()) break;
                return 0.0;
            }
            case 2: {
                IMinecraft iMinecraft = MinecraftInstance.mc;
                Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                d = (double)(MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledHeight() / 2) - this.y;
                if ("   ".length() != 4) break;
                return 0.0;
            }
            case 3: {
                IMinecraft iMinecraft = MinecraftInstance.mc;
                Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                d = (double)MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledHeight() - this.y;
                if ("   ".length() >= 0) break;
                return 0.0;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return d;
    }

    public final void setRenderY(double d) {
        switch (Element$WhenMappings.$EnumSwitchMapping$3[this.side.getVertical().ordinal()]) {
            case 1: {
                this.y += d;
                if (-" ".length() < " ".length()) break;
                return;
            }
            case 2: 
            case 3: {
                this.y -= d;
                if (" ".length() == " ".length()) break;
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Nullable
    public final Border getBorder() {
        return this.border;
    }

    public final void setBorder(@Nullable Border border) {
        this.border = border;
    }

    public final boolean getDrag() {
        return this.drag;
    }

    public final void setDrag(boolean bl) {
        this.drag = bl;
    }

    public final float getPrevMouseX() {
        return this.prevMouseX;
    }

    public final void setPrevMouseX(float f) {
        this.prevMouseX = f;
    }

    public final float getPrevMouseY() {
        return this.prevMouseY;
    }

    public final void setPrevMouseY(float f) {
        this.prevMouseY = f;
    }

    @NotNull
    public List<Value<?>> getValues() {
        try {
            Field[] fields = this.getClass().getDeclaredFields();
            List<Object> candidates = new ArrayList<>(fields.length);
            for (Field field : fields) {
                field.setAccessible(true);
                candidates.add(field.get(this));
            }
            List<Value<?>> values = new ArrayList<>();
            for (Object candidate : candidates) {
                if (candidate instanceof Value) {
                    values.add((Value<?>)candidate);
                }
            }
            return values;
        } catch (Throwable recoveryFailure) {
            throw Element.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public boolean createElement() {
        return true;
    }

    public void destroyElement() {
    }

    @Nullable
    public abstract Border drawElement();

    public void updateElement() {
    }

    public boolean isInBorder(double d, double d2) {
        boolean bl;
        Border border = this.border;
        if (border != null) {
            {}
        } else {
            return false;
        }
        Border border2 = border;
        float f = border2.getX();
        float f2 = border2.getX2();
        boolean bl2 = false;
        float f3 = Math.min(f, f2);
        f2 = border2.getY();
        float f4 = border2.getY2();
        boolean bl3 = false;
        f = Math.min(f2, f4);
        f4 = border2.getX();
        float f5 = border2.getX2();
        boolean bl4 = false;
        f2 = Math.max(f4, f5);
        f5 = border2.getY();
        float f6 = border2.getY2();
        boolean bl5 = false;
        f4 = Math.max(f5, f6);
        if (Element.HreBAiErMbFTK(f3, d) <= 0 && Element.HreBAiErMbFTK(f, d2) <= 0 && Element.lEQzWDZbaZmDZq(f2, d) >= 0 && Element.lEQzWDZbaZmDZq(f4, d2) >= 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public void handleMouseClick(double d, double d2, int n) {
    }

    public void handleKey(char c, int n) {
    }

    public final double getX() {
        return this.x;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final double getY() {
        return this.y;
    }

    public final void setY(double d) {
        this.y = d;
    }

    @NotNull
    public final Side getSide() {
        return this.side;
    }

    public final void setSide(@NotNull Side side) {
        Intrinsics.checkParameterIsNotNull(side, "<set-?>");
        this.side = side;
    }

    public Element(double d, double d2, float f, @NotNull Side side) {
        Intrinsics.checkParameterIsNotNull(side, "side");
        this.x = d;
        this.y = d2;
        this.side = side;
        ElementInfo elementInfo = this.getClass().getAnnotation(ElementInfo.class);
        if (elementInfo != null) {
            {}
        } else {
            throw (new IllegalArgumentException("Passed element with missing element info"));
        }
        this.info = elementInfo;
        this.scale = 1.0f;
        this.setScale(f);
    }

    public Element(double d, double d2, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? 2.0 : d), (((n & 2) != 0) ? 2.0 : d2), (((n & 4) != 0) ? 1.0f : f), (((n & 8) != 0) ? Side.Companion.cfr_renamed_0() : side));
    }

    public Element() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    private static int lEQzWDZbaZmDZq(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int HreBAiErMbFTK(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

