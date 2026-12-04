/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import com.google.common.base.Predicate;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "", "input", "Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/IScore;", "apply"})
public final class ScoreboardElement$drawElement$Recovered1
implements com.google.common.base.Predicate {

    public static final ScoreboardElement$drawElement$Recovered1 INSTANCE = new ScoreboardElement$drawElement$Recovered1();

    public final boolean apply(@Nullable IScore input) {
        boolean bl;
        String string;
        IScore iScore = input;
        if (iScore != null) {
            string = iScore.getPlayerName();
            {}
        } else {
            string = null;
        }
        if (string != null && !StringsKt.startsWith$default(input.getPlayerName(), "#", false, 2, null)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public ScoreboardElement$drawElement$Recovered1() { super(); }
    public boolean apply(Object p0) { return this.apply((net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore)p0); }
}
