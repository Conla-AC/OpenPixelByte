/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package me.animation;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002/0B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0007J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010&\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0007\u00a8\u00061"}, d2={"Lme/animation/EaseUtils;", "", "()V", "apply", "", "type", "Lme/animation/EaseUtils$EnumEasingType;", "order", "Lme/animation/EaseUtils$EnumEasingOrder;", "value", "easeInBack", "x", "easeInBounce", "easeInCirc", "easeInCubic", "easeInElastic", "easeInExpo", "easeInOutBack", "easeInOutBounce", "easeInOutCirc", "easeInOutCubic", "easeInOutElastic", "easeInOutExpo", "easeInOutQuad", "easeInOutQuart", "easeInOutQuint", "easeInOutSine", "easeInQuad", "easeInQuart", "easeInQuint", "easeInSine", "easeOutBack", "easeOutBounce", "animeX", "easeOutCirc", "easeOutCubic", "easeOutElastic", "easeOutExpo", "easeOutQuad", "easeOutQuart", "easeOutQuint", "easeOutSine", "getEnumEasingList", "Lnet/ccbluex/liquidbounce/value/ListValue;", "name", "", "getEnumEasingOrderList", "EnumEasingOrder", "EnumEasingType", "LiquidBounce"})
public final class EaseUtils {
    public static final EaseUtils INSTANCE;

    @JvmStatic
    public static final double easeInSine(double d) {
        double d2 = d * Math.PI / 2.0;
        double d3 = 1.0;
        boolean bl = false;
        double d4 = Math.cos(d2);
        return d3 - d4;
    }

    @JvmStatic
    public static final double easeOutSine(double d) {
        double d2 = d * Math.PI / 2.0;
        boolean bl = false;
        return Math.sin(d2);
    }

    @JvmStatic
    public static final double easeInOutSine(double d) {
        double d2 = Math.PI * d;
        boolean bl = false;
        return -(Math.cos(d2) - 1.0) / 2.0;
    }

    @JvmStatic
    public static final double easeInQuad(double d) {
        return d * d;
    }

    @JvmStatic
    public static final double easeOutQuad(double d) {
        return 1.0 - (1.0 - d) * (1.0 - d);
    }

    @JvmStatic
    public static final double easeInOutQuad(double d) {
        double d2;
        if (EaseUtils.KhQWLoyEVpBZkQMeqIBU(d, 0.5) < 0) {
            d2 = 2.0 * d * d;
            {}
        } else {
            double d3 = -2.0 * d + 2.0;
            int n = 2;
            double d4 = 1.0;
            boolean bl = false;
            double d5 = Math.pow(d3, n);
            d2 = d4 - d5 / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInCubic(double d) {
        return d * d * d;
    }

    @JvmStatic
    public static final double easeOutCubic(double d) {
        double d2 = 1.0 - d;
        int n = 3;
        double d3 = 1.0;
        boolean bl = false;
        double d4 = Math.pow(d2, n);
        return d3 - d4;
    }

    @JvmStatic
    public static final double easeInOutCubic(double d) {
        double d2;
        if (EaseUtils.hfAajsgkkWt(d, 0.5) < 0) {
            d2 = 4.0 * d * d * d;
            {}
        } else {
            double d3 = -2.0 * d + 2.0;
            int n = 3;
            double d4 = 1.0;
            boolean bl = false;
            double d5 = Math.pow(d3, n);
            d2 = d4 - d5 / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInQuart(double d) {
        return d * d * d * d;
    }

    @JvmStatic
    public static final double easeOutQuart(double d) {
        double d2 = 1.0 - d;
        int n = 4;
        double d3 = 1.0;
        boolean bl = false;
        double d4 = Math.pow(d2, n);
        return d3 - d4;
    }

    @JvmStatic
    public static final double easeInOutQuart(double d) {
        double d2;
        if (EaseUtils.tJhTZuuJxDesFoWi(d, 0.5) < 0) {
            d2 = 8.0 * d * d * d * d;
            {}
        } else {
            double d3 = -2.0 * d + 2.0;
            int n = 4;
            double d4 = 1.0;
            boolean bl = false;
            double d5 = Math.pow(d3, n);
            d2 = d4 - d5 / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInQuint(double d) {
        return d * d * d * d * d;
    }

    @JvmStatic
    public static final double easeOutQuint(double d) {
        double d2 = 1.0 - d;
        int n = 5;
        double d3 = 1.0;
        boolean bl = false;
        double d4 = Math.pow(d2, n);
        return d3 - d4;
    }

    @JvmStatic
    public static final double easeInOutQuint(double d) {
        double d2;
        if (EaseUtils.bvGErQkiHRZlVZibu(d, 0.5) < 0) {
            d2 = 16.0 * d * d * d * d * d;
            {}
        } else {
            double d3 = -2.0 * d + 2.0;
            int n = 5;
            double d4 = 1.0;
            boolean bl = false;
            double d5 = Math.pow(d3, n);
            d2 = d4 - d5 / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInExpo(double d) {
        double d2;
        if (EaseUtils.gxWpzbYBVXtkbMVPs(d, 0.0) == 0) {
            d2 = 0.0;
            {}
        } else {
            double d3 = 2.0;
            double d4 = 10.0 * d - 10.0;
            boolean bl = false;
            d2 = Math.pow(d3, d4);
        }
        return d2;
    }

    @JvmStatic
    public static final double easeOutExpo(double d) {
        double d2;
        if (EaseUtils.lDXaTzACMEkEYbp(d, 1.0) == 0) {
            d2 = 1.0;
            {}
        } else {
            double d3 = 2.0;
            double d4 = -10.0 * d;
            double d5 = 1.0;
            boolean bl = false;
            double d6 = Math.pow(d3, d4);
            d2 = d5 - d6;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInOutExpo(double d) {
        double d2;
        if (EaseUtils.qdNbuNMHoMuKmEEZhdz(d, 0.0) == 0) {
            d2 = 0.0;
            {}
        } else if (EaseUtils.qdNbuNMHoMuKmEEZhdz(d, 1.0) == 0) {
            d2 = 1.0;
            {}
        } else if (EaseUtils.qdNbuNMHoMuKmEEZhdz(d, 0.5) < 0) {
            double d3 = 2.0;
            double d4 = 20.0 * d - 10.0;
            boolean bl = false;
            d2 = Math.pow(d3, d4) / 2.0;
            {}
        } else {
            double d5 = 2.0;
            double d6 = -20.0 * d + 10.0;
            double d7 = 2;
            boolean bl = false;
            double d8 = Math.pow(d5, d6);
            d2 = (d7 - d8) / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInCirc(double d) {
        double d2 = d;
        int n = 2;
        double d3 = 1.0;
        double d4 = 1.0;
        boolean bl = false;
        double d5 = Math.pow(d2, n);
        d2 = d3 - d5;
        n = 0;
        d3 = Math.sqrt(d2);
        return d4 - d3;
    }

    @JvmStatic
    public static final double easeOutCirc(double d) {
        double d2 = d - 1.0;
        int n = 2;
        double d3 = 1.0;
        boolean bl = false;
        double d4 = Math.pow(d2, n);
        d2 = d3 - d4;
        n = 0;
        return Math.sqrt(d2);
    }

    @JvmStatic
    public static final double easeInOutCirc(double d) {
        double d2;
        if (EaseUtils.RGuteGJsCTYc(d, 0.5) < 0) {
            double d3 = 2.0 * d;
            int n = 2;
            double d4 = 1.0;
            double d5 = 1.0;
            boolean bl = false;
            double d6 = Math.pow(d3, n);
            d3 = d4 - d6;
            n = 0;
            d4 = Math.sqrt(d3);
            d2 = (d5 - d4) / 2.0;
            {}
        } else {
            double d7 = -2.0 * d + 2.0;
            int n = 2;
            double d8 = 1.0;
            boolean bl = false;
            double d9 = Math.pow(d7, n);
            d7 = d8 - d9;
            n = 0;
            d2 = (Math.sqrt(d7) + 1.0) / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInBack(double d) {
        double d2 = 1.70158;
        double d3 = d2 + 1.0;
        return d3 * d * d * d - d2 * d * d;
    }

    @JvmStatic
    public static final double easeOutBack(double d) {
        double d2 = 1.70158;
        double d3 = d2 + 1.0;
        double d4 = d - 1.0;
        int n = 3;
        double d5 = d3;
        double d6 = 1.0;
        boolean bl = false;
        double d7 = Math.pow(d4, n);
        double d8 = d6 + d5 * d7;
        d4 = d - 1.0;
        n = 2;
        d5 = d2;
        d6 = d8;
        bl = false;
        d7 = Math.pow(d4, n);
        return d6 + d5 * d7;
    }

    @JvmStatic
    public static final double easeInOutBack(double d) {
        double d2;
        double d3 = 1.70158;
        double d4 = d3 * 1.525;
        if (EaseUtils.dZGGAHgTmyJtNNn(d, 0.5) < 0) {
            double d5 = 2.0 * d;
            int n = 2;
            boolean bl = false;
            d2 = Math.pow(d5, n) * ((d4 + 1.0) * 2.0 * d - d4) / 2.0;
            {}
        } else {
            double d6 = 2.0 * d - 2.0;
            int n = 2;
            boolean bl = false;
            d2 = (Math.pow(d6, n) * ((d4 + 1.0) * (d * 2.0 - 2.0) + d4) + 2.0) / 2.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInElastic(double d) {
        double d2;
        double d3 = 2.0943951023931953;
        if (EaseUtils.LOmJVExzbxJbaJOf(d, 0.0) == 0) {
            d2 = 0.0;
            {}
        } else if (EaseUtils.LOmJVExzbxJbaJOf(d, 1.0) == 0) {
            d2 = 1.0;
            {}
        } else {
            double d4 = -2.0;
            double d5 = 10.0 * d - 10.0;
            boolean bl = false;
            double d6 = Math.pow(d4, d5);
            d4 = (d * 10.0 - 10.75) * d3;
            double d7 = d6;
            boolean bl2 = false;
            double d8 = Math.sin(d4);
            d2 = d7 * d8;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeOutElastic(double d) {
        double d2;
        double d3 = 2.0943951023931953;
        if (EaseUtils.deHItvOAnOXYQRrDUVdC(d, 0.0) == 0) {
            d2 = 0.0;
            {}
        } else if (EaseUtils.deHItvOAnOXYQRrDUVdC(d, 1.0) == 0) {
            d2 = 1.0;
            {}
        } else {
            double d4 = 2.0;
            double d5 = -10.0 * d;
            boolean bl = false;
            double d6 = Math.pow(d4, d5);
            d4 = (d * 10.0 - 0.75) * d3;
            double d7 = d6;
            boolean bl2 = false;
            double d8 = Math.sin(d4);
            d2 = d7 * d8 + 1.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInOutElastic(double d) {
        double d2;
        double d3 = 1.3962634015954636;
        if (EaseUtils.rNCVQsZzBCe(d, 0.0) == 0) {
            d2 = 0.0;
            {}
        } else if (EaseUtils.rNCVQsZzBCe(d, 1.0) == 0) {
            d2 = 1.0;
            {}
        } else if (EaseUtils.rNCVQsZzBCe(d, 0.5) < 0) {
            double d4 = 2.0;
            double d5 = 20.0 * d - 10.0;
            boolean bl = false;
            double d6 = Math.pow(d4, d5);
            d4 = (20.0 * d - 11.125) * d3;
            double d7 = d6;
            boolean bl2 = false;
            double d8 = Math.sin(d4);
            d2 = -(d7 * d8) / 2.0;
            {}
        } else {
            double d9 = 2.0;
            double d10 = -20.0 * d + 10.0;
            boolean bl = false;
            double d11 = Math.pow(d9, d10);
            d9 = (20.0 * d - 11.125) * d3;
            double d12 = d11;
            boolean bl3 = false;
            double d13 = Math.sin(d9);
            d2 = d12 * d13 / 2.0 + 1.0;
        }
        return d2;
    }

    @JvmStatic
    public static final double easeInBounce(double d) {
        return 1.0 - EaseUtils.easeOutBounce(1.0 - d);
    }

    @JvmStatic
    public static final double easeOutBounce(double d) {
        double d2 = d;
        double d3 = 7.5625;
        double d4 = 2.75;
        if (EaseUtils.ooJwgyPSCRLHyyFJUWE(d2, 1.0 / d4) < 0) {
            return d3 * d2 * d2;
        }
        if (EaseUtils.ooJwgyPSCRLHyyFJUWE(d2, 2.0 / d4) < 0) {
            return d3 * ((d2 -= 1.5) / d4) * d2 + 0.75;
        }
        if (EaseUtils.ooJwgyPSCRLHyyFJUWE(d2, 2.5 / d4) < 0) {
            return d3 * ((d2 -= 2.25) / d4) * d2 + 0.9375;
        }
        return d3 * ((d2 -= 2.625) / d4) * d2 + 0.984375;
    }

    @JvmStatic
    public static final double easeInOutBounce(double d) {
        double d2;
        if (EaseUtils.senvfMkeEOFuJpC(d, 0.5) < 0) {
            d2 = (1.0 - EaseUtils.easeOutBounce(1.0 - 2.0 * d)) / 2.0;
            {}
        } else {
            d2 = (1.0 + EaseUtils.easeOutBounce(2.0 * d - 1.0)) / 2.0;
        }
        return d2;
    }

    @JvmStatic
    @NotNull
    public static final ListValue getEnumEasingList(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        EnumEasingType[] entries = EnumEasingType.values();
        Collection<String> names = new ArrayList<String>(entries.length);
        for (EnumEasingType entry : entries) {
            names.add(entry.toString());
        }
        String[] array = names.toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String defaultValue = EnumEasingType.SINE.toString();
        return new ListValue(string, array, defaultValue);
    }

    @JvmStatic
    @NotNull
    public static final ListValue getEnumEasingOrderList(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        EnumEasingOrder[] entries = EnumEasingOrder.values();
        Collection<String> names = new ArrayList<String>(entries.length);
        for (EnumEasingOrder entry : entries) {
            names.add(entry.toString());
        }
        String[] array = names.toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String defaultValue = EnumEasingOrder.FAST_AT_START.toString();
        return new ListValue(string, array, defaultValue);
    }

    @JvmStatic
    public static final double apply(@NotNull EnumEasingType enumEasingType, @NotNull EnumEasingOrder enumEasingOrder, double d) {
        double d2;
        Method method;
        boolean bl;
        Method[] methodArray;
        block7: {
            Intrinsics.checkParameterIsNotNull((Object)enumEasingType, "type");
            Intrinsics.checkParameterIsNotNull((Object)enumEasingOrder, "order");
            if (enumEasingType == EnumEasingType.NONE) {
                return d;
            }
            String string = "ease" + enumEasingOrder.getMethodName() + enumEasingType.getFriendlyName();
            Method[] methodArray2 = INSTANCE.getClass().getDeclaredMethods();
            Intrinsics.checkExpressionValueIsNotNull(methodArray2, "this.javaClass.declaredMethods");
            methodArray = methodArray2;
            bl = false;
            Method[] methodArray3 = methodArray;
            boolean bl2 = false;
            Method[] methodArray4 = methodArray3;
            int n = methodArray4.length;
            for (int i = 0; i < n; ++i) {
                Method method2;
                Method method3 = method2 = methodArray4[i];
                boolean bl3 = false;
                Method method4 = method3;
                Intrinsics.checkExpressionValueIsNotNull(method4, "it");
                if (!method4.getName().equals(string)) continue;
                method = method2;
                {}
                break block7;
            }
            method = null;
        }
        Method resolvedMethod = method;
        bl = false;
        boolean bl4 = false;
        Method methodArray5 = resolvedMethod;
        boolean bl5 = false;
        if (methodArray5 != null) {
            Object object = recoveryInvokeEase(methodArray5, d);
            if (object == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
            }
            d2 = (Double)object;
            {}
        } else {
            d2 = d;
        }
        return d2;
    }

    static {
        EaseUtils easeUtils;
        INSTANCE = easeUtils = new EaseUtils();
    }

    private static int KhQWLoyEVpBZkQMeqIBU(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int hfAajsgkkWt(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int tJhTZuuJxDesFoWi(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int bvGErQkiHRZlVZibu(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int gxWpzbYBVXtkbMVPs(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int lDXaTzACMEkEYbp(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int qdNbuNMHoMuKmEEZhdz(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int RGuteGJsCTYc(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int dZGGAHgTmyJtNNn(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int LOmJVExzbxJbaJOf(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int deHItvOAnOXYQRrDUVdC(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int rNCVQsZzBCe(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int ooJwgyPSCRLHyyFJUWE(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int senvfMkeEOFuJpC(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012"}, d2={"Lme/animation/EaseUtils$EnumEasingType;", "", "(Ljava/lang/String;I)V", "friendlyName", "", "getFriendlyName", "()Ljava/lang/String;", "NONE", "SINE", "QUAD", "CUBIC", "QUART", "QUINT", "EXPO", "CIRC", "BACK", "ELASTIC", "BOUNCE", "LiquidBounce"})
    public static enum EnumEasingType {
        NONE,
        SINE,
        QUAD,
        CUBIC,
        QUART,
        QUINT,
        EXPO,
        CIRC,
        BACK,
        ELASTIC,
        BOUNCE;

        @NotNull
        public final String friendlyName;

        

        @NotNull
        public final String getFriendlyName() {
            return this.friendlyName;
        }

        private EnumEasingType() {
            String string2;
            String string3 = this.name();
            int n2 = 0;
            int n3 = 1;
            StringBuilder stringBuilder = new StringBuilder();
            EnumEasingType enumEasingType = this;
            boolean bl = false;
            String string4 = string3;
            if (string4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string5 = string4.substring(n2, n3);
            Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
            string3 = string2 = string5;
            n2 = 0;
            String string6 = string3;
            if (string6 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string7 = string6.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(string7, "(this as java.lang.String).toUpperCase()");
            string2 = string7;
            string3 = this.name();
            n2 = 1;
            n3 = this.name().length();
            stringBuilder = stringBuilder.append(string2);
            bl = false;
            String string8 = string3;
            if (string8 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string9 = string8.substring(n2, n3);
            Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
            string3 = string2 = string9;
            n2 = 0;
            String string10 = string3;
            if (string10 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string11 = string10.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string11, "(this as java.lang.String).toLowerCase()");
            string2 = string11;
            this.friendlyName = stringBuilder.append(string2).toString();
        }




    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lme/animation/EaseUtils$EnumEasingOrder;", "", "methodName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMethodName", "()Ljava/lang/String;", "FAST_AT_START", "FAST_AT_END", "FAST_AT_START_AND_END", "LiquidBounce"})
    public static enum EnumEasingOrder {
        FAST_AT_START("Out"),
        FAST_AT_END("In"),
        FAST_AT_START_AND_END("InOut");

        @NotNull
        public final String methodName;

        

        @NotNull
        public final String getMethodName() {
            return this.methodName;
        }

        private EnumEasingOrder(String string2) {
            this.methodName = string2;
        }




    }

    private static Object recoveryInvokeEase(Method method, double value) {
        try {
            return method.invoke(INSTANCE, value);
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException error) {
            return EaseUtils.<Object, RuntimeException>recoveryRethrow(error);
        }
    }

    @SuppressWarnings("unchecked")
    private static <R, E extends Throwable> R recoveryRethrow(Throwable error) throws E {
        throw (E) error;
    }
}

