/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.entity.EntityPlayerSP
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Timer;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.combat.Velocity;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerSPImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="AutoRunaway", description="TK", category=ModuleCategory.COMBAT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020$H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017\u00a8\u0006%"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/combat/AutoLeos;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "healths", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "keepArmor", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "message", "messages", "Lnet/ccbluex/liquidbounce/value/TextValue;", "tag", "", "getTag", "()Ljava/lang/String;", "timer", "Ljava/util/Timer;", "getTimer", "()Ljava/util/Timer;", "wating", "", "getWating", "()Z", "setWating", "(Z)V", "wating2", "getWating2", "setWating2", "move", "", "item", "", "isArmorSlot", "onUpdate", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "onWorld", "Lnet/ccbluex/liquidbounce/event/WorldEvent;", "LiquidBounce"})
public final class AutoLeos
extends Module {
    public final FloatValue healths = new FloatValue("Health", 5.0f, 1.0f, 20.0f);
    public final BoolValue keepArmor = new BoolValue("KeepArmor", false);
    public final BoolValue message = new BoolValue("Message", false);
    public final TextValue messages = new TextValue("Messages", "[LiquidBounce]");
    public boolean wating;
    public boolean wating2;
    @NotNull
    public final Timer timer;

    public final boolean getWating() {
        return this.wating;
    }

    public final void setWating(boolean bl) {
        this.wating = bl;
    }

    public final boolean getWating2() {
        return this.wating2;
    }

    public final void setWating2(boolean bl) {
        this.wating2 = bl;
    }

    @NotNull
    public final Timer getTimer() {
        return this.timer;
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        Intrinsics.checkParameterIsNotNull(updateEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (AutoLeos.nIsXYZQJjraFv(iEntityPlayerSP.getHealth(), ((Number)this.healths.get()).floatValue()) <= 0) {
            if (((Boolean)this.keepArmor.get()).booleanValue()) {
                int n = 3;
                for (int i = 0; i <= n; ++i) {
                    int n2 = 3 - i;
                    this.move(8 - n2, true);
                    if (4 == 4) continue;
                    return;
                }
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                n = 0;
                IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP3;
                if (iEntityPlayerSP4 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.EntityPlayerSPImpl<*>");
                }
                if (((EntityPlayerSP)((EntityPlayerSPImpl)iEntityPlayerSP4).getWrapped()).func_70658_aO() < 4 && this.wating2) {
                    IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP5 == null) {
                        Intrinsics.throwNpe();
                    }
                    iEntityPlayerSP5.sendChatMessage("/hub");
                    this.wating2 = false;
                    {}
                }
            } else if (this.wating2) {
                IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP6 == null) {
                    Intrinsics.throwNpe();
                }
                iEntityPlayerSP6.sendChatMessage("/hub");
                this.wating2 = false;
            }
            if (((Boolean)this.message.get()).booleanValue() && this.wating) {
                IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP7 == null) {
                    Intrinsics.throwNpe();
                }
                iEntityPlayerSP7.sendChatMessage((String)this.messages.get());
                this.wating = false;
            }
            LiquidBounce.INSTANCE.getModuleManager().get(KillAura.class).setState(false);
            LiquidBounce.INSTANCE.getModuleManager().get(Velocity.class).setState(false);
        }
    }

    public final void move(int n, boolean bl) {
        if (n != -1) {
            int n2;
            boolean bl2;
            boolean bl3;
            if (!MinecraftInstance.classProvider.isGuiInventory(MinecraftInstance.mc.getCurrentScreen())) {
                bl3 = true;
                {}
            } else {
                bl3 = false;
            }
            if (bl2 = bl3) {
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                MinecraftInstance.classProvider.createCPacketEntityAction(iEntityPlayerSP, ICPacketEntityAction.WAction.OPEN_INVENTORY);
            }
            IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            int n3 = iEntityPlayerSP.getInventoryContainer().getWindowId();
            if (bl) {
                n2 = n;
                {}
            } else if (n < 9) {
                n2 = n + 36;
                {}
            } else {
                n2 = n;
            }
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            iPlayerControllerMP.windowClick(n3, n2, 0, 1, iEntityPlayerSP2);
            if (bl2) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
            }
        }
    }

    @EventTarget
    public final void onWorld(@NotNull WorldEvent worldEvent) {
        Intrinsics.checkParameterIsNotNull(worldEvent, "event");
        this.wating = true;
        this.wating2 = true;
    }

    @Override
    @Nullable
    public String getTag() {
        return "Health " + ((Number)this.healths.get()).floatValue();
    }

    public AutoLeos() {
        this.setState(true);
        this.wating = true;
        this.wating2 = true;
        this.timer = new Timer();
    }

    private static int nIsXYZQJjraFv(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

