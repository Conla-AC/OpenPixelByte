/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.player;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Zoot", description="Removes all bad potion effects/fire.", category=ModuleCategory.PLAYER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/player/Zoot;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "badEffectsValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "fireValue", "noAirValue", "hasBadEffect", "", "onUpdate", "", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class Zoot
extends Module {
    public final BoolValue badEffectsValue = new BoolValue("BadEffects", true);
    public final BoolValue fireValue = new BoolValue("Fire", true);
    public final BoolValue noAirValue = new BoolValue("NoAir", false);

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        int n;
        int n2;
        Intrinsics.checkParameterIsNotNull(updateEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (((Boolean)this.noAirValue.get()).booleanValue() && !iEntityPlayerSP2.getOnGround()) {
            return;
        }
        if (((Boolean)this.badEffectsValue.get()).booleanValue()) {
            IPotionEffect iPotionEffect;
            Object v1;
            Iterable iterable = iEntityPlayerSP2.getActivePotionEffects();
            n2 = 0;
            Iterator iterator2 = iterable.iterator();
            if (!iterator2.hasNext()) {
                v1 = null;
                {}
            } else {
                Object t = iterator2.next();
                if (!iterator2.hasNext()) {
                    v1 = t;
                    {}
                } else {
                    IPotionEffect iPotionEffect2 = (IPotionEffect)t;
                    boolean bl = false;
                    n = iPotionEffect2.getDuration();
                    do {
                        Object t2 = iterator2.next();
                        IPotionEffect iPotionEffect3 = (IPotionEffect)t2;
                        boolean bl2 = false;
                        int n3 = iPotionEffect3.getDuration();
                        if (n >= n3) continue;
                        t = t2;
                        n = n3;
                    } while (iterator2.hasNext());
                    v1 = t;
                }
            }
            if ((iPotionEffect = (IPotionEffect)v1) != null) {
                int n4 = iPotionEffect.getDuration() / 20;
                n2 = 0;
                int n5 = 0;
                n5 = 0;
                int n6 = n4;
                while (n5 < n6) {
                    n = n5++;
                    boolean bl = false;
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(iEntityPlayerSP2.getOnGround()));
                    if (4 != 0) continue;
                    return;
                }
            }
        }
        if (((Boolean)this.fireValue.get()).booleanValue() && !iEntityPlayerSP2.getCapabilities().isCreativeMode() && iEntityPlayerSP2.isBurning()) {
            int n7 = 9;
            boolean bl = false;
            n2 = 0;
            n2 = 0;
            int n8 = n7;
            while (n2 < n8) {
                int n9 = n2++;
                n = 0;
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(iEntityPlayerSP2.getOnGround()));
                if ("   ".length() >= -" ".length()) continue;
                return;
            }
        }
    }

    public final boolean hasBadEffect() {
        boolean bl;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return false;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.HUNGER)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SLOWDOWN)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.DIG_SLOWDOWN)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.HARM)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.CONFUSION)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.BLINDNESS)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.WEAKNESS)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.WITHER)) || iEntityPlayerSP2.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.POISON))) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }
}

