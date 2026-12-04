package net.ccbluex.liquidbounce.features.command;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.commands.AutoSettingsCommand;
import net.ccbluex.liquidbounce.features.command.commands.BindCommand;
import net.ccbluex.liquidbounce.features.command.commands.BindsCommand;
import net.ccbluex.liquidbounce.features.command.commands.EnchantCommand;
import net.ccbluex.liquidbounce.features.command.commands.FriendCommand;
import net.ccbluex.liquidbounce.features.command.commands.GiveCommand;
import net.ccbluex.liquidbounce.features.command.commands.HClipCommand;
import net.ccbluex.liquidbounce.features.command.commands.HelpCommand;
import net.ccbluex.liquidbounce.features.command.commands.HideCommand;
import net.ccbluex.liquidbounce.features.command.commands.HoloStandCommand;
import net.ccbluex.liquidbounce.features.command.commands.HurtCommand;
import net.ccbluex.liquidbounce.features.command.commands.LocalAutoSettingsCommand;
import net.ccbluex.liquidbounce.features.command.commands.LoginCommand;
import net.ccbluex.liquidbounce.features.command.commands.PanicCommand;
import net.ccbluex.liquidbounce.features.command.commands.PingCommand;
import net.ccbluex.liquidbounce.features.command.commands.PrefixCommand;
import net.ccbluex.liquidbounce.features.command.commands.ReloadCommand;
import net.ccbluex.liquidbounce.features.command.commands.RemoteViewCommand;
import net.ccbluex.liquidbounce.features.command.commands.RenameCommand;
import net.ccbluex.liquidbounce.features.command.commands.SayCommand;
import net.ccbluex.liquidbounce.features.command.commands.ScriptManagerCommand;
import net.ccbluex.liquidbounce.features.command.commands.ServerInfoCommand;
import net.ccbluex.liquidbounce.features.command.commands.ShortcutCommand;
import net.ccbluex.liquidbounce.features.command.commands.TacoCommand;
import net.ccbluex.liquidbounce.features.command.commands.TargetCommand;
import net.ccbluex.liquidbounce.features.command.commands.ToggleCommand;
import net.ccbluex.liquidbounce.features.command.commands.UsernameCommand;
import net.ccbluex.liquidbounce.features.command.commands.VClipCommand;
import net.ccbluex.liquidbounce.features.command.shortcuts.Shortcut;
import net.ccbluex.liquidbounce.features.command.shortcuts.ShortcutParser;
import net.ccbluex.liquidbounce.features.command.special.ChatAdminCommand;
import net.ccbluex.liquidbounce.features.command.special.ChatTokenCommand;
import net.ccbluex.liquidbounce.features.command.special.LiquidChatCommand;
import net.ccbluex.liquidbounce.features.command.special.PrivateChatCommand;
import net.ccbluex.liquidbounce.features.command.special.XrayCommand;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\nJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\nJ\u001d\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0005J\u0006\u0010!\u001a\u00020\u001aJ\u0016\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nJ\u0010\u0010$\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u0005J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\nR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006&",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/command/CommandManager;",
         "",
         "()V",
         "commands",
         "",
         "Lnet/ccbluex/liquidbounce/features/command/Command;",
         "getCommands",
         "()Ljava/util/List;",
         "latestAutoComplete",
         "",
         "",
         "getLatestAutoComplete",
         "()[Ljava/lang/String;",
         "setLatestAutoComplete",
         "([Ljava/lang/String;)V",
         "[Ljava/lang/String;",
         "prefix",
         "",
         "getPrefix",
         "()C",
         "setPrefix",
         "(C)V",
         "autoComplete",
         "",
         "input",
         "executeCommands",
         "",
         "getCommand",
         "name",
         "getCompletions",
         "(Ljava/lang/String;)[Ljava/lang/String;",
         "registerCommand",
         "command",
         "registerCommands",
         "registerShortcut",
         "script",
         "unregisterCommand",
         "unregisterShortcut",
         "LiquidBounce"
   }
)
public final class CommandManager {
   @NotNull
   public final List<Command> commands;
   @NotNull
   public String[] latestAutoComplete;
   public char prefix;

   @NotNull
   public final List<Command> getCommands() {
      return this.commands;
   }

   @NotNull
   public final String[] getLatestAutoComplete() {
      return this.latestAutoComplete;
   }

   public final void setLatestAutoComplete(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
      this.latestAutoComplete = var1;
   }

   public final char getPrefix() {
      return this.prefix;
   }

   public final void setPrefix(char var1) {
      this.prefix = var1;
   }

   public final void registerCommands() {
      this.registerCommand(new BindCommand());
      this.registerCommand(new VClipCommand());
      this.registerCommand(new HClipCommand());
      this.registerCommand(new HelpCommand());
      this.registerCommand(new SayCommand());
      this.registerCommand(new FriendCommand());
      this.registerCommand(new AutoSettingsCommand());
      this.registerCommand(new LocalAutoSettingsCommand());
      this.registerCommand(new ServerInfoCommand());
      this.registerCommand(new ToggleCommand());
      this.registerCommand(new HurtCommand());
      this.registerCommand(new GiveCommand());
      this.registerCommand(new UsernameCommand());
      this.registerCommand(new TargetCommand());
      this.registerCommand(new TacoCommand());
      this.registerCommand(new BindsCommand());
      this.registerCommand(new HoloStandCommand());
      this.registerCommand(new PanicCommand());
      this.registerCommand(new PingCommand());
      this.registerCommand(new RenameCommand());
      this.registerCommand(new EnchantCommand());
      this.registerCommand(new ReloadCommand());
      this.registerCommand(new LoginCommand());
      this.registerCommand(new ScriptManagerCommand());
      this.registerCommand(new RemoteViewCommand());
      this.registerCommand(new PrefixCommand());
      this.registerCommand(new ShortcutCommand());
      this.registerCommand(new HideCommand());
      this.registerCommand(new XrayCommand());
      this.registerCommand(new LiquidChatCommand());
      this.registerCommand(new PrivateChatCommand());
      this.registerCommand(new ChatTokenCommand());
      this.registerCommand(new ChatAdminCommand());
   }

   public final void executeCommands(@NotNull String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "input");

      for (Command command : this.commands) {
         Collection collection = StringsKt.split$default(var1, new String[]{" "}, false, 0, 6, null);
         int i = 0;
         Collection collection1 = collection;
         Object[] objects = collection1.toArray(new String[0]);
         if (objects == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
         }

         String[] strings = (String[])objects;
         if (StringsKt.equals(strings[0], this.prefix + command.getCommand(), true)) {
            command.execute(strings);
            return;
         }

         String[] strings1 = command.getAlias();
         int j = strings1.length;
         i = 0;

         while (i < j) {
            String string = strings1[i];
            if (StringsKt.equals(strings[0], this.prefix + string, true)) {
               command.execute(strings);
               return;
            }

            {}

            i++;
            {}
         }

         {}
      }

      ClientUtils.displayChatMessage("§cCommand not found. Type " + this.prefix + "help to view all commands.");
   }

   public final boolean autoComplete(@NotNull String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "input");
      CommandManager commandManager1 = this;
      String[] strings3 = this.getCompletions(var1);
      if (strings3 != null) {
         {}
      } else {
         CommandManager commandManager = this;
         String[] strings2 = new String[0];
         commandManager1 = commandManager;
         strings3 = strings2;
      }

      commandManager1.latestAutoComplete = strings3;
      if (StringsKt.startsWith$default(var1, this.prefix, false, 2, null)) {
         String[] strings = this.latestAutoComplete;
         boolean bl = false;
         String[] strings1 = strings;
         boolean bl1 = false;
         boolean bl2;
         if (strings1.length == 0) {
            bl2 = true;
            {}
         } else {
            bl2 = false;
         }

         boolean bl3;
         if (!bl2) {
            bl3 = true;
            {}
         } else {
            bl3 = false;
         }

         if (bl3) {
            {}

            return true;
         }
      }

      return false;
   }

   public final String[] getCompletions(String var1) {
      String string = var1;
      boolean bl = false;
      boolean bl3;
      if (string.length() > 0) {
         bl3 = true;
         {}
      } else {
         bl3 = false;
      }

      if (bl3) {
         string = var1;
         bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         char[] d = string.toCharArray();
         Intrinsics.checkExpressionValueIsNotNull(d, "(this as java.lang.String).toCharArray()");
         if (d[0] == this.prefix) {
            List list = StringsKt.split$default(var1, new String[]{" "}, false, 0, 6, null);
            String[] strings;
            if (list.size() > 1) {
               String string1 = (String)list.get(0);
               byte b = 1;
               CommandManager commandManager = this;
               int i = 0;
               if (string1 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string9 = string1.substring(b);
               Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.String).substring(startIndex)");
               String string4 = string9;
               Command command1 = commandManager.getCommand(string4);
               List list2;
               if (command1 != null) {
                  Collection collection2 = CollectionsKt.drop(list, 1);
                  Command command3 = command1;
                  i = 0;
                  Collection collection = collection2;
                  Object[] objects5 = collection.toArray(new String[0]);
                  if (objects5 == null) {
                     throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                  }

                  Object[] objects4 = objects5;
                  list2 = command3.tabComplete((String[])objects4);
                  {}
               } else {
                  list2 = null;
               }

               List list1 = list2;
               if (list1 != null) {
                  Collection collection3 = list1;
                  i = 0;
                  Collection collection5 = collection3;
                  Object[] objects6 = collection5.toArray(new String[0]);
                  if (objects6 == null) {
                     throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                  }

                  strings = (String[])objects6;
                  {}
               } else {
                  strings = null;
                  {}
               }
            } else {
               String string6 = var1;
               int p = 1;
               boolean bl1 = false;
               if (string6 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string10 = string6.substring(p);
               Intrinsics.checkExpressionValueIsNotNull(string10, "(this as java.lang.String).substring(startIndex)");
               String string5 = string10;
               Iterable iterable = this.commands;
               p = 0;
               Iterable iterable2 = iterable;
               ArrayList collection6 = new ArrayList();
               int j = 0;

               for (Object object : iterable2) {
                  label125: {
                     Command command = (Command)object;
                     int k = 0;
                     if (!StringsKt.startsWith(command.getCommand(), string5, true)) {
                        Object[] objects = command.getAlias();
                        int l = 0;
                        Object[] objects1 = objects;
                        int m = objects1.length;
                        int n = 0;

                        while (true) {
                           if (n >= m) {
                              bl3 = false;
                              break;
                           }

                           Object object1 = objects1[n];
                           String string2 = (String)object1;
                           int o = 0;
                           if (StringsKt.startsWith(string2, string5, true)) {
                              bl3 = true;
                              {}
                              break;
                           }

                           n++;
                           {}
                        }

                        if (!bl3) {
                           bl3 = false;
                           break label125;
                        }
                     }

                     bl3 = true;
                     {}
                  }

                  if (bl3) {
                     collection6.add(object);
                     {}
                  }
               }

               List iterable1 = (Iterable & List)collection6;
               p = 0;
               Iterable iterable3 = iterable1;
               collection6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable1, 10));
               j = 0;

               for (Object object2 : iterable3) {
                  Command command2 = (Command)object2;
                  Collection collection7 = collection6;
                  int q = 0;
                  String completedName;
                  if (StringsKt.startsWith(command2.getCommand(), string5, true)) {
                     completedName = command2.getCommand();
                     {}
                  } else {
                     Object[] objects2 = command2.getAlias();
                     int r = 0;
                     Object[] objects3 = objects2;
                     int s = objects3.length;
                     int t = 0;

                     while (true) {
                        if (t >= s) {
                           throw ((new NoSuchElementException("Array contains no element matching the predicate.")));
                        }

                        Object object3 = objects3[t];
                        String string7 = (String)object3;
                        int u = 0;
                        if (StringsKt.startsWith(string7, string5, true)) {
                           completedName = (String)object3;
                           {}
                           break;
                        }

                        t++;
                        {}
                     }
                  }

                  String string3 = completedName;
                  char c = this.prefix;
                  boolean bl2 = false;
                  String string8 = String.valueOf(c) + string3;
                  collection7.add(string8);
                  {}
               }

               List collection1 = (Collection & List)collection6;
               p = 0;
               Collection collection4 = collection1;
               Object[] objects7 = collection4.toArray(new String[0]);
               if (objects7 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
               }

               strings = (String[])objects7;
            }

            return strings;
         }
      }

      return null;
   }

   @Nullable
   public final Command getCommand(@NotNull String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "name");
      Iterable iterable = this.commands;
      boolean bl = false;
      Iterable iterable1 = iterable;
      boolean bl1 = false;
      Iterator iterator = iterable1.iterator();

      Object object2;
      boolean bl3;
      while (true) {
         boolean bl2;
         if (!iterator.hasNext()) {
            object2 = null;
            break;
         }

         Object object;
         label43: {
            object = iterator.next();
            Command command = (Command)object;
            int i = 0;
            if (!StringsKt.equals(command.getCommand(), var1, true)) {
               Object[] objects = command.getAlias();
               int j = 0;
               Object[] objects1 = objects;
               int k = objects1.length;
               int l = 0;

               while (true) {
                  if (l >= k) {
                     bl3 = false;
                     break;
                  }

                  Object object1 = objects1[l];
                  String string = (String)object1;
                  int m = 0;
                  if (StringsKt.equals(string, var1, true)) {
                     bl3 = true;
                     {}
                     break;
                  }

                  l++;
                  {}
               }

               if (!bl3) {
                  bl2 = false;
                  break label43;
               }
            }

            bl2 = true;
            {}
         }

         if (bl2) {
            object2 = object;
            {}
            break;
         }
      }

      return (Command)object2;
   }

   public final boolean registerCommand(@NotNull Command var1) {
      Intrinsics.checkParameterIsNotNull(var1, "command");
      return this.commands.add(var1);
   }

   public final void registerShortcut(@NotNull String var1, @NotNull String var2) {
      Intrinsics.checkParameterIsNotNull(var1, "name");
      Intrinsics.checkParameterIsNotNull(var2, "script");
      if (this.getCommand(var1) == null) {
         Iterable iterable = ShortcutParser.INSTANCE.parse(var2);
         String string = var1;
         CommandManager commandManager = this;
         int i = 0;
         Iterable iterable1 = iterable;
         ArrayList collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
         int j = 0;

         for (Object object : iterable1) {
            List list = (List)object;
            Collection collection3 = collection;
            int k = 0;
            Command command3 = this.getCommand((String)list.get(0));
            if (command3 == null) {
               throw ((new IllegalArgumentException("Command " + (String)list.get(0) + " not found!")));
            }

            {}

            Command command = command3;
            Collection collection1 = list;
            Command command1 = command;
            int l = 0;
            Collection collection2 = collection1;
            Object[] objects2 = collection2.toArray(new String[0]);
            if (objects2 == null) {
               throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }

            Object[] objects = objects2;
            Object[] objects1 = objects;
            Command command2 = command1;
            Pair pair = new Pair(command2, objects1);
            collection3.add(pair);
            {}
         }

         List list2 = (List)collection;
         List list1 = list2;
         String string1 = string;
         commandManager.registerCommand(new Shortcut(string1, list1));
         LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().shortcutsConfig);
         if ("  ".length() != "   ".length()) {
            ;
         }
      } else {
         throw ((new IllegalArgumentException("Command already exists!")));
      }
   }

   public final boolean unregisterShortcut(@NotNull final String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "name");
      boolean bl = this.commands.removeIf(new Predicate<Command>() {
         public final boolean test(@NotNull Command var1x) {
            Intrinsics.checkParameterIsNotNull(var1x, "it");
            boolean bl1;
            if (var1x instanceof Shortcut && StringsKt.equals(var1x.getCommand(), var1, true)) {
               bl1 = true;
               {}
            } else {
               bl1 = false;
            }

            return bl1;
         }
      });
      LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().shortcutsConfig);
      return bl;
   }

   public final boolean unregisterCommand(@Nullable Command var1) {
      Collection collection = this.commands;
      boolean bl = false;
      if (collection == null) {
         throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
      } else {
         return TypeIntrinsics.asMutableCollection(collection).remove(var1);
      }
   }

   public CommandManager() {
      CommandManager commandManager = this;
      boolean bl = false;
      List list = new ArrayList();
      this.commands = list;
      commandManager = this;
      String[] strings = new String[0];
      commandManager.latestAutoComplete = strings;
      this.prefix = '.';
   }
}
