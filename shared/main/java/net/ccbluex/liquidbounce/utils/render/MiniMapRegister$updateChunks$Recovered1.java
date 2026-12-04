/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.utils.render;

import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.render.MiniMapRegister;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister$MiniMapTexture;", "it", "Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister$ChunkLocation;", "apply"})
public final class MiniMapRegister$updateChunks$Recovered1
implements java.util.function.Function {

    public static final MiniMapRegister$updateChunks$Recovered1 INSTANCE = new MiniMapRegister$updateChunks$Recovered1();

    @NotNull
    public final MiniMapRegister.MiniMapTexture apply(@NotNull MiniMapRegister.ChunkLocation it) {
        Intrinsics.checkParameterIsNotNull(it, "it");
        return new MiniMapRegister.MiniMapTexture();
    }

    public MiniMapRegister$updateChunks$Recovered1() { super(); }
    public java.lang.Object apply(Object p0) { return this.apply((net.ccbluex.liquidbounce.utils.render.MiniMapRegister.ChunkLocation)p0); }
}
