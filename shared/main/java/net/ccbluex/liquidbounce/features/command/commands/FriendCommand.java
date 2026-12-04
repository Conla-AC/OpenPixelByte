package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.file.configs.FriendsConfig;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/command/commands/FriendCommand;",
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
public final class FriendCommand extends Command {
   @Override
   public void execute(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      if (var1.length > 1) {
         FriendsConfig friendsConfig = LiquidBounce.INSTANCE.getFileManager().friendsConfig;
         if (StringsKt.equals(var1[1], "add", true)) {
            if (var1.length > 2) {
               String string1 = var1[2];
               CharSequence charSequence = string1;
               boolean bl = false;
               boolean bl1;
               if (charSequence.length() == 0) {
                  bl1 = true;
                  {}
               } else {
                  bl1 = false;
               }

               if (bl1) {
                  this.chat("The name is empty.");
                  return;
               }

               if (var1.length > 3) {
                  bl1 = friendsConfig.addFriend(string1, StringUtils.toCompleteString(var1, 3));
                  {}
               } else {
                  bl1 = friendsConfig.addFriend(string1);
               }

               if (bl1) {
                  LiquidBounce.INSTANCE.getFileManager().saveConfig(friendsConfig);
                  this.chat("§a§l" + string1 + "§3 was added to your friend list.");
                  this.playEdit();
                  {}
               } else {
                  this.chat("The name is already in the list.");
               }

               return;
            }

            this.chatSyntax("friend add <name> [alias]");
            return;
         }

         if (StringsKt.equals(var1[1], "remove", true)) {
            if (var1.length > 2) {
               String string = var1[2];
               if (friendsConfig.removeFriend(string)) {
                  LiquidBounce.INSTANCE.getFileManager().saveConfig(friendsConfig);
                  this.chat("§a§l" + string + "§3 was removed from your friend list.");
                  this.playEdit();
                  {}
               } else {
                  this.chat("This name is not in the list.");
               }

               return;
            }

            this.chatSyntax("friend remove <name>");
            return;
         }

         if (StringsKt.equals(var1[1], "clear", true)) {
            Intrinsics.checkExpressionValueIsNotNull(friendsConfig, "friendsConfig");
            int i = friendsConfig.getFriends().size();
            friendsConfig.clearFriends();
            LiquidBounce.INSTANCE.getFileManager().saveConfig(friendsConfig);
            this.chat("Removed " + i + " friend(s).");
            return;
         }

         if (StringsKt.equals(var1[1], "list", true)) {
            this.chat("Your Friends:");
            Intrinsics.checkExpressionValueIsNotNull(friendsConfig, "friendsConfig");

            for (FriendsConfig.Friend friend : friendsConfig.getFriends()) {
               StringBuilder stringBuilder = new StringBuilder().append("§7> §a§l");
               Intrinsics.checkExpressionValueIsNotNull(friend, "friend");
               this.chat(stringBuilder.append(friend.getPlayerName()).append(" §c(§7§l").append(friend.getAlias()).append("§c)").toString());
               {}
            }

            this.chat("You have §c" + friendsConfig.getFriends().size() + "§3 friends.");
            return;
         }
      }

      this.chatSyntax("friend <add/remove/list/clear>");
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

      List list;
      switch (var1.length) {
         case 1:
            Iterable iterable1 = CollectionsKt.listOf("add", "remove", "list", "clear");
            i = 0;
            Iterable iterable6 = iterable1;
            ArrayList collection2 = new ArrayList();
            int n = 0;

            for (Object object1 : iterable6) {
               String string3 = (String)object1;
               int p = 0;
               if (StringsKt.startsWith(string3, var1[0], true)) {
                  collection2.add(object1);
                  {}
               }
            }

            list = (List)collection2;
            {}
            break;
         case 2:
            String string1 = var1[0];
            i = 0;
            if (string1 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string6 = string1.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string6, "(this as java.lang.String).toLowerCase()");
            String string2 = string6;
            switch (string2) {
               case "remove":
                  {
                     {}

                     FriendsConfig friendsConfig = LiquidBounce.INSTANCE.getFileManager().friendsConfig;
                     Intrinsics.checkExpressionValueIsNotNull(friendsConfig, "LiquidBounce.fileManager.friendsConfig");
                     List list1 = friendsConfig.getFriends();
                     Intrinsics.checkExpressionValueIsNotNull(list1, "LiquidBounce.fileManager.friendsConfig.friends");
                     Iterable iterable4 = list1;
                     int m = 0;
                     Iterable iterable7 = iterable4;
                     ArrayList collection3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable4, 10));
                     int o = 0;

                     for (Object object3 : iterable7) {
                        FriendsConfig.Friend friend = (FriendsConfig.Friend)object3;
                        Collection collection4 = collection3;
                        int r = 0;
                        Intrinsics.checkExpressionValueIsNotNull(friend, "it");
                        String string5 = friend.getPlayerName();
                        collection4.add(string5);
                        {}
                     }

                     List iterable5 = (Iterable & List)collection3;
                     m = 0;
                     iterable7 = iterable5;
                     collection3 = new ArrayList();
                     o = 0;

                     for (Object object4 : iterable7) {
                        String string4 = (String)object4;
                        int s = 0;
                        Intrinsics.checkExpressionValueIsNotNull(string4, "it");
                        if (StringsKt.startsWith(string4, var1[1], true)) {
                           collection3.add(object4);
                           {}
                        }
                     }

                     return (List)collection3;
                  }
                  
               case "add":
                  {
                     {}

                     IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                     if (iWorldClient == null) {
                        Intrinsics.throwNpe();
                     }

                     Iterable iterable2 = iWorldClient.getPlayerEntities();
                     int j = 0;
                     Iterable iterable = iterable2;
                     ArrayList collection = new ArrayList();
                     int k = 0;

                     for (Object object : iterable) {
                        IEntityPlayer iEntityPlayer = (IEntityPlayer)object;
                        int l = 0;
                        String string7 = iEntityPlayer.getName();
                        if (string7 != null) {
                           bl = StringsKt.startsWith(string7, var1[1], true);
                           {}
                        } else {
                           bl = false;
                        }

                        if (bl) {
                           collection.add(object);
                           {}
                        }
                     }

                     List iterable3 = (Iterable & List)collection;
                     j = 0;
                     iterable = iterable3;
                     collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
                     k = 0;

                     for (Object object2 : iterable) {
                        IEntityPlayer iEntityPlayer1 = (IEntityPlayer)object2;
                        Collection collection1 = collection;
                        int q = 0;
                        String string8 = iEntityPlayer1.getName();
                        if (string8 == null) {
                           Intrinsics.throwNpe();
                        }

                        String string = string8;
                        collection1.add(string);
                        {}
                     }

                     return (List)collection;
                  }
            }

            return CollectionsKt.emptyList();
         default:
            list = CollectionsKt.emptyList();
      }

      return list;
   }

   public FriendCommand() {
      super("friend", "friends");
   }
}
