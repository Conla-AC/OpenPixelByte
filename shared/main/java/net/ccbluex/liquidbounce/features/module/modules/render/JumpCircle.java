package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.Colors;
import net.ccbluex.liquidbounce.recovered.custom.Render;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name = "JumpCircle", description = "JumpCircle", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001>B\u0005¢\u0006\u0002\u0010\u0002J\b\u00102\u001a\u000203H\u0016J\u0012\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u000106H\u0007J\u0010\u00107\u001a\u0002032\u0006\u00105\u001a\u000208H\u0007J\u0010\u00109\u001a\u0002032\u0006\u00105\u001a\u00020:H\u0007J\u000e\u0010;\u001a\u0002032\u0006\u0010<\u001a\u00020=R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u000f0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\t\"\u0004\b-\u0010\u000bR\u000e\u0010.\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010/\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006?",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/JumpCircle;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "astolfoRainbowIndex",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "astolfoRainbowOffset",
         "blue",
         "",
         "getBlue",
         "()I",
         "setBlue",
         "(I)V",
         "brightnessValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "circles",
         "",
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/JumpCircle$Circle;",
         "getCircles",
         "()Ljava/util/List;",
         "colorBlueValue",
         "colorGreenValue",
         "colorModeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "colorRedValue",
         "disappearTime",
         "getDisappearTime",
         "()Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "green",
         "getGreen",
         "setGreen",
         "jump",
         "",
         "getJump",
         "()Z",
         "setJump",
         "(Z)V",
         "mixerSecondsValue",
         "points",
         "",
         "Lme/utils/Render;",
         "radius",
         "getRadius",
         "()Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "red",
         "getRed",
         "setRed",
         "saturationValue",
         "typeValue",
         "getTypeValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "onDisable",
         "",
         "onRender3D",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "onWorld",
         "Lnet/ccbluex/liquidbounce/event/WorldEvent;",
         "updatePoints",
         "entity",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "Circle",
         "LiquidBounce"
   }
)
public final class JumpCircle extends Module {
   @NotNull
   public final ListValue typeValue = new ListValue("Mode", new String[]{"OldCircle", "NewCircle"}, "OldCircle");
   @NotNull
   public final IntegerValue disappearTime = new IntegerValue("Time", 1000, 1000, 3000);
   @NotNull
   public final FloatValue radius = new FloatValue("Radius", 2.0F, 1.0F, 5.0F);
   public final ListValue colorModeValue = new ListValue("Color", new String[]{"Custom", "Rainbow", "Sky", "LiquidSlowly", "Fade"}, "Custom");
   public final FloatValue saturationValue = new FloatValue("Saturation", 1.0F, 0.0F, 1.0F);
   public final FloatValue brightnessValue = new FloatValue("Brightness", 1.0F, 0.0F, 1.0F);
   public final IntegerValue mixerSecondsValue = new IntegerValue("Seconds", 2, 1, 10);
   public final IntegerValue colorRedValue = new IntegerValue("Red", 255, 0, 255);
   public final IntegerValue colorGreenValue = new IntegerValue("Green", 255, 0, 255);
   public final IntegerValue colorBlueValue = new IntegerValue("Blue", 255, 0, 255);
   public final IntegerValue astolfoRainbowOffset = new IntegerValue("AstolfoOffset", 5, 1, 20);
   public final IntegerValue astolfoRainbowIndex = new IntegerValue("AstolfoIndex", 109, 1, 300);
   public final Map points;
   public boolean jump;
   @NotNull
   public final List circles;
   public int red;
   public int green;
   public int blue;

   @NotNull
   public final ListValue getTypeValue() {
      return this.typeValue;
   }

   @NotNull
   public final IntegerValue getDisappearTime() {
      return this.disappearTime;
   }

   @NotNull
   public final FloatValue getRadius() {
      return this.radius;
   }

   public final boolean getJump() {
      return this.jump;
   }

   public final void setJump(boolean var1) {
      this.jump = var1;
   }

   @NotNull
   public final List getCircles() {
      return this.circles;
   }

   public final int getRed() {
      return this.red;
   }

   public final void setRed(int var1) {
      this.red = var1;
   }

   public final int getGreen() {
      return this.green;
   }

   public final void setGreen(int var1) {
      this.green = var1;
   }

   public final int getBlue() {
      return this.blue;
   }

   public final void setBlue(int var1) {
      this.blue = var1;
   }

   @EventTarget
   public final void onRender3D(@Nullable Render3DEvent var1) {
      String string = (String)this.typeValue.get();
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "newcircle":
            {
               {}

               this.circles.removeIf(new Predicate<JumpCircle.Circle>() {
                  public final boolean test(@NotNull JumpCircle.Circle var1) {
                     Intrinsics.checkParameterIsNotNull(var1, "it");
                     boolean bl2;
                     if (NmYpAYewEqoZdhOv(System.currentTimeMillis(), var1.getTime() + ((Number)JumpCircle.this.getDisappearTime().get()).longValue()) > 0) {
                        bl2 = true;
                        {}
                     } else {
                        bl2 = false;
                     }

                     return bl2;
                  }

                  
               });
               GL11.glPushMatrix();
               GL11.glEnable(3042);
               GL11.glBlendFunc(770, 771);
               GL11.glDisable(2884);
               GL11.glDisable(3553);
               GL11.glDisable(2929);
               GL11.glDepthMask(false);
               GL11.glDisable(3008);
               GL11.glShadeModel(7425);
               Iterable iterable = this.circles;
               int k = 0;

               for (Object object : iterable) {
                  JumpCircle.Circle circle = (JumpCircle.Circle)object;
                  int l = 0;
                  circle.draw();
                  {}
               }

               GL11.glDisable(3042);
               GL11.glEnable(2884);
               GL11.glEnable(3553);
               GL11.glEnable(2929);
               GL11.glDepthMask(true);
               GL11.glEnable(3008);
               GL11.glShadeModel(7424);
               GL11.glPopMatrix();
               {}
            }
            break;
         case "oldcircle":
            {
               Map map1 = this.points;
               int i = 0;
               Map map = map1;
               boolean bl1 = false;

               for (Entry entry : ((java.util.Map<?, ?>)map).entrySet()) {
                  Entry entry1 = entry;
                  int j = 0;

                  for (Render render : (List<Render>)entry1.getValue()) {
                     render.draw();
                     if (awknpkweNLSqNM(render.alpha, 0.0F) < 0) {
                        ((List)entry1.getValue()).remove(render);
                     }

                     {}
                  }

                  {}
               }

               {}
            }
      }
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      if (!iEntityPlayerSP.getOnGround() && !this.jump) {
         this.jump = true;
      }

      iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      if (iEntityPlayerSP.getOnGround() && this.jump) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         this.updatePoints(iEntityPlayerSP1);
         this.jump = false;
      }
   }

   public final void updatePoints(@NotNull IEntityLivingBase var1) {
      Intrinsics.checkParameterIsNotNull(var1, "entity");
      String string = (String)this.typeValue.get();
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "newcircle":
            {
               {}

               List list3 = this.circles;
               JumpCircle.Circle circle;
               long l = System.currentTimeMillis();
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               double d = iEntityPlayerSP.getPosX();
               IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               double e = iEntityPlayerSP1.getPosY();
               IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               circle = new JumpCircle.Circle(l, d, e, iEntityPlayerSP2.getPosZ());
               list3.add(circle);
               {}
            }
            break;
         case "oldcircle":
            {
               int[] j = new int[]{0};
               List list2 = (List)this.points.get(var1.getEntityId());
               if (list2 != null) {
                  {}
               } else {
                  boolean bl1 = false;
                  List list1 = new ArrayList();
                  boolean bl2 = false;
                  boolean bl3 = false;
                  List list = list1;
                  int i = 0;
                  this.points.put(var1.getEntityId(), list);
                  list2 = list1;
               }

               list2.add(
                  new Render(
                     var1.getPosX(),
                     var1.getEntityBoundingBox().getMinY(),
                     var1.getPosZ(),
                     System.currentTimeMillis(),
                     Colors.astolfoRainbow(
                        j[0] * 100, ((Number)this.astolfoRainbowOffset.get()).intValue(), ((Number)this.astolfoRainbowIndex.get()).intValue()
                     )
                  )
               );
               j[0]++;
               {}
            }
      }
   }

   @EventTarget
   public final void onWorld(@NotNull WorldEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      this.points.clear();
   }

   @Override
   public void onDisable() {
      this.points.clear();
   }

   public JumpCircle() {
      JumpCircle jumpCircle = this;
      boolean bl = false;
      Map map = new LinkedHashMap();
      this.points = map;
      jumpCircle = this;
      bl = false;
      List list = new ArrayList();
      this.circles = list;
      this.red = ((Number)this.colorRedValue.get()).intValue();
      this.green = ((Number)this.colorGreenValue.get()).intValue();
      this.blue = ((Number)this.colorBlueValue.get()).intValue();
   }

   private static int awknpkweNLSqNM(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0006\u00107\u001a\u000208J\u0018\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\"2\u0006\u0010<\u001a\u00020\u0010R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014R\u001a\u0010.\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\f\"\u0004\b0\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u00104¨\u0006=",
      d2 = {
            "Lnet/ccbluex/liquidbounce/features/module/modules/render/JumpCircle$Circle;",
            "",
            "time",
            "",
            "x",
            "",
            "y",
            "z",
            "(JDDD)V",
            "brightnessValue",
            "",
            "getBrightnessValue",
            "()F",
            "setBrightnessValue",
            "(F)V",
            "colorBlueValue",
            "",
            "getColorBlueValue",
            "()I",
            "setColorBlueValue",
            "(I)V",
            "colorGreenValue",
            "getColorGreenValue",
            "setColorGreenValue",
            "colorModeValue",
            "",
            "getColorModeValue",
            "()Ljava/lang/String;",
            "setColorModeValue",
            "(Ljava/lang/String;)V",
            "colorRedValue",
            "getColorRedValue",
            "setColorRedValue",
            "entity",
            "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
            "getEntity",
            "()Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
            "setEntity",
            "(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;)V",
            "jumpModule",
            "Lnet/ccbluex/liquidbounce/features/module/modules/render/JumpCircle;",
            "getJumpModule",
            "()Lnet/ccbluex/liquidbounce/features/module/modules/render/JumpCircle;",
            "mixerSecondsValue",
            "getMixerSecondsValue",
            "setMixerSecondsValue",
            "saturationValue",
            "getSaturationValue",
            "setSaturationValue",
            "getTime",
            "()J",
            "getX",
            "()D",
            "getY",
            "getZ",
            "draw",
            "",
            "getColor",
            "Ljava/awt/Color;",
            "ent",
            "index",
            "LiquidBounce"
      }
   )
   public static final class Circle {
      @NotNull
      public IEntityLivingBase entity;
      @NotNull
      public final JumpCircle jumpModule;
      @NotNull
      public String colorModeValue;
      public int colorRedValue;
      public int colorGreenValue;
      public int colorBlueValue;
      public int mixerSecondsValue;
      public float saturationValue;
      public float brightnessValue;
      public final long time;
      public final double x;
      public final double y;
      public final double z;

      @NotNull
      public final IEntityLivingBase getEntity() {
         return this.entity;
      }

      public final void setEntity(@NotNull IEntityLivingBase var1) {
         Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
         this.entity = var1;
      }

      @NotNull
      public final JumpCircle getJumpModule() {
         return this.jumpModule;
      }

      @NotNull
      public final String getColorModeValue() {
         return this.colorModeValue;
      }

      public final void setColorModeValue(@NotNull String var1) {
         Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
         this.colorModeValue = var1;
      }

      public final int getColorRedValue() {
         return this.colorRedValue;
      }

      public final void setColorRedValue(int var1) {
         this.colorRedValue = var1;
      }

      public final int getColorGreenValue() {
         return this.colorGreenValue;
      }

      public final void setColorGreenValue(int var1) {
         this.colorGreenValue = var1;
      }

      public final int getColorBlueValue() {
         return this.colorBlueValue;
      }

      public final void setColorBlueValue(int var1) {
         this.colorBlueValue = var1;
      }

      public final int getMixerSecondsValue() {
         return this.mixerSecondsValue;
      }

      public final void setMixerSecondsValue(int var1) {
         this.mixerSecondsValue = var1;
      }

      public final float getSaturationValue() {
         return this.saturationValue;
      }

      public final void setSaturationValue(float var1) {
         this.saturationValue = var1;
      }

      public final float getBrightnessValue() {
         return this.brightnessValue;
      }

      public final void setBrightnessValue(float var1) {
         this.brightnessValue = var1;
      }

      public final void draw() {
         if (this.jumpModule != null) {
            long l = System.currentTimeMillis() - this.time;
            float f = 255 - (float)l / ((Number)this.jumpModule.getDisappearTime().get()).intValue() * 255;
            GL11.glPushMatrix();
            GL11.glTranslated(
               this.x - MinecraftInstance.mc.getRenderManager().getViewerPosX(),
               this.y - MinecraftInstance.mc.getRenderManager().getViewerPosY(),
               this.z - MinecraftInstance.mc.getRenderManager().getViewerPosZ()
            );
            GL11.glBegin(5);
            int i = 0;
            short s = 360;

            while (i <= s) {
               Color color = this.getColor(this.entity, 0);
               double d = (float)l * ((Number)this.jumpModule.getRadius().get()).floatValue() * 0.001 * Math.sin(Math.toRadians(i));
               double e = (float)l * ((Number)this.jumpModule.getRadius().get()).floatValue() * 0.001 * Math.cos(Math.toRadians(i));
               RenderUtils.glColor(color.getRed(), color.getGreen(), color.getBlue(), 0);
               GL11.glVertex3d(d / 2, 0.0, e / 2);
               RenderUtils.glColor(color.getRed(), color.getGreen(), color.getBlue(), (int)f);
               GL11.glVertex3d(d, 0.0, e);
               i++;
               {}
            }

            GL11.glEnd();
            GL11.glPopMatrix();
         }
      }

      @NotNull
      public final Color getColor(@Nullable IEntityLivingBase var1, int var2) {
         String string = this.colorModeValue;
         switch (string) {
            case "Rainbow":
               {
                  {}

                  Color color2 = new Color(RenderUtils.getRainbowOpaque(this.mixerSecondsValue, this.saturationValue, this.brightnessValue, var2));
                  {}

                  return color2;
               }
               
            case "LiquidSlowly":
               {
                  {}

                  Color color1 = ColorUtils.LiquidSlowly(System.nanoTime(), var2, this.saturationValue, this.brightnessValue);
                  if (color1 == null) {
                     Intrinsics.throwNpe();
                     {}
                  }

                  return color1;
               }
               
            case "Sky":
               {
                  {}

                  Color color = RenderUtils.skyRainbow(var2, this.saturationValue, this.brightnessValue);
                  Intrinsics.checkExpressionValueIsNotNull(color, "RenderUtils.skyRainbow(i…onValue, brightnessValue)");
                  {}

                  return color;
               }
               
            case "Custom":
               {
                  Color color3 = new Color(this.colorRedValue, this.colorGreenValue, this.colorBlueValue);
                  {}

                  return color3;
               }
         }

         return ColorUtils.fade(new Color(this.colorRedValue, this.colorGreenValue, this.colorBlueValue), var2, 100);
      }

      public final long getTime() {
         return this.time;
      }

      public final double getX() {
         return this.x;
      }

      public final double getY() {
         return this.y;
      }

      public final double getZ() {
         return this.z;
      }

      public Circle(long var1, double var3, double var5, double var7) {
         this.time = var1;
         this.x = var3;
         this.y = var5;
         this.z = var7;
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         this.entity = iEntityPlayerSP;
         Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(JumpCircle.class);
         if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.JumpCircle");
         }

         this.jumpModule = (JumpCircle)module;
         this.colorModeValue = (String)this.jumpModule.colorModeValue.get();
         this.colorRedValue = ((Number)this.jumpModule.colorRedValue.get()).intValue();
         this.colorGreenValue = ((Number)this.jumpModule.colorGreenValue.get()).intValue();
         this.colorBlueValue = ((Number)this.jumpModule.colorBlueValue.get()).intValue();
         this.mixerSecondsValue = ((Number)this.jumpModule.mixerSecondsValue.get()).intValue();
         this.saturationValue = ((Number)this.jumpModule.saturationValue.get()).floatValue();
         this.brightnessValue = ((Number)this.jumpModule.brightnessValue.get()).floatValue();
      }
   }

    public static net.ccbluex.liquidbounce.value.ListValue access$getColorModeValue$p(net.ccbluex.liquidbounce.features.module.modules.render.JumpCircle arg0) {
        return arg0.colorModeValue;
    }

    private static int NmYpAYewEqoZdhOv(long var0, long var2) {
                     long m;
                     return (m = var0 - var2) == 0L ? 0 : (m < 0L ? -1 : 1);
                  }
}
