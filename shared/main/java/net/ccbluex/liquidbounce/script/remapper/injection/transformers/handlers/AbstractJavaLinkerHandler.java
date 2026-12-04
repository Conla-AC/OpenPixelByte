/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.objectweb.asm.Type
 */
package net.ccbluex.liquidbounce.script.remapper.injection.transformers.handlers;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.script.remapper.Remapper;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J$\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/liquidbounce/script/remapper/injection/transformers/handlers/AbstractJavaLinkerHandler;", "", "()V", "addMember", "", "clazz", "Ljava/lang/Class;", "name", "accessibleObject", "Ljava/lang/reflect/AccessibleObject;", "setPropertyGetter", "LiquidBounce"})
public final class AbstractJavaLinkerHandler {
    public static final AbstractJavaLinkerHandler INSTANCE;

    @JvmStatic
    @NotNull
    public static final String addMember(@NotNull Class<?> clazz, @NotNull String string, @NotNull AccessibleObject accessibleObject) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(string, "name");
        Intrinsics.checkParameterIsNotNull(accessibleObject, "accessibleObject");
        if (!(accessibleObject instanceof Method)) {
            return string;
        }
        Class<?> clazz2 = clazz;
        while (Intrinsics.areEqual(clazz2.getName(), "java.lang.Object") ^ true) {
            String string2 = Type.getMethodDescriptor((Method)((Method)accessibleObject));
            Intrinsics.checkExpressionValueIsNotNull(string2, "Type.getMethodDescriptor(accessibleObject)");
            String string3 = Remapper.INSTANCE.remapMethod(clazz2, string, string2);
            if (Intrinsics.areEqual(string3, string) ^ true) {
                return string3;
            }
            if (clazz2.getSuperclass() == null) {
                if (4 > " ".length()) break;
                return null;
            }
            Intrinsics.checkExpressionValueIsNotNull(clazz2.getSuperclass(), "currentClass.superclass");
            if (null == null) continue;
            return null;
        }
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String addMember(@NotNull Class<?> clazz, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(string, "name");
        Class<?> clazz2 = clazz;
        while (Intrinsics.areEqual(clazz2.getName(), "java.lang.Object") ^ true) {
            String string2 = Remapper.INSTANCE.remapField(clazz2, string);
            if (Intrinsics.areEqual(string2, string) ^ true) {
                return string2;
            }
            if (clazz2.getSuperclass() == null) {
                if (null == null) break;
                return null;
            }
            Intrinsics.checkExpressionValueIsNotNull(clazz2.getSuperclass(), "currentClass.superclass");
            if (null == null) continue;
            return null;
        }
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String setPropertyGetter(@NotNull Class<?> clazz, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(string, "name");
        Class<?> clazz2 = clazz;
        while (Intrinsics.areEqual(clazz2.getName(), "java.lang.Object") ^ true) {
            String string2 = Remapper.INSTANCE.remapField(clazz2, string);
            if (Intrinsics.areEqual(string2, string) ^ true) {
                return string2;
            }
            if (clazz2.getSuperclass() == null) {
                if (4 != 0) break;
                return null;
            }
            Intrinsics.checkExpressionValueIsNotNull(clazz2.getSuperclass(), "currentClass.superclass");
            if (" ".length() >= 0) continue;
            return null;
        }
        return string;
    }

    static {
        AbstractJavaLinkerHandler abstractJavaLinkerHandler;
        INSTANCE = abstractJavaLinkerHandler = new AbstractJavaLinkerHandler();
    }
}

