/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.recovered.custom.HanaBiColors;
import net.ccbluex.liquidbounce.recovered.custom.PotionData;
import net.ccbluex.liquidbounce.recovered.custom.Translate;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Effects")
public class Effects
extends Element {
    public final Map<IPotion, PotionData> potionMap = new HashMap<IPotion, PotionData>();

    @Override
    public Border drawElement() {
        GlStateManager.func_179094_E();
        int n = 0;
        for (IPotionEffect iPotionEffect : mc.getThePlayer().getActivePotionEffects()) {
            int n2;
            int n3;
            PotionData potionData;
            IPotion iPotion = functions.getPotionById(iPotionEffect.getPotionID());
            String string = functions.formatI18n(iPotion.getName(), new String[0]);
            if (this.potionMap.containsKey(iPotion) && this.potionMap.get((Object)iPotion).level == iPotionEffect.getAmplifier()) {
                potionData = this.potionMap.get(iPotion);
                {}
            } else {
                potionData = new PotionData(iPotion, new Translate(0.0f, -40.0f + (float)n), iPotionEffect.getAmplifier());
                this.potionMap.put(iPotion, potionData);
            }
            boolean bl = true;
            for (IPotionEffect iPotionEffect2 : mc.getThePlayer().getActivePotionEffects()) {
                if (iPotionEffect2.getAmplifier() == potionData.level) {
                    bl = false;
                    if (0 == 0) break;
                    return null;
                }
                if (-" ".length() == -" ".length()) continue;
                return null;
            }
            if (bl) {
                this.potionMap.remove(iPotion);
            }
            try {
                n3 = Integer.parseInt(iPotionEffect.getDurationString().split(":")[0]);
                n2 = Integer.parseInt(iPotionEffect.getDurationString().split(":")[1]);
                {}
            }
            catch (Exception exception) {
                n3 = 100;
                n2 = 1000;
            }
            int n4 = n3 * 60 + n2;
            if (potionData.getMaxTimer() == 0 || Effects.dvmqpKfbuU(n4, potionData.getMaxTimer()) > 0) {
                potionData.maxTimer = n4;
            }
            float f = 0.0f;
            if (Effects.dvmqpKfbuU(n4, 0.0) >= 0) {
                f = (float)((double)n4 / (double)potionData.getMaxTimer() * 100.0);
            }
            int n5 = Math.round(potionData.translate.getY() + 5.0f);
            f = Math.max(f, 2.0f);
            potionData.translate.interpolate(0.0f, n, 0.1);
            potionData.animationX = (float)RenderUtils.getAnimationState2(potionData.getAnimationX(), 1.2f * f, Math.max(10.0f, Math.abs(potionData.animationX - 1.2f * f) * 15.0f) * 0.3f);
            RenderUtils.drawRectPotion(0.0f, potionData.translate.getY(), 120.0f, potionData.translate.getY() + 30.0f, ClientUtils.reAlpha(HanaBiColors.GREY.c, 0.1f));
            RenderUtils.drawRectPotion(0.0f, potionData.translate.getY(), potionData.animationX, potionData.translate.getY() + 30.0f, ClientUtils.reAlpha(new Color(34, 24, 20).brighter().getRGB(), 0.3f));
            RenderUtils.drawShadowWithCustomAlpha(0.0f, Math.round(potionData.translate.getY()), 120.0f, 30.0f, 200.0f);
            float f2 = potionData.translate.getY() + 13.0f;
            Fonts.fontSFUI35.drawString(string + " " + this.intToRomanByGreedy(iPotionEffect.getAmplifier() + 1), 29.0f, f2 - (float)mc.getFontRendererObj().getFontHeight(), ClientUtils.reAlpha(HanaBiColors.WHITE.c, 0.8f));
            Fonts.font35.drawString(iPotionEffect.getDurationString(), 29.0f, f2 + 4.0f, ClientUtils.reAlpha(new Color(200, 200, 200).getRGB(), 0.5f));
            if (iPotion.getHasStatusIcon()) {
                GlStateManager.func_179094_E();
                GL11.glDisable(2929);
                GL11.glEnable(3042);
                GL11.glDepthMask((boolean)false);
                OpenGlHelper.func_148821_a(770, 771, 1, 0);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                int n6 = iPotion.getStatusIconIndex();
                mc.getTextureManager().bindTexture(classProvider.createResourceLocation("textures/gui/container/inventory.png"));
                Effects.mc2.field_71456_v.func_175174_a(6.0f, (float)(n5 + 40), n6 % 8 * 18, 198 + n6 / 8 * 18, 18, 18);
                GL11.glDepthMask((boolean)true);
                GL11.glDisable(3042);
                GL11.glEnable(2929);
                GlStateManager.func_179121_F();
            }
            n -= 35;
            if ("  ".length() != -" ".length()) continue;
            return null;
        }
        GlStateManager.func_179121_F();
        return new Border(0.0f, 0.0f, 120.0f, 30.0f);
    }

    public String intToRomanByGreedy(int n) {
        int[] nArray = new int[]{1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] stringArray = new String[]{"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length && n >= 0; ++i) {
            while (nArray[i] <= n) {
                n -= nArray[i];
                stringBuilder.append(stringArray[i]);
                if (-4 < 0) continue;
                return null;
            }
            if ("   ".length() < 4) continue;
            return null;
        }
        return stringBuilder.toString();
    }

    private static int dvmqpKfbuU(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

