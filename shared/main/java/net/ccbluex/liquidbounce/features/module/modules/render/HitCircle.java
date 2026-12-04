/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.recovered.custom.ColorManager;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="HitCircle", description="catbounce.", category=ModuleCategory.RENDER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/HitCircle;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "a", "", "getA", "()I", "setA", "(I)V", "killAura", "Lnet/ccbluex/liquidbounce/features/module/modules/combat/KillAura;", "lineWidthValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "radius", "getRadius", "()Lnet/ccbluex/liquidbounce/value/FloatValue;", "renderModeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "onRender3D", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "LiquidBounce"})
public final class HitCircle
extends Module {
    @NotNull
    public final FloatValue radius = new FloatValue("Radius", 2.0f, 0.1f, 4.0f);
    public final ListValue renderModeValue = new ListValue("RenderMode", new String[]{"Circle", "Polygon", "None"}, "Polygon");
    public final FloatValue lineWidthValue = new FloatValue("LineWidth", 1.0f, 1.0f, 10.0f);
    public KillAura killAura;
    public int a;

    @NotNull
    public final FloatValue getRadius() {
        return this.radius;
    }

    public final int getA() {
        return this.a;
    }

    public final void setA(int n) {
        this.a = n;
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        KillAura killAura = this.killAura = (KillAura)module;
        if (killAura == null) {
            Intrinsics.throwUninitializedPropertyAccessException("killAura");
        }
        IEntityLivingBase iEntityLivingBase = killAura.getTarget();
        if (Intrinsics.areEqual((String)this.renderModeValue.get(), "None") ^ true) {
            if (iEntityLivingBase == null) {
                return;
            }
            int[] nArray = new int[]{0};
            if (StringsKt.equals((String)this.renderModeValue.get(), "Circle", true)) {
                GL11.glPushMatrix();
                GL11.glDisable(3553);
                GL11.glEnable(2848);
                GL11.glEnable(2881);
                GL11.glEnable(2832);
                GL11.glEnable(3042);
                GL11.glBlendFunc(770, 771);
                GL11.glHint(3154, 4354);
                GL11.glHint(3155, 4354);
                GL11.glHint(3153, 4354);
                GL11.glDisable(2929);
                GL11.glDepthMask((boolean)false);
                GL11.glLineWidth((float)((Number)this.lineWidthValue.get()).floatValue());
                GL11.glBegin(3);
                double d = iEntityLivingBase.getLastTickPosX() + (iEntityLivingBase.getPosX() - iEntityLivingBase.getLastTickPosX()) * (double)render3DEvent.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                double d2 = iEntityLivingBase.getLastTickPosY() + (iEntityLivingBase.getPosY() - iEntityLivingBase.getLastTickPosY()) * (double)render3DEvent.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosY();
                double d3 = iEntityLivingBase.getLastTickPosZ() + (iEntityLivingBase.getPosZ() - iEntityLivingBase.getLastTickPosZ()) * (double)render3DEvent.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosZ();
                int n = 359;
                for (int i = 0; i <= n; ++i) {
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    double d4 = (double)i / 50.0 * 1.75;
                    double d5 = (double)iEntityPlayerSP.getTicksExisted() / 70.0;
                    boolean bl = false;
                    double d6 = Math.sin(d4);
                    int n2 = Color.HSBtoRGB((float)((d5 + d6) % 1.0), 0.7f, 1.0f);
                    Color color = new Color(n2);
                    GL11.glColor3f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f));
                    d4 = (double)i * (Math.PI * 2) / 45.0;
                    d5 = ((Number)this.radius.get()).doubleValue();
                    double d7 = d;
                    bl = false;
                    d6 = Math.cos(d4);
                    double d8 = d7 + d5 * d6;
                    d4 = (double)i * (Math.PI * 2) / 45.0;
                    double d9 = ((Number)this.radius.get()).doubleValue();
                    d6 = d3;
                    d5 = d2;
                    d7 = d8;
                    bl = false;
                    double d10 = Math.sin(d4);
                    GL11.glVertex3d((double)d7, (double)d5, (double)(d6 + d9 * d10));
                    if (-" ".length() <= "   ".length()) continue;
                    return;
                }
                GL11.glEnd();
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                GL11.glDisable(2848);
                GL11.glDisable(2881);
                GL11.glEnable(2832);
                GL11.glEnable(3553);
                GL11.glPopMatrix();
                {}
            } else {
                float f = ((Number)this.radius.get()).floatValue();
                GL11.glPushMatrix();
                GL11.glDisable(3553);
                RenderUtils.startDrawing();
                GL11.glDisable(2929);
                GL11.glDepthMask((boolean)false);
                GL11.glLineWidth((float)((Number)this.lineWidthValue.get()).floatValue());
                GL11.glBegin(3);
                double d = iEntityLivingBase.getLastTickPosX() + (iEntityLivingBase.getPosX() - iEntityLivingBase.getLastTickPosX()) * (double)render3DEvent.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                double d11 = iEntityLivingBase.getLastTickPosY() + (iEntityLivingBase.getPosY() - iEntityLivingBase.getLastTickPosY()) * (double)render3DEvent.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosY();
                double d12 = iEntityLivingBase.getLastTickPosZ() + (iEntityLivingBase.getPosZ() - iEntityLivingBase.getLastTickPosZ()) * (double)render3DEvent.getPartialTicks() - MinecraftInstance.mc.getRenderManager().getViewerPosZ();
                int n = 10;
                for (int i = 0; i <= n; ++i) {
                    double d13;
                    double d14;
                    double d15;
                    boolean bl;
                    double d16;
                    double d17;
                    double d18;
                    nArray[0] = nArray[0] + 1;
                    Color color = new Color(ColorManager.astolfoRainbow(nArray[0] * 100, 5, 107));
                    GL11.glColor3f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f));
                    if (HitCircle.geLloKNCcxG(f, 0.8) < 0 && HitCircle.rbmFesJNaGsU(f, 0.0) > 0) {
                        d18 = (double)i * (Math.PI * 2) / 3.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d19 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 3.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d19;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 1.5) < 0 && HitCircle.rbmFesJNaGsU(f, 0.7) > 0) {
                        nArray[0] = nArray[0] + 1;
                        RenderUtils.glColor(new Color(80, 255, 255, 200));
                        d18 = (double)i * (Math.PI * 2) / 4.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d20 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 4.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d20;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 2.0) < 0 && HitCircle.rbmFesJNaGsU(f, 1.4) > 0) {
                        nArray[0] = nArray[0] + 1;
                        RenderUtils.glColor(new Color(80, 255, 255, 200));
                        d18 = (double)i * (Math.PI * 2) / 5.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d21 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 5.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d21;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 2.4) < 0 && HitCircle.rbmFesJNaGsU(f, 1.9) > 0) {
                        nArray[0] = nArray[0] + 1;
                        RenderUtils.glColor(new Color(80, 255, 255, 200));
                        d18 = (double)i * (Math.PI * 2) / 6.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d22 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 6.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d22;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 2.7) < 0 && HitCircle.rbmFesJNaGsU(f, 2.3) > 0) {
                        nArray[0] = nArray[0] + 1;
                        RenderUtils.glColor(new Color(80, 255, 255, 200));
                        d18 = (double)i * (Math.PI * 2) / 7.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d23 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 7.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d23;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 6.0) < 0 && HitCircle.rbmFesJNaGsU(f, 2.6) > 0) {
                        nArray[0] = nArray[0] + 1;
                        RenderUtils.glColor(new Color(80, 255, 255, 200));
                        d18 = (double)i * (Math.PI * 2) / 8.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d24 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 8.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d24;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 7.0) < 0 && HitCircle.rbmFesJNaGsU(f, 5.9) > 0) {
                        nArray[0] = nArray[0] + 1;
                        RenderUtils.glColor(new Color(80, 255, 255, 200));
                        d18 = (double)i * (Math.PI * 2) / 9.0;
                        d17 = f;
                        d16 = d;
                        bl = false;
                        d15 = Math.cos(d18);
                        double d25 = d16 + d17 * d15;
                        d18 = (double)i * (Math.PI * 2) / 9.0;
                        d14 = f;
                        d15 = d12;
                        d17 = d11;
                        d16 = d25;
                        bl = false;
                        d13 = Math.sin(d18);
                        GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    }
                    if (HitCircle.geLloKNCcxG(f, 11.0) >= 0 || HitCircle.rbmFesJNaGsU(f, 6.9) <= 0) continue;
                    nArray[0] = nArray[0] + 1;
                    RenderUtils.glColor(new Color(80, 255, 255, 200));
                    d18 = (double)i * (Math.PI * 2) / 10.0;
                    d17 = f;
                    d16 = d;
                    bl = false;
                    d15 = Math.cos(d18);
                    double d26 = d16 + d17 * d15;
                    d18 = (double)i * (Math.PI * 2) / 10.0;
                    d14 = f;
                    d15 = d12;
                    d17 = d11;
                    d16 = d26;
                    bl = false;
                    d13 = Math.sin(d18);
                    GL11.glVertex3d((double)d16, (double)d17, (double)(d15 + d14 * d13));
                    if ("  ".length() > 0) continue;
                    return;
                }
                GL11.glEnd();
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                RenderUtils.stopDrawing();
                GL11.glEnable(3553);
                GL11.glPopMatrix();
            }
        }
    }

    private static int rbmFesJNaGsU(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int geLloKNCcxG(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

