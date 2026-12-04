/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.extensions.NetworkExtensionKt;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="AntiBot", description="Prevents KillAura from attacking AntiCheat bots.", category=ModuleCategory.MISC)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-H\u0007J\b\u0010.\u001a\u00020&H\u0016J\u0010\u0010/\u001a\u00020&2\u0006\u00100\u001a\u000201H\u0007J\u0012\u00102\u001a\u00020&2\b\u00100\u001a\u0004\u0018\u000103H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/AntiBot;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "air", "", "", "airValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "allwaysInRadiusValue", "allwaysRadiusValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "armorValue", "colorValue", "derpValue", "duplicateInTabValue", "duplicateInWorldValue", "entityIDValue", "ground", "groundValue", "healthValue", "hitted", "invalidGround", "", "invalidGroundValue", "invisible", "livingTimeTicksValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "livingTimeValue", "needHitValue", "notAlwaysInRadius", "pingValue", "swing", "swingValue", "tabModeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "tabValue", "wasInvisibleValue", "clearAll", "", "isBot", "", "entity", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "onAttack", "e", "Lnet/ccbluex/liquidbounce/event/AttackEvent;", "onDisable", "onPacket", "event", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onWorld", "Lnet/ccbluex/liquidbounce/event/WorldEvent;", "LiquidBounce"})
public final class AntiBot
extends Module {
    public static final BoolValue tabValue;
    public static final ListValue tabModeValue;
    public static final BoolValue entityIDValue;
    public static final BoolValue colorValue;
    public static final BoolValue livingTimeValue;
    public static final IntegerValue livingTimeTicksValue;
    public static final BoolValue groundValue;
    public static final BoolValue airValue;
    public static final BoolValue invalidGroundValue;
    public static final BoolValue swingValue;
    public static final BoolValue healthValue;
    public static final BoolValue derpValue;
    public static final BoolValue wasInvisibleValue;
    public static final BoolValue armorValue;
    public static final BoolValue pingValue;
    public static final BoolValue needHitValue;
    public static final BoolValue duplicateInWorldValue;
    public static final BoolValue duplicateInTabValue;
    public static final BoolValue allwaysInRadiusValue;
    public static final FloatValue allwaysRadiusValue;
    public static final List<Integer> ground;
    public static final List<Integer> air;
    public static final Map<Integer, Integer> invalidGround;
    public static final List<Integer> swing;
    public static final List<Integer> invisible;
    public static final List<Integer> hitted;
    public static final List<Integer> notAlwaysInRadius;
    public static final AntiBot INSTANCE;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @JvmStatic
    public static final boolean isBot(@NotNull IEntityLivingBase iEntityLivingBase) {
        boolean bl;
        boolean bl2;
        Object object;
        Object t;
        Iterator iterator2;
        boolean bl3;
        Collection collection;
        Object object2;
        Object object3;
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "entity");
        if (!MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            return false;
        }
        if (!INSTANCE.getState()) {
            return false;
        }
        if (((Boolean)colorValue.get()).booleanValue()) {
            IIChatComponent iIChatComponent = iEntityLivingBase.getDisplayName();
            if (iIChatComponent == null) {
                Intrinsics.throwNpe();
            }
            if (!StringsKt.contains$default((CharSequence)StringsKt.replace$default(iIChatComponent.getFormattedText(), "\u00a7r", "", false, 4, null), "\u00a7", false, 2, null)) {
                return true;
            }
        }
        if (((Boolean)livingTimeValue.get()).booleanValue() && iEntityLivingBase.getTicksExisted() < ((Number)livingTimeTicksValue.get()).intValue()) {
            return true;
        }
        if (((Boolean)groundValue.get()).booleanValue() && !ground.contains(iEntityLivingBase.getEntityId())) {
            return true;
        }
        if (((Boolean)airValue.get()).booleanValue() && !air.contains(iEntityLivingBase.getEntityId())) {
            return true;
        }
        if (((Boolean)swingValue.get()).booleanValue() && !swing.contains(iEntityLivingBase.getEntityId())) {
            return true;
        }
        if (((Boolean)healthValue.get()).booleanValue() && AntiBot.AbghjikKcFzEUB(iEntityLivingBase.getHealth(), 20.0f) > 0) {
            return true;
        }
        if (((Boolean)entityIDValue.get()).booleanValue()) {
            if (iEntityLivingBase.getEntityId() >= 1000000000) return true;
            if (iEntityLivingBase.getEntityId() <= -1) {
                return true;
            }
        }
        if (((Boolean)derpValue.get()).booleanValue()) {
            if (AntiBot.AbghjikKcFzEUB(iEntityLivingBase.getRotationPitch(), 90.0f) > 0) return true;
            if (AntiBot.gicnmQwZbqKkxtSygdV(iEntityLivingBase.getRotationPitch(), -90.0f) < 0) {
                return true;
            }
        }
        if (((Boolean)wasInvisibleValue.get()).booleanValue() && invisible.contains(iEntityLivingBase.getEntityId())) {
            return true;
        }
        if (((Boolean)armorValue.get()).booleanValue() && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)(object3 = iEntityLivingBase.asEntityPlayer())).getInventory().getArmorInventory().get(0) == null && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object3).getInventory().getArmorInventory().get(1) == null && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object3).getInventory().getArmorInventory().get(2) == null && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object3).getInventory().getArmorInventory().get(3) == null) {
            return true;
        }
        if (((Boolean)pingValue.get()).booleanValue()) {
            INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.asEntityPlayer().getUniqueID());
            if (iNetworkPlayerInfo != null) {
                if (iNetworkPlayerInfo.getResponseTime() == 0) {
                    if (null == null) return true;
                    return (0x46 & (0x46 ^ -" ".length())) != 0;
                }
            } else {}
        }
        if (((Boolean)needHitValue.get()).booleanValue() && !hitted.contains(iEntityLivingBase.getEntityId())) {
            return true;
        }
        if (((Boolean)invalidGroundValue.get()).booleanValue() && ((Number)invalidGround.getOrDefault(iEntityLivingBase.getEntityId(), 0)).intValue() >= 10) {
            return true;
        }
        if (((Boolean)tabValue.get()).booleanValue()) {
            String string;
            boolean bl4 = StringsKt.equals((String)tabModeValue.get(), "Equals", true);
            IIChatComponent iIChatComponent = iEntityLivingBase.getDisplayName();
            if (iIChatComponent == null) {
                Intrinsics.throwNpe();
            }
            if ((string = ColorUtils.stripColor(iIChatComponent.getFormattedText())) != null) {
                Iterator<INetworkPlayerInfo> iterator3 = MinecraftInstance.mc.getNetHandler().getPlayerInfoMap().iterator();
                do {
                    boolean bl5;
                    String string2;
                    if (!iterator3.hasNext()) return true;
                    INetworkPlayerInfo iNetworkPlayerInfo = iterator3.next();
                    if ((string2 = ColorUtils.stripColor(NetworkExtensionKt.getFullName(iNetworkPlayerInfo))) != null) {
                        {}
                    } else {
                        if ("  ".length() > 0) continue;
                        return (0x4C & (0x4C ^ -" ".length())) != 0;
                    }
                    if (bl4) {
                        bl5 = Intrinsics.areEqual(string, string2);
                        {}
                    } else {
                        bl5 = StringsKt.contains$default((CharSequence)string, string2, false, 2, null);
                    }
                    if (!bl5) continue;
                    return false;
                } while (4 != 0);
            }
        }
        if (((Boolean)duplicateInWorldValue.get()).booleanValue()) {
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            object3 = iWorldClient.getLoadedEntityList();
            boolean bl6 = false;
            object2 = object3;
            collection = new ArrayList();
            bl3 = false;
            iterator2 = ((java.util.Collection)object2).iterator();
            while (iterator2.hasNext()) {
                boolean bl7;
                t = iterator2.next();
                object = (IEntity)t;
                bl2 = false;
                if (MinecraftInstance.classProvider.isEntityPlayer(object) && Intrinsics.areEqual(((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity)object).asEntityPlayer().getDisplayNameString(), ((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity)object).asEntityPlayer().getDisplayNameString())) {
                    bl7 = true;
                    {}
                } else {
                    bl7 = false;
                }
                if (!bl7) continue;
                collection.add(t);
                if ("  ".length() != 0) continue;
                return 0 != 0;
            }
            object3 = (List)collection;
            bl6 = false;
            if (((java.util.List)object3).size() > 1) {
                return true;
            }
        }
        if (((Boolean)duplicateInTabValue.get()).booleanValue()) {
            object3 = MinecraftInstance.mc.getNetHandler().getPlayerInfoMap();
            boolean bl8 = false;
            object2 = object3;
            collection = new ArrayList();
            bl3 = false;
            iterator2 = ((java.util.Collection)object2).iterator();
            while (iterator2.hasNext()) {
                t = iterator2.next();
                object = (INetworkPlayerInfo)t;
                bl2 = false;
                if (!Intrinsics.areEqual(iEntityLivingBase.getName(), ColorUtils.stripColor(NetworkExtensionKt.getFullName((INetworkPlayerInfo)object)))) continue;
                collection.add(t);
                if (0 <= 0) continue;
                return 0 != 0;
            }
            object3 = (List)collection;
            bl8 = false;
            if (((java.util.List)object3).size() > 1) {
                return true;
            }
        }
        if (((Boolean)allwaysInRadiusValue.get()).booleanValue() && !notAlwaysInRadius.contains(iEntityLivingBase.getEntityId())) {
            return true;
        }
        String string = iEntityLivingBase.getName();
        if (string == null) {
            Intrinsics.throwNpe();
        }
        object3 = string;
        boolean bl9 = false;
        if (((java.lang.String)object3).length() == 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (!bl) {
            String string3 = iEntityLivingBase.getName();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (!Intrinsics.areEqual(string3, iEntityPlayerSP.getName())) return false;
        }
        boolean bl10 = true;
        if ("   ".length() != " ".length()) return bl10;
        return (0x21 & (0x21 ^ -" ".length())) != 0;
    }

    @Override
    public void onDisable() {
        this.clearAll();
        super.onDisable();
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        IEntity iEntity;
        IPacket iPacket;
        Intrinsics.checkParameterIsNotNull(packetEvent, "event");
        if (MinecraftInstance.mc.getThePlayer() == null || MinecraftInstance.mc.getTheWorld() == null) {
            return;
        }
        IPacket iPacket2 = packetEvent.getPacket();
        if (MinecraftInstance.classProvider.isSPacketEntity(iPacket2)) {
            iPacket = iPacket2.asSPacketEntity();
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            if (MinecraftInstance.classProvider.isEntityPlayer(iEntity = ((net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity)iPacket).getEntity(iWorldClient)) && iEntity != null) {
                if (((net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity)iPacket).getOnGround() && !ground.contains(iEntity.getEntityId())) {
                    ground.add(iEntity.getEntityId());
                }
                if (!((net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity)iPacket).getOnGround() && !air.contains(iEntity.getEntityId())) {
                    air.add(iEntity.getEntityId());
                }
                if (((net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity)iPacket).getOnGround()) {
                    if (AntiBot.beadAEpNuNlv(iEntity.getPrevPosY(), iEntity.getPosY()) != 0) {
                        invalidGround.put(iEntity.getEntityId(), ((Number)invalidGround.getOrDefault(iEntity.getEntityId(), 0)).intValue() + 1);
                        {}
                    }
                } else {
                    int n = ((Number)invalidGround.getOrDefault(iEntity.getEntityId(), 0)).intValue() / 2;
                    if (n <= 0) {
                        invalidGround.remove(iEntity.getEntityId());
                        {}
                    } else {
                        invalidGround.put(iEntity.getEntityId(), n);
                    }
                }
                if (iEntity.isInvisible() && !invisible.contains(iEntity.getEntityId())) {
                    invisible.add(iEntity.getEntityId());
                }
                if (!notAlwaysInRadius.contains(iEntity.getEntityId())) {
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    if (AntiBot.RlHVjqkeGfqYKbJ(iEntityPlayerSP.getDistanceToEntity(iEntity), ((Number)allwaysRadiusValue.get()).floatValue()) > 0) {
                        notAlwaysInRadius.add(iEntity.getEntityId());
                    }
                }
            }
        }
        if (MinecraftInstance.classProvider.isSPacketAnimation(iPacket2)) {
            iPacket = iPacket2.asSPacketAnimation();
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            if ((iEntity = iWorldClient.getEntityByID(((net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketAnimation)iPacket).getEntityID())) != null && MinecraftInstance.classProvider.isEntityLivingBase(iEntity) && ((net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketAnimation)iPacket).getAnimationType() == 0 && !swing.contains(iEntity.getEntityId())) {
                swing.add(iEntity.getEntityId());
            }
        }
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "e");
        IEntity iEntity = attackEvent.getTargetEntity();
        if (iEntity != null && MinecraftInstance.classProvider.isEntityLivingBase(iEntity) && !hitted.contains(iEntity.getEntityId())) {
            hitted.add(iEntity.getEntityId());
        }
    }

    @EventTarget
    public final void onWorld(@Nullable WorldEvent worldEvent) {
        this.clearAll();
    }

    public final void clearAll() {
        hitted.clear();
        swing.clear();
        ground.clear();
        invalidGround.clear();
        invisible.clear();
        notAlwaysInRadius.clear();
    }

    static {
        AntiBot antiBot;
        INSTANCE = antiBot = new AntiBot();
        tabValue = new BoolValue("Tab", true);
        tabModeValue = new ListValue("TabMode", new String[]{"Equals", "Contains"}, "Contains");
        entityIDValue = new BoolValue("EntityID", true);
        colorValue = new BoolValue("Color", false);
        livingTimeValue = new BoolValue("LivingTime", false);
        livingTimeTicksValue = new IntegerValue("LivingTimeTicks", 40, 1, 200);
        groundValue = new BoolValue("Ground", true);
        airValue = new BoolValue("Air", false);
        invalidGroundValue = new BoolValue("InvalidGround", true);
        swingValue = new BoolValue("Swing", false);
        healthValue = new BoolValue("Health", false);
        derpValue = new BoolValue("Derp", true);
        wasInvisibleValue = new BoolValue("WasInvisible", false);
        armorValue = new BoolValue("Armor", false);
        pingValue = new BoolValue("Ping", false);
        needHitValue = new BoolValue("NeedHit", false);
        duplicateInWorldValue = new BoolValue("DuplicateInWorld", false);
        duplicateInTabValue = new BoolValue("DuplicateInTab", false);
        allwaysInRadiusValue = new BoolValue("AlwaysInRadius", false);
        allwaysRadiusValue = new FloatValue("AlwaysInRadiusBlocks", 20.0f, 5.0f, 30.0f);
        boolean bl = false;
        ground = new ArrayList();
        bl = false;
        air = new ArrayList();
        bl = false;
        invalidGround = new LinkedHashMap();
        bl = false;
        swing = new ArrayList();
        bl = false;
        invisible = new ArrayList();
        bl = false;
        hitted = new ArrayList();
        bl = false;
        notAlwaysInRadius = new ArrayList();
    }

    private static int AbghjikKcFzEUB(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int gicnmQwZbqKkxtSygdV(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int RlHVjqkeGfqYKbJ(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int beadAEpNuNlv(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

