/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.scoreboard.Team
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.injection.backend.TeamImpl;
import net.minecraft.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/scoreboard/Team;", "Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/ITeam;", "wrap", "LiquidBounce"})
public final class TeamImplKt {
    @NotNull
    public static final Team unwrap(@NotNull ITeam iTeam) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iTeam, "$this$unwrap");
        return ((TeamImpl)iTeam).getWrapped();
    }

    @NotNull
    public static final ITeam wrap(@NotNull Team team) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(team, "$this$wrap");
        return new TeamImpl(team);
    }
}

