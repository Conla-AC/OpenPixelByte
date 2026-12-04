/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\fJ\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u000b\u0010 \u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u0000H\u0014\u00a2\u0006\u0002\u0010$J\u001d\u0010%\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u0000H\u0014\u00a2\u0006\u0002\u0010$J\u0013\u0010&\u001a\u00020\u001b2\u0006\u0010#\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0018J\n\u0010'\u001a\u0004\u0018\u00010\u001fH&R\u0011\u0010\u0007\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u00028\u0000X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006("}, d2={"Lnet/ccbluex/liquidbounce/value/Value;", "T", "", "name", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "displayable", "", "getDisplayable", "()Z", "displayableFunc", "Lkotlin/Function0;", "displayableFunction", "getDisplayableFunction", "()Lkotlin/jvm/functions/Function0;", "isSupported", "setSupported", "(Z)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "changeValue", "", "func", "fromJson", "element", "Lcom/google/gson/JsonElement;", "get", "onChange", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onChanged", "set", "toJson", "LiquidBounce"})
public abstract class Value<T> {
    public boolean isSupported;
    public Function0<Boolean> displayableFunc;
    @NotNull
    public final String name;
    public T value;

    public final boolean isSupported() {
        return this.isSupported;
    }

    public final void setSupported(boolean bl) {
        this.isSupported = bl;
    }

    @NotNull
    public final Value<T> displayable(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "func");
        this.displayableFunc = function0;
        return this;
    }

    public final boolean getDisplayable() {
        return this.displayableFunc.invoke();
    }

    @NotNull
    public final Function0<Boolean> getDisplayableFunction() {
        return this.displayableFunc;
    }

    public final void set(T t) {
        if (Intrinsics.areEqual(t, this.value)) {
            return;
        }
        T t2 = this.get();
        try {
            this.onChange(t2, t);
            this.changeValue(t);
            this.onChanged(t2, t);
            LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().valuesConfig);
            {}
        }
        catch (Exception exception) {
            ClientUtils.getLogger().error("[ValueSystem (" + this.name + ")]: " + exception.getClass().getName() + " (" + exception.getMessage() + ") [" + t2 + " >> " + t + ']');
        }
    }

    public final T get() {
        return this.value;
    }

    public void changeValue(T t) {
        this.value = t;
    }

    @Nullable
    public abstract JsonElement toJson();

    public abstract void fromJson(@NotNull JsonElement var1);

    public void onChange(T t, T t2) {
    }

    public void onChanged(T t, T t2) {
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final T getValue() {
        return this.value;
    }

    public final void setValue(T t) {
        this.value = t;
    }

    public Value(@NotNull String string, T t) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        this.name = string;
        this.value = t;
        this.isSupported = true;
        this.displayableFunc = net.ccbluex.liquidbounce.value.Value$_init_$Recovered1.INSTANCE;
    }
}

