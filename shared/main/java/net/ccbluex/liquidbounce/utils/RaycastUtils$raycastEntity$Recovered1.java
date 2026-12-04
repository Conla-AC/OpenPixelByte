/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2={"<anonymous>", "", "it", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "invoke"})
public final class RaycastUtils$raycastEntity$Recovered1
extends Lambda
implements kotlin.jvm.functions.Function1 {

    public static final RaycastUtils$raycastEntity$Recovered1 INSTANCE = new RaycastUtils$raycastEntity$Recovered1();

    public final boolean invoke(@Nullable IEntity it) {
        boolean bl;
        if (!(it == null || MinecraftInstance.classProvider.isEntityPlayer(it) && it.asEntityPlayer().isSpectator() || !it.canBeCollidedWith())) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public RaycastUtils$raycastEntity$Recovered1() { super(1); }
    public Object invoke(Object p0) { return java.lang.Boolean.valueOf(this.invoke((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity)p0)); }
}
