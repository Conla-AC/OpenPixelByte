/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.scoreboard.Scoreboard
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.border.WorldBorder
 *  net.minecraft.world.chunk.Chunk
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import com.google.common.base.Predicate;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.minecraft.world.border.IWorldBorder;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.injection.backend.AxisAlignedBBImpl;
import net.ccbluex.liquidbounce.injection.backend.ChunkImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.IBlockStateImpl;
import net.ccbluex.liquidbounce.injection.backend.MovingObjectPositionImpl;
import net.ccbluex.liquidbounce.injection.backend.ScoreboardImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldBorderImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldImpl;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0016H\u0016J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0006\u0010'\u001a\u00020\u0016H\u0016J6\u0010)\u001a\b\u0012\u0004\u0012\u00020&0$2\b\u0010*\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020\u00162\u0014\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\u00070-H\u0016J \u0010.\u001a\b\u0012\u0004\u0012\u00020&0$2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0016H\u0016J\u0012\u0010/\u001a\u0004\u0018\u00010&2\u0006\u00100\u001a\u00020!H\u0016J\u001a\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0016J\"\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0007H\u0016J2\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u00a8\u00069"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/WorldImpl;", "T", "Lnet/minecraft/world/World;", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorld;", "wrapped", "(Lnet/minecraft/world/World;)V", "isRemote", "", "()Z", "scoreboard", "Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/IScoreboard;", "getScoreboard", "()Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/IScoreboard;", "worldBorder", "Lnet/ccbluex/liquidbounce/api/minecraft/world/border/IWorldBorder;", "getWorldBorder", "()Lnet/ccbluex/liquidbounce/api/minecraft/world/border/IWorldBorder;", "getWrapped", "()Lnet/minecraft/world/World;", "Lnet/minecraft/world/World;", "checkBlockCollision", "aabb", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;", "equals", "other", "", "getBlockState", "Lnet/ccbluex/liquidbounce/api/minecraft/block/state/IIBlockState;", "blockPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "getChunkFromChunkCoords", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IChunk;", "x", "", "z", "getCollidingBoundingBoxes", "", "entity", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "bb", "getCollisionBoxes", "getEntitiesInAABBexcluding", "entityIn", "boundingBox", "predicate", "Lkotlin/Function1;", "getEntitiesWithinAABBExcludingEntity", "getEntityByID", "id", "rayTraceBlocks", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IMovingObjectPosition;", "start", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3;", "end", "stopOnLiquid", "ignoreBlockWithoutBoundingBox", "returnLastUncollidableBlock", "LiquidBounce"})
public class WorldImpl<T extends World>
implements IWorld {
    @NotNull
    final private T wrapped;

    @Override
    public boolean isRemote() {
        return ((World)this.wrapped).field_72995_K;
    }

    @Override
    @NotNull
    public IScoreboard getScoreboard() {
        Scoreboard scoreboard = this.wrapped.func_96441_U();
        Intrinsics.checkExpressionValueIsNotNull(scoreboard, "wrapped.scoreboard");
        Scoreboard scoreboard2 = scoreboard;
        boolean bl = false;
        return new ScoreboardImpl(scoreboard2);
    }

    @Override
    @NotNull
    public IWorldBorder getWorldBorder() {
        WorldBorder worldBorder = this.wrapped.func_175723_af();
        Intrinsics.checkExpressionValueIsNotNull(worldBorder, "wrapped.worldBorder");
        WorldBorder worldBorder2 = worldBorder;
        boolean bl = false;
        return new WorldBorderImpl(worldBorder2);
    }

    @Override
    @Nullable
    public IEntity getEntityByID(int n) {
        IEntity iEntity;
        Entity entity = this.wrapped.func_73045_a(n);
        if (entity != null) {
            Entity entity2 = entity;
            boolean bl = false;
            iEntity = new EntityImpl<Entity>(entity2);
            {}
        } else {
            iEntity = null;
        }
        return iEntity;
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTraceBlocks(@NotNull WVec3 wVec3, @NotNull WVec3 wVec32) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(wVec3, "start");
        Intrinsics.checkParameterIsNotNull(wVec32, "end");
        WVec3 wVec33 = wVec3;
        T t = this.wrapped;
        boolean bl = false;
        Vec3d vec3d = new Vec3d(wVec33.getXCoord(), wVec33.getYCoord(), wVec33.getZCoord());
        wVec33 = wVec32;
        bl = false;
        Vec3d vec3d2 = new Vec3d(wVec33.getXCoord(), wVec33.getYCoord(), wVec33.getZCoord());
        RayTraceResult rayTraceResult = t.func_72933_a(vec3d, vec3d2);
        if (rayTraceResult != null) {
            RayTraceResult result = rayTraceResult;
            bl = false;
            iMovingObjectPosition = new MovingObjectPositionImpl(result);
            {}
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTraceBlocks(@NotNull WVec3 wVec3, @NotNull WVec3 wVec32, boolean bl) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(wVec3, "start");
        Intrinsics.checkParameterIsNotNull(wVec32, "end");
        WVec3 wVec33 = wVec3;
        T t = this.wrapped;
        boolean bl2 = false;
        Vec3d vec3d = new Vec3d(wVec33.getXCoord(), wVec33.getYCoord(), wVec33.getZCoord());
        wVec33 = wVec32;
        bl2 = false;
        Vec3d vec3d2 = new Vec3d(wVec33.getXCoord(), wVec33.getYCoord(), wVec33.getZCoord());
        RayTraceResult rayTraceResult = t.func_72901_a(vec3d, vec3d2, bl);
        if (rayTraceResult != null) {
            RayTraceResult result = rayTraceResult;
            bl2 = false;
            iMovingObjectPosition = new MovingObjectPositionImpl(result);
            {}
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @Nullable
    public IMovingObjectPosition rayTraceBlocks(@NotNull WVec3 wVec3, @NotNull WVec3 wVec32, boolean bl, boolean bl2, boolean bl3) {
        IMovingObjectPosition iMovingObjectPosition;
        Intrinsics.checkParameterIsNotNull(wVec3, "start");
        Intrinsics.checkParameterIsNotNull(wVec32, "end");
        WVec3 wVec33 = wVec3;
        T t = this.wrapped;
        boolean bl4 = false;
        Vec3d vec3d = new Vec3d(wVec33.getXCoord(), wVec33.getYCoord(), wVec33.getZCoord());
        wVec33 = wVec32;
        bl4 = false;
        Vec3d vec3d2 = new Vec3d(wVec33.getXCoord(), wVec33.getYCoord(), wVec33.getZCoord());
        RayTraceResult rayTraceResult = t.func_147447_a(vec3d, vec3d2, bl, bl2, bl3);
        if (rayTraceResult != null) {
            RayTraceResult result = rayTraceResult;
            bl4 = false;
            iMovingObjectPosition = new MovingObjectPositionImpl(result);
            {}
        } else {
            iMovingObjectPosition = null;
        }
        return iMovingObjectPosition;
    }

    @Override
    @NotNull
    public Collection<IEntity> getEntitiesInAABBexcluding(@Nullable IEntity iEntity, @NotNull IAxisAlignedBB iAxisAlignedBB, @NotNull Function1<? super IEntity, Boolean> function1) {
        Entity entity;
        Entity entity2;
        boolean bl;
        T t;
        Object object;
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "boundingBox");
        Intrinsics.checkParameterIsNotNull(function1, "predicate");
        T t2 = this.wrapped;
        IEntity iEntity2 = iEntity;
        if (iEntity2 != null) {
            object = iEntity2;
            t = t2;
            bl = false;
            Object object2 = object;
            if (object2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityImpl<*>");
            }
            entity2 = (Entity)((EntityImpl)object2).getWrapped();
            t2 = t;
            entity = entity2;
            {}
        } else {
            entity = null;
        }
        object = iAxisAlignedBB;
        entity2 = entity;
        t = t2;
        bl = false;
        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl)object).getWrapped();
        Function1 function12 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getEntitiesInAABBexcluding$3.INSTANCE;
        Function1 function13 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getEntitiesInAABBexcluding$2.INSTANCE;
        Collection collection = t.func_175674_a(entity2, axisAlignedBB, (Predicate)new net.ccbluex.liquidbounce.injection.backend.WorldImpl$getEntitiesInAABBexcluding$1(function1));
        return new WrappedCollection(collection, function13, function12);
    }

    @Override
    @NotNull
    public IIBlockState getBlockState(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        WBlockPos wBlockPos2 = wBlockPos;
        T t = this.wrapped;
        boolean bl = false;
        BlockPos blockPos = new BlockPos(wBlockPos2.getX(), wBlockPos2.getY(), wBlockPos2.getZ());
        IBlockState iBlockState = t.func_180495_p(blockPos);
        Intrinsics.checkExpressionValueIsNotNull(iBlockState, "wrapped.getBlockState(blockPos.unwrap())");
        IBlockState result = iBlockState;
        bl = false;
        return new IBlockStateImpl(result);
    }

    @Override
    @NotNull
    public Collection<IEntity> getEntitiesWithinAABBExcludingEntity(@Nullable IEntity iEntity, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Entity entity;
        Entity entity2;
        boolean bl;
        T t;
        Object object;
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "bb");
        T t2 = this.wrapped;
        IEntity iEntity2 = iEntity;
        if (iEntity2 != null) {
            object = iEntity2;
            t = t2;
            bl = false;
            Object object2 = object;
            if (object2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityImpl<*>");
            }
            entity2 = (Entity)((EntityImpl)object2).getWrapped();
            t2 = t;
            entity = entity2;
            {}
        } else {
            entity = null;
        }
        object = iAxisAlignedBB;
        entity2 = entity;
        t = t2;
        bl = false;
        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl)object).getWrapped();
        Function1 function1 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getEntitiesWithinAABBExcludingEntity$2.INSTANCE;
        Function1 function12 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getEntitiesWithinAABBExcludingEntity$1.INSTANCE;
        Collection collection = t.func_72839_b(entity2, axisAlignedBB);
        return new WrappedCollection(collection, function12, function1);
    }

    @Override
    @NotNull
    public Collection<IAxisAlignedBB> getCollidingBoundingBoxes(@NotNull IEntity iEntity, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iEntity, "entity");
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "bb");
        Object object = iEntity;
        T t = this.wrapped;
        boolean bl = false;
        Object t2 = ((EntityImpl)object).getWrapped();
        object = iAxisAlignedBB;
        bl = false;
        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl)object).getWrapped();
        Function1 function1 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getCollidingBoundingBoxes$2.INSTANCE;
        Function1 function12 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getCollidingBoundingBoxes$1.INSTANCE;
        Collection collection = t.func_184144_a(((net.minecraft.entity.Entity)t2), axisAlignedBB);
        return new WrappedCollection(collection, function12, function1);
    }

    @Override
    public boolean checkBlockCollision(@NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "aabb");
        IAxisAlignedBB iAxisAlignedBB2 = iAxisAlignedBB;
        T t = this.wrapped;
        boolean bl = false;
        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl)iAxisAlignedBB2).getWrapped();
        return t.func_72829_c(axisAlignedBB);
    }

    @Override
    @NotNull
    public Collection<IAxisAlignedBB> getCollisionBoxes(@NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "bb");
        IAxisAlignedBB iAxisAlignedBB2 = iAxisAlignedBB;
        Entity entity = null;
        T t = this.wrapped;
        boolean bl = false;
        AxisAlignedBB axisAlignedBB = ((AxisAlignedBBImpl)iAxisAlignedBB2).getWrapped();
        Function1 function1 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getCollisionBoxes$2.INSTANCE;
        Function1 function12 = net.ccbluex.liquidbounce.injection.backend.WorldImpl$getCollisionBoxes$1.INSTANCE;
        Collection collection = t.func_184144_a(entity, axisAlignedBB);
        return new WrappedCollection(collection, function12, function1);
    }

    @Override
    @NotNull
    public IChunk getChunkFromChunkCoords(int n, int n2) {
        Chunk chunk = this.wrapped.func_72964_e(n, n2);
        Intrinsics.checkExpressionValueIsNotNull(chunk, "wrapped.getChunkFromChunkCoords(x, z)");
        Chunk chunk2 = chunk;
        boolean bl = false;
        return new ChunkImpl(chunk2);
    }

    public boolean equals(@Nullable Object object) {
        boolean bl;
        if (object instanceof WorldImpl && Intrinsics.areEqual(((WorldImpl)object).wrapped, this.wrapped)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final T getWrapped() {
        return this.wrapped;
    }

    public WorldImpl(@NotNull T t) {
        Intrinsics.checkParameterIsNotNull(t, "wrapped");
        this.wrapped = t;
    }
}

