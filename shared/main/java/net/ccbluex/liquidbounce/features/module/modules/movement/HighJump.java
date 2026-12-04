/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="HighJump", description="Allows you to jump higher.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0007J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0014H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/HighJump;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "glassValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "heightValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "tag", "", "getTag", "()Ljava/lang/String;", "onJump", "", "event", "Lnet/ccbluex/liquidbounce/event/JumpEvent;", "onMove", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class HighJump
extends Module {
    public final FloatValue heightValue = new FloatValue("Height", 2.0f, 1.1f, 5.0f);
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Vanilla", "Damage", "AACv3", "DAC", "Mineplex"}, "Vanilla");
    public final BoolValue glassValue = new BoolValue("OnlyGlassPane", false);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block17: {
            block18: {
                block16: {
                    boolean bl;
                    Object object;
                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iEntityPlayerSP = iEntityPlayerSP2;
                    if (((Boolean)this.glassValue.get()).booleanValue()) {
                        IBlock iBlock;
                        IBlock iBlock2;
                        object = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ());
                        IClassProvider iClassProvider = MinecraftInstance.classProvider;
                        bl = false;
                        Object object2 = MinecraftInstance.mc.getTheWorld();
                        if (object2 != null && (object2 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object2).getBlockState((WBlockPos)object)) != null) {
                            iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object2).getBlock();
                            {}
                        } else {
                            iBlock2 = null;
                        }
                        if (!iClassProvider.isBlockPane(iBlock = iBlock2)) {
                            return;
                        }
                    }
                    object = (String)this.modeValue.get();
                    bl = false;
                    String string = (String)object;
                    if (string == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string2 = string.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
                    object = string2;
                    switch (((String)object).hashCode()) {
                        case -1339126929: {
                            if (!((String)object).equals("damage")) return;
                            if (4 != 0) break;
                            return;
                        }
                        case 92570112: {
                            if (!((String)object).equals("aacv3")) return;
                            {}
                            break block16;
                        }
                        case -1362669950: {
                            if (!((String)object).equals("mineplex")) return;
                            {}
                            break block17;
                        }
                        case 99206: {
                            if (!((String)object).equals("dac")) return;
                            {}
                            break block18;
                        }
                    }
                    if (iEntityPlayerSP.getHurtTime() <= 0 || !iEntityPlayerSP.getOnGround()) return;
                    IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
                    iEntityPlayerSP3.setMotionY(iEntityPlayerSP3.getMotionY() + (double)(0.42f * ((Number)this.heightValue.get()).floatValue()));
                    if (-4 <= 0) return;
                    return;
                }
                if (iEntityPlayerSP.getOnGround()) return;
                IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP;
                iEntityPlayerSP4.setMotionY(iEntityPlayerSP4.getMotionY() + 0.059);
                if (-" ".length() < 0) return;
                return;
            }
            if (iEntityPlayerSP.getOnGround()) return;
            IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP;
            iEntityPlayerSP5.setMotionY(iEntityPlayerSP5.getMotionY() + 0.049999);
            if (-" ".length() < 0) return;
            return;
        }
        if (iEntityPlayerSP.getOnGround()) return;
        MovementUtils.strafe(0.35f);
        if ("  ".length() > " ".length()) return;
        return;
    }

    @EventTarget
    public final void onMove(@Nullable MoveEvent moveEvent) {
        String string;
        boolean bl;
        Object object;
        Object object2;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (((Boolean)this.glassValue.get()).booleanValue()) {
            IBlock iBlock;
            object2 = new WBlockPos(iEntityPlayerSP2.getPosX(), iEntityPlayerSP2.getPosY(), iEntityPlayerSP2.getPosZ());
            object = MinecraftInstance.classProvider;
            bl = false;
            Object object3 = MinecraftInstance.mc.getTheWorld();
            if (object3 != null && (object3 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object3).getBlockState((WBlockPos)object2)) != null) {
                iBlock = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object3).getBlock();
                {}
            } else {
                iBlock = null;
            }
            if (!((net.ccbluex.liquidbounce.api.IClassProvider)object).isBlockPane(iBlock)) {
                return;
            }
        }
        if (!iEntityPlayerSP2.getOnGround()) {
            object2 = (String)this.modeValue.get();
            object = "mineplex";
            bl = false;
            Object object4 = object2;
            if (object4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string2 = ((String)object4).toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
            string = string2;
            if (Intrinsics.areEqual(object, string)) {
                double d;
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP2;
                double d2 = iEntityPlayerSP3.getMotionY();
                if (HighJump.lGLhQpTDEPILFoHep(iEntityPlayerSP2.getFallDistance(), 0.0f) == 0) {
                    d = 0.0499;
                    {}
                } else {
                    d = 0.05;
                }
                iEntityPlayerSP3.setMotionY(d2 + d);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        boolean bl;
        Object object;
        Intrinsics.checkParameterIsNotNull(jumpEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) return;
        {}
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (((Boolean)this.glassValue.get()).booleanValue()) {
            IBlock iBlock;
            IBlock iBlock2;
            object = new WBlockPos(iEntityPlayerSP2.getPosX(), iEntityPlayerSP2.getPosY(), iEntityPlayerSP2.getPosZ());
            IClassProvider iClassProvider = MinecraftInstance.classProvider;
            bl = false;
            Object object2 = MinecraftInstance.mc.getTheWorld();
            if (object2 != null && (object2 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object2).getBlockState((WBlockPos)object)) != null) {
                iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object2).getBlock();
                {}
            } else {
                iBlock2 = null;
            }
            if (!iClassProvider.isBlockPane(iBlock = iBlock2)) {
                return;
            }
        }
        object = (String)this.modeValue.get();
        bl = false;
        String string = (String)object;
        if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string2 = string.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
        object = string2;
        switch (((String)object).hashCode()) {
            case -1362669950: {
                if (!((String)object).equals("mineplex")) return;
                if ((0x23 & (0x23 ^ -" ".length())) == (0x3D & (0x3D ^ -" ".length()))) break;
                return;
            }
            case 233102203: {
                if (!((String)object).equals("vanilla")) return;
                jumpEvent.setMotion(jumpEvent.getMotion() * ((Number)this.heightValue.get()).floatValue());
                if (" ".length() <= "   ".length()) return;
                return;
            }
        }
        jumpEvent.setMotion(0.47f);
        if ("  ".length() == "  ".length()) return;
        return;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String)this.modeValue.get();
    }

    private static int lGLhQpTDEPILFoHep(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

