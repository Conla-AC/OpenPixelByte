/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Gui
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
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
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
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.StringUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

@SideOnly(value=Side.CLIENT)
public class SlowlyStyle
extends Style {
    public boolean mouseDown;
    public boolean rightMouseDown;

    public static float drawSlider(float f, float f2, float f3, int n, int n2, int n3, int n4, int n5, Color color) {
        float f4 = Math.max(f2, Math.min(f, f3));
        float f5 = (float)n + (float)n3 * (f4 - f2) / (f3 - f2);
        RenderUtils.drawRect(n, n2, n + n3, n2 + 2, Integer.MAX_VALUE);
        RenderUtils.drawRect((float)n, (float)n2, f5, (float)(n2 + 2), color);
        RenderUtils.drawFilledCircle((int)f5, n2 + 1, 3.0f, color);
        if (n4 >= n && n4 <= n + n3 && n5 >= n2 && n5 <= n2 + 3 && Mouse.isButtonDown(0)) {
            double d = WMathHelper.clamp_double(((double)n4 - (double)n) / ((double)n3 - 3.0), 0.0, 1.0);
            BigDecimal bigDecimal = new BigDecimal(Double.toString((double)f2 + (double)(f3 - f2) * d));
            bigDecimal = bigDecimal.setScale(2, 4);
            return bigDecimal.floatValue();
        }
        return f;
    }

    @Override
    public void drawPanel(int n, int n2, Panel panel) {
        RenderUtils.drawBorderedRect(panel.getX(), (float)panel.getY() - 3.0f, (float)panel.getX() + (float)panel.getWidth(), (float)panel.getY() + 17.0f, 3.0f, new Color(42, 57, 79).getRGB(), new Color(42, 57, 79).getRGB());
        if (panel.getFade() > 0) {
            RenderUtils.drawBorderedRect(panel.getX(), (float)panel.getY() + 17.0f, (float)panel.getX() + (float)panel.getWidth(), panel.getY() + 19 + panel.getFade(), 3.0f, new Color(54, 71, 96).getRGB(), new Color(54, 71, 96).getRGB());
            RenderUtils.drawBorderedRect(panel.getX(), panel.getY() + 17 + panel.getFade(), (float)panel.getX() + (float)panel.getWidth(), panel.getY() + 19 + panel.getFade() + 5, 3.0f, new Color(42, 57, 79).getRGB(), new Color(42, 57, 79).getRGB());
        }
        GlStateManager.func_179117_G();
        float f = Fonts.font35.getStringWidth("\u00a7f" + StringUtils.func_76338_a((String)panel.getName()));
        Fonts.font35.drawString(panel.getName(), (int)((float)panel.getX() - (f - 100.0f) / 2.0f), panel.getY() + 7 - 3, Color.WHITE.getRGB());
    }

    @Override
    public void drawDescription(int n, int n2, String string) {
        int n3 = Fonts.font35.getStringWidth(string);
        RenderUtils.drawBorderedRect(n + 9, n2, n + n3 + 14, n2 + Fonts.font35.getFontHeight() + 3, 3.0f, new Color(42, 57, 79).getRGB(), new Color(42, 57, 79).getRGB());
        GlStateManager.func_179117_G();
        Fonts.font35.drawString(string, n + 12, n2 + Fonts.font35.getFontHeight() / 2, Color.WHITE.getRGB());
    }

    @Override
    public void drawButtonElement(int n, int n2, ButtonElement buttonElement) {
        Color color;
        int n3 = buttonElement.getX() - 1;
        int n4 = buttonElement.getY() - 1;
        int n5 = buttonElement.getX() + buttonElement.getWidth() + 1;
        int n6 = buttonElement.getY() + buttonElement.getHeight() + 1;
        if (buttonElement.getColor() != Integer.MAX_VALUE) {
            color = new Color(7, 152, 252);
            {}
        } else {
            color = new Color(54, 71, 96);
        }
        Gui.func_73734_a((int)n3, (int)n4, (int)n5, (int)n6, (int)this.hoverColor(color, buttonElement.hoverTime).getRGB());
        GlStateManager.func_179117_G();
        Fonts.font35.drawString(buttonElement.getDisplayName(), buttonElement.getX() + 5, buttonElement.getY() + 5, Color.WHITE.getRGB());
    }

    @Override
    public void drawModuleElement(int n, int n2, ModuleElement moduleElement) {
        Gui.func_73734_a((int)(moduleElement.getX() - 1), (int)(moduleElement.getY() - 1), (int)(moduleElement.getX() + moduleElement.getWidth() + 1), (int)(moduleElement.getY() + moduleElement.getHeight() + 1), (int)this.hoverColor(new Color(54, 71, 96), moduleElement.hoverTime).getRGB());
        Gui.func_73734_a((int)(moduleElement.getX() - 1), (int)(moduleElement.getY() - 1), (int)(moduleElement.getX() + moduleElement.getWidth() + 1), (int)(moduleElement.getY() + moduleElement.getHeight() + 1), (int)this.hoverColor(new Color(7, 152, 252, moduleElement.slowlyFade), moduleElement.hoverTime).getRGB());
        GlStateManager.func_179117_G();
        Fonts.font35.drawString(moduleElement.getDisplayName(), moduleElement.getX() + 5, moduleElement.getY() + 5, Color.WHITE.getRGB());
        List<Value<?>> list = moduleElement.getModule().getValues();
        if (!list.isEmpty()) {
            Fonts.font35.drawString(">", moduleElement.getX() + moduleElement.getWidth() - 8, moduleElement.getY() + 5, Color.WHITE.getRGB());
            if (moduleElement.isShowSettings()) {
                if (SlowlyStyle.KyOwVlTzCn(moduleElement.getSettingsWidth(), 0.0f) > 0 && moduleElement.slowlySettingsYPos > moduleElement.getY() + 6) {
                    RenderUtils.drawBorderedRect(moduleElement.getX() + moduleElement.getWidth() + 4, moduleElement.getY() + 6, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth(), moduleElement.slowlySettingsYPos + 2, 3.0f, new Color(54, 71, 96).getRGB(), new Color(54, 71, 96).getRGB());
                }
                moduleElement.slowlySettingsYPos = moduleElement.getY() + 6;
                for (Value<?> value : list) {
                    Object object;
                    int n3;
                    Object object2;
                    Object object3;
                    float f;
                    Object object4;
                    boolean bl = value.get() instanceof Number;
                    if (!value.getDisplayable()) {
                        if ("   ".length() <= "   ".length()) continue;
                        return;
                    }
                    if (bl) {
                        AWTFontRenderer.Companion.setAssumeNonVolatile(false);
                    }
                    if (value instanceof BoolValue) {
                        int n4;
                        object4 = value.getName();
                        f = Fonts.font35.getStringWidth((String)object4);
                        if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), f + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f + 8.0f);
                        }
                        if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && SlowlyStyle.UQRAwvPgIjDaohD(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= moduleElement.slowlySettingsYPos && n2 <= moduleElement.slowlySettingsYPos + 12 && Mouse.isButtonDown(0) && moduleElement.isntPressed()) {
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
                        int n5 = moduleElement.getX() + moduleElement.getWidth() + 6;
                        int n6 = moduleElement.slowlySettingsYPos + 2;
                        if (((Boolean)((BoolValue)value).get()).booleanValue()) {
                            n4 = Color.WHITE.getRGB();
                            {}
                        } else {
                            n4 = Integer.MAX_VALUE;
                        }
                        Fonts.font35.drawString((String)object4, n5, n6, n4);
                        moduleElement.slowlySettingsYPos += 11;
                        {}
                    } else if (value instanceof ListValue) {
                        int n7;
                        String string;
                        object4 = (ListValue)value;
                        String string2 = value.getName();
                        float f2 = Fonts.font35.getStringWidth(string2);
                        if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), f2 + 16.0f) < 0) {
                            moduleElement.setSettingsWidth(f2 + 16.0f);
                        }
                        Fonts.font35.drawString(string2, moduleElement.getX() + moduleElement.getWidth() + 6, moduleElement.slowlySettingsYPos + 2, 0xFFFFFF);
                        if (((ListValue)object4).openList) {
                            string = "-";
                            {}
                        } else {
                            string = "+";
                        }
                        float f3 = (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth();
                        if (((ListValue)object4).openList) {
                            n7 = 5;
                            {}
                        } else {
                            n7 = 6;
                        }
                        Fonts.font35.drawString(string, (int)(f3 - (float)n7), moduleElement.slowlySettingsYPos + 2, 0xFFFFFF);
                        if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && SlowlyStyle.UQRAwvPgIjDaohD(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= moduleElement.slowlySettingsYPos && n2 <= moduleElement.slowlySettingsYPos + Fonts.font35.getFontHeight() && Mouse.isButtonDown(0) && moduleElement.isntPressed()) {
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
                        moduleElement.slowlySettingsYPos += Fonts.font35.getFontHeight() + 1;
                        object2 = ((ListValue)object4).getValues();
                        int n8 = ((String[])object2).length;
                        for (n3 = 0; n3 < n8; ++n3) {
                            int n9;
                            object = ((String[])object2)[n3];
                            float f4 = Fonts.font35.getStringWidth("> " + (String)object);
                            if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), f4 + 12.0f) < 0) {
                                moduleElement.setSettingsWidth(f4 + 12.0f);
                            }
                            if (!((ListValue)object4).openList) continue;
                            if (n >= moduleElement.getX() + moduleElement.getWidth() + 4 && SlowlyStyle.UQRAwvPgIjDaohD(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= moduleElement.slowlySettingsYPos + 2 && n2 <= moduleElement.slowlySettingsYPos + 14 && Mouse.isButtonDown(0) && moduleElement.isntPressed()) {
                                ((Value)object4).set(object);
                                mc.getSoundHandler().playSound("gui.button.press", 1.0f);
                            }
                            GlStateManager.func_179117_G();
                            String string3 = "> " + (String)object;
                            int n10 = moduleElement.getX() + moduleElement.getWidth() + 6;
                            int n11 = moduleElement.slowlySettingsYPos + 2;
                            if (((Value)object4).get() != null && ((String)((Value)object4).get()).equalsIgnoreCase((String)object)) {
                                n9 = Color.WHITE.getRGB();
                                {}
                            } else {
                                n9 = Integer.MAX_VALUE;
                            }
                            Fonts.font35.drawString(string3, n10, n11, n9);
                            moduleElement.slowlySettingsYPos += Fonts.font35.getFontHeight() + 1;
                            if ("  ".length() < 4) continue;
                            return;
                        }
                        if (!((ListValue)object4).openList) {
                            ++moduleElement.slowlySettingsYPos;
                        }
                        {}
                    } else if (value instanceof FloatValue) {
                        float f5;
                        object4 = (FloatValue)value;
                        String string = value.getName() + "\u00a7f: " + this.round(((Float)((Value)object4).get()).floatValue());
                        float f6 = Fonts.font35.getStringWidth(string);
                        if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), f6 + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f6 + 8.0f);
                        }
                        if (SlowlyStyle.KyOwVlTzCn(f5 = SlowlyStyle.drawSlider(((Float)((Value)object4).get()).floatValue(), ((FloatValue)object4).getMinimum(), ((FloatValue)object4).getMaximum(), moduleElement.getX() + moduleElement.getWidth() + 8, moduleElement.slowlySettingsYPos + 14, (int)moduleElement.getSettingsWidth() - 12, n, n2, new Color(7, 152, 252)), ((Float)((Value)object4).get()).floatValue()) != 0) {
                            ((Value)object4).set(Float.valueOf(f5));
                        }
                        Fonts.font35.drawString(string, moduleElement.getX() + moduleElement.getWidth() + 6, moduleElement.slowlySettingsYPos + 3, 0xFFFFFF);
                        moduleElement.slowlySettingsYPos += 19;
                        {}
                    } else if (value instanceof IntegerValue) {
                        float f7;
                        Object object5;
                        object4 = (IntegerValue)value;
                        StringBuilder stringBuilder = new StringBuilder().append(value.getName()).append("\u00a7f: ");
                        if (value instanceof BlockValue) {
                            object5 = BlockUtils.getBlockName((Integer)((Value)object4).get()) + " (" + ((Value)object4).get() + ")";
                            {}
                        } else {
                            object5 = (Serializable)((Value)object4).get();
                        }
                        String string = stringBuilder.append(object5).toString();
                        float f8 = Fonts.font35.getStringWidth(string);
                        if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), f8 + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f8 + 8.0f);
                        }
                        if (SlowlyStyle.KyOwVlTzCn(f7 = SlowlyStyle.drawSlider(((Integer)((Value)object4).get()).intValue(), ((IntegerValue)object4).getMinimum(), ((IntegerValue)object4).getMaximum(), moduleElement.getX() + moduleElement.getWidth() + 8, moduleElement.slowlySettingsYPos + 14, (int)moduleElement.getSettingsWidth() - 12, n, n2, new Color(7, 152, 252)), ((Integer)((Value)object4).get()).intValue()) != 0) {
                            ((Value)object4).set((int)f7);
                        }
                        Fonts.font35.drawString(string, moduleElement.getX() + moduleElement.getWidth() + 6, moduleElement.slowlySettingsYPos + 3, 0xFFFFFF);
                        moduleElement.slowlySettingsYPos += 19;
                        {}
                    } else if (value instanceof FontValue) {
                        object4 = (FontValue)value;
                        IFontRenderer iFontRenderer = (IFontRenderer)((Value)object4).get();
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
                                String string;
                                StringBuilder stringBuilder = new StringBuilder().append(((net.ccbluex.liquidbounce.ui.font.Fonts.FontInfo)object2).getName());
                                if (((net.ccbluex.liquidbounce.ui.font.Fonts.FontInfo)object2).getFontSize() != -1) {
                                    string = " - " + ((net.ccbluex.liquidbounce.ui.font.Fonts.FontInfo)object2).getFontSize();
                                    {}
                                } else {
                                    string = "";
                                }
                                object3 = stringBuilder.append(string).toString();
                            }
                        }
                        Fonts.font35.drawString((String)object3, moduleElement.getX() + moduleElement.getWidth() + 6, moduleElement.slowlySettingsYPos + 2, Color.WHITE.getRGB());
                        int n12 = Fonts.font35.getStringWidth((String)object3);
                        if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), n12 + 8) < 0) {
                            moduleElement.setSettingsWidth(n12 + 8);
                        }
                        if ((Mouse.isButtonDown(0) && !this.mouseDown || Mouse.isButtonDown(1) && !this.rightMouseDown) && n >= moduleElement.getX() + moduleElement.getWidth() + 4 && SlowlyStyle.UQRAwvPgIjDaohD(n, (float)(moduleElement.getX() + moduleElement.getWidth()) + moduleElement.getSettingsWidth()) <= 0 && n2 >= moduleElement.slowlySettingsYPos && n2 <= moduleElement.slowlySettingsYPos + 12) {
                            List<IFontRenderer> list2 = Fonts.getFonts();
                            if (Mouse.isButtonDown(0)) {
                                for (n3 = 0; n3 < list2.size(); ++n3) {
                                    object = list2.get(n3);
                                    if (!object.equals(iFontRenderer)) continue;
                                    if (++n3 >= list2.size()) {
                                        n3 = 0;
                                    }
                                    ((Value)object4).set(list2.get(n3));
                                    if ("   ".length() >= "  ".length()) break;
                                    return;
                                }
                                {}
                            } else {
                                for (n3 = list2.size() - 1; n3 >= 0; --n3) {
                                    object = list2.get(n3);
                                    if (!object.equals(iFontRenderer)) continue;
                                    if (--n3 >= list2.size()) {
                                        n3 = 0;
                                    }
                                    if (n3 < 0) {
                                        n3 = list2.size() - 1;
                                    }
                                    ((Value)object4).set(list2.get(n3));
                                    if ((0x3F & (0x3F ^ -" ".length())) == (0x41 & (0x41 ^ -" ".length()))) break;
                                    return;
                                }
                            }
                        }
                        moduleElement.slowlySettingsYPos += 11;
                        {}
                    } else {
                        object4 = value.getName() + "\u00a7f: " + value.get();
                        f = Fonts.font35.getStringWidth((String)object4);
                        if (SlowlyStyle.UQRAwvPgIjDaohD(moduleElement.getSettingsWidth(), f + 8.0f) < 0) {
                            moduleElement.setSettingsWidth(f + 8.0f);
                        }
                        GlStateManager.func_179117_G();
                        Fonts.font35.drawString((String)object4, moduleElement.getX() + moduleElement.getWidth() + 6, moduleElement.slowlySettingsYPos + 4, 0xFFFFFF);
                        moduleElement.slowlySettingsYPos += 12;
                    }
                    if (bl) {
                        AWTFontRenderer.Companion.setAssumeNonVolatile(true);
                    }
                    if ("   ".length() > "  ".length()) continue;
                    return;
                }
                moduleElement.updatePressed();
                this.mouseDown = Mouse.isButtonDown(0);
                this.rightMouseDown = Mouse.isButtonDown(1);
            }
        }
    }

    public BigDecimal round(float f) {
        BigDecimal bigDecimal = new BigDecimal(Float.toString(f));
        bigDecimal = bigDecimal.setScale(2, 4);
        return bigDecimal;
    }

    public Color hoverColor(Color color, int n) {
        int n2 = color.getRed() - n * 2;
        int n3 = color.getGreen() - n * 2;
        int n4 = color.getBlue() - n * 2;
        return new Color(Math.max(n2, 0), Math.max(n3, 0), Math.max(n4, 0), color.getAlpha());
    }

    private static int KyOwVlTzCn(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int UQRAwvPgIjDaohD(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

