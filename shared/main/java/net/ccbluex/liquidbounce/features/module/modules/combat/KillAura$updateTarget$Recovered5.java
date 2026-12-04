package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;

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
public final class KillAura$updateTarget$Recovered5<T> implements Comparator<T> {
   // $VF: synthetic field
   public final IEntityPlayerSP $thePlayer$inlined;

   public KillAura$updateTarget$Recovered5(IEntityPlayerSP var1) {
      this.$thePlayer$inlined = var1;
   }

   @Override
   public final int compare(T a, T b) {
      boolean var3 = false;
      IEntityLivingBase it = (IEntityLivingBase)a;
      int var5/* $VF was: $i$a$-sortBy-KillAura$updateTarget$1 */ = 0;
      Comparable var10000 = PlayerExtensionKt.getDistanceToEntityBox(this.$thePlayer$inlined, it);
      it = (IEntityLivingBase)b;
      Comparable var6 = var10000;
      var5/* $VF was: $i$a$-sortBy-KillAura$updateTarget$1 */ = 0;
      Double var7 = PlayerExtensionKt.getDistanceToEntityBox(this.$thePlayer$inlined, it);
      return ComparisonsKt.compareValues(var6, var7);
   }

   static {}
}
