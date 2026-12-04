/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  org.lwjgl.input.Mouse
 */
package net.ccbluex.liquidbounce.ui.client.clickgui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.clickgui.Panel;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.Element;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.style.Style;
import net.ccbluex.liquidbounce.ui.client.clickgui.style.styles.SlowlyStyle;
import net.ccbluex.liquidbounce.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.liquidbounce.ui.font.AWTFontRenderer;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.render.EaseUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.input.Mouse;

public class ClickGui
extends WrappedGuiScreen {
    public final List<Panel> panels = new ArrayList<Panel>();
    public final IResourceLocation hudIcon = classProvider.createResourceLocation("liquidbounce/custom_hud_icon.png");
    public Style style = new SlowlyStyle();
    public Panel clickedPanel;
    public int mouseX;
    public int mouseY;
    public int scroll;
    public double slide;
    public double progress = 0.0;

    public ClickGui() {
        int n = 100;
        int n2 = 18;
        int n3 = 5;
        for (final ModuleCategory moduleCategory : ModuleCategory.values()) {
            this.panels.add(new ClickGui$RecoveredAnonymous2(this, moduleCategory.getDisplayName(), 100, n3, 100, 18, false, moduleCategory));
            n3 += 20;
            if (-"   ".length() < 0) continue;
            throw null;
        }
        this.panels.add(new ClickGui$RecoveredAnonymous1(this, "Targets", 100, n3 += 20, 100, 18, false));
    }

    @Override
    public void initGui() {
        this.progress = 0.0;
        this.slide = 0.0;
        super.initGui();
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        if (ClickGui.YyOmhmBBypbwkh(this.progress, 1.0) < 0) {
            this.progress += 0.1 * (double)(1.0f - f);
            {}
        } else {
            this.progress = 1.0;
        }
        String string = ((String)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).animationValue.get()).toLowerCase();
        int n3 = -1;
        switch (string) {
            case "slidebounce": {
                
                n3 = 0;
                {break;}
                
            }
            case "zoombounce": {
                
                n3 = 1;
                {break;}
                
            }
            case "slide": {
                
                n3 = 2;
                {break;}
                
            }
            case "zoom": {
                
                n3 = 3;
                {break;}
                
            }
            case "azura": {
                
                n3 = 4;
                {break;}
                
            }
            case "none": {
                
                n3 = 5;
            }
        }
        switch (n3) {
            case 0: 
            case 1: {
                this.slide = EaseUtils.easeOutBack(this.progress);
                if (null == null) break;
                return;
            }
            case 2: 
            case 3: 
            case 4: {
                this.slide = EaseUtils.easeOutQuart(this.progress);
                if (0 != 4) break;
                return;
            }
            case 5: {
                this.slide = 1.0;
            }
        }
        if (Mouse.isButtonDown(0) && n >= 5 && n <= 50 && n2 <= this.representedScreen.getHeight() - 5 && n2 >= this.representedScreen.getHeight() - 50) {
            mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiHudDesigner()));
        }
        AWTFontRenderer.Companion.setAssumeNonVolatile(true);
        double d = ((Float)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).scaleValue.get()).floatValue();
        GlStateManager.func_179109_b(0.0f, (float)this.scroll, 0.0f);
        n2 -= this.scroll;
        n = (int)((double)n / d);
        n2 = (int)((double)n2 / d);
        this.mouseX = n;
        this.mouseY = n2;
        switch ((String)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).backgroundValue.get()) {
            case "Default": {
                this.representedScreen.drawDefaultBackground();
                ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
                RenderUtils.drawRect(0, scaledResolution.func_78328_b(), scaledResolution.func_78326_a(), scaledResolution.func_78328_b() - this.scroll, -804253680);
            }
        }
        GlStateManager.func_179109_b(0.0f, (float)-this.scroll, 0.0f);
        GlStateManager.func_179118_c();
        RenderUtils.drawImage(this.hudIcon, 9, this.representedScreen.getHeight() - 41, 32, 32);
        GlStateManager.func_179141_d();
        GlStateManager.func_179109_b(0.0f, (float)this.scroll, 0.0f);
        String iterator2 = ((String)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).animationValue.get()).toLowerCase();
        int n4 = -1;
        switch (((String)((Object)iterator2)).hashCode()) {
            case 93332107: {
                if (!((String)((Object)iterator2)).equals("azura")) break;
                n4 = 0;
                if (" ".length() > -" ".length()) break;
                return;
            }
            case 109526449: {
                if (!((String)((Object)iterator2)).equals("slide")) break;
                n4 = 1;
                if ((0x62 & (0x62 ^ -" ".length())) == 0) break;
                return;
            }
            case -501060743: {
                if (!((String)((Object)iterator2)).equals("slidebounce")) break;
                n4 = 2;
                if (4 != 0) break;
                return;
            }
            case 3744723: {
                if (!((String)((Object)iterator2)).equals("zoom")) break;
                n4 = 3;
                if (" ".length() > (0x3A & (0x3A ^ -" ".length()))) break;
                return;
            }
            case -219959269: {
                if (!((String)((Object)iterator2)).equals("zoombounce")) break;
                n4 = 4;
                if ("  ".length() != 0) break;
                return;
            }
            case 3387192: {
                if (!((String)((Object)iterator2)).equals("none")) break;
                n4 = 5;
            }
        }
        switch (n4) {
            case 0: {
                GlStateManager.func_179137_b(0.0, (double)((1.0 - this.slide) * (double)this.representedScreen.getHeight() * 2.0), 0.0);
                GlStateManager.func_179139_a((double)d, (double)(d + (1.0 - this.slide) * 2.0), (double)d);
                if (4 != 0) break;
                return;
            }
            case 1: 
            case 2: {
                GlStateManager.func_179137_b(0.0, (double)((1.0 - this.slide) * (double)this.representedScreen.getHeight() * 2.0), 0.0);
                GlStateManager.func_179139_a((double)d, (double)d, (double)d);
                if ((0x42 & (0x42 ^ -" ".length())) <= 0) break;
                return;
            }
            case 3: {
                GlStateManager.func_179137_b((double)((1.0 - this.slide) * ((double)this.representedScreen.getWidth() / 2.0)), (double)((1.0 - this.slide) * ((double)this.representedScreen.getHeight() / 2.0)), (double)((1.0 - this.slide) * ((double)this.representedScreen.getWidth() / 2.0)));
                GlStateManager.func_179139_a((double)(d * this.slide), (double)(d * this.slide), (double)(d * this.slide));
                if (4 > 0) break;
                return;
            }
            case 4: {
                GlStateManager.func_179137_b((double)((1.0 - this.slide) * ((double)this.representedScreen.getWidth() / 2.0)), (double)((1.0 - this.slide) * ((double)this.representedScreen.getHeight() / 2.0)), 0.0);
                GlStateManager.func_179139_a((double)(d * this.slide), (double)(d * this.slide), (double)(d * this.slide));
                if (-5 < 0) break;
                return;
            }
            case 5: {
                GlStateManager.func_179139_a((double)d, (double)d, (double)d);
            }
        }
        for (Panel panel : this.panels) {
            panel.updateFade(RenderUtils.deltaTime);
            panel.drawScreen(n, n2, f);
            if (-" ".length() < 0) continue;
            return;
        }
        for (Panel panel : this.panels) {
            for (Element element : panel.getElements()) {
                if (element instanceof ModuleElement) {
                    ModuleElement moduleElement = (ModuleElement)element;
                    if (n != 0 && n2 != 0 && moduleElement.isHovering(n, n2) && moduleElement.isVisible() && element.getY() <= panel.getY() + panel.getFade()) {
                        this.style.drawDescription(n, n2, moduleElement.getModule().getDescription());
                    }
                }
                if (-4 < 0) continue;
                return;
            }
            if (-"   ".length() < 0) continue;
            return;
        }
        GlStateManager.func_179140_f();
        RenderHelper.func_74518_a();
        GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
        if (Mouse.hasWheel()) {
            int n5 = Mouse.getDWheel();
            for (n4 = this.panels.size() - 1; n4 >= 0; --n4) {
                if (!this.panels.get(n4).handleScroll(n, n2, n5)) continue;
                return;
            }
            if (n5 < 0) {
                this.scroll -= 15;
                {}
            } else if (n5 > 0) {
                this.scroll += 15;
                if (this.scroll > 0) {
                    this.scroll = 0;
                }
            }
        }
        String string2 = ((String)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).animationValue.get()).toLowerCase();
        n4 = -1;
        switch (string2) {
            case "azura": {
                
                n4 = 0;
                {break;}
                
            }
            case "slide": {
                
                n4 = 1;
                {break;}
                
            }
            case "slidebounce": {
                
                n4 = 2;
                {break;}
                
            }
            case "zoom": {
                
                n4 = 3;
                {break;}
                
            }
            case "zoombounce": {
                
                n4 = 4;
            }
        }
        switch (n4) {
            case 0: {
                GlStateManager.func_179137_b(0.0, (double)((1.0 - this.slide) * (double)this.representedScreen.getHeight() * -2.0), 0.0);
                if (null == null) break;
                return;
            }
            case 1: 
            case 2: {
                GlStateManager.func_179137_b(0.0, (double)((1.0 - this.slide) * (double)this.representedScreen.getHeight() * -2.0), 0.0);
                if ("   ".length() >= "  ".length()) break;
                return;
            }
            case 3: {
                GlStateManager.func_179137_b((double)(-1.0 * (1.0 - this.slide) * ((double)this.representedScreen.getWidth() / 2.0)), (double)(-1.0 * (1.0 - this.slide) * ((double)this.representedScreen.getHeight() / 2.0)), (double)(-1.0 * (1.0 - this.slide) * ((double)this.representedScreen.getWidth() / 2.0)));
                if (" ".length() >= 0) break;
                return;
            }
            case 4: {
                GlStateManager.func_179137_b((double)(-1.0 * (1.0 - this.slide) * ((double)this.representedScreen.getWidth() / 2.0)), (double)(-1.0 * (1.0 - this.slide) * ((double)this.representedScreen.getHeight() / 2.0)), 0.0);
            }
        }
        GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
        AWTFontRenderer.Companion.setAssumeNonVolatile(false);
        super.drawScreen(n, n2, f);
    }

    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        double d = ((Float)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).scaleValue.get()).floatValue();
        n2 -= this.scroll;
        n = (int)((double)n / d);
        n2 = (int)((double)n2 / d);
        for (Panel panel : this.panels) {
            panel.mouseClicked(n, n2, n3);
            panel.drag = false;
            if (n3 == 0 && panel.isHovering(n, n2)) {
                this.clickedPanel = panel;
            }
            if (null == null) continue;
            return;
        }
        if (this.clickedPanel != null) {
            this.clickedPanel.x2 = this.clickedPanel.x - n;
            this.clickedPanel.y2 = this.clickedPanel.y - n2;
            this.clickedPanel.drag = true;
            this.panels.remove(this.clickedPanel);
            this.panels.add(this.clickedPanel);
            this.clickedPanel = null;
        }
        super.mouseClicked(n, n2, n3);
    }

    @Override
    public void mouseReleased(int n, int n2, int n3) {
        double d = ((Float)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).scaleValue.get()).floatValue();
        n2 -= this.scroll;
        n = (int)((double)n / d);
        n2 = (int)((double)n2 / d);
        for (Panel panel : this.panels) {
            panel.mouseReleased(n, n2, n3);
            if ("  ".length() <= "   ".length()) continue;
            return;
        }
    }

    @Override
    public void updateScreen() {
        for (Panel panel : this.panels) {
            for (Element element : panel.getElements()) {
                if (element instanceof ButtonElement) {
                    ButtonElement buttonElement = (ButtonElement)element;
                    if (buttonElement.isHovering(this.mouseX, this.mouseY)) {
                        if (buttonElement.hoverTime < 7) {
                            ++buttonElement.hoverTime;
                            {}
                        }
                    } else if (buttonElement.hoverTime > 0) {
                        --buttonElement.hoverTime;
                    }
                }
                if (element instanceof ModuleElement) {
                    if (((ModuleElement)element).getModule().getState()) {
                        if (((ModuleElement)element).slowlyFade < 255) {
                            ((ModuleElement)element).slowlyFade += 20;
                            {}
                        }
                    } else if (((ModuleElement)element).slowlyFade > 0) {
                        ((ModuleElement)element).slowlyFade -= 20;
                    }
                    if (((ModuleElement)element).slowlyFade > 255) {
                        ((ModuleElement)element).slowlyFade = 255;
                    }
                    if (((ModuleElement)element).slowlyFade < 0) {
                        ((ModuleElement)element).slowlyFade = 0;
                    }
                }
                if ((6 & (6 ^ -" ".length())) == 0) continue;
                return;
            }
            if ("   ".length() != -" ".length()) continue;
            return;
        }
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.clickGuiConfig);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private static int YyOmhmBBypbwkh(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

