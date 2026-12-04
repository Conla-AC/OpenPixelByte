package net.ccbluex.liquidbounce.features.module.modules.world;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.StatType;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemBlock;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WMathHelper;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.render.BlockOverlay;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.PlaceRotation;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.block.PlaceInfo;
import net.ccbluex.liquidbounce.utils.timer.TickTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name = "Tower", description = "Automatically builds a tower beneath you.", category = ModuleCategory.WORLD, keyBind = 24)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0016J\b\u0010/\u001a\u00020,H\u0016J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u000202H\u0007J\u0010\u00103\u001a\u00020,2\u0006\u00101\u001a\u000204H\u0007J\u0010\u00105\u001a\u00020,2\u0006\u00101\u001a\u000206H\u0007J\u0010\u00107\u001a\u00020,2\u0006\u00101\u001a\u000208H\u0007J\b\u00109\u001a\u00020,H\u0002J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/world/Tower;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "autoBlockValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "blocksAmount",
         "",
         "getBlocksAmount",
         "()I",
         "constantMotionJumpGroundValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "constantMotionValue",
         "counterDisplayValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "jumpDelayValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "jumpGround",
         "",
         "jumpMotionValue",
         "keepRotationValue",
         "lockRotation",
         "Lnet/ccbluex/liquidbounce/utils/Rotation;",
         "matrixValue",
         "modeValue",
         "onJumpValue",
         "placeInfo",
         "Lnet/ccbluex/liquidbounce/utils/block/PlaceInfo;",
         "placeModeValue",
         "rotationsValue",
         "slot",
         "stopWhenBlockAbove",
         "swingValue",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "teleportDelayValue",
         "teleportGroundValue",
         "teleportHeightValue",
         "teleportNoMotionValue",
         "timer",
         "Lnet/ccbluex/liquidbounce/utils/timer/TickTimer;",
         "timerValue",
         "fakeJump",
         "",
         "move",
         "onDisable",
         "onEnable",
         "onJump",
         "event",
         "Lnet/ccbluex/liquidbounce/event/JumpEvent;",
         "onMotion",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "onPacket",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "onRender2D",
         "Lnet/ccbluex/liquidbounce/event/Render2DEvent;",
         "place",
         "search",
         "",
         "blockPosition",
         "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;",
         "LiquidBounce"
   }
)
public final class Tower extends Module {
   public final ListValue modeValue = new ListValue(
      "Mode", new String[]{"Jump", "Motion", "ConstantMotion", "MotionTP", "Packet", "Teleport", "AAC3.3.9", "AAC3.6.4"}, "Motion"
   );
   public final ListValue autoBlockValue = new ListValue("AutoBlock", new String[]{"Off", "Pick", "Spoof", "Switch"}, "Spoof");
   public final BoolValue swingValue = new BoolValue("Swing", true);
   public final BoolValue stopWhenBlockAbove = new BoolValue("StopWhenBlockAbove", false);
   public final BoolValue rotationsValue = new BoolValue("Rotations", true);
   public final BoolValue keepRotationValue = new BoolValue("KeepRotation", false);
   public final BoolValue onJumpValue = new BoolValue("OnJump", false);
   public final BoolValue matrixValue = new BoolValue("Matrix", false);
   public final ListValue placeModeValue = new ListValue("PlaceTiming", new String[]{"Pre", "Post"}, "Post");
   public final FloatValue timerValue = new FloatValue("Timer", 1.0F, 0.01F, 10.0F);
   public final FloatValue jumpMotionValue = new FloatValue("JumpMotion", 0.42F, 0.3681289F, 0.79F);
   public final IntegerValue jumpDelayValue = new IntegerValue("JumpDelay", 0, 0, 20);
   public final FloatValue constantMotionValue = new FloatValue("ConstantMotion", 0.42F, 0.1F, 1.0F);
   public final FloatValue constantMotionJumpGroundValue = new FloatValue("ConstantMotionJumpGround", 0.79F, 0.76F, 1.0F);
   public final FloatValue teleportHeightValue = new FloatValue("TeleportHeight", 1.15F, 0.1F, 5.0F);
   public final IntegerValue teleportDelayValue = new IntegerValue("TeleportDelay", 0, 0, 20);
   public final BoolValue teleportGroundValue = new BoolValue("TeleportGround", true);
   public final BoolValue teleportNoMotionValue = new BoolValue("TeleportNoMotion", false);
   public final BoolValue counterDisplayValue = new BoolValue("Counter", true);
   public PlaceInfo placeInfo;
   public Rotation lockRotation;
   public final TickTimer timer = new TickTimer();
   public double jumpGround;
   public int slot;

   @Override
   public void onEnable() {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (" ".length() != (162 ^ 166)) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            this.slot = iEntityPlayerSP.getInventory().getCurrentItem();
         }
      }
   }

   @Override
   public void onDisable() {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if ("   ".length() != 0) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
            this.lockRotation = (Rotation)null;
            if (this.slot != iEntityPlayerSP.getInventory().getCurrentItem()) {
               MinecraftInstance.mc
                  .getNetHandler()
                  .addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(iEntityPlayerSP.getInventory().getCurrentItem()));
            }
         }
      }
   }

   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (!(Boolean)this.onJumpValue.get() || MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 != null) {
            if ("   ".length() > ((96 ^ 64) & ~(11 ^ 43))) {
               IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
               if ((Boolean)this.rotationsValue.get() && (Boolean)this.keepRotationValue.get() && this.lockRotation != null) {
                  RotationUtils.setTargetRotation(this.lockRotation);
               }

               MinecraftInstance.mc.getTimer().setTimerSpeed(((Number)this.timerValue.get()).floatValue());
               EventState eventState = var1.getEventState();
               if (StringsKt.equals((String)this.placeModeValue.get(), eventState.getStateName(), true)) {
                  this.place();
               }

               if (eventState == EventState.PRE) {
                  this.placeInfo = (PlaceInfo)null;
                  this.timer.update();
                  boolean bl1;
                  label90:
                  if (StringsKt.equals((String)this.autoBlockValue.get(), "Off", true)) {
                     if (iEntityPlayerSP.getHeldItem() != null) {
                        IClassProvider iClassProvider2 = MinecraftInstance.classProvider;
                        IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
                        if (iItemStack == null) {
                           Intrinsics.throwNpe();
                        }

                        if (iClassProvider2.isItemBlock(iItemStack.getItem())) {
                           bl1 = true;
                           {}
                           break label90;
                        }
                     }

                     bl1 = false;
                  } else {
                     label116: {
                        label98: {
                           if (InventoryUtils.findAutoBlockBlock() == -1) {
                              if (iEntityPlayerSP.getHeldItem() == null) {
                                 break label98;
                              }

                              IClassProvider iClassProvider1 = MinecraftInstance.classProvider;
                              IItemStack iItemStack1 = iEntityPlayerSP.getHeldItem();
                              if (iItemStack1 == null) {
                                 Intrinsics.throwNpe();
                              }

                              if (!iClassProvider1.isItemBlock(iItemStack1.getItem())) {
                                 break label98;
                              }
                           }

                           bl1 = true;
                           {}
                           break label116;
                        }

                        bl1 = false;
                        {}
                     }
                  }

                  boolean bl = bl1;
                  if (bl) {
                     label82: {
                        if ((Boolean)this.stopWhenBlockAbove.get()) {
                           net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock1;
                           IClassProvider iClassProvider;
                           label79: {
                              IClassProvider iClassProvider3 = MinecraftInstance.classProvider;
                              WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 2, iEntityPlayerSP.getPosZ());
                              iClassProvider = iClassProvider3;
                              int i = 0;
                              IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient != null) {
                                 IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos);
                                 if (iIBlockState != null) {
                                    iBlock1 = iIBlockState.getBlock();
                                    {}
                                    break label79;
                                 }
                              }

                              iBlock1 = null;
                           }

                           IBlock iBlock = iBlock1;
                           if (!iClassProvider.isBlockAir(iBlock)) {
                              break label82;
                           }
                        }

                        this.move();
                     }

                     WBlockPos wBlockPos1 = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 1.0, iEntityPlayerSP.getPosZ());
                     IClassProvider iClassProvider4 = MinecraftInstance.classProvider;
                     IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
                     if (iWorldClient1 == null) {
                        Intrinsics.throwNpe();
                     }

                     if (iClassProvider4.isBlockAir(iWorldClient1.getBlockState(wBlockPos1).getBlock())
                        && this.search(wBlockPos1)
                        && (Boolean)this.rotationsValue.get()) {
                        VecRotation vecRotation = RotationUtils.faceBlock(wBlockPos1);
                        if (vecRotation != null) {
                           RotationUtils.setTargetRotation(vecRotation.getRotation());
                           if (this.placeInfo == null) {
                              Intrinsics.throwNpe();
                           }

                           this.placeInfo.setVec3(vecRotation.getVec());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public final void fakeJump() {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      iEntityPlayerSP.setAirBorne(true);
      iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      iEntityPlayerSP.triggerAchievement(MinecraftInstance.classProvider.getStatEnum(StatType.JUMP_STAT));
   }

   public final void move() {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if ("   ".length() != 0) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            String string = (String)this.modeValue.get();
            boolean bl = false;
            if (string == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string1 = string.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
            string = string1;
            switch (string) {
               case "teleport":
                  {
                     {}

                     if ((Boolean)this.teleportNoMotionValue.get()) {
                        iEntityPlayerSP.setMotionY(0.0);
                     }

                     if ((iEntityPlayerSP.getOnGround() || !(Boolean)this.teleportGroundValue.get())
                        && this.timer.hasTimePassed(((Number)this.teleportDelayValue.get()).intValue())) {
                        this.fakeJump();
                        iEntityPlayerSP.setPositionAndUpdate(
                           iEntityPlayerSP.getPosX(),
                           iEntityPlayerSP.getPosY() + ((Number)this.teleportHeightValue.get()).doubleValue(),
                           iEntityPlayerSP.getPosZ()
                        );
                        this.timer.reset();
                        {}
                     }
                  }
                  break;
               case "motion":
                  {
                     {}

                     if (iEntityPlayerSP.getOnGround()) {
                        this.fakeJump();
                        iEntityPlayerSP.setMotionY(0.42);
                        {}
                     } else {
                        if (CiPKowvnCtDXBA(iEntityPlayerSP.getMotionY(), 0.1) < 0) {
                           iEntityPlayerSP.setMotionY(-0.3);
                        }

                        {}
                     }
                  }
                  break;
               case "packet":
                  {
                     {}

                     if (iEntityPlayerSP.getOnGround() && this.timer.hasTimePassed(2)) {
                        this.fakeJump();
                        MinecraftInstance.mc
                           .getNetHandler()
                           .addToSendQueue(
                              MinecraftInstance.classProvider
                                 .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.42, iEntityPlayerSP.getPosZ(), false)
                           );
                        MinecraftInstance.mc
                           .getNetHandler()
                           .addToSendQueue(
                              MinecraftInstance.classProvider
                                 .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.753, iEntityPlayerSP.getPosZ(), false)
                           );
                        iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.0, iEntityPlayerSP.getPosZ());
                        this.timer.reset();
                        {}
                     }
                  }
                  break;
               case "motiontp":
                  {
                     {}

                     if (iEntityPlayerSP.getOnGround()) {
                        this.fakeJump();
                        iEntityPlayerSP.setMotionY(0.42);
                        {}
                     } else {
                        if (CiPKowvnCtDXBA(iEntityPlayerSP.getMotionY(), 0.23) < 0) {
                           iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), MathKt.truncate(iEntityPlayerSP.getPosY()), iEntityPlayerSP.getPosZ());
                        }

                        {}
                     }
                  }
                  break;
               case "jump":
                  if (iEntityPlayerSP.getOnGround() && this.timer.hasTimePassed(((Number)this.jumpDelayValue.get()).intValue())) {
                     this.fakeJump();
                     iEntityPlayerSP.setMotionY(((Number)this.jumpMotionValue.get()).floatValue());
                     this.timer.reset();
                     {}
                  }
                  break;
               case "aac3.3.9":
                  {
                     {}

                     if (iEntityPlayerSP.getOnGround()) {
                        this.fakeJump();
                        iEntityPlayerSP.setMotionY(0.4001);
                     }

                     MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
                     if (CiPKowvnCtDXBA(iEntityPlayerSP.getMotionY(), 0) < 0) {
                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() - 9.45E-6);
                        MinecraftInstance.mc.getTimer().setTimerSpeed(1.6F);
                        {}
                     }
                  }
                  break;
               case "aac3.6.4":
                  {
                     {}

                     if (iEntityPlayerSP.getTicksExisted() % 4 == 1) {
                        iEntityPlayerSP.setMotionY(0.4195464);
                        iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX() - 0.035, iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ());
                        {}
                     } else {
                        if (iEntityPlayerSP.getTicksExisted() % 4 == 0) {
                           iEntityPlayerSP.setMotionY(-0.5);
                           iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX() + 0.035, iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ());
                        }

                        {}
                     }
                  }
                  break;
               case "constantmotion":
                  {
                     {}

                     if (iEntityPlayerSP.getOnGround()) {
                        this.fakeJump();
                        this.jumpGround = iEntityPlayerSP.getPosY();
                        iEntityPlayerSP.setMotionY(((Number)this.constantMotionValue.get()).floatValue());
                     }

                     if (fPHwyFkGAgykGekW(iEntityPlayerSP.getPosY(), this.jumpGround + ((Number)this.constantMotionJumpGroundValue.get()).doubleValue()) > 0) {
                        this.fakeJump();
                        iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), MathKt.truncate(iEntityPlayerSP.getPosY()), iEntityPlayerSP.getPosZ());
                        iEntityPlayerSP.setMotionY(((Number)this.constantMotionValue.get()).floatValue());
                        this.jumpGround = iEntityPlayerSP.getPosY();
                        {}
                     }
                  }
            }
         }
      }
   }

   public final void place() {
      if (this.placeInfo != null) {
         IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP3 != null) {
            if ((11 ^ 15) > "  ".length()) {
               IEntityPlayerSP iEntityPlayerSP;
               IItemStack iItemStack;
               label133: {
                  iEntityPlayerSP = iEntityPlayerSP3;
                  iItemStack = iEntityPlayerSP.getHeldItem();
                  if (iItemStack != null && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())) {
                     IBlock iBlock;
                     IClassProvider iClassProvider;
                     label121: {
                        iClassProvider = MinecraftInstance.classProvider;
                        IItem iItem = iItemStack.getItem();
                        if (iItem != null) {
                           IItemBlock iItemBlock = iItem.asItemBlock();
                           if (iItemBlock != null) {
                              iBlock = iItemBlock.getBlock();
                              {}
                              break label121;
                           }
                        }

                        iBlock = null;
                     }

                     if (!iClassProvider.isBlockBush(iBlock)) {
                        break label133;
                     }
                  }

                  int i = InventoryUtils.findAutoBlockBlock();
                  if (i == -1) {
                     return;
                  }

                  String string = (String)this.autoBlockValue.get();
                  switch (string) {
                     case "Switch":
                        {
                           {}

                           if (i - 36 != this.slot) {
                              MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(i - 36));
                              {}
                           }
                        }
                        break;
                     case "Off":
                        {
                           {}

                           return;
                        }
                        
                     case "Pick":
                        {
                           {}

                           iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                           if (iEntityPlayerSP3 == null) {
                              Intrinsics.throwNpe();
                           }

                           iEntityPlayerSP3.getInventory().setCurrentItem(i - 36);
                           MinecraftInstance.mc.getPlayerController().updateController();
                           {}
                        }
                        break;
                     case "Spoof":
                        {
                           {}

                           if (i - 36 != this.slot) {
                              MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(i - 36));
                              {}
                           }
                        }
                  }

                  iItemStack = iEntityPlayerSP.getInventoryContainer().getSlot(i).getStack();
               }

               IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
               IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
               if (iWorldClient == null) {
                  Intrinsics.throwNpe();
               }

               if (iItemStack == null) {
                  Intrinsics.throwNpe();
               }

               if (this.placeInfo == null) {
                  Intrinsics.throwNpe();
               }

               WBlockPos wBlockPos = this.placeInfo.getBlockPos();
               if (this.placeInfo == null) {
                  Intrinsics.throwNpe();
               }

               IEnumFacing iEnumFacing = this.placeInfo.getEnumFacing();
               if (this.placeInfo == null) {
                  Intrinsics.throwNpe();
               }

               if (iPlayerControllerMP.onPlayerRightClick(iEntityPlayerSP, iWorldClient, iItemStack, wBlockPos, iEnumFacing, this.placeInfo.getVec3())) {
                  if ((Boolean)this.swingValue.get()) {
                     iEntityPlayerSP.swingItem();
                     {}
                  } else {
                     MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketAnimation());
                  }
               }

               if (StringsKt.equals((String)this.autoBlockValue.get(), "Switch", true)) {
                  int j = this.slot;
                  IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP1 == null) {
                     Intrinsics.throwNpe();
                  }

                  if (j != iEntityPlayerSP1.getInventory().getCurrentItem()) {
                     IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                     IClassProvider iClassProvider1 = MinecraftInstance.classProvider;
                     IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                     }

                     iINetHandlerPlayClient.addToSendQueue(iClassProvider1.createCPacketHeldItemChange(iEntityPlayerSP2.getInventory().getCurrentItem()));
                  }
               }

               this.placeInfo = (PlaceInfo)null;
            }
         }
      }
   }

   public final boolean search(WBlockPos var1) {
      net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial iMaterial;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         return false;
      }

      {}

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      int i = 0;
      int j = 0;
      int k = 0;
      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      IIBlockState iIBlockState1;
      if (iWorldClient != null) {
         iIBlockState1 = iWorldClient.getBlockState(var1);
         {}
      } else {
         iIBlockState1 = null;
      }

      label153: {
         IIBlockState iIBlockState = iIBlockState1;
         if (iIBlockState != null) {
            IBlock iBlock = iIBlockState.getBlock();
            if (iBlock != null) {
               iMaterial = iBlock.getMaterial(iIBlockState);
               {}
               break label153;
            }
         }

         iMaterial = null;
      }

      boolean bl3;
      if (iMaterial != null) {
         bl3 = iMaterial.isReplaceable();
         {}
      } else {
         bl3 = false;
      }

      if (!bl3) {
         return false;
      }

      WVec3 wVec36 = new WVec3(
         iEntityPlayerSP.getPosX(), iEntityPlayerSP.getEntityBoundingBox().getMinY() + iEntityPlayerSP.getEyeHeight(), iEntityPlayerSP.getPosZ()
      );
      PlaceRotation placeRotation = (PlaceRotation)null;
      EnumFacingType[] enumFacingTypes = EnumFacingType.values();
      int l = enumFacingTypes.length;
      int bd = 0;

      while (bd < l) {
         EnumFacingType enumFacingType = enumFacingTypes[bd];
         IEnumFacing iEnumFacing = MinecraftInstance.classProvider.getEnumFacing(enumFacingType);
         WBlockPos wBlockPos = WBlockPos.offset$default(var1, iEnumFacing, 0, 2, null);
         if (!BlockUtils.canBeClicked(wBlockPos)) {
            {}
         } else {
            WVec3 wVec3 = new WVec3(iEnumFacing.getDirectionVec());
            boolean bl = (Boolean)this.matrixValue.get();
            double d = 0.1;

            while (DfqKaXcwxK(d, 0.9) < 0) {
               double e = 0.1;

               while (DfqKaXcwxK(e, 0.9) < 0) {
                  double f = 0.1;

                  while (DfqKaXcwxK(f, 0.9) < 0) {
                     WVec3 wVec32 = new WVec3(var1);
                     double bs;
                     if (bl) {
                        bs = 0.5;
                        {}
                     } else {
                        bs = d;
                     }

                     double g = bs;
                     double bt;
                     if (bl) {
                        bt = 0.5;
                        {}
                     } else {
                        bt = e;
                     }

                     double h = bt;
                     double bu;
                     if (bl) {
                        bu = 0.5;
                        {}
                     } else {
                        bu = f;
                     }

                     double n = bu;
                     int p = 0;
                     WVec3 wVec31 = new WVec3(wVec32.getXCoord() + g, wVec32.getYCoord() + h, wVec32.getZCoord() + n);
                     WVec3 wVec33 = wVec36;
                     int bf = 0;
                     double m = wVec31.getXCoord() - wVec33.getXCoord();
                     double o = wVec31.getYCoord() - wVec33.getYCoord();
                     double q = wVec31.getZCoord() - wVec33.getZCoord();
                     double be = m * m + o * o + q * q;
                     WVec3 wVec37 = wVec31;
                     WVec3 wVec310 = new WVec3(wVec3.getXCoord() * 0.5, wVec3.getYCoord() * 0.5, wVec3.getZCoord() * 0.5);
                     int bh = 0;
                     WVec3 wVec313 = wVec37;
                     double bk = wVec310.getXCoord();
                     double r = wVec310.getYCoord();
                     double t = wVec310.getZCoord();
                     int u = 0;
                     wVec33 = new WVec3(wVec313.getXCoord() + bk, wVec313.getYCoord() + r, wVec313.getZCoord() + t);
                     WVec3 wVec38 = wVec36;
                     int bg = 0;
                     n = wVec33.getXCoord() - wVec38.getXCoord();
                     double bm = wVec33.getYCoord() - wVec38.getYCoord();
                     r = wVec33.getZCoord() - wVec38.getZCoord();
                     if (zIqTzkgzvQrr(n * n + bm * bm + r * r, 18.0) <= 0) {
                        WVec3 wVec39 = wVec36;
                        WVec3 wVec311 = wVec31;
                        double z = be;
                        int bi = 0;
                        WVec3 wVec314 = wVec311;
                        double bn = wVec3.getXCoord();
                        r = wVec3.getYCoord();
                        t = wVec3.getZCoord();
                        u = 0;
                        WVec3 wVec35 = new WVec3(wVec314.getXCoord() + bn, wVec314.getYCoord() + r, wVec314.getZCoord() + t);
                        WVec3 wVec312 = wVec35;
                        z = z;
                        int bj = 0;
                        o = wVec312.getXCoord() - wVec39.getXCoord();
                        q = wVec312.getYCoord() - wVec39.getYCoord();
                        double s = wVec312.getZCoord() - wVec39.getZCoord();
                        double bp = o * o + q * q + s * s;
                        if (zIqTzkgzvQrr(z, bp) <= 0) {
                           IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
                           if (iWorldClient1 == null) {
                              Intrinsics.throwNpe();
                           }

                           if (iWorldClient1.rayTraceBlocks(wVec36, wVec33, false, true, false) == null) {
                              h = wVec33.getXCoord() - wVec36.getXCoord();
                              n = wVec33.getYCoord() - wVec36.getYCoord();
                              double bo = wVec33.getZCoord() - wVec36.getZCoord();
                              t = h * h + bo * bo;
                              boolean bl2 = false;
                              r = Math.sqrt(t);
                              boolean bl1 = false;
                              double bq = Math.atan2(bo, h);
                              float br = WMathHelper.wrapAngleTo180_float((float)Math.toDegrees(bq) - 90.0F);
                              bl1 = false;
                              double ba = Math.atan2(n, r);
                              float bb = WMathHelper.wrapAngleTo180_float((float)(-Math.toDegrees(ba)));
                              float bc = br;
                              Rotation rotation = new Rotation(bc, bb);
                              WVec3 wVec315 = RotationUtils.getVectorForRotation(rotation);
                              WVec3 wVec34 = wVec36;
                              double v = wVec315.getXCoord() * be;
                              double w = wVec315.getYCoord() * be;
                              double x = wVec315.getZCoord() * be;
                              int y = 0;
                              WVec3 wVec316 = new WVec3(wVec34.getXCoord() + v, wVec34.getYCoord() + w, wVec34.getZCoord() + x);
                              IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient2 == null) {
                                 Intrinsics.throwNpe();
                              }

                              IMovingObjectPosition iMovingObjectPosition = iWorldClient2.rayTraceBlocks(wVec36, wVec316, false, false, true);
                              if (iMovingObjectPosition == null) {
                                 Intrinsics.throwNpe();
                              }

                              if (iMovingObjectPosition.getTypeOfHit() == IMovingObjectPosition.WMovingObjectType.BLOCK
                                 && Intrinsics.areEqual(iMovingObjectPosition.getBlockPos(), wBlockPos)) {
                                 if (placeRotation == null
                                    || DfqKaXcwxK(
                                          RotationUtils.getRotationDifference(rotation), RotationUtils.getRotationDifference(placeRotation.getRotation())
                                       )
                                       < 0) {
                                    placeRotation = new PlaceRotation(new PlaceInfo(wBlockPos, iEnumFacing.getOpposite(), wVec33), rotation);
                                 }

                                 f += 0.1;
                                 {}
                              } else {
                                 f += 0.1;
                                 {}
                              }
                              continue;
                           }
                        }
                     }

                     f += 0.1;
                     {}
                  }

                  e += 0.1;
                  {}
               }

               d += 0.1;
               {}
            }
         }

         bd++;
         {}
      }

      if (placeRotation == null) {
         return false;
      }

      if ((Boolean)this.rotationsValue.get()) {
         RotationUtils.setTargetRotation(placeRotation.getRotation(), 0);
         this.lockRotation = placeRotation.getRotation();
      }

      this.placeInfo = placeRotation.getPlaceInfo();
      return true;
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (MinecraftInstance.mc.getThePlayer() != null) {
         IPacket iPacket = var1.getPacket();
         if (MinecraftInstance.classProvider.isCPacketHeldItemChange(iPacket)) {
            this.slot = iPacket.asCPacketHeldItemChange().getSlotId();
         }
      }
   }

   @EventTarget
   public final void onRender2D(@NotNull Render2DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.counterDisplayValue.get()) {
         GL11.glPushMatrix();
         Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(BlockOverlay.class);
         if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.BlockOverlay");
         }

         BlockOverlay blockOverlay = (BlockOverlay)module;
         if (blockOverlay.getState() && (Boolean)blockOverlay.getInfoValue().get() && blockOverlay.getCurrentBlock() != null) {
            GL11.glTranslatef(0.0F, 15.0F, 0.0F);
         }

         String string = "Blocks: §7" + this.getBlocksAmount();
         IClassProvider iClassProvider = MinecraftInstance.classProvider;
         IMinecraft iMinecraft = MinecraftInstance.mc;
         Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "mc");
         IScaledResolution iScaledResolution = iClassProvider.createScaledResolution(iMinecraft);
         float f = (float)(iScaledResolution.getScaledWidth() / 2) - 2;
         float g = (float)(iScaledResolution.getScaledHeight() / 2) + 5;
         float h = (float)(iScaledResolution.getScaledWidth() / 2 + Fonts.font40.getStringWidth(string)) + 2;
         float j = (float)(iScaledResolution.getScaledHeight() / 2) + 16;
         Color color1 = Color.BLACK;
         Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
         int i = color1.getRGB();
         Color color2 = Color.BLACK;
         Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
         RenderUtils.drawBorderedRect(f, g, h, j, 3.0F, i, color2.getRGB());
         MinecraftInstance.classProvider.getGlStateManager().resetColor();
         IFontRenderer iFontRenderer = Fonts.font40;
         h = (float)iScaledResolution.getScaledWidth() / 2;
         j = (float)(iScaledResolution.getScaledHeight() / 2) + 7;
         Color color = Color.WHITE;
         Intrinsics.checkExpressionValueIsNotNull(Color.WHITE, "Color.WHITE");
         iFontRenderer.drawString(string, h, j, color.getRGB());
         GL11.glPopMatrix();
      }
   }

   @EventTarget
   public final void onJump(@NotNull JumpEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.onJumpValue.get()) {
         var1.cancelEvent();
      }
   }

   public final int getBlocksAmount() {
      int i = 0;
      int j = 36;
      byte b = 44;

      while (j <= b) {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         IItemStack iItemStack = iEntityPlayerSP.getInventoryContainer().getSlot(j).getStack();
         if (iItemStack != null && MinecraftInstance.classProvider.isItemBlock(iItemStack.getItem())) {
            IItem iItem = iItemStack.getItem();
            if (iItem == null) {
               Intrinsics.throwNpe();
            }

            IBlock iBlock = iItem.asItemBlock().getBlock();
            iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (Intrinsics.areEqual(iEntityPlayerSP.getHeldItem(), iItemStack) || !InventoryUtils.BLOCK_BLACKLIST.contains(iBlock)) {
               i += iItemStack.getStackSize();
            }
         }

         j++;
         {}
      }

      return i;
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }

   private static int fPHwyFkGAgykGekW(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int CiPKowvnCtDXBA(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int zIqTzkgzvQrr(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int DfqKaXcwxK(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }
}
