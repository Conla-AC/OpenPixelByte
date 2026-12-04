/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.multiplayer.PlayerControllerMP
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.client.CPacketPlayerTryUseItem
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.GameType
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.event.ForgeEventFactory
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerSPImpl;
import net.ccbluex.liquidbounce.injection.backend.EnumFacingImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldClientImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldImpl;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0013\u0010#\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\u0018\u0010&\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J:\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)H\u0016J \u00105\u001a\u00020\u00192\u0006\u00106\u001a\u0002072\u0006\u0010*\u001a\u0002082\u0006\u0010,\u001a\u00020-H\u0016J\b\u00109\u001a\u000203H\u0016J0\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020)H\u0016R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006@"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/PlayerControllerMPImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/multiplayer/IPlayerControllerMP;", "wrapped", "Lnet/minecraft/client/multiplayer/PlayerControllerMP;", "(Lnet/minecraft/client/multiplayer/PlayerControllerMP;)V", "value", "", "blockHitDelay", "getBlockHitDelay", "()I", "setBlockHitDelay", "(I)V", "blockReachDistance", "", "getBlockReachDistance", "()F", "curBlockDamageMP", "getCurBlockDamageMP", "setCurBlockDamageMP", "(F)V", "currentGameType", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorldSettings$WGameType;", "getCurrentGameType", "()Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorldSettings$WGameType;", "isInCreativeMode", "", "()Z", "isNotCreative", "getWrapped", "()Lnet/minecraft/client/multiplayer/PlayerControllerMP;", "clickBlock", "blockPos", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "enumFacing", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IEnumFacing;", "equals", "other", "", "onPlayerDestroyBlock", "onPlayerRightClick", "playerSP", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityPlayerSP;", "wWorld", "Lnet/ccbluex/liquidbounce/api/minecraft/client/multiplayer/IWorldClient;", "wItemStack", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "wPosition", "wSideOpposite", "wHitVec", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3;", "onStoppedUsingItem", "", "thePlayer", "sendUseItem", "wPlayer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorld;", "updateController", "windowClick", "windowId", "slot", "mouseButton", "mode", "player", "LiquidBounce"})
public final class PlayerControllerMPImpl
implements IPlayerControllerMP {
    @NotNull
    final private PlayerControllerMP wrapped;

    @Override
    public boolean isNotCreative() {
        return this.wrapped.func_78762_g();
    }

    @Override
    public float getBlockReachDistance() {
        return this.wrapped.func_78757_d();
    }

    @Override
    @NotNull
    public IWorldSettings.WGameType getCurrentGameType() {
        IWorldSettings.WGameType wGameType;
        GameType gameType = this.wrapped.func_178889_l();
        Intrinsics.checkExpressionValueIsNotNull(gameType, "wrapped.currentGameType");
        GameType gameType2 = gameType;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$6[gameType2.ordinal()]) {
            case 1: {
                wGameType = IWorldSettings.WGameType.NOT_SET;
                if (4 >= 0) break;
                return null;
            }
            case 2: {
                wGameType = IWorldSettings.WGameType.SURVIVAL;
                if (4 > -" ".length()) break;
                return null;
            }
            case 3: {
                wGameType = IWorldSettings.WGameType.CREATIVE;
                if ((0x59 & (0x59 ^ -" ".length())) == 0) break;
                return null;
            }
            case 4: {
                wGameType = IWorldSettings.WGameType.ADVENTUR;
                if (" ".length() < 4) break;
                return null;
            }
            case 5: {
                wGameType = IWorldSettings.WGameType.SPECTATOR;
                if (-" ".length() != "  ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wGameType;
    }

    @Override
    public boolean isInCreativeMode() {
        return this.wrapped.func_78758_h();
    }

    @Override
    public float getCurBlockDamageMP() {
        return this.wrapped.field_78770_f;
    }

    @Override
    public void setCurBlockDamageMP(float f) {
        this.wrapped.field_78770_f = f;
    }

    @Override
    public int getBlockHitDelay() {
        return this.wrapped.field_78781_i;
    }

    @Override
    public void setBlockHitDelay(int n) {
        this.wrapped.field_78781_i = n;
    }

    @Override
    public void windowClick(int n, int n2, int n3, int n4, @NotNull IEntityPlayerSP iEntityPlayerSP) {
        ClickType clickType;
        Intrinsics.checkParameterIsNotNull(iEntityPlayerSP, "player");
        int n5 = n4;
        int n6 = n3;
        int n7 = n2;
        int n8 = n;
        PlayerControllerMP playerControllerMP = this.wrapped;
        boolean bl = false;
        switch (n5) {
            case 0: {
                clickType = ClickType.PICKUP;
                if (" ".length() < "   ".length()) break;
                return;
            }
            case 1: {
                clickType = ClickType.QUICK_MOVE;
                if (-" ".length() <= 4) break;
                return;
            }
            case 2: {
                clickType = ClickType.SWAP;
                if (5 > 0) break;
                return;
            }
            case 3: {
                clickType = ClickType.CLONE;
                if (null == null) break;
                return;
            }
            case 4: {
                clickType = ClickType.THROW;
                if (null == null) break;
                return;
            }
            case 5: {
                clickType = ClickType.QUICK_CRAFT;
                if (-5 < 0) break;
                return;
            }
            case 6: {
                clickType = ClickType.PICKUP_ALL;
                if ("  ".length() != 4) break;
                return;
            }
            default: {
                throw (new IllegalArgumentException("Invalid mode " + n5));
            }
        }
        ClickType clickType2 = clickType;
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        bl = false;
        EntityPlayerSP entityPlayerSP = (EntityPlayerSP)((EntityPlayerSPImpl)iEntityPlayerSP2).getWrapped();
        playerControllerMP.func_187098_a(n8, n7, n6, clickType2, (EntityPlayer)entityPlayerSP);
    }

    @Override
    public void updateController() {
        this.wrapped.func_78765_e();
    }

    @Override
    public boolean sendUseItem(@NotNull IEntityPlayer iEntityPlayer, @NotNull IWorld iWorld, @NotNull IItemStack iItemStack) {
        boolean bl;
        ActionResult actionResult;
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "wPlayer");
        Intrinsics.checkParameterIsNotNull(iWorld, "wWorld");
        Intrinsics.checkParameterIsNotNull(iItemStack, "wItemStack");
        IEntityPlayer iEntityPlayer2 = iEntityPlayer;
        boolean bl2 = false;
        EntityPlayer entityPlayer = (EntityPlayer)((EntityPlayerImpl)iEntityPlayer2).getWrapped();
        IWorld iWorld2 = iWorld;
        boolean bl3 = false;
        World world = ((WorldImpl)iWorld2).getWrapped();
        IItemStack iItemStack2 = iItemStack;
        int n = 0;
        ItemStack heldStack = ((ItemStackImpl)iItemStack2).getWrapped();
        if (this.wrapped.func_178889_l() == GameType.SPECTATOR) {
            return false;
        }
        this.wrapped.func_78750_j();
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "Minecraft.getMinecraft()");
        NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
        if (netHandlerPlayClient == null) {
            Intrinsics.throwNpe();
        }
        netHandlerPlayClient.func_147297_a((Packet)new CPacketPlayerTryUseItem(EnumHand.MAIN_HAND));
        if (entityPlayer.func_184811_cZ().func_185141_a(heldStack.func_77973_b())) {
            return false;
        }
        EnumActionResult hookResult = ForgeHooks.onItemRightClick(entityPlayer, EnumHand.MAIN_HAND);
        if (hookResult != null) {
            boolean bl4;
            if (hookResult == EnumActionResult.SUCCESS) {
                bl4 = true;
                {}
            } else {
                bl4 = false;
            }
            return bl4;
        }
        n = heldStack.func_190916_E();
        ActionResult actionResult2 = actionResult = heldStack.func_77957_a(world, entityPlayer, EnumHand.MAIN_HAND);
        Intrinsics.checkExpressionValueIsNotNull(actionResult2, "result");
        ItemStack itemStack = (ItemStack)actionResult2.func_188398_b();
        if (Intrinsics.areEqual(itemStack, heldStack) ^ true || itemStack.func_190916_E() != n) {
            entityPlayer.func_184611_a(EnumHand.MAIN_HAND, itemStack);
            ItemStack itemStack2 = itemStack;
            Intrinsics.checkExpressionValueIsNotNull(itemStack2, "resultStack");
            if (itemStack2.func_190926_b()) {
                ForgeEventFactory.onPlayerDestroyItem((EntityPlayer)entityPlayer, heldStack, (EnumHand)EnumHand.MAIN_HAND);
            }
        }
        if (actionResult.func_188397_a() == EnumActionResult.SUCCESS) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean onPlayerRightClick(@NotNull IEntityPlayerSP iEntityPlayerSP, @NotNull IWorldClient iWorldClient, @Nullable IItemStack iItemStack, @NotNull WBlockPos wBlockPos, @NotNull IEnumFacing iEnumFacing, @NotNull WVec3 wVec3) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(iEntityPlayerSP, "playerSP");
        Intrinsics.checkParameterIsNotNull(iWorldClient, "wWorld");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "wPosition");
        Intrinsics.checkParameterIsNotNull(iEnumFacing, "wSideOpposite");
        Intrinsics.checkParameterIsNotNull(wVec3, "wHitVec");
        Object object = iEntityPlayerSP;
        PlayerControllerMP playerControllerMP = this.wrapped;
        boolean bl2 = false;
        EntityPlayerSP entityPlayerSP = (EntityPlayerSP)((EntityPlayerSPImpl)object).getWrapped();
        object = iWorldClient;
        bl2 = false;
        WorldClient worldClient = (WorldClient)((WorldClientImpl)object).getWrapped();
        object = wBlockPos;
        bl2 = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        object = iEnumFacing;
        bl2 = false;
        EnumFacing enumFacing = ((EnumFacingImpl)object).getWrapped();
        object = wVec3;
        bl2 = false;
        Vec3d vec3d = new Vec3d(((WVec3)object).getXCoord(), ((WVec3)object).getYCoord(), ((WVec3)object).getZCoord());
        if (playerControllerMP.func_187099_a(entityPlayerSP, worldClient, blockPos, enumFacing, vec3d, EnumHand.MAIN_HAND) == EnumActionResult.SUCCESS) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public void onStoppedUsingItem(@NotNull IEntityPlayerSP iEntityPlayerSP) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayerSP, "thePlayer");
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        PlayerControllerMP playerControllerMP = this.wrapped;
        boolean bl = false;
        EntityPlayerSP entityPlayerSP = (EntityPlayerSP)((EntityPlayerSPImpl)iEntityPlayerSP2).getWrapped();
        playerControllerMP.func_78766_c((EntityPlayer)entityPlayerSP);
    }

    @Override
    public boolean clickBlock(@NotNull WBlockPos wBlockPos, @NotNull IEnumFacing iEnumFacing) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        Intrinsics.checkParameterIsNotNull(iEnumFacing, "enumFacing");
        Object object = wBlockPos;
        PlayerControllerMP playerControllerMP = this.wrapped;
        boolean bl = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        object = iEnumFacing;
        bl = false;
        EnumFacing enumFacing = ((EnumFacingImpl)object).getWrapped();
        return playerControllerMP.func_180511_b(blockPos, enumFacing);
    }

    @Override
    public boolean onPlayerDestroyBlock(@NotNull WBlockPos wBlockPos, @NotNull IEnumFacing iEnumFacing) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "blockPos");
        Intrinsics.checkParameterIsNotNull(iEnumFacing, "enumFacing");
        WBlockPos wBlockPos2 = wBlockPos;
        PlayerControllerMP playerControllerMP = this.wrapped;
        boolean bl = false;
        BlockPos blockPos = new BlockPos(wBlockPos2.getX(), wBlockPos2.getY(), wBlockPos2.getZ());
        return playerControllerMP.func_187103_a(blockPos);
    }

    public boolean equals(@Nullable Object object) {
        boolean bl;
        if (object instanceof PlayerControllerMPImpl && Intrinsics.areEqual(((PlayerControllerMPImpl)object).wrapped, this.wrapped)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final PlayerControllerMP getWrapped() {
        return this.wrapped;
    }

    public PlayerControllerMPImpl(@NotNull PlayerControllerMP playerControllerMP) {
        Intrinsics.checkParameterIsNotNull(playerControllerMP, "wrapped");
        this.wrapped = playerControllerMP;
    }
}

