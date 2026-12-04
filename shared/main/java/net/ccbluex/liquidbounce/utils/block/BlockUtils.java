/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils.block;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J*\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00040\u000bj\u0002`\rH\u0007J*\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00040\u000bj\u0002`\rH\u0007J\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0087\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u0006H\u0087\bJ\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0005\u001a\u00020\u0006H\u0087\bJ\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0011\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0087\bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010\u001e\u001a\u00020\u0013H\u0007\u00a8\u0006\u001f"}, d2={"Lnet/ccbluex/liquidbounce/utils/block/BlockUtils;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "canBeClicked", "", "blockPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "collideBlock", "axisAlignedBB", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;", "collide", "Lkotlin/Function1;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "Lnet/ccbluex/liquidbounce/utils/block/Collidable;", "collideBlockIntersects", "getBlock", "getBlockName", "", "id", "", "getCenterDistance", "", "getMaterial", "Lnet/ccbluex/liquidbounce/api/minecraft/block/material/IMaterial;", "getState", "Lnet/ccbluex/liquidbounce/api/minecraft/block/state/IIBlockState;", "isFullBlock", "isReplaceable", "searchBlocks", "", "radius", "LiquidBounce"})
public final class BlockUtils
extends MinecraftInstance {
    public static final BlockUtils INSTANCE;

    @JvmStatic
    @Nullable
    public static final IBlock getBlock(@NotNull WBlockPos wBlockPos) {
        IBlock iBlock;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        Object object = MinecraftInstance.mc.getTheWorld();
        if (object != null && (object = ((IWorldClient)object).getBlockState(wBlockPos)) != null) {
            iBlock = ((IIBlockState)object).getBlock();
            {}
        } else {
            iBlock = null;
        }
        return iBlock;
    }

    @JvmStatic
    @Nullable
    public static final IMaterial getMaterial(@NotNull WBlockPos wBlockPos) {
        IMaterial iMaterial;
        IIBlockState iIBlockState;
        Object object;
        IIBlockState iIBlockState2;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        boolean bl = false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient != null) {
            iIBlockState2 = iWorldClient.getBlockState(wBlockPos);
            {}
        } else {
            iIBlockState2 = null;
        }
        if ((object = (iIBlockState = iIBlockState2)) != null && (object = ((IIBlockState)object).getBlock()) != null) {
            iMaterial = ((IBlock)object).getMaterial(iIBlockState);
            {}
        } else {
            iMaterial = null;
        }
        return iMaterial;
    }

    @JvmStatic
    public static final boolean isReplaceable(@NotNull WBlockPos wBlockPos) {
        boolean bl;
        IMaterial iMaterial;
        IIBlockState iIBlockState;
        Object object;
        IIBlockState iIBlockState2;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        boolean bl2 = false;
        boolean bl3 = false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient != null) {
            iIBlockState2 = iWorldClient.getBlockState(wBlockPos);
            {}
        } else {
            iIBlockState2 = null;
        }
        if ((object = (iIBlockState = iIBlockState2)) != null && (object = ((IIBlockState)object).getBlock()) != null) {
            iMaterial = ((IBlock)object).getMaterial(iIBlockState);
            {}
        } else {
            iMaterial = null;
        }
        if (iMaterial != null) {
            bl = iMaterial.isReplaceable();
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @JvmStatic
    @Nullable
    public static final IIBlockState getState(@NotNull WBlockPos wBlockPos) {
        IIBlockState iIBlockState;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient != null) {
            iIBlockState = iWorldClient.getBlockState(wBlockPos);
            {}
        } else {
            iIBlockState = null;
        }
        return iIBlockState;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @JvmStatic
    public static final boolean canBeClicked(@NotNull WBlockPos wBlockPos) {
        IIBlockState iIBlockState;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        boolean bl = false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        Object object = iWorldClient;
        if (iWorldClient == null) return false;
        IIBlockState iIBlockState2 = ((IWorldClient)object).getBlockState(wBlockPos);
        object = iIBlockState2;
        if (iIBlockState2 == null) return false;
        IBlock iBlock = ((IIBlockState)object).getBlock();
        {}
        if (iBlock == null) return false;
        IBlock iBlock2 = iBlock;
        bl = false;
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 != null) {
            iIBlockState = iWorldClient2.getBlockState(wBlockPos);
            {}
        } else {
            iIBlockState = null;
        }
        IIBlockState iIBlockState3 = iIBlockState;
        boolean bl2 = iBlock2.canCollideCheck(iIBlockState3, false);
        {}
        if (!bl2) return false;
        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient3 == null) {
            Intrinsics.throwNpe();
        }
        if (!iWorldClient3.getWorldBorder().contains(wBlockPos)) return false;
        boolean bl3 = true;
        if ("   ".length() == "   ".length()) return bl3;
        return (0x1C & (0x1C ^ -" ".length())) != 0;
    }

    @JvmStatic
    @NotNull
    public static final String getBlockName(int n) {
        IBlock iBlock = MinecraftInstance.functions.getBlockById(n);
        if (iBlock == null) {
            Intrinsics.throwNpe();
        }
        return iBlock.getLocalizedName();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @JvmStatic
    public static final boolean isFullBlock(@NotNull WBlockPos wBlockPos) {
        IIBlockState iIBlockState;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        boolean bl = false;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        Object object = iWorldClient;
        if (iWorldClient == null) return false;
        IIBlockState iIBlockState2 = ((IWorldClient)object).getBlockState(wBlockPos);
        object = iIBlockState2;
        if (iIBlockState2 == null) return false;
        IBlock iBlock = ((IIBlockState)object).getBlock();
        {}
        Object object2 = iBlock;
        if (iBlock == null) return false;
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 == null) {
            Intrinsics.throwNpe();
        }
        WBlockPos wBlockPos2 = wBlockPos;
        IWorld iWorld = iWorldClient2;
        IBlock iBlock2 = (IBlock)object2;
        bl = false;
        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient3 == null) return false;
        IIBlockState iIBlockState3 = iWorldClient3.getBlockState(wBlockPos);
        {}
        IIBlockState iIBlockState4 = iIBlockState = iIBlockState3;
        if (iIBlockState4 == null) return false;
        {}
        IAxisAlignedBB iAxisAlignedBB = iBlock2.getCollisionBoundingBox(iWorld, wBlockPos2, iIBlockState4);
        object2 = iAxisAlignedBB;
        if (iAxisAlignedBB == null) return false;
        {}
        IAxisAlignedBB object3 = (IAxisAlignedBB)object2;
        if (BlockUtils.mOzAyxPLruvpbaRg(object3.getMaxX() - object3.getMinX(), 1.0) != 0) return false;
        if (BlockUtils.mOzAyxPLruvpbaRg(object3.getMaxY() - object3.getMinY(), 1.0) != 0) return false;
        if (BlockUtils.mOzAyxPLruvpbaRg(object3.getMaxZ() - object3.getMinZ(), 1.0) != 0) return false;
        boolean bl2 = true;
        if (-"   ".length() <= 0) return bl2;
        return 0 != 0;
    }

    @JvmStatic
    public static final double getCenterDistance(@NotNull WBlockPos wBlockPos) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        return iEntityPlayerSP.getDistance((double)wBlockPos.getX() + 0.5, (double)wBlockPos.getY() + 0.5, (double)wBlockPos.getZ() + 0.5);
    }

    @JvmStatic
    @NotNull
    public static final Map<WBlockPos, IBlock> searchBlocks(int n) {
        Map<WBlockPos, IBlock> map;
        block18: {
            boolean bl = false;
            map = new LinkedHashMap<>();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP != null) {
                {}
            } else {
                return map;
            }
            IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
            int n2 = n;
            int n3 = -n + 1;
            if (n2 >= n3) {
                do {
                    block17: {
                        int n4;
                        int n5;
                        if ((n5 = n) >= (n4 = -n + 1)) {
                            do {
                                block16: {
                                    int n6;
                                    int n7;
                                    if ((n7 = n) >= (n6 = -n + 1)) {
                                        do {
                                            IBlock iBlock;
                                            WBlockPos wBlockPos = new WBlockPos((int)iEntityPlayerSP2.getPosX() + n2, (int)iEntityPlayerSP2.getPosY() + n5, (int)iEntityPlayerSP2.getPosZ() + n7);
                                            boolean bl2 = false;
                                            Object object = MinecraftInstance.mc.getTheWorld();
                                            if (object != null && (object = ((IWorldClient)object).getBlockState(wBlockPos)) != null) {
                                                iBlock = ((IIBlockState)object).getBlock();
                                                {}
                                            } else {
                                                iBlock = null;
                                            }
                                            if (iBlock == null) {
                                                {}
                                            } else {
                                                {}
                                                IBlock iBlock2 = iBlock;
                                                map.put(wBlockPos, iBlock2);
                                            }
                                            if (n7 == n6) break block16;
                                            --n7;
                                        } while ("   ".length() >= 0);
                                        return null;
                                    }
                                }
                                if (n5 == n4) break block17;
                                --n5;
                            } while ((8 & (8 ^ -" ".length())) == 0);
                            return null;
                        }
                    }
                    if (n2 == n3) break block18;
                    --n2;
                } while (" ".length() != 0);
                return null;
            }
        }
        return map;
    }

    @JvmStatic
    public static final boolean collideBlock(@NotNull IAxisAlignedBB iAxisAlignedBB, @NotNull Function1<? super IBlock, Boolean> function1) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "axisAlignedBB");
        Intrinsics.checkParameterIsNotNull(function1, "collide");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        double d = iEntityPlayerSP2.getEntityBoundingBox().getMinX();
        boolean bl = false;
        long l = (int)Math.floor(d);
        d = iEntityPlayerSP2.getEntityBoundingBox().getMaxX();
        bl = false;
        long l2 = (long)((int)Math.floor(d)) + 1L;
        while (BlockUtils.ATKlTMIUChNcfiyHXva(l, l2) < 0) {
            double d2 = iEntityPlayerSP2.getEntityBoundingBox().getMinZ();
            boolean bl2 = false;
            int n = (int)Math.floor(d2);
            d2 = iEntityPlayerSP2.getEntityBoundingBox().getMaxZ();
            bl2 = false;
            int n2 = (int)Math.floor(d2) + 1;
            while (n < n2) {
                IBlock iBlock;
                IBlock iBlock2;
                WBlockPos wBlockPos = new WBlockPos(l, iAxisAlignedBB.getMinY(), (double)n);
                bl2 = false;
                Object object = MinecraftInstance.mc.getTheWorld();
                if (object != null && (object = ((IWorldClient)object).getBlockState(wBlockPos)) != null) {
                    iBlock2 = ((IIBlockState)object).getBlock();
                    {}
                } else {
                    iBlock2 = null;
                }
                if (!function1.invoke(iBlock = iBlock2).booleanValue()) {
                    return false;
                }
                ++n;
                if (" ".length() != 0) continue;
                return 0 != 0;
            }
            ++l;
            if ("  ".length() == "  ".length()) continue;
            return 0 != 0;
        }
        return true;
    }

    @JvmStatic
    public static final boolean collideBlockIntersects(@NotNull IAxisAlignedBB iAxisAlignedBB, @NotNull Function1<? super IBlock, Boolean> function1) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "axisAlignedBB");
        Intrinsics.checkParameterIsNotNull(function1, "collide");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IWorldClient iWorldClient2 = iWorldClient;
        double d = iEntityPlayerSP2.getEntityBoundingBox().getMinX();
        boolean bl = false;
        int n = (int)Math.floor(d);
        d = iEntityPlayerSP2.getEntityBoundingBox().getMaxX();
        bl = false;
        int n2 = (int)Math.floor(d) + 1;
        while (n < n2) {
            double d2 = iEntityPlayerSP2.getEntityBoundingBox().getMinZ();
            boolean bl2 = false;
            int n3 = (int)Math.floor(d2);
            d2 = iEntityPlayerSP2.getEntityBoundingBox().getMaxZ();
            bl2 = false;
            int n4 = (int)Math.floor(d2) + 1;
            while (n3 < n4) {
                block16: {
                    IAxisAlignedBB collisionBox;
                    block18: {
                        block17: {
                            IAxisAlignedBB object;
                            IIBlockState iIBlockState2;
                            IBlock iBlock;
                            IBlock iBlock2;
                            WBlockPos wBlockPos = new WBlockPos((double)n, iAxisAlignedBB.getMinY(), (double)n3);
                            bl2 = false;
                            Object object2 = MinecraftInstance.mc.getTheWorld();
                            if (object2 != null && (object2 = ((IWorldClient)object2).getBlockState(wBlockPos)) != null) {
                                iBlock2 = ((IIBlockState)object2).getBlock();
                                {}
                            } else {
                                iBlock2 = null;
                            }
                            if (!function1.invoke(iBlock = iBlock2).booleanValue()) break block16;
                            boolean bl3 = false;
                            IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
                            if (iWorldClient3 != null) {
                                iIBlockState2 = iWorldClient3.getBlockState(wBlockPos);
                                {}
                            } else {
                                iIBlockState2 = null;
                            }
                            if (iIBlockState2 == null) break block17;
                            IIBlockState iIBlockState3 = iIBlockState2;
                            boolean bl4 = false;
                            boolean bl5 = false;
                            IIBlockState iIBlockState4 = iIBlockState3;
                            boolean bl6 = false;
                            IBlock iBlock3 = iBlock;
                            if (iBlock3 != null) {
                                object = iBlock3.getCollisionBoundingBox(iWorldClient2, wBlockPos, iIBlockState4);
                                {}
                            } else {
                                object = null;
                            }
                            if (object == null) break block17;
                            collisionBox = object;
                            {}
                            break block18;
                        }
                        {}
                        break block16;
                    }
                    IAxisAlignedBB iAxisAlignedBB2 = collisionBox;
                    if (iEntityPlayerSP2.getEntityBoundingBox().intersectsWith(iAxisAlignedBB2)) {
                        return true;
                    }
                }
                ++n3;
                if ("  ".length() > 0) continue;
                return 0 != 0;
            }
            ++n;
            if ((0x1C & (0x1C ^ -" ".length())) == 0) continue;
            return (0x2F & (0x2F ^ -" ".length())) != 0;
        }
        return false;
    }

    static {
        BlockUtils blockUtils;
        INSTANCE = blockUtils = new BlockUtils();
    }

    private static int mOzAyxPLruvpbaRg(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int ATKlTMIUChNcfiyHXva(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }
}

