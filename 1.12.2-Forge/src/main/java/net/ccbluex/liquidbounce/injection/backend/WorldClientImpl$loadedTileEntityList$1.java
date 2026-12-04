/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tileentity.TileEntity
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.injection.backend.TileEntityImpl;
import net.ccbluex.liquidbounce.injection.backend.TileEntityImplKt;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/minecraft/tileentity/TileEntity;", "p1", "Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;", "invoke"})
public final class WorldClientImpl$loadedTileEntityList$1
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final WorldClientImpl$loadedTileEntityList$1 INSTANCE = new WorldClientImpl$loadedTileEntityList$1();

    @NotNull
    public final TileEntity invoke(@NotNull ITileEntity p1) {
        Intrinsics.checkParameterIsNotNull(p1, "p1");
        ITileEntity $this$unwrap$iv = p1;
        boolean $i$f$unwrap = false;
        return ((TileEntityImpl)$this$unwrap$iv).getWrapped();
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(TileEntityImplKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "unwrap";
    }

    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;)Lnet/minecraft/tileentity/TileEntity;";
    }

    public WorldClientImpl$loadedTileEntityList$1() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity)p0); }
}
