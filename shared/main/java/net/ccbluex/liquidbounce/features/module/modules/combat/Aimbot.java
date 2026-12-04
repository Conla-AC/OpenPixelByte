/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Aimbot", description="Automatically faces selected entities around you.", category=ModuleCategory.COMBAT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/Aimbot;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "centerValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "clickTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "fovValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "jitterValue", "lockValue", "onClickValue", "rangeValue", "turnSpeedValue", "onStrafe", "", "event", "Lnet/ccbluex/liquidbounce/event/StrafeEvent;", "LiquidBounce"})
public final class Aimbot
extends Module {
    public final FloatValue rangeValue = new FloatValue("Range", 4.4f, 1.0f, 8.0f);
    public final FloatValue turnSpeedValue = new FloatValue("TurnSpeed", 2.0f, 1.0f, 180.0f);
    public final FloatValue fovValue = new FloatValue("FOV", 180.0f, 1.0f, 180.0f);
    public final BoolValue centerValue = new BoolValue("Center", false);
    public final BoolValue lockValue = new BoolValue("Lock", true);
    public final BoolValue onClickValue = new BoolValue("OnClick", false);
    public final BoolValue jitterValue = new BoolValue("Jitter", false);
    public final MSTimer clickTimer = new MSTimer();

    @EventTarget
    public final void onStrafe(@NotNull StrafeEvent strafeEvent) {
        Rotation rotation;
        Object collection;
        Intrinsics.checkParameterIsNotNull(strafeEvent, "event");
        if (MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown()) {
            this.clickTimer.reset();
        }
        if (((Boolean)this.onClickValue.get()).booleanValue() && this.clickTimer.hasTimePassed(500L)) {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        float f = ((Number)this.rangeValue.get()).floatValue();
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        Object object = iWorldClient.getLoadedEntityList();
        boolean bl = false;
        Iterable sourceEntities = (Iterable)object;
        Collection collection2 = new ArrayList();
        boolean bl2 = false;
        Iterator iterator3 = sourceEntities.iterator();
        while (iterator3.hasNext()) {
            boolean bl3;
            Object t = iterator3.next();
            IEntity iEntity = (IEntity)t;
            boolean bl4 = false;
            if (EntityUtils.isSelected(iEntity, true) && iEntityPlayerSP2.canEntityBeSeen(iEntity) && Aimbot.MpfADZAfyDIREJVteYC(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP2, iEntity), f) <= 0 && Aimbot.MpfADZAfyDIREJVteYC(RotationUtils.getRotationDifference(iEntity), ((Number)this.fovValue.get()).doubleValue()) <= 0) {
                bl3 = true;
                {}
            } else {
                bl3 = false;
            }
            if (!bl3) continue;
            collection2.add(t);
            if (5 != 0) continue;
            return;
        }
        object = (List)collection2;
        bl = false;
        Iterator iterator2 = ((java.util.List)object).iterator();
        if (!iterator2.hasNext()) {
            collection = null;
            {}
        } else {
            Object selectedEntity = iterator2.next();
            if (!iterator2.hasNext()) {
                collection = selectedEntity;
                {}
            } else {
                IEntity iEntity = (IEntity)selectedEntity;
                boolean bl5 = false;
                double d = RotationUtils.getRotationDifference(iEntity);
                do {
                    Object e = iterator2.next();
                    IEntity iEntity2 = (IEntity)e;
                    boolean bl6 = false;
                    double d2 = RotationUtils.getRotationDifference(iEntity2);
                    if (Double.compare(d, d2) <= 0) continue;
                    selectedEntity = e;
                    d = d2;
                } while (iterator2.hasNext());
                collection = selectedEntity;
            }
        }
        IEntity iEntity = (IEntity)((Object)collection);
        if (iEntity != null) {
            {}
        } else {
            return;
        }
        IEntity iEntity3 = iEntity;
        if (!((Boolean)this.lockValue.get()).booleanValue() && RotationUtils.isFaced(iEntity3, f)) {
            return;
        }
        Rotation rotation2 = new Rotation(iEntityPlayerSP2.getRotationYaw(), iEntityPlayerSP2.getRotationPitch());
        if (((Boolean)this.centerValue.get()).booleanValue()) {
            rotation = RotationUtils.toRotation(RotationUtils.getCenter(iEntity3.getEntityBoundingBox()), true);
            {}
        } else {
            rotation = RotationUtils.searchCenter(iEntity3.getEntityBoundingBox(), false, false, true, false, f).getRotation();
        }
        Rotation rotation3 = RotationUtils.limitAngleChange(rotation2, rotation, (float)(((Number)this.turnSpeedValue.get()).doubleValue() + Math.random()));
        Intrinsics.checkExpressionValueIsNotNull(rotation3, "RotationUtils.limitAngle\u2026om()).toFloat()\n        )");
        object = rotation3;
        ((Rotation)object).toPlayer(iEntityPlayerSP2);
        if (((Boolean)this.jitterValue.get()).booleanValue()) {
            bl = Random.Default.nextBoolean();
            boolean bl7 = Random.Default.nextBoolean();
            boolean bl8 = Random.Default.nextBoolean();
            bl2 = Random.Default.nextBoolean();
            if (bl) {
                float f2;
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                float f3 = iEntityPlayerSP3.getRotationYaw();
                if (bl8) {
                    f2 = -RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                    {}
                } else {
                    f2 = RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                }
                iEntityPlayerSP3.setRotationYaw(f3 + f2);
            }
            if (bl7) {
                float f4;
                IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
                float f5 = iEntityPlayerSP4.getRotationPitch();
                if (bl2) {
                    f4 = -RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                    {}
                } else {
                    f4 = RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                }
                iEntityPlayerSP4.setRotationPitch(f5 + f4);
                if (Aimbot.uAIBPcQbdwHE(iEntityPlayerSP2.getRotationPitch(), 90) > 0) {
                    iEntityPlayerSP2.setRotationPitch(90.0f);
                    {}
                } else if (Aimbot.PaufgpnPQukC(iEntityPlayerSP2.getRotationPitch(), -90) < 0) {
                    iEntityPlayerSP2.setRotationPitch(-90.0f);
                }
            }
        }
    }

    private static int uAIBPcQbdwHE(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int PaufgpnPQukC(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int MpfADZAfyDIREJVteYC(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

