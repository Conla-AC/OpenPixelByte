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
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.render.FreeCam;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.misc.FallingPlayer;
import net.ccbluex.liquidbounce.utils.timer.TickTimer;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="NoFall", description="Prevents you from taking fall damage.", category=ModuleCategory.PLAYER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001cH\u0003J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020 H\u0007J\u0012\u0010!\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\"H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/player/NoFall;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "currentMlgBlock", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "currentMlgItemIndex", "", "currentMlgRotation", "Lnet/ccbluex/liquidbounce/utils/VecRotation;", "currentState", "jumped", "", "minFallDistance", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "mlgTimer", "Lnet/ccbluex/liquidbounce/utils/timer/TickTimer;", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "spartanTimer", "tag", "", "getTag", "()Ljava/lang/String;", "onJump", "", "event", "Lnet/ccbluex/liquidbounce/event/JumpEvent;", "onMotionUpdate", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "onMove", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class NoFall
extends Module {
    @JvmField
    @NotNull
    public final ListValue modeValue = new ListValue("Mode", new String[]{"SpoofGround", "NoGround", "Packet", "MLG", "AAC", "LAAC", "AAC3.3.11", "AAC3.3.15", "Spartan", "CubeCraft", "Hypixel"}, "SpoofGround");
    public final FloatValue minFallDistance = new FloatValue("MinMLGHeight", 5.0f, 2.0f, 50.0f);
    public final TickTimer spartanTimer = new TickTimer();
    public final TickTimer mlgTimer = new TickTimer();
    public int currentState;
    public boolean jumped;
    public VecRotation currentMlgRotation;
    public int currentMlgItemIndex;
    public WBlockPos currentMlgBlock;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget(ignoreCondition=true)
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        block76: {
            block79: {
                block78: {
                    block77: {
                        block75: {
                            block80: {
                                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (iEntityPlayerSP.getOnGround()) {
                                    this.jumped = false;
                                }
                                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (NoFall.qXszWAXopwKKAGJQmcnB(iEntityPlayerSP2.getMotionY(), 0.0) > 0) {
                                    this.jumped = true;
                                }
                                if (!this.getState()) return;
                                Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(FreeCam.class);
                                if (module == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (module.getState()) {
                                    return;
                                }
                                IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP3 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (BlockUtils.collideBlock(iEntityPlayerSP3.getEntityBoundingBox(), (Function1<? super IBlock, Boolean>)new net.ccbluex.liquidbounce.features.module.modules.player.NoFall$onUpdate$Recovered2(MinecraftInstance.classProvider))) return;
                                IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                double d = iEntityPlayerSP4.getEntityBoundingBox().getMaxX();
                                IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP5 == null) {
                                    Intrinsics.throwNpe();
                                }
                                double d2 = iEntityPlayerSP5.getEntityBoundingBox().getMaxY();
                                IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP6 == null) {
                                    Intrinsics.throwNpe();
                                }
                                double d3 = iEntityPlayerSP6.getEntityBoundingBox().getMaxZ();
                                IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP7 == null) {
                                    Intrinsics.throwNpe();
                                }
                                double d4 = iEntityPlayerSP7.getEntityBoundingBox().getMinX();
                                IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP8 == null) {
                                    Intrinsics.throwNpe();
                                }
                                double d5 = iEntityPlayerSP8.getEntityBoundingBox().getMinY() - 0.01;
                                IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP9 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (BlockUtils.collideBlock(MinecraftInstance.classProvider.createAxisAlignedBB(d, d2, d3, d4, d5, iEntityPlayerSP9.getEntityBoundingBox().getMinZ()), (Function1<? super IBlock, Boolean>)new net.ccbluex.liquidbounce.features.module.modules.player.NoFall$onUpdate$Recovered4(MinecraftInstance.classProvider))) {
                                    return;
                                }
                                String string = (String)this.modeValue.get();
                                boolean bl = false;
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
                                        break block75;
                                    }
                                    case "spartan": {
                                        
                                        {}
                                        break block76;
                                    }
                                    case "laac": {
                                        
                                        {}
                                        break block77;
                                    }
                                    case "aac3.3.11": {
                                        
                                        {}
                                        break block78;
                                    }
                                    case "packet": {
                                        
                                        {break;}
                                        
                                    }
                                    case "aac3.3.15": {
                                        
                                        {}
                                        break block79;
                                    }
                                    case "cubecraft": {
                                        
                                        {}
                                        break block80;
                                    }
                                
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 96323 || string.hashCode() == -2011701869 || string.hashCode() == 3313751 || string.hashCode() == 1492139161 || string.hashCode() == -995865464 || string.hashCode() == 1492139165 || string.hashCode() == -1031473397) {
                return;
            }
}
                                IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP10 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (NoFall.NnpOdDqXjl(iEntityPlayerSP10.getFallDistance(), 2.0f) <= 0) return;
                                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                                if (-4 < 0) return;
                                return;
                            }
                            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP == null) {
                                Intrinsics.throwNpe();
                            }
                            if (NoFall.NnpOdDqXjl(iEntityPlayerSP.getFallDistance(), 2.0f) <= 0) return;
                            IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP11 == null) {
                                Intrinsics.throwNpe();
                            }
                            iEntityPlayerSP11.setOnGround(false);
                            IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP12 == null) {
                                Intrinsics.throwNpe();
                            }
                            iEntityPlayerSP12.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                            if (0 == 0) return;
                            return;
                        }
                        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP == null) {
                            Intrinsics.throwNpe();
                        }
                        if (NoFall.NnpOdDqXjl(iEntityPlayerSP.getFallDistance(), 2.0f) > 0) {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                            this.currentState = 2;
                            {}
                        } else if (this.currentState == 2) {
                            IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP13 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (NoFall.dBbmlPZHfCXSpwODn(iEntityPlayerSP13.getFallDistance(), 2) < 0) {
                                IEntityPlayerSP iEntityPlayerSP14 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP14 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP14.setMotionY(0.1);
                                this.currentState = 3;
                                return;
                            }
                        }
                        switch (this.currentState) {
                            case 3: {
                                IEntityPlayerSP iEntityPlayerSP15 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP15 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP15.setMotionY(0.1);
                                this.currentState = 4;
                                if (null == null) return;
                                return;
                            }
                            case 4: {
                                IEntityPlayerSP iEntityPlayerSP16 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP16 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP16.setMotionY(0.1);
                                this.currentState = 5;
                                if (0 >= 0) return;
                                return;
                            }
                            case 5: {
                                IEntityPlayerSP iEntityPlayerSP17 = MinecraftInstance.mc.getThePlayer();
                                if (iEntityPlayerSP17 == null) {
                                    Intrinsics.throwNpe();
                                }
                                iEntityPlayerSP17.setMotionY(0.1);
                                this.currentState = 1;
                                if (" ".length() != 0) return;
                                return;
                            }
                        }
                        if ("  ".length() != 0) return;
                        return;
                    }
                    if (this.jumped) return;
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!iEntityPlayerSP.getOnGround()) return;
                    IEntityPlayerSP iEntityPlayerSP18 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP18 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP18.isOnLadder()) return;
                    IEntityPlayerSP iEntityPlayerSP19 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP19 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP19.isInWater()) return;
                    IEntityPlayerSP iEntityPlayerSP20 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP20 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP20.isInWeb()) return;
                    IEntityPlayerSP iEntityPlayerSP21 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP21 == null) {
                        Intrinsics.throwNpe();
                    }
                    iEntityPlayerSP21.setMotionY(-6);
                    if (null == null) return;
                    return;
                }
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (NoFall.NnpOdDqXjl(iEntityPlayerSP.getFallDistance(), 2) <= 0) return;
                IEntityPlayerSP iEntityPlayerSP22 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP22 == null) {
                    Intrinsics.throwNpe();
                }
                iEntityPlayerSP22.setMotionZ(0.0);
                IEntityPlayerSP iEntityPlayerSP23 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP23 == null) {
                    Intrinsics.throwNpe();
                }
                IEntityPlayerSP iEntityPlayerSP24 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP24 == null) {
                    Intrinsics.throwNpe();
                }
                iEntityPlayerSP23.setMotionX(iEntityPlayerSP24.getMotionZ());
                IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                IEntityPlayerSP iEntityPlayerSP25 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP25 == null) {
                    Intrinsics.throwNpe();
                }
                double d = iEntityPlayerSP25.getPosX();
                IEntityPlayerSP iEntityPlayerSP26 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP26 == null) {
                    Intrinsics.throwNpe();
                }
                double d6 = iEntityPlayerSP26.getPosY() - 0.001;
                IEntityPlayerSP iEntityPlayerSP27 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP27 == null) {
                    Intrinsics.throwNpe();
                }
                double d7 = iEntityPlayerSP27.getPosZ();
                IEntityPlayerSP iEntityPlayerSP28 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP28 == null) {
                    Intrinsics.throwNpe();
                }
                iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, d6, d7, iEntityPlayerSP28.getOnGround()));
                MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                if (-4 <= 0) return;
                return;
            }
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (NoFall.NnpOdDqXjl(iEntityPlayerSP.getFallDistance(), 2) <= 0) return;
            if (!MinecraftInstance.mc.isIntegratedServerRunning()) {
                IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                IEntityPlayerSP iEntityPlayerSP29 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP29 == null) {
                    Intrinsics.throwNpe();
                }
                double d = iEntityPlayerSP29.getPosX();
                double d8 = DoubleCompanionObject.INSTANCE.getNaN();
                IEntityPlayerSP iEntityPlayerSP30 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP30 == null) {
                    Intrinsics.throwNpe();
                }
                iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, d8, iEntityPlayerSP30.getPosZ(), false));
            }
            IEntityPlayerSP iEntityPlayerSP31 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP31 == null) {
                Intrinsics.throwNpe();
            }
            iEntityPlayerSP31.setFallDistance(-9999);
            if (-"   ".length() < 0) return;
            return;
        }
        this.spartanTimer.update();
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if (NoFall.qXszWAXopwKKAGJQmcnB(iEntityPlayerSP.getFallDistance(), 1.5) <= 0 || !this.spartanTimer.hasTimePassed(10)) return;
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP iEntityPlayerSP32 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP32 == null) {
            Intrinsics.throwNpe();
        }
        double d = iEntityPlayerSP32.getPosX();
        IEntityPlayerSP iEntityPlayerSP33 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP33 == null) {
            Intrinsics.throwNpe();
        }
        double d9 = iEntityPlayerSP33.getPosY() + 10.0;
        IEntityPlayerSP iEntityPlayerSP34 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP34 == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, d9, iEntityPlayerSP34.getPosZ(), true));
        IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
        IEntityPlayerSP iEntityPlayerSP35 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP35 == null) {
            Intrinsics.throwNpe();
        }
        double d10 = iEntityPlayerSP35.getPosX();
        IEntityPlayerSP iEntityPlayerSP36 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP36 == null) {
            Intrinsics.throwNpe();
        }
        double d11 = iEntityPlayerSP36.getPosY() - 10.0;
        IEntityPlayerSP iEntityPlayerSP37 = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP37 == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient2.addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d10, d11, iEntityPlayerSP37.getPosZ(), true));
        this.spartanTimer.reset();
        if (" ".length() <= "  ".length()) return;
        return;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "event");
        IPacket iPacket = packetEvent.getPacket();
        String string = (String)this.modeValue.get();
        if (MinecraftInstance.classProvider.isCPacketPlayer(iPacket)) {
            ICPacketPlayer iCPacketPlayer = iPacket.asCPacketPlayer();
            if (StringsKt.equals(string, "SpoofGround", true)) {
                iCPacketPlayer.setOnGround(true);
            }
            if (StringsKt.equals(string, "NoGround", true)) {
                iCPacketPlayer.setOnGround(false);
            }
            if (StringsKt.equals(string, "Hypixel", true) && MinecraftInstance.mc.getThePlayer() != null) {
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (NoFall.XpcHoaDMUaeoZlGkNcX(iEntityPlayerSP.getFallDistance(), 1.5) > 0) {
                    boolean bl;
                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP2.getTicksExisted() % 2 == 0) {
                        bl = true;
                        {}
                    } else {
                        bl = false;
                    }
                    iCPacketPlayer.setOnGround(bl);
                }
            }
        }
    }

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        block22: {
            block21: {
                Intrinsics.checkParameterIsNotNull(moveEvent, "event");
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if (BlockUtils.collideBlock(iEntityPlayerSP.getEntityBoundingBox(), (Function1<? super IBlock, Boolean>)new net.ccbluex.liquidbounce.features.module.modules.player.NoFall$onMove$Recovered1(MinecraftInstance.classProvider))) break block21;
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                double d = iEntityPlayerSP2.getEntityBoundingBox().getMaxX();
                IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP3 == null) {
                    Intrinsics.throwNpe();
                }
                double d2 = iEntityPlayerSP3.getEntityBoundingBox().getMaxY();
                IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP4 == null) {
                    Intrinsics.throwNpe();
                }
                double d3 = iEntityPlayerSP4.getEntityBoundingBox().getMaxZ();
                IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP5 == null) {
                    Intrinsics.throwNpe();
                }
                double d4 = iEntityPlayerSP5.getEntityBoundingBox().getMinX();
                IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP6 == null) {
                    Intrinsics.throwNpe();
                }
                double d5 = iEntityPlayerSP6.getEntityBoundingBox().getMinY() - 0.01;
                IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP7 == null) {
                    Intrinsics.throwNpe();
                }
                if (!BlockUtils.collideBlock(MinecraftInstance.classProvider.createAxisAlignedBB(d, d2, d3, d4, d5, iEntityPlayerSP7.getEntityBoundingBox().getMinZ()), (Function1<? super IBlock, Boolean>)new net.ccbluex.liquidbounce.features.module.modules.player.NoFall$onMove$Recovered3(MinecraftInstance.classProvider))) break block22;
            }
            return;
        }
        if (StringsKt.equals((String)this.modeValue.get(), "laac", true) && !this.jumped) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (!iEntityPlayerSP.getOnGround()) {
                IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP8 == null) {
                    Intrinsics.throwNpe();
                }
                if (!iEntityPlayerSP8.isOnLadder()) {
                    IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP9 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (!iEntityPlayerSP9.isInWater()) {
                        IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP10 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (!iEntityPlayerSP10.isInWeb()) {
                            IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                            if (iEntityPlayerSP11 == null) {
                                Intrinsics.throwNpe();
                            }
                            if (NoFall.QnuDgMkwNgOdZW(iEntityPlayerSP11.getMotionY(), 0.0) < 0) {
                                moveEvent.setX(0.0);
                                moveEvent.setZ(0.0);
                            }
                        }
                    }
                }
            }
        }
    }

    @EventTarget
    public final void onMotionUpdate(MotionEvent motionEvent) {
        if (!StringsKt.equals((String)this.modeValue.get(), "MLG", true)) {
            return;
        }
        if (motionEvent.getEventState() == EventState.PRE) {
            this.currentMlgRotation = null;
            this.mlgTimer.update();
            if (!this.mlgTimer.hasTimePassed(10)) {
                return;
            }
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            if (NoFall.IxmkChbqwnEwGBOlQ(iEntityPlayerSP.getFallDistance(), ((Number)this.minFallDistance.get()).floatValue()) > 0) {
                boolean bl;
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 == null) {
                    Intrinsics.throwNpe();
                }
                double d = iEntityPlayerSP2.getPosX();
                IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP3 == null) {
                    Intrinsics.throwNpe();
                }
                double d2 = iEntityPlayerSP3.getPosY();
                IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP4 == null) {
                    Intrinsics.throwNpe();
                }
                double d3 = iEntityPlayerSP4.getPosZ();
                IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP5 == null) {
                    Intrinsics.throwNpe();
                }
                double d4 = iEntityPlayerSP5.getMotionX();
                IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP6 == null) {
                    Intrinsics.throwNpe();
                }
                double d5 = iEntityPlayerSP6.getMotionY();
                IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP7 == null) {
                    Intrinsics.throwNpe();
                }
                double d6 = iEntityPlayerSP7.getMotionZ();
                IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP8 == null) {
                    Intrinsics.throwNpe();
                }
                float f = iEntityPlayerSP8.getRotationYaw();
                IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP9 == null) {
                    Intrinsics.throwNpe();
                }
                float f2 = iEntityPlayerSP9.getMoveStrafing();
                IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP10 == null) {
                    Intrinsics.throwNpe();
                }
                FallingPlayer fallingPlayer = new FallingPlayer(d, d2, d3, d4, d5, d6, f, f2, iEntityPlayerSP10.getMoveForward());
                double d7 = (double)MinecraftInstance.mc.getPlayerController().getBlockReachDistance() + 1.5;
                IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP11 == null) {
                    Intrinsics.throwNpe();
                }
                double d8 = 1.0 / iEntityPlayerSP11.getMotionY() * -d7;
                Object object = fallingPlayer;
                boolean bl2 = false;
                double d9 = Math.ceil(d8);
                FallingPlayer.CollisionResult collisionResult = ((FallingPlayer)object).findCollision((int)d9);
                if (collisionResult != null) {
                    {}
                } else {
                    return;
                }
                FallingPlayer.CollisionResult collisionResult2 = collisionResult;
                IEntityPlayerSP iEntityPlayerSP12 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP12 == null) {
                    Intrinsics.throwNpe();
                }
                double d10 = iEntityPlayerSP12.getPosX();
                IEntityPlayerSP iEntityPlayerSP13 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP13 == null) {
                    Intrinsics.throwNpe();
                }
                double d11 = iEntityPlayerSP13.getPosY();
                IEntityPlayerSP iEntityPlayerSP14 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP14 == null) {
                    Intrinsics.throwNpe();
                }
                double d12 = d11 + (double)iEntityPlayerSP14.getEyeHeight();
                IEntityPlayerSP iEntityPlayerSP15 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP15 == null) {
                    Intrinsics.throwNpe();
                }
                WVec3 wVec3 = new WVec3(d10, d12, iEntityPlayerSP15.getPosZ());
                WBlockPos wBlockPos = collisionResult2.getPos();
                Intrinsics.checkExpressionValueIsNotNull(wBlockPos, "collision.pos");
                WVec3 wVec32 = new WVec3(wBlockPos);
                double d13 = 0.5;
                double d14 = 0.5;
                double d15 = 0.5;
                object = wVec3;
                boolean bl3 = false;
                WVec3 wVec33 = new WVec3(wVec32.getXCoord() + d13, wVec32.getYCoord() + d14, wVec32.getZCoord() + d15);
                double d16 = 0.75;
                double d17 = MinecraftInstance.mc.getPlayerController().getBlockReachDistance();
                double d18 = ((WVec3)object).distanceTo(wVec33);
                int n = 0;
                double d19 = Math.sqrt(d16);
                if (NoFall.dtKxpUyeoOgRfURSib(d18, d17 + d19) < 0) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                boolean bl4 = bl;
                IEntityPlayerSP iEntityPlayerSP16 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP16 == null) {
                    Intrinsics.throwNpe();
                }
                double d20 = iEntityPlayerSP16.getMotionY();
                double d21 = collisionResult2.getPos().getY() + 1;
                IEntityPlayerSP iEntityPlayerSP17 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP17 == null) {
                    Intrinsics.throwNpe();
                }
                if (NoFall.dtKxpUyeoOgRfURSib(d20, d21 - iEntityPlayerSP17.getPosY()) < 0) {
                    bl4 = true;
                }
                if (!bl4) {
                    return;
                }
                int n2 = -1;
                n = 44;
                for (int i = 36; i <= n; ++i) {
                    IItemStack iItemStack;
                    IEntityPlayerSP iEntityPlayerSP18 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP18 == null) {
                        Intrinsics.throwNpe();
                    }
                    if ((iItemStack = iEntityPlayerSP18.getInventoryContainer().getSlot(i).getStack()) == null) continue;
                    if (!Intrinsics.areEqual(iItemStack.getItem(), MinecraftInstance.classProvider.getItemEnum(ItemType.WATER_BUCKET))) {
                        IBlock iBlock;
                        if (!MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())) continue;
                        IItem iItem = iItemStack.getItem();
                        if (iItem != null && (iItem = iItem.asItemBlock()) != null) {
                            iBlock = ((net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock)iItem).getBlock();
                            {}
                        } else {
                            iBlock = null;
                        }
                        if (!Intrinsics.areEqual(iBlock, MinecraftInstance.classProvider.getBlockEnum(BlockType.WEB))) continue;
                    }
                    n2 = i - 36;
                    IEntityPlayerSP iEntityPlayerSP19 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP19 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP19.getInventory().getCurrentItem() != n2) continue;
                    if (4 != "   ".length()) break;
                    return;
                }
                if (n2 == -1) {
                    return;
                }
                this.currentMlgItemIndex = n2;
                this.currentMlgBlock = collisionResult2.getPos();
                IEntityPlayerSP iEntityPlayerSP20 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP20 == null) {
                    Intrinsics.throwNpe();
                }
                if (iEntityPlayerSP20.getInventory().getCurrentItem() != n2) {
                    IEntityPlayerSP iEntityPlayerSP21 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP21 == null) {
                        Intrinsics.throwNpe();
                    }
                    iEntityPlayerSP21.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(n2));
                }
                VecRotation vecRotation = this.currentMlgRotation = RotationUtils.faceBlock(collisionResult2.getPos());
                if (vecRotation == null) {
                    Intrinsics.throwNpe();
                }
                Rotation rotation = vecRotation.getRotation();
                IEntityPlayerSP iEntityPlayerSP22 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP22 == null) {
                    Intrinsics.throwNpe();
                }
                rotation.toPlayer(iEntityPlayerSP22);
                {}
            }
        } else if (this.currentMlgRotation != null) {
            IItemStack iItemStack;
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            IItemStack iItemStack2 = iItemStack = iEntityPlayerSP.getInventory().getStackInSlot(this.currentMlgItemIndex + 36);
            if (iItemStack2 == null) {
                Intrinsics.throwNpe();
            }
            if (MinecraftInstance.classProvider.isItemBucket(iItemStack2.getItem())) {
                IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                IEntityPlayerSP iEntityPlayerSP23 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP23 == null) {
                    Intrinsics.throwNpe();
                }
                IEntityPlayer iEntityPlayer = iEntityPlayerSP23;
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                iPlayerControllerMP.sendUseItem(iEntityPlayer, iWorldClient, iItemStack);
                {}
            } else {
                WVec3i wVec3i = MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.UP).getDirectionVec();
                IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                IEntityPlayerSP iEntityPlayerSP24 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP24 == null) {
                    Intrinsics.throwNpe();
                }
                IEntityPlayer iEntityPlayer = iEntityPlayerSP24;
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient == null) {
                    Intrinsics.throwNpe();
                }
                if (iPlayerControllerMP.sendUseItem(iEntityPlayer, iWorldClient, iItemStack)) {
                    this.mlgTimer.reset();
                }
            }
            IEntityPlayerSP iEntityPlayerSP25 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP25 == null) {
                Intrinsics.throwNpe();
            }
            if (iEntityPlayerSP25.getInventory().getCurrentItem() != this.currentMlgItemIndex) {
                IEntityPlayerSP iEntityPlayerSP26 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP26 == null) {
                    Intrinsics.throwNpe();
                }
                IINetHandlerPlayClient iINetHandlerPlayClient = iEntityPlayerSP26.getSendQueue();
                IEntityPlayerSP iEntityPlayerSP27 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP27 == null) {
                    Intrinsics.throwNpe();
                }
                iINetHandlerPlayClient.addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(iEntityPlayerSP27.getInventory().getCurrentItem()));
            }
        }
    }

    @EventTarget(ignoreCondition=true)
    public final void onJump(@Nullable JumpEvent jumpEvent) {
        this.jumped = true;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }

    private static int NnpOdDqXjl(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int dBbmlPZHfCXSpwODn(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int qXszWAXopwKKAGJQmcnB(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int XpcHoaDMUaeoZlGkNcX(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int QnuDgMkwNgOdZW(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int IxmkChbqwnEwGBOlQ(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int dtKxpUyeoOgRfURSib(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

