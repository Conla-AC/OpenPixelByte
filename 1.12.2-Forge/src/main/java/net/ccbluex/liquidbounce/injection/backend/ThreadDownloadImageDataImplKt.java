/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.ThreadDownloadImageData
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IThreadDownloadImageData;
import net.ccbluex.liquidbounce.injection.backend.ThreadDownloadImageDataImpl;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b\u001a\r\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0086\b\u00a8\u0006\u0004"}, d2={"unwrap", "Lnet/minecraft/client/renderer/ThreadDownloadImageData;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/IThreadDownloadImageData;", "wrap", "LiquidBounce"})
public final class ThreadDownloadImageDataImplKt {
    @NotNull
    public static final ThreadDownloadImageData unwrap(@NotNull IThreadDownloadImageData iThreadDownloadImageData) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(iThreadDownloadImageData, "$this$unwrap");
        return (ThreadDownloadImageData)((ThreadDownloadImageDataImpl)iThreadDownloadImageData).getWrapped();
    }

    @NotNull
    public static final IThreadDownloadImageData wrap(@NotNull ThreadDownloadImageData threadDownloadImageData) {
        int n = 0;
        Intrinsics.checkParameterIsNotNull(threadDownloadImageData, "$this$wrap");
        return new ThreadDownloadImageDataImpl<ThreadDownloadImageData>(threadDownloadImageData);
    }
}

