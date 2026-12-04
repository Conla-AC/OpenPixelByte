/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.FloatValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Killfix", description="Killfix", category=ModuleCategory.COMBAT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/Killfix;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "AirRange", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "getAirRange", "()Lnet/ccbluex/liquidbounce/value/FloatValue;", "GroundRange", "getGroundRange", "onUpdate", "", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Killfix
extends Module {
    @NotNull
    public final FloatValue AirRange = new FloatValue("AirRange", 3.3f, 0.0f, 5.0f);
    @NotNull
    public final FloatValue GroundRange = new FloatValue("GroundRange", 3.6f, 0.0f, 5.0f);

    @NotNull
    public final FloatValue getAirRange() {
        return this.AirRange;
    }

    @NotNull
    public final FloatValue getGroundRange() {
        return this.GroundRange;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "event");
        Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        KillAura killAura = (KillAura)module;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (iEntityPlayerSP.getOnGround() && Killfix.uTVjlgHKUBxxXLfo(((Number)killAura.getRangeValue().get()).floatValue(), ((Number)this.GroundRange.get()).floatValue()) != 0) {
            killAura.getRangeValue().set(this.GroundRange.get());
        }
        IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
        }
        if (!iEntityPlayerSP2.getOnGround() && Killfix.uTVjlgHKUBxxXLfo(((Number)killAura.getRangeValue().get()).floatValue(), ((Number)this.AirRange.get()).floatValue()) != 0) {
            killAura.getRangeValue().set(this.AirRange.get());
        }
    }

    private static int uTVjlgHKUBxxXLfo(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

