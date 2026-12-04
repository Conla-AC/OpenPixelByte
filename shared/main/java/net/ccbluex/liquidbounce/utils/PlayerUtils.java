/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemBucketMilk
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemPotion
 *  net.minecraft.util.math.MathHelper
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/utils/PlayerUtils;", "", "()V", "getAr", "", "player", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "getBlockRelativeToPlayer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "offsetX", "offsetY", "offsetZ", "isBlockUnder", "", "isUsingFood", "randomUnicode", "", "str", "LiquidBounce"})
public final class PlayerUtils {
    public static final PlayerUtils INSTANCE;

    @NotNull
    public final String randomUnicode(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "str");
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = string;
        int n = 0;
        char[] cArray = string2.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray, "(this as java.lang.String).toCharArray()");
        for (char c : cArray) {
            if (PlayerUtils.BuHNqBtfozvUf(Math.random(), 0.5) > 0) {
                n = Character.hashCode(c);
                if (33 > n) {
                    {}
                } else if (128 >= n) {
                    stringBuilder.append(Character.toChars(Character.hashCode(c) + 65248));
                    if (-4 <= 0) continue;
                    return null;
                }
            }
            stringBuilder.append(c);
            if (4 != "  ".length()) continue;
            return null;
        }
        String string3 = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(string3, "stringBuilder.toString()");
        return string3;
    }

    public final boolean isUsingFood() {
        boolean bl;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = iEntityPlayerSP.getItemInUse();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        IItem iItem = iItemStack.getItem();
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        if (iEntityPlayerSP2.getItemInUse() != null) {
            IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP3 == null) {
                Intrinsics.throwNpe();
            }
            if (iEntityPlayerSP3.isUsingItem() && (iItem instanceof ItemFood || iItem instanceof ItemBucketMilk || iItem instanceof ItemPotion)) {
                bl = true;
                {}
            } else {
                bl = false;
                {}
            }
        } else {
            bl = false;
        }
        return bl;
    }

    public final boolean isBlockUnder() {
        block11: {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (PlayerUtils.yIgLRpOubgwWALyO(iEntityPlayerSP.getPosY(), 0.0) < 0) {
                return false;
            }
            int n = 0;
            do {
                boolean bl;
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                if (n >= (int)iEntityPlayerSP2.getPosY() + 2) break block11;
                IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP3 == null) {
                    Intrinsics.throwNpe();
                }
                IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP3.getEntityBoundingBox().offset(0.0, -((double)n), 0.0);
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP4 == null) {
                    Intrinsics.throwNpe();
                }
                Collection<IAxisAlignedBB> collection = iWorldClient.getCollidingBoundingBoxes(iEntityPlayerSP4, iAxisAlignedBB);
                boolean bl2 = false;
                if (!collection.isEmpty()) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                if (bl) {
                    return true;
                }
                n += 2;
            } while (0 == 0);
        }
        return false;
    }

    public final double getAr(@NotNull IEntityLivingBase iEntityLivingBase) {
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "player");
        double d = (float)iEntityLivingBase.getTotalArmorValue() / iEntityLivingBase.getMaxHealth();
        d = MathHelper.func_151237_a((double)d, 0.0, 1.0);
        return 100.0 * d;
    }

    @Nullable
    public final IBlock getBlockRelativeToPlayer(double d, double d2, double d3) {
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        double d4 = iEntityPlayerSP.getPosX() + d;
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        double d5 = iEntityPlayerSP2.getPosY() + d2;
        IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
        }
        return iWorldClient.getBlockState(new WBlockPos(d4, d5, iEntityPlayerSP3.getPosZ() + d3)).getBlock();
    }

    static {
        PlayerUtils playerUtils;
        INSTANCE = playerUtils = new PlayerUtils();
    }

    private static int BuHNqBtfozvUf(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int yIgLRpOubgwWALyO(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

