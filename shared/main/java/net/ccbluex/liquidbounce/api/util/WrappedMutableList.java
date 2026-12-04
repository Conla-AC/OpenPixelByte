/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.api.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import net.ccbluex.liquidbounce.api.util.WrappedMutableCollection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0010+\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00010\u00042\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00052\b\u0012\u0004\u0012\u0002H\u00020\u0004:\u0001\"B5\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\u0002\u0010\nJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0015\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0002\u00a2\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u001bH\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0015\u0010\u001c\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0016\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u001d\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0001H\u0096\u0002\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016\u00a8\u0006#"}, d2={"Lnet/ccbluex/liquidbounce/api/util/WrappedMutableList;", "O", "T", "C", "", "Lnet/ccbluex/liquidbounce/api/util/WrappedMutableCollection;", "wrapped", "unwrapper", "Lkotlin/Function1;", "wrapper", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "add", "", "index", "", "element", "(ILjava/lang/Object;)V", "addAll", "", "elements", "", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "listIterator", "", "removeAt", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "WrappedMutableCollectionIterator", "LiquidBounce"})
public final class WrappedMutableList<O, T, C extends List<O>>
extends WrappedMutableCollection<O, T, C>
implements List<T>,
KMutableList {
    @Override
    public T get(int n) {
        return this.getWrapper().invoke(this.getWrapped().get(n));
    }

    @Override
    public int indexOf(Object object) {
        return this.getWrapped().indexOf(this.getUnwrapper().invoke((T)object));
    }

    @Override
    public int lastIndexOf(Object object) {
        return this.getWrapped().lastIndexOf(this.getUnwrapper().invoke((T)object));
    }

    @Override
    public void add(int n, T t) {
        this.getWrapped().add(n, this.getUnwrapper().invoke(t));
    }

    @Override
    public boolean addAll(int n, @NotNull Collection<? extends T> collection) {
        Intrinsics.checkParameterIsNotNull(collection, "elements");
        Iterable iterable = collection;
        Function1 function1 = this.getUnwrapper();
        int n2 = n;
        List list = (List)this.getWrapped();
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        boolean bl2 = false;
        for (Object t : iterable2) {
            collection2.add(function1.invoke(t));
            if ("  ".length() == "  ".length()) continue;
            return (0xA & (0xA ^ -" ".length())) != 0;
        }
        List list2 = (List)collection2;
        return list.addAll(n2, list2);
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator() {
        return new WrappedMutableCollectionIterator(this.getWrapped().listIterator(), this.getWrapper(), this.getUnwrapper());
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator(int n) {
        return new WrappedMutableCollectionIterator(this.getWrapped().listIterator(n), this.getWrapper(), this.getUnwrapper());
    }

    public T removeAt(int n) {
        return this.getWrapper().invoke(this.getWrapped().remove(n));
    }

    @Override
    public final T remove(int n) {
        return this.removeAt(n);
    }

    @Override
    public T set(int n, T t) {
        return this.getWrapper().invoke(this.getWrapped().set(n, this.getUnwrapper().invoke(t)));
    }

    @Override
    @NotNull
    public List<T> subList(int n, int n2) {
        return new WrappedMutableList(this.getWrapped().subList(n, n2), this.getUnwrapper(), this.getWrapper());
    }

    public WrappedMutableList(@NotNull C c, @NotNull Function1<? super T, ? extends O> function1, @NotNull Function1<? super O, ? extends T> function12) {
        super(recoveryCheckedConstructor1(c, c, function1, function12), function1, function12);
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00030\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00030\u0006\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0004H\u0016\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u000e\u0010\u0015\u001a\u00028\u0004H\u0096\u0002\u00a2\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\r\u0010\u0019\u001a\u00028\u0004H\u0016\u00a2\u0006\u0002\u0010\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0004H\u0016\u00a2\u0006\u0002\u0010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00030\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u001d"}, d2={"Lnet/ccbluex/liquidbounce/api/util/WrappedMutableList$WrappedMutableCollectionIterator;", "O", "T", "", "wrapped", "wrapper", "Lkotlin/Function1;", "unwrapper", "(Ljava/util/ListIterator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getUnwrapper", "()Lkotlin/jvm/functions/Function1;", "getWrapped", "()Ljava/util/ListIterator;", "getWrapper", "add", "", "element", "(Ljava/lang/Object;)V", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "", "previous", "previousIndex", "remove", "set", "LiquidBounce"})
    public static final class WrappedMutableCollectionIterator<O, T>
    implements ListIterator<T>,
    KMutableListIterator {
        @NotNull
        final private ListIterator<O> wrapped;
        @NotNull
        final private Function1<O, T> wrapper;
        @NotNull
        final private Function1<T, O> unwrapper;

        @Override
        public boolean hasNext() {
            return this.wrapped.hasNext();
        }

        @Override
        public boolean hasPrevious() {
            return this.wrapped.hasPrevious();
        }

        @Override
        public T next() {
            return this.wrapper.invoke(this.wrapped.next());
        }

        @Override
        public int nextIndex() {
            return this.wrapped.nextIndex();
        }

        @Override
        public T previous() {
            return this.wrapper.invoke(this.wrapped.previous());
        }

        @Override
        public int previousIndex() {
            return this.wrapped.previousIndex();
        }

        @Override
        public void add(T t) {
            this.wrapped.add(this.unwrapper.invoke(t));
        }

        @Override
        public void remove() {
            this.wrapped.remove();
        }

        @Override
        public void set(T t) {
            this.wrapped.set(this.unwrapper.invoke(t));
        }

        @NotNull
        public final ListIterator<O> getWrapped() {
            return this.wrapped;
        }

        @NotNull
        public final Function1<O, T> getWrapper() {
            return this.wrapper;
        }

        @NotNull
        public final Function1<T, O> getUnwrapper() {
            return this.unwrapper;
        }

        public WrappedMutableCollectionIterator(@NotNull ListIterator<O> listIterator, @NotNull Function1<? super O, ? extends T> function1, @NotNull Function1<? super T, ? extends O> function12) {
            Intrinsics.checkParameterIsNotNull(listIterator, "wrapped");
            Intrinsics.checkParameterIsNotNull(function1, "wrapper");
            Intrinsics.checkParameterIsNotNull(function12, "unwrapper");
            this.wrapped = listIterator;
            this.wrapper = (Function1<O, T>)(Function1)function1;
            this.unwrapper = (Function1<T, O>)(Function1)function12;
        }
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0, Object checked1, Object checked2) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "wrapped");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked1, "unwrapper");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked2, "wrapper");
        return result;
    }
}

