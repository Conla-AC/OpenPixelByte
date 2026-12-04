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
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/command/commands/PanicCommand;",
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
public final class PanicCommand extends Command {
   @Override
   public void execute(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
      int i = 0;
      Iterable iterable1 = iterable;
      ArrayList collection = new ArrayList();
      int j = 0;

      for (Object object : iterable1) {
         Module module = (Module)object;
         int k = 0;
         if (module.getState()) {
            collection.add(object);
            {}
         }
      }

      List list = (List)collection;
      String string = null;
       String string1;
      if (var1.length > 1) {
         CharSequence charSequence = var1[1];
         boolean bl = false;
         boolean bl2;
         if (charSequence.length() > 0) {
            bl2 = true;
            {}
         } else {
            bl2 = false;
         }

         if (bl2) {
            String string2 = var1[1];
            boolean bl1 = false;
            if (string2 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            label132: {
               String string4 = string2.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
               String string3 = string4;
               switch (string3) {
                  case "all":
                     {
                        {}

                        string1 = "all";
                        {}
                        break label132;
                     }
                     
                  case "nonrender":
                     {
                        {}

                        iterable1 = list;
                        int n = 0;
                        Iterable iterable2 = iterable1;
                        ArrayList collection1 = new ArrayList();
                        int p = 0;

                        for (Object object2 : iterable2) {
                           Module module1 = (Module)object2;
                           int l = 0;
                           if (module1.getCategory() != ModuleCategory.RENDER) {
                              bl2 = true;
                              {}
                           } else {
                              bl2 = false;
                           }

                           if (bl2) {
                              collection1.add(object2);
                              {}
                           }
                        }

                        list = (List)collection1;
                        string1 = "all non-render";
                        {}
                        break label132;
                     }
               }

               Object[] objects = ModuleCategory.values();
               j = 0;
               Object[] objects1 = objects;
               ArrayList collection2 = new ArrayList();
               int q = 0;
               Object[] objects2 = objects1;
               int s = objects2.length;
               int t = 0;

               while (t < s) {
                  Object object1 = objects2[t];
                  ModuleCategory moduleCategory = (ModuleCategory)object1;
                  int m = 0;
                  if (StringsKt.equals(moduleCategory.getDisplayName(), var1[1], true)) {
                     collection2.add(object1);
                  }

                  t++;
                  {}
               }

               iterable1 = (List)collection2;
               if (((java.util.List)iterable1).isEmpty()) {
                  this.chat("Category " + var1[1] + " not found");
                  return;
               }

               ModuleCategory moduleCategory1 = (ModuleCategory)((java.util.List)iterable1).get(0);
               Iterable iterable3 = list;
               int o = 0;
               Iterable iterable4 = iterable3;
               ArrayList collection3 = new ArrayList();
               int r = 0;

               for (Object object3 : iterable4) {
                  Module module3 = (Module)object3;
                  int u = 0;
                  if (module3.getCategory() == moduleCategory1) {
                     bl2 = true;
                     {}
                  } else {
                     bl2 = false;
                  }

                  if (bl2) {
                     collection3.add(object3);
                     {}
                  }
               }

               list = (List)collection3;
               string1 = "all " + moduleCategory1.getDisplayName();
               {}
            }

            for (Object selectedModule : list) {
               Module module2 = (Module)selectedModule;
               module2.setState(false);
               {}
            }

            this.chat("Disabled " + string1 + " modules.");
            return;
         }
      }

      this.chatSyntax("panic <all/nonrender/combat/player/movement/render/world/misc/exploit/fun>");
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
            Iterable iterable1 = CollectionsKt.listOf("all", "nonrender", "combat", "player", "movement", "render", "world", "misc", "exploit", "fun");
            i = 0;
            Iterable iterable = iterable1;
            ArrayList collection = new ArrayList();
            int j = 0;

            for (Object object : iterable) {
               String string = (String)object;
               int k = 0;
               if (StringsKt.startsWith(string, var1[0], true)) {
                  collection.add(object);
                  {}
               }
            }

            list = (List)collection;
            {}
            break;
         default:
            list = CollectionsKt.emptyList();
      }

      return list;
   }

   public PanicCommand() {
      super("panic");
   }
}
