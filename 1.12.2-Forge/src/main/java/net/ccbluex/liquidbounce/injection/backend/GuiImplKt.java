/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Gui
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGui;
import net.ccbluex.liquidbounce.injection.backend.GuiImpl;
import net.minecraft.client.gui.Gui;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/client/gui/Gui;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGui;", "wrap", "LiquidBounce"})
public final class GuiImplKt {
    @NotNull
    public static final Gui unwrap(@NotNull IGui iGui) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iGui, "$this$unwrap");
        return ((GuiImpl)iGui).getWrapped();
    }

    @NotNull
    public static final IGui wrap(@NotNull Gui gui) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(gui, "$this$wrap");
        return new GuiImpl<Gui>(gui);
    }
}

