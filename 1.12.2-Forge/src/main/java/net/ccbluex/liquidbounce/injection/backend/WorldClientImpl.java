/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldClientImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldImpl;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0005J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J$\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u0014H\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\n\u00a8\u0006#"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/WorldClientImpl;", "Lnet/ccbluex/liquidbounce/injection/backend/WorldImpl;", "Lnet/minecraft/client/multiplayer/WorldClient;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/multiplayer/IWorldClient;", "wrapped", "(Lnet/minecraft/client/multiplayer/WorldClient;)V", "loadedEntityList", "", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "getLoadedEntityList", "()Ljava/util/Collection;", "loadedTileEntityList", "Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;", "getLoadedTileEntityList", "playerEntities", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;", "getPlayerEntities", "addEntityToWorld", "", "entityId", "", "fakePlayer", "removeEntity", "entity", "removeEntityFromWorld", "sendBlockBreakProgress", "blockPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "damage", "sendQuittingDisconnectingPacket", "setBlockState", "", "blockstate", "Lnet/minecraft/block/state/IBlockState;", "size", "LiquidBounce"})
public final class WorldClientImpl
extends WorldImpl<WorldClient>
implements IWorldClient {
    @Override
    @NotNull
    public Collection<IEntityPlayer> getPlayerEntities() {
        return new WrappedCollection(((WorldClient)this.getWrapped()).field_73010_i, net.ccbluex.liquidbounce.injection.backend.WorldClientImpl$playerEntities$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.WorldClientImpl$playerEntities$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<IEntity> getLoadedEntityList() {
        return new WrappedCollection(((WorldClient)this.getWrapped()).field_72996_f, net.ccbluex.liquidbounce.injection.backend.WorldClientImpl$loadedEntityList$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.WorldClientImpl$loadedEntityList$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<ITileEntity> getLoadedTileEntityList() {
        return new WrappedCollection(((WorldClient)this.getWrapped()).field_147482_g, net.ccbluex.liquidbounce.injection.backend.WorldClientImpl$loadedTileEntityList$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.WorldClientImpl$loadedTileEntityList$2.INSTANCE);
    }

    @Override
    public void sendQuittingDisconnectingPacket() {
        ((WorldClient)this.getWrapped()).func_72882_A();
    }

    @Override
    public void sendBlockBreakProgress(int n, @NotNull WBlockPos wBlockPos, int n2) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        WBlockPos wBlockPos2 = wBlockPos;
        int n3 = n;
        WorldClient worldClient = (WorldClient)this.getWrapped();
        boolean bl = false;
        BlockPos blockPos = new BlockPos(wBlockPos2.getX(), wBlockPos2.getY(), wBlockPos2.getZ());
        worldClient.func_175715_c(n3, blockPos, n2);
    }

    @Override
    public void addEntityToWorld(int n, @NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "fakePlayer");
        IEntity iEntity2 = iEntity;
        int n2 = n;
        WorldClient worldClient = (WorldClient)this.getWrapped();
        boolean bl = false;
        net.minecraft.entity.Entity t = ((EntityImpl)iEntity2).getWrapped();
        worldClient.func_73027_a(n2, t);
    }

    @Override
    public void removeEntityFromWorld(int n) {
        ((WorldClient)this.getWrapped()).func_73028_b(n);
    }

    @Override
    public void removeEntity(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "entity");
        IEntity iEntity2 = iEntity;
        WorldClient worldClient = (WorldClient)this.getWrapped();
        boolean bl = false;
        net.minecraft.entity.Entity t = ((EntityImpl)iEntity2).getWrapped();
        worldClient.func_72900_e(t);
    }

    @Override
    public boolean setBlockState(@Nullable WBlockPos wBlockPos, @Nullable IBlockState iBlockState, int n) {
        WorldClient worldClient = (WorldClient)this.getWrapped();
        WBlockPos wBlockPos2 = wBlockPos;
        if (wBlockPos2 == null) {
            Intrinsics.throwNpe();
        }
        return worldClient.func_180501_a(new BlockPos(wBlockPos2.getX(), wBlockPos.getY(), wBlockPos.getZ()), iBlockState, n);
    }

    public WorldClientImpl(@NotNull WorldClient worldClient) {
        super(recoveryCheckedConstructor1(worldClient, worldClient));
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "wrapped");
        return result;
    }
}

