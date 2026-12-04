/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="AutoClicker", description="Constantly clicks when holding down a mouse button.", category=ModuleCategory.COMBAT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/AutoClicker;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "jitterValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "leftDelay", "", "leftLastSwing", "leftValue", "maxCPSValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "minCPSValue", "rightDelay", "rightLastSwing", "rightValue", "onRender", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class AutoClicker
extends Module {
    public final IntegerValue maxCPSValue = new IntegerValue("MaxCPS", 8, 1, 20){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)minCPSValue.get()).intValue();
            if (n3 > n2) {
                this.set(n3);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final IntegerValue minCPSValue = new IntegerValue("MinCPS", 5, 1, 20){

        
        public void onChanged(int n, int n2) {
            int n3 = ((Number)maxCPSValue.get()).intValue();
            if (n3 < n2) {
                this.set(n3);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged(((Number)object).intValue(), ((Number)object2).intValue());
        }
    
        @Override public void onChanged(Integer oldValue, Integer newValue) { recoveryErasedHook_onChanged(oldValue, newValue); }
};
    public final BoolValue rightValue = new BoolValue("Right", true);
    public final BoolValue leftValue = new BoolValue("Left", true);
    public final BoolValue jitterValue = new BoolValue("Jitter", false);
    public long rightDelay = TimeUtils.randomClickDelay(((Number)this.minCPSValue.get()).intValue(), ((Number)this.maxCPSValue.get()).intValue());
    public long rightLastSwing;
    public long leftDelay = TimeUtils.randomClickDelay(((Number)this.minCPSValue.get()).intValue(), ((Number)this.maxCPSValue.get()).intValue());
    public long leftLastSwing;

    @EventTarget
    public final void onRender(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        if (MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown() && ((Boolean)this.leftValue.get()).booleanValue() && AutoClicker.DegkoyeCZlkKVk(System.currentTimeMillis() - this.leftLastSwing, this.leftDelay) >= 0 && AutoClicker.HrNzrdiYoOc(MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP(), 0.0f) == 0) {
            MinecraftInstance.mc.getGameSettings().getKeyBindAttack().onTick(MinecraftInstance.mc.getGameSettings().getKeyBindAttack().getKeyCode());
            this.leftLastSwing = System.currentTimeMillis();
            this.leftDelay = TimeUtils.randomClickDelay(((Number)this.minCPSValue.get()).intValue(), ((Number)this.maxCPSValue.get()).intValue());
        }
        if (MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().isKeyDown()) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (!iEntityPlayerSP.isUsingItem() && ((Boolean)this.rightValue.get()).booleanValue() && AutoClicker.DegkoyeCZlkKVk(System.currentTimeMillis() - this.rightLastSwing, this.rightDelay) >= 0) {
                MinecraftInstance.mc.getGameSettings().getKeyBindAttack().onTick(MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().getKeyCode());
                this.rightLastSwing = System.currentTimeMillis();
                this.rightDelay = TimeUtils.randomClickDelay(((Number)this.minCPSValue.get()).intValue(), ((Number)this.maxCPSValue.get()).intValue());
            }
        }
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (((Boolean)this.jitterValue.get()).booleanValue() && (((Boolean)this.leftValue.get()).booleanValue() && MinecraftInstance.mc.getGameSettings().getKeyBindAttack().isKeyDown() && AutoClicker.YxxYMDaUaoplrQpU(MinecraftInstance.mc.getPlayerController().getCurBlockDamageMP(), 0.0f) == 0 || ((Boolean)this.rightValue.get()).booleanValue() && MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().isKeyDown() && !iEntityPlayerSP2.isUsingItem())) {
            if (Random.Default.nextBoolean()) {
                float f;
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                float f2 = iEntityPlayerSP3.getRotationYaw();
                if (Random.Default.nextBoolean()) {
                    f = -RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                    {}
                } else {
                    f = RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                }
                iEntityPlayerSP3.setRotationYaw(f2 + f);
            }
            if (Random.Default.nextBoolean()) {
                float f;
                IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
                float f3 = iEntityPlayerSP4.getRotationPitch();
                if (Random.Default.nextBoolean()) {
                    f = -RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                    {}
                } else {
                    f = RandomUtils.INSTANCE.nextFloat(0.0f, 1.0f);
                }
                iEntityPlayerSP4.setRotationPitch(f3 + f);
                if (AutoClicker.MzFFulzJrNwiPhDIyz(iEntityPlayerSP2.getRotationPitch(), 90) > 0) {
                    iEntityPlayerSP2.setRotationPitch(90.0f);
                    {}
                } else if (AutoClicker.YxxYMDaUaoplrQpU(iEntityPlayerSP2.getRotationPitch(), -90) < 0) {
                    iEntityPlayerSP2.setRotationPitch(-90.0f);
                }
            }
        }
    }

    private static int DegkoyeCZlkKVk(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int HrNzrdiYoOc(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int MzFFulzJrNwiPhDIyz(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int YxxYMDaUaoplrQpU(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

