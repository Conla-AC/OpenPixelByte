/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.KillEntityEvent;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.InfosUtils.Recorder;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\rH\u0016J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\nJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020!H\u0007J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020#H\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006$"}, d2={"Lnet/ccbluex/liquidbounce/utils/CombatManager;", "Lnet/ccbluex/liquidbounce/event/Listenable;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "attackedEntityList", "", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "getAttackedEntityList", "()Ljava/util/List;", "focusedPlayerList", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;", "getFocusedPlayerList", "<set-?>", "", "inCombat", "getInCombat", "()Z", "lastAttackTimer", "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;", "target", "getTarget", "()Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "getNearByEntity", "radius", "", "handleEvents", "isFocusEntity", "entity", "onAttack", "", "event", "Lnet/ccbluex/liquidbounce/event/AttackEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "onWorld", "Lnet/ccbluex/liquidbounce/event/WorldEvent;", "LiquidBounce"})
public final class CombatManager
extends MinecraftInstance
implements Listenable {
    public final MSTimer lastAttackTimer = new MSTimer();
    public boolean inCombat;
    @Nullable
    public IEntityLivingBase target;
    @NotNull
    public final List<IEntityLivingBase> attackedEntityList;
    @NotNull
    public final List<IEntityPlayer> focusedPlayerList;

    public final boolean getInCombat() {
        return this.inCombat;
    }

    @Nullable
    public final IEntityLivingBase getTarget() {
        return this.target;
    }

    @NotNull
    public final List<IEntityLivingBase> getAttackedEntityList() {
        return this.attackedEntityList;
    }

    @NotNull
    public final List<IEntityPlayer> getFocusedPlayerList() {
        return this.focusedPlayerList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block12: {
            block11: {
                Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                if (MinecraftInstance.mc.getThePlayer() == null) {
                    return;
                }
                Iterable iterable = this.attackedEntityList;
                boolean bl = false;
                Iterable iterable2 = iterable;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                boolean bl2 = false;
                Iterator iterator2 = iterable2.iterator();
                while (iterator2.hasNext()) {
                    Object t = iterator2.next();
                    IEntityLivingBase iEntityLivingBase = (IEntityLivingBase)t;
                    Collection collection2 = collection;
                    boolean bl3 = false;
                    IEntityLivingBase iEntityLivingBase2 = iEntityLivingBase;
                    collection2.add(iEntityLivingBase2);
                    if (4 > 0) continue;
                    return;
                }
                iterable = (List)collection;
                bl = false;
                for (Object e : iterable) {
                    IEntityLivingBase iEntityLivingBase = (IEntityLivingBase)e;
                    boolean bl4 = false;
                    if (iEntityLivingBase.isDead()) {
                        LiquidBounce.INSTANCE.getEventManager().callEvent(new KillEntityEvent(iEntityLivingBase));
                        Recorder recorder = Recorder.INSTANCE;
                        int n = recorder.getKillCounts();
                        recorder.setKillCounts(n + 1);
                        this.attackedEntityList.remove(iEntityLivingBase);
                    }
                    if ("   ".length() >= 0) continue;
                    return;
                }
                this.inCombat = false;
                if (!this.lastAttackTimer.hasTimePassed(1000L)) {
                    this.inCombat = true;
                    return;
                }
                if (this.target == null) return;
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                IEntityLivingBase iEntityLivingBase = this.target;
                if (iEntityLivingBase == null) {
                    Intrinsics.throwNpe();
                }
                if (CombatManager.PXiKhjZmbmA(iEntityPlayerSP.getDistanceToEntity(iEntityLivingBase), 7) > 0 || !this.inCombat) break block11;
                IEntityLivingBase iEntityLivingBase3 = this.target;
                if (iEntityLivingBase3 == null) {
                    Intrinsics.throwNpe();
                }
                if (!iEntityLivingBase3.isDead()) break block12;
            }
            this.target = null;
            if ("  ".length() > " ".length()) return;
            return;
        }
        this.inCombat = true;
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "event");
        IEntity iEntity = attackEvent.getTargetEntity();
        if (MinecraftInstance.classProvider.isEntityLivingBase(iEntity) && EntityUtils.isSelected(iEntity, true)) {
            this.target = (IEntityLivingBase)iEntity;
            Iterable iterable = this.attackedEntityList;
            IEntity iEntity2 = iEntity;
            if (iEntity2 == null) {
                Intrinsics.throwNpe();
            }
            if (!CollectionsKt.contains(iterable, iEntity2)) {
                this.attackedEntityList.add((IEntityLivingBase)iEntity);
            }
        }
        this.lastAttackTimer.reset();
    }

    @EventTarget
    public final void onWorld(@NotNull WorldEvent worldEvent) {
        Intrinsics.checkParameterIsNotNull(worldEvent, "event");
        this.inCombat = false;
        this.target = null;
        this.attackedEntityList.clear();
        this.focusedPlayerList.clear();
    }

    @Nullable
    public final IEntityLivingBase getNearByEntity(float f) {
        Object object;
        try {
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            object = iWorldClient.getLoadedEntityList();
            boolean bl = false;
            Iterable iterable = (Iterable)object;
            Collection collection = new ArrayList();
            boolean bl2 = false;
            for (Object t : iterable) {
                boolean bl3;
                IEntity iEntity = (IEntity)t;
                boolean bl4 = false;
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (CombatManager.rkWQsptSgS(iEntityPlayerSP.getDistanceToEntity(iEntity), f) < 0 && EntityUtils.isSelected(iEntity, true)) {
                    bl3 = true;
                    {}
                } else {
                    bl3 = false;
                }
                if (!bl3) continue;
                collection.add(t);
                if (-" ".length() == -" ".length()) continue;
                return null;
            }
            object = (List)collection;
            bl = false;
            iterable = (Iterable)object;
            boolean bl5 = false;
            Comparator comparator = new CombatManager$getNearByEntity$Recovered1();
            object = (IEntityLivingBase)CollectionsKt.sortedWith(iterable, comparator).get(0);
        }
        catch (Exception exception) {
            object = null;
        }
        {}
        return (IEntityLivingBase)object;
    }

    public final boolean isFocusEntity(@NotNull IEntityPlayer iEntityPlayer) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "entity");
        if (this.focusedPlayerList.isEmpty()) {
            return true;
        }
        return this.focusedPlayerList.contains(iEntityPlayer);
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    public CombatManager() {
        List list;
        CombatManager combatManager = this;
        boolean bl = false;
        this.attackedEntityList = list = (List)new ArrayList();
        combatManager = this;
        bl = false;
        this.focusedPlayerList = list = (List)new ArrayList();
    }

    private static int PXiKhjZmbmA(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int rkWQsptSgS(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

