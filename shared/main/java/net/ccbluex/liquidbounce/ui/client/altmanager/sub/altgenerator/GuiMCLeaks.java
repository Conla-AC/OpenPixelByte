/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.input.Keyboard
 */
package net.ccbluex.liquidbounce.ui.client.altmanager.sub.altgenerator;

import com.thealtening.AltService;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.altmanager.GuiAltManager;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.MiscUtils;
import net.mcleaks.Callback;
import net.mcleaks.MCLeaks;
import net.mcleaks.RedeemResponse;
import net.mcleaks.Session;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J \u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/altmanager/sub/altgenerator/GuiMCLeaks;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "prevGui", "Lnet/ccbluex/liquidbounce/ui/client/altmanager/GuiAltManager;", "(Lnet/ccbluex/liquidbounce/ui/client/altmanager/GuiAltManager;)V", "status", "", "tokenField", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiTextField;", "actionPerformed", "", "button", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "initGui", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "onGuiClosed", "updateScreen", "LiquidBounce"})
public final class GuiMCLeaks
extends WrappedGuiScreen {
    public IGuiTextField tokenField;
    public String status;
    public final GuiAltManager prevGui;

    @Override
    public void updateScreen() {
        IGuiTextField iGuiTextField = this.tokenField;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
        }
        iGuiTextField.updateCursorCounter();
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents((boolean)true);
        if (MCLeaks.isAltActive()) {
            StringBuilder stringBuilder = new StringBuilder().append("\u00a7aToken active. Using \u00a79");
            Session session = MCLeaks.getSession();
            Intrinsics.checkExpressionValueIsNotNull(session, "MCLeaks.getSession()");
            this.status = stringBuilder.append(session.getUsername()).append("\u00a7a to login!").toString();
        }
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(1, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 65, 200, 20, "Login"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(2, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() - 54, 98, 20, "Get Token"));
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(3, this.getRepresentedScreen().getWidth() / 2 + 2, this.getRepresentedScreen().getHeight() - 54, 98, 20, "Back"));
        IFontRenderer iFontRenderer = Fonts.font40;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.font40");
        IGuiTextField iGuiTextField = this.tokenField = MinecraftInstance.classProvider.createGuiTextField(0, iFontRenderer, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 40, 200, 20);
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
        }
        iGuiTextField.setFocused(true);
        IGuiTextField iGuiTextField2 = this.tokenField;
        if (iGuiTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
        }
        iGuiTextField2.setMaxStringLength(16);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    @Override
    public void actionPerformed(final @NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "button");
        if (!iGuiButton.getEnabled()) {
            return;
        }
        switch (iGuiButton.getId()) {
            case 1: {
                IGuiTextField iGuiTextField = this.tokenField;
                if (iGuiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                }
                if (iGuiTextField.getText().length() != 16) {
                    this.status = "\u00a7cThe token has to be 16 characters long!";
                    return;
                }
                iGuiButton.setEnabled(false);
                iGuiButton.setDisplayString("Please wait ...");
                IGuiTextField iGuiTextField2 = this.tokenField;
                if (iGuiTextField2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                }
                MCLeaks.redeem(iGuiTextField2.getText(), new Callback<Object>(){

                    @Override
                    public final void done(Object object) {
                        if (object instanceof String) {
                            status = "\u00a7c" + object;
                            iGuiButton.setEnabled(true);
                            iGuiButton.setDisplayString("Login");
                            return;
                        }
                        Object object2 = object;
                        if (object2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type net.mcleaks.RedeemResponse");
                        }
                        RedeemResponse redeemResponse = (RedeemResponse)object2;
                        MCLeaks.refresh(new Session(redeemResponse.getUsername(), redeemResponse.getToken()));
                        try {
                            GuiAltManager.altService.switchService(AltService.EnumAltService.MOJANG);
                        }
                        catch (Exception exception) {
                            ClientUtils.getLogger().error("Failed to change alt service to Mojang.", (Throwable)exception);
                        }
                        {}
                        status = "\u00a7aYour token was redeemed successfully!";
                        iGuiButton.setEnabled(true);
                        iGuiButton.setDisplayString("Login");
                        ((GuiMCLeaks)GuiMCLeaks.this).prevGui.status = status;
                        MinecraftInstance.mc.displayGuiScreen(prevGui.getRepresentedScreen());
                    }
                });
                if (0 > -" ".length()) break;
                return;
            }
            case 2: {
                MiscUtils.showURL("https://mcleaks.net/");
                if (-" ".length() < 0) break;
                return;
            }
            case 3: {
                MinecraftInstance.mc.displayGuiScreen(this.prevGui.getRepresentedScreen());
                if ("   ".length() != 0) break;
                return;
            }
        }
    }

    @Override
    public void keyTyped(char c, int n) {
        switch (n) {
            case 1: {
                MinecraftInstance.mc.displayGuiScreen(this.prevGui.getRepresentedScreen());
                if ((0x27 & (0x27 ^ -" ".length())) == 0) break;
                return;
            }
            case 15: {
                boolean bl;
                IGuiTextField iGuiTextField = this.tokenField;
                if (iGuiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                }
                IGuiTextField iGuiTextField2 = this.tokenField;
                if (iGuiTextField2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                }
                if (!iGuiTextField2.isFocused()) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                iGuiTextField.setFocused(bl);
                if (-" ".length() <= 0) break;
                return;
            }
            case 28: 
            case 156: {
                this.actionPerformed(this.getRepresentedScreen().getButtonList().get(1));
                if (" ".length() < 4) break;
                return;
            }
            default: {
                IGuiTextField iGuiTextField = this.tokenField;
                if (iGuiTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tokenField");
                }
                iGuiTextField.textboxKeyTyped(c, n);
            }
        }
    }

    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        super.mouseClicked(n, n2, n3);
        IGuiTextField iGuiTextField = this.tokenField;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
        }
        iGuiTextField.mouseClicked(n, n2, n3);
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        this.getRepresentedScreen().drawBackground(0);
        RenderUtils.drawRect(30.0f, 30.0f, (float)this.getRepresentedScreen().getWidth() - 30.0f, (float)this.getRepresentedScreen().getHeight() - 30.0f, Integer.MIN_VALUE);
        Fonts.font40.drawCenteredString("MCLeaks", (float)this.getRepresentedScreen().getWidth() / 2.0f, 6.0f, 0xFFFFFF);
        Fonts.font40.drawString("Token:", (float)this.getRepresentedScreen().getWidth() / 2.0f - 100.0f, (float)this.getRepresentedScreen().getHeight() / 4.0f + 30.0f, 0xA0A0A0);
        String string = this.status;
        if (string != null) {
            Fonts.font40.drawCenteredString(string, (float)this.getRepresentedScreen().getWidth() / 2.0f, 18.0f, 0xFFFFFF);
        }
        IGuiTextField iGuiTextField = this.tokenField;
        if (iGuiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenField");
        }
        iGuiTextField.drawTextBox();
        super.drawScreen(n, n2, f);
    }

    public GuiMCLeaks(@NotNull GuiAltManager guiAltManager) {
        Intrinsics.checkParameterIsNotNull(guiAltManager, "prevGui");
        this.prevGui = guiAltManager;
    }

    public static java.lang.String access$getStatus$p(net.ccbluex.liquidbounce.ui.client.altmanager.sub.altgenerator.GuiMCLeaks arg0) {
        return arg0.status;
    }
}

