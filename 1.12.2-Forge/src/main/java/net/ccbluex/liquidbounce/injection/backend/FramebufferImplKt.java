/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.shader.Framebuffer
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IFramebuffer;
import net.ccbluex.liquidbounce.injection.backend.FramebufferImpl;
import net.minecraft.client.shader.Framebuffer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/client/shader/Framebuffer;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/shader/IFramebuffer;", "wrap", "LiquidBounce"})
public final class FramebufferImplKt {
    @NotNull
    public static final Framebuffer unwrap(@NotNull IFramebuffer iFramebuffer) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iFramebuffer, "$this$unwrap");
        return ((FramebufferImpl)iFramebuffer).getWrapped();
    }

    @NotNull
    public static final IFramebuffer wrap(@NotNull Framebuffer framebuffer) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(framebuffer, "$this$wrap");
        return new FramebufferImpl(framebuffer);
    }
}

