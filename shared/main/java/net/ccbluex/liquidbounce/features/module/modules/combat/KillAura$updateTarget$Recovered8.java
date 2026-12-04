package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 3,
   d1 = "\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "a",
         "kotlin.jvm.PlatformType",
         "b",
         "compare",
         "(Ljava/lang/Object;Ljava/lang/Object;)I",
         "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"
   }
)
public final class KillAura$updateTarget$Recovered8<T> implements Comparator<T> {
   @Override
   public final int compare(T a, T b) {
      boolean var3 = false;
      IEntityLivingBase it = (IEntityLivingBase)a;
      int var5/* $VF was: $i$a$-sortBy-KillAura$updateTarget$7 */ = 0;
      int var10;
      if (it.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.STRENGTH))) {
         IPotionEffect var10000 = it.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.STRENGTH));
         if (var10000 == null) {
            Intrinsics.throwNpe();
         }

         var10 = var10000.getAmplifier();
         if ((63 ^ 22 ^ 125 ^ 80) <= 0) {
            return (93 ^ 64 ^ 80 ^ 5) & (121 ^ 22 ^ 161 ^ 134 ^ -" ".length());
         }
      } else {
         var10 = -1;
      }

      Comparable var11 = var10;
      it = (IEntityLivingBase)b;
      Comparable var6 = var11;
      var5/* $VF was: $i$a$-sortBy-KillAura$updateTarget$7 */ = 0;
      if (it.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.STRENGTH))) {
         IPotionEffect var12 = it.getActivePotionEffect(MinecraftInstance.classProvider.getPotionEnum(PotionType.STRENGTH));
         if (var12 == null) {
            Intrinsics.throwNpe();
         }

         var10 = var12.getAmplifier();
         if (("   ".length() & ("   ".length() ^ -" ".length())) > (23 ^ 53 ^ 99 ^ 69)) {
            return (1 + 30 - -11 + 86 ^ 53 + 107 - 116 + 99) & (239 ^ 133 ^ 52 ^ 81 ^ -" ".length());
         }
      } else {
         var10 = -1;
      }

      Integer var7 = var10;
      return ComparisonsKt.compareValues(var6, var7);
   }

   static {}
}
