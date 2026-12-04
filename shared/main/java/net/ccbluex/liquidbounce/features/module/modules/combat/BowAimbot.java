package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "BowAimbot", description = "Automatically aims at players when using a bow.", category = ModuleCategory.COMBAT)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/combat/BowAimbot;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "markValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "predictSizeValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "predictValue",
         "priorityValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "silentValue",
         "target",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;",
         "throughWallsValue",
         "getTarget",
         "throughWalls",
         "",
         "priorityMode",
         "",
         "hasTarget",
         "onDisable",
         "",
         "onRender3D",
         "event",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "LiquidBounce"
   }
)
public final class BowAimbot extends Module {
   public final BoolValue silentValue = new BoolValue("Silent", true);
   public final BoolValue predictValue = new BoolValue("Predict", true);
   public final BoolValue throughWallsValue = new BoolValue("ThroughWalls", false);
   public final FloatValue predictSizeValue = new FloatValue("PredictSize", 2.0F, 0.1F, 5.0F);
   public final ListValue priorityValue = new ListValue("Priority", new String[]{"Health", "Distance", "Direction"}, "Direction");
   public final BoolValue markValue = new BoolValue("Mark", true);
   public IEntity target;

   @Override
   public void onDisable() {
      this.target = (IEntity)null;
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      IItem iItem;
      IClassProvider iClassProvider;
      label26: {
         Intrinsics.checkParameterIsNotNull(var1, "event");
         this.target = (IEntity)null;
         iClassProvider = MinecraftInstance.classProvider;
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP != null) {
            IItemStack iItemStack = iEntityPlayerSP.getItemInUse();
            if (iItemStack != null) {
               iItem = iItemStack.getItem();
               {}
               break label26;
            }
         }

         iItem = null;
      }

      if (iClassProvider.isItemBow(iItem)) {
         IEntity iEntity1 = this.getTarget((Boolean)this.throughWallsValue.get(), (String)this.priorityValue.get());
         if (iEntity1 == null) {
            return;
         }

         {}

         IEntity iEntity = iEntity1;
         this.target = iEntity;
         RotationUtils.faceBow(
            this.target, (Boolean)this.silentValue.get(), (Boolean)this.predictValue.get(), ((Number)this.predictSizeValue.get()).floatValue()
         );
      }
   }

   @EventTarget
   public final void onRender3D(@NotNull Render3DEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (this.target != null && !StringsKt.equals((String)this.priorityValue.get(), "Multi", true) && (Boolean)this.markValue.get()) {
         RenderUtils.drawPlatform(this.target, new Color(37, 126, 255, 70));
      }
   }

   public final IEntity getTarget(boolean var1, String var2) {
      IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient == null) {
         Intrinsics.throwNpe();
      }

      Iterable iterable = iWorldClient.getLoadedEntityList();
      int i = 0;
      Iterable iterable1 = iterable;
      ArrayList collection = new ArrayList();
      int j = 0;

      for (Object object : iterable1) {
         boolean bl;
         label162: {
            IEntity iEntity = (IEntity)object;
            int k = 0;
            label136:
            if (MinecraftInstance.classProvider.isEntityLivingBase(iEntity) && EntityUtils.isSelected(iEntity, true)) {
               if (!var1) {
                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  if (!iEntityPlayerSP.canEntityBeSeen(iEntity)) {
                     break label136;
                  }
               }

               bl = true;
               {}
               break label162;
            }

            bl = false;
         }

         if (bl) {
            collection.add(object);
            {}
         }
      }

      List list = (List)collection;
      IEntity iEntity7;
      if (StringsKt.equals(var2, "distance", true)) {
         iterable = list;
         i = 0;
         Iterator iterator = iterable.iterator();
         Object object7;
         if (!iterator.hasNext()) {
            object7 = null;
            {}
         } else {
            Object object1 = iterator.next();
            if (!iterator.hasNext()) {
               object7 = (IEntity)object1;
               {}
            } else {
               IEntity iEntity1 = (IEntity)object1;
               int l = 0;
               IEntityPlayerSP distancePlayer = MinecraftInstance.mc.getThePlayer();
               if (distancePlayer == null) {
                  Intrinsics.throwNpe();
               }

               float f = distancePlayer.getDistanceToEntity(iEntity1);

               do {
                  Object object4 = iterator.next();
                  IEntity iEntity4 = (IEntity)object4;
                  int p = 0;
                  distancePlayer = MinecraftInstance.mc.getThePlayer();
                  if (distancePlayer == null) {
                     Intrinsics.throwNpe();
                  }

                  float h = distancePlayer.getDistanceToEntity(iEntity4);
                  if (Float.compare(f, h) > 0) {
                     object1 = object4;
                     f = h;
                  }
               } while (iterator.hasNext());

               object7 = (IEntity)object1;
            }
         }

         iEntity7 = (IEntity)object7;
         {}
      } else if (StringsKt.equals(var2, "direction", true)) {
         iterable = list;
         i = 0;
         Iterator iterator1 = iterable.iterator();
         Object object8;
         if (!iterator1.hasNext()) {
            object8 = null;
            {}
         } else {
            Object object2 = iterator1.next();
            if (!iterator1.hasNext()) {
               object8 = object2;
               {}
            } else {
               IEntity iEntity2 = (IEntity)object2;
               int m = 0;
               double d = RotationUtils.getRotationDifference(iEntity2);

               do {
                  Object object5 = iterator1.next();
                  IEntity iEntity5 = (IEntity)object5;
                  int q = 0;
                  double e = RotationUtils.getRotationDifference(iEntity5);
                  if (Double.compare(d, e) > 0) {
                     object2 = object5;
                     d = e;
                  }
               } while (iterator1.hasNext());

               object8 = object2;
            }
         }

         iEntity7 = (IEntity)object8;
         {}
      } else if (StringsKt.equals(var2, "health", true)) {
         iterable = list;
         i = 0;
         Iterator iterator2 = iterable.iterator();
         Object object9;
         if (!iterator2.hasNext()) {
            object9 = null;
            {}
         } else {
            Object object3 = iterator2.next();
            if (!iterator2.hasNext()) {
               object9 = object3;
               {}
            } else {
               IEntity iEntity3 = (IEntity)object3;
               int n = 0;
               float g = iEntity3.asEntityLivingBase().getHealth();

               do {
                  Object object6 = iterator2.next();
                  IEntity iEntity6 = (IEntity)object6;
                  int r = 0;
                  float o = iEntity6.asEntityLivingBase().getHealth();
                  if (Float.compare(g, o) > 0) {
                     object3 = object6;
                     g = o;
                  }
               } while (iterator2.hasNext());

               object9 = object3;
            }
         }

         iEntity7 = (IEntity)object9;
         {}
      } else {
         iEntity7 = null;
      }

      return iEntity7;
   }

   public final boolean hasTarget() {
      if (this.target != null) {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         if (this.target == null) {
            Intrinsics.throwNpe();
         }

         if (iEntityPlayerSP.canEntityBeSeen(this.target)) {
            {}

            return true;
         }
      }

      return false;
   }

   static {}
}
