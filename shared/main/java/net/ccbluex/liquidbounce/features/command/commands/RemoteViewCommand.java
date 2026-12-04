package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/command/commands/RemoteViewCommand;",
         "Lnet/ccbluex/liquidbounce/features/command/Command;",
         "()V",
         "execute",
         "",
         "args",
         "",
         "",
         "([Ljava/lang/String;)V",
         "tabComplete",
         "",
         "([Ljava/lang/String;)Ljava/util/List;",
         "LiquidBounce"
   }
)
public final class RemoteViewCommand extends Command {
   @Override
   public void execute(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      if (var1.length < 2) {
         if (Intrinsics.areEqual(MinecraftInstance.mc.getRenderViewEntity(), MinecraftInstance.mc.getThePlayer()) ^ true) {
            MinecraftInstance.mc.setRenderViewEntity(MinecraftInstance.mc.getThePlayer());
         } else {
            this.chatSyntax("remoteview <username>");
         }
      } else {
         String string = var1[1];
         IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
         if (iWorldClient == null) {
            Intrinsics.throwNpe();
         }

         for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
            if (Intrinsics.areEqual(string, iEntity.getName())) {
               MinecraftInstance.mc.setRenderViewEntity(iEntity);
               this.chat("Now viewing perspective of §8" + iEntity.getName() + "§3.");
               this.chat("Execute §8" + LiquidBounce.INSTANCE.getCommandManager().getPrefix() + "remoteview §3again to go back to yours.");
               {}
               break;
            }

            {}
         }
      }
   }

   @NotNull
   @Override
   public List tabComplete(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      String[] strings = var1;
      int i = 0;
      boolean bl;
      if (strings.length == 0) {
         bl = true;
         {}
      } else {
         bl = false;
      }

      if (bl) {
         return CollectionsKt.emptyList();
      }

      switch (var1.length) {
         case 1:
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
               Intrinsics.throwNpe();
            }

            Iterable iterable1 = iWorldClient.getPlayerEntities();
            i = 0;
            Iterable iterable = iterable1;
            ArrayList collection = new ArrayList();
            int j = 0;

            for (Object object : iterable) {
               label58: {
                  IEntityPlayer iEntityPlayer = (IEntityPlayer)object;
                  int k = 0;
                  if (iEntityPlayer.getName() != null) {
                     String string1 = iEntityPlayer.getName();
                     if (string1 == null) {
                        Intrinsics.throwNpe();
                     }

                     if (StringsKt.startsWith(string1, var1[0], true)) {
                        bl = true;
                        {}
                        break label58;
                     }
                  }

                  bl = false;
               }

               if (bl) {
                  collection.add(object);
                  {}
               }
            }

            List iterable2 = (Iterable & List)collection;
            i = 0;
            iterable = iterable2;
            collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
            j = 0;

            for (Object object1 : iterable) {
               IEntityPlayer iEntityPlayer1 = (IEntityPlayer)object1;
               Collection collection1 = collection;
               int l = 0;
               String string2 = iEntityPlayer1.getName();
               if (string2 == null) {
                  Intrinsics.throwNpe();
               }

               String string = string2;
               collection1.add(string);
               {}
            }

            return (List)collection;
         default:
            return CollectionsKt.emptyList();
      }
   }

   public RemoteViewCommand() {
      super("remoteview", "rv");
   }
}
