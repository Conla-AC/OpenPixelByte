package net.ccbluex.liquidbounce.utils;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

@kotlin.Metadata(mv={1,1,16},bv={1,0,3},k=3,d1={"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},d2={"<anonymous>","","T","a","kotlin.jvm.PlatformType","b","compare","(Ljava/lang/Object;Ljava/lang/Object;)I","kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"})
public final class CombatManager$getNearByEntity$Recovered1<T> implements Comparator<T> {


                public final int compare(T t, T t2) {
                    boolean bl = false;
                    IEntity iEntity = (IEntity)t;
                    boolean bl2 = false;
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    Comparable comparable = Float.valueOf(iEntity.getDistanceToEntity(iEntityPlayerSP));
                    iEntity = (IEntity)t2;
                    Comparable comparable2 = comparable;
                    bl2 = false;
                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP2 == null) {
                        Intrinsics.throwNpe();
                    }
                    Float f = Float.valueOf(iEntity.getDistanceToEntity(iEntityPlayerSP2));
                    return ComparisonsKt.compareValues(comparable2, (Comparable)f);
                }

                static {
                }
            
}
