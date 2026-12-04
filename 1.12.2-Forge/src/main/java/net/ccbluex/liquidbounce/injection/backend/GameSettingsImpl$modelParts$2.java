/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EnumPlayerModelParts
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.entity.player.EnumPlayerModelParts;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;", "p1", "Lnet/minecraft/entity/player/EnumPlayerModelParts;", "invoke"})
public final class GameSettingsImpl$modelParts$2
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final GameSettingsImpl$modelParts$2 INSTANCE = new GameSettingsImpl$modelParts$2();

    @NotNull
    public final WEnumPlayerModelParts invoke(@NotNull EnumPlayerModelParts p1) {
        WEnumPlayerModelParts wEnumPlayerModelParts;
        Intrinsics.checkParameterIsNotNull(p1, "p1");
        EnumPlayerModelParts $this$wrap$iv = p1;
        boolean $i$f$wrap = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$2[$this$wrap$iv.ordinal()]) {
            case 1: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.CAPE;
                if (-" ".length() <= "   ".length()) break;
                return null;
            }
            case 2: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.JACKET;
                if (((0x34 ^ 0x68) & ~(0x4C ^ 0x10)) != "  ".length()) break;
                return null;
            }
            case 3: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_SLEEVE;
                if (" ".length() <= "  ".length()) break;
                return null;
            }
            case 4: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_SLEEVE;
                if (((150 + 128 - 183 + 94 ^ 110 + 90 - 158 + 92) & (0x64 ^ 0xB ^ (0x7C ^ 0x28) ^ -" ".length())) < "   ".length()) break;
                return null;
            }
            case 5: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.LEFT_PANTS_LEG;
                if ("  ".length() >= " ".length()) break;
                return null;
            }
            case 6: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.RIGHT_PANTS_LEG;
                if ("   ".length() != 0) break;
                return null;
            }
            case 7: {
                wEnumPlayerModelParts = WEnumPlayerModelParts.HAT;
                if ("   ".length() <= (0x9C ^ 0x98)) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wEnumPlayerModelParts;
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(BackendExtentionsKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "wrap";
    }

    public final String getSignature() {
        return "wrap(Lnet/minecraft/entity/player/EnumPlayerModelParts;)Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;";
    }

    public GameSettingsImpl$modelParts$2() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.minecraft.entity.player.EnumPlayerModelParts)p0); }
}
