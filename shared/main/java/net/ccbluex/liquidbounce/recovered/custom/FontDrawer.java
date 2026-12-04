/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.injection.backend.ClassProviderImpl;
import net.ccbluex.liquidbounce.recovered.custom.ColorUtils;
import net.ccbluex.liquidbounce.recovered.custom.StringUtils;
import net.ccbluex.liquidbounce.recovered.custom.variant1.GLUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

public final class FontDrawer {
    public static final Map<Integer, Font> RUNTIME_FONT_MAP = new HashMap<Integer, Font>();
    public static final int[] COLORS = new int[32];
    public static final int SHADOW_COLOR = ColorUtils.getRGB(0, 0, 0, 50);
    public static boolean RuntimeFontAntiAliasing = true;
    public final Glyph[] glyphs = new Glyph[65536];
    public final Font font;
    public final Font runtimeFont;
    public final int imageSize;
    public final int halfHeight;
    public final boolean antiAliasing;
    public int FONT_HEIGHT;

    public FontDrawer(Font font, boolean bl) {
        this.font = font;
        this.FONT_HEIGHT = font.getSize();
        this.imageSize = font.getSize() + 4;
        this.halfHeight = font.getSize() / 2;
        this.antiAliasing = bl;
        this.runtimeFont = this.getRuntimeFont();
    }

    public static void setRenderingHints(Graphics2D graphics2D, boolean bl) {
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        if (bl) {
            graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            {}
        } else {
            graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        }
        graphics2D.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    }

    public static void drawLine(double d, double d2, double d3, double d4) {
        double d5;
        if (FontDrawer.FLPivrUzZqbTkXMld(d, d3) < 0) {
            d5 = d;
            d = d3;
            d3 = d5;
        }
        if (FontDrawer.FLPivrUzZqbTkXMld(d2, d4) < 0) {
            d5 = d2;
            d2 = d4;
            d4 = d5;
        }
        Tessellator tessellator = Tessellator.func_178181_a();
        IWorldRenderer iWorldRenderer = ClassProviderImpl.INSTANCE.getTessellatorInstance().getWorldRenderer();
        if (GL11.glIsEnabled(3553)) {
            GlStateManager.func_179090_x();
        }
        iWorldRenderer.begin(7, ClassProviderImpl.INSTANCE.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(d, d4, 0.0).endVertex();
        iWorldRenderer.pos(d3, d4, 0.0).endVertex();
        iWorldRenderer.pos(d3, d2, 0.0).endVertex();
        iWorldRenderer.pos(d, d2, 0.0).endVertex();
        tessellator.func_78381_a();
        if (!GL11.glIsEnabled(3553)) {
            GlStateManager.func_179098_w();
        }
    }

    public float DisplayFontWidths(FontDrawer fontDrawer, String string) {
        return fontDrawer.getStringWidth(string);
    }

    public Font getFont() {
        return this.font;
    }

    public float DisplayFontWidths(String string, FontDrawer fontDrawer) {
        return fontDrawer.getStringWidth(string);
    }

    public FontDrawer getDefaultFont() {
        return this;
    }

    public void DisplayFonts(FontDrawer fontDrawer, String string, float f, float f2, int n) {
        fontDrawer.drawString(string, f, f2, n);
    }

    public void DisplayFonts(FontDrawer fontDrawer, String string, int n, int n2, int n3) {
        fontDrawer.drawString(string, n, n2, n3);
    }

    public void DisplayFonts(String string, float f, float f2, int n, FontDrawer fontDrawer) {
        fontDrawer.drawString(string, f, f2, n);
    }

    public void DisplayFonts(String string, float f, float f2, int n) {
        this.drawString(string, f, f2, n);
    }

    public void DisplayFont(String string, float f, float f2, int n) {
        this.drawString(string, f, f2, n);
    }

    public void DisplayFont(FontDrawer fontDrawer, String string, float f, float f2, int n) {
        fontDrawer.drawString(string, f, f2, n);
    }

    public void DisplayFont(FontDrawer fontDrawer, String string, int n, int n2, int n3) {
        fontDrawer.drawString(string, n, n2, n3);
    }

    public void DisplayFont(String string, float f, float f2, int n, FontDrawer fontDrawer) {
        fontDrawer.drawString(string, f, f2, n);
    }

    public void DisplayFont2(FontDrawer fontDrawer, String string, float f, float f2, int n, boolean bl) {
        if (bl) {
            fontDrawer.drawStringWithShadow(string, f, f2, n);
            {}
        } else {
            fontDrawer.drawString(string, f, f2, n);
        }
    }

    public void DisplayFont2(FontDrawer fontDrawer, String string, int n, int n2, int n3) {
        fontDrawer.drawString(string, n, n2, n3);
    }

    public void DisplayFont2(String string, float f, float f2, int n, FontDrawer fontDrawer) {
        fontDrawer.drawString(string, f, f2, n);
    }

    public Font getRuntimeFont() {
        Font font = RUNTIME_FONT_MAP.get(this.FONT_HEIGHT);
        if (font == null) {
            font = new Font("SansSerif", 0, this.FONT_HEIGHT);
            RUNTIME_FONT_MAP.put(this.FONT_HEIGHT, font);
        }
        return font;
    }

    public int getStringWidth(String string) {
        if (string != null && !string.isEmpty()) {
            int n = 0;
            for (int i = 0; i < string.length(); ++i) {
                n += this.getGlyph((char)string.charAt((int)i)).halfWidth;
                if ("  ".length() >= " ".length()) continue;
                return 0x55 & (0x55 ^ -" ".length());
            }
            return n + 2;
        }
        return 0;
    }

    public int getHeight() {
        return this.FONT_HEIGHT;
    }

    public int getHalfHeight() {
        return this.halfHeight;
    }

    public void drawCenteredStringWithShadow(String string, double d, double d2, int n) {
        this.drawStringWithShadow(string, d - (double)this.getStringWidth(string) / 2.0, d2, n);
    }

    public int drawStringWithShadow(String string, float f, float f2, int n) {
        return this.drawStringWithShadow(string, (double)f, (double)f2, n);
    }

    public int drawStringWithShadow(String string, double d, double d2, int n) {
        this.drawString(string, d + 0.5, d2 + 0.5, SHADOW_COLOR, true);
        return this.drawString(string, d, d2, n, false);
    }

    public void drawStringWithShadowDirect(String string, double d, double d2, int n) {
        this.drawStringDirect(string, d + 0.5, d2 + 0.5, SHADOW_COLOR);
        this.drawStringDirect(string, d, d2, n);
    }

    public void drawCenteredString(String string, double d, double d2, int n) {
        this.drawString(string, d - (double)this.getStringWidth(string) / 2.0, d2, n);
    }

    public void drawCenteredString(String string, double d, double d2, int n, boolean bl) {
        this.drawString(string, d - (double)this.getStringWidth(string) / 2.0, d2, n, bl);
    }

    public void drawCenteredString(String string, float f, float f2, int n, boolean bl) {
        this.drawString(string, (double)f - (double)this.getStringWidth(string) / 2.0, (double)f2, n, bl);
    }

    public void drawStringDirect(String string, double d, double d2, int n) {
        if (string != null && !string.isEmpty()) {
            this.preDraw();
            GLUtils.color(n);
            d = (d - 2.0) * 2.0;
            d2 = (d2 - 1.0) * 2.0;
            for (int i = 0; i < string.length(); ++i) {
                Glyph glyph = this.getGlyph(string.charAt(i));
                glyph.draw(d, d2, false);
                d += (double)glyph.width;
                if (-" ".length() < "  ".length()) continue;
                return;
            }
            this.postDraw();
        }
    }

    public void drawString(String string, double d, double d2, int n) {
        this.drawString(string, d, d2, n, false);
    }

    public int drawString(String string, int n, int n2, int n3) {
        return this.drawString(string, n, n2, n3, false);
    }

    public void drawString(String string, float f, float f2, int n) {
        this.drawString(string, f, f2, n, false);
    }

    public int drawString(String string, int n, int n2, int n3, boolean bl) {
        return this.drawString(string, (double)n, (double)n2, n3, bl);
    }

    public int drawString(String string, float f, float f2, int n, boolean bl) {
        return this.drawString(string, (double)f, (double)f2, n, bl);
    }

    public int drawString(String string, double d, double d2, int n, boolean bl) {
        GlStateManager.func_179117_G();
        if (string != null && !string.isEmpty()) {
            if (this.font.getSize() == 18) {
                this.FONT_HEIGHT = 18;
            }
            string = StringUtils.filterEmoji(string);
            this.preDraw();
            GLUtils.color(n);
            d = (d - 2.0) * 2.0;
            d2 = (d2 - 1.0) * 2.0;
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            boolean bl5 = false;
            for (int i = 0; i < string.length(); ++i) {
                Glyph glyph;
                char c = string.charAt(i);
                if (c == '\u00a7') {
                    if (++i >= string.length()) {
                        glyph = this.getGlyph('\u00a7');
                        this.drawGlyph(glyph, d, d2, bl2, bl4, bl5, bl3);
                        d += (double)glyph.width;
                    }
                    if (bl) continue;
                    int n2 = 21;
                    if (i < string.length()) {
                        n2 = "0123456789abcdefklmnor".indexOf(string.charAt(i));
                    }
                    switch (n2) {
                        case 17: {
                            bl2 = true;
                            if ("   ".length() >= (0x28 & (0x29 ^ " ".length() ^ -" ".length()))) break;
                            return "   ".length() & ("   ".length() ^ -" ".length());
                        }
                        case 18: {
                            bl4 = true;
                            if (" ".length() != 4) break;
                            return 0x41 & (0x41 ^ -" ".length());
                        }
                        case 19: {
                            bl5 = true;
                            if ("   ".length() >= 0) break;
                            return 0;
                        }
                        case 20: {
                            bl3 = true;
                            if (4 >= 0) break;
                            return 0;
                        }
                        case 21: {
                            bl2 = false;
                            bl3 = false;
                            bl5 = false;
                            bl4 = false;
                            GLUtils.color(n);
                            if (" ".length() <= 4) break;
                            return 0;
                        }
                        default: {
                            if (n2 >= 16) break;
                            if (n2 == -1) {
                                n2 = 15;
                            }
                            int n3 = COLORS[n2];
                            GLUtils.color(ColorUtils.getRed(n3), ColorUtils.getGreen(n3), ColorUtils.getBlue(n3), ColorUtils.getAlpha(n));
                        }
                    }
                    if ("   ".length() <= "   ".length()) continue;
                    return 0;
                }
                glyph = this.getGlyph(c);
                this.drawGlyph(glyph, d, d2, bl2, bl4, bl5, bl3);
                d += (double)glyph.width;
                if ((0x27 & (0x27 ^ -" ".length())) == 0) continue;
                return 0x43 & (0x43 ^ -" ".length());
            }
            this.postDraw();
            return this.getStringWidth(string);
        }
        return 0;
    }

    public void drawGlyph(Glyph glyph, double d, double d2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (bl) {
            glyph.draw(d + 1.0, d2, bl4);
        }
        glyph.draw(d, d2, bl4);
        if (bl2) {
            double d3 = d2 + (double)this.FONT_HEIGHT / 2.0;
            FontDrawer.drawLine(d, d3 - 1.0, d + (double)glyph.width, d3 + 1.0);
        }
        if (bl3) {
            FontDrawer.drawLine(d, d2 + (double)this.FONT_HEIGHT - 1.0, d + (double)glyph.width, d2 + (double)this.FONT_HEIGHT + 1.0);
        }
    }

    public void preDraw() {
        GLUtils.pushMatrix();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (!GL11.glIsEnabled(3553)) {
            GlStateManager.func_179098_w();
        }
        GlStateManager.func_179139_a(0.5, 0.5, 0.5);
    }

    public void postDraw() {
        GlStateManager.func_179084_k();
        GLUtils.popMatrix();
        GLUtils.resetColor();
    }

    public String trimStringToWidth(String string, int n, boolean bl) {
        int n2;
        int n3;
        StringBuilder stringBuilder = new StringBuilder();
        int n4 = 0;
        if (bl) {
            n3 = string.length() - 1;
            {}
        } else {
            int n5;
            n3 = 0;
        }
        if (bl) {
            n2 = -1;
            {}
        } else {
            n2 = 1;
        }
        int n6 = n2;
        boolean bl2 = false;
        boolean bl3 = false;
        for (int i = 0; i >= 0 && i < string.length() && n4 < n; i += n6) {
            char c = string.charAt(i);
            int n7 = this.getStringWidth(String.valueOf(c));
            if (bl2) {
                bl2 = false;
                if (c != 'l' && c != 'L') {
                    if (c == 'r' || c == 'R') {
                        bl3 = false;
                        {}
                    }
                } else {
                    bl3 = true;
                    {}
                }
            } else if (n7 < 0) {
                bl2 = true;
                {}
            } else {
                n4 += n7;
                if (bl3) {
                    ++n4;
                }
            }
            if (n4 > n) {
                if ("  ".length() >= 0) break;
                return null;
            }
            if (bl) {
                stringBuilder.insert(0, c);
                if ("   ".length() >= "  ".length()) continue;
                return null;
            }
            stringBuilder.append(c);
            if ((0x48 & (0x48 ^ -" ".length())) < "  ".length()) continue;
            return null;
        }
        return stringBuilder.toString();
    }

    public Glyph getGlyph(char c) {
        Glyph glyph = this.glyphs[c];
        if (glyph == null) {
            this.glyphs[c] = glyph = this.createGlyph(c);
        }
        return glyph;
    }

    public Glyph createGlyph(char c) {
        String string = String.valueOf(c);
        BufferedImage bufferedImage = new BufferedImage(this.imageSize, this.imageSize, 2);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        int n = 0;
        if (this.font.canDisplay(c)) {
            FontDrawer.setRenderingHints(graphics2D, this.antiAliasing);
            graphics2D.setFont(this.font);
            {}
        } else {
            FontDrawer.setRenderingHints(graphics2D, RuntimeFontAntiAliasing);
            graphics2D.setFont(this.runtimeFont);
            n = 1;
        }
        FontMetrics fontMetrics = graphics2D.getFontMetrics();
        graphics2D.setColor(Color.WHITE);
        graphics2D.drawString(string, 0, this.FONT_HEIGHT - 1 + n);
        graphics2D.dispose();
        return new Glyph(new DynamicTexture(bufferedImage), fontMetrics.getStringBounds((String)string, (Graphics)graphics2D).getBounds().width);
    }

    static {
        for (int i = 0; i < COLORS.length; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            if (i >= 16) {
                n2 /= 4;
                n3 /= 4;
                n4 /= 4;
            }
            FontDrawer.COLORS[i] = (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | 0xFF;
            if (-4 <= 0) continue;
            break;
        }
    }

    private static int FLPivrUzZqbTkXMld(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    public final class Glyph {
        public final DynamicTexture texture;
        public final int width;
        public final int halfWidth;

        public Glyph(DynamicTexture dynamicTexture, int n) {
            this.texture = dynamicTexture;
            this.width = n;
            this.halfWidth = n / 2;
        }

        public void draw(double d, double d2, boolean bl) {
            double d3;
            GlStateManager.func_179144_i((int)this.texture.func_110552_b());
            if (bl) {
                d3 = 2.0;
                {}
            } else {
                d3 = 0.0;
            }
            double d4 = d3;
            GL11.glBegin(5);
            GL11.glTexCoord2d(0.0, 0.0);
            GL11.glVertex3d((double)(d + d4), (double)d2, 0.0);
            GL11.glTexCoord2d(0.0, 1.0);
            GL11.glVertex3d((double)(d - d4), (double)(d2 + (double)FontDrawer.this.imageSize), 0.0);
            GL11.glTexCoord2d(1.0, 0.0);
            GL11.glVertex3d((double)(d + (double)FontDrawer.this.imageSize + d4), (double)d2, 0.0);
            GL11.glTexCoord2d(1.0, 1.0);
            GL11.glVertex3d((double)(d + (double)FontDrawer.this.imageSize - d4), (double)(d2 + (double)FontDrawer.this.imageSize), 0.0);
            GL11.glEnd();
        }
    }
}

