/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.util.StringUtils
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.lwjgl.input.Mouse
 */
package net.ccbluex.liquidbounce.ui.client.clickgui.style.styles;

import java.awt.Color;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.clickgui.Panel;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.style.Style;
import net.ccbluex.liquidbounce.ui.font.AWTFontRenderer;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BlockValue;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.StringUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

@SideOnly(value=Side.CLIENT)
public class LiquidBounceStyle
extends Style {
    public boolean mouseDown;
    public boolean rightMouseDown;

    @Override
    public void drawPanel(int n, int n2, Panel panel) {
        RenderUtils.drawBorderedRect(panel.getX(), (float)panel.getY() - 3.0f, (float)panel.getX() + (float)panel.getWidth(), (float)panel.getY() + 17.0f, 3.0f, new Color(97, 95, 95, 34).getRGB(), new Color(20, 20, 20, 174).getRGB());
        float f = Fonts.font35.getStringWidth("\u00a7f" + StringUtils.func_76338_a((String)panel.getName()));
        Fonts.font35.drawString("\u00a7f" + panel.getName(), (int)((float)panel.getX() - (f - 100.0f) / 2.0f), panel.getY() + 7, -16777216);
        if (panel.getScrollbar() && panel.getFade() > 0) {
            RenderUtils.drawRect((float)(panel.getX() - 2), (float)(panel.getY() + 21), (float)panel.getX(), (float)(panel.getY() + 16 + panel.getFade()), Integer.MAX_VALUE);
            RenderUtils.drawRect((float)(panel.getX() - 2), (float)(panel.getY() + 30) + ((float)panel.getFade() - 24.0f) / (float)(panel.getElements().size() - (Integer)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).maxElementsValue.get()) * (float)panel.getDragged() - 10.0f, (float)panel.getX(), (float)(panel.getY() + 40) + ((float)panel.getFade() - 24.0f) / (float)(panel.getElements().size() - (Integer)((ClickGUI)Objects.requireNonNull(LiquidBounce.moduleManager.getModule(ClickGUI.class))).maxElementsValue.get()) * (float)panel.getDragged(), Integer.MIN_VALUE);
            RenderUtils.drawBorderedRect(panel.getX(), (float)panel.getY() + 17.0f, (float)panel.getX() + (float)panel.getWidth(), panel.getY() + 19 + panel.getFade(), 3.0f, new Color(33, 33, 33, 65).getRGB(), new Color(29, 29, 29, 86).getRGB());
            RenderUtils.drawBorderedRect(panel.getX(), panel.getY() + 17 + panel.getFade(), (float)panel.getX() + (float)panel.getWidth(), panel.getY() + 19 + panel.getFade() + 5, 3.0f, new Color(47, 46, 46, 0).getRGB(), new Color(20, 20, 20, 0).getRGB());
        }
    }

    @Override
    public void drawDescription(int n, int n2, String string) {
        int n3 = Fonts.font35.getStringWidth(string);
        RenderUtils.drawBorderedRect(n + 9, n2, n + n3 + 14, n2 + Fonts.fontSFUI35.getFontHeight() + 3, 1.0f, new Color(255, 255, 255, 89).getRGB(), Integer.MIN_VALUE);
        GlStateManager.func_179117_G();
        Fonts.font35.drawString(string, n + 12, n2 + Fonts.font35.getFontHeight() / 2, Integer.MAX_VALUE);
    }

    @Override
    public void drawButtonElement(int n, int n2, ButtonElement buttonElement) {
        GlStateManager.func_179117_G();
        Fonts.font35.drawString(buttonElement.getDisplayName(), (int)((float)buttonElement.getX() - ((float)Fonts.font35.getStringWidth(buttonElement.getDisplayName()) - 100.0f) / 2.0f), buttonElement.getY() + 6, buttonElement.getColor());
    }

    @Override
    public void drawModuleElement(int n, int n2, ModuleElement moduleElement) {
        int n3;
        int n4 = ClickGUI.generateColor().getRGB();
        GlStateManager.func_179117_G();
        String string = moduleElement.getDisplayName();
        int n5 = (int)((float)moduleElement.getX() - ((float)Fonts.font35.getStringWidth(moduleElement.getDisplayName()) - 100.0f) / 2.0f);
        int n6 = moduleElement.getY() + 6;
        if (moduleElement.getModule().getState()) {
            n3 = -1;
            {}
        } else {
            n3 = Integer.MAX_VALUE;
        }
        Fonts.font35.drawString(string, n5, n6, n3);
        List<Value<?>> list = moduleElement.getModule().getValues();
        if (!list.isEmpty()) {
            Fonts.font35.drawString("+", moduleElement.getX() + moduleElement.getWidth() - 8, moduleElement.getY() + moduleElement.getHeight() / 2, Color.WHITE.getRGB());
            if (moduleElement.isShowSettings()) {
                int n7 = moduleElement.getY() + 4;
                for (Value<?> value : list) {
                    Object object;
                    int n8;
                    Object object2;
                    Object object3;
                    float f;
                    Object object4;
                    boolean bl = value.get() instanceof Number;
                    if (!value.getDisplayable()) {
                        if ("   ".length() > 0) continue;
                        return;
                    }
                    if (bl) {
                        AWTFontRenderer.Companion.setAssumeNonVolatile(false);
                    }
                    if (value instanceof BoolValue) {
                        int n9;
                        object4 = value.getName();
                        f = Fonts.font35.getStringWidth((String)object4);
                        if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), f + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f + 8.0f);
                        }
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 14), Integer.MIN_VALUE);
                        if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && LiquidBounceStyle.UxHRxUVfXvXXtmVDi(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= n7 + 2 && n2 <= n7 + 14 && Mouse.isButtonDown(0) && moduleElement.isntPressed()) {
                            boolean bl2;
                            object3 = (BoolValue)value;
                            if (!((Boolean)((Value)object3).get()).booleanValue()) {
                                bl2 = true;
                                {}
                            } else {
                                bl2 = false;
                            }
                            ((Value)object3).set(bl2);
                            mc.getSoundHandler().playSound("gui.button.press", 1.0f);
                        }
                        GlStateManager.func_179117_G();
                        int n10 = moduleElement.getX() + moduleElement.getWidth() + 6;
                        if (((Boolean)((BoolValue)value).get()).booleanValue()) {
                            n9 = -1;
                            {}
                        } else {
                            n9 = Integer.MAX_VALUE;
                        }
                        Fonts.font35.drawString((String)object4, n10, n7 + 4, n9);
                        n7 += 12;
                        {}
                    } else if (value instanceof ListValue) {
                        int n11;
                        String string2;
                        object4 = (ListValue)value;
                        String string3 = value.getName();
                        float f2 = Fonts.font35.getStringWidth(string3);
                        if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), f2 + 16.0f) < 0) {
                            moduleElement.setSettingsWidth(f2 + 16.0f);
                        }
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 14), Integer.MIN_VALUE);
                        GlStateManager.func_179117_G();
                        Fonts.font35.drawString("\u00a7c" + string3, moduleElement.getX() + moduleElement.getWidth() + 6, n7 + 4, 0xFFFFFF);
                        if (((ListValue)object4).openList) {
                            string2 = "-";
                            {}
                        } else {
                            string2 = "+";
                        }
                        float f3 = (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth();
                        if (((ListValue)object4).openList) {
                            n11 = 5;
                            {}
                        } else {
                            n11 = 6;
                        }
                        Fonts.font35.drawString(string2, (int)(f3 - (float)n11), n7 + 4, 0xFFFFFF);
                        if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && LiquidBounceStyle.UxHRxUVfXvXXtmVDi(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= n7 + 2 && n2 <= n7 + 14 && Mouse.isButtonDown(0) && moduleElement.isntPressed()) {
                            boolean bl3;
                            if (!((ListValue)object4).openList) {
                                bl3 = true;
                                {}
                            } else {
                                bl3 = false;
                            }
                            ((ListValue)object4).openList = bl3;
                            mc.getSoundHandler().playSound("gui.button.press", 1.0f);
                        }
                        n7 += 12;
                        object2 = ((ListValue)object4).getValues();
                        int n12 = ((String[])object2).length;
                        for (n8 = 0; n8 < n12; ++n8) {
                            int n13;
                            object = ((String[])object2)[n8];
                            float f4 = Fonts.font35.getStringWidth(">" + (String)object);
                            if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), f4 + 8.0f) < 0) {
                                moduleElement.setSettingsWidth(f4 + 8.0f);
                            }
                            if (!((ListValue)object4).openList) continue;
                            RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 14), Integer.MIN_VALUE);
                            if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && LiquidBounceStyle.UxHRxUVfXvXXtmVDi(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= n7 + 2 && n2 <= n7 + 14 && Mouse.isButtonDown(0) && moduleElement.isntPressed()) {
                                ((Value)object4).set(object);
                                mc.getSoundHandler().playSound("gui.button.press", 1.0f);
                            }
                            GlStateManager.func_179117_G();
                            Fonts.font35.drawString(">", moduleElement.getX() + moduleElement.getWidth() + 6, n7 + 4, Integer.MAX_VALUE);
                            int n14 = moduleElement.getX() + moduleElement.getWidth() + 14;
                            if (((Value)object4).get() != null && ((String)((Value)object4).get()).equalsIgnoreCase((String)object)) {
                                n13 = -1;
                                {}
                            } else {
                                n13 = Integer.MAX_VALUE;
                            }
                            Fonts.font35.drawString((String)object, n14, n7 + 4, n13);
                            n7 += 12;
                            if ("   ".length() == "   ".length()) continue;
                            return;
                        }
                        {}
                    } else if (value instanceof FloatValue) {
                        object4 = (FloatValue)value;
                        String string4 = value.getName() + "\u00a7f: \u00a7c" + this.round(((Float)((Value)object4).get()).floatValue());
                        float f5 = Fonts.font35.getStringWidth(string4);
                        if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), f5 + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f5 + 8.0f);
                        }
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 24), Integer.MIN_VALUE);
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 8), (float)(n7 + 18), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth() - 4.0f, (float)(n7 + 19), Integer.MAX_VALUE);
                        float f6 = (float)(moduleElement.getX() + moduleElement.getWidth()) + (moduleElement.getSettingsWidth() - 12.0f) * (((Float)((Value)object4).get()).floatValue() - ((FloatValue)object4).getMinimum()) / (((FloatValue)object4).getMaximum() - ((FloatValue)object4).getMinimum());
                        RenderUtils.drawRect(8.0f + f6, (float)(n7 + 15), f6 + 11.0f, (float)(n7 + 21), -1);
                        if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && LiquidBounceStyle.UxHRxUVfXvXXtmVDi(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth() - 4.0f) <= 0 && n2 >= n7 + 15 && n2 <= n7 + 21 && Mouse.isButtonDown(0)) {
                            double d = WMathHelper.clamp_double((float)(n - moduleElement.getX() - moduleElement.getWidth() - 8) / (moduleElement.getSettingsWidth() - 12.0f), 0.0, 1.0);
                            ((Value)object4).set(Float.valueOf(this.round((float)((double)((FloatValue)object4).getMinimum() + (double)(((FloatValue)object4).getMaximum() - ((FloatValue)object4).getMinimum()) * d)).floatValue()));
                        }
                        GlStateManager.func_179117_G();
                        Fonts.font35.drawString(string4, moduleElement.getX() + moduleElement.getWidth() + 6, n7 + 4, 0xFFFFFF);
                        n7 += 22;
                        {}
                    } else if (value instanceof IntegerValue) {
                        Object object5;
                        object4 = (IntegerValue)value;
                        StringBuilder stringBuilder = new StringBuilder().append(value.getName()).append("\u00a7f: \u00a7c");
                        if (value instanceof BlockValue) {
                            object5 = BlockUtils.getBlockName((Integer)((Value)object4).get()) + " (" + ((Value)object4).get() + ")";
                            {}
                        } else {
                            object5 = (Serializable)((Value)object4).get();
                        }
                        String string5 = stringBuilder.append(object5).toString();
                        float f7 = Fonts.font35.getStringWidth(string5);
                        if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), f7 + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f7 + 8.0f);
                        }
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 24), Integer.MIN_VALUE);
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 8), (float)(n7 + 18), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth() - 4.0f, (float)(n7 + 19), Integer.MAX_VALUE);
                        float f8 = (float)(moduleElement.getX() + moduleElement.getWidth()) + (moduleElement.getSettingsWidth() - 12.0f) * (float)((Integer)((Value)object4).get() - ((IntegerValue)object4).getMinimum()) / (float)(((IntegerValue)object4).getMaximum() - ((IntegerValue)object4).getMinimum());
                        RenderUtils.drawRect(8.0f + f8, (float)(n7 + 15), f8 + 11.0f, (float)(n7 + 21), -1);
                        if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && LiquidBounceStyle.UxHRxUVfXvXXtmVDi(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= n7 + 15 && n2 <= n7 + 21 && Mouse.isButtonDown(0)) {
                            double d = WMathHelper.clamp_double((float)(n - moduleElement.getX() - moduleElement.getWidth() - 8) / (moduleElement.getSettingsWidth() - 12.0f), 0.0, 1.0);
                            ((Value)object4).set((int)((double)((IntegerValue)object4).getMinimum() + (double)(((IntegerValue)object4).getMaximum() - ((IntegerValue)object4).getMinimum()) * d));
                        }
                        GlStateManager.func_179117_G();
                        Fonts.font35.drawString(string5, moduleElement.getX() + moduleElement.getWidth() + 6, n7 + 4, 0xFFFFFF);
                        n7 += 22;
                        {}
                    } else if (value instanceof FontValue) {
                        object4 = (FontValue)value;
                        IFontRenderer iFontRenderer = (IFontRenderer)((Value)object4).get();
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 14), Integer.MIN_VALUE);
                        object3 = "Font: Unknown";
                        if (iFontRenderer.isGameFontRenderer()) {
                            object2 = iFontRenderer.getGameFontRenderer();
                            object3 = "Font: " + ((net.ccbluex.liquidbounce.ui.font.GameFontRenderer)object2).getDefaultFont().getFont().getName() + " - " + ((net.ccbluex.liquidbounce.ui.font.GameFontRenderer)object2).getDefaultFont().getFont().getSize();
                            {}
                        } else if (iFontRenderer == Fonts.minecraftFont) {
                            object3 = "Font: Minecraft";
                            {}
                        } else {
                            object2 = Fonts.getFontDetails(iFontRenderer);
                            if (object2 != null) {
                                String string6;
                                StringBuilder stringBuilder = new StringBuilder().append(((net.ccbluex.liquidbounce.ui.font.Fonts.FontInfo)object2).getName());
                                if (((net.ccbluex.liquidbounce.ui.font.Fonts.FontInfo)object2).getFontSize() != -1) {
                                    string6 = " - " + ((net.ccbluex.liquidbounce.ui.font.Fonts.FontInfo)object2).getFontSize();
                                    {}
                                } else {
                                    string6 = "";
                                }
                                object3 = stringBuilder.append(string6).toString();
                            }
                        }
                        Fonts.font35.drawString((String)object3, moduleElement.getX() + moduleElement.getWidth() + 6, n7 + 4, Color.WHITE.getRGB());
                        int n15 = Fonts.font35.getStringWidth((String)object3);
                        if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), n15 + 8) < 0) {
                            moduleElement.setSettingsWidth(n15 + 8);
                        }
                        if ((Mouse.isButtonDown(0) && !this.mouseDown || Mouse.isButtonDown(1) && !this.rightMouseDown) && n >= moduleElement.getX() + moduleElement.getWidth() + 4 && LiquidBounceStyle.UxHRxUVfXvXXtmVDi(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= n7 + 4 && n2 <= n7 + 12) {
                            List<IFontRenderer> list2 = Fonts.getFonts();
                            if (Mouse.isButtonDown(0)) {
                                for (n8 = 0; n8 < list2.size(); ++n8) {
                                    object = list2.get(n8);
                                    if (!object.equals(iFontRenderer)) continue;
                                    if (++n8 >= list2.size()) {
                                        n8 = 0;
                                    }
                                    ((Value)object4).set(list2.get(n8));
                                    if (-" ".length() < 0) break;
                                    return;
                                }
                                {}
                            } else {
                                for (n8 = list2.size() - 1; n8 >= 0; --n8) {
                                    object = list2.get(n8);
                                    if (!object.equals(iFontRenderer)) continue;
                                    if (--n8 >= list2.size()) {
                                        n8 = 0;
                                    }
                                    if (n8 < 0) {
                                        n8 = list2.size() - 1;
                                    }
                                    ((Value)object4).set(list2.get(n8));
                                    if (" ".length() > 0) break;
                                    return;
                                }
                            }
                        }
                        n7 += 11;
                        {}
                    } else {
                        object4 = value.getName() + "\u00a7f: \u00a7c" + value.get();
                        f = Fonts.font35.getStringWidth((String)object4);
                        if (LiquidBounceStyle.UxHRxUVfXvXXtmVDi(moduleElement.getSettingsWidth(), f + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f + 8.0f);
                        }
                        RenderUtils.drawRect((float)(moduleElement.getX() + moduleElement.getWidth() + 4), (float)(n7 + 2), (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), (float)(n7 + 14), Integer.MIN_VALUE);
                        GlStateManager.func_179117_G();
                        Fonts.font35.drawString((String)object4, moduleElement.getX() + moduleElement.getWidth() + 6, n7 + 4, 0xFFFFFF);
                        n7 += 12;
                    }
                    if (bl) {
                        AWTFontRenderer.Companion.setAssumeNonVolatile(true);
                    }
                    if ("   ".length() > 0) continue;
                    return;
                }
                moduleElement.updatePressed();
                this.mouseDown = Mouse.isButtonDown(0);
                this.rightMouseDown = Mouse.isButtonDown(1);
                if (LiquidBounceStyle.wBXuUyaPMBAcgpIlctB(moduleElement.getSettingsWidth(), 0.0f) > 0 && n7 > moduleElement.getY() + 4) {
                    RenderUtils.drawBorderedRect(moduleElement.getX() + moduleElement.getWidth() + 4, moduleElement.getY() + 6, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), n7 + 2, 1.0f, Integer.MIN_VALUE, 0);
                }
            }
        }
    }

    public BigDecimal round(float f) {
        BigDecimal bigDecimal = new BigDecimal(Float.toString(f));
        bigDecimal = bigDecimal.setScale(2, 4);
        return bigDecimal;
    }

    private static int wBXuUyaPMBAcgpIlctB(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int UxHRxUVfXvXXtmVDi(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

