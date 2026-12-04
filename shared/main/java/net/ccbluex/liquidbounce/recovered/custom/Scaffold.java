/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketHeldItemChange;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.movement.Speed;
import net.ccbluex.liquidbounce.features.module.modules.world.Timer;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.PlaceRotation;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.block.PlaceInfo;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.utils.timer.TickTimer;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="Scaffold", description="\u81ea\u52a8\u5728\u4f60\u811a\u4e0b\u653e\u7f6e\u65b9\u5757", category=ModuleCategory.WORLD, keyBind=34)
public class Scaffold
extends Module {
    public final ListValue modeValue = new ListValue("Mode", new String[]{"Normal", "Rewinside", "Expand"}, "Normal");
    public final IntegerValue maxDelayValue = new IntegerValue("MaxDelay", 0, 0, 1000){

        @Override
        public void onChanged(Integer n, Integer n2) {
            int n3 = (Integer)Scaffold.this.minDelayValue.get();
            if (n3 > n2) {
                this.set(n3);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final IntegerValue minDelayValue = new IntegerValue("MinDelay", 0, 0, 1000){

        @Override
        public void onChanged(Integer n, Integer n2) {
            int n3 = (Integer)Scaffold.this.maxDelayValue.get();
            if (n3 < n2) {
                this.set(n3);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final BoolValue placeableDelay = new BoolValue("PlaceableDelay", false);
    public final ListValue autoBlockValue = new ListValue("AutoBlock", new String[]{"Off", "Spoof", "Pick", "Switch"}, "Spoof");
    public final BoolValue sprintValue = new BoolValue("Sprint", true);
    public final BoolValue swingValue = new BoolValue("Swing", true);
    public final BoolValue searchValue = new BoolValue("Search", true);
    public final BoolValue downValue = new BoolValue("Down", true);
    public final BoolValue picker = new BoolValue("Picker", false);
    public final ListValue placeModeValue = new ListValue("PlaceTiming", new String[]{"Pre", "Post"}, "Post");
    public final ListValue eagleValue = new ListValue("Eagle", new String[]{"Normal", "EdgeDistance", "Silent", "Off"}, "Off");
    public final IntegerValue blocksToEagleValue = new IntegerValue("BlocksToEagle", 0, 0, 10);
    public final FloatValue edgeDistanceValue = new FloatValue("EagleEdgeDistance", 0.2f, 0.0f, 0.5f);
    public final IntegerValue expandLengthValue = new IntegerValue("ExpandLength", 5, 1, 6);
    public final BoolValue rotationStrafeValue = new BoolValue("RotationStrafe", false);
    public final ListValue rotationModeValue = new ListValue("RotationMode", new String[]{"Normal", "Static", "StaticPitch", "StaticYaw", "Off"}, "Normal");
    public final BoolValue silentRotation = new BoolValue("SilentRotation", true);
    public final BoolValue keepRotationValue = new BoolValue("KeepRotation", false);
    public final IntegerValue keepLengthValue = new IntegerValue("KeepRotationLength", 0, 0, 20);
    public final FloatValue staticPitchValue = new FloatValue("StaticPitchOffset", 86.0f, 70.0f, 90.0f);
    public final FloatValue staticYawOffsetValue = new FloatValue("StaticYawOffset", 0.0f, 0.0f, 90.0f);
    public final FloatValue xzRangeValue = new FloatValue("xzRange", 0.8f, 0.1f, 1.0f);
    public final FloatValue yRangeValue = new FloatValue("yRange", 0.8f, 0.1f, 1.0f);
    public final IntegerValue searchAccuracyValue = new IntegerValue("SearchAccuracy", 8, 1, 24){

        @Override
        public void onChanged(Integer n, Integer n2) {
            if (this.getMaximum() < n2) {
                this.set(this.getMaximum());
                {}
            } else if (this.getMinimum() > n2) {
                this.set(this.getMinimum());
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final FloatValue maxTurnSpeedValue = new FloatValue("MaxTurnSpeed", 180.0f, 1.0f, 180.0f){

        @Override
        public void onChanged(Float f, Float f2) {
            float f3 = ((Float)Scaffold.this.minTurnSpeedValue.get()).floatValue();
            if (eBpmZqHdPFd(f3, f2.floatValue()) > 0) {
                this.set(Float.valueOf(f3));
            }
            if (MglGTzLJHoBKrMudcGR(this.getMaximum(), f2.floatValue()) < 0) {
                this.set(Float.valueOf(this.getMaximum()));
                {}
            } else if (eBpmZqHdPFd(this.getMinimum(), f2.floatValue()) > 0) {
                this.set(Float.valueOf(this.getMinimum()));
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Float)object, (Float)object2);
        }

        

        
    };
    public final FloatValue minTurnSpeedValue = new FloatValue("MinTurnSpeed", 180.0f, 1.0f, 180.0f){

        @Override
        public void onChanged(Float f, Float f2) {
            float f3 = ((Float)Scaffold.this.maxTurnSpeedValue.get()).floatValue();
            if (KduVOpGGEQBPPH(f3, f2.floatValue()) < 0) {
                this.set(Float.valueOf(f3));
            }
            if (KduVOpGGEQBPPH(this.getMaximum(), f2.floatValue()) < 0) {
                this.set(Float.valueOf(this.getMaximum()));
                {}
            } else if (AUbakbIkgKTra(this.getMinimum(), f2.floatValue()) > 0) {
                this.set(Float.valueOf(this.getMinimum()));
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Float)object, (Float)object2);
        }

        

        
    };
    public final BoolValue zitterValue = new BoolValue("Zitter", false);
    public final ListValue zitterModeValue = new ListValue("ZitterMode", new String[]{"Teleport", "Smooth"}, "Teleport");
    public final FloatValue zitterSpeed = new FloatValue("ZitterSpeed", 0.13f, 0.1f, 0.3f);
    public final FloatValue zitterStrength = new FloatValue("ZitterStrength", 0.072f, 0.05f, 0.2f);
    public final FloatValue timerValue = new FloatValue("Timer", 1.0f, 0.1f, 10.0f);
    public final FloatValue speedModifierValue = new FloatValue("SpeedModifier", 1.0f, 0.0f, 2.0f);
    public final BoolValue slowValue = new BoolValue("Slow", false){

        @Override
        public void onChanged(Boolean bl, Boolean bl2) {
            if (bl2.booleanValue()) {
                Scaffold.this.sprintValue.set(false);
            }
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Boolean)object, (Boolean)object2);
        }
    };
    public final FloatValue slowSpeed = new FloatValue("SlowSpeed", 0.6f, 0.2f, 0.8f);
    public long lastMS = 0L;
    public float progress = 0.0f;
    public final BoolValue sameYValue = new BoolValue("SameY", false);
    public final BoolValue smartSpeedValue = new BoolValue("SmartSpeed", false);
    public final BoolValue autoJumpValue = new BoolValue("AutoJump", false);
    public final BoolValue safeWalkValue = new BoolValue("SafeWalk", true);
    public final BoolValue airSafeValue = new BoolValue("AirSafe", false);
    public final BoolValue counterDisplayValue = new BoolValue("Counter", true);
    public final BoolValue markValue = new BoolValue("Mark", false);
    public final BoolValue autoTimer = new BoolValue("AutoTimer", false);
    public PlaceInfo targetPlace;
    public int launchY;
    public TickTimer lockRotationTimer = new TickTimer();
    public Rotation lockRotation;
    public Rotation limitedRotation;
    public boolean facesBlock = false;
    public int slot;
    public boolean zitterDirection;
    public final MSTimer delayTimer = new MSTimer();
    public final MSTimer zitterTimer = new MSTimer();
    public long delay;
    public int placedBlocksWithoutEagle = 0;
    public boolean eagleSneaking;
    public boolean shouldGoDown = false;

    @Override
    public void onEnable() {
        if (mc.getThePlayer() == null) {
            return;
        }
        if (((Boolean)this.autoTimer.get()).booleanValue()) {
            Timer timer = (Timer)LiquidBounce.INSTANCE.getModuleManager().getModule(Timer.class);
            timer.setState(true);
        }
        this.progress = 0.0f;
        this.launchY = (int)mc.getThePlayer().getPosY();
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        boolean bl;
        this.getBestBlocks();
        mc.getTimer().setTimerSpeed(((Float)this.timerValue.get()).floatValue());
        if (((Boolean)this.downValue.get()).booleanValue() && !((Boolean)this.sameYValue.get()).booleanValue() && mc.getGameSettings().getKeyBindSneak().isKeyDown() && this.getBlocksAmount() > 1) {
            bl = true;
            {}
        } else {
            bl = this.shouldGoDown = false;
        }
        if (this.shouldGoDown) {
            mc.getGameSettings().getKeyBindSneak().setPressed(false);
        }
        if (((Boolean)this.slowValue.get()).booleanValue()) {
            mc.getThePlayer().setMotionX(mc.getThePlayer().getMotionX() * (double)((Float)this.slowSpeed.get()).floatValue());
            mc.getThePlayer().setMotionZ(mc.getThePlayer().getMotionZ() * (double)((Float)this.slowSpeed.get()).floatValue());
        }
        if (((Boolean)this.sprintValue.get()).booleanValue()) {
            if (!mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindSprint())) {
                mc.getGameSettings().getKeyBindSprint().setPressed(false);
            }
            if (mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindSprint())) {
                mc.getGameSettings().getKeyBindSprint().setPressed(true);
            }
            if (mc.getGameSettings().getKeyBindSprint().isKeyDown()) {
                mc.getThePlayer().setSprinting(true);
            }
            if (!mc.getGameSettings().getKeyBindSprint().isKeyDown()) {
                mc.getThePlayer().setSprinting(false);
            }
        }
        if (mc.getThePlayer().getOnGround()) {
            double d;
            String string = (String)this.modeValue.get();
            if (string.equalsIgnoreCase("Rewinside")) {
                MovementUtils.strafe(0.2f);
                mc.getThePlayer().setMotionY(0.0);
            }
            if (((Boolean)this.zitterValue.get()).booleanValue() && ((String)this.zitterModeValue.get()).equalsIgnoreCase("smooth")) {
                if (!mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindRight())) {
                    mc.getGameSettings().getKeyBindRight().setPressed(false);
                }
                if (!mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindLeft())) {
                    mc.getGameSettings().getKeyBindLeft().setPressed(false);
                }
                if (this.zitterTimer.hasTimePassed(100L)) {
                    boolean bl2;
                    if (!this.zitterDirection) {
                        bl2 = true;
                        {}
                    } else {
                        bl2 = false;
                    }
                    this.zitterDirection = bl2;
                    this.zitterTimer.reset();
                }
                if (this.zitterDirection) {
                    mc.getGameSettings().getKeyBindRight().setPressed(true);
                    mc.getGameSettings().getKeyBindLeft().setPressed(false);
                    {}
                } else {
                    mc.getGameSettings().getKeyBindRight().setPressed(false);
                    mc.getGameSettings().getKeyBindLeft().setPressed(true);
                }
            }
            if (!((String)this.eagleValue.get()).equalsIgnoreCase("Off") && !this.shouldGoDown) {
                boolean bl3;
                d = 0.5;
                if (((String)this.eagleValue.get()).equalsIgnoreCase("EdgeDistance") && !this.shouldGoDown) {
                    block6: for (int edgeIndex = 0; edgeIndex < 4; edgeIndex++) {
                        switch (edgeIndex) {
                            case 0: {
                                double d2;
                                double d3;
                                double d4 = mc.getThePlayer().getPosX() - 1.0;
                                double d5 = mc.getThePlayer().getPosY();
                                if (Scaffold.jrzprltkqfmMVaCHrmF(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                                    d3 = 0.0;
                                    {}
                                } else {
                                    d3 = 1.0;
                                }
                                WBlockPos wBlockPos = new WBlockPos(d4, d5 - d3, mc.getThePlayer().getPosZ());
                                PlaceInfo placeInfo = PlaceInfo.get(wBlockPos);
                                if (BlockUtils.isReplaceable(wBlockPos) && placeInfo != null) {
                                    d2 = mc.getThePlayer().getPosX() - (double)wBlockPos.getX();
                                    if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, 0.0) < 0) {
                                        d2 *= -1.0;
                                    }
                                    if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, d) < 0) {
                                        d = d2;
                                    }
                                }
                            }
                            case 1: {
                                double d6;
                                double d2;
                                double d7 = mc.getThePlayer().getPosX() + 1.0;
                                double d8 = mc.getThePlayer().getPosY();
                                if (Scaffold.jrzprltkqfmMVaCHrmF(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                                    d6 = 0.0;
                                    {}
                                } else {
                                    d6 = 1.0;
                                }
                                WBlockPos wBlockPos = new WBlockPos(d7, d8 - d6, mc.getThePlayer().getPosZ());
                                PlaceInfo placeInfo = PlaceInfo.get(wBlockPos);
                                if (BlockUtils.isReplaceable(wBlockPos) && placeInfo != null) {
                                    d2 = mc.getThePlayer().getPosX() - (double)wBlockPos.getX();
                                    if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, 0.0) < 0) {
                                        d2 *= -1.0;
                                    }
                                    if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, d) < 0) {
                                        d = d2;
                                    }
                                }
                            }
                            case 2: {
                                double d9;
                                double d2;
                                double d10 = mc.getThePlayer().getPosX();
                                double d11 = mc.getThePlayer().getPosY();
                                if (Scaffold.jrzprltkqfmMVaCHrmF(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                                    d9 = 0.0;
                                    {}
                                } else {
                                    d9 = 1.0;
                                }
                                WBlockPos wBlockPos = new WBlockPos(d10, d11 - d9, mc.getThePlayer().getPosZ() - 1.0);
                                PlaceInfo placeInfo = PlaceInfo.get(wBlockPos);
                                if (BlockUtils.isReplaceable(wBlockPos) && placeInfo != null) {
                                    d2 = mc.getThePlayer().getPosZ() - (double)wBlockPos.getZ();
                                    if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, 0.0) < 0) {
                                        d2 *= -1.0;
                                    }
                                    if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, d) < 0) {
                                        d = d2;
                                    }
                                }
                            }
                            case 3: {
                                double d12;
                                double d13 = mc.getThePlayer().getPosX();
                                double d14 = mc.getThePlayer().getPosY();
                                if (Scaffold.jrzprltkqfmMVaCHrmF(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                                    d12 = 0.0;
                                    {}
                                } else {
                                    d12 = 1.0;
                                }
                                WBlockPos wBlockPos = new WBlockPos(d13, d14 - d12, mc.getThePlayer().getPosZ() + 1.0);
                                PlaceInfo placeInfo = PlaceInfo.get(wBlockPos);
                                if (!BlockUtils.isReplaceable(wBlockPos) || placeInfo == null) continue block6;
                                double d2 = mc.getThePlayer().getPosZ() - (double)wBlockPos.getZ();
                                if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, 0.0) < 0) {
                                    d2 *= -1.0;
                                }
                                if (Scaffold.nlpWsnCxUZOc(d2 -= 0.5, d) >= 0) continue block6;
                                d = d2;
                            }
                        }
                        if (4 >= 0) continue;
                        return;
                    }
                }
                if (this.placedBlocksWithoutEagle >= (Integer)this.blocksToEagleValue.get()) {
                    boolean bl4;
                    if (mc.getTheWorld().getBlockState(new WBlockPos(mc.getThePlayer().getPosX(), mc.getThePlayer().getPosY() - 1.0, mc.getThePlayer().getPosZ())).getBlock().equals(classProvider.getBlockEnum(BlockType.AIR)) || Scaffold.nlpWsnCxUZOc(d, ((Float)this.edgeDistanceValue.get()).floatValue()) < 0 && ((String)this.eagleValue.get()).equalsIgnoreCase("EdgeDistance")) {
                        bl4 = bl3 = true;
                        {}
                    } else {
                        bl4 = bl3 = false;
                    }
                    if (((String)this.eagleValue.get()).equalsIgnoreCase("Silent") && !this.shouldGoDown) {
                        if (this.eagleSneaking != bl3) {
                            ICPacketEntityAction.WAction wAction;
                            IINetHandlerPlayClient iINetHandlerPlayClient = mc.getNetHandler();
                            IEntityPlayerSP iEntityPlayerSP = mc.getThePlayer();
                            if (bl3) {
                                wAction = ICPacketEntityAction.WAction.START_SNEAKING;
                                {}
                            } else {
                                wAction = ICPacketEntityAction.WAction.STOP_SNEAKING;
                            }
                            iINetHandlerPlayClient.addToSendQueue(classProvider.createCPacketEntityAction(iEntityPlayerSP, wAction));
                        }
                        this.eagleSneaking = bl3;
                        {}
                    } else {
                        mc.getGameSettings().getKeyBindSneak().setPressed(bl3);
                    }
                    this.placedBlocksWithoutEagle = 0;
                    {}
                } else {
                    ++this.placedBlocksWithoutEagle;
                }
            }
            if (((Boolean)this.zitterValue.get()).booleanValue() && ((String)this.zitterModeValue.get()).equalsIgnoreCase("teleport")) {
                boolean bl5;
                double d15;
                MovementUtils.strafe(((Float)this.zitterSpeed.get()).floatValue());
                double d16 = mc.getThePlayer().getRotationYaw();
                if (this.zitterDirection) {
                    d15 = 90.0;
                    {}
                } else {
                    d15 = -90.0;
                }
                d = Math.toRadians(d16 + d15);
                mc.getThePlayer().setMotionX(mc.getThePlayer().getMotionX() - Math.sin(d) * (double)((Float)this.zitterStrength.get()).floatValue());
                mc.getThePlayer().setMotionZ(mc.getThePlayer().getMotionZ() + Math.cos(d) * (double)((Float)this.zitterStrength.get()).floatValue());
                if (!this.zitterDirection) {
                    bl5 = true;
                    {}
                } else {
                    bl5 = this.zitterDirection = false;
                }
            }
        }
        if (this.shouldGoDown) {
            this.launchY = (int)mc.getThePlayer().getPosY() - 1;
            {}
        } else if (!((Boolean)this.sameYValue.get()).booleanValue()) {
            mc.getThePlayer().jump();
        }
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        if (mc.getThePlayer() == null) {
            return;
        }
        IPacket iPacket = packetEvent.getPacket();
        if (classProvider.isCPacketHeldItemChange(iPacket)) {
            ICPacketHeldItemChange iCPacketHeldItemChange = iPacket.asCPacketHeldItemChange();
            this.slot = iCPacketHeldItemChange.getSlotId();
        }
    }

    @EventTarget
    public void onStrafe(StrafeEvent strafeEvent) {
        if (!((Boolean)this.rotationStrafeValue.get()).booleanValue()) {
            return;
        }
        RotationUtils.serverRotation.applyStrafeToPlayer(strafeEvent);
        strafeEvent.cancelEvent();
    }

    @EventTarget
    public void onMotion(MotionEvent motionEvent) {
        EventState eventState = motionEvent.getEventState();
        if (!((String)this.rotationModeValue.get()).equalsIgnoreCase("Off") && ((Boolean)this.keepRotationValue.get()).booleanValue() && this.lockRotation != null) {
            this.setRotation(this.lockRotation);
        }
        if ((this.facesBlock || ((String)this.rotationModeValue.get()).equalsIgnoreCase("Off")) && ((String)this.placeModeValue.get()).equalsIgnoreCase(eventState.getStateName())) {
            this.place();
        }
        if (eventState == EventState.PRE) {
            this.update();
        }
        if (this.targetPlace == null && ((Boolean)this.placeableDelay.get()).booleanValue()) {
            this.delayTimer.reset();
        }
    }

    public void update() {
        block9: {
            block10: {
                boolean bl;
                block8: {
                    boolean bl2;
                    if (mc.getThePlayer().getHeldItem() != null && classProvider.isItemBlock(mc.getThePlayer().getHeldItem().getItem())) {
                        bl2 = bl = true;
                        {}
                    } else {
                        bl2 = bl = false;
                    }
                    if (((String)this.autoBlockValue.get()).equalsIgnoreCase("Off")) break block8;
                    if (InventoryUtils.findAutoBlockBlock() != -1 || bl) break block9;
                    {}
                    break block10;
                }
                if (bl) break block9;
            }
            return;
        }
        this.findBlock(((String)this.modeValue.get()).equalsIgnoreCase("expand"));
    }

    public void setRotation(Rotation rotation, int n) {
        if (((Boolean)this.silentRotation.get()).booleanValue()) {
            RotationUtils.setTargetRotation(rotation, n);
            {}
        } else {
            mc.getThePlayer().setRotationYaw(rotation.getYaw());
            mc.getThePlayer().setRotationPitch(rotation.getPitch());
        }
    }

    public void setRotation(Rotation rotation) {
        this.setRotation(rotation, 0);
    }

    public void findBlock(boolean bl) {
        WBlockPos wBlockPos;
        block41: {
            block42: {
                boolean bl2;
                WBlockPos wBlockPos2;
                if (this.shouldGoDown) {
                    if (Scaffold.waZmuMqcblPxuSIC(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                        wBlockPos2 = new WBlockPos(mc.getThePlayer().getPosX(), mc.getThePlayer().getPosY() - 0.6, mc.getThePlayer().getPosZ());
                        {}
                    } else {
                        wBlockPos2 = new WBlockPos(mc.getThePlayer().getPosX(), mc.getThePlayer().getPosY() - 0.6, mc.getThePlayer().getPosZ()).down();
                        {}
                    }
                } else if (((Boolean)this.sameYValue.get()).booleanValue() || (((Boolean)this.autoJumpValue.get()).booleanValue() || ((Boolean)this.smartSpeedValue.get()).booleanValue() && LiquidBounce.moduleManager.getModule(Speed.class).getState()) && !mc.getGameSettings().getKeyBindJump().isKeyDown() && Scaffold.OtJBneMHOIj(this.launchY, mc.getThePlayer().getPosY()) <= 0) {
                    wBlockPos2 = new WBlockPos(mc.getThePlayer().getPosX(), (double)(this.launchY - 1), mc.getThePlayer().getPosZ());
                    {}
                } else if (Scaffold.waZmuMqcblPxuSIC(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                    wBlockPos2 = new WBlockPos(mc.getThePlayer());
                    {}
                } else {
                    wBlockPos2 = wBlockPos = new WBlockPos(mc.getThePlayer().getPosX(), mc.getThePlayer().getPosY(), mc.getThePlayer().getPosZ()).down();
                }
                wBlockPos = wBlockPos2;
                if (bl) break block41;
                if (!BlockUtils.isReplaceable(wBlockPos)) break block42;
                if (!this.shouldGoDown) {
                    bl2 = true;
                    {}
                } else {
                    bl2 = false;
                }
                if (!this.search(wBlockPos, bl2)) break block41;
            }
            return;
        }
        if (bl) {
            for (int i = 0; i < (Integer)this.expandLengthValue.get(); ++i) {
                int n;
                int n2;
                if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.WEST))) {
                    n2 = -i;
                    {}
                } else if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.EAST))) {
                    n2 = i;
                    {}
                } else {
                    n2 = 0;
                }
                if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.NORTH))) {
                    n = -i;
                    {}
                } else if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.SOUTH))) {
                    n = i;
                    {}
                } else {
                    n = 0;
                }
                if (!this.search(wBlockPos.add(n2, 0, n), false)) continue;
                return;
            }
            {}
        } else if (((Boolean)this.searchValue.get()).booleanValue()) {
            for (int i = -1; i <= 1; ++i) {
                for (int j = -1; j <= 1; ++j) {
                    boolean bl3;
                    WBlockPos wBlockPos3 = wBlockPos.add(i, 0, j);
                    if (!this.shouldGoDown) {
                        bl3 = true;
                        {}
                    } else {
                        bl3 = false;
                    }
                    if (!this.search(wBlockPos3, bl3)) continue;
                    return;
                }
                if (" ".length() != 0) continue;
                return;
            }
        }
    }

    public void place() {
        if (this.targetPlace == null) {
            if (((Boolean)this.placeableDelay.get()).booleanValue()) {
                this.delayTimer.reset();
            }
            return;
        }
        if (!this.delayTimer.hasTimePassed(this.delay) || ((Boolean)this.sameYValue.get()).booleanValue() && this.launchY - 1 != (int)this.targetPlace.getVec3().getYCoord()) {
            return;
        }
        int n = -1;
        IItemStack iItemStack = mc.getThePlayer().getHeldItem();
        if (iItemStack == null || !classProvider.isItemBlock(iItemStack.getItem()) || classProvider.isBlockBush(iItemStack.getItem().asItemBlock().getBlock()) || mc.getThePlayer().getHeldItem().getStackSize() <= 0) {
            if (((String)this.autoBlockValue.get()).equalsIgnoreCase("Off")) {
                return;
            }
            n = InventoryUtils.findAutoBlockBlock();
            if (n == -1) {
                return;
            }
            if (((String)this.autoBlockValue.get()).equalsIgnoreCase("Pick")) {
                mc.getNetHandler().addToSendQueue(classProvider.createCPacketHeldItemChange(n - 36));
            }
            mc.getPlayerController().updateController();
            if (((String)this.autoBlockValue.get()).equalsIgnoreCase("Spoof")) {
                if (n - 36 != this.slot) {
                    mc.getNetHandler().addToSendQueue(classProvider.createCPacketHeldItemChange(n - 36));
                    {}
                }
            } else if (((String)this.autoBlockValue.get()).equalsIgnoreCase("Switch")) {
                mc.getThePlayer().getInventory().setCurrentItem(n - 36);
                mc.getPlayerController().updateController();
                {}
            } else {
                mc.getThePlayer().getInventory().setCurrentItem(n - 36);
                mc.getPlayerController().updateController();
            }
            iItemStack = mc.getThePlayer().getInventoryContainer().getSlot(n).getStack();
        }
        if (mc.getPlayerController().onPlayerRightClick(mc.getThePlayer(), mc.getTheWorld(), iItemStack, this.targetPlace.getBlockPos(), this.targetPlace.getEnumFacing(), this.targetPlace.getVec3())) {
            this.delayTimer.reset();
            this.delay = TimeUtils.randomDelay((Integer)this.minDelayValue.get(), (Integer)this.maxDelayValue.get());
            if (mc.getThePlayer().getOnGround()) {
                float f = ((Float)this.speedModifierValue.get()).floatValue();
                mc.getThePlayer().setMotionX(mc.getThePlayer().getMotionX() * (double)f);
                mc.getThePlayer().setMotionZ(mc.getThePlayer().getMotionZ() * (double)f);
            }
            if (((Boolean)this.swingValue.get()).booleanValue()) {
                mc.getThePlayer().swingItem();
                {}
            } else {
                mc.getNetHandler().addToSendQueue(classProvider.createCPacketAnimation());
            }
        }
        this.targetPlace = null;
    }

    @Override
    public void onDisable() {
        if (mc.getThePlayer() == null) {
            return;
        }
        if (!mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindSneak())) {
            mc.getGameSettings().getKeyBindSneak().setPressed(false);
            if (this.eagleSneaking) {
                mc.getNetHandler().addToSendQueue(classProvider.createCPacketEntityAction(mc.getThePlayer(), ICPacketEntityAction.WAction.STOP_SNEAKING));
            }
        }
        if (!mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindRight())) {
            mc.getGameSettings().getKeyBindRight().setPressed(false);
        }
        if (!mc.getGameSettings().isKeyDown(mc.getGameSettings().getKeyBindLeft())) {
            mc.getGameSettings().getKeyBindLeft().setPressed(false);
        }
        if (((Boolean)this.autoTimer.get()).booleanValue()) {
            Timer timer = (Timer)LiquidBounce.INSTANCE.getModuleManager().getModule(Timer.class);
            timer.setState(false);
        }
        this.lockRotation = null;
        this.limitedRotation = null;
        this.facesBlock = false;
        mc.getTimer().setTimerSpeed(1.0f);
        this.shouldGoDown = false;
        if (this.slot != mc.getThePlayer().getInventory().getCurrentItem()) {
            mc.getNetHandler().addToSendQueue(classProvider.createCPacketHeldItemChange(mc.getThePlayer().getInventory().getCurrentItem()));
        }
    }

    @EventTarget
    public void onMove(MoveEvent moveEvent) {
        if (!((Boolean)this.safeWalkValue.get()).booleanValue() || this.shouldGoDown) {
            return;
        }
        if (((Boolean)this.airSafeValue.get()).booleanValue() || mc.getThePlayer().getOnGround()) {
            moveEvent.setSafeWalk(true);
        }
    }

    @EventTarget
    public void onRender2D(Render2DEvent render2DEvent) {
        if (((Boolean)this.counterDisplayValue.get()).booleanValue()) {
            this.progress = (float)(System.currentTimeMillis() - this.lastMS) / 100.0f;
            if (Scaffold.pzruNzlTDlT(this.progress, 1.0f) >= 0) {
                this.progress = 1.0f;
            }
            ScaledResolution scaledResolution = new ScaledResolution(mc2);
            String string = this.getBlocksAmount() + " blocks";
            int n = Fonts.font40.getStringWidth(string);
            int n2 = Fonts.minecraftFont.getStringWidth(this.getBlocksAmount() + "");
            GlStateManager.func_179109_b(0.0f, (float)(-14.0f - this.progress * 4.0f), 0.0f);
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            GL11.glColor4f(0.15f, 0.15f, 0.15f, (float)this.progress);
            GL11.glBegin(6);
            GL11.glVertex2d((double)(scaledResolution.func_78326_a() / 2 - 3), (double)(scaledResolution.func_78328_b() - 60));
            GL11.glVertex2d((double)(scaledResolution.func_78326_a() / 2), (double)(scaledResolution.func_78328_b() - 57));
            GL11.glVertex2d((double)(scaledResolution.func_78326_a() / 2 + 3), (double)(scaledResolution.func_78328_b() - 60));
            GL11.glEnd();
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDisable(2848);
            RenderUtils.drawRoundedRect((float)(scaledResolution.func_78326_a() / 2 - n / 2 - 4), (float)(scaledResolution.func_78328_b() - 60), (float)(scaledResolution.func_78326_a() / 2 + n / 2 + 4), (float)(scaledResolution.func_78328_b() - 74), 2, new Color(0.15f, 0.15f, 0.15f, this.progress).getRGB());
            GlStateManager.func_179117_G();
            Fonts.font35.drawCenteredString(string, (float)(scaledResolution.func_78326_a() / 2) + 0.1f, scaledResolution.func_78328_b() - 70, new Color(1.0f, 1.0f, 1.0f, 0.8f * this.progress).getRGB(), false);
            GlStateManager.func_179109_b(0.0f, (float)(14.0f + this.progress * 4.0f), 0.0f);
        }
    }

    @EventTarget
    public void onRender3D(Render3DEvent render3DEvent) {
        block25: {
            if (!((Boolean)this.markValue.get()).booleanValue()) {
                return;
            }
            int n = 0;
            do {
                int n2;
                double d;
                double d2;
                int n3;
                int n4;
                if (((String)this.modeValue.get()).equalsIgnoreCase("Expand")) {
                    n4 = (Integer)this.expandLengthValue.get() + 1;
                    {}
                } else {
                    n4 = 2;
                }
                if (n >= n4) break block25;
                double d3 = mc.getThePlayer().getPosX();
                if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.WEST))) {
                    n3 = -n;
                    {}
                } else if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.EAST))) {
                    n3 = n;
                    {}
                } else {
                    n3 = 0;
                }
                double d4 = d3 + (double)n3;
                double d5 = mc.getThePlayer().getPosY();
                if (Scaffold.YgOQKgpAxQjkWLIvYfN(mc.getThePlayer().getPosY(), (double)((int)mc.getThePlayer().getPosY()) + 0.5) == 0) {
                    d2 = 0.0;
                    {}
                } else {
                    d2 = 1.0;
                }
                double d6 = d5 - d2;
                if (this.shouldGoDown) {
                    d = 1.0;
                    {}
                } else {
                    d = 0.0;
                }
                double d7 = d6 - d;
                double d8 = mc.getThePlayer().getPosZ();
                if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.NORTH))) {
                    n2 = -n;
                    {}
                } else if (mc.getThePlayer().getHorizontalFacing().equals(classProvider.getEnumFacing(EnumFacingType.SOUTH))) {
                    n2 = n;
                    {}
                } else {
                    n2 = 0;
                }
                WBlockPos wBlockPos = new WBlockPos(d4, d7, d8 + (double)n2);
                PlaceInfo placeInfo = PlaceInfo.get(wBlockPos);
                if (BlockUtils.isReplaceable(wBlockPos) && placeInfo != null) {
                    RenderUtils.drawBlockBox(wBlockPos, new Color(255, 255, 255, 60), false);
                    {}
                    break block25;
                }
                ++n;
            } while (" ".length() > 0);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean search(WBlockPos wBlockPos, boolean bl) {
        PlaceRotation placeRotation;
        block40: {
            Object object;
            WVec3 wVec3;
            WBlockPos wBlockPos2;
            IEnumFacing iEnumFacing;
            EnumFacingType enumFacingType;
            boolean bl2;
            boolean bl3;
            boolean bl4;
            if (!BlockUtils.isReplaceable(wBlockPos)) {
                return false;
            }
            boolean bl5 = ((String)this.rotationModeValue.get()).equalsIgnoreCase("Static");
            if (bl5 || ((String)this.rotationModeValue.get()).equalsIgnoreCase("StaticPitch")) {
                bl4 = bl3 = true;
                {}
            } else {
                bl4 = bl3 = false;
            }
            if (bl5 || ((String)this.rotationModeValue.get()).equalsIgnoreCase("StaticYaw")) {
                bl2 = true;
                {}
            } else {
                bl2 = false;
            }
            boolean bl6 = bl2;
            float f = ((Float)this.staticPitchValue.get()).floatValue();
            float f2 = ((Float)this.staticYawOffsetValue.get()).floatValue();
            double d = ((Float)this.xzRangeValue.get()).floatValue();
            double d2 = this.calcStepSize(d);
            double d3 = ((Float)this.yRangeValue.get()).floatValue();
            double d4 = this.calcStepSize(d3);
            double d5 = 0.0;
            double d6 = 0.0;
            double d7 = 0.0;
            WVec3 wVec32 = new WVec3(mc.getThePlayer().getPosX(), mc.getThePlayer().getEntityBoundingBox().getMinY() + (double)mc.getThePlayer().getEyeHeight(), mc.getThePlayer().getPosZ());
            placeRotation = null;
            EnumFacingType[] enumFacingTypeArray = EnumFacingType.values();
            int n = enumFacingTypeArray.length;
            int n2 = 0;
            while (true) {
                block43: {
                    double d8;
                    block44: {
                        block41: {
                            block42: {
                                if (n2 >= n) break block41;
                                enumFacingType = enumFacingTypeArray[n2];
                                iEnumFacing = classProvider.getEnumFacing(enumFacingType);
                                wBlockPos2 = wBlockPos.offset(iEnumFacing);
                                if (BlockUtils.canBeClicked(wBlockPos2)) break block42;
                                {}
                                break block43;
                            }
                            wVec3 = new WVec3(iEnumFacing.getDirectionVec());
                            d8 = 0.5 - d / 2.0;
                            break block44;
                        }
                        if (placeRotation == null) {
                            return false;
                        }
                        if (!((String)this.rotationModeValue.get()).equalsIgnoreCase("Off")) {
                            if (Scaffold.ejmukqUHgDPgfggYA(((Float)this.minTurnSpeedValue.get()).floatValue(), 180.0f) < 0) {
                                this.limitedRotation = RotationUtils.limitAngleChange(RotationUtils.serverRotation, placeRotation.getRotation(), (float)(Math.random() * (double)(((Float)this.maxTurnSpeedValue.get()).floatValue() - ((Float)this.minTurnSpeedValue.get()).floatValue()) + (double)((Float)this.minTurnSpeedValue.get()).floatValue()));
                                this.setRotation(this.limitedRotation, (Integer)this.keepLengthValue.get());
                                this.lockRotation = this.limitedRotation;
                                this.facesBlock = false;
                                enumFacingTypeArray = EnumFacingType.values();
                                n = enumFacingTypeArray.length;
                                break;
                            }
                            this.setRotation(placeRotation.getRotation(), (Integer)this.keepLengthValue.get());
                            this.lockRotation = placeRotation.getRotation();
                            this.facesBlock = true;
                        }
                        break block40;
                    }
                    block1: while (Scaffold.fEBYwroCcgggVs(d8, 0.5 + d / 2.0) <= 0) {
                        double d9 = 0.5 - d3 / 2.0;
                        block2: while (true) {
                            if (Scaffold.fEBYwroCcgggVs(d9, 0.5 + d3 / 2.0) > 0) {
                                d8 += d2;
                                continue block1;
                            }
                            double d10 = 0.5 - d / 2.0;
                            do {
                                block47: {
                                    WVec3 wVec33;
                                    block46: {
                                        block45: {
                                            if (Scaffold.fEBYwroCcgggVs(d10, 0.5 + d / 2.0) > 0) break block45;
                                            object = new WVec3(wBlockPos).addVector(d8, d9, d10);
                                            double d11 = wVec32.squareDistanceTo((WVec3)object);
                                            wVec33 = ((WVec3)object).add(new WVec3(wVec3.getXCoord() * 0.5, wVec3.getYCoord() * 0.5, wVec3.getZCoord() * 0.5));
                                            if (!bl) break block46;
                                            if (Scaffold.drXNzrTZthqpTuJxjq(wVec32.squareDistanceTo(wVec33), 18.0) > 0 || Scaffold.drXNzrTZthqpTuJxjq(d11, wVec32.squareDistanceTo(((WVec3)object).add(wVec3))) > 0) break block47;
                                            if (mc.getTheWorld().rayTraceBlocks(wVec32, wVec33, false, true, false) == null) break block46;
                                            {}
                                            break block47;
                                        }
                                        d9 += d4;
                                        if (" ".length() != "   ".length()) continue block2;
                                        return 0 != 0;
                                    }
                                    int n3 = 0;
                                    while (true) {
                                        float f3;
                                        float f4;
                                        double d12;
                                        double d13;
                                        int n4;
                                        if (bl6) {
                                            n4 = 2;
                                            {}
                                        } else {
                                            n4 = 1;
                                        }
                                        if (n3 >= n4) break;
                                        if (bl6 && n3 == 0) {
                                            d13 = 0.0;
                                            {}
                                        } else {
                                            d13 = wVec33.getXCoord() - wVec32.getXCoord();
                                        }
                                        double d14 = d13;
                                        double d15 = wVec33.getYCoord() - wVec32.getYCoord();
                                        if (bl6 && n3 == 1) {
                                            d12 = 0.0;
                                            {}
                                        } else {
                                            d12 = wVec33.getZCoord() - wVec32.getZCoord();
                                        }
                                        double d16 = d12;
                                        double d17 = Math.sqrt(d14 * d14 + d16 * d16);
                                        if (bl3) {
                                            f4 = f;
                                            {}
                                        } else {
                                            f4 = WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(Math.atan2(d15, d17))));
                                        }
                                        float f5 = f4;
                                        float f6 = (float)Math.toDegrees(Math.atan2(d16, d14)) - 90.0f;
                                        if (bl6) {
                                            f3 = f2;
                                            {}
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        Rotation rotation = new Rotation(WMathHelper.wrapAngleTo180_float(f6 + f3), f5);
                                        WVec3 wVec34 = RotationUtils.getVectorForRotation(rotation);
                                        WVec3 wVec35 = wVec32.addVector(wVec34.getXCoord() * 4.0, wVec34.getYCoord() * 4.0, wVec34.getZCoord() * 4.0);
                                        IMovingObjectPosition iMovingObjectPosition = mc.getTheWorld().rayTraceBlocks(wVec32, wVec35, false, false, true);
                                        if (iMovingObjectPosition.getTypeOfHit() == IMovingObjectPosition.WMovingObjectType.BLOCK && iMovingObjectPosition.getBlockPos().equals(wBlockPos2)) {
                                            if (placeRotation == null || Scaffold.fEBYwroCcgggVs(RotationUtils.getRotationDifference(rotation), RotationUtils.getRotationDifference(placeRotation.getRotation())) < 0) {
                                                placeRotation = new PlaceRotation(new PlaceInfo(wBlockPos2, iEnumFacing.getOpposite(), wVec33), rotation);
                                            }
                                            d5 = d8;
                                            d6 = d9;
                                            d7 = d10;
                                        }
                                        ++n3;
                                    }
                                }
                                d10 += d2;
                            } while ("  ".length() != 4);
                            break;
                        }
                        return (0x1F & (0x1F ^ -" ".length())) != 0;
                    }
                }
                ++n2;
            }
            for (n2 = 0; n2 < n; ++n2) {
                enumFacingType = enumFacingTypeArray[n2];
                iEnumFacing = classProvider.getEnumFacing(enumFacingType);
                wBlockPos2 = wBlockPos.offset(iEnumFacing);
                if (!BlockUtils.canBeClicked(wBlockPos2)) continue;
                wVec3 = new WVec3(iEnumFacing.getDirectionVec());
                WVec3 wVec36 = new WVec3(wBlockPos).addVector(d5, d6, d7);
                double d18 = wVec32.squareDistanceTo(wVec36);
                WVec3 wVec37 = wVec36.add(new WVec3(wVec3.getXCoord() * 0.5, wVec3.getYCoord() * 0.5, wVec3.getZCoord() * 0.5));
                if (bl) {
                    if (Scaffold.drXNzrTZthqpTuJxjq(wVec32.squareDistanceTo(wVec37), 18.0) > 0 || Scaffold.drXNzrTZthqpTuJxjq(d18, wVec32.squareDistanceTo(wVec36.add(wVec3))) > 0) continue;
                    if (mc.getTheWorld().rayTraceBlocks(wVec32, wVec37, false, true, false) != null) {
                        if (4 == (7 ^ "   ".length())) continue;
                        return (0x4B & (0x4B ^ -" ".length())) != 0;
                    }
                }
                WVec3 wVec38 = RotationUtils.getVectorForRotation(this.limitedRotation);
                WVec3 wVec39 = wVec32.addVector(wVec38.getXCoord() * 4.0, wVec38.getYCoord() * 4.0, wVec38.getZCoord() * 4.0);
                object = mc.getTheWorld().rayTraceBlocks(wVec32, wVec39, false, false, true);
                if (((net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition)object).getTypeOfHit() != IMovingObjectPosition.WMovingObjectType.BLOCK) continue;
                if (!((net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition)object).getBlockPos().equals(wBlockPos2)) {
                    if (" ".length() >= 0) continue;
                    return 0 != 0;
                }
                this.facesBlock = true;
                if (" ".length() > 0) break;
                return 0 != 0;
            }
            {}
        }
        this.targetPlace = placeRotation.getPlaceInfo();
        return true;
    }

    public double calcStepSize(double d) {
        double d2 = ((Integer)this.searchAccuracyValue.get()).intValue();
        if (Scaffold.VLikgIYPWhAMlPDjoDn(d / (d2 += d2 % 2.0), 0.01) < 0) {
            return 0.01;
        }
        return d / d2;
    }

    public int getBlocksAmount() {
        int n = 0;
        for (int i = 36; i < 45; ++i) {
            IItemStack iItemStack = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack();
            if (iItemStack == null || !classProvider.isItemBlock(iItemStack.getItem())) continue;
            IBlock iBlock = iItemStack.getItem().asItemBlock().getBlock();
            IItemStack iItemStack2 = mc.getThePlayer().getHeldItem();
            if ((iItemStack2 == null || !iItemStack2.equals(iItemStack)) && (InventoryUtils.BLOCK_BLACKLIST.contains(iBlock) || classProvider.isBlockBush(iBlock))) continue;
            n += iItemStack.getStackSize();
            if (-5 < 0) continue;
            return 0;
        }
        return n;
    }

    @Override
    public String getTag() {
        return (String)this.modeValue.get();
    }

    public void getBestBlocks() {
        if (this.getBlocksAmount() == 0) {
            return;
        }
        if (((Boolean)this.picker.get()).booleanValue()) {
            int n;
            int n2 = this.getBiggestBlockSlotInv();
            int n3 = this.getBiggestBlockSlotHotbar();
            if (this.getBiggestBlockSlotHotbar() > 0) {
                n = this.getBiggestBlockSlotHotbar();
                {}
            } else {
                n = this.getBiggestBlockSlotInv();
            }
            int n4 = n;
            int n5 = 42;
            if (n3 > 0 && n2 > 0 && mc.getThePlayer().getInventoryContainer().getSlot(n2).getHasStack() && mc.getThePlayer().getInventoryContainer().getSlot(n3).getHasStack() && mc.getThePlayer().getInventoryContainer().getSlot(n3).getStack().getStackSize() < mc.getThePlayer().getInventoryContainer().getSlot(n2).getStack().getStackSize()) {
                n4 = n2;
            }
            if (this.hotbarContainBlock()) {
                for (int i = 36; i < 45; ++i) {
                    IItem iItem;
                    if (!mc.getThePlayer().getInventoryContainer().getSlot(i).getHasStack() || !((iItem = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack().getItem()) instanceof IItemBlock)) continue;
                    n5 = i;
                    if (4 >= -" ".length()) break;
                    return;
                }
                {}
            } else {
                for (int i = 36; i < 45; ++i) {
                    if (mc.getThePlayer().getInventoryContainer().getSlot(i).getHasStack()) continue;
                    n5 = i;
                    if ("   ".length() != (0x15 & (0x15 ^ -" ".length()))) break;
                    return;
                }
            }
            if (mc.getThePlayer().getInventoryContainer().getSlot(n5).getSlotNumber() != n4) {
                this.swap(n4, n5 - 36);
                mc.getPlayerController().updateController();
            }
            {}
        } else if (this.invCheck()) {
            IItemStack iItemStack = (IItemStack)((Object)functions.getItemById(261));
            for (int i = 9; i < 36; ++i) {
                if (!mc.getThePlayer().getInventoryContainer().getSlot(i).getHasStack()) continue;
                IItem iItem = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack().getItem();
                int n = 0;
                if (!(iItem instanceof IItemBlock)) continue;
                for (int j = 36; j < 45; ++j) {
                    if (!functions.canAddItemToSlot(mc.getThePlayer().getInventoryContainer().getSlot(j), iItemStack, true)) continue;
                    this.swap(i, j - 36);
                    ++n;
                    if (0 >= 0) break;
                    return;
                }
                if (n != 0) break;
                this.swap(i, 7);
                if (4 > -" ".length()) break;
                return;
            }
        }
    }

    public boolean hotbarContainBlock() {
        int n = 36;
        while (n < 45) {
            block4: {
                try {
                    IItemStack iItemStack = mc.getThePlayer().getInventoryContainer().getSlot(n).getStack();
                    if (iItemStack != null && iItemStack.getItem() != null && iItemStack.getItem() instanceof IItemBlock) break block4;
                    ++n;
                }
                catch (Exception exception) {
                    if ("   ".length() <= "   ".length()) continue;
                    return (0x33 & (0x33 ^ -" ".length())) != 0;
                }
                if ((0x38 & (0x38 ^ -" ".length())) == 0) continue;
                return (0x59 & (0x5A ^ "   ".length() ^ -" ".length())) != 0;
            }
            return true;
        }
        return false;
    }

    public int getBiggestBlockSlotHotbar() {
        int n = -1;
        int n2 = 0;
        if (this.getBlocksAmount() == 0) {
            return -1;
        }
        for (int i = 36; i < 45; ++i) {
            if (!mc.getThePlayer().getInventoryContainer().getSlot(i).getHasStack()) continue;
            IItem iItem = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack().getItem();
            IItemStack iItemStack = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack();
            if (!(iItem instanceof IItemBlock) || iItemStack.getStackSize() <= n2) continue;
            n2 = iItemStack.getStackSize();
            n = i;
            if ("   ".length() >= 0) continue;
            return 0;
        }
        return n;
    }

    public void swap(int n, int n2) {
        mc.getPlayerController().windowClick(mc.getThePlayer().getInventoryContainer().getWindowId(), n, n2, 2, mc.getThePlayer());
    }

    public boolean invCheck() {
        for (int i = 36; i < 45; ++i) {
            IItem iItem;
            if (!mc.getThePlayer().getInventoryContainer().getSlot(i).getHasStack() || !((iItem = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack().getItem()) instanceof IItemBlock)) continue;
            return false;
        }
        return true;
    }

    public int getBiggestBlockSlotInv() {
        int n = -1;
        int n2 = 0;
        if (this.getBlocksAmount() == 0) {
            return -1;
        }
        for (int i = 9; i < 36; ++i) {
            if (!mc.getThePlayer().getInventoryContainer().getSlot(i).getHasStack()) continue;
            IItem iItem = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack().getItem();
            IItemStack iItemStack = mc.getThePlayer().getInventoryContainer().getSlot(i).getStack();
            if (!(iItem instanceof IItemBlock) || iItemStack.getStackSize() <= n2) continue;
            n2 = iItemStack.getStackSize();
            n = i;
            if ((0x2C & (0x2C ^ -" ".length())) >= 0) continue;
            return 0x23 & (0x23 ^ -" ".length());
        }
        return n;
    }

    private static int jrzprltkqfmMVaCHrmF(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int nlpWsnCxUZOc(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int waZmuMqcblPxuSIC(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int OtJBneMHOIj(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int pzruNzlTDlT(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int YgOQKgpAxQjkWLIvYfN(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int ejmukqUHgDPgfggYA(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int drXNzrTZthqpTuJxjq(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int fEBYwroCcgggVs(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int VLikgIYPWhAMlPDjoDn(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int eBpmZqHdPFd(float f, float f2) {
            return f == f2 ? 0 : (f > f2 ? 1 : -1);
        }
    private static int MglGTzLJHoBKrMudcGR(float f, float f2) {
            return f == f2 ? 0 : (f < f2 ? -1 : 1);
        }
    private static int AUbakbIkgKTra(float f, float f2) {
            return f == f2 ? 0 : (f > f2 ? 1 : -1);
        }
    private static int KduVOpGGEQBPPH(float f, float f2) {
            return f == f2 ? 0 : (f < f2 ? -1 : 1);
        }
}

