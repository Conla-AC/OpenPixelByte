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

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/minecraft/entity/player/EnumPlayerModelParts;", "p1", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;", "invoke"})
public final class GameSettingsImpl$modelParts$1
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final GameSettingsImpl$modelParts$1 INSTANCE = new GameSettingsImpl$modelParts$1();

    @NotNull
    public final EnumPlayerModelParts invoke(@NotNull WEnumPlayerModelParts p1) {
        EnumPlayerModelParts enumPlayerModelParts;
        Intrinsics.checkParameterIsNotNull((Object)p1, "p1");
        WEnumPlayerModelParts $this$unwrap$iv = p1;
        boolean $i$f$unwrap = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$1[$this$unwrap$iv.ordinal()]) {
            case 1: {
                enumPlayerModelParts = EnumPlayerModelParts.CAPE;
                if (-"   ".length() <= 0) break;
                return null;
            }
            case 2: {
                enumPlayerModelParts = EnumPlayerModelParts.JACKET;
                if (((0x27 ^ 0xB ^ (0xB0 ^ 0x95)) & (0x2E ^ 0xC ^ (0x9F ^ 0xB4) ^ -" ".length())) == 0) break;
                return null;
            }
            case 3: {
                enumPlayerModelParts = EnumPlayerModelParts.LEFT_SLEEVE;
                if ("   ".length() != 0) break;
                return null;
            }
            case 4: {
                enumPlayerModelParts = EnumPlayerModelParts.RIGHT_SLEEVE;
                if ((0xC ^ 9) != 0) break;
                return null;
            }
            case 5: {
                enumPlayerModelParts = EnumPlayerModelParts.LEFT_PANTS_LEG;
                if (-"   ".length() <= 0) break;
                return null;
            }
            case 6: {
                enumPlayerModelParts = EnumPlayerModelParts.RIGHT_PANTS_LEG;
                if ((57 + 28 - -61 + 52 ^ 191 + 175 - 333 + 162) != 0) break;
                return null;
            }
            case 7: {
                enumPlayerModelParts = EnumPlayerModelParts.HAT;
                if ("   ".length() != "  ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return enumPlayerModelParts;
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(BackendExtentionsKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "unwrap";
    }

    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/WEnumPlayerModelParts;)Lnet/minecraft/entity/player/EnumPlayerModelParts;";
    }

    public GameSettingsImpl$modelParts$1() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.WEnumPlayerModelParts)p0); }
}
