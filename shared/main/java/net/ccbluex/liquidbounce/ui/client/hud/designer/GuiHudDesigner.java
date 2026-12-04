/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.ccbluex.liquidbounce.ui.client.hud.designer;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.designer.EditorPanel;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J \u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0016J \u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/designer/GuiHudDesigner;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "()V", "buttonAction", "", "editorPanel", "Lnet/ccbluex/liquidbounce/ui/client/hud/designer/EditorPanel;", "selectedElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "getSelectedElement", "()Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "setSelectedElement", "(Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;)V", "drawScreen", "", "mouseX", "", "mouseY", "partialTicks", "", "initGui", "keyTyped", "typedChar", "", "keyCode", "mouseClicked", "mouseButton", "mouseReleased", "state", "onGuiClosed", "LiquidBounce"})
public final class GuiHudDesigner
extends WrappedGuiScreen {
    public EditorPanel editorPanel = new EditorPanel(this, 2, 2);
    @Nullable
    public Element selectedElement;
    public boolean buttonAction;

    @Nullable
    public final Element getSelectedElement() {
        return this.selectedElement;
    }

    public final void setSelectedElement(@Nullable Element element) {
        this.selectedElement = element;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents((boolean)true);
        this.editorPanel = new EditorPanel(this, this.getRepresentedScreen().getWidth() / 2, this.getRepresentedScreen().getHeight() / 2);
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        LiquidBounce.INSTANCE.getHud().render(true);
        LiquidBounce.INSTANCE.getHud().handleMouseMove(n, n2);
        if (!CollectionsKt.contains((Iterable)LiquidBounce.INSTANCE.getHud().getElements(), this.selectedElement)) {
            this.selectedElement = null;
        }
        int n3 = Mouse.getDWheel();
        this.editorPanel.drawPanel(n, n2, n3);
        if (n3 != 0) {
            for (Element element : LiquidBounce.INSTANCE.getHud().getElements()) {
                if (element.isInBorder((double)((float)n / element.getScale()) - element.getRenderX(), (double)((float)n2 / element.getScale()) - element.getRenderY())) {
                    float f2;
                    float f3 = element.getScale();
                    if (n3 > 0) {
                        f2 = 0.05f;
                        {}
                    } else {
                        f2 = -0.05f;
                    }
                    element.setScale(f3 + f2);
                    if (" ".length() != 0) break;
                    return;
                }
                if ((0x2D & (0x2D ^ -" ".length())) == (0x1C & (0x1C ^ -" ".length()))) continue;
                return;
            }
        }
    }

    @Override
    public void mouseClicked(int n, int n2, int n3) {
        block8: {
            block7: {
                this.getRepresentedScreen().superMouseClicked(n, n2, n3);
                if (this.buttonAction) {
                    this.buttonAction = false;
                    return;
                }
                LiquidBounce.INSTANCE.getHud().handleMouseClick(n, n2, n3);
                if (n < this.editorPanel.getX() || n > this.editorPanel.getX() + this.editorPanel.getWidth() || n2 < this.editorPanel.getY()) break block7;
                int n4 = this.editorPanel.getRealHeight();
                int n5 = 200;
                int n6 = this.editorPanel.getY();
                int n7 = n2;
                boolean bl = false;
                int n8 = Math.min(n4, n5);
                if (n7 <= n6 + n8) break block8;
            }
            this.selectedElement = null;
            this.editorPanel.setCreate(false);
        }
        if (n3 == 0) {
            for (Element element : LiquidBounce.INSTANCE.getHud().getElements()) {
                if (element.isInBorder((double)((float)n / element.getScale()) - element.getRenderX(), (double)((float)n2 / element.getScale()) - element.getRenderY())) {
                    this.selectedElement = element;
                    if ((0x4A & (0x4A ^ -" ".length())) < " ".length()) break;
                    return;
                }
                if (null == null) continue;
                return;
            }
        }
    }

    @Override
    public void mouseReleased(int n, int n2, int n3) {
        this.getRepresentedScreen().superMouseReleased(n, n2, n3);
        LiquidBounce.INSTANCE.getHud().handleMouseReleased();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
        LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().hudConfig);
        super.onGuiClosed();
    }

    @Override
    public void keyTyped(char c, int n) {
        try {
        switch (n) {
            case 211: {
                if (211 != n || this.selectedElement == null) break;
                HUD hUD = LiquidBounce.INSTANCE.getHud();
                Element element = this.selectedElement;
                if (element == null) {
                    Intrinsics.throwNpe();
                }
                hUD.removeElement(element);
                if ("   ".length() >= 0) break;
                return;
            }
            case 1: {
                this.selectedElement = null;
                this.editorPanel.setCreate(false);
                if (null == null) break;
                return;
            }
            default: {
                LiquidBounce.INSTANCE.getHud().handleKey(c, n);
            }
        }
        super.keyTyped(c, n);
    
        } catch (Throwable recoveryFailure) {
            throw GuiHudDesigner.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

