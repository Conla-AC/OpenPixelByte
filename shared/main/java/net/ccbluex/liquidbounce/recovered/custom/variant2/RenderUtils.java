/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.init.Enchantments
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL14
 */
package net.ccbluex.liquidbounce.recovered.custom.variant2;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public final class RenderUtils
extends MinecraftInstance {
    public static final Map<Integer, Boolean> glCapMap;
    public static final int[] DISPLAY_LISTS_2D;
    public static int deltaTime;

    public static void quickDrawGradientSideways(double d, double d2, double d3, double d4, int n, int n2) {
        GL11.glBegin(7);
        RenderUtils.glColor(n);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glVertex2d((double)d, (double)d4);
        RenderUtils.glColor(n2);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glEnd();
    }

    public static void quickDrawHead(IResourceLocation iResourceLocation, int n, int n2, int n3, int n4) {
        mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtils.drawScaledCustomSizeModalRect(n, n2, 8.0f, 8.0f, 8, 8, n3, -1, 64.0f, 64.0f);
        RenderUtils.drawScaledCustomSizeModalRect(n, n2, 40.0f, 8.0f, 8, 8, n3, -1, 64.0f, 64.0f);
    }

    public static void drawEntityOnScreen(int n, int n2, int n3, IEntityLivingBase iEntityLivingBase) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179142_g();
        GlStateManager.func_179137_b((double)n, (double)n2, 50.0);
        GlStateManager.func_179152_a((float)(-n3), (float)n3, (float)n3);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(0.0, 0.0, 0.0);
        float f = iEntityLivingBase.getRenderYawOffset();
        float f2 = iEntityLivingBase.getRotationYaw();
        float f3 = iEntityLivingBase.getRotationPitch();
        float f4 = iEntityLivingBase.getPrevRotationYawHead();
        float f5 = iEntityLivingBase.getRotationYawHead();
        iEntityLivingBase.setRenderYawOffset(0.0f);
        iEntityLivingBase.setRotationYaw(0.0f);
        iEntityLivingBase.setRotationPitch(90.0f);
        iEntityLivingBase.setRotationYawHead(iEntityLivingBase.getRotationYaw());
        iEntityLivingBase.setPrevRotationYawHead(iEntityLivingBase.getRotationYaw());
        IRenderManager iRenderManager = mc.getRenderManager();
        iRenderManager.setPlayerViewY(180.0f);
        iRenderManager.setRenderShadow(false);
        iRenderManager.renderEntityWithPosYaw(iEntityLivingBase, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        iRenderManager.setRenderShadow(true);
        iEntityLivingBase.setRenderYawOffset(f);
        iEntityLivingBase.setRotationYaw(f2);
        iEntityLivingBase.setRotationPitch(f3);
        iEntityLivingBase.setPrevRotationYawHead(f4);
        iEntityLivingBase.setRotationYawHead(f5);
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g((int)OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g((int)OpenGlHelper.field_77478_a);
    }

    public static void drawHead(IResourceLocation iResourceLocation, int n, int n2, int n3, int n4) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtils.drawScaledCustomSizeModalRect(n, n2, 8.0f, 8.0f, 8, 8, n3, -1, 64.0f, 64.0f);
        RenderUtils.drawScaledCustomSizeModalRect(n, n2, 40.0f, 8.0f, 8, 8, n3, -1, 64.0f, 64.0f);
    }

    public static void drawScaledCustomSizeModalCircle(int n, int n2, float f, float f2, int n3, int n4, int n5, int n6, float f3, float f4) {
        float f5 = 1.0f / f3;
        float f6 = 1.0f / f4;
        ITessellator iTessellator = classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(9, classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));
        float f7 = (float)n5 / 2.0f;
        float f8 = (float)n6 / 2.0f;
        float f9 = ((f + (float)n3) * f5 - f * f5) / 2.0f;
        float f10 = ((f2 + (float)n4) * f6 - f2 * f6) / 2.0f;
        for (int i = 0; i <= 360; i += 10) {
            double d = Math.sin((double)i * Math.PI / 180.0);
            double d2 = Math.cos((double)i * Math.PI / 180.0);
            iWorldRenderer.pos((double)((float)n + f7) + d * (double)f7, (double)((float)n2 + f8) + d2 * (double)f8, 0.0).tex((double)(f * f5 + f9) + d * (double)f9, (double)(f2 * f6 + f10) + d2 * (double)f10).endVertex();
            if ("   ".length() >= 0) continue;
            return;
        }
        iTessellator.draw();
    }

    public static void setColor(int n) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GL11.glColor4f((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static void drawExhiEnchants(IItemStack iItemStack, float f, float f2) {
        int n;
        int n2;
        int n3;
        int n4;
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        GlStateManager.func_179084_k();
        GlStateManager.func_179117_G();
        int n5 = -16777216;
        if (iItemStack.getItem() instanceof ItemArmor) {
            n4 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_180310_c)), (ItemStack)ItemStack.field_190927_a);
            n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185307_s)), (ItemStack)ItemStack.field_190927_a);
            n2 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_92091_k)), (ItemStack)ItemStack.field_190927_a);
            {}
            if (n3 > 0) {
                RenderUtils.drawExhiOutlined(n3 + "", RenderUtils.drawExhiOutlined("U", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n3), RenderUtils.getMainColor(n3));
                f2 += 4.0f;
            }
            if (n2 > 0) {
                RenderUtils.drawExhiOutlined(n2 + "", RenderUtils.drawExhiOutlined("T", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n2), RenderUtils.getMainColor(n2));
                f2 += 4.0f;
            }
        }
        if (iItemStack.getItem() instanceof ItemBow) {
            n4 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185309_u)), (ItemStack)ItemStack.field_190927_a);
            n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185310_v)), (ItemStack)ItemStack.field_190927_a);
            n2 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185311_w)), (ItemStack)ItemStack.field_190927_a);
            n = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185307_s)), (ItemStack)ItemStack.field_190927_a);
            {}
            if (n3 > 0) {
                RenderUtils.drawExhiOutlined(n3 + "", RenderUtils.drawExhiOutlined("Pun", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n3), RenderUtils.getMainColor(n3));
                f2 += 4.0f;
            }
            if (n2 > 0) {
                RenderUtils.drawExhiOutlined(n2 + "", RenderUtils.drawExhiOutlined("F", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n2), RenderUtils.getMainColor(n2));
                f2 += 4.0f;
            }
            if (n > 0) {
                RenderUtils.drawExhiOutlined(n + "", RenderUtils.drawExhiOutlined("U", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n), RenderUtils.getMainColor(n));
                f2 += 4.0f;
            }
        }
        if (iItemStack.getItem() instanceof ItemSword) {
            n4 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185302_k)), (ItemStack)ItemStack.field_190927_a);
            n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_180313_o)), (ItemStack)ItemStack.field_190927_a);
            n2 = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_77334_n)), (ItemStack)ItemStack.field_190927_a);
            n = EnchantmentHelper.func_77506_a((Enchantment)Enchantment.func_185262_c((int)Enchantment.func_185258_b((Enchantment)Enchantments.field_185307_s)), (ItemStack)ItemStack.field_190927_a);
            {}
            if (n3 > 0) {
                RenderUtils.drawExhiOutlined(n3 + "", RenderUtils.drawExhiOutlined("K", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n3), RenderUtils.getMainColor(n3));
                f2 += 4.0f;
            }
            if (n2 > 0) {
                RenderUtils.drawExhiOutlined(n2 + "", RenderUtils.drawExhiOutlined("F", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n2), RenderUtils.getMainColor(n2));
                f2 += 4.0f;
            }
            if (n > 0) {
                RenderUtils.drawExhiOutlined(n + "", RenderUtils.drawExhiOutlined("U", f, f2, -16777216, -1), f2, RenderUtils.getBorderColor(n), RenderUtils.getMainColor(n));
            }
        }
        GlStateManager.func_179126_j();
        RenderHelper.func_74520_c();
    }

    public static float drawExhiOutlined(String string, float f, float f2, int n, int n2) {
        Fonts.fontTahomaSmall.drawString(string, f, f2 - 0.35f, n);
        Fonts.fontTahomaSmall.drawString(string, f, f2 + 0.35f, n);
        Fonts.fontTahomaSmall.drawString(string, f - 0.35f, f2, n);
        Fonts.fontTahomaSmall.drawString(string, f + 0.35f, f2, n);
        Fonts.fontTahomaSmall.drawString(string, f, f2, n2);
        return f + Fonts.fontTahomaSmall.getWidth(string) - 2.0f;
    }

    public static int getBorderColor(int n) {
        if (n == 2) {
            return 1884684117;
        }
        if (n == 3) {
            return 0x7000AAAA;
        }
        if (n == 4) {
            return 0x70AA0000;
        }
        if (n >= 5) {
            return 1895803392;
        }
        return 0x70FFFFFF;
    }

    public static int getMainColor(int n) {
        if (n == 4) {
            return -5636096;
        }
        return -1;
    }

    public static void drawRectPotion(float f, float f2, float f3, float f4, int n) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        RenderUtils.glColor(n);
        GL11.glBegin(7);
        GL11.glVertex2d((double)f3, (double)f2);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glVertex2d((double)f, (double)f4);
        GL11.glVertex2d((double)f3, (double)f4);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static double getAnimationState2(double d, double d2, double d3) {
        float f = (float)(0.01 * d3);
        if (RenderUtils.ngQypnzgovMiAkfDIeP(d, d2) < 0) {
            if (RenderUtils.ngQypnzgovMiAkfDIeP(d + (double)f, d2) < 0) {
                d += (double)f;
                {}
            } else {
                d = d2;
                {}
            }
        } else if (RenderUtils.ESaVYojwcZBmEbi(d - (double)f, d2) > 0) {
            d -= (double)f;
            {}
        } else {
            d = d2;
        }
        return d;
    }

    public static void drawRoundedRect2(float f, float f2, float f3, float f4, float f5, int n) {
        int n2;
        float f6 = f + f3;
        float f7 = f2 + f4;
        float f8 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f9 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f10 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f11 = (float)(n & 0xFF) / 255.0f;
        GL11.glPushAttrib(0);
        GL11.glScaled(0.5, 0.5, 0.5);
        f *= 2.0f;
        f2 *= 2.0f;
        f6 *= 2.0f;
        f7 *= 2.0f;
        GL11.glDisable(3553);
        GL11.glColor4f((float)f9, (float)f10, (float)f11, (float)f8);
        GlStateManager.func_179147_l();
        GL11.glEnable(2848);
        GL11.glBegin(9);
        double d = Math.PI / 180;
        for (n2 = 0; n2 <= 90; n2 += 3) {
            GL11.glVertex2d((double)(f + f5 + MathHelper.func_76126_a((float)((float)((double)n2 * (Math.PI / 180)))) * (f5 * -1.0f)), (double)(f2 + f5 + MathHelper.func_76134_b((float)((float)((double)n2 * (Math.PI / 180)))) * (f5 * -1.0f)));
            if ((0x19 & (0x1B ^ "  ".length() ^ -" ".length())) == 0) continue;
            return;
        }
        for (n2 = 90; n2 <= 180; n2 += 3) {
            GL11.glVertex2d((double)(f + f5 + MathHelper.func_76126_a((float)((float)((double)n2 * (Math.PI / 180)))) * (f5 * -1.0f)), (double)(f7 - f5 + MathHelper.func_76134_b((float)((float)((double)n2 * (Math.PI / 180)))) * (f5 * -1.0f)));
            if ("   ".length() >= "  ".length()) continue;
            return;
        }
        for (n2 = 0; n2 <= 90; n2 += 3) {
            GL11.glVertex2d((double)(f6 - f5 + MathHelper.func_76126_a((float)((float)((double)n2 * (Math.PI / 180)))) * f5), (double)(f7 - f5 + MathHelper.func_76134_b((float)((float)((double)n2 * (Math.PI / 180)))) * f5));
            if (-"  ".length() < 0) continue;
            return;
        }
        for (n2 = 90; n2 <= 180; n2 += 3) {
            GL11.glVertex2d((double)(f6 - f5 + MathHelper.func_76126_a((float)((float)((double)n2 * (Math.PI / 180)))) * f5), (double)(f2 + f5 + MathHelper.func_76134_b((float)((float)((double)n2 * (Math.PI / 180)))) * f5));
            if (" ".length() < "   ".length()) continue;
            return;
        }
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glScaled(2.0, 2.0, 2.0);
        GL11.glPopAttrib();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static int Astolfo(int n, float f, float f2) {
        float f3;
        double d = Math.ceil(System.currentTimeMillis() + (long)(n * 130)) / 6.0;
        if (RenderUtils.jLRdLzIhKszvVKxbz((float)((d %= 360.0) / 360.0), 0.5) < 0) {
            f3 = -((float)(d / 360.0));
            {}
        } else {
            f3 = (float)(d / 360.0);
        }
        return Color.getHSBColor(f3, f, f2).getRGB();
    }

    public static void drawGradientSidewaysV(double d, double d2, double d3, double d4, int n, int n2) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        RenderUtils.quickDrawGradientSidewaysV(d, d2, d3, d4, n, n2);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static void quickDrawGradientSidewaysV(double d, double d2, double d3, double d4, int n, int n2) {
        GL11.glBegin(7);
        RenderUtils.glColor(n);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glVertex2d((double)d, (double)d2);
        RenderUtils.glColor(n2);
        GL11.glVertex2d((double)d, (double)d4);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glEnd();
    }

    public static void startDrawing() {
        GL11.glEnable(3042);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        Minecraft.func_71410_x().field_71460_t.func_78479_a(Minecraft.func_71410_x().field_71428_T.field_194147_b, 0);
    }

    public static void stopDrawing() {
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void newDrawRect(float f, float f2, float f3, float f4, int n) {
        float f5;
        if (RenderUtils.JLbytIEBUXdTpAUfYLC(f, f3) < 0) {
            f5 = f;
            f = f3;
            f3 = f5;
        }
        if (RenderUtils.JLbytIEBUXdTpAUfYLC(f2, f4) < 0) {
            f5 = f2;
            f2 = f4;
            f4 = f5;
        }
        f5 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f6 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f7 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f8 = (float)(n & 0xFF) / 255.0f;
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179131_c((float)f6, (float)f7, (float)f8, (float)f5);
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferBuilder.func_181662_b((double)f, (double)f4, 0.0).func_181675_d();
        bufferBuilder.func_181662_b((double)f3, (double)f4, 0.0).func_181675_d();
        bufferBuilder.func_181662_b((double)f3, (double)f2, 0.0).func_181675_d();
        bufferBuilder.func_181662_b((double)f, (double)f2, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    public static void resetColor() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void bindTexture(int n) {
        GL11.glBindTexture(3553, (int)n);
    }

    public static Framebuffer createFrameBuffer(Framebuffer framebuffer) {
        if (framebuffer == null || framebuffer.field_147621_c != mc.getDisplayWidth() || framebuffer.field_147618_d != mc.getDisplayHeight()) {
            if (framebuffer != null) {
                framebuffer.func_147608_a();
            }
            return new Framebuffer(mc.getDisplayWidth(), mc.getDisplayHeight(), true);
        }
        return framebuffer;
    }

    public static void drawRoundedRect2(float f, float f2, float f3, float f4, float f5, int n, int n2) {
        float f6 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n2 & 0xFF) / 255.0f;
        if (RenderUtils.JHSrGPjRpLucsq(f, f3) < 0) {
            float f10 = f + f3;
            f3 = f;
            f = f10 - f3;
        }
        if (RenderUtils.JHSrGPjRpLucsq(f2, f4) < 0) {
            float f11 = f2 + f4;
            f4 = f2;
            f2 = f11 - f4;
        }
        float[][] fArrayArray = new float[][]{{f3 + f5, f2 - f5, 270.0f}, {f - f5, f2 - f5, 360.0f}, {f - f5, f4 + f5, 90.0f}, {f3 + f5, f4 + f5, 180.0f}};
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179092_a(516, 0.003921569f);
        GlStateManager.func_179131_c((float)f7, (float)f8, (float)f9, (float)f6);
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        bufferBuilder.func_181668_a(9, DefaultVertexFormats.field_181705_e);
        for (float[] fArray : fArrayArray) {
            for (int i = 0; i <= n; ++i) {
                double d = Math.PI * (double)(fArray[2] + (float)i * 90.0f / (float)n) / 180.0;
                bufferBuilder.func_181662_b((double)fArray[0] + Math.sin(d) * (double)f5, (double)fArray[1] + Math.cos(d) * (double)f5, 0.0).func_181675_d();
                if (4 > 0) continue;
                return;
            }
            if ((0x48 & (0x48 ^ -" ".length())) >= 0) continue;
            return;
        }
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }

    public static void rectangleBordered(double d, double d2, double d3, double d4, double d5, int n, int n2) {
        RenderUtils.rectangle(d + d5, d2 + d5, d3 - d5, d4 - d5, n);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtils.rectangle(d + d5, d2, d3 - d5, d2 + d5, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtils.rectangle(d, d2, d + d5, d4, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtils.rectangle(d3 - d5, d2, d3, d4, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtils.rectangle(d + d5, d4 - d5, d3 - d5, d4, n2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void rectangle(double d, double d2, double d3, double d4, int n) {
        double d5;
        if (RenderUtils.xgFalwIFqAy(d, d3) < 0) {
            d5 = d;
            d = d3;
            d3 = d5;
        }
        if (RenderUtils.xgFalwIFqAy(d2, d4) < 0) {
            d5 = d2;
            d2 = d4;
            d4 = d5;
        }
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179131_c((float)f2, (float)f3, (float)f4, (float)f);
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferBuilder.func_181662_b(d, d4, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(d3, d4, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(d3, d2, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(d, d2, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static Color reAlpha(Color color, float f) {
        return new Color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f * f);
    }

    public static int reAlpha(int n, float f) {
        Color color = new Color(n);
        return new Color(0.003921569f * (float)color.getRed(), 0.003921569f * (float)color.getGreen(), 0.003921569f * (float)color.getBlue(), f).getRGB();
    }

    public static void drawRoundedRect(float f, float f2, float f3, float f4, int n, int n2) {
        RenderUtils.enableGL2D();
        GL11.glScalef(0.5f, 0.5f, 0.5f);
        RenderUtils.drawVLine(f *= 2.0f, (f2 *= 2.0f) + 1.0f, (f4 *= 2.0f) - 2.0f, n);
        RenderUtils.drawVLine((f3 *= 2.0f) - 1.0f, f2 + 1.0f, f4 - 2.0f, n);
        RenderUtils.drawHLine(f + 2.0f, f3 - 3.0f, f2, n);
        RenderUtils.drawHLine(f + 2.0f, f3 - 3.0f, f4 - 1.0f, n);
        RenderUtils.drawHLine(f + 1.0f, f + 1.0f, f2 + 1.0f, n);
        RenderUtils.drawHLine(f3 - 2.0f, f3 - 2.0f, f2 + 1.0f, n);
        RenderUtils.drawHLine(f3 - 2.0f, f3 - 2.0f, f4 - 2.0f, n);
        RenderUtils.drawHLine(f + 1.0f, f + 1.0f, f4 - 2.0f, n);
        RenderUtils.drawRect(f + 1.0f, f2 + 1.0f, f3 - 1.0f, f4 - 1.0f, -1);
        GL11.glScalef(2.0f, 2.0f, 2.0f);
        RenderUtils.disableGL2D();
        Gui.func_73734_a(0, 0, 0, 0, 0);
    }

    public static void drawHLine(float f, float f2, float f3, int n) {
        if (RenderUtils.bnSiuNQtIrdrw(f2, f) < 0) {
            float f4 = f;
            f = f2;
            f2 = f4;
        }
        RenderUtils.drawRect(f, f3, f2 + 1.0f, f3 + 1.0f, n);
    }

    public static void drawVLine(float f, float f2, float f3, int n) {
        if (RenderUtils.lJyAFlZSjfsQBGKt(f3, f2) < 0) {
            float f4 = f2;
            f2 = f3;
            f3 = f4;
        }
        RenderUtils.drawRect(f, f2 + 1.0f, f + 1.0f, f3, n);
    }

    public static void enableGL2D() {
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
    }

    public static void disableGL2D() {
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
        GL11.glDisable(2848);
        GL11.glHint(3154, 4352);
        GL11.glHint(3155, 4352);
    }

    public static void drawCircleRect(float f, float f2, float f3, float f4, float f5, int n) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        RenderUtils.glColor(n);
        RenderUtils.quickRenderCircle(f3 - f5, f4 - f5, 0.0, 90.0, f5, f5);
        RenderUtils.quickRenderCircle(f + f5, f4 - f5, 90.0, 180.0, f5, f5);
        RenderUtils.quickRenderCircle(f + f5, f2 + f5, 180.0, 270.0, f5, f5);
        RenderUtils.quickRenderCircle(f3 - f5, f2 + f5, 270.0, 360.0, f5, f5);
        RenderUtils.quickDrawRect(f + f5, f2 + f5, f3 - f5, f4 - f5);
        RenderUtils.quickDrawRect(f, f2 + f5, f + f5, f4 - f5);
        RenderUtils.quickDrawRect(f3 - f5, f2 + f5, f3, f4 - f5);
        RenderUtils.quickDrawRect(f + f5, f2, f3 - f5, f2 + f5);
        RenderUtils.quickDrawRect(f + f5, f4 - f5, f3 - f5, f4);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    public static void quickRenderCircle(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7;
        if (RenderUtils.iHgerHfXbCStUX(d3, d4) > 0) {
            d7 = d4;
            d4 = d3;
            d3 = d7;
        }
        GL11.glBegin(6);
        GL11.glVertex2d((double)d, (double)d2);
        d7 = d4;
        while (RenderUtils.iHgerHfXbCStUX(d7, d3) >= 0) {
            double d8 = Math.cos(d7 * Math.PI / 180.0) * d5;
            double d9 = Math.sin(d7 * Math.PI / 180.0) * d6;
            GL11.glVertex2d((double)(d + d8), (double)(d2 + d9));
            d7 -= 4.0;
            if (" ".length() != "  ".length()) continue;
            return;
        }
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glEnd();
    }

    public static int SkyRainbow(int n, float f, float f2) {
        float f3;
        double d = Math.ceil(System.currentTimeMillis() + (long)(n * 109)) / 5.0;
        if (RenderUtils.AwiSAasdRNIyLRnZsN((float)((d %= 360.0) / 360.0), 0.5) < 0) {
            f3 = -((float)(d / 360.0));
            {}
        } else {
            f3 = (float)(d / 360.0);
        }
        return Color.getHSBColor(f3, f, f2).getRGB();
    }

    public static int getRainbowOpaque(int n, float f, float f2, int n2) {
        float f3 = (float)((System.currentTimeMillis() + (long)n2) % (long)(n * 1000)) / (float)(n * 1000);
        int n3 = Color.HSBtoRGB(f3, f, f2);
        return n3;
    }

    public static void fastRoundedRect(float f, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        if (RenderUtils.nXSEDNELHq(f, f3) > 0) {
            f6 = f;
            f = f3;
            f3 = f6;
        }
        if (RenderUtils.nXSEDNELHq(f2, f4) > 0) {
            f6 = f2;
            f2 = f4;
            f4 = f6;
        }
        double d = f + f5;
        double d2 = f2 + f5;
        double d3 = f3 - f5;
        double d4 = f4 - f5;
        GL11.glEnable(2848);
        GL11.glLineWidth(1.0f);
        GL11.glBegin(9);
        double d5 = Math.PI / 180;
        double d6 = 0.0;
        while (RenderUtils.HRyrridLEGhfMXErjA(d6, 90.0) <= 0) {
            GL11.glVertex2d((double)(d3 + Math.sin(d6 * d5) * (double)f5), (double)(d4 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (-" ".length() < " ".length()) continue;
            return;
        }
        d6 = 90.0;
        while (RenderUtils.HRyrridLEGhfMXErjA(d6, 180.0) <= 0) {
            GL11.glVertex2d((double)(d3 + Math.sin(d6 * d5) * (double)f5), (double)(d2 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (0 < " ".length()) continue;
            return;
        }
        d6 = 180.0;
        while (RenderUtils.HRyrridLEGhfMXErjA(d6, 270.0) <= 0) {
            GL11.glVertex2d((double)(d + Math.sin(d6 * d5) * (double)f5), (double)(d2 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (0 == 0) continue;
            return;
        }
        d6 = 270.0;
        while (RenderUtils.HRyrridLEGhfMXErjA(d6, 360.0) <= 0) {
            GL11.glVertex2d((double)(d + Math.sin(d6 * d5) * (double)f5), (double)(d4 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (null == null) continue;
            return;
        }
        GL11.glEnd();
        GL11.glDisable(2848);
    }

    public static void drawRoundedCornerRect(float f, float f2, float f3, float f4, float f5, int n) {
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3553);
        boolean bl = GL11.glIsEnabled(2884);
        GL11.glDisable(2884);
        RenderUtils.glColor(n);
        RenderUtils.drawRoundedCornerRect(f, f2, f3, f4, f5);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        RenderUtils.setGlState(2884, bl);
    }

    public static void drawRoundedCornerRect(float f, float f2, float f3, float f4, float f5) {
        GL11.glBegin(9);
        float f6 = (float)Math.min((double)(f3 - f) * 0.5, (double)f5);
        float f7 = (float)Math.min((double)(f4 - f2) * 0.5, (double)f5);
        RenderUtils.quickPolygonCircle(f + f6, f2 + f7, f6, f7, 180, 270, 4);
        RenderUtils.quickPolygonCircle(f3 - f6, f2 + f7, f6, f7, 90, 180, 4);
        RenderUtils.quickPolygonCircle(f3 - f6, f4 - f7, f6, f7, 0, 90, 4);
        RenderUtils.quickPolygonCircle(f + f6, f4 - f7, f6, f7, 270, 360, 4);
        GL11.glEnd();
    }

    public static void quickPolygonCircle(float f, float f2, float f3, float f4, int n, int n2, int n3) {
        for (int i = -1; i >= n; i -= n3) {
            GL11.glVertex2d((double)((double)f + Math.sin((double)i * Math.PI / 180.0) * (double)f3), (double)((double)f2 + Math.cos((double)i * Math.PI / 180.0) * (double)f4));
            if ((0x5B & (0x5B ^ -" ".length())) == 0) continue;
            return;
        }
    }

    public static void drawGradientSidewaysH(double d, double d2, double d3, double d4, int n, int n2) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        RenderUtils.quickDrawGradientSidewaysH(d, d2, d3, d4, n, n2);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static void quickDrawGradientSidewaysH(double d, double d2, double d3, double d4, int n, int n2) {
        GL11.glBegin(7);
        RenderUtils.glColor(n);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glVertex2d((double)d, (double)d4);
        RenderUtils.glColor(n2);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glEnd();
    }

    public static void drawRoundedRect(float f, float f2, float f3, float f4, float f5, int n) {
        RenderUtils.drawRoundedRect(f, f2, f3, f4, f5, n, true);
    }

    public static void drawRoundedRect(float f, float f2, float f3, float f4, float f5, int n, boolean bl) {
        float f6 = (float)(n >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n & 0xFF) / 255.0f;
        float f10 = 0.0f;
        if (RenderUtils.ZGDjpOoQuno(f, f3) > 0) {
            f10 = f;
            f = f3;
            f3 = f10;
        }
        if (RenderUtils.ZGDjpOoQuno(f2, f4) > 0) {
            f10 = f2;
            f2 = f4;
            f4 = f10;
        }
        double d = f + f5;
        double d2 = f2 + f5;
        double d3 = f3 - f5;
        double d4 = f4 - f5;
        if (bl) {
            GL11.glPushMatrix();
        }
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glLineWidth(1.0f);
        GL11.glColor4f((float)f7, (float)f8, (float)f9, (float)f6);
        GL11.glBegin(9);
        double d5 = Math.PI / 180;
        double d6 = 0.0;
        while (RenderUtils.zUTIiGrTipRNW(d6, 90.0) <= 0) {
            GL11.glVertex2d((double)(d3 + Math.sin(d6 * d5) * (double)f5), (double)(d4 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (4 >= -" ".length()) continue;
            return;
        }
        d6 = 90.0;
        while (RenderUtils.zUTIiGrTipRNW(d6, 180.0) <= 0) {
            GL11.glVertex2d((double)(d3 + Math.sin(d6 * d5) * (double)f5), (double)(d2 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if ("  ".length() >= ("  ".length() & ~"  ".length())) continue;
            return;
        }
        d6 = 180.0;
        while (RenderUtils.zUTIiGrTipRNW(d6, 270.0) <= 0) {
            GL11.glVertex2d((double)(d + Math.sin(d6 * d5) * (double)f5), (double)(d2 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (-" ".length() != 4) continue;
            return;
        }
        d6 = 270.0;
        while (RenderUtils.zUTIiGrTipRNW(d6, 360.0) <= 0) {
            GL11.glVertex2d((double)(d + Math.sin(d6 * d5) * (double)f5), (double)(d4 + Math.cos(d6 * d5) * (double)f5));
            d6 += 1.0;
            if (0 < "   ".length()) continue;
            return;
        }
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        if (bl) {
            GL11.glPopMatrix();
        }
    }

    public static void drawImage5(ResourceLocation resourceLocation, int n, int n2, int n3, int n4) {
        new ScaledResolution(Minecraft.func_71410_x());
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(resourceLocation);
        Gui.func_146110_a((int)n, (int)n2, 0.0f, 0.0f, (int)n3, -1, (float)n3, -1.0f);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void color(int n) {
        RenderUtils.color(n, (float)(n >> 24 & 0xFF) / 255.0f);
    }

    public static void color(int n, float f) {
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        GlStateManager.func_179131_c((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static void drawEntityBox(IEntity iEntity, Color color, boolean bl, boolean bl2, float f) {
        IRenderManager iRenderManager = mc.getRenderManager();
        ITimer iTimer = mc.getTimer();
        GL11.glBlendFunc(770, 771);
        RenderUtils.enableGlCap(3042);
        RenderUtils.disableGlCap(3553, 2929);
        GL11.glDepthMask((boolean)false);
        double d = iEntity.getLastTickPosX() + (iEntity.getPosX() - iEntity.getLastTickPosX()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX();
        double d2 = iEntity.getLastTickPosY() + (iEntity.getPosY() - iEntity.getLastTickPosY()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosY();
        double d3 = iEntity.getLastTickPosZ() + (iEntity.getPosZ() - iEntity.getLastTickPosZ()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = iEntity.getEntityBoundingBox();
        IAxisAlignedBB iAxisAlignedBB2 = classProvider.createAxisAlignedBB(iAxisAlignedBB.getMinX() - iEntity.getPosX() + d - 0.05, iAxisAlignedBB.getMaxY() - iEntity.getPosY() + d2, iAxisAlignedBB.getMinZ() - iEntity.getPosZ() + d3 - 0.05, iAxisAlignedBB.getMaxX() - iEntity.getPosX() + d + 0.05, iAxisAlignedBB.getMaxY() - iEntity.getPosY() + d2 + 0.15, iAxisAlignedBB.getMaxZ() - iEntity.getPosZ() + d3 + 0.05);
        if (bl) {
            int n;
            GL11.glLineWidth((float)f);
            RenderUtils.enableGlCap(2848);
            int n2 = color.getRed();
            int n3 = color.getGreen();
            int n4 = color.getBlue();
            if (bl2) {
                n = 170;
                {}
            } else {
                n = 255;
            }
            RenderUtils.glColor(n2, n3, n4, n);
            RenderUtils.drawSelectionBoundingBox(iAxisAlignedBB2);
        }
        if (bl2) {
            int n;
            int n5 = color.getRed();
            int n6 = color.getGreen();
            int n7 = color.getBlue();
            if (bl) {
                n = 26;
                {}
            } else {
                n = 35;
            }
            RenderUtils.glColor(n5, n6, n7, n);
            RenderUtils.drawFilledBox(iAxisAlignedBB2);
        }
        GlStateManager.func_179117_G();
        GL11.glDepthMask((boolean)true);
        RenderUtils.resetCaps();
    }

    public static void drawShadowWithCustomAlpha(float f, float f2, float f3, float f4, float f5) {
        RenderUtils.drawTexturedRectWithCustomAlpha(f - 9.0f, f2 - 9.0f, 9.0f, 9.0f, "paneltopleft", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f - 9.0f, f2 + f4, 9.0f, 9.0f, "panelbottomleft", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f + f3, f2 + f4, 9.0f, 9.0f, "panelbottomright", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f + f3, f2 - 9.0f, 9.0f, 9.0f, "paneltopright", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f - 9.0f, f2, 9.0f, f4, "panelleft", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f + f3, f2, 9.0f, f4, "panelright", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f, f2 - 9.0f, f3, 9.0f, "paneltop", f5);
        RenderUtils.drawTexturedRectWithCustomAlpha(f, f2 + f4, f3, 9.0f, "panelbottom", f5);
    }

    public static void drawTexturedRectWithCustomAlpha(float f, float f2, float f3, float f4, String string, float f5) {
        boolean bl;
        boolean bl2;
        GL11.glPushMatrix();
        boolean bl3 = GL11.glIsEnabled(3042);
        if (!GL11.glIsEnabled(3008)) {
            bl2 = bl = true;
            {}
        } else {
            bl2 = bl = false;
        }
        if (!bl3) {
            GL11.glEnable(3042);
        }
        if (!bl) {
            GL11.glDisable(3008);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, (float)f5);
        mc.getTextureManager().bindTexture2(new ResourceLocation("liquidbounce/shadow/" + string + ".png"));
        RenderUtils.drawModalRectWithCustomSizedTexture(f, f2, 0.0f, 0.0f, f3, f4, f3, f4);
        if (!bl3) {
            GL11.glDisable(3042);
        }
        if (!bl) {
            GL11.glEnable(3008);
        }
        GlStateManager.func_179117_G();
        GL11.glPopMatrix();
    }

    public static void drawGradientSideways(double d, double d2, double d3, double d4, int n, int n2) {
        float f = (float)(n >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        float f5 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f6 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f7 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f8 = (float)(n2 & 0xFF) / 255.0f;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glPushMatrix();
        GL11.glBegin(7);
        GL11.glColor4f((float)f2, (float)f3, (float)f4, (float)f);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glVertex2d((double)d, (double)d4);
        GL11.glColor4f((float)f6, (float)f7, (float)f8, (float)f5);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glVertex2d((double)d3, (double)d2);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static Color getGradientOffset(Color color, Color color2, double d) {
        int n;
        double d2;
        if (RenderUtils.vCNGZCaOWbrp(d, 1.0) > 0) {
            double d3;
            d2 = d % 1.0;
            n = (int)d;
            if (n % 2 == 0) {
                d3 = d2;
                {}
            } else {
                d3 = 1.0 - d2;
            }
            d = d3;
        }
        d2 = 1.0 - d;
        n = (int)((double)color.getRed() * d2 + (double)color2.getRed() * d);
        int n2 = (int)((double)color.getGreen() * d2 + (double)color2.getGreen() * d);
        int n3 = (int)((double)color.getBlue() * d2 + (double)color2.getBlue() * d);
        return new Color(n, n2, n3);
    }

    public static Color skyRainbow(int n, float f, float f2) {
        float f3;
        double d = Math.ceil(System.currentTimeMillis() + (long)(n * 109)) / 5.0;
        if (RenderUtils.dVZhWNGISdbJJn((float)((d %= 360.0) / 360.0), 0.5) < 0) {
            f3 = -((float)(d / 360.0));
            {}
        } else {
            f3 = (float)(d / 360.0);
        }
        return Color.getHSBColor(f3, f, f2);
    }

    public static void glColor(Color color, int n) {
        RenderUtils.glColor(color, (float)n / 255.0f);
    }

    public static void glColor(Color color, float f) {
        float f2 = (float)color.getRed() / 255.0f;
        float f3 = (float)color.getGreen() / 255.0f;
        float f4 = (float)color.getBlue() / 255.0f;
        GlStateManager.func_179131_c((float)f2, (float)f3, (float)f4, (float)f);
    }

    public static void enableSmoothLine(float f) {
        GL11.glDisable(3008);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable(2884);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glLineWidth((float)f);
    }

    public static void disableSmoothLine() {
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDisable(3042);
        GL11.glEnable(3008);
        GL11.glDepthMask((boolean)true);
        GL11.glCullFace(1029);
        GL11.glDisable(2848);
        GL11.glHint(3154, 4352);
        GL11.glHint(3155, 4352);
    }

    public static void drawCircleESP(IEntity iEntity, double d, int n, boolean bl) {
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glEnable(2832);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glHint(3153, 4354);
        GL11.glDepthMask((boolean)false);
        GlStateManager.func_179092_a(516, 0.0f);
        if (bl) {
            GL11.glShadeModel(7425);
        }
        GlStateManager.func_179129_p();
        GL11.glBegin(5);
        double d2 = iEntity.getLastTickPosX() + (iEntity.getPosX() - iEntity.getLastTickPosX()) * (double)mc.getTimer().getRenderPartialTicks() - mc.getRenderManager().getRenderPosX();
        double d3 = iEntity.getLastTickPosY() + (iEntity.getPosY() - iEntity.getLastTickPosY()) * (double)mc.getTimer().getRenderPartialTicks() - mc.getRenderManager().getRenderPosY() + Math.sin((double)System.currentTimeMillis() / 200.0) + 1.0;
        double d4 = iEntity.getLastTickPosZ() + (iEntity.getPosZ() - iEntity.getLastTickPosZ()) * (double)mc.getTimer().getRenderPartialTicks() - mc.getRenderManager().getRenderPosZ();
        float f = 0.0f;
        while (RenderUtils.RzxomzHAyTsVtKJbTQw(f, Math.PI * 2) < 0) {
            double d5 = d2 + d * Math.cos(f);
            double d6 = d4 + d * Math.sin(f);
            Color color = ColorUtils.INSTANCE.rainbow();
            if (bl) {
                GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), 0.0f);
                GL11.glVertex3d((double)d5, (double)(d3 - Math.cos((double)System.currentTimeMillis() / 200.0) / 2.0), (double)d6);
                GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), 0.85f);
            }
            GL11.glVertex3d((double)d5, (double)d3, (double)d6);
            f = (float)((double)f + 0.09817477042468103);
            if (-4 < 0) continue;
            return;
        }
        GL11.glEnd();
        if (bl) {
            GL11.glShadeModel(7424);
        }
        GL11.glDepthMask((boolean)true);
        GL11.glEnable(2929);
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179089_o();
        GL11.glDisable(2848);
        GL11.glDisable(2848);
        GL11.glEnable(2832);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
        GL11.glColor3f(255.0f, 255.0f, 255.0f);
    }

    public static void drawBlockBox(WBlockPos wBlockPos, Color color, boolean bl) {
        int n;
        IRenderManager iRenderManager = mc.getRenderManager();
        ITimer iTimer = mc.getTimer();
        double d = (double)wBlockPos.getX() - iRenderManager.getRenderPosX();
        double d2 = (double)wBlockPos.getY() - iRenderManager.getRenderPosY();
        double d3 = (double)wBlockPos.getZ() - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = classProvider.createAxisAlignedBB(d, d2, d3, d + 1.0, d2 + 1.0, d3 + 1.0);
        IBlock iBlock = BlockUtils.getBlock(wBlockPos);
        if (iBlock != null) {
            IEntityPlayerSP iEntityPlayerSP = mc.getThePlayer();
            double d4 = iEntityPlayerSP.getLastTickPosX() + (iEntityPlayerSP.getPosX() - iEntityPlayerSP.getLastTickPosX()) * (double)iTimer.getRenderPartialTicks();
            double d5 = iEntityPlayerSP.getLastTickPosY() + (iEntityPlayerSP.getPosY() - iEntityPlayerSP.getLastTickPosY()) * (double)iTimer.getRenderPartialTicks();
            double d6 = iEntityPlayerSP.getLastTickPosZ() + (iEntityPlayerSP.getPosZ() - iEntityPlayerSP.getLastTickPosZ()) * (double)iTimer.getRenderPartialTicks();
            iAxisAlignedBB = iBlock.getSelectedBoundingBox(mc.getTheWorld(), mc.getTheWorld().getBlockState(wBlockPos), wBlockPos).expand(0.002f, 0.002f, 0.002f).offset(-d4, -d5, -d6);
        }
        GL11.glBlendFunc(770, 771);
        RenderUtils.enableGlCap(3042);
        RenderUtils.disableGlCap(3553, 2929);
        GL11.glDepthMask((boolean)false);
        int n2 = color.getRed();
        int n3 = color.getGreen();
        int n4 = color.getBlue();
        if (color.getAlpha() != 255) {
            n = color.getAlpha();
            {}
        } else if (bl) {
            n = 26;
            {}
        } else {
            n = 35;
        }
        RenderUtils.glColor(n2, n3, n4, n);
        RenderUtils.drawFilledBox(iAxisAlignedBB);
        if (bl) {
            GL11.glLineWidth(1.0f);
            RenderUtils.enableGlCap(2848);
            RenderUtils.glColor(color);
            RenderUtils.drawSelectionBoundingBox(iAxisAlignedBB);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDepthMask((boolean)true);
        RenderUtils.resetCaps();
    }

    public static void drawSelectionBoundingBox(IAxisAlignedBB iAxisAlignedBB) {
        ITessellator iTessellator = classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(3, classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iTessellator.draw();
    }

    public static void drawEntityBox(IEntity iEntity, Color color, boolean bl) {
        int n;
        IRenderManager iRenderManager = mc.getRenderManager();
        ITimer iTimer = mc.getTimer();
        GL11.glBlendFunc(770, 771);
        RenderUtils.enableGlCap(3042);
        RenderUtils.disableGlCap(3553, 2929);
        GL11.glDepthMask((boolean)false);
        double d = iEntity.getLastTickPosX() + (iEntity.getPosX() - iEntity.getLastTickPosX()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX();
        double d2 = iEntity.getLastTickPosY() + (iEntity.getPosY() - iEntity.getLastTickPosY()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosY();
        double d3 = iEntity.getLastTickPosZ() + (iEntity.getPosZ() - iEntity.getLastTickPosZ()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = iEntity.getEntityBoundingBox();
        IAxisAlignedBB iAxisAlignedBB2 = classProvider.createAxisAlignedBB(iAxisAlignedBB.getMinX() - iEntity.getPosX() + d - 0.05, iAxisAlignedBB.getMinY() - iEntity.getPosY() + d2, iAxisAlignedBB.getMinZ() - iEntity.getPosZ() + d3 - 0.05, iAxisAlignedBB.getMaxX() - iEntity.getPosX() + d + 0.05, iAxisAlignedBB.getMaxY() - iEntity.getPosY() + d2 + 0.15, iAxisAlignedBB.getMaxZ() - iEntity.getPosZ() + d3 + 0.05);
        if (bl) {
            GL11.glLineWidth(1.0f);
            RenderUtils.enableGlCap(2848);
            RenderUtils.glColor(color.getRed(), color.getGreen(), color.getBlue(), 95);
            RenderUtils.drawSelectionBoundingBox(iAxisAlignedBB2);
        }
        int n2 = color.getRed();
        int n3 = color.getGreen();
        int n4 = color.getBlue();
        if (bl) {
            n = 26;
            {}
        } else {
            n = 35;
        }
        RenderUtils.glColor(n2, n3, n4, n);
        RenderUtils.drawFilledBox(iAxisAlignedBB2);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDepthMask((boolean)true);
        RenderUtils.resetCaps();
    }

    public static void drawAxisAlignedBB(IAxisAlignedBB iAxisAlignedBB, Color color) {
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(2.0f);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        RenderUtils.glColor(color);
        RenderUtils.drawFilledBox(iAxisAlignedBB);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable(3042);
    }

    public static void drawPlatform(double d, Color color, double d2) {
        IRenderManager iRenderManager = mc.getRenderManager();
        double d3 = d - iRenderManager.getRenderPosY();
        RenderUtils.drawAxisAlignedBB(classProvider.createAxisAlignedBB(d2, d3 + 0.02, d2, -d2, d3, -d2), color);
    }

    public static void drawPlatform(IEntity iEntity, Color color) {
        IRenderManager iRenderManager = mc.getRenderManager();
        ITimer iTimer = mc.getTimer();
        double d = iEntity.getLastTickPosX() + (iEntity.getPosX() - iEntity.getLastTickPosX()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX();
        double d2 = iEntity.getLastTickPosY() + (iEntity.getPosY() - iEntity.getLastTickPosY()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosY();
        double d3 = iEntity.getLastTickPosZ() + (iEntity.getPosZ() - iEntity.getLastTickPosZ()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = iEntity.getEntityBoundingBox().offset(-iEntity.getPosX(), -iEntity.getPosY(), -iEntity.getPosZ()).offset(d, d2, d3);
        RenderUtils.drawAxisAlignedBB(classProvider.createAxisAlignedBB(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY() + 0.2, iAxisAlignedBB.getMinZ(), iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY() + 0.26, iAxisAlignedBB.getMaxZ()), color);
    }

    public static void drawFilledBox(IAxisAlignedBB iAxisAlignedBB) {
        ITessellator iTessellator = classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iTessellator.draw();
    }

    public static void quickDrawRect(float f, float f2, float f3, float f4) {
        GL11.glBegin(7);
        GL11.glVertex2d((double)f3, (double)f2);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glVertex2d((double)f, (double)f4);
        GL11.glVertex2d((double)f3, (double)f4);
        GL11.glEnd();
    }

    public static void drawRect(float f, float f2, float f3, float f4, int n) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        RenderUtils.glColor(n);
        GL11.glBegin(7);
        GL11.glVertex2f((float)f3, (float)f2);
        GL11.glVertex2f((float)f, (float)f2);
        GL11.glVertex2f((float)f, (float)f4);
        GL11.glVertex2f((float)f3, (float)f4);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static void drawRect(int n, int n2, int n3, int n4, int n5) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        RenderUtils.glColor(n5);
        GL11.glBegin(7);
        GL11.glVertex2i((int)n3, (int)n2);
        GL11.glVertex2i((int)n, (int)n2);
        GL11.glVertex2i((int)n, (int)n4);
        GL11.glVertex2i((int)n3, (int)n4);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static void quickDrawRect(float f, float f2, float f3, float f4, int n) {
        RenderUtils.glColor(n);
        GL11.glBegin(7);
        GL11.glVertex2d((double)f3, (double)f2);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glVertex2d((double)f, (double)f4);
        GL11.glVertex2d((double)f3, (double)f4);
        GL11.glEnd();
    }

    public static void drawRect(float f, float f2, float f3, float f4, Color color) {
        RenderUtils.drawRect(f, f2, f3, f4, color.getRGB());
    }

    public static void drawBorderedRect(float f, float f2, float f3, float f4, float f5, int n, int n2) {
        RenderUtils.drawRect(f, f2, f3, f4, n2);
        RenderUtils.drawBorder(f, f2, f3, f4, f5, n);
    }

    public static void drawBorder(float f, float f2, float f3, float f4, float f5, int n) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        RenderUtils.glColor(n);
        GL11.glLineWidth((float)f5);
        GL11.glBegin(2);
        GL11.glVertex2d((double)f3, (double)f2);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glVertex2d((double)f, (double)f4);
        GL11.glVertex2d((double)f3, (double)f4);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static void quickDrawBorderedRect(float f, float f2, float f3, float f4, float f5, int n, int n2) {
        RenderUtils.quickDrawRect(f, f2, f3, f4, n2);
        RenderUtils.glColor(n);
        GL11.glLineWidth((float)f5);
        GL11.glBegin(2);
        GL11.glVertex2d((double)f3, (double)f2);
        GL11.glVertex2d((double)f, (double)f2);
        GL11.glVertex2d((double)f, (double)f4);
        GL11.glVertex2d((double)f3, (double)f4);
        GL11.glEnd();
    }

    public static void drawLoadingCircle(float f, float f2) {
        for (int i = 0; i < 4; ++i) {
            int n = (int)(System.nanoTime() / 5000000L * (long)i % 360L);
            RenderUtils.drawCircle(f, f2, i * 10, n - 180, n);
            if ("   ".length() >= 0) continue;
            return;
        }
    }

    public static void drawCircle(float f, float f2, float f3, int n, int n2) {
        classProvider.getGlStateManager().enableBlend();
        classProvider.getGlStateManager().disableTexture2D();
        classProvider.getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
        RenderUtils.glColor(Color.WHITE);
        GL11.glEnable(2848);
        GL11.glLineWidth(2.0f);
        GL11.glBegin(3);
        float f4 = n2;
        while (RenderUtils.QhrOUdxTuuiGyq(f4, n) >= 0) {
            GL11.glVertex2f((float)((float)((double)f + Math.cos((double)f4 * Math.PI / 180.0) * (double)(f3 * 1.001f))), (float)((float)((double)f2 + Math.sin((double)f4 * Math.PI / 180.0) * (double)(f3 * 1.001f))));
            f4 -= 4.0f;
            if (null == null) continue;
            return;
        }
        GL11.glEnd();
        GL11.glDisable(2848);
        classProvider.getGlStateManager().enableTexture2D();
        classProvider.getGlStateManager().disableBlend();
    }

    public static void drawFilledCircle(int n, int n2, float f, Color color) {
        int n3 = 50;
        double d = Math.PI * 2 / (double)n3;
        GL11.glPushAttrib(8192);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glBegin(6);
        for (int i = 0; i < n3; ++i) {
            float f2 = (float)((double)f * Math.sin((double)i * d));
            float f3 = (float)((double)f * Math.cos((double)i * d));
            GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), (float)((float)color.getAlpha() / 255.0f));
            GL11.glVertex2f((float)((float)n + f2), (float)((float)n2 + f3));
            if (" ".length() < "  ".length()) continue;
            return;
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnd();
        GL11.glPopAttrib();
    }

    public static void drawImage(IResourceLocation iResourceLocation, int n, int n2, int n3, int n4) {
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask((boolean)false);
        GL14.glBlendFuncSeparate(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtils.drawModalRectWithCustomSizedTexture(n, n2, 0.0f, 0.0f, n3, -1, n3, -1);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void drawModalRectWithCustomSizedTexture(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = 1.0f / f7;
        float f10 = 1.0f / f8;
        ITessellator iTessellator = classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));
        iWorldRenderer.pos(f, f2 + f6, 0.0).tex(f3 * f9, (f4 + f6) * f10).endVertex();
        iWorldRenderer.pos(f + f5, f2 + f6, 0.0).tex((f3 + f5) * f9, (f4 + f6) * f10).endVertex();
        iWorldRenderer.pos(f + f5, f2, 0.0).tex((f3 + f5) * f9, f4 * f10).endVertex();
        iWorldRenderer.pos(f, f2, 0.0).tex(f3 * f9, f4 * f10).endVertex();
        iTessellator.draw();
    }

    public static void glColor(int n, int n2, int n3, int n4) {
        GL11.glColor4f((float)((float)n / 255.0f), (float)((float)n2 / 255.0f), (float)((float)n3 / 255.0f), (float)((float)n4 / 255.0f));
    }

    public static void glColor(Color color) {
        RenderUtils.glColor(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public static void glColor(int n) {
        RenderUtils.glColor(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF, n >> 24 & 0xFF);
    }

    public static void draw2D(IEntityLivingBase iEntityLivingBase, double d, double d2, double d3, int n, int n2) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)d, (double)d2, (double)d3);
        GL11.glRotated((double)(-mc.getRenderManager().getPlayerViewY()), 0.0, 1.0, 0.0);
        GL11.glScaled(-0.1, -0.1, 0.1);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask((boolean)true);
        RenderUtils.glColor(n);
        GL11.glCallList((int)DISPLAY_LISTS_2D[0]);
        RenderUtils.glColor(n2);
        GL11.glCallList((int)DISPLAY_LISTS_2D[1]);
        GL11.glTranslated(0.0, (double)(21.0 + -(iEntityLivingBase.getEntityBoundingBox().getMaxY() - iEntityLivingBase.getEntityBoundingBox().getMinY()) * 12.0), 0.0);
        RenderUtils.glColor(n);
        GL11.glCallList((int)DISPLAY_LISTS_2D[2]);
        RenderUtils.glColor(n2);
        GL11.glCallList((int)DISPLAY_LISTS_2D[3]);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public static void draw2D(WBlockPos wBlockPos, int n, int n2) {
        IRenderManager iRenderManager = mc.getRenderManager();
        double d = (double)wBlockPos.getX() + 0.5 - iRenderManager.getRenderPosX();
        double d2 = (double)wBlockPos.getY() - iRenderManager.getRenderPosY();
        double d3 = (double)wBlockPos.getZ() + 0.5 - iRenderManager.getRenderPosZ();
        GL11.glPushMatrix();
        GL11.glTranslated((double)d, (double)d2, (double)d3);
        GL11.glRotated((double)(-mc.getRenderManager().getPlayerViewY()), 0.0, 1.0, 0.0);
        GL11.glScaled(-0.1, -0.1, 0.1);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask((boolean)true);
        RenderUtils.glColor(n);
        GL11.glCallList((int)DISPLAY_LISTS_2D[0]);
        RenderUtils.glColor(n2);
        GL11.glCallList((int)DISPLAY_LISTS_2D[1]);
        GL11.glTranslated(0.0, 9.0, 0.0);
        RenderUtils.glColor(n);
        GL11.glCallList((int)DISPLAY_LISTS_2D[2]);
        RenderUtils.glColor(n2);
        GL11.glCallList((int)DISPLAY_LISTS_2D[3]);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public static void renderNameTag(String string, double d, double d2, double d3) {
        IRenderManager iRenderManager = mc.getRenderManager();
        GL11.glPushMatrix();
        GL11.glTranslated((double)(d - iRenderManager.getRenderPosX()), (double)(d2 - iRenderManager.getRenderPosY()), (double)(d3 - iRenderManager.getRenderPosZ()));
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        GL11.glRotatef((float)(-mc.getRenderManager().getPlayerViewY()), 0.0f, 1.0f, 0.0f);
        GL11.glRotatef((float)mc.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
        GL11.glScalef(-0.05f, -0.05f, 0.05f);
        RenderUtils.setGlCap(2896, false);
        RenderUtils.setGlCap(2929, false);
        RenderUtils.setGlCap(3042, true);
        GL11.glBlendFunc(770, 771);
        int n = Fonts.font35.getStringWidth(string) / 2;
        RenderUtils.drawRect(-n - 1, -1, n + 1, Fonts.font35.getFontHeight(), Integer.MIN_VALUE);
        Fonts.font35.drawString(string, -n, 1.5f, Color.WHITE.getRGB(), true);
        RenderUtils.resetCaps();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
    }

    public static void drawLine(double d, double d2, double d3, double d4, float f) {
        GL11.glDisable(3553);
        GL11.glLineWidth((float)f);
        GL11.glBegin(1);
        GL11.glVertex2d((double)d, (double)d2);
        GL11.glVertex2d((double)d3, (double)d4);
        GL11.glEnd();
        GL11.glEnable(3553);
    }

    public static void makeScissorBox(float f, float f2, float f3, float f4) {
        IScaledResolution iScaledResolution = classProvider.createScaledResolution(mc);
        int n = iScaledResolution.getScaleFactor();
        GL11.glScissor((int)((int)(f * (float)n)), (int)((int)(((float)iScaledResolution.getScaledHeight() - f4) * (float)n)), (int)((int)((f3 - f) * (float)n)), (int)((int)((f4 - f2) * (float)n)));
    }

    public static void resetCaps() {
        glCapMap.forEach(RenderUtils::setGlState);
    }

    public static void enableGlCap(int n) {
        RenderUtils.setGlCap(n, true);
    }

    public static void enableGlCap(int ... nArray) {
        for (int n : nArray) {
            RenderUtils.setGlCap(n, true);
            if ((0x49 & (0x49 ^ -" ".length())) <= " ".length()) continue;
            return;
        }
    }

    public static void disableGlCap(int n) {
        RenderUtils.setGlCap(n, true);
    }

    public static void disableGlCap(int ... nArray) {
        for (int n : nArray) {
            RenderUtils.setGlCap(n, false);
            if (null == null) continue;
            return;
        }
    }

    public static void setGlCap(int n, boolean bl) {
        glCapMap.put(n, GL11.glGetBoolean((int)n));
        RenderUtils.setGlState(n, bl);
    }

    public static void setGlState(int n, boolean bl) {
        if (bl) {
            GL11.glEnable((int)n);
            {}
        } else {
            GL11.glDisable((int)n);
        }
    }

    public static void drawScaledCustomSizeModalRect(int n, int n2, float f, float f2, int n3, int n4, int n5, int n6, float f3, float f4) {
        float f5 = 1.0f / f3;
        float f6 = 1.0f / f4;
        ITessellator iTessellator = classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));
        iWorldRenderer.pos(n, n2 + n6, 0.0).tex(f * f5, (f2 + (float)n4) * f6).endVertex();
        iWorldRenderer.pos(n + n5, n2 + n6, 0.0).tex((f + (float)n3) * f5, (f2 + (float)n4) * f6).endVertex();
        iWorldRenderer.pos(n + n5, n2, 0.0).tex((f + (float)n3) * f5, f2 * f6).endVertex();
        iWorldRenderer.pos(n, n2, 0.0).tex(f * f5, f2 * f6).endVertex();
        iTessellator.draw();
    }

    static {
        block1: {
            glCapMap = new HashMap<Integer, Boolean>();
            DISPLAY_LISTS_2D = new int[4];
            for (int i = 0; i < DISPLAY_LISTS_2D.length; ++i) {
                RenderUtils.DISPLAY_LISTS_2D[i] = GL11.glGenLists(1);
                if ("   ".length() > "  ".length()) continue;
                break block1;
            }
            GL11.glNewList((int)DISPLAY_LISTS_2D[0], 4864);
            RenderUtils.quickDrawRect(-7.0f, 2.0f, -4.0f, 3.0f);
            RenderUtils.quickDrawRect(4.0f, 2.0f, 7.0f, 3.0f);
            RenderUtils.quickDrawRect(-7.0f, 0.5f, -6.0f, 3.0f);
            RenderUtils.quickDrawRect(6.0f, 0.5f, 7.0f, 3.0f);
            GL11.glEndList();
            GL11.glNewList((int)DISPLAY_LISTS_2D[1], 4864);
            RenderUtils.quickDrawRect(-7.0f, 3.0f, -4.0f, 3.3f);
            RenderUtils.quickDrawRect(4.0f, 3.0f, 7.0f, 3.3f);
            RenderUtils.quickDrawRect(-7.3f, 0.5f, -7.0f, 3.3f);
            RenderUtils.quickDrawRect(7.0f, 0.5f, 7.3f, 3.3f);
            GL11.glEndList();
            GL11.glNewList((int)DISPLAY_LISTS_2D[2], 4864);
            RenderUtils.quickDrawRect(4.0f, -20.0f, 7.0f, -19.0f);
            RenderUtils.quickDrawRect(-7.0f, -20.0f, -4.0f, -19.0f);
            RenderUtils.quickDrawRect(6.0f, -20.0f, 7.0f, -17.5f);
            RenderUtils.quickDrawRect(-7.0f, -20.0f, -6.0f, -17.5f);
            GL11.glEndList();
            GL11.glNewList((int)DISPLAY_LISTS_2D[3], 4864);
            RenderUtils.quickDrawRect(7.0f, -20.0f, 7.3f, -17.5f);
            RenderUtils.quickDrawRect(-7.3f, -20.0f, -7.0f, -17.5f);
            RenderUtils.quickDrawRect(4.0f, -20.3f, 7.3f, -20.0f);
            RenderUtils.quickDrawRect(-7.3f, -20.3f, -4.0f, -20.0f);
            GL11.glEndList();
        }
    }

    private static int ESaVYojwcZBmEbi(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int ngQypnzgovMiAkfDIeP(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int jLRdLzIhKszvVKxbz(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int JLbytIEBUXdTpAUfYLC(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int JHSrGPjRpLucsq(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int xgFalwIFqAy(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int bnSiuNQtIrdrw(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int lJyAFlZSjfsQBGKt(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int iHgerHfXbCStUX(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int AwiSAasdRNIyLRnZsN(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int nXSEDNELHq(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int HRyrridLEGhfMXErjA(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int ZGDjpOoQuno(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int zUTIiGrTipRNW(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int vCNGZCaOWbrp(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int dVZhWNGISdbJJn(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int RzxomzHAyTsVtKJbTQw(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int QhrOUdxTuuiGyq(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }
}

