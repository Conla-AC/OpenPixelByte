/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.utils.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000:\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b\u001a\u0012\u0010\f\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012\u001a\n\u0010\u0013\u001a\u00020\u0014*\u00020\u000e\u001a\n\u0010\u0015\u001a\u00020\u0014*\u00020\u0012\u001a\n\u0010\u0016\u001a\u00020\u0014*\u00020\u000e\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\u00a8\u0006\u0017"}, d2={"hurtPercent", "", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "getHurtPercent", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;)F", "renderHurtTime", "getRenderHurtTime", "getNearestPointBB", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3;", "eye", "box", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;", "getDistanceToEntityBox", "", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "entity", "getPing", "", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;", "isAnimal", "", "isClientFriend", "isMob", "LiquidBounce"})
public final class PlayerExtensionKt {
    public static final double getDistanceToEntityBox(@NotNull IEntity iEntity, @NotNull IEntity iEntity2) {
        Intrinsics.checkParameterIsNotNull(iEntity, "$this$getDistanceToEntityBox");
        Intrinsics.checkParameterIsNotNull(iEntity2, "entity");
        WVec3 wVec3 = iEntity.getPositionEyes(1.0f);
        WVec3 wVec32 = PlayerExtensionKt.getNearestPointBB(wVec3, iEntity2.getEntityBoundingBox());
        double d = wVec32.getXCoord() - wVec3.getXCoord();
        boolean bl = false;
        double d2 = Math.abs(d);
        double d3 = wVec32.getYCoord() - wVec3.getYCoord();
        boolean bl2 = false;
        d = Math.abs(d3);
        double d4 = wVec32.getZCoord() - wVec3.getZCoord();
        int n = 0;
        d3 = Math.abs(d4);
        d4 = d2;
        n = 2;
        boolean bl3 = false;
        double d5 = Math.pow(d4, n);
        d4 = d;
        n = 2;
        double d6 = d5;
        bl3 = false;
        double d7 = Math.pow(d4, n);
        d4 = d3;
        n = 2;
        d6 += d7;
        bl3 = false;
        d7 = Math.pow(d4, n);
        d4 = d6 + d7;
        n = 0;
        return Math.sqrt(d4);
    }

    @NotNull
    public static final WVec3 getNearestPointBB(@NotNull WVec3 wVec3, @NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(wVec3, "eye");
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "box");
        double[] dArray = new double[]{wVec3.getXCoord(), wVec3.getYCoord(), wVec3.getZCoord()};
        double[] dArray2 = new double[]{iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()};
        double[] dArray3 = new double[]{iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()};
        int n = 2;
        for (int i = 0; i <= n; ++i) {
            if (PlayerExtensionKt.CvXqYGeXyGPUUfed(dArray[i], dArray3[i]) > 0) {
                dArray[i] = dArray3[i];
                if (-" ".length() != "   ".length()) continue;
                return null;
            }
            if (PlayerExtensionKt.fKbboPwxWNHGeHwi(dArray[i], dArray2[i]) >= 0) continue;
            dArray[i] = dArray2[i];
            if (" ".length() != 0) continue;
            return null;
        }
        return new WVec3(dArray[0], dArray[1], dArray[2]);
    }

    public static final int getPing(@NotNull IEntityPlayer iEntityPlayer) {
        int n;
        INetworkPlayerInfo iNetworkPlayerInfo;
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "$this$getPing");
        INetworkPlayerInfo iNetworkPlayerInfo2 = iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityPlayer.getUniqueID());
        if (iNetworkPlayerInfo2 != null) {
            n = iNetworkPlayerInfo2.getResponseTime();
            {}
        } else {
            n = 0;
        }
        return n;
    }

    public static final boolean isAnimal(@NotNull IEntity iEntity) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(iEntity, "$this$isAnimal");
        if (MinecraftInstance.classProvider.isEntityAnimal(iEntity) || MinecraftInstance.classProvider.isEntitySquid(iEntity) || MinecraftInstance.classProvider.isEntityGolem(iEntity) || MinecraftInstance.classProvider.isEntityBat(iEntity)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public static final boolean isMob(@NotNull IEntity iEntity) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(iEntity, "$this$isMob");
        if (MinecraftInstance.classProvider.isEntityMob(iEntity) || MinecraftInstance.classProvider.isEntityVillager(iEntity) || MinecraftInstance.classProvider.isEntitySlime(iEntity) || MinecraftInstance.classProvider.isEntityGhast(iEntity) || MinecraftInstance.classProvider.isEntityDragon(iEntity) || MinecraftInstance.classProvider.isEntityShulker(iEntity)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public static final float getRenderHurtTime(@NotNull IEntityLivingBase iEntityLivingBase) {
        float f;
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "$this$renderHurtTime");
        float f2 = iEntityLivingBase.getHurtTime();
        if (iEntityLivingBase.getHurtTime() != 0) {
            f = Minecraft.func_71410_x().field_71428_T.field_194147_b;
            {}
        } else {
            f = 0.0f;
        }
        return f2 - f;
    }

    public static final float getHurtPercent(@NotNull IEntityLivingBase iEntityLivingBase) {
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "$this$hurtPercent");
        return PlayerExtensionKt.getRenderHurtTime(iEntityLivingBase) / 10.0f;
    }

    public static final boolean isClientFriend(@NotNull IEntityPlayer iEntityPlayer) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "$this$isClientFriend");
        String string = iEntityPlayer.getName();
        if (string != null) {
            {}
        } else {
            return false;
        }
        String string2 = string;
        return LiquidBounce.INSTANCE.getFileManager().friendsConfig.isFriend(ColorUtils.stripColor(string2));
    }

    private static int CvXqYGeXyGPUUfed(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int fKbboPwxWNHGeHwi(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

