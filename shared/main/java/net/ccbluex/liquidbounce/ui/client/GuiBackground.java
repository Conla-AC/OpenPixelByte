/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.util.List;
import javax.imageio.ImageIO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.ITextureManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.MiscUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016J \u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiBackground;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "prevGui", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;)V", "enabledButton", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "particlesButton", "getPrevGui", "()Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "actionPerformed", "", "button", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "initGui", "keyTyped", "typedChar", "", "keyCode", "Companion", "LiquidBounce"})
public final class GuiBackground
extends WrappedGuiScreen {
    public IGuiButton enabledButton;
    public IGuiButton particlesButton;
    @NotNull
    public final IGuiScreen prevGui;
    public static boolean enabled;
    public static boolean particles;
    public static final Companion Companion;

    @Override
    public void initGui() {
        String string;
        String string2;
        int n = this.getRepresentedScreen().getWidth() / 2 - 100;
        int n2 = this.getRepresentedScreen().getHeight() / 4 + 35;
        StringBuilder stringBuilder = new StringBuilder().append("Enabled (");
        if (enabled) {
            string2 = "On";
            {}
        } else {
            string2 = "Off";
        }
        this.enabledButton = MinecraftInstance.classProvider.createGuiButton(1, n, n2, stringBuilder.append(string2).append(')').toString());
        List<IGuiButton> list = this.getRepresentedScreen().getButtonList();
        IGuiButton iGuiButton = this.enabledButton;
        if (iGuiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enabledButton");
        }
        list.add(iGuiButton);
        int n3 = this.getRepresentedScreen().getWidth() / 2 - 100;
        int n4 = this.getRepresentedScreen().getHeight() / 4 + 50 + 25;
        StringBuilder stringBuilder2 = new StringBuilder().append("Particles (");
        if (particles) {
            string = "On";
            {}
        } else {
            string = "Off";
        }
        this.particlesButton = MinecraftInstance.classProvider.createGuiButton(2, n3, n4, stringBuilder2.append(string).append(')').toString());
        List<IGuiButton> list2 = this.getRepresentedScreen().getButtonList();
        IGuiButton iGuiButton2 = this.particlesButton;
        if (iGuiButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("particlesButton");
        }
        list2.add(iGuiButton2);
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(3, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 50 + 50, 98, 20, "Change wallpaper"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(4, this.getRepresentedScreen().getWidth() / 2 + 2, this.getRepresentedScreen().getHeight() / 4 + 50 + 50, 98, 20, "Reset wallpaper"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(0, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 55 + 100 + 5, "Back"));
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "button");
        switch (iGuiButton.getId()) {
            case 1: {
                String string;
                boolean bl;
                if (!enabled) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                enabled = bl;
                IGuiButton iGuiButton2 = this.enabledButton;
                if (iGuiButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enabledButton");
                }
                StringBuilder stringBuilder = new StringBuilder().append("Enabled (");
                if (enabled) {
                    string = "On";
                    {}
                } else {
                    string = "Off";
                }
                iGuiButton2.setDisplayString(stringBuilder.append(string).append(')').toString());
                if ("   ".length() < 4) break;
                return;
            }
            case 2: {
                String string;
                boolean bl;
                if (!particles) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                particles = bl;
                IGuiButton iGuiButton3 = this.particlesButton;
                if (iGuiButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("particlesButton");
                }
                StringBuilder stringBuilder = new StringBuilder().append("Particles (");
                if (particles) {
                    string = "On";
                    {}
                } else {
                    string = "Off";
                }
                iGuiButton3.setDisplayString(stringBuilder.append(string).append(')').toString());
                if (null == null) break;
                return;
            }
            case 3: {
                File file = MiscUtils.openFileChooser();
                if (file != null) {
                    {}
                } else {
                    return;
                }
                File file2 = file;
                if (file2.isDirectory()) {
                    return;
                }
                try {
                    Files.copy(file2.toPath(), new FileOutputStream(LiquidBounce.INSTANCE.getFileManager().backgroundFile));
                    BufferedImage bufferedImage = ImageIO.read(new FileInputStream(LiquidBounce.INSTANCE.getFileManager().backgroundFile));
                    IResourceLocation iResourceLocation = MinecraftInstance.classProvider.createResourceLocation("liquidbounce//background.png");
                    LiquidBounce.INSTANCE.setBackground(iResourceLocation);
                    ITextureManager iTextureManager = MinecraftInstance.mc.getTextureManager();
                    BufferedImage bufferedImage2 = bufferedImage;
                    Intrinsics.checkExpressionValueIsNotNull(bufferedImage2, "image");
                    iTextureManager.loadTexture(iResourceLocation, MinecraftInstance.classProvider.createDynamicTexture(bufferedImage2));
                    if (4 != 0) break;
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    MiscUtils.showErrorPopup("Error", "Exception class: " + exception.getClass().getName() + "\nMessage: " + exception.getMessage());
                    LiquidBounce.INSTANCE.getFileManager().backgroundFile.delete();
                    if (4 != 0) break;
                    return;
                }
            }
            case 4: {
                LiquidBounce.INSTANCE.setBackground(null);
                LiquidBounce.INSTANCE.getFileManager().backgroundFile.delete();
                if (4 <= 4) break;
                return;
            }
            case 0: {
                MinecraftInstance.mc.displayGuiScreen(this.prevGui);
                if ("  ".length() >= 0) break;
                return;
            }
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        this.getRepresentedScreen().drawBackground(0);
        Fonts.fontBold180.drawCenteredString("Background", (float)this.getRepresentedScreen().getWidth() / 2.0f, (float)this.getRepresentedScreen().getHeight() / 8.0f + 5.0f, 4673984, true);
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
            throw GuiBackground.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    @NotNull
    public final IGuiScreen getPrevGui() {
        return this.prevGui;
    }

    public GuiBackground(@NotNull IGuiScreen iGuiScreen) {
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "prevGui");
        this.prevGui = iGuiScreen;
    }

    static {
        Companion = new Companion(null);
        enabled = true;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiBackground$Companion;", "", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "particles", "getParticles", "setParticles", "LiquidBounce"})
    public static final class Companion {
        public final boolean getEnabled() {
            return enabled;
        }

        public final void setEnabled(boolean bl) {
            enabled = bl;
        }

        public final boolean getParticles() {
            return particles;
        }

        public final void setParticles(boolean bl) {
            particles = bl;
        }

        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

