/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.designer;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.designer.EditorPanel$WhenMappings;
import net.ccbluex.liquidbounce.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0018\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u001e\u0010'\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u0018\u0010)\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u001f\u00a8\u0006*"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/designer/EditorPanel;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "hudDesigner", "Lnet/ccbluex/liquidbounce/ui/client/hud/designer/GuiHudDesigner;", "x", "", "y", "(Lnet/ccbluex/liquidbounce/ui/client/hud/designer/GuiHudDesigner;II)V", "create", "", "getCreate", "()Z", "setCreate", "(Z)V", "currentElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "drag", "dragX", "dragY", "<set-?>", "height", "getHeight", "()I", "mouseDown", "realHeight", "getRealHeight", "scroll", "width", "getWidth", "getX", "setX", "(I)V", "getY", "setY", "", "mouseX", "mouseY", "drawCreate", "drawEditor", "drawPanel", "wheel", "drawSelection", "LiquidBounce"})
public final class EditorPanel
extends MinecraftInstance {
    public int width;
    public int height;
    public int realHeight;
    public boolean drag;
    public int dragX;
    public int dragY;
    public boolean mouseDown;
    public int scroll;
    public boolean create;
    public Element currentElement;
    public final GuiHudDesigner hudDesigner;
    public int x;
    public int y;

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getRealHeight() {
        return this.realHeight;
    }

    public final boolean getCreate() {
        return this.create;
    }

    public final void setCreate(boolean bl) {
        this.create = bl;
    }

    public final void drawPanel(int n, int n2, int n3) {
        boolean bl;
        boolean bl2;
        this.drag(n, n2);
        if (Intrinsics.areEqual(this.currentElement, this.hudDesigner.getSelectedElement()) ^ true) {
            this.scroll = 0;
        }
        this.currentElement = this.hudDesigner.getSelectedElement();
        int n4 = n2;
        if (this.realHeight > 200) {
            bl2 = true;
            {}
        } else {
            bl2 = false;
        }
        if (bl = bl2) {
            GL11.glPushMatrix();
            RenderUtils.makeScissorBox(this.x, (float)this.y + 1.0f, (float)this.x + (float)this.width, (float)this.y + 200.0f);
            GL11.glEnable(3089);
            if (this.y + 200 < n4) {
                n4 = -1;
            }
            if (n >= this.x && n <= this.x + this.width && n4 >= this.y && n4 <= this.y + 200 && Mouse.hasWheel()) {
                if (n3 < 0 && -this.scroll + 205 <= this.realHeight) {
                    this.scroll -= 12;
                    {}
                } else if (n3 > 0) {
                    this.scroll += 12;
                    if (this.scroll > 0) {
                        this.scroll = 0;
                    }
                }
            }
        }
        RenderUtils.drawRect(this.x, this.y + 12, this.x + this.width, this.y + this.realHeight, new Color(27, 34, 40).getRGB());
        if (this.create) {
            this.drawCreate(n, n4);
            {}
        } else if (this.currentElement != null) {
            this.drawEditor(n, n4);
            {}
        } else {
            this.drawSelection(n, n4);
        }
        if (bl) {
            RenderUtils.drawRect(this.x + this.width - 5, this.y + 15, this.x + this.width - 2, this.y + 197, new Color(41, 41, 41).getRGB());
            float f = 197.0f * ((float)(-this.scroll) / ((float)this.realHeight - 170.0f));
            RenderUtils.drawRect((float)(this.x + this.width) - 5.0f, (float)(this.y + 15) + f, (float)(this.x + this.width) - 2.0f, (float)(this.y + 20) + f, new Color(37, 126, 255).getRGB());
            GL11.glDisable(3089);
            GL11.glPopMatrix();
        }
        this.mouseDown = Mouse.isButtonDown(0);
    }

    public final void drawCreate(int n, int n2) {
        this.height = 15 + this.scroll;
        this.realHeight = 15;
        this.width = 90;
        for (Class<? extends Element> clazz : HUD.Companion.getElements()) {
            Object object;
            int n3;
            Object object2;
            ElementInfo elementInfo;
            if ((elementInfo = clazz.getAnnotation(ElementInfo.class)) != null) {
                {}
            } else {
                if (-"  ".length() < 0) continue;
                return;
            }
            if (elementInfo.single()) {
                boolean bl;
                block19: {
                    object2 = LiquidBounce.INSTANCE.getHud().getElements();
                    n3 = 0;
                    if (object2 instanceof Collection && ((Collection)object2).isEmpty()) {
                        bl = false;
                        {}
                    } else {
                        object = ((java.util.List)object2).iterator();
                        while (((java.util.Iterator)object).hasNext()) {
                            Object t = ((java.util.Iterator)object).next();
                            Element element = (Element)t;
                            boolean bl2 = false;
                            if (!Intrinsics.areEqual(element.getClass(), clazz)) continue;
                            bl = true;
                            {}
                            break block19;
                        }
                        bl = false;
                    }
                }
                if (bl) {
                    if (4 == 4) continue;
                    return;
                }
            }
            object2 = elementInfo.name();
            float f = (float)this.x + 2.0f;
            float f2 = (float)this.y + (float)this.height;
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
            Fonts.font35.drawString((String)object2, f, f2, color.getRGB());
            n3 = Fonts.font35.getStringWidth((String)object2);
            if (this.width < n3 + 8) {
                this.width = n3 + 8;
            }
            if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
                try {
                    object = clazz.newInstance();
                    if (((Element)object).createElement()) {
                        HUD hUD = LiquidBounce.INSTANCE.getHud();
                        Object object3 = object;
                        Intrinsics.checkExpressionValueIsNotNull(object3, "newElement");
                        hUD.addElement((Element)object3);
                        {}
                    }
                }
                catch (InstantiationException instantiationException) {
                    instantiationException.printStackTrace();
                    {}
                }
                catch (IllegalAccessException illegalAccessException) {
                    illegalAccessException.printStackTrace();
                }
                this.create = false;
            }
            this.height += 10;
            this.realHeight += 10;
            if ("   ".length() != 0) continue;
            return;
        }
        Color color = ClickGUI.generateColor();
        Intrinsics.checkExpressionValueIsNotNull(color, "ClickGUI.generateColor()");
        RenderUtils.drawRect(this.x, this.y, this.x + this.width, this.y + 12, color.getRGB());
        float f = (float)this.x + 2.0f;
        float f3 = (float)this.y + 3.5f;
        Color color2 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color2, "Color.WHITE");
        Fonts.font35.drawString("\u00a7lCreate element", f, f3, color2.getRGB());
    }

    public final void drawSelection(int n, int n2) {
        this.height = 15 + this.scroll;
        this.realHeight = 15;
        this.width = 120;
        float f = (float)this.x + 2.0f;
        float f2 = (float)this.y + (float)this.height;
        Color color = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
        Fonts.font35.drawString("\u00a7lCreate element", f, f2, color.getRGB());
        if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
            this.create = true;
        }
        this.height += 10;
        this.realHeight += 10;
        float f3 = (float)this.x + 2.0f;
        float f4 = (float)this.y + (float)this.height;
        Color color2 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color2, "Color.WHITE");
        Fonts.font35.drawString("\u00a7lReset", f3, f4, color2.getRGB());
        if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
            LiquidBounce.INSTANCE.setHud(HUD.Companion.createDefault());
        }
        this.height += 15;
        this.realHeight += 15;
        float f5 = (float)this.x + 2.0f;
        float f6 = (float)this.y + (float)this.height;
        Color color3 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color3, "Color.WHITE");
        Fonts.font35.drawString("\u00a7lAvailable Elements", f5, f6, color3.getRGB());
        this.height += 10;
        this.realHeight += 10;
        for (Element element : LiquidBounce.INSTANCE.getHud().getElements()) {
            String string = element.getName();
            Color color4 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color4, "Color.WHITE");
            Fonts.font35.drawString(string, this.x + 2, this.y + this.height, color4.getRGB());
            int n3 = Fonts.font35.getStringWidth(element.getName());
            if (this.width < n3 + 8) {
                this.width = n3 + 8;
            }
            if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
                this.hudDesigner.setSelectedElement(element);
            }
            this.height += 10;
            this.realHeight += 10;
            if (null == null) continue;
            return;
        }
        Color color5 = ClickGUI.generateColor();
        Intrinsics.checkExpressionValueIsNotNull(color5, "ClickGUI.generateColor()");
        RenderUtils.drawRect(this.x, this.y, this.x + this.width, this.y + 12, color5.getRGB());
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        float f7 = (float)this.x + 2.0f;
        float f8 = (float)this.y + 3.5f;
        Color color6 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color6, "Color.WHITE");
        Fonts.font35.drawString("\u00a7lEditor", f7, f8, color6.getRGB());
    }

    public final void drawEditor(int n, int n2) {
        this.height = this.scroll + 15;
        this.realHeight = 15;
        int n3 = this.width;
        this.width = 100;
        Element element = this.currentElement;
        if (element != null) {
            {}
        } else {
            return;
        }
        Element element2 = element;
        String object3 = "%.2f";
        Object[] objectArray = new Object[]{element2.getRenderX()};
        StringBuilder charSequence = new StringBuilder().append("X: ");
        Object object = Fonts.font35;
        boolean bl = false;
        String string = String.format(object3, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkExpressionValueIsNotNull(string, "java.lang.String.format(this, *args)");
        String string2 = string;
        String f15 = "%.2f";
        objectArray = new Object[]{element2.getX()};
        charSequence = charSequence.append(string2).append(" (");
        bl = false;
        String string3 = String.format(f15, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkExpressionValueIsNotNull(string3, "java.lang.String.format(this, *args)");
        string2 = string3;
        String string4 = charSequence.append(string2).append(')').toString();
        Color color = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
        ((net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer)object).drawString(string4, this.x + 2, this.y + this.height, color.getRGB());
        this.height += 10;
        this.realHeight += 10;
        String string5 = "%.2f";
        objectArray = new Object[]{element2.getRenderY()};
        charSequence = new StringBuilder().append("Y: ");
        object = Fonts.font35;
        bl = false;
        String string6 = String.format(string5, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkExpressionValueIsNotNull(string6, "java.lang.String.format(this, *args)");
        string2 = string6;
        String string7 = "%.2f";
        objectArray = new Object[]{element2.getY()};
        charSequence = charSequence.append(string2).append(" (");
        bl = false;
        String string8 = String.format(string7, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkExpressionValueIsNotNull(string8, "java.lang.String.format(this, *args)");
        string2 = string8;
        String string9 = charSequence.append(string2).append(')').toString();
        Color color2 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color2, "Color.WHITE");
        ((net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer)object).drawString(string9, this.x + 2, this.y + this.height, color2.getRGB());
        this.height += 10;
        this.realHeight += 10;
        String string10 = "%.2f";
        objectArray = new Object[]{Float.valueOf(element2.getScale())};
        charSequence = new StringBuilder().append("Scale: ");
        object = Fonts.font35;
        bl = false;
        String string11 = String.format(string10, Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkExpressionValueIsNotNull(string11, "java.lang.String.format(this, *args)");
        string2 = string11;
        String string12 = ((java.lang.StringBuilder)charSequence).append(string2).toString();
        Color color3 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color3, "Color.WHITE");
        ((net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer)object).drawString(string12, this.x + 2, this.y + this.height, color3.getRGB());
        this.height += 10;
        this.realHeight += 10;
        Color color4 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color4, "Color.WHITE");
        Fonts.font35.drawString("H:", this.x + 2, this.y + this.height, color4.getRGB());
        String string13 = element2.getSide().getHorizontal().getSideName();
        Color color5 = Color.GRAY;
        Intrinsics.checkExpressionValueIsNotNull(color5, "Color.GRAY");
        Fonts.font35.drawString(string13, this.x + 12, this.y + this.height, color5.getRGB());
        if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
            double d;
            int n4;
            Side.Horizontal[] horizontalArray = Side.Horizontal.values();
            int n5 = ArraysKt.indexOf(horizontalArray, element2.getSide().getHorizontal());
            double d2 = element2.getRenderX();
            Side side = element2.getSide();
            if (n5 + 1 >= horizontalArray.length) {
                n4 = 0;
                {}
            } else {
                n4 = n5 + 1;
            }
            side.setHorizontal(horizontalArray[n4]);
            switch (EditorPanel$WhenMappings.$EnumSwitchMapping$0[element2.getSide().getHorizontal().ordinal()]) {
                case 1: {
                    d = d2;
                    if (4 >= 4) break;
                    return;
                }
                case 2: {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                    d = (double)(MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledWidth() / 2) - d2;
                    if (-" ".length() <= 0) break;
                    return;
                }
                case 3: {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                    d = (double)MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledWidth() - d2;
                    if (4 > " ".length()) break;
                    return;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            element2.setX(d);
        }
        this.height += 10;
        this.realHeight += 10;
        Color color6 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color6, "Color.WHITE");
        Fonts.font35.drawString("V:", this.x + 2, this.y + this.height, color6.getRGB());
        String string14 = element2.getSide().getVertical().getSideName();
        Color color7 = Color.GRAY;
        Intrinsics.checkExpressionValueIsNotNull(color7, "Color.GRAY");
        Fonts.font35.drawString(string14, this.x + 12, this.y + this.height, color7.getRGB());
        if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
            double d;
            int n6;
            Side.Vertical[] verticalArray = Side.Vertical.values();
            int n7 = ArraysKt.indexOf(verticalArray, element2.getSide().getVertical());
            double d3 = element2.getRenderY();
            Side side = element2.getSide();
            if (n7 + 1 >= verticalArray.length) {
                n6 = 0;
                {}
            } else {
                n6 = n7 + 1;
            }
            side.setVertical(verticalArray[n6]);
            switch (EditorPanel$WhenMappings.$EnumSwitchMapping$1[element2.getSide().getVertical().ordinal()]) {
                case 1: {
                    d = d3;
                    if (null == null) break;
                    return;
                }
                case 2: {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                    d = (double)(MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledHeight() / 2) - d3;
                    if (-" ".length() < 0) break;
                    return;
                }
                case 3: {
                    IMinecraft iMinecraft = MinecraftInstance.mc;
                    Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
                    d = (double)MinecraftInstance.classProvider.createScaledResolution(iMinecraft).getScaledHeight() - d3;
                    if (-" ".length() <= " ".length()) break;
                    return;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            element2.setY(d);
        }
        this.height += 10;
        this.realHeight += 10;
        for (Value<?> value : element2.getValues()) {
            boolean bl2;
            float f;
            float f2;
            int n8;
            Value<?> value2 = value;
            if (value2 instanceof BoolValue) {
                int n9;
                String string15 = value.getName();
                if (((Boolean)((BoolValue)value).get()).booleanValue()) {
                    Color color8 = Color.WHITE;
                    Intrinsics.checkExpressionValueIsNotNull(color8, "Color.WHITE");
                    n9 = color8.getRGB();
                    {}
                } else {
                    Color color9 = Color.GRAY;
                    Intrinsics.checkExpressionValueIsNotNull(color9, "Color.GRAY");
                    n9 = color9.getRGB();
                }
                Fonts.font35.drawString(string15, this.x + 2, this.y + this.height, n9);
                int n10 = Fonts.font35.getStringWidth(value.getName());
                if (this.width < n10 + 8) {
                    this.width = n10 + 8;
                }
                if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
                    boolean bl3;
                    BoolValue boolValue = (BoolValue)value;
                    if (!((Boolean)((BoolValue)value).get()).booleanValue()) {
                        bl3 = true;
                        {}
                    } else {
                        bl3 = false;
                    }
                    boolValue.set(bl3);
                }
                this.height += 10;
                this.realHeight += 10;
                {}
            } else if (value2 instanceof FloatValue) {
                float f3 = ((Number)((FloatValue)value).get()).floatValue();
                float f4 = ((FloatValue)value).getMinimum();
                float f5 = ((FloatValue)value).getMaximum();
                String string16 = "%.2f";
                Object[] objectArray2 = new Object[]{Float.valueOf(f3)};
                object = new StringBuilder().append(value.getName()).append(": \u00a7c");
                n8 = 0;
                String formattedValue = String.format(string16, Arrays.copyOf(objectArray2, objectArray2.length));
                Intrinsics.checkExpressionValueIsNotNull(formattedValue, "java.lang.String.format(this, *args)");
                String string17 = ((StringBuilder)object).append(formattedValue).toString();
                Color color10 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color10, "Color.WHITE");
                Fonts.font35.drawString(string17, this.x + 2, this.y + this.height, color10.getRGB());
                int n11 = Fonts.font35.getStringWidth(string17);
                if (this.width < n11 + 8) {
                    this.width = n11 + 8;
                }
                RenderUtils.drawRect((float)this.x + 8.0f, (float)(this.y + this.height) + 12.0f, (float)(this.x + n3) - 8.0f, (float)(this.y + this.height) + 13.0f, Color.WHITE);
                float f6 = (float)this.x + ((float)n3 - 18.0f) * (f3 - f4) / (f5 - f4);
                RenderUtils.drawRect(8.0f + f6, (float)(this.y + this.height) + 9.0f, f6 + 11.0f, (float)(this.y + this.height) + 15.0f, new Color(37, 126, 255).getRGB());
                if (n >= this.x + 8 && n <= this.x + n3 && n2 >= this.y + this.height + 9 && n2 <= this.y + this.height + 15 && Mouse.isButtonDown(0)) {
                    float f7;
                    float f8 = ((float)(n - this.x) - 8.0f) / ((float)n3 - 18.0f);
                    f2 = 0.0f;
                    f = 1.0f;
                    bl2 = false;
                    if (EditorPanel.rqWheTFXdYMjQbpNVtmO(f8, f2) < 0) {
                        f7 = f2;
                        {}
                    } else if (EditorPanel.xhAkmXrMiHkRaKgMckS(f8, f) > 0) {
                        f7 = f;
                        {}
                    } else {
                        f7 = f8;
                    }
                    float f9 = f7;
                    ((FloatValue)value).set(Float.valueOf(f4 + (f5 - f4) * f9));
                }
                this.height += 20;
                this.realHeight += 20;
                {}
            } else if (value2 instanceof IntegerValue) {
                int n12 = ((Number)((IntegerValue)value).get()).intValue();
                int n13 = ((IntegerValue)value).getMinimum();
                int n14 = ((IntegerValue)value).getMaximum();
                String string18 = value.getName() + ": \u00a7c" + n12;
                Color color11 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color11, "Color.WHITE");
                Fonts.font35.drawString(string18, this.x + 2, this.y + this.height, color11.getRGB());
                int n15 = Fonts.font35.getStringWidth(string18);
                if (this.width < n15 + 8) {
                    this.width = n15 + 8;
                }
                RenderUtils.drawRect((float)this.x + 8.0f, (float)(this.y + this.height) + 12.0f, (float)(this.x + n3) - 8.0f, (float)(this.y + this.height) + 13.0f, Color.WHITE);
                float f10 = (float)this.x + ((float)n3 - 18.0f) * (float)(n12 - n13) / (float)(n14 - n13);
                RenderUtils.drawRect(8.0f + f10, (float)(this.y + this.height) + 9.0f, f10 + 11.0f, (float)(this.y + this.height) + 15.0f, new Color(37, 126, 255).getRGB());
                if (n >= this.x + 8 && n <= this.x + n3 && n2 >= this.y + this.height + 9 && n2 <= this.y + this.height + 15 && Mouse.isButtonDown(0)) {
                    float f11;
                    float f12 = ((float)(n - this.x) - 8.0f) / ((float)n3 - 18.0f);
                    f2 = 0.0f;
                    f = 1.0f;
                    bl2 = false;
                    if (EditorPanel.rqWheTFXdYMjQbpNVtmO(f12, f2) < 0) {
                        f11 = f2;
                        {}
                    } else if (EditorPanel.xhAkmXrMiHkRaKgMckS(f12, f) > 0) {
                        f11 = f;
                        {}
                    } else {
                        f11 = f12;
                    }
                    float f13 = f11;
                    ((IntegerValue)value).set((int)((float)n13 + (float)(n14 - n13) * f13));
                }
                this.height += 20;
                this.realHeight += 20;
                {}
            } else if (value2 instanceof ListValue) {
                String string19 = value.getName();
                Color color12 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color12, "Color.WHITE");
                Fonts.font35.drawString(string19, this.x + 2, this.y + this.height, color12.getRGB());
                this.height += 10;
                this.realHeight += 10;
                for (String string20 : ((ListValue)value).getValues()) {
                    int n16;
                    String string21 = "\u00a7c> \u00a7r" + string20;
                    if (Intrinsics.areEqual(string20, (String)((ListValue)value).get())) {
                        Color color13 = Color.WHITE;
                        Intrinsics.checkExpressionValueIsNotNull(color13, "Color.WHITE");
                        n16 = color13.getRGB();
                        {}
                    } else {
                        Color color14 = Color.GRAY;
                        Intrinsics.checkExpressionValueIsNotNull(color14, "Color.GRAY");
                        n16 = color14.getRGB();
                    }
                    Fonts.font35.drawString(string21, this.x + 2, this.y + this.height, n16);
                    int n17 = Fonts.font35.getStringWidth(string21);
                    if (this.width < n17 + 8) {
                        this.width = n17 + 8;
                    }
                    if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
                        ((ListValue)value).set(string20);
                    }
                    this.height += 10;
                    this.realHeight += 10;
                    if ("   ".length() >= 0) continue;
                    return;
                }
            } else if (value2 instanceof FontValue) {
                String string22;
                IFontRenderer iFontRenderer = (IFontRenderer)((FontValue)value).get();
                if (iFontRenderer.isGameFontRenderer()) {
                    string22 = "Font: " + iFontRenderer.getGameFontRenderer().getDefaultFont().getFont().getName() + " - " + iFontRenderer.getGameFontRenderer().getDefaultFont().getFont().getSize();
                    {}
                } else if (Intrinsics.areEqual(iFontRenderer, Fonts.minecraftFont)) {
                    string22 = "Font: Minecraft";
                    {}
                } else {
                    string22 = "Font: Unknown";
                }
                String string23 = string22;
                Color color15 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color15, "Color.WHITE");
                Fonts.font35.drawString(string23, this.x + 2, this.y + this.height, color15.getRGB());
                int n18 = Fonts.font35.getStringWidth(string23);
                if (this.width < n18 + 8) {
                    this.width = n18 + 8;
                }
                if (Mouse.isButtonDown(0) && !this.mouseDown && n >= this.x && n <= this.x + this.width && n2 >= this.y + this.height && n2 <= this.y + this.height + 10) {
                    List<IFontRenderer> list;
                    List<IFontRenderer> list2 = list = Fonts.getFonts();
                    Intrinsics.checkExpressionValueIsNotNull(list2, "fonts");
                    Iterable iterable = list2;
                    boolean bl4 = false;
                    n8 = 0;
                    for (Object t : iterable) {
                        int n19 = n8++;
                        bl2 = false;
                        if (n19 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        int n20 = n19;
                        IFontRenderer iFontRenderer2 = (IFontRenderer)t;
                        int n21 = n20;
                        boolean bl5 = false;
                        if (Intrinsics.areEqual(iFontRenderer2, iFontRenderer)) {
                            int n22;
                            FontValue fontValue = (FontValue)value;
                            if (n21 + 1 >= list.size()) {
                                n22 = 0;
                                {}
                            } else {
                                n22 = n21 + 1;
                            }
                            IFontRenderer iFontRenderer3 = list.get(n22);
                            Intrinsics.checkExpressionValueIsNotNull(iFontRenderer3, "fonts[if (index + 1 >= f\u2026s.size) 0 else index + 1]");
                            fontValue.set(iFontRenderer3);
                            if (0 == 0) continue;
                            return;
                        }
                        if ("  ".length() > 0) continue;
                        return;
                    }
                }
                this.height += 10;
                this.realHeight += 10;
                {}
            }
            if (-" ".length() == -" ".length()) continue;
            return;
        }
        Color color16 = ClickGUI.generateColor();
        Intrinsics.checkExpressionValueIsNotNull(color16, "ClickGUI.generateColor()");
        RenderUtils.drawRect(this.x, this.y, this.x + this.width, this.y + 12, color16.getRGB());
        String string24 = "\u00a7l" + element2.getName();
        float f = (float)this.x + 2.0f;
        float f14 = (float)this.y + 3.5f;
        Color color17 = Color.WHITE;
        Intrinsics.checkExpressionValueIsNotNull(color17, "Color.WHITE");
        Fonts.font35.drawString(string24, f, f14, color17.getRGB());
        if (!element2.getInfo().force()) {
            float f16 = (float)(this.x + this.width - Fonts.font35.getStringWidth("\u00a7lDelete")) - 2.0f;
            float f17 = (float)this.y + 3.5f;
            Color color18 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color18, "Color.WHITE");
            Fonts.font35.drawString("\u00a7lDelete", f16, f17, color18.getRGB());
            if (Mouse.isButtonDown(0) && !this.mouseDown && EditorPanel.xhAkmXrMiHkRaKgMckS(n, f16) >= 0 && n <= this.x + this.width && n2 >= this.y && n2 <= this.y + 10) {
                LiquidBounce.INSTANCE.getHud().removeElement(element2);
            }
        }
    }

    public final void drag(int n, int n2) {
        if (n >= this.x && n <= this.x + this.width && n2 >= this.y && n2 <= this.y + 12 && Mouse.isButtonDown(0) && !this.mouseDown) {
            this.drag = true;
            this.dragX = n - this.x;
            this.dragY = n2 - this.y;
        }
        if (Mouse.isButtonDown(0) && this.drag) {
            this.x = n - this.dragX;
            this.y = n2 - this.dragY;
            {}
        } else {
            this.drag = false;
        }
    }

    public final int getX() {
        return this.x;
    }

    public final void setX(int n) {
        this.x = n;
    }

    public final int getY() {
        return this.y;
    }

    public final void setY(int n) {
        this.y = n;
    }

    public EditorPanel(@NotNull GuiHudDesigner guiHudDesigner, int n, int n2) {
        Intrinsics.checkParameterIsNotNull(guiHudDesigner, "hudDesigner");
        this.hudDesigner = guiHudDesigner;
        this.x = n;
        this.y = n2;
        this.width = 80;
        this.height = 20;
        this.realHeight = 20;
    }

    private static int xhAkmXrMiHkRaKgMckS(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int rqWheTFXdYMjQbpNVtmO(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

