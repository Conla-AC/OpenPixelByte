/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.scoreboard.ScorePlayerTeam
 *  net.minecraft.scoreboard.Team
 *  net.minecraft.util.text.TextFormatting
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.text.TextFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0001H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/TeamImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/ITeam;", "wrapped", "Lnet/minecraft/scoreboard/Team;", "(Lnet/minecraft/scoreboard/Team;)V", "chatFormat", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WEnumChatFormatting;", "getChatFormat", "()Lnet/ccbluex/liquidbounce/api/minecraft/util/WEnumChatFormatting;", "getWrapped", "()Lnet/minecraft/scoreboard/Team;", "equals", "", "other", "", "formatString", "", "name", "isSameTeam", "team", "LiquidBounce"})
public final class TeamImpl
implements ITeam {
    @NotNull
    final private Team wrapped;

    @Override
    @NotNull
    public WEnumChatFormatting getChatFormat() {
        WEnumChatFormatting wEnumChatFormatting;
        Team team = this.wrapped;
        if (team == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.scoreboard.ScorePlayerTeam");
        }
        TextFormatting textFormatting = ((ScorePlayerTeam)team).func_178775_l();
        Intrinsics.checkExpressionValueIsNotNull(textFormatting, "(wrapped as ScorePlayerTeam).color");
        TextFormatting textFormatting2 = textFormatting;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$3[textFormatting2.ordinal()]) {
            case 1: {
                wEnumChatFormatting = WEnumChatFormatting.BLACK;
                if (-" ".length() <= "  ".length()) break;
                return null;
            }
            case 2: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_BLUE;
                if (" ".length() >= " ".length()) break;
                return null;
            }
            case 3: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_GREEN;
                if (null == null) break;
                return null;
            }
            case 4: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_AQUA;
                if (-"  ".length() < 0) break;
                return null;
            }
            case 5: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_RED;
                if ("  ".length() > 0) break;
                return null;
            }
            case 6: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_PURPLE;
                if (null == null) break;
                return null;
            }
            case 7: {
                wEnumChatFormatting = WEnumChatFormatting.GOLD;
                if (null == null) break;
                return null;
            }
            case 8: {
                wEnumChatFormatting = WEnumChatFormatting.GRAY;
                if ((0x4F & (0x4F ^ -" ".length())) == 0) break;
                return null;
            }
            case 9: {
                wEnumChatFormatting = WEnumChatFormatting.DARK_GRAY;
                if (0 == 0) break;
                return null;
            }
            case 10: {
                wEnumChatFormatting = WEnumChatFormatting.BLUE;
                if (4 >= 0) break;
                return null;
            }
            case 11: {
                wEnumChatFormatting = WEnumChatFormatting.GREEN;
                if ("  ".length() >= 0) break;
                return null;
            }
            case 12: {
                wEnumChatFormatting = WEnumChatFormatting.AQUA;
                if ((0x26 & (0x26 ^ -" ".length())) == 0) break;
                return null;
            }
            case 13: {
                wEnumChatFormatting = WEnumChatFormatting.RED;
                if ((0x22 & (0x22 ^ -" ".length())) < "  ".length()) break;
                return null;
            }
            case 14: {
                wEnumChatFormatting = WEnumChatFormatting.LIGHT_PURPLE;
                if ("   ".length() > 0) break;
                return null;
            }
            case 15: {
                wEnumChatFormatting = WEnumChatFormatting.YELLOW;
                if (-" ".length() < (6 ^ "  ".length())) break;
                return null;
            }
            case 16: {
                wEnumChatFormatting = WEnumChatFormatting.WHITE;
                if ("   ".length() != "  ".length()) break;
                return null;
            }
            case 17: {
                wEnumChatFormatting = WEnumChatFormatting.OBFUSCATED;
                if (4 >= "  ".length()) break;
                return null;
            }
            case 18: {
                wEnumChatFormatting = WEnumChatFormatting.BOLD;
                if (null == null) break;
                return null;
            }
            case 19: {
                wEnumChatFormatting = WEnumChatFormatting.STRIKETHROUGH;
                if ("   ".length() > -" ".length()) break;
                return null;
            }
            case 20: {
                wEnumChatFormatting = WEnumChatFormatting.UNDERLINE;
                if (0 >= -" ".length()) break;
                return null;
            }
            case 21: {
                wEnumChatFormatting = WEnumChatFormatting.ITALIC;
                if ((5 & (5 ^ -" ".length())) <= " ".length()) break;
                return null;
            }
            case 22: {
                wEnumChatFormatting = WEnumChatFormatting.RESET;
                if ("   ".length() != 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return wEnumChatFormatting;
    }

    @Override
    @NotNull
    public String formatString(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        String string2 = this.wrapped.func_142053_d(string);
        Intrinsics.checkExpressionValueIsNotNull(string2, "wrapped.formatString(name)");
        return string2;
    }

    @Override
    public boolean isSameTeam(@NotNull ITeam iTeam) {
        Intrinsics.checkParameterIsNotNull(iTeam, "team");
        ITeam iTeam2 = iTeam;
        Team team = this.wrapped;
        boolean bl = false;
        Team team2 = ((TeamImpl)iTeam2).getWrapped();
        return team.func_142054_a(team2);
    }

    public boolean equals(@Nullable Object object) {
        boolean bl;
        if (object instanceof TeamImpl && Intrinsics.areEqual(((TeamImpl)object).wrapped, this.wrapped)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public final Team getWrapped() {
        return this.wrapped;
    }

    public TeamImpl(@NotNull Team team) {
        Intrinsics.checkParameterIsNotNull(team, "wrapped");
        this.wrapped = team;
    }
}

