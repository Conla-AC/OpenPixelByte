/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.vertex.VertexFormat
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import net.ccbluex.liquidbounce.injection.backend.VertexFormatImpl;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/vertex/IVertexFormat;", "wrap", "LiquidBounce"})
public final class VertexFormatImplKt {
    @NotNull
    public static final VertexFormat unwrap(@NotNull IVertexFormat iVertexFormat) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iVertexFormat, "$this$unwrap");
        return ((VertexFormatImpl)iVertexFormat).getWrapped();
    }

    @NotNull
    public static final IVertexFormat wrap(@NotNull VertexFormat vertexFormat) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(vertexFormat, "$this$wrap");
        return new VertexFormatImpl(vertexFormat);
    }
}

