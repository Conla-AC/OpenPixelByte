/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.misc.FallingPlayer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="BugUp", description="Automatically setbacks you after falling a certain distance.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/BugUp;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "detectedLocation", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "indicator", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "lastFound", "", "maxDistanceWithoutGround", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "maxFallDistance", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "prevX", "", "prevY", "prevZ", "onDisable", "", "onRender3D", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "onUpdate", "e", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "LiquidBounce"})
public final class BugUp
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"TeleportBack", "FlyFlag", "OnGroundSpoof", "MotionTeleport-Flag"}, "FlyFlag");
    public final IntegerValue maxFallDistance = new IntegerValue("MaxFallDistance", 10, 2, 255);
    public final FloatValue maxDistanceWithoutGround = new FloatValue("MaxDistanceToSetback", 2.5f, 1.0f, 30.0f);
    public final BoolValue indicator = new BoolValue("Indicator", true);
    public WBlockPos detectedLocation;
    public float lastFound;
    public double prevX;
    public double prevY;
    public double prevZ;

    @Override
    public void onDisable() {
        this.prevX = 0.0;
        this.prevY = 0.0;
        this.prevZ = 0.0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block22: {
            block23: {
                block24: {
                    String string;
                    boolean bl;
                    WBlockPos wBlockPos;
                    Object object;
                    Intrinsics.checkParameterIsNotNull(updateEvent, "e");
                    this.detectedLocation = null;
                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP2 == null) return;
                    {}
                    iEntityPlayerSP = iEntityPlayerSP2;
                    if (iEntityPlayerSP.getOnGround()) {
                        IBlock iBlock;
                        IBlock iBlock2;
                        object = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 1.0, iEntityPlayerSP.getPosZ());
                        IClassProvider iClassProvider = MinecraftInstance.classProvider;
                        boolean bl2 = false;
                        Object object2 = MinecraftInstance.mc.getTheWorld();
                        if (object2 != null && (object2 = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object2).getBlockState((WBlockPos)object)) != null) {
                            iBlock2 = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object2).getBlock();
                            {}
                        } else {
                            iBlock2 = null;
                        }
                        if (!iClassProvider.isBlockAir(iBlock = iBlock2)) {
                            this.prevX = iEntityPlayerSP.getPrevPosX();
                            this.prevY = iEntityPlayerSP.getPrevPosY();
                            this.prevZ = iEntityPlayerSP.getPrevPosZ();
                        }
                    }
                    if (iEntityPlayerSP.getOnGround() || iEntityPlayerSP.isOnLadder() || iEntityPlayerSP.isInWater()) return;
                    object = new FallingPlayer(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ(), iEntityPlayerSP.getMotionX(), iEntityPlayerSP.getMotionY(), iEntityPlayerSP.getMotionZ(), iEntityPlayerSP.getRotationYaw(), iEntityPlayerSP.getMoveStrafing(), iEntityPlayerSP.getMoveForward());
                    FallingPlayer.CollisionResult collisionResult = ((FallingPlayer)object).findCollision(60);
                    if (collisionResult != null) {
                        wBlockPos = collisionResult.getPos();
                        {}
                    } else {
                        wBlockPos = this.detectedLocation = null;
                    }
                    if (this.detectedLocation != null) {
                        double d = iEntityPlayerSP.getPosY();
                        WBlockPos wBlockPos2 = this.detectedLocation;
                        if (wBlockPos2 == null) {
                            Intrinsics.throwNpe();
                        }
                        double d2 = d - (double)wBlockPos2.getY();
                        bl = false;
                        if (BugUp.imhaircHKaAgtzzwzYtO(Math.abs(d2) + (double)iEntityPlayerSP.getFallDistance(), ((Number)this.maxFallDistance.get()).doubleValue()) <= 0) {
                            this.lastFound = iEntityPlayerSP.getFallDistance();
                        }
                    }
                    if (BugUp.zicpDkNbyiNXTHXSigQG(iEntityPlayerSP.getFallDistance() - this.lastFound, ((Number)this.maxDistanceWithoutGround.get()).floatValue()) <= 0) return;
                    String string2 = string = (String)this.modeValue.get();
                    bl = false;
                    String string3 = string2;
                    if (string3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string4 = string3.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
                    string2 = string4;
                    switch (string2) {
                        case "motionteleport-flag": {
                            
                            {}
                            break block22;
                        }
                        case "teleportback": {
                            
                            {break;}
                            
                        }
                        case "ongroundspoof": {
                            
                            {}
                            break block23;
                        }
                        case "flyflag": {
                            
                            {}
                            break block24;
                        }
                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string2.hashCode() == 1873339608 || string2.hashCode() == -198873454 || string2.hashCode() == -1718744413 || string2.hashCode() == -757065121) {
                return;
            }
}
                    iEntityPlayerSP.setPositionAndUpdate(this.prevX, this.prevY, this.prevZ);
                    iEntityPlayerSP.setFallDistance(0.0f);
                    iEntityPlayerSP.setMotionY(0.0);
                    if (-"   ".length() <= 0) return;
                    return;
                }
                IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP;
                iEntityPlayerSP3.setMotionY(iEntityPlayerSP3.getMotionY() + 0.1);
                iEntityPlayerSP.setFallDistance(0.0f);
                if (0 == 0) return;
                return;
            }
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
            if (null == null) return;
            return;
        }
        iEntityPlayerSP.setPositionAndUpdate(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.0, iEntityPlayerSP.getPosZ());
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ(), true));
        iEntityPlayerSP.setMotionY(0.1);
        MovementUtils.strafe$default(0.0f, 1, null);
        iEntityPlayerSP.setFallDistance(0.0f);
        if ((0x2F & (0x2F ^ -" ".length())) == 0) return;
        return;
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block12: {
            block11: {
                Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
                IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP2 != null) {
                    {}
                } else {
                    return;
                }
                iEntityPlayerSP = iEntityPlayerSP2;
                if (this.detectedLocation == null || !((Boolean)this.indicator.get()).booleanValue()) break block11;
                double d = iEntityPlayerSP.getFallDistance();
                double d2 = iEntityPlayerSP.getPosY();
                WBlockPos wBlockPos = this.detectedLocation;
                if (wBlockPos == null) {
                    Intrinsics.throwNpe();
                }
                if (BugUp.sYcPfpWhHqJOEYAALu(d + (d2 - (double)(wBlockPos.getY() + 1)), 3) >= 0) break block12;
            }
            return;
        }
        WBlockPos wBlockPos = this.detectedLocation;
        if (wBlockPos == null) {
            Intrinsics.throwNpe();
        }
        int n = wBlockPos.getX();
        WBlockPos wBlockPos2 = this.detectedLocation;
        if (wBlockPos2 == null) {
            Intrinsics.throwNpe();
        }
        int n2 = wBlockPos2.getY();
        WBlockPos wBlockPos3 = this.detectedLocation;
        if (wBlockPos3 == null) {
            Intrinsics.throwNpe();
        }
        int n3 = wBlockPos3.getZ();
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(2.0f);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        RenderUtils.glColor(new Color(255, 0, 0, 90));
        RenderUtils.drawFilledBox(MinecraftInstance.classProvider.createAxisAlignedBB((double)n - iRenderManager.getRenderPosX(), (double)(n2 + 1) - iRenderManager.getRenderPosY(), (double)n3 - iRenderManager.getRenderPosZ(), (double)n - iRenderManager.getRenderPosX() + 1.0, (double)n2 + 1.2 - iRenderManager.getRenderPosY(), (double)n3 - iRenderManager.getRenderPosZ() + 1.0));
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable(3042);
        double d = (double)iEntityPlayerSP.getFallDistance() + (iEntityPlayerSP.getPosY() - ((double)n2 + 0.5));
        boolean bl = false;
        int n4 = (int)Math.floor(d);
        int n5 = 0;
        int n6 = n4 - 3;
        StringBuilder stringBuilder = new StringBuilder().append(n4).append("m (~");
        bl = false;
        int n7 = Math.max(n5, n6);
        RenderUtils.renderNameTag(stringBuilder.append(n7).append(" damage)").toString(), (double)n + 0.5, (double)n2 + 1.7, (double)n3 + 0.5);
        MinecraftInstance.classProvider.getGlStateManager().resetColor();
    }

    private static int zicpDkNbyiNXTHXSigQG(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int imhaircHKaAgtzzwzYtO(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int sYcPfpWhHqJOEYAALu(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

