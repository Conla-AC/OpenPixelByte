package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BlockValue;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "BlockESP", description = "Allows you to see a selected block through walls.", category = ModuleCategory.RENDER)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 ",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/BlockESP;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "blockLimitValue",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "blockValue",
         "Lnet/ccbluex/liquidbounce/value/BlockValue;",
         "colorBlueValue",
         "colorGreenValue",
         "colorRainbow",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "colorRedValue",
         "modeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "posList",
         "",
         "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;",
         "radiusValue",
         "searchTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "tag",
         "",
         "getTag",
         "()Ljava/lang/String;",
         "thread",
         "Ljava/lang/Thread;",
         "onRender3D",
         "",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class BlockESP extends Module {
   public final ListValue modeValue = new ListValue("Mode", new String[]{"Box", "2D"}, "Box");
   public final BlockValue blockValue = new BlockValue("Block", 168);
   public final IntegerValue radiusValue = new IntegerValue("Radius", 40, 5, 120);
   public final IntegerValue blockLimitValue = new IntegerValue("BlockLimit", 256, 0, 2056);
   public final IntegerValue colorRedValue = new IntegerValue("R", 255, 0, 255);
   public final IntegerValue colorGreenValue = new IntegerValue("G", 179, 0, 255);
   public final IntegerValue colorBlueValue = new IntegerValue("B", 72, 0, 255);
   public final BoolValue colorRainbow = new BoolValue("Rainbow", false);
   public final MSTimer searchTimer = new MSTimer();
   public final List<WBlockPos> posList = new ArrayList();
   public Thread thread;

   @EventTarget
   public final void onUpdate(@Nullable UpdateEvent var1) {
      if (this.searchTimer.hasTimePassed(1000L)) {
         if (this.thread != null) {
            if (this.thread == null) {
               Intrinsics.throwNpe();
            }

            if (this.thread.isAlive()) {
               return;
            }
         }

         final int i = ((Number)this.radiusValue.get()).intValue();
         final IBlock iBlock = MinecraftInstance.functions.getBlockById(((Number)this.blockValue.get()).intValue());
         if (iBlock == null || Intrinsics.areEqual(iBlock, MinecraftInstance.classProvider.getBlockEnum(BlockType.AIR))) {
            return;
         }

         this.thread = new Thread(new Runnable() {
            // $VF: Extended synchronized range to monitorexit
            @Override
            public final void run() {
               List list = new ArrayList();
               int j = -i;
               int k = i;

               while (j < k) {
                  int l = i;
                  int m = -i + 1;
                  if (l >= m) {
                     while (true) {
                        int n = -i;
                        int o = i;

                        while (n < o) {
                           IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                           if (iEntityPlayerSP1 == null) {
                              Intrinsics.throwNpe();
                           }

                           WBlockPos wBlockPos;
                           IBlock iBlock2;
                           label60: {
                              IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
                              int p = (int)iEntityPlayerSP.getPosX() + j;
                              int q = (int)iEntityPlayerSP.getPosY() + l;
                              int r = (int)iEntityPlayerSP.getPosZ() + n;
                              wBlockPos = new WBlockPos(p, q, r);
                              int s = 0;
                              IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                              if (iWorldClient != null) {
                                 IIBlockState iIBlockState = iWorldClient.getBlockState(wBlockPos);
                                 if (iIBlockState != null) {
                                    iBlock2 = iIBlockState.getBlock();
                                    {}
                                    break label60;
                                 }
                              }

                              iBlock2 = null;
                           }

                           IBlock iBlock1 = iBlock2;
                           if (Intrinsics.areEqual(iBlock1, iBlock) && list.size() < ((Number)BlockESP.this.blockLimitValue.get()).intValue()) {
                              list.add(wBlockPos);
                           }

                           n++;
                           {}
                        }

                        if (l == m) {
                           break;
                        }

                        l--;
                        {}
                     }
                  }

                  j++;
                  {}
               }

               BlockESP.this.searchTimer.reset();
               boolean bl = false;
               boolean bl1 = false;
               synchronized (BlockESP.this.posList) {
                  int t = 0;
                  BlockESP.this.posList.clear();
                  bl1 = BlockESP.this.posList.addAll(list);
                  if ((30 ^ 26) > 0) {
                     ;
                  }
               }
            }
         }, "BlockESP-BlockFinder");
         if (this.thread == null) {
            Intrinsics.throwNpe();
         }

         this.thread.start();
      }
   }

   @EventTarget
   public final void onRender3D(@Nullable Render3DEvent var1) {
      boolean bl = false;
      boolean bl1 = false;
      synchronized (this.posList) {
         int i = 0;
         Color color1;
         if ((Boolean)this.colorRainbow.get()) {
            color1 = ColorUtils.rainbow();
            {}
         } else {
            color1 = new Color(
               ((Number)this.colorRedValue.get()).intValue(), ((Number)this.colorGreenValue.get()).intValue(), ((Number)this.colorBlueValue.get()).intValue()
            );
         }

         Color color = color1;

         for (WBlockPos wBlockPos : this.posList) {
            String string = (String)this.modeValue.get();
            boolean bl2 = false;
            if (string == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string1 = string.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
            string = string1;
            switch (string) {
               case "2d":
                  {
                     {}

                     int j = color.getRGB();
                     Color color2 = Color.BLACK;
                     Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "Color.BLACK");
                     RenderUtils.draw2D(wBlockPos, j, color2.getRGB());
                  }
                  break;
               case "box":
                  {
                     RenderUtils.drawBlockBox(wBlockPos, color, true);
                     {}
                  }
            }

            {}
         }

         Unit unit = Unit.INSTANCE;
      }

      if ((179 ^ 183) == (113 ^ 117)) {
         ;
      }
   }

   @NotNull
   @Override
   public String getTag() {
      return BlockUtils.getBlockName(((Number)this.blockValue.get()).intValue());
   }
}
