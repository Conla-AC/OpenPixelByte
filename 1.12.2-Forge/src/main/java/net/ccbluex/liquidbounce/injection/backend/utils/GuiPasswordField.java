/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiTextField
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/utils/GuiPasswordField;", "Lnet/minecraft/client/gui/GuiTextField;", "componentId", "", "fontrendererObj", "Lnet/minecraft/client/gui/FontRenderer;", "x", "y", "par5Width", "par6Height", "(ILnet/minecraft/client/gui/FontRenderer;IIII)V", "drawTextBox", "", "LiquidBounce"})
public final class GuiPasswordField
extends GuiTextField {
    public void func_146194_f() {
        String string = this.func_146179_b();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.func_146179_b();
        Intrinsics.checkExpressionValueIsNotNull(string2, "text");
        int n = ((CharSequence)string2).length();
        for (int i = 0; i < n; ++i) {
            stringBuilder.append('*');
            if (-" ".length() >= -" ".length()) continue;
            return;
        }
        this.func_146180_a(stringBuilder.toString());
        super.func_146194_f();
        this.func_146180_a(string);
    }

    public GuiPasswordField(int n, @NotNull FontRenderer fontRenderer, int n2, int n3, int n4, int n5) {
        super(recoveryCheckedConstructor1(n, fontRenderer), fontRenderer, n2, n3, n4, n5);
    }

    private static int recoveryCheckedConstructor1(int result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "fontrendererObj");
        return result;
    }
}

