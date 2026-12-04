/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.injection.backend.GuiButtonImpl;
import net.ccbluex.liquidbounce.injection.backend.GuiButtonImplKt;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\b\u0006"}, d2={"<anonymous>", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "T", "Lnet/minecraft/client/gui/GuiScreen;", "p1", "Lnet/minecraft/client/gui/GuiButton;", "invoke"})
public final class GuiScreenImpl$buttonList$2
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final GuiScreenImpl$buttonList$2 INSTANCE = new GuiScreenImpl$buttonList$2();

    @NotNull
    public final IGuiButton invoke(@NotNull GuiButton p1) {
        Intrinsics.checkParameterIsNotNull(p1, "p1");
        GuiButton $this$wrap$iv = p1;
        boolean $i$f$wrap = false;
        return new GuiButtonImpl($this$wrap$iv);
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(GuiButtonImplKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "wrap";
    }

    public final String getSignature() {
        return "wrap(Lnet/minecraft/client/gui/GuiButton;)Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;";
    }

    public GuiScreenImpl$buttonList$2() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.minecraft.client.gui.GuiButton)p0); }
}
