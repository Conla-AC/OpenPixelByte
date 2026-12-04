/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.ccbluex.liquidbounce.ui.client.clickgui.elements;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.Element;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public class ButtonElement
extends Element {
    public String displayName;
    public int color = 0xFFFFFF;
    public int hoverTime;

    public ButtonElement(String string) {
        this.createButton(string);
    }

    public void createButton(String string) {
        this.displayName = string;
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        LiquidBounce.clickGui.style.drawButtonElement(n, n2, this);
        super.drawScreen(n, n2, f);
    }

    @Override
    public int getHeight() {
        return 16;
    }

    public boolean isHovering(int n, int n2) {
        boolean bl;
        if (n >= this.getX() && n <= this.getX() + this.getWidth() && n2 >= this.getY() && n2 <= this.getY() + 16) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setColor(int n) {
        this.color = n;
    }

    public int getColor() {
        return this.color;
    }
}

