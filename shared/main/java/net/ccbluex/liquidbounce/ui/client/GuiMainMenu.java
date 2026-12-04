/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.client.GuiBackground;
import net.ccbluex.liquidbounce.ui.client.GuiContributors;
import net.ccbluex.liquidbounce.ui.client.GuiModsMenu;
import net.ccbluex.liquidbounce.ui.client.GuiServerStatus;
import net.ccbluex.liquidbounce.ui.client.altmanager.GuiAltManager;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiMainMenu;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "()V", "actionPerformed", "", "button", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "initGui", "LiquidBounce"})
public final class GuiMainMenu
extends WrappedGuiScreen {
    @Override
    public void initGui() {
        int n = this.getRepresentedScreen().getHeight() / 4 + 48;
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(100, this.getRepresentedScreen().getWidth() / 2 - 100, n + 24, 98, 20, "AltManager"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(103, this.getRepresentedScreen().getWidth() / 2 + 2, n + 24, 98, 20, "Mods"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(101, this.getRepresentedScreen().getWidth() / 2 - 100, n + 48, 98, 20, "Server Status"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(102, this.getRepresentedScreen().getWidth() / 2 + 2, n + 48, 98, 20, "Background"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(1, this.getRepresentedScreen().getWidth() / 2 - 100, n, 98, 20, MinecraftInstance.functions.formatI18n("menu.singleplayer", new String[0])));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(2, this.getRepresentedScreen().getWidth() / 2 + 2, n, 98, 20, MinecraftInstance.functions.formatI18n("menu.multiplayer", new String[0])));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(108, this.getRepresentedScreen().getWidth() / 2 - 100, n + 72, "Contributors"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(0, this.getRepresentedScreen().getWidth() / 2 - 100, n + 96, 98, 20, MinecraftInstance.functions.formatI18n("menu.options", new String[0])));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(4, this.getRepresentedScreen().getWidth() / 2 + 2, n + 96, 98, 20, MinecraftInstance.functions.formatI18n("menu.quit", new String[0])));
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        this.getRepresentedScreen().drawBackground(0);
        this.getRepresentedScreen().superDrawScreen(n, n2, f);
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "button");
        switch (iGuiButton.getId()) {
            case 0: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.createGuiOptions(this.getRepresentedScreen(), MinecraftInstance.mc.getGameSettings()));
                if (-"   ".length() <= 0) break;
                return;
            }
            case 1: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.createGuiSelectWorld(this.getRepresentedScreen()));
                if (4 >= "  ".length()) break;
                return;
            }
            case 2: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.createGuiMultiplayer(this.getRepresentedScreen()));
                if (-" ".length() <= -" ".length()) break;
                return;
            }
            case 4: {
                MinecraftInstance.mc.shutdown();
                if (null == null) break;
                return;
            }
            case 100: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new GuiAltManager(this.getRepresentedScreen())));
                if (4 != " ".length()) break;
                return;
            }
            case 101: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new GuiServerStatus(this.getRepresentedScreen())));
                if (" ".length() > 0) break;
                return;
            }
            case 102: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new GuiBackground(this.getRepresentedScreen())));
                if (" ".length() == " ".length()) break;
                return;
            }
            case 103: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new GuiModsMenu(this.getRepresentedScreen())));
                if ("  ".length() == "  ".length()) break;
                return;
            }
            case 108: {
                MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new GuiContributors(this.getRepresentedScreen())));
                if ((0x42 & (0x42 ^ -" ".length())) < "  ".length()) break;
                return;
            }
        }
    }
}

