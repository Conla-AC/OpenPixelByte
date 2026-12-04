/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.api.util;

import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0005B;\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/liquidbounce/api/util/WrappedSet;", "O", "T", "Lnet/ccbluex/liquidbounce/api/util/WrappedCollection;", "", "", "wrapped", "unwrapper", "Lkotlin/Function1;", "wrapper", "(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "LiquidBounce"})
public final class WrappedSet<O, T>
extends WrappedCollection<O, T, Collection<? extends O>>
implements Set<T>,
KMappedMarker {
    public WrappedSet(@NotNull Set<? extends O> set, @NotNull Function1<? super T, ? extends O> function1, @NotNull Function1<? super O, ? extends T> function12) {
        super(recoveryCheckedConstructor1((Collection)set, set, function1, function12), function1, function12);
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0, Object checked1, Object checked2) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "wrapped");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked1, "unwrapper");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked2, "wrapper");
        return result;
    }
}

