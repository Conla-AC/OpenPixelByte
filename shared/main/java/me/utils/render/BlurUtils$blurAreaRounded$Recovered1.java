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
public final class BlurUtils$blurAreaRounded$Recovered1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
public final float $x;
public final float $y;
public final float $x2;
public final float $y2;
public final float $rad;
public BlurUtils$blurAreaRounded$Recovered1(float arg0, float arg1, float arg2, float arg3, float arg4) { super(0); this.$x = arg0; this.$y = arg1; this.$x2 = arg2; this.$y2 = arg3; this.$rad = arg4; }
public Object invoke() {
                this.recoveryUnitInvokePrimitive();
                return Unit.INSTANCE;
            }
public final void recoveryUnitInvokePrimitive() {
                GlStateManager.func_179147_l();
                GlStateManager.func_179090_x();
                GlStateManager.func_179120_a(770, 771, 1, 0);
                RenderUtils.fastRoundedRect(this.$x, this.$y, this.$x2, this.$y2, this.$rad);
                GlStateManager.func_179098_w();
                GlStateManager.func_179084_k();
            }
}
