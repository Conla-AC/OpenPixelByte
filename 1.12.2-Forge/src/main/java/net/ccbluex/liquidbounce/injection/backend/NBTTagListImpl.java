/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.ccbluex.liquidbounce.injection.backend.NBTBaseImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagCompoundImpl;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/NBTTagListImpl;", "Lnet/ccbluex/liquidbounce/injection/backend/NBTBaseImpl;", "Lnet/minecraft/nbt/NBTTagList;", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagList;", "wrapped", "(Lnet/minecraft/nbt/NBTTagList;)V", "appendTag", "", "createNBTTagString", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTBase;", "getCompoundTagAt", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagCompound;", "index", "", "hasNoTags", "", "tagCount", "LiquidBounce"})
public final class NBTTagListImpl
extends NBTBaseImpl<NBTTagList>
implements INBTTagList {
    @Override
    public boolean hasNoTags() {
        return ((NBTTagList)this.getWrapped()).func_82582_d();
    }

    @Override
    public int tagCount() {
        return ((NBTTagList)this.getWrapped()).func_74745_c();
    }

    @Override
    @NotNull
    public INBTTagCompound getCompoundTagAt(int n) {
        NBTTagCompound nBTTagCompound = ((NBTTagList)this.getWrapped()).func_150305_b(n);
        Intrinsics.checkExpressionValueIsNotNull(nBTTagCompound, "wrapped.getCompoundTagAt(index)");
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        boolean bl = false;
        return new NBTTagCompoundImpl(nBTTagCompound2);
    }

    @Override
    public void appendTag(@NotNull INBTBase iNBTBase) {
        Intrinsics.checkParameterIsNotNull(iNBTBase, "createNBTTagString");
        INBTBase iNBTBase2 = iNBTBase;
        NBTTagList nBTTagList = (NBTTagList)this.getWrapped();
        boolean bl = false;
        net.minecraft.nbt.NBTBase t = ((NBTBaseImpl)iNBTBase2).getWrapped();
        nBTTagList.func_74742_a(t);
    }

    public NBTTagListImpl(@NotNull NBTTagList nBTTagList) {
        super(recoveryCheckedConstructor1(nBTTagList, nBTTagList));
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "wrapped");
        return result;
    }
}

