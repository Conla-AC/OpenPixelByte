/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.vector.Vector2f
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.vertex.IVertexBuffer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.ESP;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.MiniMapRegister;
import net.ccbluex.liquidbounce.utils.render.shader.shaders.RainbowShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

@ElementInfo(name="Radar", disableScale=true, priority=1)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0018H\u0002J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Radar;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "(DD)V", "backgroundAlphaValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "backgroundBlueValue", "backgroundGreenValue", "backgroundRedValue", "borderAlphaValue", "borderBlueValue", "borderGreenValue", "borderRainbowValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "borderRedValue", "borderStrengthValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "fovAngleValue", "fovMarkerVertexBuffer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/renderer/vertex/IVertexBuffer;", "fovSizeValue", "lastFov", "", "minimapValue", "playerShapeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "playerSizeValue", "rainbowXValue", "rainbowYValue", "sizeValue", "useESPColorsValue", "viewDistanceValue", "createFovIndicator", "angle", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "Companion", "LiquidBounce"})
public final class Radar
extends Element {
    public final FloatValue sizeValue;
    public final FloatValue viewDistanceValue;
    public final ListValue playerShapeValue;
    public final FloatValue playerSizeValue;
    public final BoolValue useESPColorsValue;
    public final FloatValue fovSizeValue;
    public final FloatValue fovAngleValue;
    public final BoolValue minimapValue;
    public final FloatValue rainbowXValue;
    public final FloatValue rainbowYValue;
    public final IntegerValue backgroundRedValue;
    public final IntegerValue backgroundGreenValue;
    public final IntegerValue backgroundBlueValue;
    public final IntegerValue backgroundAlphaValue;
    public final FloatValue borderStrengthValue;
    public final IntegerValue borderRedValue;
    public final IntegerValue borderGreenValue;
    public final IntegerValue borderBlueValue;
    public final IntegerValue borderAlphaValue;
    public final BoolValue borderRainbowValue;
    public IVertexBuffer fovMarkerVertexBuffer;
    public float lastFov;
    public static final float SQRT_OF_TWO;
    public static final Companion Companion;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @Nullable
    public Border drawElement() {
        float f;
        float f2;
        float f3;
        MiniMapRegister.MiniMapTexture miniMapTexture;
        int n;
        int n2;
        MiniMapRegister.INSTANCE.updateChunks();
        float f4 = ((Number)this.fovAngleValue.get()).floatValue();
        if (Radar.IYNgaCEafuW(this.lastFov, f4) != 0 || this.fovMarkerVertexBuffer == null) {
            Unit unit;
            IVertexBuffer iVertexBuffer = this.fovMarkerVertexBuffer;
            if (iVertexBuffer != null) {
                iVertexBuffer.deleteGlBuffers();
                unit = Unit.INSTANCE;
                {}
            } else {
                unit = null;
            }
            this.fovMarkerVertexBuffer = this.createFovIndicator(f4);
            this.lastFov = f4;
        }
        IEntity iEntity = MinecraftInstance.mc.getRenderViewEntity();
        if (iEntity == null) {
            Intrinsics.throwNpe();
        }
        IEntity iEntity2 = iEntity;
        float f5 = ((Number)this.sizeValue.get()).floatValue();
        if (!((Boolean)this.minimapValue.get()).booleanValue()) {
            RenderUtils.drawRect(0.0f, 0.0f, f5, f5, new Color(((Number)this.backgroundRedValue.get()).intValue(), ((Number)this.backgroundGreenValue.get()).intValue(), ((Number)this.backgroundBlueValue.get()).intValue(), ((Number)this.backgroundAlphaValue.get()).intValue()).getRGB());
        }
        float f6 = ((Number)this.viewDistanceValue.get()).floatValue() * 16.0f;
        double d = ((double)f6 + (double)((Number)this.fovSizeValue.get()).floatValue()) * ((double)f6 + (double)((Number)this.fovSizeValue.get()).floatValue());
        float f7 = f5 / 2.0f;
        float f8 = (float)this.getX();
        float f9 = (float)this.getY();
        float f10 = (float)this.getX();
        boolean bl = false;
        float f11 = (float)Math.ceil(f5);
        float f12 = f8 + f11;
        f11 = (float)this.getY();
        f8 = f12;
        bl = false;
        float f13 = (float)Math.ceil(f5);
        RenderUtils.makeScissorBox(f10, f9, f8, f11 + f13);
        GL11.glEnable(3089);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)f7, (float)f7, 0.0f);
        GL11.glRotatef((float)iEntity2.getRotationYaw(), 0.0f, 0.0f, -1.0f);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (((Boolean)this.minimapValue.get()).booleanValue()) {
            block56: {
                GL11.glEnable(3553);
                float f14 = f5 / ((Number)this.viewDistanceValue.get()).floatValue();
                int n3 = 1;
                float f15 = SQRT_OF_TWO * (((Number)this.viewDistanceValue.get()).floatValue() * 0.5f);
                boolean bl2 = false;
                int n4 = (int)Math.ceil(f15);
                bl2 = false;
                n2 = Math.max(n3, n4);
                double d2 = iEntity2.getPosX() / 16.0;
                double d3 = iEntity2.getPosZ() / 16.0;
                int n5 = -n2;
                int n6 = n2;
                if (n5 <= n6) {
                    do {
                        block55: {
                            int n7;
                            if ((n = -n2) <= (n7 = n2)) {
                                do {
                                    MiniMapRegister miniMapRegister = MiniMapRegister.INSTANCE;
                                    boolean bl3 = false;
                                    double d4 = Math.floor(d2);
                                    int n8 = (int)d4 + n5;
                                    bl3 = false;
                                    double d5 = Math.floor(d3);
                                    miniMapTexture = miniMapRegister.getChunkTextureAt(n8, (int)d5 + n);
                                    if (miniMapTexture != null) {
                                        double d6 = f14;
                                        double d7 = d2;
                                        boolean bl4 = false;
                                        d5 = Math.floor(d2);
                                        double d8 = (d7 - (double)((long)d5) - 1.0 - (double)n5) * d6;
                                        d7 = d3;
                                        boolean bl5 = false;
                                        d5 = Math.floor(d3);
                                        double d9 = (d7 - (double)((long)d5) - 1.0 - (double)n) * d6;
                                        MinecraftInstance.classProvider.getGlStateManager().bindTexture(miniMapTexture.getTexture().func_110552_b());
                                        GL11.glBegin(7);
                                        GL11.glTexCoord2f(0.0f, 0.0f);
                                        GL11.glVertex2d((double)d8, (double)d9);
                                        GL11.glTexCoord2f(0.0f, 1.0f);
                                        GL11.glVertex2d((double)d8, (double)(d9 + (double)f14));
                                        GL11.glTexCoord2f(1.0f, 1.0f);
                                        GL11.glVertex2d((double)(d8 + (double)f14), (double)(d9 + (double)f14));
                                        GL11.glTexCoord2f(1.0f, 0.0f);
                                        GL11.glVertex2d((double)(d8 + (double)f14), (double)d9);
                                        GL11.glEnd();
                                    }
                                    if (n == n7) break block55;
                                    ++n;
                                } while ("   ".length() >= "   ".length());
                                return null;
                            }
                        }
                        if (n5 == n6) break block56;
                        ++n5;
                    } while ("  ".length() < "   ".length());
                    return null;
                }
            }
            MinecraftInstance.classProvider.getGlStateManager().bindTexture(0);
            GL11.glDisable(3553);
        }
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        boolean bl6 = StringsKt.equals((String)this.playerShapeValue.get(), "triangle", true);
        n2 = StringsKt.equals((String)this.playerShapeValue.get(), "circle", true) ? 1 : 0;
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        if (n2 != 0) {
            GL11.glEnable(2832);
        }
        float f16 = ((Number)this.playerSizeValue.get()).floatValue();
        GL11.glEnable(2881);
        if (bl6) {
            f16 *= 2.0f;
            {}
        } else {
            iWorldRenderer.begin(0, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
            GL11.glPointSize((float)f16);
        }
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        for (IEntity object2 : iWorldClient.getLoadedEntityList()) {
            if (Intrinsics.areEqual(object2, MinecraftInstance.mc.getThePlayer()) ^ true && EntityUtils.isSelected(object2, false)) {
                Vector2f vector2f = new Vector2f((float)(iEntity2.getPosX() - object2.getPosX()), (float)(iEntity2.getPosZ() - object2.getPosZ()));
                if (Radar.eCGxxjvPNyBgxHQqv(d, vector2f.lengthSquared()) < 0) {
                    {}
                } else {
                    int n3;
                    if (bl6 || Radar.ShqYzgtErfr(((Number)this.fovSizeValue.get()).floatValue(), 0.0f) > 0) {
                        n3 = 1;
                        {}
                    } else {
                        n3 = 0;
                    }
                    if ((n = n3) != 0) {
                        GL11.glPushMatrix();
                        GL11.glTranslatef((float)(vector2f.x / f6 * f5), (float)(vector2f.y / f6 * f5), 0.0f);
                        GL11.glRotatef((float)object2.getRotationYaw(), 0.0f, 0.0f, 1.0f);
                    }
                    if (Radar.ShqYzgtErfr(((Number)this.fovSizeValue.get()).floatValue(), 0.0f) > 0) {
                        float f14;
                        GL11.glPushMatrix();
                        GL11.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
                        float f18 = ((Number)this.fovSizeValue.get()).floatValue() / f6 * f5;
                        GL11.glScalef((float)f18, (float)f18, (float)f18);
                        if (((Boolean)this.minimapValue.get()).booleanValue()) {
                            f14 = 0.75f;
                            {}
                        } else {
                            f14 = 0.25f;
                        }
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, (float)f14);
                        if (this.fovMarkerVertexBuffer == null) {
                            Intrinsics.throwNpe();
                        }
                        this.fovMarkerVertexBuffer.bindBuffer();
                        GL11.glEnableClientState(32884);
                        GL11.glVertexPointer(3, 5126, 12, 0L);
                        this.fovMarkerVertexBuffer.drawArrays(6);
                        this.fovMarkerVertexBuffer.unbindBuffer();
                        GL11.glDisableClientState(32884);
                        GL11.glPopMatrix();
                    }
                    if (bl6) {
                        if (((Boolean)this.useESPColorsValue.get()).booleanValue()) {
                            Module module = LiquidBounce.INSTANCE.getModuleManager().get(ESP.class);
                            if (module == null) {
                                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.ESP");
                            }
                            Color color = ((ESP)module).getColor(object2);
                            GL11.glColor4f((float)((float)color.getRed() / 255.0f), (float)((float)color.getGreen() / 255.0f), (float)((float)color.getBlue() / 255.0f), 1.0f);
                            {}
                        } else {
                            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                        }
                        GL11.glBegin(4);
                        GL11.glVertex2f((float)(-f16 * 0.25f), (float)(f16 * 0.5f));
                        GL11.glVertex2f((float)(f16 * 0.25f), (float)(f16 * 0.5f));
                        GL11.glVertex2f(0.0f, (float)(-f16 * 0.5f));
                        GL11.glEnd();
                        {}
                    } else {
                        Module module = LiquidBounce.INSTANCE.getModuleManager().get(ESP.class);
                        if (module == null) {
                            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.ESP");
                        }
                        Color color = ((ESP)module).getColor(object2);
                        iWorldRenderer.pos(vector2f.x / f6 * f5, vector2f.y / f6 * f5, 0.0).color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, 1.0f).endVertex();
                    }
                    if (n != 0) {
                        GL11.glPopMatrix();
                    }
                }
            }
            if (null == null) continue;
            return null;
        }
        if (!bl6) {
            iTessellator.draw();
        }
        if (n2 != 0) {
            GL11.glDisable(2832);
        }
        GL11.glDisable(2881);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glDisable(3089);
        GL11.glPopMatrix();
        RainbowShader.Companion companion = RainbowShader.Companion;
        boolean bl7 = (Boolean)this.borderRainbowValue.get();
        if (Radar.IYNgaCEafuW(((Number)this.rainbowXValue.get()).floatValue(), 0.0f) == 0) {
            f3 = 0.0f;
            {}
        } else {
            f3 = f2 = 1.0f / ((Number)this.rainbowXValue.get()).floatValue();
        }
        if (Radar.IYNgaCEafuW(((Number)this.rainbowYValue.get()).floatValue(), 0.0f) == 0) {
            f = 0.0f;
            {}
        } else {
            f = 1.0f / ((Number)this.rainbowYValue.get()).floatValue();
        }
        float f19 = f;
        float f20 = (float)(System.currentTimeMillis() % 10000L) / 10000.0f;
        boolean bl8 = false;
        RainbowShader rainbowShader = RainbowShader.INSTANCE;
        if (bl7) {
            rainbowShader.setStrengthX(f3);
            rainbowShader.setStrengthY(f19);
            rainbowShader.setOffset(f20);
            rainbowShader.startShader();
        }
        Closeable closeable = rainbowShader;
        bl7 = false;
        Throwable throwable = null;
        try {
            Object object3 = (RainbowShader)closeable;
            boolean bl9 = false;
            RenderUtils.drawBorder(0.0f, 0.0f, f5, f5, ((Number)this.borderStrengthValue.get()).floatValue(), new Color(((Number)this.borderRedValue.get()).intValue(), ((Number)this.borderGreenValue.get()).intValue(), ((Number)this.borderBlueValue.get()).intValue(), ((Number)this.borderAlphaValue.get()).intValue()).getRGB());
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            RenderUtils.glColor(((Number)this.borderRedValue.get()).intValue(), ((Number)this.borderGreenValue.get()).intValue(), ((Number)this.borderBlueValue.get()).intValue(), ((Number)this.borderAlphaValue.get()).intValue());
            GL11.glLineWidth((float)((Number)this.borderStrengthValue.get()).floatValue());
            GL11.glBegin(1);
            GL11.glVertex2f((float)f7, 0.0f);
            GL11.glVertex2f((float)f7, (float)f5);
            GL11.glVertex2f(0.0f, (float)f7);
            GL11.glVertex2f((float)f5, (float)f7);
            GL11.glEnd();
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDisable(2848);
            object3 = Unit.INSTANCE;
            {}
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return new Border(0.0f, 0.0f, f5, f5);
    }

    public final IVertexBuffer createFovIndicator(float f) {
        float f2;
        IWorldRenderer iWorldRenderer = MinecraftInstance.classProvider.getTessellatorInstance().getWorldRenderer();
        iWorldRenderer.begin(6, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        float f3 = (90.0f - f * 0.5f) / 180.0f * (float)Math.PI;
        float f4 = f2 = (90.0f + f * 0.5f) / 180.0f * (float)Math.PI;
        double d = 1.0;
        iWorldRenderer.pos(0.0, 0.0, 0.0).endVertex();
        while (Radar.DNZwSOcaJnnhELKTALh(f4, f3) >= 0) {
            IWorldRenderer iWorldRenderer2 = iWorldRenderer;
            boolean bl = false;
            float f5 = (float)Math.cos(f4);
            double d2 = (double)f5 * d;
            bl = false;
            float f6 = (float)Math.sin(f4);
            iWorldRenderer2.pos(d2, (double)f6 * d, 0.0).endVertex();
            f4 -= 0.15f;
            if (4 > "  ".length()) continue;
            return null;
        }
        IVertexBuffer iVertexBuffer = MinecraftInstance.classProvider.createSafeVertexBuffer(iWorldRenderer.getVertexFormat());
        iWorldRenderer.finishDrawing();
        iWorldRenderer.reset();
        iVertexBuffer.bufferData(iWorldRenderer.getByteBuffer());
        return iVertexBuffer;
    }

    public Radar(double d, double d2) {
        super(d, d2, 0.0f, null, 12, null);
        this.sizeValue = new FloatValue("Size", 90.0f, 30.0f, 500.0f);
        this.viewDistanceValue = new FloatValue("View Distance", 4.0f, 0.5f, 32.0f);
        this.playerShapeValue = new ListValue("Player Shape", new String[]{"Triangle", "Rectangle", "Circle"}, "Triangle");
        this.playerSizeValue = new FloatValue("Player Size", 2.0f, 0.5f, 20.0f);
        this.useESPColorsValue = new BoolValue("Use ESP Colors", true);
        this.fovSizeValue = new FloatValue("FOV Size", 10.0f, 0.0f, 50.0f);
        this.fovAngleValue = new FloatValue("FOV Angle", 70.0f, 30.0f, 160.0f);
        this.minimapValue = new BoolValue("Minimap", true);
        this.rainbowXValue = new FloatValue("Rainbow-X", -1000.0f, -2000.0f, 2000.0f);
        this.rainbowYValue = new FloatValue("Rainbow-Y", -1000.0f, -2000.0f, 2000.0f);
        this.backgroundRedValue = new IntegerValue("Background Red", 0, 0, 255);
        this.backgroundGreenValue = new IntegerValue("Background Green", 0, 0, 255);
        this.backgroundBlueValue = new IntegerValue("Background Blue", 0, 0, 255);
        this.backgroundAlphaValue = new IntegerValue("Background Alpha", 50, 0, 255);
        this.borderStrengthValue = new FloatValue("Border Strength", 2.0f, 1.0f, 5.0f);
        this.borderRedValue = new IntegerValue("Border Red", 0, 0, 255);
        this.borderGreenValue = new IntegerValue("Border Green", 0, 0, 255);
        this.borderBlueValue = new IntegerValue("Border Blue", 0, 0, 255);
        this.borderAlphaValue = new IntegerValue("Border Alpha", 150, 0, 255);
        this.borderRainbowValue = new BoolValue("Border Rainbow", false);
    }

    public Radar(double d, double d2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? 5.0 : d), (((n & 2) != 0) ? 130.0 : d2));
    }

    public Radar() {
        this(0.0, 0.0, 3, (DefaultConstructorMarker)null);
    }

    static {
        Companion = new Companion(null);
        float f = 2.0f;
        boolean bl = false;
        SQRT_OF_TWO = (float)Math.sqrt(f);
    }

    private static int ShqYzgtErfr(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int IYNgaCEafuW(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int eCGxxjvPNyBgxHQqv(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int DNZwSOcaJnnhELKTALh(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Radar$Companion;", "", "()V", "SQRT_OF_TWO", "", "LiquidBounce"})
    public static final class Companion {
        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

