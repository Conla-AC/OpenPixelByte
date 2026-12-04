/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.injection.backend.AxisAlignedBBImpl;
import net.ccbluex.liquidbounce.injection.backend.Backend;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerSPImpl;
import net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl;
import net.ccbluex.liquidbounce.injection.backend.MaterialImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldClientImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldImpl;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0013\u0010\u001c\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\"\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0001H\u0016J \u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020$H\u0016J\u0012\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J \u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u0002012\u0006\u0010*\u001a\u00020\"2\u0006\u00102\u001a\u00020$H\u0016J \u00103\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016J\u0010\u00104\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0010\u00105\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0006H\u0016J\u0018\u00106\u001a\u0002072\u0006\u0010!\u001a\u00020\"2\u0006\u00102\u001a\u00020$H\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u00068"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/BlockImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "wrapped", "Lnet/minecraft/block/Block;", "(Lnet/minecraft/block/Block;)V", "defaultState", "Lnet/ccbluex/liquidbounce/api/minecraft/block/state/IIBlockState;", "getDefaultState", "()Lnet/ccbluex/liquidbounce/api/minecraft/block/state/IIBlockState;", "localizedName", "", "getLocalizedName", "()Ljava/lang/String;", "registryName", "getRegistryName", "value", "", "slipperiness", "getSlipperiness", "()F", "setSlipperiness", "(F)V", "getWrapped", "()Lnet/minecraft/block/Block;", "canCollideCheck", "", "state", "hitIfLiquid", "equals", "other", "", "getCollisionBoundingBox", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;", "world", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorld;", "pos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "getIdFromBlock", "", "block", "getMapColor", "blockState", "theWorld", "Lnet/ccbluex/liquidbounce/api/minecraft/client/multiplayer/IWorldClient;", "bp", "getMaterial", "Lnet/ccbluex/liquidbounce/api/minecraft/block/material/IMaterial;", "getPlayerRelativeBlockHardness", "thePlayer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityPlayerSP;", "blockPos", "getSelectedBoundingBox", "isFullCube", "isTranslucent", "setBlockBoundsBasedOnState", "", "LiquidBounce"})
public final class BlockImpl
implements IBlock {
    @NotNull
    final private Block wrapped;

    @Override
    @NotNull
    public String getRegistryName() {
        String string = this.wrapped.func_149739_a();
        Intrinsics.checkExpressionValueIsNotNull(string, "wrapped.unlocalizedName");
        return string;
    }

    @Override
    public float getSlipperiness() {
        return this.wrapped.field_149765_K;
    }

    @Override
    public void setSlipperiness(float f) {
        this.wrapped.field_149765_K = f;
    }

    @Override
    @Nullable
    public IIBlockState getDefaultState() {
        IBlockState iBlockState = this.wrapped.func_176223_P();
        Intrinsics.checkExpressionValueIsNotNull(iBlockState, "wrapped.defaultState");
        return new IBlockStateImpl(iBlockState);
    }

    @Override
    @NotNull
    public String getLocalizedName() {
        String string = this.wrapped.func_149732_F();
        Intrinsics.checkExpressionValueIsNotNull(string, "wrapped.localizedName");
        return string;
    }

    @Override
    @NotNull
    public IAxisAlignedBB getSelectedBoundingBox(@NotNull IWorld iWorld, @NotNull IIBlockState iIBlockState, @NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(iWorld, "world");
        Intrinsics.checkParameterIsNotNull(iIBlockState, "blockState");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        Object object = iIBlockState;
        Block block = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)object).getWrapped();
        object = iWorld;
        bl = false;
        Object object2 = ((WorldImpl)object).getWrapped();
        object = wBlockPos;
        IBlockAccess blockAccess = (IBlockAccess)object2;
        bl = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        object = wBlockPos;
        AxisAlignedBB blockBounds = block.func_185496_a(iBlockState, blockAccess, blockPos);
        bl = false;
        BlockPos offsetPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        AxisAlignedBB axisAlignedBB = blockBounds.func_186670_a(offsetPos);
        Intrinsics.checkExpressionValueIsNotNull(axisAlignedBB, "wrapped.getBoundingBox(b\u2026offset(blockPos.unwrap())");
        AxisAlignedBB axisAlignedBB2 = axisAlignedBB;
        return new AxisAlignedBBImpl(axisAlignedBB2);
    }

    @Override
    @Nullable
    public IAxisAlignedBB getCollisionBoundingBox(@NotNull IWorld iWorld, @NotNull WBlockPos wBlockPos, @NotNull IIBlockState iIBlockState) {
        IAxisAlignedBB iAxisAlignedBB;
        Intrinsics.checkParameterIsNotNull(iWorld, "world");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "pos");
        Intrinsics.checkParameterIsNotNull(iIBlockState, "state");
        Object object = iIBlockState;
        Block block = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)object).getWrapped();
        object = iWorld;
        bl = false;
        Object object2 = ((WorldImpl)object).getWrapped();
        object = wBlockPos;
        IBlockAccess blockAccess = (IBlockAccess)object2;
        bl = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        AxisAlignedBB axisAlignedBB = block.func_180646_a(iBlockState, blockAccess, blockPos);
        if (axisAlignedBB != null) {
            object = axisAlignedBB;
            bl = false;
            iAxisAlignedBB = new AxisAlignedBBImpl((AxisAlignedBB)object);
            {}
        } else {
            iAxisAlignedBB = null;
        }
        return iAxisAlignedBB;
    }

    @Override
    public boolean canCollideCheck(@Nullable IIBlockState iIBlockState, boolean bl) {
        IBlockState iBlockState;
        Block block = this.wrapped;
        IIBlockState iIBlockState2 = iIBlockState;
        if (iIBlockState2 != null) {
            IIBlockState iIBlockState3 = iIBlockState2;
            Block block2 = block;
            boolean bl2 = false;
            IIBlockState iIBlockState4 = iIBlockState3;
            if (iIBlockState4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl");
            }
            IBlockState iBlockState2 = ((IBlockStateImpl)iIBlockState4).getWrapped();
            block = block2;
            iBlockState = iBlockState2;
            {}
        } else {
            iBlockState = null;
        }
        return block.func_176209_a(iBlockState, bl);
    }

    @NotNull
    public Void setBlockBoundsBasedOnStateBody(@NotNull IWorld iWorld, @NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(iWorld, "world");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        Backend backend = Backend.INSTANCE;
        boolean bl = false;
        throw new NotImplementedError("1.12.2 doesn't support this feature'");
    }

    @Override
    public void setBlockBoundsBasedOnState(IWorld iWorld, WBlockPos wBlockPos) {
        this.setBlockBoundsBasedOnStateBody(iWorld, wBlockPos);
    }

    @Override
    public float getPlayerRelativeBlockHardness(@NotNull IEntityPlayerSP iEntityPlayerSP, @NotNull IWorld iWorld, @NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayerSP, "thePlayer");
        Intrinsics.checkParameterIsNotNull(iWorld, "theWorld");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        Object object = iWorld.getBlockState(wBlockPos);
        Block block = this.wrapped;
        boolean bl = false;
        IIBlockState iIBlockState = (IIBlockState)object;
        if (iIBlockState == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl");
        }
        IBlockState iBlockState = ((IBlockStateImpl)iIBlockState).getWrapped();
        object = iEntityPlayerSP;
        bl = false;
        EntityPlayerSP entityPlayerSP = (EntityPlayerSP)((EntityPlayerSPImpl)object).getWrapped();
        object = iWorld;
        entityPlayerSP = (entityPlayerSP);
        bl = false;
        World t = ((WorldImpl)object).getWrapped();
        object = wBlockPos;
        bl = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        return block.func_180647_a(iBlockState, (EntityPlayer)entityPlayerSP, t, blockPos);
    }

    @Override
    public int getIdFromBlock(@NotNull IBlock iBlock) {
        Intrinsics.checkParameterIsNotNull(iBlock, "block");
        IBlock iBlock2 = iBlock;
        boolean bl = false;
        return Block.func_149682_b((Block)((BlockImpl)iBlock2).getWrapped());
    }

    @Override
    public boolean isTranslucent(@NotNull IIBlockState iIBlockState) {
        Intrinsics.checkParameterIsNotNull(iIBlockState, "blockState");
        IIBlockState iIBlockState2 = iIBlockState;
        Block block = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)iIBlockState2).getWrapped();
        return block.func_149751_l(iBlockState);
    }

    @Override
    public int getMapColor(@NotNull IIBlockState iIBlockState, @NotNull IWorldClient iWorldClient, @NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(iIBlockState, "blockState");
        Intrinsics.checkParameterIsNotNull(iWorldClient, "theWorld");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "bp");
        Object object = iIBlockState;
        Block block = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)object).getWrapped();
        object = iWorldClient;
        bl = false;
        WorldClient worldClient = (WorldClient)((WorldClientImpl)object).getWrapped();
        object = wBlockPos;
        worldClient = (worldClient);
        bl = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        return block.func_180659_g((IBlockState)iBlockState, (IBlockAccess)worldClient, (BlockPos)blockPos).field_76291_p;
    }

    @Override
    @Nullable
    public IMaterial getMaterial(@NotNull IIBlockState iIBlockState) {
        Intrinsics.checkParameterIsNotNull(iIBlockState, "state");
        IIBlockState iIBlockState2 = iIBlockState;
        Block block = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)iIBlockState2).getWrapped();
        Material material = block.func_149688_o(iBlockState);
        Intrinsics.checkExpressionValueIsNotNull(material, "wrapped.getMaterial(state.unwrap())");
        Material wrappedMaterial = material;
        bl = false;
        return new MaterialImpl(wrappedMaterial);
    }

    @Override
    public boolean isFullCube(@NotNull IIBlockState iIBlockState) {
        Intrinsics.checkParameterIsNotNull(iIBlockState, "state");
        IIBlockState iIBlockState2 = iIBlockState;
        Block block = this.wrapped;
        boolean bl = false;
        IBlockState iBlockState = ((IBlockStateImpl)iIBlockState2).getWrapped();
        return block.func_149686_d(iBlockState);
    }

    public boolean equals(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && Intrinsics.areEqual(((BlockImpl)object).wrapped, this.wrapped)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final Block getWrapped() {
        return this.wrapped;
    }

    public BlockImpl(@NotNull Block block) {
        Intrinsics.checkParameterIsNotNull(block, "wrapped");
        this.wrapped = block;
    }
    static {}
}
