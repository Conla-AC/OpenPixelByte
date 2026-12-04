/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.injection.backend.ResourceLocationImpl;
import net.ccbluex.liquidbounce.injection.backend.ResourceLocationImplKt;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "p1", "Lnet/minecraft/util/ResourceLocation;", "invoke"})
public final class ExtractedFunctionsImpl$getBlockRegistryKeys$2
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final ExtractedFunctionsImpl$getBlockRegistryKeys$2 INSTANCE = new ExtractedFunctionsImpl$getBlockRegistryKeys$2();

    @NotNull
    public final IResourceLocation invoke(@NotNull ResourceLocation p1) {
        Intrinsics.checkParameterIsNotNull(p1, "p1");
        ResourceLocation $this$wrap$iv = p1;
        boolean $i$f$wrap = false;
        return new ResourceLocationImpl($this$wrap$iv);
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ResourceLocationImplKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "wrap";
    }

    public final String getSignature() {
        return "wrap(Lnet/minecraft/util/ResourceLocation;)Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;";
    }

    public ExtractedFunctionsImpl$getBlockRegistryKeys$2() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.minecraft.util.ResourceLocation)p0); }
}
