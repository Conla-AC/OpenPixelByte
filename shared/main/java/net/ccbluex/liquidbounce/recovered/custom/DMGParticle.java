/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.EntityLivingBase
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.Criticals;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.injection.backend.EntityLivingBaseImplKt;
import net.ccbluex.liquidbounce.recovered.custom.Location;
import net.ccbluex.liquidbounce.recovered.custom.Particles;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="DMGParticle", description="Display heatlh volume change value", category=ModuleCategory.RENDER)
public class DMGParticle
extends Module {
    public HashMap<EntityLivingBase, Float> healthMap = new HashMap();
    public List<Particles> particles = new ArrayList<Particles>();

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        EntityLivingBase entityLivingBase;
        Particles particles;
        KillAura killAura = (KillAura)LiquidBounce.moduleManager.getModule(KillAura.class);
        for (int i = 0; i < this.particles.size(); ++i) {
            int n;
            particles = this.particles.get(i);
            if ((n = ++particles.ticks) < 10) {
                particles.location.setY(particles.location.getY() + (double)particles.ticks * 0.002);
            }
            if (n <= 20) continue;
            this.particles.remove(particles);
            if (null == null) continue;
            return;
        }
        if (killAura.getTarget() == null) {
            entityLivingBase = null;
            {}
        } else {
            entityLivingBase = EntityLivingBaseImplKt.unwrap(killAura.getTarget());
        }
        EntityLivingBase damageTarget = entityLivingBase;
        if (damageTarget == null || damageTarget == mc.getThePlayer()) {
            return;
        }
        if (!this.healthMap.containsKey(damageTarget)) {
            this.healthMap.put((EntityLivingBase)damageTarget, Float.valueOf(damageTarget.func_110143_aJ()));
        }
        float f = this.healthMap.get(damageTarget).floatValue();
        float f2 = damageTarget.func_110143_aJ();
        Criticals criticals = (Criticals)LiquidBounce.moduleManager.get(Criticals.class);
        if (DMGParticle.xkdrsidQbHhWxDY(f, f2) != 0) {
            String string;
            if (DMGParticle.TCsifDeLmDrYCENdkqE(f - f2, 0.0f) < 0) {
                string = "\u00a7a" + DMGParticle.roundToPlace((f - f2) * -1.0f, 1);
                {}
            } else {
                string = "\u00a7e" + DMGParticle.roundToPlace(f - f2, 1);
            }
            Location location = new Location((EntityLivingBase)damageTarget);
            location.setY(damageTarget.func_174813_aQ().field_72338_b + (damageTarget.func_174813_aQ().field_72337_e - damageTarget.func_174813_aQ().field_72338_b) / 2.0);
            location.setX(location.getX() - 0.5 + (double)new Random(System.currentTimeMillis()).nextInt(5) * 0.15);
            location.setZ(location.getZ() - 0.5 + (double)new Random(System.currentTimeMillis() + 1L).nextInt(5) * 0.15);
            this.particles.add(new Particles(location, string));
            this.healthMap.remove(damageTarget);
            this.healthMap.put((EntityLivingBase)damageTarget, Float.valueOf(damageTarget.func_110143_aJ()));
        }
    }

    @EventTarget
    public void onRender(Render3DEvent render3DEvent) {
        for (Particles particles : this.particles) {
            double d = particles.location.getX();
            mc.getRenderManager();
            double d2 = d - mc.getRenderManager().getRenderPosX();
            double d3 = particles.location.getY();
            mc.getRenderManager();
            double d4 = d3 - mc.getRenderManager().getRenderPosY();
            double d5 = particles.location.getZ();
            mc.getRenderManager();
            double d6 = d5 - mc.getRenderManager().getRenderPosZ();
            GlStateManager.func_179094_E();
            GlStateManager.func_179088_q();
            GlStateManager.func_179136_a(1.0f, -1500000.0f);
            GlStateManager.func_179109_b((float)((float)d2), (float)((float)d4), (float)((float)d6));
            GlStateManager.func_179114_b((float)(-mc.getRenderManager().getPlayerViewY()), 0.0f, 1.0f, 0.0f);
            float f = 1.0f;
            GlStateManager.func_179114_b((float)mc.getRenderManager().getPlayerViewX(), (float)f, 0.0f, 0.0f);
            double d7 = 0.025;
            GlStateManager.func_179139_a(-0.025, -0.025, 0.025);
            DMGParticle.enableGL2D();
            DMGParticle.disableGL2D();
            GL11.glDepthMask((boolean)false);
            mc.getFontRendererObj().drawString(particles.text, -(mc.getFontRendererObj().getStringWidth(particles.text) / 2), -(mc.getFontRendererObj().getFontHeight() - 1), 0, true);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glDepthMask((boolean)true);
            GlStateManager.func_179136_a(1.0f, 1500000.0f);
            GlStateManager.func_179113_r();
            GlStateManager.func_179121_F();
            if (0 == 0) continue;
            return;
        }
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

    public static double roundToPlace(double d, int n) {
        if (n < 0) {
            throw new IllegalArgumentException();
        }
        return new BigDecimal(d).setScale(n, RoundingMode.HALF_UP).doubleValue();
    }

    private static int xkdrsidQbHhWxDY(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int TCsifDeLmDrYCENdkqE(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

