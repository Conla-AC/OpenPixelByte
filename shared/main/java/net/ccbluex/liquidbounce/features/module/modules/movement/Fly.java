package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.BlockBBEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.JumpEvent;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StepEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.utils.timer.TickTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;

@ModuleInfo(name = "Fly", description = "Allows you to fly in survival mode.", category = ModuleCategory.MOVEMENT, keyBind = 33)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010:\u001a\u00020\tH\u0002J\b\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020?H\u0007J\b\u0010@\u001a\u00020<H\u0016J\b\u0010A\u001a\u00020<H\u0016J\u0010\u0010B\u001a\u00020<2\u0006\u0010C\u001a\u00020DH\u0007J\u0010\u0010E\u001a\u00020<2\u0006\u0010>\u001a\u00020FH\u0007J\u0010\u0010G\u001a\u00020<2\u0006\u0010>\u001a\u00020HH\u0007J\u0010\u0010I\u001a\u00020<2\u0006\u0010>\u001a\u00020JH\u0007J\u0012\u0010K\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010LH\u0007J\u0010\u0010M\u001a\u00020<2\u0006\u0010C\u001a\u00020NH\u0007J\u0012\u0010O\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010PH\u0007J\u0010\u0010Q\u001a\u00020<2\u0006\u0010R\u001a\u00020\tH\u0002J\u0010\u0010S\u001a\u00020<2\u0006\u0010R\u001a\u00020\tH\u0002J\u0010\u0010T\u001a\u00020<2\u0006\u0010U\u001a\u00020\u0004H\u0002J\u0010\u0010V\u001a\u00020<2\u0006\u0010W\u001a\u00020\u0017H\u0002J\u0010\u0010X\u001a\u00020<2\u0006\u0010W\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u000e\u00107\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Y",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/movement/Fly;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "aac3delay",
         "",
         "aac3glideDelay",
         "aacFast",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "aacJump",
         "",
         "aacMotion",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "aacMotion2",
         "aacSpeedValue",
         "boostHypixelState",
         "cubecraft2TickTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/TickTimer;",
         "cubecraftTeleportTickTimer",
         "failedStart",
         "",
         "flyTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "freeHypixelPitch",
         "",
         "freeHypixelTimer",
         "freeHypixelYaw",
         "groundTimer",
         "hypixelBoost",
         "hypixelBoostDelay",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "hypixelBoostTimer",
         "hypixelTimer",
         "lastDistance",
         "markValue",
         "mineSecureVClipTimer",
         "mineplexSpeedValue",
         "mineplexTimer",
         "minesuchtTP",
         "",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "getModeValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "moveSpeed",
         "ncpMotionValue",
         "neruxVaceTicks",
         "noFlag",
         "noPacketModify",
         "redeskyHeight",
         "spartanTimer",
         "startY",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "vanillaKickBypassValue",
         "vanillaSpeedValue",
         "wasDead",
         "calculateGround",
         "handleVanillaKickBypass",
         "",
         "onBB",
         "event",
         "Lnet/ccbluex/liquidbounce/event/BlockBBEvent;",
         "onDisable",
         "onEnable",
         "onJump",
         "e",
         "Lnet/ccbluex/liquidbounce/event/JumpEvent;",
         "onMotion",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "onMove",
         "Lnet/ccbluex/liquidbounce/event/MoveEvent;",
         "onPacket",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "onRender3D",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "onStep",
         "Lnet/ccbluex/liquidbounce/event/StepEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "redeskyHClip1",
         "horizontal",
         "redeskyHClip2",
         "redeskySpeed",
         "speed",
         "redeskyVClip1",
         "vertical",
         "redeskyVClip2",
         "LiquidBounce"
   }
)
public final class Fly extends Module {
   @NotNull
   public final ListValue modeValue = new ListValue(
      "Mode",
      new String[]{
         "Vanilla",
         "SmoothVanilla",
         "NCP",
         "OldNCP",
         "AAC1.9.10",
         "AAC3.0.5",
         "AAC3.1.6-Gomme",
         "AAC3.3.12",
         "AAC3.3.12-Glide",
         "AAC3.3.13",
         "CubeCraft",
         "Hypixel",
         "BoostHypixel",
         "FreeHypixel",
         "Rewinside",
         "TeleportRewinside",
         "Mineplex",
         "NeruxVace",
         "Minesucht",
         "Redesky",
         "Spartan",
         "Spartan2",
         "BugSpartan",
         "MineSecure",
         "HawkEye",
         "HAC",
         "WatchCat",
         "Jetpack",
         "KeepAlive",
         "Flag"
      },
      "Vanilla"
   );
   public final FloatValue vanillaSpeedValue = new FloatValue("VanillaSpeed", 2.0F, 0.0F, 5.0F);
   public final BoolValue vanillaKickBypassValue = new BoolValue("VanillaKickBypass", false);
   public final FloatValue ncpMotionValue = new FloatValue("NCPMotion", 0.0F, 0.0F, 1.0F);
   public final FloatValue aacSpeedValue = new FloatValue("AAC1.9.10-Speed", 0.3F, 0.0F, 1.0F);
   public final BoolValue aacFast = new BoolValue("AAC3.0.5-Fast", true);
   public final FloatValue aacMotion = new FloatValue("AAC3.3.12-Motion", 10.0F, 0.1F, 10.0F);
   public final FloatValue aacMotion2 = new FloatValue("AAC3.3.13-Motion", 10.0F, 0.1F, 10.0F);
   public final BoolValue hypixelBoost = new BoolValue("Hypixel-Boost", true);
   public final IntegerValue hypixelBoostDelay = new IntegerValue("Hypixel-BoostDelay", 1200, 0, 2000);
   public final FloatValue hypixelBoostTimer = new FloatValue("Hypixel-BoostTimer", 1.0F, 0.0F, 5.0F);
   public final FloatValue mineplexSpeedValue = new FloatValue("MineplexSpeed", 1.0F, 0.5F, 10.0F);
   public final IntegerValue neruxVaceTicks = new IntegerValue("NeruxVace-Ticks", 6, 0, 20);
   public final FloatValue redeskyHeight = new FloatValue("Redesky-Height", 4.0F, 1.0F, 7.0F);
   public final BoolValue markValue = new BoolValue("Mark", true);
   public double startY;
   public final MSTimer flyTimer = new MSTimer();
   public final MSTimer groundTimer = new MSTimer();
   public boolean noPacketModify;
   public double aacJump;
   public int aac3delay;
   public int aac3glideDelay;
   public boolean noFlag;
   public final MSTimer mineSecureVClipTimer = new MSTimer();
   public final TickTimer spartanTimer = new TickTimer();
   public long minesuchtTP;
   public final MSTimer mineplexTimer = new MSTimer();
   public boolean wasDead;
   public final TickTimer hypixelTimer = new TickTimer();
   public int boostHypixelState = 1;
   public double moveSpeed;
   public double lastDistance;
   public boolean failedStart;
   public final TickTimer cubecraft2TickTimer = new TickTimer();
   public final TickTimer cubecraftTeleportTickTimer = new TickTimer();
   public final TickTimer freeHypixelTimer = new TickTimer();
   public float freeHypixelYaw;
   public float freeHypixelPitch;

   @NotNull
   public final ListValue getModeValue() {
      return this.modeValue;
   }

   @Override
   public void onEnable() {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (null == null) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            this.flyTimer.reset();
            this.noPacketModify = true;
            double d = iEntityPlayerSP.getPosX();
            double e = iEntityPlayerSP.getPosY();
            double f = iEntityPlayerSP.getPosZ();
            String string = (String)this.modeValue.get();
            Fly fly = this;
            boolean bl = false;
            boolean bl1 = false;
            Fly fly1 = fly;
            int i = 0;
            String string1 = string;
            int j = 0;
            if (string1 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string2 = string1.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
            string1 = string2;
            switch (string1) {
               case "bugspartan":
                  {
                     {}

                     j = 0;
                     byte k = 64;

                     while (j <= k) {
                        MinecraftInstance.mc
                           .getNetHandler()
                           .addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.049, f, false));
                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, f, false));
                        j++;
                        {}
                     }

                     MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.1, f, true));
                     iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 0.1);
                     iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 0.1);
                     iEntityPlayerSP.swingItem();
                     {}
                  }
                  break;
               case "oldncp":
                  {
                     {}

                     if (!iEntityPlayerSP.getOnGround()) {
                        {}
                     } else {
                        j = 0;
                        byte h = 3;

                        while (j <= h) {
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 1.01, f, false));
                           MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, f, false));
                           j++;
                           {}
                        }

                        iEntityPlayerSP.jump();
                        iEntityPlayerSP.swingItem();
                        {}
                     }
                  }
                  break;
               case "infinitycubecraft":
                  {
                     {}

                     ClientUtils.displayChatMessage("§8[§c§lCubeCraft-§a§lFly§8] §aPlace a block before landing.");
                     {}
                  }
                  break;
               case "ncp":
                  {
                     {}

                     if (!iEntityPlayerSP.getOnGround()) {
                        {}
                     } else {
                        j = 0;
                        byte c = 64;

                        while (j <= c) {
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.049, f, false));
                           MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, f, false));
                           j++;
                           {}
                        }

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 0.1, f, true));
                        iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 0.1);
                        iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 0.1);
                        iEntityPlayerSP.swingItem();
                        {}
                     }
                  }
                  break;
               case "infinityvcubecraft":
                  {
                     {}

                     ClientUtils.displayChatMessage("§8[§c§lCubeCraft-§a§lFly§8] §aPlace a block before landing.");
                     iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 2, iEntityPlayerSP.getPosZ());
                     {}
                  }
                  break;
               case "redesky":
                  {
                     {}

                     iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     if (iEntityPlayerSP1.getOnGround()) {
                        fly1.redeskyVClip1(((Number)fly1.redeskyHeight.get()).floatValue());
                     }
                  }
                  break;
               case "boosthypixel":
                  {
                     {}

                     if (!iEntityPlayerSP.getOnGround()) {
                        {}
                     } else {
                        j = 0;
                        byte b = 9;

                        while (j <= b) {
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(
                                 MinecraftInstance.classProvider
                                    .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ(), true)
                              );
                           j++;
                           {}
                        }

                        double g = 3.0125;

                        while (IrtIZqjIHMoA(g, 0) > 0) {
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(
                                 MinecraftInstance.classProvider
                                    .createCPacketPlayerPosition(
                                       iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.0624986421, iEntityPlayerSP.getPosZ(), false
                                    )
                              );
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(
                                 MinecraftInstance.classProvider
                                    .createCPacketPlayerPosition(
                                       iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.0625, iEntityPlayerSP.getPosZ(), false
                                    )
                              );
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(
                                 MinecraftInstance.classProvider
                                    .createCPacketPlayerPosition(
                                       iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.0624986421, iEntityPlayerSP.getPosZ(), false
                                    )
                              );
                           MinecraftInstance.mc
                              .getNetHandler()
                              .addToSendQueue(
                                 MinecraftInstance.classProvider
                                    .createCPacketPlayerPosition(
                                       iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.3579E-6, iEntityPlayerSP.getPosZ(), false
                                    )
                              );
                           g -= 0.0624986421;
                           {}
                        }

                        MinecraftInstance.mc
                           .getNetHandler()
                           .addToSendQueue(
                              MinecraftInstance.classProvider
                                 .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ(), true)
                           );
                        iEntityPlayerSP.jump();
                        iEntityPlayerSP.setPosY(iEntityPlayerSP.getPosY() + 0.42F);
                        fly1.boostHypixelState = 1;
                        fly1.moveSpeed = 0.1;
                        fly1.lastDistance = 0.0;
                        fly1.failedStart = false;
                        {}
                     }
                  }
            }

            this.startY = iEntityPlayerSP.getPosY();
            this.aacJump = -3.8;
            this.noPacketModify = false;
            if (StringsKt.equals(string, "freehypixel", true)) {
               this.freeHypixelTimer.reset();
               iEntityPlayerSP.setPositionAndUpdate(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.42, iEntityPlayerSP.getPosZ());
               this.freeHypixelYaw = iEntityPlayerSP.getRotationYaw();
               this.freeHypixelPitch = iEntityPlayerSP.getRotationPitch();
            }

            super.onEnable();
         }
      }
   }

   @Override
   public void onDisable() {
      this.wasDead = false;
      this.redeskySpeed(0);
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 != null) {
         if (" ".length() != "   ".length()) {
            IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
            this.noFlag = false;
            String string = (String)this.modeValue.get();
            String string1 = string;
            boolean bl = false;
            if (string1 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string2 = string1.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toUpperCase()");
            if (!StringsKt.startsWith$default(string2, "AAC", false, 2, null)
               && !StringsKt.equals(string, "Hypixel", true)
               && !StringsKt.equals(string, "CubeCraft", true)) {
               iEntityPlayerSP.setMotionX(0.0);
               iEntityPlayerSP.setMotionY(0.0);
               iEntityPlayerSP.setMotionZ(0.0);
            }

            if (StringsKt.equals(string, "Redesky", true)) {
               this.redeskyHClip2(0.0);
            }

            iEntityPlayerSP.getCapabilities().setFlying(false);
            MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
            iEntityPlayerSP.setSpeedInAir(0.02F);
         }
      }
   }

   @EventTarget
   public final void onUpdate(@Nullable UpdateEvent var1) {
      float f = ((Number)this.vanillaSpeedValue.get()).floatValue();
      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP2;
      Fly fly = this;
      boolean bl = false;
      boolean bl1 = false;
      Fly fly1 = fly;
      int i = 0;
      String string = (String)fly1.modeValue.get();
      int j = 0;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "spartan":
            {
               {}

               iEntityPlayerSP.setMotionY(0.0);
               fly1.spartanTimer.update();
               if (fly1.spartanTimer.hasTimePassed(12)) {
                  MinecraftInstance.mc
                     .getNetHandler()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 8, iEntityPlayerSP.getPosZ(), true)
                     );
                  MinecraftInstance.mc
                     .getNetHandler()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 8, iEntityPlayerSP.getPosZ(), true)
                     );
                  fly1.spartanTimer.reset();
                  {}
               }
            }
            break;
         case "teleportrewinside":
            {
               {}

               WVec3 wVec38 = new WVec3(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ());
               float be = -iEntityPlayerSP.getRotationYaw();
               float bf = -iEntityPlayerSP.getRotationPitch();
               double bg = 9.9;
               double bh = Math.toRadians(be);
               boolean bl4 = false;
               double l = Math.sin(bh);
               bh = Math.toRadians(bf);
               l = l;
               bl4 = false;
               double m = Math.cos(bh);
               double bk = l * m * bg + wVec38.getXCoord();
               bh = Math.toRadians(bf);
               l = bk;
               bl4 = false;
               m = Math.sin(bh);
               double bn = m * bg + wVec38.getYCoord();
               bh = Math.toRadians(be);
               m = bn;
               l = l;
               bl4 = false;
               double n = Math.cos(bh);
               bh = Math.toRadians(bf);
               n = n;
               m = m;
               l = l;
               bl4 = false;
               double o = Math.cos(bh);
               double x = n * o * bg + wVec38.getZCoord();
               double y = m;
               double z = l;
               WVec3 wVec39 = new WVec3(z, y, x);
               MinecraftInstance.mc
                  .getNetHandler()
                  .addToSendQueue(
                     MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec39.getXCoord(), iEntityPlayerSP.getPosY() + 2, wVec39.getZCoord(), true)
                  );
               MinecraftInstance.mc
                  .getNetHandler()
                  .addToSendQueue(
                     MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec38.getXCoord(), iEntityPlayerSP.getPosY() + 2, wVec38.getZCoord(), true)
                  );
               iEntityPlayerSP.setMotionY(0.0);
               {}
            }
            break;
         case "keepalive":
            {
               {}

               MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketKeepAlive());
               iEntityPlayerSP.getCapabilities().setFlying(false);
               iEntityPlayerSP.setMotionY(0.0);
               iEntityPlayerSP.setMotionX(0.0);
               iEntityPlayerSP.setMotionZ(0.0);
               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + f);
               }

               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() - f);
               }

               MovementUtils.strafe(f);
               {}
            }
            break;
         case "jetpack":
            {
               {}

               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.15);
                  iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 1.1);
                  iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 1.1);
                  {}
               }
            }
            break;
         case "bugspartan":
            {
               {}

               iEntityPlayerSP.getCapabilities().setFlying(false);
               iEntityPlayerSP.setMotionY(0.0);
               iEntityPlayerSP.setMotionX(0.0);
               iEntityPlayerSP.setMotionZ(0.0);
               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + f);
               }

               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() - f);
               }

               MovementUtils.strafe(f);
               {}
            }
            break;
         case "mineplex":
            {
               {}

               if (iEntityPlayerSP.getInventory().getCurrentItemInHand() == null) {
                  if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown() && fly1.mineplexTimer.hasTimePassed(100L)) {
                     iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 0.6, iEntityPlayerSP.getPosZ());
                     fly1.mineplexTimer.reset();
                  }

                  iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP2 == null) {
                     Intrinsics.throwNpe();
                  }

                  if (iEntityPlayerSP2.isSneaking() && fly1.mineplexTimer.hasTimePassed(100L)) {
                     iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() - 0.6, iEntityPlayerSP.getPosZ());
                     fly1.mineplexTimer.reset();
                  }

                  WBlockPos wBlockPos1;
                  double bo = iEntityPlayerSP.getPosX();
                  IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP1 == null) {
                     Intrinsics.throwNpe();
                  }

                  wBlockPos1 = new WBlockPos(
                     bo, iEntityPlayerSP1.getEntityBoundingBox().getMinY() - 1, iEntityPlayerSP.getPosZ()
                  );
                  WBlockPos wBlockPos = wBlockPos1;
                  WVec3 wVec32 = new WVec3(wBlockPos);
                  double h = 0.4;
                  double t = 0.4;
                  double u = 0.4;
                  int bi = 0;
                  wVec32 = new WVec3(wVec32.getXCoord() + h, wVec32.getYCoord() + t, wVec32.getZCoord() + u);
                  WVec3 wVec37 = new WVec3(MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.UP).getDirectionVec());
                  int bb = 0;
                  WVec3 wVec34 = wVec32;
                  double k = wVec37.getXCoord();
                  double v = wVec37.getYCoord();
                  double bj = wVec37.getZCoord();
                  int w = 0;
                  WVec3 wVec31 = new WVec3(wVec34.getXCoord() + k, wVec34.getYCoord() + v, wVec34.getZCoord() + bj);
                  IPlayerControllerMP iPlayerControllerMP = MinecraftInstance.mc.getPlayerController();
                  IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                  if (iWorldClient == null) {
                     Intrinsics.throwNpe();
                  }

                  IItemStack iItemStack = iEntityPlayerSP.getInventory().getCurrentItemInHand();
                  if (iItemStack == null) {
                     Intrinsics.throwNpe();
                  }

                  iPlayerControllerMP.onPlayerRightClick(
                     iEntityPlayerSP,
                     iWorldClient,
                     iItemStack,
                     wBlockPos,
                     MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.UP),
                     new WVec3(wVec31.getXCoord() * 0.4F, wVec31.getYCoord() * 0.4F, wVec31.getZCoord() * 0.4F)
                  );
                  MovementUtils.strafe(0.27F);
                  MinecraftInstance.mc.getTimer().setTimerSpeed(1 + ((Number)fly1.mineplexSpeedValue.get()).floatValue());
                  {}
               } else {
                  MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
                  fly1.setState(false);
                  ClientUtils.displayChatMessage("§8[§c§lMineplex-§a§lFly§8] §aSelect an empty slot to fly.");
                  {}
               }
            }
            break;
         case "cubecraft":
            {
               {}

               MinecraftInstance.mc.getTimer().setTimerSpeed(0.6F);
               fly1.cubecraftTeleportTickTimer.update();
               {}
            }
            break;
         case "oldncp":
            {
               {}

               if (qkFSeIvbJJA(fly1.startY, iEntityPlayerSP.getPosY()) > 0) {
                  iEntityPlayerSP.setMotionY(-1.0E-33);
               }

               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(-0.2);
               }

               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown() && wZMRFVRbkmRL(iEntityPlayerSP.getPosY(), fly1.startY - 0.1) < 0) {
                  iEntityPlayerSP.setMotionY(0.2);
               }

               MovementUtils.strafe$default(0.0F, 1, null);
               {}
            }
            break;
         case "freehypixel":
            {
               {}

               if (fly1.freeHypixelTimer.hasTimePassed(10)) {
                  iEntityPlayerSP.getCapabilities().setFlying(true);
                  {}
               } else {
                  iEntityPlayerSP.setRotationYaw(fly1.freeHypixelYaw);
                  iEntityPlayerSP.setRotationPitch(fly1.freeHypixelPitch);
                  iEntityPlayerSP.setMotionY(0.0);
                  iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionY());
                  iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionZ());
                  if (wZMRFVRbkmRL(fly1.startY, new BigDecimal(iEntityPlayerSP.getPosY()).setScale(3, RoundingMode.HALF_DOWN).doubleValue()) == 0) {
                     fly1.freeHypixelTimer.update();
                     {}
                  }
               }
            }
            break;
         case "aac3.3.12-glide":
            {
               {}

               if (!iEntityPlayerSP.getOnGround()) {
                  j = fly1.aac3glideDelay++;
               }

               if (fly1.aac3glideDelay == 2) {
                  MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
               }

               if (fly1.aac3glideDelay == 12) {
                  MinecraftInstance.mc.getTimer().setTimerSpeed(0.1F);
               }

               if (fly1.aac3glideDelay >= 12 && !iEntityPlayerSP.getOnGround()) {
                  fly1.aac3glideDelay = 0;
                  iEntityPlayerSP.setMotionY(0.015);
                  {}
               }
            }
            break;
         case "hac":
            {
               {}

               iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() * 0.8);
               iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() * 0.8);
               double bm;
               if (wZMRFVRbkmRL(iEntityPlayerSP.getMotionY(), -0.42) <= 0) {
                  bm = 0.42;
                  {}
               } else {
                  bm = -0.42;
               }

               iEntityPlayerSP.setMotionY(bm);
               {}
            }
            break;
         case "ncp":
            {
               {}

               iEntityPlayerSP.setMotionY(-((Number)fly1.ncpMotionValue.get()).floatValue());
               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(-0.5);
               }

               MovementUtils.strafe$default(0.0F, 1, null);
               {}
            }
            break;
         case "flag":
            {
               {}

               IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
               IClassProvider iClassProvider = MinecraftInstance.classProvider;
               double bq = iEntityPlayerSP.getPosX() + iEntityPlayerSP.getMotionX() * 999;
               double br = iEntityPlayerSP.getPosY();
               double bs;
               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  bs = 1.5624;
                  {}
               } else {
                  bs = 1.0E-8;
               }

               br += bs;
               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  bs = 0.0624;
                  {}
               } else {
                  bs = 2.0E-8;
               }

               iINetHandlerPlayClient.addToSendQueue(
                  iClassProvider.createCPacketPlayerPosLook(
                     bq,
                     br - bs,
                     iEntityPlayerSP.getPosZ() + iEntityPlayerSP.getMotionZ() * 999,
                     iEntityPlayerSP.getRotationYaw(),
                     iEntityPlayerSP.getRotationPitch(),
                     true
                  )
               );
               MinecraftInstance.mc
                  .getNetHandler()
                  .addToSendQueue(
                     MinecraftInstance.classProvider
                        .createCPacketPlayerPosLook(
                           iEntityPlayerSP.getPosX() + iEntityPlayerSP.getMotionX() * 999,
                           iEntityPlayerSP.getPosY() - 6969,
                           iEntityPlayerSP.getPosZ() + iEntityPlayerSP.getMotionZ() * 999,
                           iEntityPlayerSP.getRotationYaw(),
                           iEntityPlayerSP.getRotationPitch(),
                           true
                        )
                  );
               iEntityPlayerSP.setPosition(
                  iEntityPlayerSP.getPosX() + iEntityPlayerSP.getMotionX() * 11,
                  iEntityPlayerSP.getPosY(),
                  iEntityPlayerSP.getPosZ() + iEntityPlayerSP.getMotionZ() * 11
               );
               iEntityPlayerSP.setMotionY(0.0);
               {}
            }
            break;
         case "aac3.1.6-gomme":
            {
               {}

               iEntityPlayerSP.getCapabilities().setFlying(true);
               if (fly1.aac3delay == 2) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + 0.05);
                  {}
               } else if (fly1.aac3delay > 2) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() - 0.05);
                  fly1.aac3delay = 0;
               }

               j = fly1.aac3delay++;
               if (!fly1.noFlag) {
                  MinecraftInstance.mc
                     .getNetHandler()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(
                              iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ(), iEntityPlayerSP.getOnGround()
                           )
                     );
               }

               if (wZMRFVRbkmRL(iEntityPlayerSP.getPosY(), 0.0) <= 0) {
                  fly1.noFlag = true;
                  {}
               }
            }
            break;
         case "vanilla":
            {
               {}

               iEntityPlayerSP.getCapabilities().setFlying(false);
               iEntityPlayerSP.setMotionY(0.0);
               iEntityPlayerSP.setMotionX(0.0);
               iEntityPlayerSP.setMotionZ(0.0);
               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() + f);
               }

               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(iEntityPlayerSP.getMotionY() - f);
               }

               MovementUtils.strafe(f);
               fly1.handleVanillaKickBypass();
               {}
            }
            break;
         case "neruxvace":
            {
               {}

               if (!iEntityPlayerSP.getOnGround()) {
                  j = fly1.aac3glideDelay++;
               }

               if (fly1.aac3glideDelay >= ((Number)fly1.neruxVaceTicks.get()).intValue() && !iEntityPlayerSP.getOnGround()) {
                  fly1.aac3glideDelay = 0;
                  iEntityPlayerSP.setMotionY(0.015);
                  {}
               }
            }
            break;
         case "aac3.0.5":
            {
               {}

               if (fly1.aac3delay == 2) {
                  iEntityPlayerSP.setMotionY(0.1);
                  {}
               } else if (fly1.aac3delay > 2) {
                  fly1.aac3delay = 0;
               }

               if ((Boolean)fly1.aacFast.get()) {
                  if (BLxLGbHdmqcgQKyzO(iEntityPlayerSP.getMovementInput().getMoveStrafe(), 0.0F) == 0) {
                     iEntityPlayerSP.setJumpMovementFactor(0.08F);
                     {}
                  } else {
                     iEntityPlayerSP.setJumpMovementFactor(0.0F);
                  }
               }

               j = fly1.aac3delay++;
               {}
            }
            break;
         case "minesecure":
            {
               {}

               iEntityPlayerSP.getCapabilities().setFlying(false);
               if (!MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  iEntityPlayerSP.setMotionY(-0.01);
               }

               iEntityPlayerSP.setMotionX(0.0);
               iEntityPlayerSP.setMotionZ(0.0);
               MovementUtils.strafe(f);
               if (fly1.mineSecureVClipTimer.hasTimePassed(150L) && MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  MinecraftInstance.mc
                     .getNetHandler()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 5, iEntityPlayerSP.getPosZ(), false)
                     );
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(0.5, -1000.0, 0.5, false));
                  double ba = Math.toRadians(iEntityPlayerSP.getRotationYaw());
                  boolean bl2 = false;
                  double bc = -Math.sin(ba) * 0.4;
                  boolean bl3 = false;
                  double bd = Math.cos(ba) * 0.4;
                  iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX() + bc, iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ() + bd);
                  fly1.mineSecureVClipTimer.reset();
                  {}
               }
            }
            break;
         case "watchcat":
            {
               {}

               MovementUtils.strafe(0.15F);
               iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP2.setSprinting(true);
               if (wZMRFVRbkmRL(iEntityPlayerSP.getPosY(), fly1.startY + 2) < 0) {
                  iEntityPlayerSP.setMotionY(Math.random() * 0.5);
                  {}
               } else if (qkFSeIvbJJA(fly1.startY, iEntityPlayerSP.getPosY()) > 0) {
                  MovementUtils.strafe(0.0F);
                  {}
               }
            }
            break;
         case "hawkeye":
            {
               {}

               double bp;
               if (wZMRFVRbkmRL(iEntityPlayerSP.getMotionY(), -0.42) <= 0) {
                  bp = 0.42;
                  {}
               } else {
                  bp = -0.42;
               }

               iEntityPlayerSP.setMotionY(bp);
               {}
            }
            break;
         case "minesucht":
            {
               {}

               double d = iEntityPlayerSP.getPosX();
               double e = iEntityPlayerSP.getPosY();
               double g = iEntityPlayerSP.getPosZ();
               if (!MinecraftInstance.mc.getGameSettings().getKeyBindForward().isKeyDown()) {
                  {}
               } else if (ziQvBbWmoRUgUdh(System.currentTimeMillis() - fly1.minesuchtTP, 99) > 0) {
                  WVec3 wVec3 = iEntityPlayerSP.getPositionEyes(0.0F);
                  iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP2 == null) {
                     Intrinsics.throwNpe();
                  }

                  WVec3 wVec35 = iEntityPlayerSP2.getLook(0.0F);
                  WVec3 wVec36 = wVec3;
                  double p = wVec35.getXCoord() * 7;
                  double q = wVec35.getYCoord() * 7;
                  double r = wVec35.getZCoord() * 7;
                  int s = 0;
                  WVec3 wVec33 = new WVec3(wVec36.getXCoord() + p, wVec36.getYCoord() + q, wVec36.getZCoord() + r);
                  if (qkFSeIvbJJA(iEntityPlayerSP.getFallDistance(), 0.8) > 0) {
                     iEntityPlayerSP.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 50, g, false));
                     iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                     }

                     iEntityPlayerSP2.fall(100.0F, 100.0F);
                     iEntityPlayerSP.setFallDistance(0.0F);
                     iEntityPlayerSP.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e + 20, g, true));
                  }

                  iEntityPlayerSP.getSendQueue()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(wVec33.getXCoord(), iEntityPlayerSP.getPosY() + 50, wVec33.getZCoord(), true)
                     );
                  iEntityPlayerSP.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, g, false));
                  iEntityPlayerSP.getSendQueue()
                     .addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(wVec33.getXCoord(), e, wVec33.getZCoord(), true));
                  iEntityPlayerSP.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, g, false));
                  fly1.minesuchtTP = System.currentTimeMillis();
                  {}
               } else {
                  iEntityPlayerSP.getSendQueue()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY(), iEntityPlayerSP.getPosZ(), false)
                     );
                  iEntityPlayerSP.getSendQueue().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, e, g, true));
                  {}
               }
            }
            break;
         case "redesky":
            {
               {}

               MinecraftInstance.mc.getTimer().setTimerSpeed(0.3F);
               fly1.redeskyHClip2(7.0);
               fly1.redeskyVClip2(10.0);
               fly1.redeskyVClip1(-0.5F);
               fly1.redeskyHClip1(2.0);
               fly1.redeskySpeed(1);
               iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP2.setMotionY(-0.01);
            }
            break;
         case "hypixel":
            {
               {}

               j = ((Number)fly1.hypixelBoostDelay.get()).intValue();
               if ((Boolean)fly1.hypixelBoost.get() && !fly1.flyTimer.hasTimePassed(j)) {
                  MinecraftInstance.mc
                     .getTimer()
                     .setTimerSpeed(1.0F + ((Number)fly1.hypixelBoostTimer.get()).floatValue() * ((float)fly1.flyTimer.hasTimeLeft(j) / j));
               }

               fly1.hypixelTimer.update();
               if (fly1.hypixelTimer.hasTimePassed(2)) {
                  iEntityPlayerSP.setPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 1.0E-5, iEntityPlayerSP.getPosZ());
                  fly1.hypixelTimer.reset();
                  {}
               }
            }
            break;
         case "aac1.9.10":
            {
               {}

               if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                  fly1.aacJump += 0.2;
               }

               if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                  fly1.aacJump -= 0.2;
               }

               if (qkFSeIvbJJA(fly1.startY + fly1.aacJump, iEntityPlayerSP.getPosY()) > 0) {
                  MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayer(true));
                  iEntityPlayerSP.setMotionY(0.8);
                  MovementUtils.strafe(((Number)fly1.aacSpeedValue.get()).floatValue());
               }

               MovementUtils.strafe$default(0.0F, 1, null);
               {}
            }
            break;
         case "smoothvanilla":
            {
               {}

               iEntityPlayerSP.getCapabilities().setFlying(true);
               fly1.handleVanillaKickBypass();
               {}
            }
            break;
         case "aac3.3.12":
            {
               {}

               if (wZMRFVRbkmRL(iEntityPlayerSP.getPosY(), -70) < 0) {
                  iEntityPlayerSP.setMotionY(((Number)fly1.aacMotion.get()).floatValue());
               }

               MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
               if (Keyboard.isKeyDown(29)) {
                  MinecraftInstance.mc.getTimer().setTimerSpeed(0.2F);
                  MinecraftInstance.mc.setRightClickDelayTimer(0);
                  {}
               }
            }
            break;
         case "aac3.3.13":
            {
               {}

               if (iEntityPlayerSP.isDead()) {
                  fly1.wasDead = true;
               }

               if (fly1.wasDead || iEntityPlayerSP.getOnGround()) {
                  fly1.wasDead = false;
                  iEntityPlayerSP.setMotionY(((Number)fly1.aacMotion2.get()).floatValue());
                  iEntityPlayerSP.setOnGround(false);
               }

               MinecraftInstance.mc.getTimer().setTimerSpeed(1.0F);
               if (Keyboard.isKeyDown(29)) {
                  MinecraftInstance.mc.getTimer().setTimerSpeed(0.2F);
                  MinecraftInstance.mc.setRightClickDelayTimer(0);
                  {}
               }
            }
            break;
         case "spartan2":
            {
               {}

               MovementUtils.strafe(0.264F);
               if (iEntityPlayerSP.getTicksExisted() % 8 == 0) {
                  iEntityPlayerSP.getSendQueue()
                     .addToSendQueue(
                        MinecraftInstance.classProvider
                           .createCPacketPlayerPosition(iEntityPlayerSP.getPosX(), iEntityPlayerSP.getPosY() + 10, iEntityPlayerSP.getPosZ(), true)
                     );
                  {}
               }
            }
      }
   }

   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (StringsKt.equals((String)this.modeValue.get(), "boosthypixel", true)) {
         switch (var1.getEventState()) {
            case PRE:
               this.hypixelTimer.update();
               if (this.hypixelTimer.hasTimePassed(2)) {
                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP2 == null) {
                     Intrinsics.throwNpe();
                  }

                  double j = iEntityPlayerSP2.getPosX();
                  IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP5 == null) {
                     Intrinsics.throwNpe();
                  }

                  double k = iEntityPlayerSP5.getPosY() + 1.0E-5;
                  IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP6 == null) {
                     Intrinsics.throwNpe();
                  }

                  iEntityPlayerSP.setPosition(j, k, iEntityPlayerSP6.getPosZ());
                  this.hypixelTimer.reset();
               }

               if (!this.failedStart) {
                  IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP1 == null) {
                     Intrinsics.throwNpe();
                  }

                  iEntityPlayerSP1.setMotionY(0.0);
                  {}
               }
               break;
            case POST:
               IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP3 == null) {
                  Intrinsics.throwNpe();
               }

               double h = iEntityPlayerSP3.getPosX();
               IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP4 == null) {
                  Intrinsics.throwNpe();
               }

               double d = h - iEntityPlayerSP4.getPrevPosX();
               iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP3 == null) {
                  Intrinsics.throwNpe();
               }

               double i = iEntityPlayerSP3.getPosZ();
               iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP4 == null) {
                  Intrinsics.throwNpe();
               }

               double e = i - iEntityPlayerSP4.getPrevPosZ();
               double f = d * d + e * e;
               Fly fly = this;
               boolean bl = false;
               double g = Math.sqrt(f);
               fly.lastDistance = g;
               {}
         }
      }
   }

   @EventTarget
   public final void onRender3D(@Nullable Render3DEvent var1) {
      String string = (String)this.modeValue.get();
      if ((Boolean)this.markValue.get() && !StringsKt.equals(string, "Vanilla", true) && !StringsKt.equals(string, "SmoothVanilla", true)) {
         double d = this.startY + 2.0;
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         Color color;
         if (SxQUTNKdhsKY(iEntityPlayerSP.getEntityBoundingBox().getMaxY(), d) < 0) {
            color = new Color(0, 255, 0, 90);
            {}
         } else {
            color = new Color(255, 0, 0, 90);
         }

         RenderUtils.drawPlatform(d, color, 1.0);
         String string1 = string;
         boolean bl = false;
         if (string1 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string2 = string1.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).toLowerCase()");
         string1 = string2;
         switch (string1) {
            case "aac1.9.10":
               {
                  RenderUtils.drawPlatform(this.startY + this.aacJump, new Color(0, 0, 255, 90), 1.0);
                  {}
               }
               break;
            case "aac3.3.12":
               {
                  {}

                  RenderUtils.drawPlatform(-70.0, new Color(0, 0, 255, 90), 1.0);
                  {}
               }
         }
      }
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (!this.noPacketModify) {
         if (MinecraftInstance.classProvider.isCPacketPlayer(var1.getPacket())) {
            ICPacketPlayer iCPacketPlayer;
            String string;
            label37: {
               iCPacketPlayer = var1.getPacket().asCPacketPlayer();
               string = (String)this.modeValue.get();
               if (!StringsKt.equals(string, "NCP", true) && !StringsKt.equals(string, "Rewinside", true)) {
                  if (!StringsKt.equals(string, "Mineplex", true)) {
                     break label37;
                  }

                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  if (iEntityPlayerSP.getInventory().getCurrentItemInHand() != null) {
                     break label37;
                  }
               }

               iCPacketPlayer.setOnGround(true);
            }

            if (StringsKt.equals(string, "Hypixel", true) || StringsKt.equals(string, "BoostHypixel", true)) {
               iCPacketPlayer.setOnGround(false);
            }
         }

         if (MinecraftInstance.classProvider.isSPacketPlayerPosLook(var1.getPacket())) {
            String string1 = (String)this.modeValue.get();
            if (StringsKt.equals(string1, "BoostHypixel", true)) {
               this.failedStart = true;
               ClientUtils.displayChatMessage("§8[§c§lBoostHypixel-§a§lFly§8] §cSetback detected.");
            }
         }
      }
   }

   @EventTarget
   public final void onMove(@NotNull MoveEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      String string = (String)this.modeValue.get();
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "cubecraft":
            {
               IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               double i = Math.toRadians(iEntityPlayerSP2.getRotationYaw());
               if (this.cubecraftTeleportTickTimer.hasTimePassed(2)) {
                  MoveEvent moveEvent2 = var1;
                  boolean bl2 = false;
                  double j = Math.sin(i);
                  moveEvent2.setX(-j * 2.4);
                  moveEvent2 = var1;
                  bl2 = false;
                  j = Math.cos(i);
                  moveEvent2.setZ(j * 2.4);
                  this.cubecraftTeleportTickTimer.reset();
                  {}
               } else {
                  MoveEvent moveEvent3 = var1;
                  boolean bl3 = false;
                  double k = Math.sin(i);
                  moveEvent3.setX(-k * 0.2);
                  moveEvent3 = var1;
                  bl3 = false;
                  k = Math.cos(i);
                  moveEvent3.setZ(k * 0.2);
                  {}
               }
            }
            break;
         case "freehypixel":
            {
               {}

               if (!this.freeHypixelTimer.hasTimePassed(10)) {
                  var1.zero();
                  {}
               }
            }
            break;
         case "boosthypixel":
            {
               {}

               if (!MovementUtils.isMoving()) {
                  var1.setX(0.0);
                  var1.setZ(0.0);
                  return;
               }

               if (this.failedStart) {
                  return;
               }

               double l = 1;
               IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP4 == null) {
                  Intrinsics.throwNpe();
               }

               double m;
               if (iEntityPlayerSP4.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                  IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP5 == null) {
                     Intrinsics.throwNpe();
                  }

                  IPotionEffect iPotionEffect = iEntityPlayerSP5.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED));
                  if (iPotionEffect == null) {
                     Intrinsics.throwNpe();
                  }

                  m = 0.2 * (iPotionEffect.getAmplifier() + 1.0);
                  {}
               } else {
                  m = 0.0;
               }

               double h = l + m;
               double d = 0.29 * h;
               switch (this.boostHypixelState) {
                  case 1:
                     iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP4 == null) {
                        Intrinsics.throwNpe();
                     }

                     double o;
                     if (iEntityPlayerSP4.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED))) {
                        o = 1.56;
                        {}
                     } else {
                        o = 2.034;
                     }

                     this.moveSpeed = o * d;
                     this.boostHypixelState = 2;
                     {}
                     break;
                  case 2:
                     this.moveSpeed *= 2.16;
                     this.boostHypixelState = 3;
                     {}
                     break;
                  case 3:
                     double n = this.lastDistance;
                     IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP3 == null) {
                        Intrinsics.throwNpe();
                     }

                     double p;
                     if (iEntityPlayerSP3.getTicksExisted() % 2 == 0) {
                        p = 0.0103;
                        {}
                     } else {
                        p = 0.0123;
                     }

                     this.moveSpeed = n - p * (this.lastDistance - d);
                     this.boostHypixelState = 4;
                     {}
                     break;
                  default:
                     this.moveSpeed = this.lastDistance - this.lastDistance / 159.8;
               }

               double e = this.moveSpeed;
               double f = 0.3;
               Fly fly = this;
               boolean bl1 = false;
               double g = Math.max(e, f);
               fly.moveSpeed = g;
               e = MovementUtils.getDirection();
               MoveEvent moveEvent = var1;
               boolean bl4 = false;
               g = Math.sin(e);
               moveEvent.setX(-g * this.moveSpeed);
               MoveEvent moveEvent1 = var1;
               boolean bl5 = false;
               g = Math.cos(e);
               moveEvent1.setZ(g * this.moveSpeed);
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP.setMotionX(var1.getX());
               IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               iEntityPlayerSP1.setMotionZ(var1.getZ());
               {}
            }
      }
   }

   @EventTarget
   public final void onBB(@NotNull BlockBBEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (MinecraftInstance.mc.getThePlayer() != null) {
         String string = (String)this.modeValue.get();
         if (MinecraftInstance.classProvider.isBlockAir(var1.getBlock())) {
            if (!StringsKt.equals(string, "Hypixel", true) && !StringsKt.equals(string, "BoostHypixel", true) && !StringsKt.equals(string, "Rewinside", true)) {
               if (!StringsKt.equals(string, "Mineplex", true)) {
                  return;
               }

               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               if (iEntityPlayerSP.getInventory().getCurrentItemInHand() != null) {
                  return;
               }
            }

            double d = var1.getY();
            IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP1 == null) {
               Intrinsics.throwNpe();
            }

            if (rIvESHfLVnzSlldka(d, iEntityPlayerSP1.getPosY()) < 0) {
               IClassProvider iClassProvider = MinecraftInstance.classProvider;
               double e = var1.getX();
               double f = var1.getY();
               double g = var1.getZ();
               double h = var1.getX() + 1.0;
               IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               var1.setBoundingBox(iClassProvider.createAxisAlignedBB(e, f, g, h, iEntityPlayerSP2.getPosY(), var1.getZ() + 1.0));
            }
         }
      }
   }

   @EventTarget
   public final void onJump(@NotNull JumpEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "e");
      String string = (String)this.modeValue.get();
      if (!StringsKt.equals(string, "Hypixel", true) && !StringsKt.equals(string, "BoostHypixel", true) && !StringsKt.equals(string, "Rewinside", true)) {
         if (!StringsKt.equals(string, "Mineplex", true)) {
            return;
         }

         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         if (iEntityPlayerSP.getInventory().getCurrentItemInHand() != null) {
            return;
         }
      }

      var1.cancelEvent();
   }

   @EventTarget
   public final void onStep(@NotNull StepEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "e");
      String string = (String)this.modeValue.get();
      if (!StringsKt.equals(string, "Hypixel", true) && !StringsKt.equals(string, "BoostHypixel", true) && !StringsKt.equals(string, "Rewinside", true)) {
         if (!StringsKt.equals(string, "Mineplex", true)) {
            return;
         }

         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         if (iEntityPlayerSP.getInventory().getCurrentItemInHand() != null) {
            return;
         }
      }

      var1.setStepHeight(0.0F);
   }

   public final void handleVanillaKickBypass() {
      if ((Boolean)this.vanillaKickBypassValue.get() && this.groundTimer.hasTimePassed(1000L)) {
         double d = this.calculateGround();
         Fly fly = this;
         boolean bl = false;
         boolean bl1 = false;
         Fly fly1 = fly;
         int i = 0;
         IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP4 == null) {
            Intrinsics.throwNpe();
         }

         double e = iEntityPlayerSP4.getPosY();

         while (PxjdMXrVeuf(e, d) > 0) {
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IClassProvider iClassProvider1 = MinecraftInstance.classProvider;
            IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP5 == null) {
               Intrinsics.throwNpe();
            }

            double h = iEntityPlayerSP5.getPosX();
            IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP7 == null) {
               Intrinsics.throwNpe();
            }

            iINetHandlerPlayClient.addToSendQueue(iClassProvider1.createCPacketPlayerPosition(h, e, iEntityPlayerSP7.getPosZ(), true));
            if (DeUCwNwoPjAa(e - 8.0, d) < 0) {
               {}
               break;
            }

            e -= 8.0;
            {}
         }

         IINetHandlerPlayClient iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
         IClassProvider iClassProvider = MinecraftInstance.classProvider;
         IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
         }

         double j = iEntityPlayerSP2.getPosX();
         IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
         }

         iINetHandlerPlayClient1.addToSendQueue(iClassProvider.createCPacketPlayerPosition(j, d, iEntityPlayerSP3.getPosZ(), true));
         double f = d;

         while (true) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (DeUCwNwoPjAa(f, iEntityPlayerSP.getPosY()) >= 0) {
               break;
            }

            IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
            iClassProvider = MinecraftInstance.classProvider;
            iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
               Intrinsics.throwNpe();
            }

            double k = iEntityPlayerSP2.getPosX();
            iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP3 == null) {
               Intrinsics.throwNpe();
            }

            iINetHandlerPlayClient2.addToSendQueue(iClassProvider.createCPacketPlayerPosition(k, f, iEntityPlayerSP3.getPosZ(), true));
            double g = f + 8.0;
            IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP1 == null) {
               Intrinsics.throwNpe();
            }

            if (PxjdMXrVeuf(g, iEntityPlayerSP1.getPosY()) > 0) {
               {}
               break;
            }

            f += 8.0;
            {}
         }

         IINetHandlerPlayClient iINetHandlerPlayClient3 = MinecraftInstance.mc.getNetHandler();
         iClassProvider = MinecraftInstance.classProvider;
         iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
         }

         double l = iEntityPlayerSP2.getPosX();
         IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP6 == null) {
            Intrinsics.throwNpe();
         }

         double m = iEntityPlayerSP6.getPosY();
         iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP3 == null) {
            Intrinsics.throwNpe();
         }

         iINetHandlerPlayClient3.addToSendQueue(iClassProvider.createCPacketPlayerPosition(l, m, iEntityPlayerSP3.getPosZ(), true));
         this.groundTimer.reset();
      }
   }

   public final void redeskyVClip1(float var1) {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double d = iEntityPlayerSP1.getPosX();
      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      double e = iEntityPlayerSP2.getPosY() + var1;
      IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP3 == null) {
         Intrinsics.throwNpe();
      }

      iEntityPlayerSP.setPosition(d, e, iEntityPlayerSP3.getPosZ());
   }

   public final void redeskyHClip1(double var1) {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double d = Math.toRadians(iEntityPlayerSP1.getRotationYaw());
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      double j = iEntityPlayerSP2.getPosX();
      double f = var1;
      double e = j;
      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      boolean bl = false;
      double g = Math.sin(d);
      double k = e + f * -g;
      IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP3 == null) {
         Intrinsics.throwNpe();
      }

      double l = iEntityPlayerSP3.getPosY();
      IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP4 == null) {
         Intrinsics.throwNpe();
      }

      double m = iEntityPlayerSP4.getPosZ();
      double h = var1;
      g = m;
      f = l;
      e = k;
      iEntityPlayerSP = iEntityPlayerSP;
      bl = false;
      double i = Math.cos(d);
      iEntityPlayerSP.setPosition(e, f, g + h * i);
   }

   public final void redeskyHClip2(double var1) {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double d = Math.toRadians(iEntityPlayerSP.getRotationYaw());
      IINetHandlerPlayClient iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
      IClassProvider iClassProvider1 = MinecraftInstance.classProvider;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double j = iEntityPlayerSP1.getPosX();
      double f = var1;
      double e = j;
      IClassProvider iClassProvider = iClassProvider1;
      IINetHandlerPlayClient iINetHandlerPlayClient = iINetHandlerPlayClient1;
      boolean bl = false;
      double g = Math.sin(d);
      double k = e + f * -g;
      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      double l = iEntityPlayerSP2.getPosY();
      IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP3 == null) {
         Intrinsics.throwNpe();
      }

      double m = iEntityPlayerSP3.getPosZ();
      double h = var1;
      g = m;
      f = l;
      e = k;
      iClassProvider = iClassProvider;
      iINetHandlerPlayClient = iINetHandlerPlayClient;
      bl = false;
      double i = Math.cos(d);
      iINetHandlerPlayClient.addToSendQueue(iClassProvider.createCPacketPlayerPosition(e, f, g + h * i, false));
   }

   public final void redeskyVClip2(double var1) {
      IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
      IClassProvider iClassProvider = MinecraftInstance.classProvider;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double d = iEntityPlayerSP.getPosX();
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double e = iEntityPlayerSP1.getPosY() + var1;
      IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP2 == null) {
         Intrinsics.throwNpe();
      }

      iINetHandlerPlayClient.addToSendQueue(iClassProvider.createCPacketPlayerPosition(d, e, iEntityPlayerSP2.getPosZ(), false));
   }

   public final void redeskySpeed(int var1) {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double d = Math.toRadians(iEntityPlayerSP1.getRotationYaw());
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      double e = var1;
      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      boolean bl = false;
      double f = Math.sin(d);
      iEntityPlayerSP.setMotionX(e * -f);
      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      e = var1;
      iEntityPlayerSP = iEntityPlayerSP1;
      bl = false;
      f = Math.cos(d);
      iEntityPlayerSP.setMotionZ(e * f);
   }

   public final double calculateGround() {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      IAxisAlignedBB iAxisAlignedBB = iEntityPlayerSP.getEntityBoundingBox();
      double d = 1.0;
      iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      double e = iEntityPlayerSP.getPosY();

      while (jFaBhbiejlhhqKQgM(e, 0.0) > 0) {
         IAxisAlignedBB iAxisAlignedBB1 = MinecraftInstance.classProvider
            .createAxisAlignedBB(iAxisAlignedBB.getMaxX(), e + d, iAxisAlignedBB.getMaxZ(), iAxisAlignedBB.getMinX(), e, iAxisAlignedBB.getMinZ());
         IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         if (iWorldClient.checkBlockCollision(iAxisAlignedBB1)) {
            if (WJKnknPxHUxfRsLIXv(d, 0.05) <= 0) {
               return e + d;
            }

            e += d;
            d = 0.05;
         }

         e -= d;
         {}
      }

      return 0.0;
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.modeValue.get();
   }

   private static int IrtIZqjIHMoA(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int ziQvBbWmoRUgUdh(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int BLxLGbHdmqcgQKyzO(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int qkFSeIvbJJA(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int wZMRFVRbkmRL(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int SxQUTNKdhsKY(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int rIvESHfLVnzSlldka(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int PxjdMXrVeuf(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int DeUCwNwoPjAa(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int jFaBhbiejlhhqKQgM(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int WJKnknPxHUxfRsLIXv(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }
}
