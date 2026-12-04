/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiSlot
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.GuiSlotImpl;
import net.ccbluex.liquidbounce.injection.backend.MinecraftImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\fJ\b\u0010\u000f\u001a\u00020\u0010H\u0014J@\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J(\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0014J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0007H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006!"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/utils/GuiSlotWrapper;", "Lnet/minecraft/client/gui/GuiSlot;", "wrapped", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiSlot;", "mc", "Lnet/ccbluex/liquidbounce/api/minecraft/client/IMinecraft;", "width", "", "height", "topIn", "bottomIn", "slotHeightIn", "(Lnet/ccbluex/liquidbounce/api/util/WrappedGuiSlot;Lnet/ccbluex/liquidbounce/api/minecraft/client/IMinecraft;IIIII)V", "getWrapped", "()Lnet/ccbluex/liquidbounce/api/util/WrappedGuiSlot;", "drawBackground", "", "drawSlot", "slotIndex", "xPos", "yPos", "heightIn", "mouseXIn", "mouseYIn", "partialTicks", "", "elementClicked", "isDoubleClick", "", "mouseX", "mouseY", "getSize", "isSelected", "LiquidBounce"})
public final class GuiSlotWrapper
extends GuiSlot {
    @NotNull
    final private WrappedGuiSlot wrapped;

    protected int func_148127_b() {
        return this.wrapped.getSize();
    }

    protected void func_192637_a(int n, int n2, int n3, int n4, int n5, int n6, float f) {
        this.wrapped.drawSlot(n, n2, n3, -1, n5, n6);
    }

    protected boolean func_148131_a(int n) {
        return this.wrapped.isSelected(n);
    }

    protected void func_148123_a() {
        this.wrapped.drawBackground();
    }

    public void func_148144_a(int n, boolean bl, int n2, int n3) {
        this.wrapped.elementClicked(n, bl, n2, n3);
    }

    @NotNull
    public final WrappedGuiSlot getWrapped() {
        return this.wrapped;
    }

    public GuiSlotWrapper(@NotNull WrappedGuiSlot wrappedGuiSlot, @NotNull IMinecraft iMinecraft, int n, int n2, int n3, int n4, int n5) {
        super(GuiSlotWrapper.recoverySuperPrefix1(wrappedGuiSlot, iMinecraft, n, n2, n3, n4, n5), n, n2, n3, n4, n5);
        this.wrapped = wrappedGuiSlot;
        this.wrapped.setRepresented(new GuiSlotImpl(this));
    }

private static Minecraft recoverySuperPrefix1(WrappedGuiSlot wrappedGuiSlot, IMinecraft iMinecraft, int n, int n2, int n3, int n4, int n5) {
Intrinsics.checkParameterIsNotNull(wrappedGuiSlot, "wrapped");
Intrinsics.checkParameterIsNotNull(iMinecraft, "mc");
IMinecraft iMinecraft2 = iMinecraft;
boolean bl = false;
Minecraft minecraft = ((MinecraftImpl)iMinecraft2).getWrapped();
return minecraft;
}
}

