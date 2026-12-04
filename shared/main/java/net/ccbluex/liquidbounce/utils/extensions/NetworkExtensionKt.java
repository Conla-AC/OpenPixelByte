/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.utils.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"getFullName", "", "Lnet/ccbluex/liquidbounce/api/minecraft/client/network/INetworkPlayerInfo;", "LiquidBounce"})
public final class NetworkExtensionKt {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @NotNull
    public static final String getFullName(@NotNull INetworkPlayerInfo iNetworkPlayerInfo) {
        Intrinsics.checkParameterIsNotNull(iNetworkPlayerInfo, "$this$getFullName");
        if (iNetworkPlayerInfo.getDisplayName() != null) {
            IIChatComponent iIChatComponent = iNetworkPlayerInfo.getDisplayName();
            if (iIChatComponent != null) return iIChatComponent.getFormattedText();
            Intrinsics.throwNpe();
            return iIChatComponent.getFormattedText();
        }
        ITeam iTeam = iNetworkPlayerInfo.getPlayerTeam();
        String string = iNetworkPlayerInfo.getGameProfile().getName();
        String formattedName = null;
        if (iTeam != null) {
            String string2 = string;
            Intrinsics.checkExpressionValueIsNotNull(string2, "name");
            if ((formattedName = iTeam.formatString(string2)) != null) {
                if ("   ".length() != 0) return formattedName;
                return null;
            }
        }
        String string3 = string;
        formattedName = string3;
        Intrinsics.checkExpressionValueIsNotNull(string3, "name");
        return formattedName;
    }
}

