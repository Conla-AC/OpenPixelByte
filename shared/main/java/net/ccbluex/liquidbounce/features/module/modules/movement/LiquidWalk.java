package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "LiquidWalk", description = "Allows you to walk on water.", category = ModuleCategory.MOVEMENT, keyBind = 36)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u001aH\u0007J\u0012\u0010\u001b\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u001cH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/LiquidWalk;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "aacFlyValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "getModeValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "nextTick",
         "",
         "noJumpValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "onBlockBB",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/BlockBBEvent;",
         "onJump",
         "Lnet/ccbluex/liquidbounce/event/JumpEvent;",
         "onMove",
         "Lnet/ccbluex/liquidbounce/event/MoveEvent;",
         "onPacket",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class LiquidWalk extends Module {
   @NotNull
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Vanilla", "NCP", "AAC", "AAC3.3.11", "AACFly", "Spartan", "Dolphin"}, "NCP");
   public final BoolValue noJumpValue = new BoolValue("NoJump", false);
   public final FloatValue aacFlyValue = new FloatValue("AACFlyMotion", 0.5F, 0.1F, 1.0F);
   public boolean nextTick;

   @NotNull
   public final ListValue getModeValue() {
      return this.modeValue;
   }

   @EventTarget
   public final void onUpdate(@Nullable UpdateEvent var1) {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP != null && !iEntityPlayerSP.isSneaking()) {
         String string = (String)this.modeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String normalizedMode = string.toLowerCase();
         IBlock iBlock2;
         IBlock iBlock;
         Intrinsics.checkExpressionValueIsNotNull(normalizedMode, "(this as java.lang.String).toLowerCase()");
         string = normalizedMode;
         switch (string) {
            case "spartan":
               {
                  {}

                  if (iEntityPlayerSP.isInWater()) {
                     if (iEntityPlayerSP.isCollidedHorizontally()) {
                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.15);
                        return;
                     }

                     label151: {
                        WBlockPos wBlockPos1 = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1, iEntityPlayerSP.getPosZ());
                        int j = 0;
                        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient != null) {
                           IIBlockState iIBlockState1 = iWorldClient.getBlockState(wBlockPos1);
                           if (iIBlockState1 != null) {
                              iBlock2 = iIBlockState1.getBlock();
                              {}
                              break label151;
                           }
                        }

                        iBlock2 = null;
                     }

                     label146: {
                        iBlock = iBlock2;
                        WBlockPos wBlockPos2 = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.1, iEntityPlayerSP.getPosZ());
                        int k = 0;
                        IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient1 != null) {
                           IIBlockState iIBlockState2 = iWorldClient1.getBlockState(wBlockPos2);
                           if (iIBlockState2 != null) {
                              iBlock2 = iIBlockState2.getBlock();
                              {}
                              break label146;
                           }
                        }

                        iBlock2 = null;
                     }

                     IBlock iBlock1 = iBlock2;
                     if (MinecraftInstance.classProvider.isBlockLiquid(iBlock1)) {
                        iEntityPlayerSP.setMotionY(0.1);
                        {}
                     } else if (MinecraftInstance.classProvider.isBlockLiquid(iBlock)) {
                        iEntityPlayerSP.setMotionY(0.0);
                     }

                     iEntityPlayerSP.setOnGround(true);
                     iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 1.085);
                     iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 1.085);
                     {}

                     return;
                  }
               }

               return;
            case "aac":
               {
                  {}

                  label171: {
                     label138: {
                        WBlockPos wBlockPos = iEntityPlayerSP.getPosition().down();
                        if (!iEntityPlayerSP.getOnGround()) {
                           label135: {
                              int i = 0;
                              IWorldClient waterWorld = MinecraftInstance.mc.getTheWorld();
                               if (waterWorld != null) {
                                 IIBlockState iIBlockState = waterWorld.getBlockState(wBlockPos);
                                 if (iIBlockState != null) {
                                    iBlock2 = iIBlockState.getBlock();
                                    {}
                                    break label135;
                                 }
                              }

                              iBlock2 = null;
                           }

                           if (Intrinsics.areEqual(iBlock2, MinecraftInstance.classProvider.getBlockEnum(BlockType.WATER))) {
                              break label138;
                           }
                        }

                        if (!iEntityPlayerSP.isInWater()) {
                           break label171;
                        }
                     }

                     if (!iEntityPlayerSP.getSprinting()) {
                        iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 0.99999);
                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() * 0.0);
                        iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 0.99999);
                        if (iEntityPlayerSP.isCollidedHorizontally()) {
                           iEntityPlayerSP.setMotionY((int)(iEntityPlayerSP.getPosY() - (int)(iEntityPlayerSP.getPosY() - 1)) / 8.0F);
                           {}
                        }
                     } else {
                        iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 0.99999);
                        iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() * 0.0);
                        iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 0.99999);
                        if (iEntityPlayerSP.isCollidedHorizontally()) {
                           iEntityPlayerSP.setMotionY((int)(iEntityPlayerSP.getPosY() - (int)(iEntityPlayerSP.getPosY() - 1)) / 8.0F);
                        }
                     }

                     if (FMUPGmSyyFl(iEntityPlayerSP.getFallDistance(), 4) >= 0) {
                        iEntityPlayerSP.setMotionY(-0.004);
                        {}
                     } else if (iEntityPlayerSP.isInWater()) {
                        iEntityPlayerSP.setMotionY(0.09);
                     }
                  }

                  if (iEntityPlayerSP.getHurtTime() != 0) {
                     iEntityPlayerSP.setOnGround(false);
                     {}

                     return;
                  }
               }

               return;
            case "ncp":
               

               {}
               break;
            case "vanilla":
               
               break;
            case "aac3.3.11":
               {
                  {}

                  if (iEntityPlayerSP.isInWater()) {
                     iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 1.17);
                     iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 1.17);
                     if (iEntityPlayerSP.isCollidedHorizontally()) {
                        iEntityPlayerSP.setMotionY(0.24);
                        {}
                     } else {
                        IWorldClient surfaceWorld = MinecraftInstance.mc.getTheWorld();
                        if (surfaceWorld == null) {
                           Intrinsics.throwNpe();
                        }

                        if (Intrinsics.areEqual(
                              surfaceWorld.getBlockState(new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.0, iEntityPlayerSP.getPosZ()))
                                 .getBlock(),
                              MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR)
                           )
                           ^ true) {
                           iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.04);
                           {}

                           return;
                        }
                     }

                     return;
                  }
               }

               return;
            case "dolphin":
               {
                  {}

                  if (iEntityPlayerSP.isInWater()) {
                     iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.04F);
                     {}

                     return;
                  }
               }

               return;
            default:
               return;
         }

         if (BlockUtils.collideBlock(iEntityPlayerSP.getEntityBoundingBox(), new net.ccbluex.liquidbounce.features.module.modules.movement.LiquidWalk$onUpdate$Recovered3(MinecraftInstance.classProvider)) && iEntityPlayerSP.isInsideOfMaterial(MinecraftInstance.classProvider.getMaterialEnum(MaterialType.AIR)) && !iEntityPlayerSP.isSneaking()) {
            iEntityPlayerSP.setMotionY(0.08);
            {}
         }
      }
   }

   @EventTarget
   public final void onMove(@NotNull MoveEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      String string = (String)this.modeValue.get();
      String string1 = "aacfly";
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string3 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
      String string2 = string3;
      if (Intrinsics.areEqual(string1, string2)) {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         if (iEntityPlayerSP.isInWater()) {
            var1.setY(((Number)this.aacFlyValue.get()).floatValue());
            IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP1 == null) {
               Intrinsics.throwNpe();
            }

            iEntityPlayerSP1.setMotionY(((Number)this.aacFlyValue.get()).floatValue());
         }
      }
   }

   @EventTarget
   public final void onBlockBB(@NotNull BlockBBEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (MinecraftInstance.mc.getThePlayer() != null) {
         if (MinecraftInstance.classProvider.isBlockLiquid(var1.getBlock())) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (!BlockUtils.collideBlock(iEntityPlayerSP.getEntityBoundingBox(), new net.ccbluex.liquidbounce.features.module.modules.movement.LiquidWalk$onBlockBB$Recovered1(MinecraftInstance.classProvider))) {
               iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               if (!iEntityPlayerSP.isSneaking()) {
                  String string = (String)this.modeValue.get();
                  boolean bl = false;
                  if (string == null) {
                     throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                  }

                  String string1 = string.toLowerCase();
                  Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
                  string = string1;
                  if (!string.equals("ncp") && !string.equals("vanilla")) {
                     return;
                  }

                  var1.setBoundingBox(
                     MinecraftInstance.classProvider
                        .createAxisAlignedBB(var1.getX(), var1.getY(), var1.getZ(), (double)var1.getX() + 1, (double)var1.getY() + 1, (double)var1.getZ() + 1)
                  );
                  {}
               }
            }
         }
      }
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP != null && StringsKt.equals((String)this.modeValue.get(), "NCP", true)) {
         if (MinecraftInstance.classProvider.isCPacketPlayer(var1.getPacket())) {
            ICPacketPlayer iCPacketPlayer = var1.getPacket().asCPacketPlayer();
            if (BlockUtils.collideBlock(
               MinecraftInstance.classProvider
                  .createAxisAlignedBB(
                     iEntityPlayerSP.getEntityBoundingBox().getMaxX(),
                     iEntityPlayerSP.getEntityBoundingBox().getMaxY(),
                     iEntityPlayerSP.getEntityBoundingBox().getMaxZ(),
                     iEntityPlayerSP.getEntityBoundingBox().getMinX(),
                     iEntityPlayerSP.getEntityBoundingBox().getMinY() - 0.01,
                     iEntityPlayerSP.getEntityBoundingBox().getMinZ()
                  ),
               new net.ccbluex.liquidbounce.features.module.modules.movement.LiquidWalk$onPacket$Recovered2(MinecraftInstance.classProvider)
            )) {
               boolean bl;
               if (!this.nextTick) {
                  bl = true;
                  {}
               } else {
                  bl = false;
               }

               this.nextTick = bl;
               if (this.nextTick) {
                  iCPacketPlayer.setY(iCPacketPlayer.getY() - 0.001);
               }
            }
         }
      }
   }

   @EventTarget
   public final void onJump(@NotNull JumpEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if ("   ".length() >= 0) {
            net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock iBlock1;
            label25: {
               IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
               WBlockPos wBlockPos = new WBlockPos(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 0.01, iEntityPlayerSP.getPosZ());
               int i = 0;
               IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
               if (iWorldClient != null) {
                  IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos);
                  if (iIBlockState != null) {
                     iBlock1 = iIBlockState.getBlock();
                     {}
                     break label25;
                  }
               }

               iBlock1 = null;
            }

            IBlock iBlock = iBlock1;
            if ((Boolean)this.noJumpValue.get() && MinecraftInstance.classProvider.isBlockLiquid(iBlock)) {
               var1.cancelEvent();
            }
         }
      }
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }

   private static int FMUPGmSyyFl(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }
}
