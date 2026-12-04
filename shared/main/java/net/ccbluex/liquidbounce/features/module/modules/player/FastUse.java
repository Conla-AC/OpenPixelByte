/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.player;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="FastUse", description="Allows you to use items faster.", category=ModuleCategory.PLAYER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/player/FastUse;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "customSpeedValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "customTimer", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "delayValue", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "msTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "noMoveValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "tag", "", "getTag", "()Ljava/lang/String;", "usedTimer", "", "onDisable", "", "onMove", "event", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class FastUse
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Instant", "NCP", "AAC", "Custom"}, "NCP");
    public final BoolValue noMoveValue = new BoolValue("NoMove", false);
    public final IntegerValue delayValue = new IntegerValue("CustomDelay", 0, 0, 300);
    public final IntegerValue customSpeedValue = new IntegerValue("CustomSpeed", 2, 1, 35);
    public final FloatValue customTimer = new FloatValue("CustomTimer", 1.1f, 0.5f, 2.0f);
    public final MSTimer msTimer = new MSTimer();
    public boolean usedTimer;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        int n;
        IEntityPlayerSP iEntityPlayerSP;
        block18: {
            block17: {
                IItem iItem;
                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) return;
                {}
                iEntityPlayerSP = iEntityPlayerSP2;
                if (this.usedTimer) {
                    MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
                    this.usedTimer = false;
                }
                if (!iEntityPlayerSP.isUsingItem()) {
                    this.msTimer.reset();
                    return;
                }
                IItemStack iItemStack = iEntityPlayerSP.getItemInUse();
                if (iItemStack == null) {
                    Intrinsics.throwNpe();
                }
                if (!MinecraftInstance.classProvider.isItemFood(iItem = iItemStack.getItem()) && !MinecraftInstance.classProvider.isItemBucketMilk(iItem) && !MinecraftInstance.classProvider.isItemPotion(iItem)) return;
                String string = (String)this.modeValue.get();
                n = 0;
                String string2 = string;
                if (string2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string3 = string2.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                string = string3;
                switch (string) {
                    case "aac": {
                        
                        {}
                        break block17;
                    }
                    case "custom": {
                        
                        {}
                        break block18;
                    }
                    case "ncp": {
                        
                        {break;}
                        
                    }
                    case "instant": {
                        
                        n = 35;
                        boolean bl = false;
                        int n2 = 0;
                        n2 = 0;
                        int n3 = n;
                        while (n2 < n3) {
                            int n4 = n2++;
                            boolean bl2 = false;
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(iEntityPlayerSP.getOnGround()));
                            if (-"   ".length() < 0) continue;
                            return;
                        }
                        MinecraftInstance.mc.getPlayerController().onStoppedUsingItem(iEntityPlayerSP);
                        {return;}
                        
                    }
                
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 96323 || string.hashCode() == -1349088399 || string.hashCode() == 108891 || string.hashCode() == 1957570017) {
                return;
            }
}
                if (iEntityPlayerSP.getItemInUseDuration() <= 14) return;
                n = 20;
                boolean bl = false;
                int n5 = 0;
                n5 = 0;
                int n6 = n;
                while (n5 < n6) {
                    int n7 = n5++;
                    boolean bl3 = false;
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(iEntityPlayerSP.getOnGround()));
                    if (" ".length() > 0) continue;
                    return;
                }
                MinecraftInstance.mc.getPlayerController().onStoppedUsingItem(iEntityPlayerSP);
                if ((0x12 & (0x12 ^ -" ".length())) == 0) return;
                return;
            }
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.22f);
            this.usedTimer = true;
            if (4 > 0) return;
            return;
        }
        MinecraftInstance.mc.getTimer().setTimerSpeed(((Number)this.customTimer.get()).floatValue());
        this.usedTimer = true;
        if (!this.msTimer.hasTimePassed(((Number)this.delayValue.get()).intValue())) {
            return;
        }
        n = ((Number)this.customSpeedValue.get()).intValue();
        boolean bl = false;
        int n8 = 0;
        n8 = 0;
        int n9 = n;
        while (n8 < n9) {
            int n10 = n8++;
            boolean bl4 = false;
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(iEntityPlayerSP.getOnGround()));
            if (-" ".length() <= "   ".length()) continue;
            return;
        }
        this.msTimer.reset();
        if ("   ".length() != 4) return;
        return;
    }

    @EventTarget
    public final void onMove(@Nullable MoveEvent moveEvent) {
        IItem iItem;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null || moveEvent == null) {
            return;
        }
        if (!(this.getState() && iEntityPlayerSP.isUsingItem() && ((Boolean)this.noMoveValue.get()).booleanValue())) {
            return;
        }
        IItemStack iItemStack = iEntityPlayerSP.getItemInUse();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }
        if (MinecraftInstance.classProvider.isItemFood(iItem = iItemStack.getItem()) || MinecraftInstance.classProvider.isItemBucketMilk(iItem) || MinecraftInstance.classProvider.isItemPotion(iItem)) {
            moveEvent.zero();
        }
    }

    @Override
    public void onDisable() {
        if (this.usedTimer) {
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0f);
            this.usedTimer = false;
        }
    }

    @Override
    @Nullable
    public String getTag() {
        return (String)this.modeValue.get();
    }
}

