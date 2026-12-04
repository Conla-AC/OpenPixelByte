/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.vector.Vector2f
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Locale;
import net.ccbluex.liquidbounce.recovered.custom.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

public class TTFFontRenderer {
    public Font font;
    public boolean fractionalMetrics = false;
    public CharacterData[] regularData;
    public CharacterData[] boldData;
    public CharacterData[] italicsData;
    public int[] colorCodes = new int[32];
    public static final int MARGIN;
    public static final char COLOR_INVOKER;
    public static int RANDOM_OFFSET;

    public TTFFontRenderer(Font font) {
        this(font, 256);
    }

    public TTFFontRenderer(Font font, int n) {
        this(font, n, true);
    }

    public TTFFontRenderer(Font font, int n, boolean bl) {
        this.font = font;
        this.fractionalMetrics = bl;
        this.regularData = this.setup(new CharacterData[n], 0);
        this.boldData = this.setup(new CharacterData[n], 1);
        this.italicsData = this.setup(new CharacterData[n], 2);
    }

    public CharacterData[] setup(CharacterData[] characterDataArray, int n) {
        this.generateColors();
        Font font = this.font.deriveFont(n);
        BufferedImage bufferedImage = new BufferedImage(1, 1, 2);
        Graphics2D graphics2D = (Graphics2D)bufferedImage.getGraphics();
        graphics2D.setFont(font);
        FontMetrics fontMetrics = graphics2D.getFontMetrics();
        for (int i = 0; i < characterDataArray.length; ++i) {
            Object object;
            char c = (char)i;
            Rectangle2D rectangle2D = fontMetrics.getStringBounds(c + "", graphics2D);
            float f = (float)rectangle2D.getWidth() + 8.0f;
            float f2 = (float)rectangle2D.getHeight();
            BufferedImage bufferedImage2 = new BufferedImage(MathHelper.ceiling_double_int(f), MathHelper.ceiling_double_int(f2), 2);
            Graphics2D graphics2D2 = (Graphics2D)bufferedImage2.getGraphics();
            graphics2D2.setFont(font);
            graphics2D2.setColor(new Color(255, 255, 255, 0));
            graphics2D2.fillRect(0, 0, bufferedImage2.getWidth(), bufferedImage2.getHeight());
            graphics2D2.setColor(Color.WHITE);
            graphics2D2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            if (this.fractionalMetrics) {
                object = RenderingHints.VALUE_FRACTIONALMETRICS_ON;
                {}
            } else {
                object = RenderingHints.VALUE_FRACTIONALMETRICS_OFF;
            }
            graphics2D2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, object);
            graphics2D2.drawString(c + "", 4, fontMetrics.getAscent());
            int n2 = GlStateManager.func_179146_y();
            this.createTexture(n2, bufferedImage2);
            characterDataArray[i] = new CharacterData(bufferedImage2.getWidth(), bufferedImage2.getHeight(), n2);
            if ("  ".length() != 0) continue;
            return null;
        }
        return characterDataArray;
    }

    public void createTexture(int n, BufferedImage bufferedImage) {
        int[] nArray = new int[bufferedImage.getWidth() * bufferedImage.getHeight()];
        bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), nArray, 0, bufferedImage.getWidth());
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)(bufferedImage.getWidth() * bufferedImage.getHeight() * 4));
        for (int i = 0; i < bufferedImage.getHeight(); ++i) {
            for (int j = 0; j < bufferedImage.getWidth(); ++j) {
                int n2 = nArray[i * bufferedImage.getWidth() + j];
                byteBuffer.put((byte)(n2 >> 16 & 0xFF));
                byteBuffer.put((byte)(n2 >> 8 & 0xFF));
                byteBuffer.put((byte)(n2 & 0xFF));
                byteBuffer.put((byte)(n2 >> 24 & 0xFF));
                if (" ".length() > 0) continue;
                return;
            }
            if (0 == 0) continue;
            return;
        }
        ((Buffer)byteBuffer).flip();
        GlStateManager.func_179144_i((int)n);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexImage2D(3553, 0, 6408, (int)bufferedImage.getWidth(), (int)bufferedImage.getHeight(), 0, 6408, 5121, (ByteBuffer)byteBuffer);
        GlStateManager.func_179144_i(0);
    }

    public void drawString(String string, float f, float f2, int n) {
        this.renderString(string, f, f2, n, false);
    }

    public void renderString(String string, float f, float f2, int n, boolean bl) {
        int n2;
        if (string.length() == 0) {
            return;
        }
        GL11.glPushMatrix();
        GlStateManager.func_179139_a(0.5, 0.5, 1.0);
        f -= 2.0f;
        f2 -= 2.0f;
        f += 0.5f;
        f2 += 0.5f;
        f *= 2.0f;
        f2 *= 2.0f;
        CharacterData[] characterDataArray = this.regularData;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        int n3 = string.length();
        if (bl) {
            n2 = 4;
            {}
        } else {
            n2 = 1;
        }
        float f3 = n2;
        float f4 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f5 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f6 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f7 = (float)(n & 0xFF) / 255.0f;
        GL11.glColor4f((float)(f5 / f3), (float)(f6 / f3), (float)(f7 / f3), (float)f4);
        for (int i = 0; i < n3; ++i) {
            int n4;
            int n5;
            char c = string.charAt(i);
            if (i > 0) {
                n5 = string.charAt(i - 1);
                {}
            } else {
                n5 = 46;
            }
            if ((n4 = n5) == 167) {
                if (("   ".length() & ("   ".length() ^ -" ".length())) == 0) continue;
                return;
            }
            if (c == '\u00a7' && i < n3) {
                int n6 = "0123456789abcdefklmnor".indexOf(string.toLowerCase(Locale.ENGLISH).charAt(i + 1));
                if (n6 < 16) {
                    bl4 = false;
                    bl3 = false;
                    bl2 = false;
                    characterDataArray = this.regularData;
                    if (n6 < 0 || n6 > 15) {
                        n6 = 15;
                    }
                    if (bl) {
                        n6 += 16;
                    }
                    int n7 = this.colorCodes[n6];
                    GL11.glColor4d((double)((double)(n7 >> 16) / 255.0), (double)((double)(n7 >> 8 & 0xFF) / 255.0), (double)((double)(n7 & 0xFF) / 255.0), (double)f4);
                    {}
                } else if (n6 == 16) {
                    bl4 = true;
                    {}
                } else if (n6 == 17) {
                    characterDataArray = this.boldData;
                    {}
                } else if (n6 == 18) {
                    bl3 = true;
                    {}
                } else if (n6 == 19) {
                    bl2 = true;
                    {}
                } else if (n6 == 20) {
                    characterDataArray = this.italicsData;
                    {}
                } else if (n6 == 21) {
                    double d;
                    double d2;
                    double d3;
                    bl4 = false;
                    bl3 = false;
                    bl2 = false;
                    characterDataArray = this.regularData;
                    if (bl) {
                        d3 = 0.25;
                        {}
                    } else {
                        d3 = 1.0;
                    }
                    double d4 = 1.0 * d3;
                    if (bl) {
                        d2 = 0.25;
                        {}
                    } else {
                        d2 = 1.0;
                    }
                    double d5 = 1.0 * d2;
                    if (bl) {
                        d = 0.25;
                        {}
                    } else {
                        d = 1.0;
                    }
                    GL11.glColor4d((double)d4, (double)d5, (double)(1.0 * d), (double)f4);
                }
                if (-"   ".length() <= 0) continue;
                return;
            }
            if (c > '\u00ff') {
                if (-" ".length() < 0) continue;
                return;
            }
            if (bl4) {
                c = (char)(c + RANDOM_OFFSET);
            }
            this.drawChar(c, characterDataArray, f, f2);
            CharacterData characterData = characterDataArray[c];
            if (bl3) {
                this.drawLine(new Vector2f(0.0f, characterData.height / 2.0f), new Vector2f(characterData.width, characterData.height / 2.0f), 3.0f);
            }
            if (bl2) {
                this.drawLine(new Vector2f(0.0f, characterData.height - 15.0f), new Vector2f(characterData.width, characterData.height - 15.0f), 3.0f);
            }
            f += characterData.width - 8.0f;
            if (null == null) continue;
            return;
        }
        GL11.glPopMatrix();
        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
        GlStateManager.func_179144_i(0);
    }

    public float getWidth(String string) {
        float f = 0.0f;
        CharacterData[] characterDataArray = this.regularData;
        int n = string.length();
        for (int i = 0; i < n; ++i) {
            int n2;
            int n3;
            char c = string.charAt(i);
            if (i > 0) {
                n3 = string.charAt(i - 1);
                {}
            } else {
                n3 = 46;
            }
            if ((n2 = n3) == 167) {
                if (null == null) continue;
                return 0.0f;
            }
            if (c == '\u00a7' && i < n) {
                int n4 = "0123456789abcdefklmnor".indexOf(string.toLowerCase(Locale.ENGLISH).charAt(i + 1));
                if (n4 == 17) {
                    characterDataArray = this.boldData;
                    {}
                } else if (n4 == 20) {
                    characterDataArray = this.italicsData;
                    {}
                } else if (n4 == 21) {
                    characterDataArray = this.regularData;
                }
                if (null == null) continue;
                return 0.0f;
            }
            if (c > '\u00ff') {
                if (null == null) continue;
                return 0.0f;
            }
            CharacterData characterData = characterDataArray[c];
            f += (characterData.width - 8.0f) / 2.0f;
            if (null == null) continue;
            return 0.0f;
        }
        return f + 2.0f;
    }

    public void drawChar(char c, CharacterData[] characterDataArray, float f, float f2) {
        CharacterData characterData = characterDataArray[c];
        characterData.bind();
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex2d((double)f, (double)(f2 + characterData.height));
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex2d((double)(f + characterData.width), (double)(f2 + characterData.height));
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex2d((double)(f + characterData.width), (double)f2);
        GL11.glEnd();
        GL11.glDisable(3042);
        GL11.glPopMatrix();
        GL11.glBindTexture(3553, 0);
    }

    public void drawLine(Vector2f vector2f, Vector2f vector2f2, float f) {
        GL11.glDisable(3553);
        GL11.glLineWidth((float)f);
        GL11.glBegin(1);
        GL11.glVertex2f((float)vector2f.x, (float)vector2f.y);
        GL11.glVertex2f((float)vector2f2.x, (float)vector2f2.y);
        GL11.glEnd();
        GL11.glEnable(3553);
    }

    public void generateColors() {
        for (int i = 0; i < 32; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i >> 0 & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            if (i >= 16) {
                n2 /= 4;
                n3 /= 4;
                n4 /= 4;
            }
            this.colorCodes[i] = (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF;
            if (0 == 0) continue;
            return;
        }
    }

    static {
        COLOR_INVOKER = (char)167;
        MARGIN = 4;
        RANDOM_OFFSET = 1;
    }

    public static class CharacterData {
        public float width;
        public float height;
        public int textureId;

        public CharacterData(float f, float f2, int n) {
            this.width = f;
            this.height = f2;
            this.textureId = n;
        }

        public void bind() {
            GL11.glBindTexture(3553, (int)this.textureId);
        }
    }
}

