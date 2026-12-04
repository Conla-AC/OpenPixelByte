/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.WallClimb;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="WallClimb", description="Allows you to climb up walls like a spider.", category=ModuleCategory.MOVEMENT)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0015H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/movement/WallClimb;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "checkerClimbMotionValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "clipMode", "Lnet/ccbluex/liquidbounce/value/ListValue;", "glitch", "", "modeValue", "waited", "", "onBlockBB", "", "event", "Lnet/ccbluex/liquidbounce/event/BlockBBEvent;", "onMove", "Lnet/ccbluex/liquidbounce/event/MoveEvent;", "onPacket", "Lnet/ccbluex/liquidbounce/event/PacketEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/MotionEvent;", "LiquidBounce"})
public final class WallClimb
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Simple", "CheckerClimb", "Clip", "AAC3.3.12", "AACGlide"}, "Simple");
    public final ListValue clipMode = new ListValue("ClipMode", new String[]{"Jump", "Fast"}, "Fast");
    public final FloatValue checkerClimbMotionValue = new FloatValue("CheckerClimbMotion", 0.0f, 0.0f, 1.0f);
    public boolean glitch;
    public int waited;

    @EventTarget
    public final void onMove(@NotNull MoveEvent moveEvent) {
        Intrinsics.checkParameterIsNotNull(moveEvent, "event");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (!iEntityPlayerSP2.isCollidedHorizontally() || iEntityPlayerSP2.isOnLadder() || iEntityPlayerSP2.isInWater() || iEntityPlayerSP2.isInLava()) {
            return;
        }
        if (StringsKt.equals("simple", (String)this.modeValue.get(), true)) {
            moveEvent.setY(0.2);
            iEntityPlayerSP2.setMotionY(0.0);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull MotionEvent motionEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block26: {
            int n;
            block24: {
                block25: {
                    Intrinsics.checkParameterIsNotNull(motionEvent, "event");
                    iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (motionEvent.getEventState() != EventState.POST || iEntityPlayerSP == null) {
                        return;
                    }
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
                        case "aac3.3.12": {
                            
                            {}
                            break block24;
                        }
                        case "checkerclimb": {
                            
                            {}
                            break block25;
                        }
                        case "clip": {
                            
                            {break;}
                            
                        }
                        case "aacglide": {
                            
                            {}
                            break block26;
                        }
                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string.hashCode() == 1492139162 || string.hashCode() == 1076723744 || string.hashCode() == 3056464 || string.hashCode() == 375151938) {
                return;
            }
}
                    if (WallClimb.kNfKzTFKjyTd(iEntityPlayerSP.getMotionY(), 0.0) < 0) {
                        this.glitch = true;
                    }
                    if (!iEntityPlayerSP.isCollidedHorizontally()) return;
                    String string4 = (String)this.clipMode.get();
                    boolean bl = false;
                    String string5 = string4;
                    if (string5 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string6 = string5.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string6, "(this as java.lang.String).toLowerCase()");
                    string4 = string6;
                    switch (string4) {
                        case "fast": {
                            
                            {break;}
                            
                        }
                        case "jump": {
                            if (!iEntityPlayerSP.getOnGround()) return;
                            iEntityPlayerSP.jump();
                            {return;}
                            
                        }
                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string4.hashCode() == 3135580 || string4.hashCode() == 3273774) {
                return;
            }
}
                    if (iEntityPlayerSP.getOnGround()) {
                        iEntityPlayerSP.setMotionY(0.42);
                        if (-" ".length() != " ".length()) return;
                        return;
                    }
                    if (WallClimb.kNfKzTFKjyTd(iEntityPlayerSP.getMotionY(), 0.0) >= 0) return;
                    iEntityPlayerSP.setMotionY(-0.3);
                    if (null == null) return;
                    return;
                }
                n = BlockUtils.collideBlockIntersects(iEntityPlayerSP.getEntityBoundingBox(), net.ccbluex.liquidbounce.features.module.modules.movement.WallClimb$onUpdate$Recovered1.INSTANCE) ? 1 : 0;
                float f = ((Number)this.checkerClimbMotionValue.get()).floatValue();
                if (n == 0 || WallClimb.ldcrRpYoyfFt(f, 0.0f) == 0) return;
                iEntityPlayerSP.setMotionY(f);
                if ("  ".length() >= " ".length()) return;
                return;
            }
            if (iEntityPlayerSP.isCollidedHorizontally() && !iEntityPlayerSP.isOnLadder()) {
                n = this.waited;
                this.waited = n + 1;
                if (this.waited == 1) {
                    iEntityPlayerSP.setMotionY(0.43);
                }
                if (this.waited == 12) {
                    iEntityPlayerSP.setMotionY(0.43);
                }
                if (this.waited == 23) {
                    iEntityPlayerSP.setMotionY(0.43);
                }
                if (this.waited == 29) {
                    iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.5, iEntityPlayerSP.getPosZ());
                }
                if (this.waited < 30) return;
                this.waited = 0;
                if ("   ".length() >= 0) return;
                return;
            }
            if (!iEntityPlayerSP.getOnGround()) return;
            this.waited = 0;
            if ("   ".length() == "   ".length()) return;
            return;
        }
        if (!iEntityPlayerSP.isCollidedHorizontally() || iEntityPlayerSP.isOnLadder()) {
            return;
        }
        iEntityPlayerSP.setMotionY(-0.19);
        if ((0x4F & (0x4F ^ -" ".length())) <= 4) return;
        return;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "event");
        if (MinecraftInstance.classProvider.isCPacketPlayer(packetEvent.getPacket())) {
            ICPacketPlayer iCPacketPlayer = packetEvent.getPacket().asCPacketPlayer();
            if (this.glitch) {
                float f = (float)MovementUtils.getDirection();
                double d = iCPacketPlayer.getX();
                ICPacketPlayer iCPacketPlayer2 = iCPacketPlayer;
                boolean bl = false;
                float f2 = (float)Math.sin(f);
                iCPacketPlayer2.setX(d - (double)f2 * 1.0E-8);
                d = iCPacketPlayer.getZ();
                iCPacketPlayer2 = iCPacketPlayer;
                bl = false;
                f2 = (float)Math.cos(f);
                iCPacketPlayer2.setZ(d + (double)f2 * 1.0E-8);
                this.glitch = false;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onBlockBB(@NotNull BlockBBEvent blockBBEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block7: {
            String string;
            Intrinsics.checkParameterIsNotNull(blockBBEvent, "event");
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) return;
            {}
            iEntityPlayerSP = iEntityPlayerSP2;
            String string2 = string = (String)this.modeValue.get();
            boolean bl = false;
            String string3 = string2;
            if (string3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string4 = string3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
            string2 = string4;
            switch (string2) {
                case "checkerclimb": {
                    
                    {break;}
                    
                }
                case "clip": {
                    
                    {}
                    break block7;
                }
            
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string2.hashCode() == 1076723744 || string2.hashCode() == 3056464) {
                return;
            }
}
            if (WallClimb.mmVtJLbEUufHgi(blockBBEvent.getY(), iEntityPlayerSP.getPosY()) <= 0) return;
            blockBBEvent.setBoundingBox(null);
            if ((0x62 & (0x62 ^ -" ".length())) <= (0xA & (0xA ^ -" ".length()))) return;
            return;
        }
        if (blockBBEvent.getBlock() == null || MinecraftInstance.mc.getThePlayer() == null || !MinecraftInstance.classProvider.isBlockAir(blockBBEvent.getBlock()) || WallClimb.indminnoNUBn(blockBBEvent.getY(), iEntityPlayerSP.getPosY()) >= 0 || !iEntityPlayerSP.isCollidedHorizontally() || iEntityPlayerSP.isOnLadder() || iEntityPlayerSP.isInWater() || iEntityPlayerSP.isInLava()) return;
        blockBBEvent.setBoundingBox(MinecraftInstance.classProvider.createAxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).offset(iEntityPlayerSP.getPosX(), (double)((int)iEntityPlayerSP.getPosY()) - 1.0, iEntityPlayerSP.getPosZ()));
        if (-" ".length() <= " ".length()) return;
        return;
    }

    private static int ldcrRpYoyfFt(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int kNfKzTFKjyTd(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int mmVtJLbEUufHgi(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int indminnoNUBn(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

