/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RaycastUtils;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/utils/RaycastUtils;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "raycastEntity", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "range", "", "yaw", "", "pitch", "entityFilter", "Lnet/ccbluex/liquidbounce/utils/RaycastUtils$EntityFilter;", "EntityFilter", "LiquidBounce"})
public final class RaycastUtils
extends MinecraftInstance {
    public static final RaycastUtils INSTANCE;

    @JvmStatic
    @Nullable
    public static final IEntity raycastEntity(double d, @NotNull EntityFilter entityFilter) {
        Intrinsics.checkParameterIsNotNull(entityFilter, "entityFilter");
        return INSTANCE.raycastEntity(d, RotationUtils.serverRotation.getYaw(), RotationUtils.serverRotation.getPitch(), entityFilter);
    }

    public final IEntity raycastEntity(double d, float f, float f2, EntityFilter entityFilter) {
        IEntity iEntity = MinecraftInstance.mc.getRenderViewEntity();
        if (iEntity != null && MinecraftInstance.mc.getTheWorld() != null) {
            double d2 = d;
            WVec3 wVec3 = iEntity.getPositionEyes(1.0f);
            float f3 = -f * ((float)Math.PI / 180) - (float)Math.PI;
            boolean bl = false;
            float f4 = (float)Math.cos(f3);
            float f5 = -f * ((float)Math.PI / 180) - (float)Math.PI;
            boolean bl2 = false;
            f3 = (float)Math.sin(f5);
            double d3 = (double)(-f2) * 0.01745329238474369;
            boolean bl3 = false;
            f5 = (float)(-Math.cos(d3));
            double d4 = (double)(-f2) * 0.01745329238474369;
            boolean bl4 = false;
            float f6 = (float)Math.sin(d4);
            WVec3 wVec32 = new WVec3(f3 * f5, f6, f4 * f5);
            Object object = wVec3;
            double d5 = wVec32.getXCoord() * d2;
            double d6 = wVec32.getYCoord() * d2;
            double d7 = wVec32.getZCoord() * d2;
            boolean bl5 = false;
            WVec3 wVec33 = new WVec3(((WVec3)object).getXCoord() + d5, ((WVec3)object).getYCoord() + d6, ((WVec3)object).getZCoord() + d7);
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            object = iWorldClient.getEntitiesInAABBexcluding(iEntity, iEntity.getEntityBoundingBox().addCoord(wVec32.getXCoord() * d2, wVec32.getYCoord() * d2, wVec32.getZCoord() * d2).expand(1.0, 1.0, 1.0), net.ccbluex.liquidbounce.utils.RaycastUtils$raycastEntity$Recovered1.INSTANCE);
            IEntity iEntity2 = null;
            Iterator iterator2 = ((java.util.Collection)object).iterator();
            while (iterator2.hasNext()) {
                IEntity iEntity3 = (IEntity)iterator2.next();
                if (!entityFilter.canRaycast(iEntity3)) {
                    {}
                } else {
                    double d8;
                    double d9 = iEntity3.getCollisionBorderSize();
                    IAxisAlignedBB iAxisAlignedBB = iEntity3.getEntityBoundingBox().expand(d9, d9, d9);
                    IMovingObjectPosition iMovingObjectPosition = iAxisAlignedBB.calculateIntercept(wVec3, wVec33);
                    if (iAxisAlignedBB.isVecInside(wVec3)) {
                        if (RaycastUtils.SixLOpnbNoHHKf(d2, 0.0) >= 0) {
                            iEntity2 = iEntity3;
                            d2 = 0.0;
                            {}
                        }
                    } else if (iMovingObjectPosition != null && (RaycastUtils.seqXrvJekBtzLIr(d8 = wVec3.distanceTo(iMovingObjectPosition.getHitVec()), d2) < 0 || RaycastUtils.seqXrvJekBtzLIr(d2, 0.0) == 0)) {
                        if (Intrinsics.areEqual(iEntity3, iEntity.getRidingEntity()) && !iEntity.canRiderInteract()) {
                            if (RaycastUtils.seqXrvJekBtzLIr(d2, 0.0) == 0) {
                                iEntity2 = iEntity3;
                                {}
                            }
                        } else {
                            iEntity2 = iEntity3;
                            d2 = d8;
                        }
                    }
                }
                if (-" ".length() <= 4) continue;
                return null;
            }
            return iEntity2;
        }
        return null;
    }

    static {
        RaycastUtils raycastUtils;
        INSTANCE = raycastUtils = new RaycastUtils();
    }

    private static int SixLOpnbNoHHKf(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int seqXrvJekBtzLIr(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/liquidbounce/utils/RaycastUtils$EntityFilter;", "", "canRaycast", "", "entity", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "LiquidBounce"})
    public static interface EntityFilter {
        public boolean canRaycast(@Nullable IEntity var1);
    }
}

