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
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraft.client.shader.Shader
 *  net.minecraft.client.shader.ShaderUniform
 *  net.minecraft.util.ResourceLocation
 *  org.jetbrains.annotations.NotNull
 */
package me.utils.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import me.ShaderGroup;
import net.ccbluex.liquidbounce.recovered.custom.Stencil;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JF\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eH\u0007J0\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0007J8\u0010$\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0007JJ\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\n2\b\b\u0002\u0010,\u001a\u00020\u001cH\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\u001e\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2={"Lme/utils/render/BlurUtils;", "", "()V", "framebuffer", "Lnet/minecraft/client/shader/Framebuffer;", "kotlin.jvm.PlatformType", "frbuffer", "lastFactor", "", "lastH", "", "lastHeight", "lastStrength", "lastW", "lastWeight", "lastWidth", "lastX", "lastY", "shaderGroup", "Lme/ShaderGroup;", "blur", "", "posX", "posY", "posXEnd", "posYEnd", "blurStrength", "displayClipMask", "", "triggerMethod", "Lkotlin/Function0;", "blurArea", "x", "y", "x2", "y2", "blurAreaRounded", "rad", "setValues", "strength", "w", "h", "width", "height", "force", "setupFramebuffers", "sizeHasChanged", "scaleFactor", "LiquidBounce"})
public final class BlurUtils {
    public static final ShaderGroup shaderGroup;
    public static final Framebuffer framebuffer;
    public static final Framebuffer frbuffer;
    public static int lastFactor;
    public static int lastWidth;
    public static int lastHeight;
    public static int lastWeight;
    public static float lastX;
    public static float lastY;
    public static float lastW;
    public static float lastH;
    public static float lastStrength;
    public static final BlurUtils INSTANCE;

    public final void setupFramebuffers() {
        try {
            shaderGroup.createBindFramebuffers(Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
            {}
        }
        catch (Exception exception) {
            ClientUtils.getLogger().error("Exception caught while setting up shader group", (Throwable)exception);
        }
    }

    public final void setValues(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean bl) {
        if (!bl && BlurUtils.hnDsXZfRxGhTHMx(f, lastStrength) == 0 && BlurUtils.hnDsXZfRxGhTHMx(lastX, f2) == 0 && BlurUtils.hnDsXZfRxGhTHMx(lastY, f3) == 0 && BlurUtils.hnDsXZfRxGhTHMx(lastW, f4) == 0 && BlurUtils.hnDsXZfRxGhTHMx(lastH, f5) == 0) {
            return;
        }
        lastStrength = f;
        lastX = f2;
        lastY = f3;
        lastW = f4;
        lastH = f5;
        int n = 1;
        for (int i = 0; i <= n; ++i) {
            Shader shader = BlurUtils.shaderGroup.listShaders.get(i);
            Intrinsics.checkExpressionValueIsNotNull(shader, "shaderGroup.listShaders[i]");
            ShaderUniform shaderUniform = shader.func_148043_c().func_147991_a("Radius");
            if (shaderUniform != null) {
                shaderUniform.func_148090_a(f);
                {}
            }
            Shader shader2 = BlurUtils.shaderGroup.listShaders.get(i);
            Intrinsics.checkExpressionValueIsNotNull(shader2, "shaderGroup.listShaders[i]");
            ShaderUniform shaderUniform2 = shader2.func_148043_c().func_147991_a("BlurXY");
            if (shaderUniform2 != null) {
                shaderUniform2.func_148087_a(f2, f7 - f3 - f5);
                {}
            }
            Shader shader3 = BlurUtils.shaderGroup.listShaders.get(i);
            Intrinsics.checkExpressionValueIsNotNull(shader3, "shaderGroup.listShaders[i]");
            ShaderUniform shaderUniform3 = shader3.func_148043_c().func_147991_a("BlurCoord");
            if (shaderUniform3 == null) continue;
            shaderUniform3.func_148087_a(f4, f5);
            if (0 <= "  ".length()) continue;
            return;
        }
    }

    public static void setValues$default(BlurUtils blurUtils, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean bl, int n, Object object) {
        if ((n & 0x80) != 0) {
            bl = false;
        }
        blurUtils.setValues(f, f2, f3, f4, f5, f6, f7, bl);
    }

    @JvmStatic
    public static final void blur(float f, float f2, float f3, float f4, float f5, boolean bl, @NotNull Function0<Unit> function0) {
        Tessellator tessellator;
        int n;
        int n2;
        ScaledResolution scaledResolution;
        int n3;
        float f6;
        Intrinsics.checkParameterIsNotNull(function0, "triggerMethod");
        if (!OpenGlHelper.func_148822_b()) {
            return;
        }
        float f7 = f;
        float f8 = f2;
        float f9 = f3;
        float f10 = f4;
        if (BlurUtils.oHwSWEjvxEYYqHG(f7, f9) > 0) {
            f6 = f7;
            f7 = f9;
            f9 = f6;
        }
        if (BlurUtils.oHwSWEjvxEYYqHG(f8, f10) > 0) {
            f6 = f8;
            f10 = f8 = f10;
        }
        if (INSTANCE.sizeHasChanged(n3 = (scaledResolution = new ScaledResolution(Minecraft.func_71410_x())).func_78325_e(), n2 = scaledResolution.func_78326_a(), n = scaledResolution.func_78328_b())) {
            INSTANCE.setupFramebuffers();
            INSTANCE.setValues(f5, f7, f8, f9 - f7, f10 - f8, n2, n, true);
        }
        lastFactor = n3;
        lastWidth = n2;
        lastHeight = n;
        BlurUtils.setValues$default(INSTANCE, f5, f7, f8, f9 - f7, f10 - f8, n2, n, false, 128, null);
        framebuffer.func_147610_a(true);
        shaderGroup.render(Minecraft.func_71410_x().field_71428_T.field_194147_b);
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        Stencil.write(bl);
        function0.invoke();
        Stencil.erase(true);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179094_E();
        GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a((boolean)false);
        GlStateManager.func_179098_w();
        GlStateManager.func_179140_f();
        GlStateManager.func_179118_c();
        frbuffer.func_147612_c();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        double d = (double)BlurUtils.frbuffer.field_147621_c / (double)BlurUtils.frbuffer.field_147622_a;
        double d2 = (double)BlurUtils.frbuffer.field_147618_d / (double)BlurUtils.frbuffer.field_147620_b;
        Tessellator tessellator2 = tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator2, "tessellator");
        BufferBuilder bufferBuilder = tessellator2.func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferBuilder.func_181662_b(0.0, (double)n, 0.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b((double)n2, (double)n, 0.0).func_187315_a(d, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b((double)n2, 0.0, 0.0).func_187315_a(d, d2).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, d2).func_181669_b(255, 255, 255, 255).func_181675_d();
        tessellator.func_78381_a();
        frbuffer.func_147606_d();
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a((boolean)true);
        GlStateManager.func_179135_a((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        Stencil.dispose();
        GlStateManager.func_179141_d();
    }

    @JvmStatic
    public static final void blurArea(float f, float f2, float f3, float f4, float f5) {
        BlurUtils.blur(f, f2, f3, f4, f5, false, new me.utils.render.BlurUtils$blurArea$Recovered2(f, f2, f3, f4));
    }

    @JvmStatic
    public static final void blurAreaRounded(float f, float f2, float f3, float f4, float f5, float f6) {
        BlurUtils.blur(f, f2, f3, f4, f6, false, new me.utils.render.BlurUtils$blurAreaRounded$Recovered1(f, f2, f3, f4, f5));
    }

    public final boolean sizeHasChanged(int n, int n2, int n3) {
        boolean bl;
        if (lastFactor != n || lastWidth != n2 || lastHeight != n3) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    static {
        BlurUtils blurUtils;
        INSTANCE = blurUtils = new BlurUtils();
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "Minecraft.getMinecraft()");
        TextureManager textureManager = minecraft.func_110434_K();
        Minecraft minecraft2 = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft2, "Minecraft.getMinecraft()");
        shaderGroup = createShaderGroup(textureManager, minecraft2.func_110442_L(), Minecraft.func_71410_x().func_147110_a(), new ResourceLocation("shaders/post/blurarea.json"));
        framebuffer = BlurUtils.shaderGroup.mainFramebuffer;
        frbuffer = shaderGroup.getFramebufferRaw("result");
        lastStrength = 5.0f;
    }

    private static int hnDsXZfRxGhTHMx(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int oHwSWEjvxEYYqHG(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }
    private static ShaderGroup createShaderGroup(TextureManager textures, net.minecraft.client.resources.IResourceManager resources, net.minecraft.client.shader.Framebuffer framebuffer, ResourceLocation location) {
        try {
            return new ShaderGroup(textures, resources, framebuffer, location);
        } catch (Exception error) {
            return BlurUtils.<RuntimeException, ShaderGroup>rethrowShaderError(error);
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable, T> T rethrowShaderError(Throwable error) throws E {
        throw (E)error;
    }
}

