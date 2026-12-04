/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Metadata;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.FadeState;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3)
public final class Notification$WhenMappings {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;

    static {
        $EnumSwitchMapping$0 = new int[FadeState.values().length];
        Notification$WhenMappings.$EnumSwitchMapping$0[FadeState.IN.ordinal()] = 1;
        Notification$WhenMappings.$EnumSwitchMapping$0[FadeState.STAY.ordinal()] = 2;
        Notification$WhenMappings.$EnumSwitchMapping$0[FadeState.OUT.ordinal()] = 3;
        Notification$WhenMappings.$EnumSwitchMapping$0[FadeState.END.ordinal()] = 4;
        $EnumSwitchMapping$1 = new int[FadeState.values().length];
        Notification$WhenMappings.$EnumSwitchMapping$1[FadeState.IN.ordinal()] = 1;
        Notification$WhenMappings.$EnumSwitchMapping$1[FadeState.STAY.ordinal()] = 2;
        Notification$WhenMappings.$EnumSwitchMapping$1[FadeState.OUT.ordinal()] = 3;
        $EnumSwitchMapping$2 = new int[FadeState.values().length];
        Notification$WhenMappings.$EnumSwitchMapping$2[FadeState.IN.ordinal()] = 1;
        Notification$WhenMappings.$EnumSwitchMapping$2[FadeState.STAY.ordinal()] = 2;
        Notification$WhenMappings.$EnumSwitchMapping$2[FadeState.OUT.ordinal()] = 3;
    }
}

