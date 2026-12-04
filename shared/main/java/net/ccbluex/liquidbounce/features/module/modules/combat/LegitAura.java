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
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="LegitAura", category=ModuleCategory.COMBAT, description="LegitAura")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/LegitAura;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "centerValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "delay", "", "fovValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "lastSwing", "maxCPS", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "minCPS", "predict", "rangeValue", "turnSpeedValue", "onRender", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "onStrafe", "Lnet/ccbluex/liquidbounce/event/StrafeEvent;", "LiquidBounce"})
public final class LegitAura
extends Module {
    public final IntegerValue maxCPS = new IntegerValue("MaxCPS", 8, 1, 20){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)minCPS.get()).intValue();
            if (n3 > n2) {
                this.set(n3);
            }
            delay = TimeUtils.randomClickDelay(((Number)minCPS.get()).intValue(), ((Number)this.get()).intValue());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final IntegerValue minCPS = new IntegerValue("MinCPS", 5, 1, 20){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)maxCPS.get()).intValue();
            if (n3 < n2) {
                this.set(n3);
            }
            delay = TimeUtils.randomClickDelay(((Number)this.get()).intValue(), ((Number)maxCPS.get()).intValue());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final FloatValue rangeValue = new FloatValue("Range", 4.4f, 1.0f, 8.0f);
    public final FloatValue turnSpeedValue = new FloatValue("TurnSpeed", 2.0f, 1.0f, 360.0f);
    public final FloatValue fovValue = new FloatValue("FOV", 180.0f, 1.0f, 360.0f);
    public final BoolValue centerValue = new BoolValue("Center", false);
    public final BoolValue predict = new BoolValue("predict", false);
    public long delay = TimeUtils.randomClickDelay(((Number)this.minCPS.get()).intValue(), ((Number)this.maxCPS.get()).intValue());
    public long lastSwing;

    @EventTarget
    public final void onRender(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        IMovingObjectPosition iMovingObjectPosition = MinecraftInstance.mc.getObjectMouseOver();
        if (iMovingObjectPosition != null && LegitAura.VgyTGvYaCOFnJwxZ(System.currentTimeMillis() - this.lastSwing, this.delay) >= 0 && EntityUtils.isSelected(iMovingObjectPosition.getEntityHit(), true)) {
            MinecraftInstance.mc.getGameSettings().getKeyBindAttack().onTick(MinecraftInstance.mc.getGameSettings().getKeyBindAttack().getKeyCode());
            this.lastSwing = System.currentTimeMillis();
            this.delay = TimeUtils.randomClickDelay(((Number)this.minCPS.get()).intValue(), ((Number)this.maxCPS.get()).intValue());
        }
    }

    @EventTarget
    public final void onStrafe(@NotNull StrafeEvent strafeEvent) {
        Rotation rotation;
        Object collection;
        Intrinsics.checkParameterIsNotNull(strafeEvent, "event");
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
            if (EntityUtils.isSelected(iEntity, true) && iEntityPlayerSP2.canEntityBeSeen(iEntity) && LegitAura.WDAyesPYhaywCrdFXhK(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP2, iEntity), f) <= 0 && LegitAura.WDAyesPYhaywCrdFXhK(RotationUtils.getRotationDifference(iEntity), ((Number)this.fovValue.get()).doubleValue()) <= 0) {
                bl3 = true;
                {}
            } else {
                bl3 = false;
            }
            if (!bl3) continue;
            collection2.add(t);
            if ("  ".length() > 0) continue;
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
        Rotation rotation2 = new Rotation(iEntityPlayerSP2.getRotationYaw(), iEntityPlayerSP2.getRotationPitch());
        if (((Boolean)this.centerValue.get()).booleanValue()) {
            rotation = RotationUtils.toRotation(RotationUtils.getCenter(iEntity3.getEntityBoundingBox()), (Boolean)this.predict.get());
            {}
        } else {
            rotation = RotationUtils.lockView(iEntity3.getEntityBoundingBox(), false, false, (Boolean)this.predict.get(), false, f).getRotation();
        }
        Rotation rotation3 = RotationUtils.limitAngleChange(rotation2, rotation, (float)(((Number)this.turnSpeedValue.get()).doubleValue() + Math.random()));
        Intrinsics.checkExpressionValueIsNotNull(rotation3, "RotationUtils.limitAngle\u2026Math.random()).toFloat())");
        object = rotation3;
        ((Rotation)object).toPlayer(iEntityPlayerSP2);
    }

    public static final long access$getDelay$p(LegitAura legitAura) {
        return legitAura.delay;
    }

    private static int VgyTGvYaCOFnJwxZ(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int WDAyesPYhaywCrdFXhK(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

