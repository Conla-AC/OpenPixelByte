/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraft.client.shader.Shader
 *  net.minecraft.client.shader.ShaderUniform
 *  net.minecraft.util.ResourceLocation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package me.utils.render;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import me.ShaderGroup;
import net.ccbluex.liquidbounce.recovered.custom.Stencil;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bJ*\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lme/utils/render/ShadowUtils;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "blurDirectory", "Lnet/minecraft/util/ResourceLocation;", "frameBuffer", "Lnet/minecraft/client/shader/Framebuffer;", "initFramebuffer", "lastHeight", "", "lastStrength", "", "lastWidth", "resultBuffer", "getResultBuffer", "()Lnet/minecraft/client/shader/Framebuffer;", "setResultBuffer", "(Lnet/minecraft/client/shader/Framebuffer;)V", "shaderGroup", "Lme/ShaderGroup;", "initShaderIfRequired", "", "sc", "Lnet/minecraft/client/gui/ScaledResolution;", "strength", "shadow", "drawMethod", "Lkotlin/Function0;", "cutMethod", "LiquidBounce"})
public final class ShadowUtils
extends MinecraftInstance {
    public static Framebuffer initFramebuffer;
    public static Framebuffer frameBuffer;
    @Nullable
    public static Framebuffer resultBuffer;
    public static ShaderGroup shaderGroup;
    public static int lastWidth;
    public static int lastHeight;
    public static float lastStrength;
    public static final ResourceLocation blurDirectory;
    public static final ShadowUtils INSTANCE;

    @Nullable
    public final Framebuffer getResultBuffer() {
        return resultBuffer;
    }

    public final void setResultBuffer(@Nullable Framebuffer framebuffer) {
        resultBuffer = framebuffer;
    }

    public final void initShaderIfRequired(@NotNull ScaledResolution scaledResolution, float f) throws IOException {
        int n;
        int n2;
        Intrinsics.checkParameterIsNotNull(scaledResolution, "sc");
        int n3 = scaledResolution.func_78326_a();
        int n4 = scaledResolution.func_78328_b();
        int n5 = scaledResolution.func_78325_e();
        if (lastWidth != n3 || lastHeight != n4 || initFramebuffer == null || frameBuffer == null || shaderGroup == null) {
            Framebuffer framebuffer = initFramebuffer = new Framebuffer(n3 * n5, n4 * n5, true);
            if (framebuffer == null) {
                Intrinsics.throwNpe();
            }
            framebuffer.func_147604_a(0.0f, 0.0f, 0.0f, 0.0f);
            Framebuffer framebuffer2 = initFramebuffer;
            if (framebuffer2 == null) {
                Intrinsics.throwNpe();
            }
            framebuffer2.func_147607_a(9729);
            Minecraft minecraft = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull(minecraft, "Minecraft.getMinecraft()");
            TextureManager textureManager = minecraft.func_110434_K();
            Minecraft minecraft2 = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull(minecraft2, "Minecraft.getMinecraft()");
            IResourceManager iResourceManager = minecraft2.func_110442_L();
            Framebuffer framebuffer3 = initFramebuffer;
            if (framebuffer3 == null) {
                Intrinsics.throwNpe();
            }
            ShaderGroup shaderGroup = ShadowUtils.shaderGroup = new ShaderGroup(textureManager, iResourceManager, framebuffer3, blurDirectory);
            if (shaderGroup == null) {
                Intrinsics.throwNpe();
            }
            shaderGroup.createBindFramebuffers(n3 * n5, n4 * n5);
            ShaderGroup shaderGroup2 = ShadowUtils.shaderGroup;
            if (shaderGroup2 == null) {
                Intrinsics.throwNpe();
            }
            frameBuffer = shaderGroup2.mainFramebuffer;
            ShaderGroup shaderGroup3 = ShadowUtils.shaderGroup;
            if (shaderGroup3 == null) {
                Intrinsics.throwNpe();
            }
            resultBuffer = shaderGroup3.getFramebufferRaw("braindead");
            lastWidth = n3;
            lastHeight = n4;
            lastStrength = f;
            n2 = 1;
            for (n = 0; n <= n2; ++n) {
                ShaderGroup shaderGroup4 = ShadowUtils.shaderGroup;
                if (shaderGroup4 == null) {
                    Intrinsics.throwNpe();
                }
                Shader shader = shaderGroup4.listShaders.get(n);
                Intrinsics.checkExpressionValueIsNotNull(shader, "shaderGroup!!.listShaders[i]");
                ShaderUniform shaderUniform = shader.func_148043_c().func_147991_a("Radius");
                if (shaderUniform == null) {
                    Intrinsics.throwNpe();
                }
                shaderUniform.func_148090_a(f);
                if ("  ".length() != 0) continue;
                return;
            }
        }
        if (ShadowUtils.QAKokrRyCUJYjSi(lastStrength, f) != 0) {
            lastStrength = f;
            n2 = 1;
            for (n = 0; n <= n2; ++n) {
                ShaderGroup shaderGroup = ShadowUtils.shaderGroup;
                if (shaderGroup == null) {
                    Intrinsics.throwNpe();
                }
                Shader shader = shaderGroup.listShaders.get(n);
                Intrinsics.checkExpressionValueIsNotNull(shader, "shaderGroup!!.listShaders[i]");
                ShaderUniform shaderUniform = shader.func_148043_c().func_147991_a("Radius");
                if (shaderUniform == null) {
                    Intrinsics.throwNpe();
                }
                shaderUniform.func_148090_a(f);
                if (" ".length() <= 4) continue;
                return;
            }
        }
    }

    public final void shadow(float f, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02) {
        Tessellator tessellator;
        Intrinsics.checkParameterIsNotNull(function0, "drawMethod");
        Intrinsics.checkParameterIsNotNull(function02, "cutMethod");
        if (!OpenGlHelper.func_148822_b()) {
            return;
        }
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        int n = scaledResolution.func_78326_a();
        int n2 = scaledResolution.func_78328_b();
        try {
            this.initShaderIfRequired(scaledResolution, f);
        } catch (Exception error) {
            ShadowUtils.<RuntimeException>rethrowShaderError(error);
        }
        if (initFramebuffer != null) {
            {}
        } else {
            return;
        }
        if (resultBuffer != null) {
            {}
        } else {
            return;
        }
        if (frameBuffer != null) {
            {}
        } else {
            return;
        }
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        Framebuffer framebuffer = initFramebuffer;
        if (framebuffer == null) {
            Intrinsics.throwNpe();
        }
        framebuffer.func_147614_f();
        Framebuffer framebuffer2 = resultBuffer;
        if (framebuffer2 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer2.func_147614_f();
        Framebuffer framebuffer3 = initFramebuffer;
        if (framebuffer3 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer3.func_147610_a(true);
        function0.invoke();
        Framebuffer framebuffer4 = frameBuffer;
        if (framebuffer4 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer4.func_147610_a(true);
        ShaderGroup shaderGroup = ShadowUtils.shaderGroup;
        if (shaderGroup == null) {
            Intrinsics.throwNpe();
        }
        shaderGroup.render(Minecraft.func_71410_x().field_71428_T.field_194147_b);
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        Framebuffer framebuffer5 = resultBuffer;
        if (framebuffer5 == null) {
            Intrinsics.throwNpe();
        }
        double d = framebuffer5.field_147621_c;
        Framebuffer framebuffer6 = resultBuffer;
        if (framebuffer6 == null) {
            Intrinsics.throwNpe();
        }
        double d2 = d / (double)framebuffer6.field_147622_a;
        Framebuffer framebuffer7 = resultBuffer;
        if (framebuffer7 == null) {
            Intrinsics.throwNpe();
        }
        double d3 = framebuffer7.field_147618_d;
        Framebuffer framebuffer8 = resultBuffer;
        if (framebuffer8 == null) {
            Intrinsics.throwNpe();
        }
        double d4 = d3 / (double)framebuffer8.field_147620_b;
        Tessellator tessellator2 = tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator2, "tessellator");
        BufferBuilder bufferBuilder = tessellator2.func_178180_c();
        GL11.glPushMatrix();
        GlStateManager.func_179140_f();
        GlStateManager.func_179118_c();
        GlStateManager.func_179098_w();
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a((boolean)false);
        GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        Stencil.write(false);
        function02.invoke();
        Stencil.erase(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Framebuffer framebuffer9 = resultBuffer;
        if (framebuffer9 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer9.func_147612_c();
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferBuilder.func_181662_b(0.0, (double)n2, 0.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b((double)n, (double)n2, 0.0).func_187315_a(d2, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b((double)n, 0.0, 0.0).func_187315_a(d2, d4).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, d4).func_181669_b(255, 255, 255, 255).func_181675_d();
        tessellator.func_78381_a();
        Framebuffer framebuffer10 = resultBuffer;
        if (framebuffer10 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer10.func_147606_d();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a((boolean)true);
        Stencil.dispose();
        GL11.glPopMatrix();
        GlStateManager.func_179117_G();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
    }

    static {
        ShadowUtils shadowUtils;
        INSTANCE = shadowUtils = new ShadowUtils();
        blurDirectory = new ResourceLocation("shaders/shadow.json");
    }

    private static int QAKokrRyCUJYjSi(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> void rethrowShaderError(Throwable error) throws E {
        throw (E)error;
    }
}

