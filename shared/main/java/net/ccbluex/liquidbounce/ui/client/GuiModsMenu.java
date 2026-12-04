/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.special.ClientRichPresence;
import net.ccbluex.liquidbounce.ui.client.GuiScripts;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiModsMenu;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "prevGui", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;)V", "actionPerformed", "", "button", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "changeDisplayState", "buttonId", "", "state", "", "drawScreen", "mouseX", "mouseY", "partialTicks", "", "initGui", "keyTyped", "typedChar", "", "keyCode", "LiquidBounce"})
public final class GuiModsMenu
extends WrappedGuiScreen {
    public final IGuiScreen prevGui;

    @Override
    public void initGui() {
        String string;
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(0, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 48, "Forge Mods"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(1, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 48 + 25, "Scripts"));
        List<IGuiButton> list = this.getRepresentedScreen().getButtonList();
        int n = this.getRepresentedScreen().getWidth() / 2 - 100;
        int n2 = this.getRepresentedScreen().getHeight() / 4 + 48 + 50;
        StringBuilder stringBuilder = new StringBuilder().append("Rich Presence: ");
        if (LiquidBounce.INSTANCE.getClientRichPresence().getShowRichPresenceValue()) {
            string = "\u00a7aON";
            {}
        } else {
            string = "\u00a7cOFF";
        }
        list.add(MinecraftInstance.classProvider.createGuiButton(2, n, n2, stringBuilder.append(string).toString()));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(3, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 48 + 75, "Back"));
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "button");
        int n = iGuiButton.getId();
        if (n == 0) {
            MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.createGuiModList(this.getRepresentedScreen()));
            {}
        } else if (n == 1) {
            MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new GuiScripts(this.getRepresentedScreen())));
            {}
        } else if (n == 2) {
            boolean bl;
            boolean bl2;
            boolean bl3;
            ClientRichPresence clientRichPresence = LiquidBounce.INSTANCE.getClientRichPresence();
            if (!clientRichPresence.getShowRichPresenceValue()) {
                bl3 = true;
                {}
            } else {
                bl3 = false;
            }
            if (!(bl2 = bl3)) {
                clientRichPresence.shutdown();
                this.changeDisplayState(n, bl2);
                bl = false;
                {}
            } else if (bl2) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                ThreadsKt.thread$default(false, false, null, null, 0, new net.ccbluex.liquidbounce.ui.client.GuiModsMenu$actionPerformed$Recovered1(booleanRef, clientRichPresence), 31, null);
                this.changeDisplayState(n, booleanRef.element);
                bl = booleanRef.element;
                {}
            } else {
                throw new NoWhenBranchMatchedException();
            }
            clientRichPresence.setShowRichPresenceValue(bl);
            {}
        } else if (n == 3) {
            MinecraftInstance.mc.displayGuiScreen(this.prevGui);
            {}
        }
    }

    public final void changeDisplayState(int n, boolean bl) {
        String string;
        IGuiButton iGuiButton = this.getRepresentedScreen().getButtonList().get(n);
        String string2 = iGuiButton.getDisplayString();
        boolean bl2 = bl;
        if (!bl2) {
            string = StringsKt.replace$default(string2, "\u00a7aON", "\u00a7cOFF", false, 4, null);
            {}
        } else if (bl2) {
            string = StringsKt.replace$default(string2, "\u00a7cOFF", "\u00a7aON", false, 4, null);
            {}
        } else {
            throw new NoWhenBranchMatchedException();
        }
        iGuiButton.setDisplayString(string);
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        this.getRepresentedScreen().drawBackground(0);
        Fonts.fontBold180.drawCenteredString("Mods", (float)this.getRepresentedScreen().getWidth() / 2.0f, (float)this.getRepresentedScreen().getHeight() / 8.0f + 5.0f, 4673984, true);
        super.drawScreen(n, n2, f);
    }

    @Override
    public void keyTyped(char c, int n) {
        try {
        if (1 == n) {
            MinecraftInstance.mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(c, n);
    
        } catch (Throwable recoveryFailure) {
            throw GuiModsMenu.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public GuiModsMenu(@NotNull IGuiScreen iGuiScreen) {
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "prevGui");
        this.prevGui = iGuiScreen;
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

