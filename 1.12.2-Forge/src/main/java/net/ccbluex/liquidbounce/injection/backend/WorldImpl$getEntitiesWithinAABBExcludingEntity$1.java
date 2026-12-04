/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.injection.backend;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityImplKt;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\b\u0006"}, d2={"<anonymous>", "Lnet/minecraft/entity/Entity;", "T", "Lnet/minecraft/world/World;", "p1", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "invoke"})
public final class WorldImpl$getEntitiesWithinAABBExcludingEntity$1
extends FunctionReference
implements kotlin.jvm.functions.Function1 {

    public static final WorldImpl$getEntitiesWithinAABBExcludingEntity$1 INSTANCE = new WorldImpl$getEntitiesWithinAABBExcludingEntity$1();

    @NotNull
    public final Entity invoke(@NotNull IEntity p1) {
        Intrinsics.checkParameterIsNotNull(p1, "p1");
        IEntity $this$unwrap$iv = p1;
        boolean $i$f$unwrap = false;
        return ((EntityImpl)$this$unwrap$iv).getWrapped();
    }

    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(EntityImplKt.class, "LiquidBounce");
    }

    public final String getName() {
        return "unwrap";
    }

    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;)Lnet/minecraft/entity/Entity;";
    }

    public WorldImpl$getEntitiesWithinAABBExcludingEntity$1() { super(1); }
    public Object invoke(Object p0) { return this.invoke((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity)p0); }
}
