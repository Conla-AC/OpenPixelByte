/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.injection.backend.NBTBaseImpl;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/NBTTagCompoundImpl;", "Lnet/ccbluex/liquidbounce/injection/backend/NBTBaseImpl;", "Lnet/minecraft/nbt/NBTTagCompound;", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagCompound;", "wrapped", "(Lnet/minecraft/nbt/NBTTagCompound;)V", "getShort", "", "name", "", "hasKey", "", "setInteger", "", "key", "value", "", "setString", "setTag", "tag", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTBase;", "LiquidBounce"})
public final class NBTTagCompoundImpl
extends NBTBaseImpl<NBTTagCompound>
implements INBTTagCompound {
    @Override
    public boolean hasKey(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        return ((NBTTagCompound)this.getWrapped()).func_74764_b(string);
    }

    @Override
    public short getShort(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        return ((NBTTagCompound)this.getWrapped()).func_74765_d(string);
    }

    @Override
    public void setString(@NotNull String string, @NotNull String string2) {
        Intrinsics.checkParameterIsNotNull(string, "key");
        Intrinsics.checkParameterIsNotNull(string2, "value");
        ((NBTTagCompound)this.getWrapped()).func_74778_a(string, string2);
    }

    @Override
    public void setTag(@NotNull String string, @NotNull INBTBase iNBTBase) {
        Intrinsics.checkParameterIsNotNull(string, "key");
        Intrinsics.checkParameterIsNotNull(iNBTBase, "tag");
        INBTBase iNBTBase2 = iNBTBase;
        String string2 = string;
        NBTTagCompound nBTTagCompound = (NBTTagCompound)this.getWrapped();
        boolean bl = false;
        net.minecraft.nbt.NBTBase t = ((NBTBaseImpl)iNBTBase2).getWrapped();
        nBTTagCompound.func_74782_a(string2, t);
    }

    @Override
    public void setInteger(@NotNull String string, int n) {
        Intrinsics.checkParameterIsNotNull(string, "key");
        ((NBTTagCompound)this.getWrapped()).func_74768_a(string, n);
    }

    public NBTTagCompoundImpl(@NotNull NBTTagCompound nBTTagCompound) {
        super(recoveryCheckedConstructor1(nBTTagCompound, nBTTagCompound));
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "wrapped");
        return result;
    }
}

