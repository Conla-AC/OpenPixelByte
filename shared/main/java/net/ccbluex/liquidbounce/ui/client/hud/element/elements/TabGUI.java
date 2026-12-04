/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.TabGUI$WhenMappings;
import net.ccbluex.liquidbounce.ui.font.AWTFontRenderer;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.RainbowShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="TabGUI")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002:;B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\n\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020#H\u0016J\u0010\u00106\u001a\u0002022\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u000202H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010'\u001a\f\u0012\b\u0012\u00060)R\u00020\u00000(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006<"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/TabGUI;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "(DD)V", "alphaValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "arrowsValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "backgroundAlphaValue", "backgroundBlueValue", "backgroundGreenValue", "backgroundRedValue", "blueValue", "borderAlphaValue", "borderBlueValue", "borderGreenValue", "borderRainbow", "borderRedValue", "borderStrength", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "borderValue", "categoryMenu", "", "fontValue", "Lnet/ccbluex/liquidbounce/value/FontValue;", "greenValue", "itemY", "", "rainbowX", "rainbowY", "rectangleRainbow", "redValue", "selectedCategory", "", "selectedModule", "tabHeight", "tabY", "tabs", "", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/TabGUI$Tab;", "textFade", "textPositionY", "textShadow", "upperCaseValue", "width", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "handleKey", "", "c", "", "keyCode", "parseAction", "action", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/TabGUI$Action;", "updateAnimation", "Action", "Tab", "LiquidBounce"})
public final class TabGUI
extends Element {
    public final FloatValue rainbowX;
    public final FloatValue rainbowY;
    public final IntegerValue redValue;
    public final IntegerValue greenValue;
    public final IntegerValue blueValue;
    public final IntegerValue alphaValue;
    public final BoolValue rectangleRainbow;
    public final IntegerValue backgroundRedValue;
    public final IntegerValue backgroundGreenValue;
    public final IntegerValue backgroundBlueValue;
    public final IntegerValue backgroundAlphaValue;
    public final BoolValue borderValue;
    public final FloatValue borderStrength;
    public final IntegerValue borderRedValue;
    public final IntegerValue borderGreenValue;
    public final IntegerValue borderBlueValue;
    public final IntegerValue borderAlphaValue;
    public final BoolValue borderRainbow;
    public final BoolValue arrowsValue;
    public final FontValue fontValue;
    public final BoolValue textShadow;
    public final BoolValue textFade;
    public final FloatValue textPositionY;
    public final FloatValue width;
    public final FloatValue tabHeight;
    public final BoolValue upperCaseValue;
    public final List<Tab> tabs;
    public boolean categoryMenu;
    public int selectedCategory;
    public int selectedModule;
    public float tabY;
    public float itemY;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @Nullable
    public Border drawElement() {
        float f;
        float f2;
        float f3;
        Color color;
        RainbowShader rainbowShader2;
        boolean bl;
        Object object;
        Color color2;
        this.updateAnimation();
        AWTFontRenderer.Companion.setAssumeNonVolatile(true);
        IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
        boolean bl2 = (Boolean)this.rectangleRainbow.get();
        Color color3 = new Color(((Number)this.backgroundRedValue.get()).intValue(), ((Number)this.backgroundGreenValue.get()).intValue(), ((Number)this.backgroundBlueValue.get()).intValue(), ((Number)this.backgroundAlphaValue.get()).intValue());
        if (!((Boolean)this.borderRainbow.get()).booleanValue()) {
            color2 = new Color(((Number)this.borderRedValue.get()).intValue(), ((Number)this.borderGreenValue.get()).intValue(), ((Number)this.borderBlueValue.get()).intValue(), ((Number)this.borderAlphaValue.get()).intValue());
            {}
        } else {
            color2 = Color.black;
        }
        Color color4 = color2;
        float f4 = (float)this.tabs.size() * ((Number)this.tabHeight.get()).floatValue();
        RenderUtils.drawRect(1.0f, 0.0f, ((Number)this.width.get()).floatValue(), f4, color3.getRGB());
        if (((Boolean)this.borderValue.get()).booleanValue()) {
            float f5;
            float f6;
            float f7;
            object = RainbowShader.Companion;
            boolean bl3 = (Boolean)this.borderRainbow.get();
            if (TabGUI.GCGChMIxVQzmkzkw(((Number)this.rainbowX.get()).floatValue(), 0.0f) == 0) {
                f7 = 0.0f;
                {}
            } else {
                f7 = f6 = 1.0f / ((Number)this.rainbowX.get()).floatValue();
            }
            if (TabGUI.GCGChMIxVQzmkzkw(((Number)this.rainbowY.get()).floatValue(), 0.0f) == 0) {
                f5 = 0.0f;
                {}
            } else {
                f5 = 1.0f / ((Number)this.rainbowY.get()).floatValue();
            }
            float f8 = f5;
            float f9 = (float)(System.currentTimeMillis() % 10000L) / 10000.0f;
            bl = false;
            rainbowShader2 = RainbowShader.INSTANCE;
            if (bl3) {
                rainbowShader2.setStrengthX(f7);
                rainbowShader2.setStrengthY(f8);
                rainbowShader2.setOffset(f9);
                rainbowShader2.startShader();
            }
            object = rainbowShader2;
            bl3 = false;
            Throwable throwable = null;
            try {
                Object object2 = (RainbowShader)object;
                boolean bl4 = false;
                float f10 = ((Number)this.width.get()).floatValue();
                float f11 = ((Number)this.borderStrength.get()).floatValue();
                Color color5 = color4;
                Intrinsics.checkExpressionValueIsNotNull(color5, "borderColor");
                RenderUtils.drawBorder(1.0f, 0.0f, f10, f4, f11, color5.getRGB());
                object2 = Unit.INSTANCE;
                {}
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally((Closeable)object, throwable);
            }
        }
        if (!bl2) {
            color = new Color(((Number)this.redValue.get()).intValue(), ((Number)this.greenValue.get()).intValue(), ((Number)this.blueValue.get()).intValue(), ((Number)this.alphaValue.get()).intValue());
            {}
        } else {
            color = Color.black;
        }
        object = color;
        Object object3 = RainbowShader.Companion;
        if (TabGUI.GCGChMIxVQzmkzkw(((Number)this.rainbowX.get()).floatValue(), 0.0f) == 0) {
            f3 = 0.0f;
            {}
        } else {
            f3 = f2 = 1.0f / ((Number)this.rainbowX.get()).floatValue();
        }
        if (TabGUI.GCGChMIxVQzmkzkw(((Number)this.rainbowY.get()).floatValue(), 0.0f) == 0) {
            f = 0.0f;
            {}
        } else {
            f = 1.0f / ((Number)this.rainbowY.get()).floatValue();
        }
        float f12 = f;
        float f13 = (float)(System.currentTimeMillis() % 10000L) / 10000.0f;
        bl = false;
        rainbowShader2 = RainbowShader.INSTANCE;
        if (bl2) {
            rainbowShader2.setStrengthX(f3);
            rainbowShader2.setStrengthY(f12);
            rainbowShader2.setOffset(f13);
            rainbowShader2.startShader();
        }
        object3 = rainbowShader2;
        boolean bl5 = false;
        Throwable throwable = null;
        try {
            Object object4 = (RainbowShader)object3;
            bl = false;
            RenderUtils.drawRect(1.0f, 1.0f + this.tabY - 1.0f, ((Number)this.width.get()).floatValue(), this.tabY + ((Number)this.tabHeight.get()).floatValue(), (Color)object);
            object4 = Unit.INSTANCE;
            {}
        }
        catch (Throwable throwable3) {
            throwable = throwable3;
            throw throwable3;
        }
        finally {
            CloseableKt.closeFinally((Closeable)object3, throwable);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        float f14 = 1.0f;
        Iterable iterable = this.tabs;
        boolean bl6 = false;
        int n = 0;
        for (Object tabObject : iterable) {
            int n2;
            float f15;
            String string;
            String string2;
            int n3 = n++;
            boolean bl7 = false;
            if (n3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int n4 = n3;
            Tab tab = (Tab)tabObject;
            int n5 = n4;
            boolean bl8 = false;
            if (((Boolean)this.upperCaseValue.get()).booleanValue()) {
                String string3 = tab.getTabName();
                boolean bl9 = false;
                String string4 = string3;
                if (string4 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string5 = string4.toUpperCase();
                string2 = string = string5;
                Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toUpperCase()");
                {}
            } else {
                string2 = string = tab.getTabName();
            }
            if (this.getSide().getHorizontal() == Side.Horizontal.RIGHT) {
                f15 = ((Number)this.width.get()).floatValue() - (float)iFontRenderer.getStringWidth(string) - tab.getTextFade() - 3.0f;
                {}
            } else {
                f15 = tab.getTextFade() + 5.0f;
            }
            float f16 = f15;
            float f17 = f14 + ((Number)this.textPositionY.get()).floatValue();
            if (this.selectedCategory == n5) {
                n2 = 0xFFFFFF;
                {}
            } else {
                n2 = new Color(210, 210, 210).getRGB();
            }
            int n6 = n2;
            iFontRenderer.drawString(string, f16, f17, n6, (Boolean)this.textShadow.get());
            if (((Boolean)this.arrowsValue.get()).booleanValue()) {
                if (this.getSide().getHorizontal() == Side.Horizontal.RIGHT) {
                    String string6;
                    if (!this.categoryMenu && this.selectedCategory == n5) {
                        string6 = ">";
                        {}
                    } else {
                        string6 = "<";
                    }
                    iFontRenderer.drawString(string6, 3.0f, f14 + 2.0f, 0xFFFFFF, (Boolean)this.textShadow.get());
                    {}
                } else {
                    String string7;
                    if (!this.categoryMenu && this.selectedCategory == n5) {
                        string7 = "<";
                        {}
                    } else {
                        string7 = ">";
                    }
                    iFontRenderer.drawString(string7, ((Number)this.width.get()).floatValue() - 8.0f, f14 + 2.0f, 0xFFFFFF, (Boolean)this.textShadow.get());
                }
            }
            if (n5 == this.selectedCategory && !this.categoryMenu) {
                float f18;
                if (this.getSide().getHorizontal() == Side.Horizontal.RIGHT) {
                    f18 = 1.0f - (float)tab.getMenuWidth();
                    {}
                } else {
                    f18 = ((Number)this.width.get()).floatValue() + 5.0f;
                }
                float f19 = f18;
                Object object5 = object;
                Intrinsics.checkExpressionValueIsNotNull(object5, "rectColor");
                int n7 = ((Color)object5).getRGB();
                int n8 = color3.getRGB();
                Color color6 = color4;
                Intrinsics.checkExpressionValueIsNotNull(color6, "borderColor");
                tab.drawTab(f19, f14, n7, n8, color6.getRGB(), ((Number)this.borderStrength.get()).floatValue(), (Boolean)this.upperCaseValue.get(), iFontRenderer, (Boolean)this.borderRainbow.get(), bl2);
            }
            f14 += ((Number)this.tabHeight.get()).floatValue();
            if (-" ".length() != 4) continue;
            return null;
        }
        AWTFontRenderer.Companion.setAssumeNonVolatile(false);
        return new Border(1.0f, 0.0f, ((Number)this.width.get()).floatValue(), f4);
    }

    @Override
    public void handleKey(char c, int n) {
        switch (n) {
            case 200: {
                this.parseAction(Action.UP);
                if (-4 < 0) break;
                return;
            }
            case 208: {
                this.parseAction(Action.DOWN);
                if (-" ".length() == -" ".length()) break;
                return;
            }
            case 205: {
                Action action;
                if (this.getSide().getHorizontal() == Side.Horizontal.RIGHT) {
                    action = Action.LEFT;
                    {}
                } else {
                    action = Action.RIGHT;
                }
                this.parseAction(action);
                if (0 == 0) break;
                return;
            }
            case 203: {
                Action action;
                if (this.getSide().getHorizontal() == Side.Horizontal.RIGHT) {
                    action = Action.RIGHT;
                    {}
                } else {
                    action = Action.LEFT;
                }
                this.parseAction(action);
                if (" ".length() != "  ".length()) break;
                return;
            }
            case 28: {
                this.parseAction(Action.TOGGLE);
                if (" ".length() == " ".length()) break;
                return;
            }
        }
    }

    public final void updateAnimation() {
        float f;
        int n = RenderUtils.deltaTime;
        float f2 = ((Number)this.tabHeight.get()).floatValue() * (float)this.selectedCategory;
        if ((int)this.tabY != (int)f2) {
            if (TabGUI.gVRcmjbbforAlMIk(f2, this.tabY) > 0) {
                this.tabY += 0.1f * (float)n;
                {}
            } else {
                this.tabY -= 0.1f * (float)n;
                {}
            }
        } else {
            this.tabY = f2;
        }
        if ((int)this.itemY != (int)(f = ((Number)this.tabHeight.get()).floatValue() * (float)this.selectedModule)) {
            if (TabGUI.gVRcmjbbforAlMIk(f, this.itemY) > 0) {
                this.itemY += 0.1f * (float)n;
                {}
            } else {
                this.itemY -= 0.1f * (float)n;
                {}
            }
        } else {
            this.itemY = f;
        }
        if (this.categoryMenu) {
            this.itemY = 0.0f;
        }
        if (((Boolean)this.textFade.get()).booleanValue()) {
            Iterable iterable = this.tabs;
            boolean bl = false;
            int n2 = 0;
            for (Object t : iterable) {
                int n3 = n2++;
                boolean bl2 = false;
                if (n3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int n4 = n3;
                Tab tab = (Tab)t;
                int n5 = n4;
                boolean bl3 = false;
                if (n5 == this.selectedCategory) {
                    if (TabGUI.yptbsorPVOB(tab.getTextFade(), 4) < 0) {
                        Tab tab2 = tab;
                        tab2.setTextFade(tab2.getTextFade() + 0.05f * (float)n);
                    }
                    if (TabGUI.gVRcmjbbforAlMIk(tab.getTextFade(), 4) > 0) {
                        tab.setTextFade(4.0f);
                        {}
                    }
                } else {
                    if (TabGUI.gVRcmjbbforAlMIk(tab.getTextFade(), 0.0f) > 0) {
                        Tab tab3 = tab;
                        tab3.setTextFade(tab3.getTextFade() - 0.05f * (float)n);
                    }
                    if (TabGUI.yptbsorPVOB(tab.getTextFade(), 0.0f) < 0) {
                        tab.setTextFade(0.0f);
                    }
                }
                if (0 == 0) continue;
                return;
            }
            {}
        } else {
            for (Tab tab : this.tabs) {
                if (TabGUI.gVRcmjbbforAlMIk(tab.getTextFade(), 0.0f) > 0) {
                    Tab tab4 = tab;
                    tab4.setTextFade(tab4.getTextFade() - 0.05f * (float)n);
                }
                if (TabGUI.yptbsorPVOB(tab.getTextFade(), 0.0f) < 0) {
                    tab.setTextFade(0.0f);
                }
                if (-" ".length() <= 0) continue;
                return;
            }
        }
    }

    public final void parseAction(Action action) {
        boolean bl = false;
        switch (TabGUI$WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1: {
                if (this.categoryMenu) {
                    TabGUI tabGUI = this;
                    tabGUI.selectedCategory += -1;
                    int cfr_ignored_0 = tabGUI.selectedCategory;
                    if (this.selectedCategory >= 0) break;
                    this.selectedCategory = this.tabs.size() - 1;
                    this.tabY = ((Number)this.tabHeight.get()).floatValue() * (float)this.selectedCategory;
                    if (" ".length() >= 0) break;
                    return;
                }
                TabGUI tabGUI = this;
                tabGUI.selectedModule += -1;
                int cfr_ignored_1 = tabGUI.selectedModule;
                if (this.selectedModule < 0) {
                    this.selectedModule = this.tabs.get(this.selectedCategory).getModules().size() - 1;
                    this.itemY = ((Number)this.tabHeight.get()).floatValue() * (float)this.selectedModule;
                }
                if (-" ".length() <= (0x25 & (0x25 ^ -" ".length()))) break;
                return;
            }
            case 2: {
                if (this.categoryMenu) {
                    TabGUI tabGUI = this;
                    ++tabGUI.selectedCategory;
                    int cfr_ignored_2 = tabGUI.selectedCategory;
                    if (this.selectedCategory <= this.tabs.size() - 1) break;
                    this.selectedCategory = 0;
                    this.tabY = ((Number)this.tabHeight.get()).floatValue() * (float)this.selectedCategory;
                    if (" ".length() > -" ".length()) break;
                    return;
                }
                TabGUI tabGUI = this;
                ++tabGUI.selectedModule;
                int cfr_ignored_3 = tabGUI.selectedModule;
                if (this.selectedModule > this.tabs.get(this.selectedCategory).getModules().size() - 1) {
                    this.selectedModule = 0;
                    this.itemY = ((Number)this.tabHeight.get()).floatValue() * (float)this.selectedModule;
                }
                if ((0x22 & (0x22 ^ -" ".length())) == 0) break;
                return;
            }
            case 3: {
                if (this.categoryMenu) break;
                this.categoryMenu = true;
                if ("  ".length() != 0) break;
                return;
            }
            case 4: {
                if (!this.categoryMenu) {
                    bl = true;
                    if (null == null) break;
                    return;
                }
                this.categoryMenu = false;
                this.selectedModule = 0;
                if ((0x1D & (0x1D ^ -" ".length())) >= 0) break;
                return;
            }
            case 5: {
                if (this.categoryMenu) break;
                bl = true;
                if ("   ".length() > 0) break;
                return;
            }
        }
        if (bl) {
            int n = this.selectedModule;
            this.tabs.get(this.selectedCategory).getModules().get(n).toggle();
        }
    }

    public TabGUI(double d, double d2) {
        super(d, d2, 0.0f, null, 12, null);
        List list;
        this.rainbowX = new FloatValue("Rainbow-X", -1000.0f, -2000.0f, 2000.0f);
        this.rainbowY = new FloatValue("Rainbow-Y", -1000.0f, -2000.0f, 2000.0f);
        this.redValue = new IntegerValue("Rectangle Red", 0, 0, 255);
        this.greenValue = new IntegerValue("Rectangle Green", 148, 0, 255);
        this.blueValue = new IntegerValue("Rectangle Blue", 255, 0, 255);
        this.alphaValue = new IntegerValue("Rectangle Alpha", 140, 0, 255);
        this.rectangleRainbow = new BoolValue("Rectangle Rainbow", false);
        this.backgroundRedValue = new IntegerValue("Background Red", 0, 0, 255);
        this.backgroundGreenValue = new IntegerValue("Background Green", 0, 0, 255);
        this.backgroundBlueValue = new IntegerValue("Background Blue", 0, 0, 255);
        this.backgroundAlphaValue = new IntegerValue("Background Alpha", 150, 0, 255);
        this.borderValue = new BoolValue("Border", true);
        this.borderStrength = new FloatValue("Border Strength", 2.0f, 1.0f, 5.0f);
        this.borderRedValue = new IntegerValue("Border Red", 0, 0, 255);
        this.borderGreenValue = new IntegerValue("Border Green", 0, 0, 255);
        this.borderBlueValue = new IntegerValue("Border Blue", 0, 0, 255);
        this.borderAlphaValue = new IntegerValue("Border Alpha", 150, 0, 255);
        this.borderRainbow = new BoolValue("Border Rainbow", false);
        this.arrowsValue = new BoolValue("Arrows", true);
        IFontRenderer iFontRenderer = Fonts.font35;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.font35");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.textShadow = new BoolValue("TextShadow", false);
        this.textFade = new BoolValue("TextFade", true);
        this.textPositionY = new FloatValue("TextPosition-Y", 2.0f, 0.0f, 5.0f);
        this.width = new FloatValue("Width", 60.0f, 55.0f, 100.0f);
        this.tabHeight = new FloatValue("TabHeight", 12.0f, 10.0f, 15.0f);
        this.upperCaseValue = new BoolValue("UpperCase", false);
        TabGUI tabGUI = this;
        boolean bl = false;
        this.tabs = list = (List)new ArrayList();
        this.categoryMenu = true;
        for (ModuleCategory moduleCategory : ModuleCategory.values()) {
            Tab tab = new Tab(moduleCategory.getDisplayName());
            Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            Collection collection2 = new ArrayList();
            boolean bl3 = false;
            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                boolean bl4;
                Object t = iterator2.next();
                Module module = (Module)t;
                boolean bl5 = false;
                if (moduleCategory == module.getCategory()) {
                    bl4 = true;
                    {}
                } else {
                    bl4 = false;
                }
                if (!bl4) continue;
                collection2.add(t);
                if ("  ".length() >= (0x5A & (0x5A ^ -" ".length()))) continue;
                throw null;
            }
            iterable = (List)collection2;
            bl2 = false;
            for (Object moduleEntry : iterable) {
                Module module = (Module)moduleEntry;
                boolean bl6 = false;
                tab.getModules().add(module);
                if (-" ".length() == -" ".length()) continue;
                throw null;
            }
            this.tabs.add(tab);
            if ("  ".length() > " ".length()) continue;
            throw null;
        }
    }

    public TabGUI(double d, double d2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? 5.0 : d), (((n & 2) != 0) ? 25.0 : d2));
    }

    public TabGUI() {
        this(0.0, 0.0, 3, (DefaultConstructorMarker)null);
    }

    public static final void access$setItemY$p(TabGUI tabGUI, float f) {
        tabGUI.itemY = f;
    }

    private static int GCGChMIxVQzmkzkw(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int gVRcmjbbforAlMIk(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int yptbsorPVOB(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JV\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006&"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/TabGUI$Tab;", "", "tabName", "", "(Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/TabGUI;Ljava/lang/String;)V", "menuWidth", "", "getMenuWidth", "()I", "setMenuWidth", "(I)V", "modules", "", "Lnet/ccbluex/liquidbounce/features/module/Module;", "getModules", "()Ljava/util/List;", "getTabName", "()Ljava/lang/String;", "textFade", "", "getTextFade", "()F", "setTextFade", "(F)V", "drawTab", "", "x", "y", "color", "backgroundColor", "borderColor", "borderStrength", "upperCase", "", "fontRenderer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;", "borderRainbow", "rectRainbow", "LiquidBounce"})
    private final class Tab {
        @NotNull
        public final List<Module> modules;
        public int menuWidth;
        public float textFade;
        @NotNull
        public final String tabName;

        @NotNull
        public final List<Module> getModules() {
            return this.modules;
        }

        public final int getMenuWidth() {
            return this.menuWidth;
        }

        public final void setMenuWidth(int n) {
            this.menuWidth = n;
        }

        public final float getTextFade() {
            return this.textFade;
        }

        public final void setTextFade(float f) {
            this.textFade = f;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public final void drawTab(float f, float f2, int n, int n2, int n3, float f3, boolean bl, @NotNull IFontRenderer iFontRenderer, boolean bl2, boolean bl3) {
            Iterator iterator2;
            float f4;
            float f5;
            float f6;
            RainbowShader rainbowShader;
            boolean bl4;
            Object object;
            Intrinsics.checkParameterIsNotNull(iFontRenderer, "fontRenderer");
            int n4 = 0;
            for (Module module : this.modules) {
                String string;
                String string2;
                boolean bl5;
                IFontRenderer iFontRenderer2;
                String string3;
                IFontRenderer iFontRenderer3 = iFontRenderer;
                if (bl) {
                    string3 = module.getName();
                    iFontRenderer2 = iFontRenderer3;
                    bl5 = false;
                    String string4 = string3;
                    if (string4 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    string2 = string4.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toUpperCase()");
                    iFontRenderer3 = iFontRenderer2;
                    string = string2;
                    {}
                } else {
                    string = module.getName();
                }
                if (iFontRenderer3.getStringWidth(string) + 4 > n4) {
                    String string5;
                    IFontRenderer iFontRenderer4 = iFontRenderer;
                    if (bl) {
                        string3 = module.getName();
                        iFontRenderer2 = iFontRenderer4;
                        bl5 = false;
                        String string6 = string3;
                        if (string6 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        string2 = string6.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toUpperCase()");
                        iFontRenderer4 = iFontRenderer2;
                        string5 = string2;
                        {}
                    } else {
                        string5 = module.getName();
                    }
                    n4 = (int)((float)iFontRenderer4.getStringWidth(string5) + 7.0f);
                }
                if (0 <= "   ".length()) continue;
                return;
            }
            this.menuWidth = n4;
            float f7 = (float)this.modules.size() * ((Number)TabGUI.this.tabHeight.get()).floatValue();
            if (((Boolean)TabGUI.this.borderValue.get()).booleanValue()) {
                float f8;
                float f9;
                float f10;
                object = RainbowShader.Companion;
                if (TabGUI.ncGcftpAqcHxgbpvq(((Number)TabGUI.this.rainbowX.get()).floatValue(), 0.0f) == 0) {
                    f10 = 0.0f;
                    {}
                } else {
                    f10 = f9 = 1.0f / ((Number)TabGUI.this.rainbowX.get()).floatValue();
                }
                if (TabGUI.ncGcftpAqcHxgbpvq(((Number)TabGUI.this.rainbowY.get()).floatValue(), 0.0f) == 0) {
                    f8 = 0.0f;
                    {}
                } else {
                    f8 = 1.0f / ((Number)TabGUI.this.rainbowY.get()).floatValue();
                }
                float f11 = f8;
                float f12 = (float)(System.currentTimeMillis() % 10000L) / 10000.0f;
                bl4 = false;
                rainbowShader = RainbowShader.INSTANCE;
                if (bl2) {
                    rainbowShader.setStrengthX(f10);
                    rainbowShader.setStrengthY(f11);
                    rainbowShader.setOffset(f12);
                    rainbowShader.startShader();
                }
                object = rainbowShader;
                boolean bl6 = false;
                Throwable throwable = null;
                try {
                    Object object2 = (RainbowShader)object;
                    bl4 = false;
                    RenderUtils.drawBorder(f - 1.0f, f2 - 1.0f, f + (float)this.menuWidth - 2.0f, f2 + f7 - 1.0f, f3, n3);
                    object2 = Unit.INSTANCE;
                    {}
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    CloseableKt.closeFinally((Closeable)object, throwable);
                }
            }
            RenderUtils.drawRect(f - 1.0f, f2 - 1.0f, f + (float)this.menuWidth - 2.0f, f2 + f7 - 1.0f, n2);
            object = RainbowShader.Companion;
            if (TabGUI.ncGcftpAqcHxgbpvq(((Number)TabGUI.this.rainbowX.get()).floatValue(), 0.0f) == 0) {
                f6 = 0.0f;
                {}
            } else {
                f6 = f5 = 1.0f / ((Number)TabGUI.this.rainbowX.get()).floatValue();
            }
            if (TabGUI.ncGcftpAqcHxgbpvq(((Number)TabGUI.this.rainbowY.get()).floatValue(), 0.0f) == 0) {
                f4 = 0.0f;
                {}
            } else {
                f4 = 1.0f / ((Number)TabGUI.this.rainbowY.get()).floatValue();
            }
            float f13 = f4;
            float f14 = (float)(System.currentTimeMillis() % 10000L) / 10000.0f;
            bl4 = false;
            rainbowShader = RainbowShader.INSTANCE;
            if (bl3) {
                rainbowShader.setStrengthX(f6);
                rainbowShader.setStrengthY(f13);
                rainbowShader.setOffset(f14);
                rainbowShader.startShader();
            }
            object = rainbowShader;
            boolean bl7 = false;
            Throwable throwable = null;
            try {
                RainbowShader activeShader = (RainbowShader)object;
                bl4 = false;
                RenderUtils.drawRect(f - 1.0f, f2 + TabGUI.this.itemY - 1.0f, f + (float)this.menuWidth - 2.0f, f2 + TabGUI.this.itemY + ((Number)TabGUI.this.tabHeight.get()).floatValue() - 1.0f, n);
                Unit ignoredShaderUnit = Unit.INSTANCE;
                {}
            }
            catch (Throwable throwable3) {
                throwable = throwable3;
                throw throwable3;
            }
            finally {
                CloseableKt.closeFinally((Closeable)object, throwable);
            }
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            object = this.modules;
            bl7 = false;
            int n5 = 0;
            iterator2 = ((java.util.List)object).iterator();
            while (iterator2.hasNext()) {
                String string;
                int n6;
                Object t = iterator2.next();
                int n7 = n5++;
                boolean bl8 = false;
                if (n7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int n8 = n7;
                Module module = (Module)t;
                int n9 = n8;
                boolean bl9 = false;
                if (module.getState()) {
                    n6 = 0xFFFFFF;
                    {}
                } else {
                    n6 = new Color(205, 205, 205).getRGB();
                }
                int n10 = n6;
                IFontRenderer iFontRenderer5 = iFontRenderer;
                if (bl) {
                    String string7;
                    String string8 = module.getName();
                    IFontRenderer iFontRenderer6 = iFontRenderer5;
                    boolean bl10 = false;
                    String string9 = string8;
                    if (string9 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    string7 = string9.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(string7, "(this as java.lang.String).toUpperCase()");
                    iFontRenderer5 = iFontRenderer6;
                    string = string7;
                    {}
                } else {
                    string = module.getName();
                }
                iFontRenderer5.drawString(string, f + 2.0f, f2 + ((Number)TabGUI.this.tabHeight.get()).floatValue() * (float)n9 + ((Number)TabGUI.this.textPositionY.get()).floatValue(), n10, (Boolean)TabGUI.this.textShadow.get());
                if ("   ".length() > "  ".length()) continue;
                return;
            }
        }

        @NotNull
        public final String getTabName() {
            return this.tabName;
        }

        public Tab(String string) {
            List list;
            Intrinsics.checkParameterIsNotNull(string, "tabName");
            this.tabName = string;
            Tab tab = this;
            boolean bl = false;
            this.modules = list = (List)new ArrayList();
        }

        
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/TabGUI$Action;", "", "(Ljava/lang/String;I)V", "UP", "DOWN", "LEFT", "RIGHT", "TOGGLE", "LiquidBounce"})
    public static enum Action {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        TOGGLE;


        




    }

    private static int ncGcftpAqcHxgbpvq(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

