/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EnumPlayerModelParts
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.network.play.client.CPacketClientStatus$State
 *  net.minecraft.network.play.client.CPacketEntityAction$Action
 *  net.minecraft.network.play.client.CPacketPlayerDigging$Action
 *  net.minecraft.network.play.client.CPacketResourcePackStatus$Action
 *  net.minecraft.network.play.client.CPacketUseEntity$Action
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.util.text.event.ClickEvent$Action
 *  net.minecraft.world.GameType
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketClientStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketResourcePackStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings;
import net.ccbluex.liquidbounce.injection.backend.Backend;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketResourcePackStatus;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.world.GameType;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u0088\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0086\b\u001a\r\u0010\u0005\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\t*\u00020\nH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u000b*\u00020\fH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\r*\u00020\u000eH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u000f*\u00020\u0010H\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u0011*\u00020\u0012H\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u0013*\u00020\u0014H\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u0015*\u00020\u0016H\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u0017*\u00020\u0018H\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u0019*\u00020\u001aH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u001b*\u00020\u001cH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u001d*\u00020\u001eH\u0086\b\u001a\r\u0010\u0006\u001a\u00020\u001f*\u00020 H\u0086\b\u001a\r\u0010!\u001a\u00020\n*\u00020\tH\u0086\b\u001a\r\u0010!\u001a\u00020\u0012*\u00020\u0011H\u0086\b\u001a\r\u0010!\u001a\u00020\u0016*\u00020\u0015H\u0086\b\u001a\r\u0010!\u001a\u00020\u0018*\u00020\u0017H\u0086\b\u001a\r\u0010!\u001a\u00020\"*\u00020#H\u0086\b\u001a\r\u0010!\u001a\u00020\u001c*\u00020\u001bH\u0086\b\u001a\r\u0010!\u001a\u00020\u001e*\u00020\u001dH\u0086\b\u001a\r\u0010!\u001a\u00020\u001a*\u00020\u0019H\u0086\b\u001a\r\u0010!\u001a\u00020 *\u00020\u001fH\u0086\b\u00a8\u0006$"}, d2={"toClickType", "Lnet/minecraft/inventory/ClickType;", "", "toEntityEquipmentSlot", "Lnet/minecraft/inventory/EntityEquipmentSlot;", "toInt", "unwrap", "Lnet/minecraft/util/EnumHand;", "Lnet/ccbluex/liquidbounce/api/enums/WEnumHand;", "Lnet/minecraft/entity/player/EnumPlayerModelParts;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;", "Lnet/minecraft/util/text/event/ClickEvent$Action;", "Lnet/ccbluex/liquidbounce/api/minecraft/event/IClickEvent$WAction;", "Lnet/minecraft/network/play/client/CPacketClientStatus$State;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketClientStatus$WEnumState;", "Lnet/minecraft/network/play/client/CPacketEntityAction$Action;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketEntityAction$WAction;", "Lnet/minecraft/network/play/client/CPacketPlayerDigging$Action;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketPlayerDigging$WAction;", "Lnet/minecraft/network/play/client/CPacketResourcePackStatus$Action;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketResourcePackStatus$WAction;", "Lnet/minecraft/network/play/client/CPacketUseEntity$Action;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketUseEntity$WAction;", "Lnet/minecraft/util/math/BlockPos;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "Lnet/minecraft/util/text/TextFormatting;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WEnumChatFormatting;", "Lnet/minecraft/util/math/Vec3d;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3;", "Lnet/minecraft/util/math/Vec3i;", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3i;", "Lnet/minecraft/world/GameType;", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IWorldSettings$WGameType;", "wrap", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IMovingObjectPosition$WMovingObjectType;", "Lnet/minecraft/util/math/RayTraceResult$Type;", "LiquidBounce"})
public final class BackendExtentionsKt {
    @NotNull
    public static final Vec3d unwrap(@NotNull WVec3 wVec3) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wVec3, "$this$unwrap");
        return new Vec3d(wVec3.getXCoord(), wVec3.getYCoord(), wVec3.getZCoord());
    }

    @NotNull
    public static final Vec3i unwrap(@NotNull WVec3i wVec3i) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wVec3i, "$this$unwrap");
        return new Vec3i(wVec3i.getX(), wVec3i.getY(), wVec3i.getZ());
    }

    @NotNull
    public static final BlockPos unwrap(@NotNull WBlockPos wBlockPos) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(wBlockPos, "$this$unwrap");
        return new BlockPos(wBlockPos.getX(), wBlockPos.getY(), wBlockPos.getZ());
    }

    @NotNull
    public static final WBlockPos wrap(@NotNull BlockPos blockPos) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(blockPos, "$this$wrap");
        return new WBlockPos(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
    }

    @NotNull
    public static final WVec3 wrap(@NotNull Vec3d vec3d) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(vec3d, "$this$wrap");
        return new WVec3(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @NotNull
    public static final WVec3i wrap(@NotNull Vec3i vec3i) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(vec3i, "$this$wrap");
        return new WVec3i(vec3i.func_177958_n(), vec3i.func_177956_o(), vec3i.func_177952_p());
    }

    @NotNull
    public static final IMovingObjectPosition.WMovingObjectType wrap(@NotNull RayTraceResult.Type type) {
        IMovingObjectPosition.WMovingObjectType wMovingObjectType;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(type, "$this$wrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1: {
                wMovingObjectType = IMovingObjectPosition.WMovingObjectType.MISS;
                if (" ".length() >= -" ".length()) break;
                return null;
            }
            case 2: {
                wMovingObjectType = IMovingObjectPosition.WMovingObjectType.BLOCK;
                if (-" ".length() == -" ".length()) break;
                return null;
            }
            case 3: {
                wMovingObjectType = IMovingObjectPosition.WMovingObjectType.ENTITY;
                if ("  ".length() > " ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wMovingObjectType;
    }

    @NotNull
    public static final EnumPlayerModelParts unwrap(@NotNull WEnumPlayerModelParts wEnumPlayerModelParts) {
        EnumPlayerModelParts enumPlayerModelParts;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wEnumPlayerModelParts, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$1[wEnumPlayerModelParts.ordinal()]) {
            case 1: {
                enumPlayerModelParts = EnumPlayerModelParts.CAPE;
                if (" ".length() >= -" ".length()) break;
                return null;
            }
            case 2: {
                enumPlayerModelParts = EnumPlayerModelParts.JACKET;
                if (5 > 0) break;
                return null;
            }
            case 3: {
                enumPlayerModelParts = EnumPlayerModelParts.LEFT_SLEEVE;
                if (4 != "   ".length()) break;
                return null;
            }
            case 4: {
                enumPlayerModelParts = EnumPlayerModelParts.RIGHT_SLEEVE;
                if (-"   ".length() <= 0) break;
                return null;
            }
            case 5: {
                enumPlayerModelParts = EnumPlayerModelParts.LEFT_PANTS_LEG;
                if ("   ".length() >= 0) break;
                return null;
            }
            case 6: {
                enumPlayerModelParts = EnumPlayerModelParts.RIGHT_PANTS_LEG;
                if (" ".length() < 4) break;
                return null;
            }
            case 7: {
                enumPlayerModelParts = EnumPlayerModelParts.HAT;
                if (-" ".length() <= 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return enumPlayerModelParts;
    }

    @NotNull
    public static final WEnumPlayerModelParts wrap(@NotNull EnumPlayerModelParts enumPlayerModelParts) {
        WEnumPlayerModelParts wEnumPlayerModelParts;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(enumPlayerModelParts, "$this$wrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$2[enumPlayerModelParts.ordinal()]) {
            case 1: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.CAPE;
                if ((0x57 & (0x57 ^ -" ".length())) == 0) break;
                return null;
            }
            case 2: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.JACKET;
                if (-"   ".length() < 0) break;
                return null;
            }
            case 3: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_SLEEVE;
                if (" ".length() != 0) break;
                return null;
            }
            case 4: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_SLEEVE;
                if (5 > 0) break;
                return null;
            }
            case 5: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_PANTS_LEG;
                if ("   ".length() > 0) break;
                return null;
            }
            case 6: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_PANTS_LEG;
                if ("   ".length() >= 0) break;
                return null;
            }
            case 7: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.HAT;
                if ("  ".length() != 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wEnumPlayerModelParts;
    }

    @NotNull
    public static final WEnumChatFormatting wrap(@NotNull TextFormatting textFormatting) {
        WEnumChatFormatting wEnumChatFormatting;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(textFormatting, "$this$wrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$3[textFormatting.ordinal()]) {
            case 1: {
                wEnumChatFormatting = WEnumChatFormatting.BLACK;
                if (-4 <= 0) break;
                return null;
            }
            case 2: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_BLUE;
                if ("  ".length() > -" ".length()) break;
                return null;
            }
            case 3: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_GREEN;
                if ((0x2C & (0x2C ^ -" ".length())) == (0x28 & (0x28 ^ -" ".length()))) break;
                return null;
            }
            case 4: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_AQUA;
                if (0 == 0) break;
                return null;
            }
            case 5: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_RED;
                if (" ".length() > (0x22 & (" ".length() ^ 0x23 ^ -" ".length()))) break;
                return null;
            }
            case 6: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_PURPLE;
                if (-"   ".length() <= 0) break;
                return null;
            }
            case 7: {
                wEnumChatFormatting = WEnumChatFormatting.GOLD;
                if ("   ".length() == "   ".length()) break;
                return null;
            }
            case 8: {
                wEnumChatFormatting = WEnumChatFormatting.GRAY;
                if (" ".length() != 0) break;
                return null;
            }
            case 9: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_GRAY;
                if (0 <= 0) break;
                return null;
            }
            case 10: {
                wEnumChatFormatting = WEnumChatFormatting.BLUE;
                if ("  ".length() <= "   ".length()) break;
                return null;
            }
            case 11: {
                wEnumChatFormatting = WEnumChatFormatting.GREEN;
                if (4 <= 4) break;
                return null;
            }
            case 12: {
                wEnumChatFormatting = WEnumChatFormatting.AQUA;
                if (-4 < 0) break;
                return null;
            }
            case 13: {
                wEnumChatFormatting = WEnumChatFormatting.RED;
                if (" ".length() < "  ".length()) break;
                return null;
            }
            case 14: {
                wEnumChatFormatting = WEnumChatFormatting.LIGHT_PURPLE;
                if ((0x36 & (0x36 ^ -" ".length())) == 0) break;
                return null;
            }
            case 15: {
                wEnumChatFormatting = WEnumChatFormatting.YELLOW;
                if ("   ".length() >= 0) break;
                return null;
            }
            case 16: {
                wEnumChatFormatting = WEnumChatFormatting.WHITE;
                if (-" ".length() == -" ".length()) break;
                return null;
            }
            case 17: {
                wEnumChatFormatting = WEnumChatFormatting.OBFUSCATED;
                if (null == null) break;
                return null;
            }
            case 18: {
                wEnumChatFormatting = WEnumChatFormatting.BOLD;
                if ("  ".length() != "   ".length()) break;
                return null;
            }
            case 19: {
                wEnumChatFormatting = WEnumChatFormatting.STRIKETHROUGH;
                if (" ".length() != "   ".length()) break;
                return null;
            }
            case 20: {
                wEnumChatFormatting = WEnumChatFormatting.UNDERLINE;
                if (0 > -" ".length()) break;
                return null;
            }
            case 21: {
                wEnumChatFormatting = WEnumChatFormatting.ITALIC;
                if ("   ".length() <= 4) break;
                return null;
            }
            case 22: {
                wEnumChatFormatting = WEnumChatFormatting.RESET;
                if ("  ".length() < 4) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wEnumChatFormatting;
    }

    @NotNull
    public static final TextFormatting unwrap(@NotNull WEnumChatFormatting wEnumChatFormatting) {
        TextFormatting textFormatting;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wEnumChatFormatting, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$4[wEnumChatFormatting.ordinal()]) {
            case 1: {
                textFormatting = TextFormatting.BLACK;
                if (null == null) break;
                return null;
            }
            case 2: {
                textFormatting = TextFormatting.DARK_BLUE;
                if (null == null) break;
                return null;
            }
            case 3: {
                textFormatting = TextFormatting.DARK_GREEN;
                if (((0x4F ^ " ".length()) & (0x4E ^ -" ".length())) == 0) break;
                return null;
            }
            case 4: {
                textFormatting = TextFormatting.DARK_AQUA;
                if (-" ".length() != (5 ^ " ".length())) break;
                return null;
            }
            case 5: {
                textFormatting = TextFormatting.DARK_RED;
                if (-4 < 0) break;
                return null;
            }
            case 6: {
                textFormatting = TextFormatting.DARK_PURPLE;
                if (null == null) break;
                return null;
            }
            case 7: {
                textFormatting = TextFormatting.GOLD;
                if (" ".length() <= "  ".length()) break;
                return null;
            }
            case 8: {
                textFormatting = TextFormatting.GRAY;
                if (null == null) break;
                return null;
            }
            case 9: {
                textFormatting = TextFormatting.DARK_GRAY;
                if (0 >= 0) break;
                return null;
            }
            case 10: {
                textFormatting = TextFormatting.BLUE;
                if (4 >= "  ".length()) break;
                return null;
            }
            case 11: {
                textFormatting = TextFormatting.GREEN;
                if ((0x3E & (0x3E ^ -" ".length())) <= (0x35 & (0x35 ^ -" ".length()))) break;
                return null;
            }
            case 12: {
                textFormatting = TextFormatting.AQUA;
                if (" ".length() <= "   ".length()) break;
                return null;
            }
            case 13: {
                textFormatting = TextFormatting.RED;
                if ("   ".length() != 0) break;
                return null;
            }
            case 14: {
                textFormatting = TextFormatting.LIGHT_PURPLE;
                if (-" ".length() < 0) break;
                return null;
            }
            case 15: {
                textFormatting = TextFormatting.YELLOW;
                if ("  ".length() < "   ".length()) break;
                return null;
            }
            case 16: {
                textFormatting = TextFormatting.WHITE;
                if ((0x28 & (0x28 ^ -" ".length())) < "  ".length()) break;
                return null;
            }
            case 17: {
                textFormatting = TextFormatting.OBFUSCATED;
                if (0 == 0) break;
                return null;
            }
            case 18: {
                textFormatting = TextFormatting.BOLD;
                if (null == null) break;
                return null;
            }
            case 19: {
                textFormatting = TextFormatting.STRIKETHROUGH;
                if (-5 < 0) break;
                return null;
            }
            case 20: {
                textFormatting = TextFormatting.UNDERLINE;
                if (-" ".length() < (0x3C & (0x3C ^ -" ".length()))) break;
                return null;
            }
            case 21: {
                textFormatting = TextFormatting.ITALIC;
                if (null == null) break;
                return null;
            }
            case 22: {
                textFormatting = TextFormatting.RESET;
                if (" ".length() < 4) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return textFormatting;
    }

    @NotNull
    public static final GameType unwrap(@NotNull IWorldSettings.WGameType wGameType) {
        GameType gameType;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wGameType, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$5[wGameType.ordinal()]) {
            case 1: {
                gameType = GameType.NOT_SET;
                if (-4 < 0) break;
                return null;
            }
            case 2: {
                gameType = GameType.SURVIVAL;
                if (4 != " ".length()) break;
                return null;
            }
            case 3: {
                gameType = GameType.CREATIVE;
                if (0 == 0) break;
                return null;
            }
            case 4: {
                gameType = GameType.ADVENTURE;
                if ("   ".length() >= (7 & (7 ^ -" ".length()))) break;
                return null;
            }
            case 5: {
                gameType = GameType.SPECTATOR;
                if (null == null) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return gameType;
    }

    @NotNull
    public static final IWorldSettings.WGameType wrap(@NotNull GameType gameType) {
        IWorldSettings.WGameType wGameType;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(gameType, "$this$wrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$6[gameType.ordinal()]) {
            case 1: {
                wGameType = IWorldSettings.WGameType.NOT_SET;
                if (4 != 0) break;
                return null;
            }
            case 2: {
                wGameType = IWorldSettings.WGameType.SURVIVAL;
                if (-4 < 0) break;
                return null;
            }
            case 3: {
                wGameType = IWorldSettings.WGameType.CREATIVE;
                if (-4 < 0) break;
                return null;
            }
            case 4: {
                wGameType = IWorldSettings.WGameType.ADVENTUR;
                if (null == null) break;
                return null;
            }
            case 5: {
                wGameType = IWorldSettings.WGameType.SPECTATOR;
                if (-"   ".length() <= 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wGameType;
    }

    @NotNull
    public static final ICPacketUseEntity.WAction wrap(@NotNull CPacketUseEntity.Action action) {
        ICPacketUseEntity.WAction wAction;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(action, "$this$wrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$7[action.ordinal()]) {
            case 1: {
                wAction = ICPacketUseEntity.WAction.INTERACT;
                if (0 == 0) break;
                return null;
            }
            case 2: {
                wAction = ICPacketUseEntity.WAction.ATTACK;
                if (" ".length() < "   ".length()) break;
                return null;
            }
            case 3: {
                wAction = ICPacketUseEntity.WAction.INTERACT_AT;
                if ("  ".length() >= 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wAction;
    }

    @NotNull
    public static final CPacketUseEntity.Action unwrap(@NotNull ICPacketUseEntity.WAction wAction) {
        CPacketUseEntity.Action action;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wAction, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$8[wAction.ordinal()]) {
            case 1: {
                action = CPacketUseEntity.Action.INTERACT;
                if (-" ".length() == -" ".length()) break;
                return null;
            }
            case 2: {
                action = CPacketUseEntity.Action.ATTACK;
                if (0 == 0) break;
                return null;
            }
            case 3: {
                action = CPacketUseEntity.Action.INTERACT_AT;
                if (null == null) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return action;
    }

    @NotNull
    public static final ClickEvent.Action unwrap(@NotNull IClickEvent.WAction wAction) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wAction, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$9[wAction.ordinal()]) {
            case 1: {
                if (-" ".length() != "  ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return ClickEvent.Action.OPEN_URL;
    }

    @NotNull
    public static final CPacketClientStatus.State unwrap(@NotNull ICPacketClientStatus.WEnumState wEnumState) {
        CPacketClientStatus.State state;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wEnumState, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$10[wEnumState.ordinal()]) {
            case 1: {
                state = CPacketClientStatus.State.PERFORM_RESPAWN;
                if ((("  ".length() ^ 0x1E) & (0x1C ^ -" ".length())) >= 0) break;
                return null;
            }
            case 2: {
                state = CPacketClientStatus.State.REQUEST_STATS;
                if ("   ".length() > -" ".length()) break;
                return null;
            }
            case 3: {
                Backend backend = Backend.INSTANCE;
                boolean bl = false;
                throw (new NotImplementedError("1.12.2 doesn't support this feature'"));
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return state;
    }

    @NotNull
    public static final ICPacketPlayerDigging.WAction wrap(@NotNull CPacketPlayerDigging.Action action) {
        ICPacketPlayerDigging.WAction wAction;
        int n = 0;
        Intrinsics.checkParameterIsNotNull(action, "$this$wrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$11[action.ordinal()]) {
            case 1: {
                wAction = ICPacketPlayerDigging.WAction.ABORT_DESTROY_BLOCK;
                if (" ".length() >= 0) break;
                return null;
            }
            case 2: {
                wAction = ICPacketPlayerDigging.WAction.DROP_ALL_ITEMS;
                if (-" ".length() < "  ".length()) break;
                return null;
            }
            case 3: {
                wAction = ICPacketPlayerDigging.WAction.DROP_ITEM;
                if (-" ".length() <= "  ".length()) break;
                return null;
            }
            case 4: {
                wAction = ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM;
                if ((" ".length() & ~" ".length()) == 0) break;
                return null;
            }
            case 5: {
                wAction = ICPacketPlayerDigging.WAction.START_DESTROY_BLOCK;
                if (" ".length() > 0) break;
                return null;
            }
            case 6: {
                wAction = ICPacketPlayerDigging.WAction.STOP_DESTROY_BLOCK;
                if (-" ".length() < "   ".length()) break;
                return null;
            }
            case 7: {
                wAction = ICPacketPlayerDigging.WAction.SWAP_HELD_ITEMS;
                if ("   ".length() >= -" ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wAction;
    }

    @NotNull
    public static final CPacketPlayerDigging.Action unwrap(@NotNull ICPacketPlayerDigging.WAction wAction) {
        CPacketPlayerDigging.Action action;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wAction, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$12[wAction.ordinal()]) {
            case 1: {
                action = CPacketPlayerDigging.Action.START_DESTROY_BLOCK;
                if (" ".length() >= (0x38 & (0x38 ^ -" ".length()))) break;
                return null;
            }
            case 2: {
                action = CPacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                if (" ".length() <= 4) break;
                return null;
            }
            case 3: {
                action = CPacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                if (-" ".length() < "  ".length()) break;
                return null;
            }
            case 4: {
                action = CPacketPlayerDigging.Action.DROP_ALL_ITEMS;
                if ("  ".length() > -" ".length()) break;
                return null;
            }
            case 5: {
                action = CPacketPlayerDigging.Action.DROP_ITEM;
                if (4 > " ".length()) break;
                return null;
            }
            case 6: {
                action = CPacketPlayerDigging.Action.RELEASE_USE_ITEM;
                if ((0x41 & (0x41 ^ -" ".length())) == 0) break;
                return null;
            }
            case 7: {
                action = CPacketPlayerDigging.Action.SWAP_HELD_ITEMS;
                if (null == null) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return action;
    }

    @NotNull
    public static final CPacketResourcePackStatus.Action unwrap(@NotNull ICPacketResourcePackStatus.WAction wAction) {
        CPacketResourcePackStatus.Action action;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wAction, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$13[wAction.ordinal()]) {
            case 1: {
                action = CPacketResourcePackStatus.Action.SUCCESSFULLY_LOADED;
                if (null == null) break;
                return null;
            }
            case 2: {
                action = CPacketResourcePackStatus.Action.DECLINED;
                if (0 >= 0) break;
                return null;
            }
            case 3: {
                action = CPacketResourcePackStatus.Action.FAILED_DOWNLOAD;
                if (" ".length() != 4) break;
                return null;
            }
            case 4: {
                action = CPacketResourcePackStatus.Action.ACCEPTED;
                if ("  ".length() >= -" ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return action;
    }

    @NotNull
    public static final CPacketEntityAction.Action unwrap(@NotNull ICPacketEntityAction.WAction wAction) {
        CPacketEntityAction.Action action;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wAction, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$14[wAction.ordinal()]) {
            case 1: {
                action = CPacketEntityAction.Action.START_SNEAKING;
                if (4 >= "   ".length()) break;
                return null;
            }
            case 2: {
                action = CPacketEntityAction.Action.STOP_SNEAKING;
                if (4 > -" ".length()) break;
                return null;
            }
            case 3: {
                action = CPacketEntityAction.Action.STOP_SLEEPING;
                if ("  ".length() <= "   ".length()) break;
                return null;
            }
            case 4: {
                action = CPacketEntityAction.Action.START_SPRINTING;
                if (-4 < 0) break;
                return null;
            }
            case 5: {
                action = CPacketEntityAction.Action.STOP_SPRINTING;
                if ((0x4D & (0x4D ^ -" ".length())) <= "   ".length()) break;
                return null;
            }
            case 6: {
                action = CPacketEntityAction.Action.OPEN_INVENTORY;
                if ("  ".length() != 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return action;
    }

    @NotNull
    public static final EntityEquipmentSlot toEntityEquipmentSlot(int n) {
        EntityEquipmentSlot entityEquipmentSlot;
        int n2 = 0;
        switch (n) {
            case 0: {
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                if (null == null) break;
                return null;
            }
            case 1: {
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                if ("   ".length() >= "  ".length()) break;
                return null;
            }
            case 2: {
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                if ("  ".length() != "   ".length()) break;
                return null;
            }
            case 3: {
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                if (5 > 0) break;
                return null;
            }
            case 4: {
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                if ("   ".length() == "   ".length()) break;
                return null;
            }
            case 5: {
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                if ("   ".length() > 0) break;
                return null;
            }
            default: {
                throw (new IllegalArgumentException("Invalid armorType " + n));
            }
        }
        return entityEquipmentSlot;
    }

    @NotNull
    public static final ClickType toClickType(int n) {
        ClickType clickType;
        int n2 = 0;
        switch (n) {
            case 0: {
                clickType = ClickType.PICKUP;
                if (-"   ".length() <= 0) break;
                return null;
            }
            case 1: {
                clickType = ClickType.QUICK_MOVE;
                if (-"   ".length() < 0) break;
                return null;
            }
            case 2: {
                clickType = ClickType.SWAP;
                if ((0x25 & (0x25 ^ -" ".length())) >= -" ".length()) break;
                return null;
            }
            case 3: {
                clickType = ClickType.CLONE;
                if (" ".length() != "   ".length()) break;
                return null;
            }
            case 4: {
                clickType = ClickType.THROW;
                if (" ".length() >= 0) break;
                return null;
            }
            case 5: {
                clickType = ClickType.QUICK_CRAFT;
                if ("  ".length() != " ".length()) break;
                return null;
            }
            case 6: {
                clickType = ClickType.PICKUP_ALL;
                if (4 != 0) break;
                return null;
            }
            default: {
                throw (new IllegalArgumentException("Invalid mode " + n));
            }
        }
        return clickType;
    }

    public static final int toInt(@NotNull ClickType clickType) {
        int n;
        int n2 = 0;
        Intrinsics.checkParameterIsNotNull(clickType, "$this$toInt");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$15[clickType.ordinal()]) {
            case 1: {
                n = 0;
                if (0 >= 0) break;
                return 0;
            }
            case 2: {
                n = 1;
                if (0 < " ".length()) break;
                return 0;
            }
            case 3: {
                n = 2;
                if (-5 < 0) break;
                return 0x38 & (0x38 ^ -" ".length());
            }
            case 4: {
                n = 3;
                if (4 > -" ".length()) break;
                return 0x15 & (0x15 ^ -" ".length());
            }
            case 5: {
                n = 4;
                if (null == null) break;
                return 0x1C & (0x1C ^ -" ".length());
            }
            case 6: {
                n = 5;
                if ("  ".length() >= "  ".length()) break;
                return 0;
            }
            case 7: {
                n = 6;
                if (0 < "  ".length()) break;
                return 0;
            }
            default: {
                throw (new IllegalArgumentException("Invalid mode " + clickType));
            }
        }
        return n;
    }

    @NotNull
    public static final EnumHand unwrap(@NotNull WEnumHand wEnumHand) {
        EnumHand enumHand;
        int n = 0;
        Intrinsics.checkParameterIsNotNull((Object)wEnumHand, "$this$unwrap");
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$16[wEnumHand.ordinal()]) {
            case 1: {
                enumHand = EnumHand.MAIN_HAND;
                if ("   ".length() != 0) break;
                return null;
            }
            case 2: {
                enumHand = EnumHand.OFF_HAND;
                if (null == null) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return enumHand;
    }
}

