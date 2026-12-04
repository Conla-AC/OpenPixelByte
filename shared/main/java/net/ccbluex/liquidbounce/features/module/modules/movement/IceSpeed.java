/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="IceSpeed", description="Allows you to walk faster on ice.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/IceSpeed;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "onDisable", "", "onEnable", "onUpdate", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class IceSpeed
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"NCP", "AAC", "Spartan"}, "NCP");

    @Override
    public void onEnable() {
        if (StringsKt.equals((String)this.modeValue.get(), "NCP", true)) {
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.39f);
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.39f);
        }
        super.onEnable();
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        String string = (String)this.modeValue.get();
        if (StringsKt.equals(string, "NCP", true)) {
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.39f);
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.39f);
            {}
        } else {
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.98f);
            MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.98f);
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (iEntityPlayerSP2.getOnGround() && !iEntityPlayerSP2.isOnLadder() && !iEntityPlayerSP2.isSneaking() && iEntityPlayerSP2.getSprinting() && IceSpeed.YpzhIhIHrGD(iEntityPlayerSP2.getMovementInput().getMoveForward(), 0.0) > 0) {
            boolean bl;
            Object object;
            boolean bl2;
            boolean bl3;
            WBlockPos wBlockPos;
            if (StringsKt.equals(string, "AAC", true)) {
                IMaterial iMaterial;
                Object object2;
                IIBlockState iIBlockState;
                wBlockPos = iEntityPlayerSP2.getPosition().down();
                bl3 = false;
                bl2 = false;
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient != null) {
                    iIBlockState = iWorldClient.getBlockState(wBlockPos);
                    {}
                } else {
                    iIBlockState = null;
                }
                if ((object2 = (object = iIBlockState)) != null && (object2 = ((IIBlockState)object2).getBlock()) != null) {
                    iMaterial = ((net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock)object2).getMaterial((IIBlockState)object);
                    {}
                } else {
                    iMaterial = null;
                }
                IMaterial surfaceMaterial = iMaterial;
                bl3 = false;
                bl2 = false;
                object = surfaceMaterial;
                bl = false;
                if (Intrinsics.areEqual(object, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE)) || Intrinsics.areEqual(object, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED))) {
                    IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                    iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * 1.342);
                    IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP2;
                    iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionZ() * 1.342);
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.6f);
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.6f);
                }
            }
            if (StringsKt.equals(string, "Spartan", true)) {
                IMaterial iMaterial;
                Object object3;
                IIBlockState iIBlockState;
                wBlockPos = iEntityPlayerSP2.getPosition().down();
                bl3 = false;
                bl2 = false;
                IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                if (iWorldClient != null) {
                    iIBlockState = iWorldClient.getBlockState(wBlockPos);
                    {}
                } else {
                    iIBlockState = null;
                }
                if ((object3 = (object = iIBlockState)) != null && (object3 = ((IIBlockState)object3).getBlock()) != null) {
                    iMaterial = ((net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock)object3).getMaterial((IIBlockState)object);
                    {}
                } else {
                    iMaterial = null;
                }
                IMaterial surfaceMaterial = iMaterial;
                bl3 = false;
                bl2 = false;
                object = surfaceMaterial;
                bl = false;
                if (Intrinsics.areEqual(object, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE)) || Intrinsics.areEqual(object, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED))) {
                    IBlock iBlock;
                    IBlock iBlock2;
                    WBlockPos wBlockPos2 = new WBlockPos(iEntityPlayerSP2.getPosX(), iEntityPlayerSP2.getPosY() + 2.0, iEntityPlayerSP2.getPosZ());
                    boolean bl4 = false;
                    Object object4 = MinecraftInstance.mc.getTheWorld();
                    if (object4 != null && (object4 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object4).getBlockState(wBlockPos2)) != null) {
                        iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object4).getBlock();
                        {}
                    } else {
                        iBlock2 = null;
                    }
                    if (!MinecraftInstance.classProvider.isBlockAir(iBlock = iBlock2)) {
                        IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP2;
                        iEntityPlayerSP5.setMotionX(iEntityPlayerSP5.getMotionX() * 1.342);
                        IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP2;
                        iEntityPlayerSP6.setMotionZ(iEntityPlayerSP6.getMotionZ() * 1.342);
                        {}
                    } else {
                        IEntityPlayerSP iEntityPlayerSP7 = iEntityPlayerSP2;
                        iEntityPlayerSP7.setMotionX(iEntityPlayerSP7.getMotionX() * 1.18);
                        IEntityPlayerSP iEntityPlayerSP8 = iEntityPlayerSP2;
                        iEntityPlayerSP8.setMotionZ(iEntityPlayerSP8.getMotionZ() * 1.18);
                    }
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.6f);
                    MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.6f);
                }
            }
        }
    }

    @Override
    public void onDisable() {
        MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE).setSlipperiness(0.98f);
        MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED).setSlipperiness(0.98f);
        super.onDisable();
    }

    private static int YpzhIhIHrGD(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

