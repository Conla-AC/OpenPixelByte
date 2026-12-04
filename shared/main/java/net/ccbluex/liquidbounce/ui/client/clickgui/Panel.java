/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.StringUtils
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.ccbluex.liquidbounce.ui.client.clickgui;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.Element;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.util.StringUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public abstract class Panel
extends MinecraftInstance {
    public final String name;
    public int x;
    public int y;
    public int x2;
    public int y2;
    public final int width;
    public final int height;
    public int scroll;
    public int dragged;
    public boolean open;
    public boolean drag;
    public boolean scrollbar;
    public final List<Element> elements;
    public boolean visible;
    public float elementsHeight;
    public float fade;

    public Panel(String string, int n, int n2, int n3, int n4, boolean bl) {
        this.name = string;
        this.elements = new ArrayList<Element>();
        this.scrollbar = false;
        this.x = n;
        this.y = n2;
        this.width = n3;
        this.height = n4;
        this.open = bl;
        this.visible = true;
        this.setupItems();
    }

    public abstract void setupItems();

    public void drawScreen(int n, int n2, float f) {
        int n3;
        int n4;
        int n5;
        if (!this.visible) {
            return;
        }
        int n6 = (Integer)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).maxElementsValue.get();
        if (this.drag) {
            n5 = this.x2 + n;
            n4 = this.y2 + n2;
            if (n5 > -1) {
                this.x = n5;
            }
            if (n4 > -1) {
                this.y = n4;
            }
        }
        this.elementsHeight = this.getElementsHeight() - 1;
        if (this.elements.size() >= n6) {
            n3 = 1;
            {}
        } else {
            n3 = 0;
        }
        if (this.scrollbar != (n3 != 0)) {
            this.scrollbar = n3 != 0;
        }
        LiquidBounce.clickGui.style.drawPanel(n, n2, this);
        n4 = this.y + this.height - 2;
        int n7 = 0;
        for (Element element : this.elements) {
            if (++n7 > this.scroll && n7 < this.scroll + (n6 + 1) && this.scroll < this.elements.size()) {
                element.setLocation(this.x, n4);
                element.setWidth(this.getWidth());
                if (Panel.dulSOFJsUnsgv(n4, (float)this.getY() + this.fade) <= 0) {
                    element.drawScreen(n, n2, f);
                }
                n4 += element.getHeight() + 1;
                element.setVisible(true);
                {}
            } else {
                element.setVisible(false);
            }
            if (0 <= "  ".length()) continue;
            return;
        }
    }

    public void mouseClicked(int n, int n2, int n3) {
        if (!this.visible) {
            return;
        }
        if (n3 == 1 && this.isHovering(n, n2)) {
            boolean bl;
            if (!this.open) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            this.open = bl;
            mc.getSoundHandler().playSound("random.bow", 1.0f);
            return;
        }
        for (Element element : this.elements) {
            if (Panel.CRuTbcMaxmFOJebDg(element.getY(), (float)this.getY() + this.fade) <= 0) {
                element.mouseClicked(n, n2, n3);
            }
            if (null == null) continue;
            return;
        }
    }

    public void mouseReleased(int n, int n2, int n3) {
        if (!this.visible) {
            return;
        }
        this.drag = false;
        if (!this.open) {
            return;
        }
        for (Element element : this.elements) {
            element.mouseReleased(n, n2, n3);
            if (-"   ".length() <= 0) continue;
            return;
        }
    }

    public boolean handleScroll(int n, int n2, int n3) {
        int n4 = (Integer)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).maxElementsValue.get();
        if (n >= this.getX() && n <= this.getX() + 100 && n2 >= this.getY() && Panel.aezFwVJESCEJOCuU(n2, (float)(this.getY() + 19) + this.elementsHeight) <= 0) {
            if (n3 < 0 && this.scroll < this.elements.size() - -1) {
                ++this.scroll;
                if (this.scroll < 0) {
                    this.scroll = 0;
                    {}
                }
            } else if (n3 > 0) {
                --this.scroll;
                if (this.scroll < 0) {
                    this.scroll = 0;
                }
            }
            if (n3 < 0) {
                if (this.dragged < this.elements.size() - -1) {
                    ++this.dragged;
                    {}
                }
            } else if (n3 > 0 && this.dragged >= 1) {
                --this.dragged;
            }
            return true;
        }
        return false;
    }

    public void updateFade(int n) {
        if (this.open) {
            if (Panel.jlOUTXoZCGwcKZLm(this.fade, this.elementsHeight) < 0) {
                this.fade += 0.4f * (float)n;
            }
            if (Panel.kYCQhLiynrqA(this.fade, this.elementsHeight) > 0) {
                this.fade = (int)this.elementsHeight;
                {}
            }
        } else {
            if (Panel.kYCQhLiynrqA(this.fade, 0.0f) > 0) {
                this.fade -= 0.4f * (float)n;
            }
            if (Panel.jlOUTXoZCGwcKZLm(this.fade, 0.0f) < 0) {
                this.fade = 0.0f;
            }
        }
    }

    public String getName() {
        return this.name;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setX(int n) {
        this.x = n;
    }

    public void setY(int n) {
        this.y = n;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public boolean getScrollbar() {
        return this.scrollbar;
    }

    public void setOpen(boolean bl) {
        this.open = bl;
    }

    public boolean getOpen() {
        return this.open;
    }

    public void setVisible(boolean bl) {
        this.visible = bl;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public List<Element> getElements() {
        return this.elements;
    }

    public int getFade() {
        return (int)this.fade;
    }

    public int getDragged() {
        return this.dragged;
    }

    public int getElementsHeight() {
        int n = 0;
        int n2 = 0;
        for (Element element : this.elements) {
            if (n2 >= (Integer)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).maxElementsValue.get()) {
                if (-" ".length() < "   ".length()) continue;
                return 0;
            }
            n += element.getHeight() + 1;
            ++n2;
            if (" ".length() != 0) continue;
            return 0;
        }
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isHovering(int n, int n2) {
        int n3;
        float f = (float)mc.getFontRendererObj().getStringWidth(StringUtils.func_76338_a((String)this.name)) - 100.0f;
        if (Panel.bIZJOdlItoYtiCxVhSC(n, (float)this.x - f / 2.0f - 19.0f) < 0) return false;
        if (Panel.eNReuHgYgpc(n, (float)this.x - f / 2.0f + (float)mc.getFontRendererObj().getStringWidth(StringUtils.func_76338_a((String)this.name)) + 19.0f) > 0) return false;
        if (n2 < this.y) return false;
        if (this.open) {
            n3 = 2;
            {}
        } else {
            n3 = 0;
        }
        if (n2 > this.y + this.height - n3) return false;
        boolean bl = true;
        if (" ".length() <= "   ".length()) return bl;
        return 0 != 0;
    }

    private static int dulSOFJsUnsgv(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int CRuTbcMaxmFOJebDg(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int aezFwVJESCEJOCuU(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int kYCQhLiynrqA(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int jlOUTXoZCGwcKZLm(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int bIZJOdlItoYtiCxVhSC(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int eNReuHgYgpc(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

