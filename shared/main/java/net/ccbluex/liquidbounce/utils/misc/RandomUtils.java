/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.utils.misc;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH\u0007\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/liquidbounce/utils/misc/RandomUtils;", "", "()V", "nextDouble", "", "startInclusive", "endInclusive", "nextFloat", "", "nextInt", "", "endExclusive", "random", "", "length", "chars", "", "randomNumber", "randomString", "LiquidBounce"})
public final class RandomUtils {
    public static final RandomUtils INSTANCE;

    @JvmStatic
    public static final int nextInt(int n, int n2) {
        int n3;
        if (n2 - n <= 0) {
            n3 = n;
            {}
        } else {
            n3 = n + new Random().nextInt(n2 - n);
        }
        return n3;
    }

    public final double nextDouble(double d, double d2) {
        double d3;
        if (RandomUtils.RUBbfJIdkfAQjPNOgww(d, d2) == 0 || RandomUtils.RUBbfJIdkfAQjPNOgww(d2 - d, 0.0) <= 0) {
            d3 = d;
            {}
        } else {
            d3 = d + (d2 - d) * Math.random();
        }
        return d3;
    }

    public final float nextFloat(float f, float f2) {
        float f3;
        if (RandomUtils.imxqDfWZILQJtLlP(f, f2) == 0 || RandomUtils.imxqDfWZILQJtLlP(f2 - f, 0.0f) <= 0) {
            f3 = f;
            {}
        } else {
            f3 = (float)((double)f + (double)(f2 - f) * Math.random());
        }
        return f3;
    }

    @NotNull
    public final String randomNumber(int n) {
        return this.random(n, "123456789");
    }

    @JvmStatic
    @NotNull
    public static final String randomString(int n) {
        return INSTANCE.random(n, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz");
    }

    @NotNull
    public final String random(int n, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "chars");
        String string2 = string;
        int n2 = n;
        RandomUtils randomUtils = this;
        boolean bl = false;
        char[] cArray = string2.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray, "(this as java.lang.String).toCharArray()");
        char[] cArray2 = cArray;
        return randomUtils.random(n2, cArray2);
    }

    @NotNull
    public final String random(int n, @NotNull char[] cArray) {
        Intrinsics.checkParameterIsNotNull(cArray, "chars");
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = n;
        for (int i = 0; i < -1; ++i) {
            stringBuilder.append(cArray[new Random().nextInt(cArray.length)]);
            if ("  ".length() == "  ".length()) continue;
            return null;
        }
        String string = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "stringBuilder.toString()");
        return string;
    }

    static {
        RandomUtils randomUtils;
        INSTANCE = randomUtils = new RandomUtils();
    }

    private static int RUBbfJIdkfAQjPNOgww(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int imxqDfWZILQJtLlP(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

