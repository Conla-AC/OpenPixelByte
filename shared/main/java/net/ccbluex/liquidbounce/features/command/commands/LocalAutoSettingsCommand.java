package net.ccbluex.liquidbounce.features.command.commands;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotifyType;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.SettingsUtils;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\u000e¨\u0006\u000f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/command/commands/LocalAutoSettingsCommand;",
         "Lnet/ccbluex/liquidbounce/features/command/Command;",
         "()V",
         "execute",
         "",
         "args",
         "",
         "",
         "([Ljava/lang/String;)V",
         "getLocalSettings",
         "Ljava/io/File;",
         "()[Ljava/io/File;",
         "tabComplete",
         "",
         "([Ljava/lang/String;)Ljava/util/List;",
         "LiquidBounce"
   }
)
public final class LocalAutoSettingsCommand extends Command {
   @Override
   public void execute(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      if (var1.length > 1) {
         if (StringsKt.equals(var1[1], "load", true)) {
            if (var1.length <= 2) {
               this.chatSyntax("localautosettings load <name>");
               return;
            }

            File file3 = new File(LiquidBounce.INSTANCE.getFileManager().settingsDir, var1[2]);
            if (file3.exists()) {
               try {
                  this.chat("§9Loading settings...");
                  String string2 = FilesKt.readText$default(file3, null, 1, null);
                  this.chat("§9Set settings...");
                  SettingsUtils.INSTANCE.executeScript(string2);
                  this.chat("§6Settings applied successfully.");
                  LiquidBounce.INSTANCE.getHud().addNotification(new Notification("Configs", "Updated Settings", NotifyType.INFO, 0, 0, 24, null));
                  this.playEdit();
               } catch (Exception iOException) {
                if (!(iOException instanceof IOException)) throw LocalAutoSettingsCommand.<RuntimeException>recoveryCheckedError(iOException);
                  iOException.printStackTrace();
                  return;
               }

               {}

               return;
            }

            this.chat("§cSettings file does not exist!");
            return;
         }

         if (StringsKt.equals(var1[1], "save", true)) {
            if (var1.length > 2) {
               File file2 = new File(LiquidBounce.INSTANCE.getFileManager().settingsDir, var1[2]);

               try {
                  if (file2.exists()) {
                     file2.delete();
                  }

                  file2.createNewFile();
                  String string4;
                  if (var1.length > 3) {
                     string4 = StringUtils.toCompleteString(var1, 3);
                     Intrinsics.checkExpressionValueIsNotNull(string4, "StringUtils.toCompleteString(args, 3)");
                     String string3 = string4;
                     boolean bl1 = false;
                     if (string3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                     }

                     string4 = string3.toLowerCase();
                     Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
                     {}
                  } else {
                     string4 = "values";
                  }

                  String string1 = string4;
                  boolean bl4;
                  if (!StringsKt.contains$default(string1, "all", false, 2, null) && !StringsKt.contains$default(string1, "values", false, 2, null)) {
                     bl4 = false;
                  } else {
                     bl4 = true;
                     {}
                  }

                  boolean bl = bl4;
                  boolean bl5;
                  if (!StringsKt.contains$default(string1, "all", false, 2, null) && !StringsKt.contains$default(string1, "binds", false, 2, null)) {
                     bl5 = false;
                  } else {
                     bl5 = true;
                     {}
                  }

                  boolean bl2 = bl5;
                  boolean bl6;
                  if (!StringsKt.contains$default(string1, "all", false, 2, null) && !StringsKt.contains$default(string1, "states", false, 2, null)) {
                     bl6 = false;
                  } else {
                     bl6 = true;
                     {}
                  }

                  boolean bl3 = bl6;
                  if (!bl && !bl2 && !bl3) {
                     this.chatSyntaxError();
                     return;
                  }

                  this.chat("§9Creating settings...");
                  String string = SettingsUtils.INSTANCE.generateScript(bl, bl2, bl3);
                  this.chat("§9Saving settings...");
                  FilesKt.writeText$default(file2, string, null, 2, null);
                  this.chat("§6Settings saved successfully.");
               } catch (Throwable throwable) {
                  this.chat("§cFailed to create local config: §3" + throwable.getMessage());
                  ClientUtils.getLogger().error("Failed to create local config.", throwable);
                  return;
               }

               {}

               return;
            }

            this.chatSyntax("localsettings save <name> [all/values/binds/states]...");
            return;
         }

         if (StringsKt.equals(var1[1], "delete", true)) {
            if (var1.length > 2) {
               File file1 = new File(LiquidBounce.INSTANCE.getFileManager().settingsDir, var1[2]);
               if (file1.exists()) {
                  file1.delete();
                  this.chat("§6Settings file deleted successfully.");
                  return;
               }

               this.chat("§cSettings file does not exist!");
               return;
            }

            this.chatSyntax("localsettings delete <name>");
            return;
         }

         if (StringsKt.equals(var1[1], "list", true)) {
            this.chat("§cSettings:");
            File[] files2 = this.getLocalSettings();
            if (files2 != null) {
               {}

               File[] files = files2;
               File[] files1 = files;
               int j = files1.length;
               int i = 0;

               while (i < j) {
                  File file = files1[i];
                  this.chat("> " + file.getName());
                  i++;
                  {}
               }

               return;
            }

            return;
         }
      }

      this.chatSyntax("localsettings <load/save/list/delete>");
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
            Iterable iterable = CollectionsKt.listOf("delete", "list", "load", "save");
            i = 0;
            Iterable iterable2 = iterable;
            ArrayList collection2 = new ArrayList();
            int o = 0;

            for (Object object2 : iterable2) {
               String string3 = (String)object2;
               int p = 0;
               if (StringsKt.startsWith(string3, var1[0], true)) {
                  collection2.add(object2);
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

            String string5 = string1.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toLowerCase()");
            String string2 = string5;
            switch (string2) {
               case "delete":
                  
                  break;
               case "load":
                  {
                     {}
                     break;
                  }

                  
               default:
                  return CollectionsKt.emptyList();
            }

            File[] files1 = this.getLocalSettings();
            if (files1 != null) {
               {}

               File[] files = files1;
               Object[] objects = files;
               int j = 0;
               Object[] objects1 = objects;
               ArrayList collection = new ArrayList(objects.length);
               int k = 0;
               Object[] objects2 = objects1;
               int l = objects2.length;
               int m = 0;

               while (m < l) {
                  Object object = objects2[m];
                  Object object1 = object;
                  Collection collection1 = collection;
                  int n = 0;
                  String string = ((File)object1).getName();
                  collection1.add(string);
                  m++;
                  {}
               }

               List iterable1 = (Iterable & List)collection;
               j = 0;
               Iterable iterable3 = iterable1;
               collection = new ArrayList();
               k = 0;

               for (Object object3 : iterable3) {
                  String string4 = (String)object3;
                  int q = 0;
                  Intrinsics.checkExpressionValueIsNotNull(string4, "it");
                  if (StringsKt.startsWith(string4, var1[1], true)) {
                     collection.add(object3);
                     {}
                  }
               }

               return (List)collection;
            }

            return CollectionsKt.emptyList();
         default:
            list = CollectionsKt.emptyList();
      }

      return list;
   }

   public final File[] getLocalSettings() {
      return LiquidBounce.INSTANCE.getFileManager().settingsDir.listFiles();
   }

   public LocalAutoSettingsCommand() {
      super("localautosettings", "localsetting", "localsettings", "localconfig");
   }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryCheckedError(Throwable error) throws E { throw (E)error; }
}
