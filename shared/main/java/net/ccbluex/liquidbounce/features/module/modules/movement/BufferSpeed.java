package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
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

@ModuleInfo(name = "BufferSpeed", description = "Allows you to walk faster on slabs and stairs.", category = ModuleCategory.MOVEMENT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010&\u001a\u00020'2\u0006\u0010&\u001a\u00020(H\u0082\bJ\b\u0010)\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020'H\u0016J\u0010\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020-H\u0007J\u0012\u0010.\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010/H\u0007J\b\u00100\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/BufferSpeed;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "airStrafeValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "bufferValue",
         "down",
         "",
         "fastHop",
         "forceDown",
         "hadFastHop",
         "headBlockBoostValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "headBlockValue",
         "iceBoostValue",
         "iceValue",
         "isNearBlock",
         "()Z",
         "legitHop",
         "maxSpeedValue",
         "noHurtValue",
         "slabsBoostValue",
         "slabsModeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "slabsValue",
         "slimeValue",
         "snowBoostValue",
         "snowPortValue",
         "snowValue",
         "speed",
         "",
         "speedLimitValue",
         "stairsBoostValue",
         "stairsModeValue",
         "stairsValue",
         "wallBoostValue",
         "wallModeValue",
         "wallValue",
         "boost",
         "",
         "",
         "onDisable",
         "onEnable",
         "onPacket",
         "event",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "reset",
         "LiquidBounce"
   }
)
public final class BufferSpeed extends Module {
   public final BoolValue speedLimitValue = new BoolValue("SpeedLimit", true);
   public final FloatValue maxSpeedValue = new FloatValue("MaxSpeed", 2.0F, 1.0F, 5.0F);
   public final BoolValue bufferValue = new BoolValue("Buffer", true);
   public final BoolValue stairsValue = new BoolValue("Stairs", true);
   public final FloatValue stairsBoostValue = new FloatValue("StairsBoost", 1.87F, 1.0F, 2.0F);
   public final ListValue stairsModeValue = new ListValue("StairsMode", new String[]{"Old", "New"}, "New");
   public final BoolValue slabsValue = new BoolValue("Slabs", true);
   public final FloatValue slabsBoostValue = new FloatValue("SlabsBoost", 1.87F, 1.0F, 2.0F);
   public final ListValue slabsModeValue = new ListValue("SlabsMode", new String[]{"Old", "New"}, "New");
   public final BoolValue iceValue = new BoolValue("Ice", false);
   public final FloatValue iceBoostValue = new FloatValue("IceBoost", 1.342F, 1.0F, 2.0F);
   public final BoolValue snowValue = new BoolValue("Snow", true);
   public final FloatValue snowBoostValue = new FloatValue("SnowBoost", 1.87F, 1.0F, 2.0F);
   public final BoolValue snowPortValue = new BoolValue("SnowPort", true);
   public final BoolValue wallValue = new BoolValue("Wall", true);
   public final FloatValue wallBoostValue = new FloatValue("WallBoost", 1.87F, 1.0F, 2.0F);
   public final ListValue wallModeValue = new ListValue("WallMode", new String[]{"Old", "New"}, "New");
   public final BoolValue headBlockValue = new BoolValue("HeadBlock", true);
   public final FloatValue headBlockBoostValue = new FloatValue("HeadBlockBoost", 1.87F, 1.0F, 2.0F);
   public final BoolValue slimeValue = new BoolValue("Slime", true);
   public final BoolValue airStrafeValue = new BoolValue("AirStrafe", false);
   public final BoolValue noHurtValue = new BoolValue("NoHurt", true);
   public double speed;
   public boolean down;
   public boolean forceDown;
   public boolean fastHop;
   public boolean hadFastHop;
   public boolean legitHop;

   @EventTarget
   public final void onUpdate(@Nullable UpdateEvent var1) {
      IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP7 != null) {
         if (((47 ^ 68 ^ 46 ^ 64) & (185 ^ 172 ^ 74 ^ 90 ^ -" ".length())) == 0) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP7;
            Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(Speed.class);
            if (module == null) {
               Intrinsics.throwNpe();
            }

            if (!module.getState() && (!(Boolean)this.noHurtValue.get() || iEntityPlayerSP.getHurtTime() <= 0)) {
               WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getEntityBoundingBox().getMinY(), iEntityPlayerSP.getPosZ());
               if (this.forceDown || this.down && yiUYJaQUITtDWf(iEntityPlayerSP.getMotionY(), 0.0) == 0) {
                  iEntityPlayerSP.setMotionY(-1.0);
                  this.down = false;
                  this.forceDown = false;
               }

               if (this.fastHop) {
                  iEntityPlayerSP.setSpeedInAir(0.0211F);
                  this.hadFastHop = true;
                  {}
               } else if (this.hadFastHop) {
                  iEntityPlayerSP.setSpeedInAir(0.02F);
                  this.hadFastHop = false;
               }

               if (MovementUtils.isMoving()
                  && !iEntityPlayerSP.isSneaking()
                  && !iEntityPlayerSP.isInWater()
                  && !MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  label420: {
                     if (!iEntityPlayerSP.getOnGround()) {
                        this.speed = 0.0;
                        if ((Boolean)this.airStrafeValue.get()) {
                           MovementUtils.strafe$default(0.0F, 1, null);
                        }
                     } else {
                        this.fastHop = false;
                        if ((Boolean)this.slimeValue.get()) {
                           net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock5;
                           net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock4;
                           IClassProvider iClassProvider;
                           label364: {
                              IClassProvider iClassProvider4 = MinecraftInstance.classProvider;
                              WBlockPos wBlockPos1 = wBlockPos.down();
                              iClassProvider = iClassProvider4;
                              int i = 0;
                              IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient != null) {
                                 IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos1);
                                 if (iIBlockState != null) {
                                    iBlock4 = iIBlockState.getBlock();
                                    {}
                                    break label364;
                                 }
                              }

                              iBlock4 = null;
                           }

                           IBlock iBlock = iBlock4;
                           if (iClassProvider.isBlockSlime(iBlock)) {
                              break label420;
                           }

                           label358: {
                              iClassProvider = MinecraftInstance.classProvider;
                              int k = 0;
                              IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient1 != null) {
                                 IIBlockState iIBlockState1 = iWorldClient1.getBlockState(wBlockPos);
                                 if (iIBlockState1 != null) {
                                    iBlock5 = iIBlockState1.getBlock();
                                    {}
                                    break label358;
                                 }
                              }

                              iBlock5 = null;
                           }

                           iBlock = iBlock5;
                           if (iClassProvider.isBlockSlime(iBlock)) {
                              break label420;
                           }
                        }

                        if ((Boolean)this.slabsValue.get()) {
                           net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock6;
                           IClassProvider iClassProvider1;
                           label351: {
                              iClassProvider1 = MinecraftInstance.classProvider;
                              int l = 0;
                              IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient2 != null) {
                                 IIBlockState iIBlockState2 = iWorldClient2.getBlockState(wBlockPos);
                                 if (iIBlockState2 != null) {
                                    iBlock6 = iIBlockState2.getBlock();
                                    {}
                                    break label351;
                                 }
                              }

                              iBlock6 = null;
                           }

                           IBlock iBlock1 = iBlock6;
                           if (iClassProvider1.isBlockSlab(iBlock1)) {
                              String string = (String)this.slabsModeValue.get();
                              boolean bl = false;
                              if (string == null) {
                                 throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                              }

                              String string3 = string.toLowerCase();
                              Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                              string = string3;
                              switch (string) {
                                 case "new":
                                    {
                                       {}

                                       this.fastHop = true;
                                       if (this.legitHop) {
                                          iEntityPlayerSP.jump();
                                          iEntityPlayerSP.setOnGround(false);
                                          this.legitHop = false;
                                          return;
                                       }

                                       iEntityPlayerSP.setOnGround(false);
                                       MovementUtils.strafe(0.375F);
                                       iEntityPlayerSP.jump();
                                       iEntityPlayerSP.setMotionY(0.41);
                                       return;
                                    }
                                    
                                 case "old":
                                    {
                                       BufferSpeed bufferSpeed3 = this;
                                       float f = ((Number)this.slabsBoostValue.get()).floatValue();
                                       int j = 0;
                                       iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                       if (iEntityPlayerSP7 == null) {
                                          Intrinsics.throwNpe();
                                       }

                                       IEntityPlayerSP iEntityPlayerSP1 = iEntityPlayerSP7;
                                       iEntityPlayerSP1.setMotionX(iEntityPlayerSP1.getMotionX() * f);
                                       iEntityPlayerSP1.setMotionZ(iEntityPlayerSP1.getMotionX() * f);
                                       access$setSpeed$p(bufferSpeed3, MovementUtils.INSTANCE.getSpeed());
                                       if ((Boolean)access$getSpeedLimitValue$p(bufferSpeed3).get()
                                          && JGmKBfMTsOmUqxjyMYz(
                                                access$getSpeed$p(bufferSpeed3), ((Number)access$getMaxSpeedValue$p(bufferSpeed3).get()).doubleValue()
                                             )
                                             > 0) {
                                          access$setSpeed$p(bufferSpeed3, ((Number)access$getMaxSpeedValue$p(bufferSpeed3).get()).floatValue());
                                       }

                                       return;
                                    }
                              }
                           }
                        }

                        label346:
                        if ((Boolean)this.stairsValue.get()) {
                           net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock7;
                           IClassProvider iClassProvider2;
                           label344: {
                              IClassProvider iClassProvider5 = MinecraftInstance.classProvider;
                              WBlockPos wBlockPos2 = wBlockPos.down();
                              iClassProvider2 = iClassProvider5;
                              int o = 0;
                              IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient3 != null) {
                                 IIBlockState iIBlockState3 = iWorldClient3.getBlockState(wBlockPos2);
                                 if (iIBlockState3 != null) {
                                    iBlock7 = iIBlockState3.getBlock();
                                    {}
                                    break label344;
                                 }
                              }

                              iBlock7 = null;
                           }

                           IBlock iBlock2 = iBlock7;
                           if (!iClassProvider2.isBlockStairs(iBlock2)) {
                              net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock8;
                              label337: {
                                 iClassProvider2 = MinecraftInstance.classProvider;
                                 int m = 0;
                                 IWorldClient iWorldClient4 = MinecraftInstance.mc.getTheWorld();
                                 if (iWorldClient4 != null) {
                                    IIBlockState iIBlockState4 = iWorldClient4.getBlockState(wBlockPos);
                                    if (iIBlockState4 != null) {
                                       iBlock8 = iIBlockState4.getBlock();
                                       {}
                                       break label337;
                                    }
                                 }

                                 iBlock8 = null;
                              }

                              iBlock2 = iBlock8;
                              if (!iClassProvider2.isBlockStairs(iBlock2)) {
                                 break label346;
                              }
                           }

                           String string1 = (String)this.stairsModeValue.get();
                           boolean bl1 = false;
                           if (string1 == null) {
                              throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                           }

                           String string4 = string1.toLowerCase();
                           Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
                           string1 = string4;
                           switch (string1) {
                              case "new":
                                 {
                                    {}

                                    this.fastHop = true;
                                    if (this.legitHop) {
                                       iEntityPlayerSP.jump();
                                       iEntityPlayerSP.setOnGround(false);
                                       this.legitHop = false;
                                       return;
                                    }

                                    iEntityPlayerSP.setOnGround(false);
                                    MovementUtils.strafe(0.375F);
                                    iEntityPlayerSP.jump();
                                    iEntityPlayerSP.setMotionY(0.41);
                                    return;
                                 }
                                 
                              case "old":
                                 {
                                    BufferSpeed bufferSpeed4 = this;
                                    float u = ((Number)this.stairsBoostValue.get()).floatValue();
                                    int ba = 0;
                                    iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP7 == null) {
                                       Intrinsics.throwNpe();
                                    }

                                    IEntityPlayerSP iEntityPlayerSP5 = iEntityPlayerSP7;
                                    iEntityPlayerSP5.setMotionX(iEntityPlayerSP5.getMotionX() * u);
                                    iEntityPlayerSP5.setMotionZ(iEntityPlayerSP5.getMotionX() * u);
                                    access$setSpeed$p(bufferSpeed4, MovementUtils.INSTANCE.getSpeed());
                                    if ((Boolean)access$getSpeedLimitValue$p(bufferSpeed4).get()
                                       && JGmKBfMTsOmUqxjyMYz(
                                             access$getSpeed$p(bufferSpeed4), ((Number)access$getMaxSpeedValue$p(bufferSpeed4).get()).doubleValue()
                                          )
                                          > 0) {
                                       access$setSpeed$p(bufferSpeed4, ((Number)access$getMaxSpeedValue$p(bufferSpeed4).get()).floatValue());
                                    }

                                    return;
                                 }
                           }
                        }

                        this.legitHop = true;
                        if ((Boolean)this.headBlockValue.get()) {
                           net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock9;
                           label328: {
                              WBlockPos wBlockPos3 = wBlockPos.up(2);
                              int p = 0;
                              IWorldClient iWorldClient5 = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient5 != null) {
                                 IIBlockState iIBlockState5 = iWorldClient5.getBlockState(wBlockPos3);
                                 if (iIBlockState5 != null) {
                                    iBlock9 = iIBlockState5.getBlock();
                                    {}
                                    break label328;
                                 }
                              }

                              iBlock9 = null;
                           }

                           if (Intrinsics.areEqual(iBlock9, MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR))) {
                              BufferSpeed bufferSpeed2 = this;
                              float t = ((Number)this.headBlockBoostValue.get()).floatValue();
                              int z = 0;
                              iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                              if (iEntityPlayerSP7 == null) {
                                 Intrinsics.throwNpe();
                              }

                              IEntityPlayerSP iEntityPlayerSP4 = iEntityPlayerSP7;
                              iEntityPlayerSP4.setMotionX(iEntityPlayerSP4.getMotionX() * t);
                              iEntityPlayerSP4.setMotionZ(iEntityPlayerSP4.getMotionX() * t);
                              access$setSpeed$p(bufferSpeed2, MovementUtils.INSTANCE.getSpeed());
                              if ((Boolean)access$getSpeedLimitValue$p(bufferSpeed2).get()
                                 && JGmKBfMTsOmUqxjyMYz(access$getSpeed$p(bufferSpeed2), ((Number)access$getMaxSpeedValue$p(bufferSpeed2).get()).doubleValue())
                                    > 0) {
                                 access$setSpeed$p(bufferSpeed2, ((Number)access$getMaxSpeedValue$p(bufferSpeed2).get()).floatValue());
                              }

                              return;
                           }
                        }

                        label426: {
                           if ((Boolean)this.iceValue.get()) {
                              net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock11;
                              net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock10;
                              label320: {
                                 WBlockPos wBlockPos4 = wBlockPos.down();
                                 int q = 0;
                                 IWorldClient iWorldClient6 = MinecraftInstance.mc.getTheWorld();
                                 if (iWorldClient6 != null) {
                                    IIBlockState iIBlockState6 = iWorldClient6.getBlockState(wBlockPos4);
                                    if (iIBlockState6 != null) {
                                       iBlock10 = iIBlockState6.getBlock();
                                       {}
                                       break label320;
                                    }
                                 }

                                 iBlock10 = null;
                              }

                              if (Intrinsics.areEqual(iBlock10, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE))) {
                                 break label426;
                              }

                              label314: {
                                 WBlockPos wBlockPos5 = wBlockPos.down();
                                 int r = 0;
                                 IWorldClient iWorldClient7 = MinecraftInstance.mc.getTheWorld();
                                 if (iWorldClient7 != null) {
                                    IIBlockState iIBlockState7 = iWorldClient7.getBlockState(wBlockPos5);
                                    if (iIBlockState7 != null) {
                                       iBlock11 = iIBlockState7.getBlock();
                                       {}
                                       break label314;
                                    }
                                 }

                                 iBlock11 = null;
                              }

                              if (Intrinsics.areEqual(iBlock11, MinecraftInstance.classProvider.getBlockEnum(BlockType.ICE_PACKED))) {
                                 break label426;
                              }
                           }

                           if ((Boolean)this.snowValue.get()) {
                              net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock12;
                              label299: {
                                 int n = 0;
                                 IWorldClient iWorldClient8 = MinecraftInstance.mc.getTheWorld();
                                 if (iWorldClient8 != null) {
                                    IIBlockState iIBlockState8 = iWorldClient8.getBlockState(wBlockPos);
                                    if (iIBlockState8 != null) {
                                       iBlock12 = iIBlockState8.getBlock();
                                       {}
                                       break label299;
                                    }
                                 }

                                 iBlock12 = null;
                              }

                              if (Intrinsics.areEqual(iBlock12, MinecraftInstance.classProvider.getBlockEnum(BlockType.SNOW_LAYER))
                                 && (
                                    (Boolean)this.snowPortValue.get()
                                       || JGmKBfMTsOmUqxjyMYz(iEntityPlayerSP.getPosY() - (int)iEntityPlayerSP.getPosY(), 0.125) >= 0
                                 )) {
                                 if (JGmKBfMTsOmUqxjyMYz(iEntityPlayerSP.getPosY() - (int)iEntityPlayerSP.getPosY(), 0.125) >= 0) {
                                    BufferSpeed bufferSpeed = this;
                                    float h = ((Number)this.snowBoostValue.get()).floatValue();
                                    int x = 0;
                                    iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP7 == null) {
                                       Intrinsics.throwNpe();
                                    }

                                    IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP7;
                                    iEntityPlayerSP2.setMotionX(iEntityPlayerSP2.getMotionX() * h);
                                    iEntityPlayerSP2.setMotionZ(iEntityPlayerSP2.getMotionX() * h);
                                    access$setSpeed$p(bufferSpeed, MovementUtils.INSTANCE.getSpeed());
                                    if ((Boolean)access$getSpeedLimitValue$p(bufferSpeed).get()
                                       && JGmKBfMTsOmUqxjyMYz(
                                             access$getSpeed$p(bufferSpeed), ((Number)access$getMaxSpeedValue$p(bufferSpeed).get()).doubleValue()
                                          )
                                          > 0) {
                                       access$setSpeed$p(bufferSpeed, ((Number)access$getMaxSpeedValue$p(bufferSpeed).get()).floatValue());
                                    }

                                    {}
                                 } else {
                                    iEntityPlayerSP.jump();
                                    this.forceDown = true;
                                 }

                                 return;
                              }
                           }

                           label429: {
                              if ((Boolean)this.wallValue.get()) {
                                 String string2 = (String)this.wallModeValue.get();
                                 boolean bl2 = false;
                                 if (string2 == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                 }

                                 String string5 = string2.toLowerCase();
                                 Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toLowerCase()");
                                 string2 = string5;
                                 switch (string2) {
                                    case "new":
                                       {
                                          {}

                                          if (this.isNearBlock() && !iEntityPlayerSP.getMovementInput().getJump()) {
                                             iEntityPlayerSP.jump();
                                             iEntityPlayerSP.setMotionY(0.08);
                                             iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 0.99);
                                             iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionX() * 0.99);
                                             this.down = true;
                                             return;
                                          }
                                       }
                                       break;
                                    case "old":
                                       {
                                          net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock13;
                                          if (iEntityPlayerSP.isCollidedVertically() && this.isNearBlock()) {
                                             break label429;
                                          }

                                          IClassProvider iClassProvider3;
                                          label277: {
                                             IClassProvider iClassProvider6 = MinecraftInstance.classProvider;
                                             WBlockPos wBlockPos6 = new WBlockPos(
                                                iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 2.0, iEntityPlayerSP.getPosZ()
                                             );
                                             iClassProvider3 = iClassProvider6;
                                             int v = 0;
                                             IWorldClient iWorldClient9 = MinecraftInstance.mc.getTheWorld();
                                             if (iWorldClient9 != null) {
                                                IIBlockState iIBlockState9 = iWorldClient9.getBlockState(wBlockPos6);
                                                if (iIBlockState9 != null) {
                                                   iBlock13 = iIBlockState9.getBlock();
                                                   {}
                                                   break label277;
                                                }
                                             }

                                             iBlock13 = null;
                                          }

                                          IBlock iBlock3 = iBlock13;
                                          if (!iClassProvider3.isBlockAir(iBlock3)) {
                                             break label429;
                                          }
                                       }
                                 }
                              }

                              float g = MovementUtils.INSTANCE.getSpeed();
                              if (yiUYJaQUITtDWf(this.speed, g) < 0) {
                                 this.speed = g;
                              }

                              if ((Boolean)this.bufferValue.get() && JGmKBfMTsOmUqxjyMYz(this.speed, 0.2F) > 0) {
                                 this.speed /= 1.02F;
                                 MovementUtils.strafe((float)this.speed);
                                 {}
                              }

                              return;
                           }

                           BufferSpeed bufferSpeed5 = this;
                           float w = ((Number)this.wallBoostValue.get()).floatValue();
                           int bb = 0;
                           iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                           if (iEntityPlayerSP7 == null) {
                              Intrinsics.throwNpe();
                           }

                           IEntityPlayerSP iEntityPlayerSP6 = iEntityPlayerSP7;
                           iEntityPlayerSP6.setMotionX(iEntityPlayerSP6.getMotionX() * w);
                           iEntityPlayerSP6.setMotionZ(iEntityPlayerSP6.getMotionX() * w);
                           access$setSpeed$p(bufferSpeed5, MovementUtils.INSTANCE.getSpeed());
                           if ((Boolean)access$getSpeedLimitValue$p(bufferSpeed5).get()
                              && JGmKBfMTsOmUqxjyMYz(access$getSpeed$p(bufferSpeed5), ((Number)access$getMaxSpeedValue$p(bufferSpeed5).get()).doubleValue())
                                 > 0) {
                              access$setSpeed$p(bufferSpeed5, ((Number)access$getMaxSpeedValue$p(bufferSpeed5).get()).floatValue());
                           }

                           return;
                        }

                        BufferSpeed bufferSpeed1 = this;
                        float s = ((Number)this.iceBoostValue.get()).floatValue();
                        int y = 0;
                        iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP7 == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntityPlayerSP iEntityPlayerSP3 = iEntityPlayerSP7;
                        iEntityPlayerSP3.setMotionX(iEntityPlayerSP3.getMotionX() * s);
                        iEntityPlayerSP3.setMotionZ(iEntityPlayerSP3.getMotionX() * s);
                        access$setSpeed$p(bufferSpeed1, MovementUtils.INSTANCE.getSpeed());
                        if ((Boolean)access$getSpeedLimitValue$p(bufferSpeed1).get()
                           && JGmKBfMTsOmUqxjyMYz(access$getSpeed$p(bufferSpeed1), ((Number)access$getMaxSpeedValue$p(bufferSpeed1).get()).doubleValue()) > 0) {
                           access$setSpeed$p(bufferSpeed1, ((Number)access$getMaxSpeedValue$p(bufferSpeed1).get()).floatValue());
                        }

                        return;
                     }

                     return;
                  }

                  iEntityPlayerSP.jump();
                  iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionY() * 1.132);
                  iEntityPlayerSP.setMotionY(0.08);
                  iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionY() * 1.132);
                  this.down = true;
               } else {
                  this.reset();
               }
            } else {
               this.reset();
            }
         }
      }
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IPacket iPacket = var1.getPacket();
      if (MinecraftInstance.classProvider.isSPacketPlayerPosLook(iPacket)) {
         this.speed = 0.0;
      }
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   public final void reset() {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (null == null) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            this.legitHop = true;
            this.speed = 0.0;
            if (this.hadFastHop) {
               iEntityPlayerSP.setSpeedInAir(0.02F);
               this.hadFastHop = false;
            }
         }
      }
   }

   public final void boost(float var1) {
      int i = 0;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * var1);
      iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionX() * var1);
      access$setSpeed$p(this, MovementUtils.INSTANCE.getSpeed());
      if ((Boolean)access$getSpeedLimitValue$p(this).get()
         && nCmgZajbNHplEOqlx(access$getSpeed$p(this), ((Number)access$getMaxSpeedValue$p(this).get()).doubleValue()) > 0) {
         access$setSpeed$p(this, ((Number)access$getMaxSpeedValue$p(this).get()).floatValue());
      }
   }

   public final boolean isNearBlock() {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      List<WBlockPos> list = new ArrayList<WBlockPos>();
      WBlockPos wBlockPos1;
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      wBlockPos1 = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1, iEntityPlayerSP.getPosZ() - 0.7);
      list.add(wBlockPos1);
      list.add(new WBlockPos(iEntityPlayerSP.getPosX() + 0.7, iEntityPlayerSP.getPosY() + 1, iEntityPlayerSP.getPosZ()));
      list.add(new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1, iEntityPlayerSP.getPosZ() + 0.7));
      list.add(new WBlockPos(iEntityPlayerSP.getPosX() - 0.7, iEntityPlayerSP.getPosY() + 1, iEntityPlayerSP.getPosZ()));

      for (WBlockPos wBlockPos : list) {
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos);
         IAxisAlignedBB iAxisAlignedBB = iIBlockState.getBlock().getCollisionBoundingBox(iWorldClient, wBlockPos, iIBlockState);
         if ((iAxisAlignedBB == null || ERoghjcGCLAbFAJ(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY() + 1) == 0)
               && !iIBlockState.getBlock().isTranslucent(iIBlockState)
               && Intrinsics.areEqual(iIBlockState.getBlock(), MinecraftInstance.classProvider.getBlockEnum(BlockType.WATER))
               && !MinecraftInstance.classProvider.isBlockSlab(iIBlockState.getBlock())
            || Intrinsics.areEqual(iIBlockState.getBlock(), MinecraftInstance.classProvider.getBlockEnum(BlockType.BARRIER))) {
            return true;
         }

         {}
      }

      return false;
   }

   private static int JGmKBfMTsOmUqxjyMYz(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int yiUYJaQUITtDWf(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int nCmgZajbNHplEOqlx(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int ERoghjcGCLAbFAJ(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

    public static double access$getSpeed$p(net.ccbluex.liquidbounce.features.module.modules.movement.BufferSpeed arg0) {
        return arg0.speed;
    }

    public static void access$setSpeed$p(net.ccbluex.liquidbounce.features.module.modules.movement.BufferSpeed arg0, double arg1) {
        arg0.speed = arg1;
    }

    public static net.ccbluex.liquidbounce.value.BoolValue access$getSpeedLimitValue$p(net.ccbluex.liquidbounce.features.module.modules.movement.BufferSpeed arg0) {
        return arg0.speedLimitValue;
    }

    public static net.ccbluex.liquidbounce.value.FloatValue access$getMaxSpeedValue$p(net.ccbluex.liquidbounce.features.module.modules.movement.BufferSpeed arg0) {
        return arg0.maxSpeedValue;
    }

   static {}
}
