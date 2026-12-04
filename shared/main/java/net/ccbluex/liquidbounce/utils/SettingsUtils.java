package net.ccbluex.liquidbounce.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.modules.misc.NameProtect;
import net.ccbluex.liquidbounce.features.module.modules.misc.Spammer;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\f",
   d2 = {
         "Lnet/ccbluex/liquidbounce/utils/SettingsUtils;",
         "",
         "()V",
         "executeScript",
         "",
         "script",
         "",
         "generateScript",
         "values",
         "",
         "binds",
         "states",
         "LiquidBounce"
   }
)
public final class SettingsUtils {
   public static final SettingsUtils INSTANCE;

   public final void executeScript(@NotNull String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "script");
      Iterable iterable = StringsKt.lines(var1);
      int i = 0;
      Iterable iterable1 = iterable;
      ArrayList collection = new ArrayList();
      int j = 0;

      for (Object object : iterable1) {
         String string = (String)object;
         int k = 0;
         CharSequence charSequence = string;
         boolean bl = false;
         boolean bl7;
         if (charSequence.length() > 0) {
            bl7 = true;
            {}
         } else {
            bl7 = false;
         }

         if (bl7 && !StringsKt.startsWith$default(string, '#', false, 2, null)) {
            bl7 = true;
            {}
         } else {
            bl7 = false;
         }

         if (bl7) {
            collection.add(object);
            {}
         }
      }

      iterable = (Iterable & List)collection;
      i = 0;
      int m = 0;

      for (Object object1 : iterable) {
         int n = m++;
         boolean bl3 = false;
         if (n < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         int o = n;
         String string4 = (String)object1;
         int p = o;
         int q = 0;
         Collection collection1 = StringsKt.split$default(string4, new String[]{" "}, false, 0, 6, null);
         int l = 0;
         Collection collection2 = collection1;
         Object[] objects = collection2.toArray(new String[0]);
         if (objects == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
         }

         String[] strings = (String[])objects;
         if (strings.length <= 1) {
            ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §cSyntax error at line '" + p + "' in setting script.\n§8§lLine: §7" + string4);
            {}
         } else {
            label220: {
               label242: {
                  String string5 = strings[0];
                  switch (string5) {
                     case "unchat":
                        {
                           {}

                           String string15 = StringUtils.toCompleteString(strings, 1);
                           Intrinsics.checkExpressionValueIsNotNull(string15, "StringUtils.toCompleteString(args, 1)");
                           ClientUtils.displayChatMessage(ColorUtils.translateAlternateColorCodes(string15));
                           {}
                           break label220;
                        }
                        
                     case "targetPlayer":
                        {
                           {}
                           break label242;
                        }
                        
                     case "chat":
                        {
                           {}

                           StringBuilder stringBuilder2 = new StringBuilder().append("§7[§3§lAutoSettings§7] §e");
                           String string17 = StringUtils.toCompleteString(strings, 1);
                           Intrinsics.checkExpressionValueIsNotNull(string17, "StringUtils.toCompleteString(args, 1)");
                           ClientUtils.displayChatMessage(stringBuilder2.append(ColorUtils.translateAlternateColorCodes(string17)).toString());
                           {}
                           break label220;
                        }
                        
                     case "load":
                        {
                           {}

                           String string6 = StringUtils.toCompleteString(strings, 1);
                           Intrinsics.checkExpressionValueIsNotNull(string6, "urlRaw");
                           String string13;
                           if (StringsKt.startsWith$default(string6, "http", false, 2, null)) {
                              string13 = string6;
                              {}
                           } else {
                              StringBuilder stringBuilder1 = new StringBuilder().append("https://cloud.liquidbounce.net/LiquidBounce/settings/");
                              String string1 = string6;
                              StringBuilder stringBuilder = stringBuilder1;
                              boolean bl1 = false;
                              String string14 = string1.toLowerCase();
                              Intrinsics.checkExpressionValueIsNotNull(string14, "(this as java.lang.String).toLowerCase()");
                              String string2 = string14;
                              string13 = stringBuilder.append(string2).toString();
                           }

                           String string8 = string13;

                           try {
                              ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §7Loading settings from §a§l" + string8 + "§7...");
                              SettingsUtils settingsUtils = INSTANCE;
                              Intrinsics.checkExpressionValueIsNotNull(string8, "url");
                              settingsUtils.executeScript(HttpUtils.get(string8));
                              ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §7Loaded settings from §a§l" + string8 + "§7.");
                           } catch (Exception exception1) {
                              ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §7Failed to load settings from §a§l" + string8 + "§7.");
                              if (-" ".length() <= 0) {
                                 break label220;
                              }

                              return;
                           }

                           {}
                           break label220;
                        }
                        
                     case "targetInvisible":
                        {
                           {}

                           EntityUtils.targetInvisible = StringsKt.equals(strings[1], "true", true);
                           ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §a§l" + strings[0] + "§7 set to §c§l" + EntityUtils.targetInvisible + "§7.");
                           {}
                           break label220;
                        }
                        
                     case "targetDead":
                        {
                           {}

                           EntityUtils.targetDead = StringsKt.equals(strings[1], "true", true);
                           ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §a§l" + strings[0] + "§7 set to §c§l" + EntityUtils.targetDead + "§7.");
                           {}
                           break label220;
                        }
                        
                     case "targetMobs":
                        {
                           {}

                           EntityUtils.targetMobs = StringsKt.equals(strings[1], "true", true);
                           ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §a§l" + strings[0] + "§7 set to §c§l" + EntityUtils.targetMobs + "§7.");
                           {}
                           break label220;
                        }
                        
                     case "targetAnimals":
                        {
                           {}

                           EntityUtils.targetAnimals = StringsKt.equals(strings[1], "true", true);
                           ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §a§l" + strings[0] + "§7 set to §c§l" + EntityUtils.targetAnimals + "§7.");
                           {}
                           break label220;
                        }
                        
                     case "targetPlayers":
                        {
                           {}
                           break label242;
                        }
                  }

                  if (strings.length != 3) {
                     ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §cSyntax error at line '" + p + "' in setting script.\n§8§lLine: §7" + string4);
                     {}
                     continue;
                  }

                  String string7 = strings[0];
                  String string9 = strings[1];
                  String string10 = strings[2];
                  Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(string7);
                  if (module == null) {
                     ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §cModule §a§l" + string7 + "§c was not found!");
                     {}
                     continue;
                  }

                  if (StringsKt.equals(string9, "toggle", true)) {
                     module.setState(StringsKt.equals(string10, "true", true));
                     StringBuilder stringBuilder3 = new StringBuilder()
                        .append("§7[§3§lAutoSettings§7] §a§l")
                        .append(module.getName())
                        .append(" §7was toggled §c§l");
                     String string16;
                     if (module.getState()) {
                        string16 = "on";
                        {}
                     } else {
                        string16 = "off";
                     }

                     ClientUtils.displayChatMessage(stringBuilder3.append(string16).append("§7.").toString());
                     {}
                     continue;
                  }

                  if (StringsKt.equals(string9, "bind", true)) {
                     module.setKeyBind(Keyboard.getKeyIndex(string10));
                     ClientUtils.displayChatMessage(
                        "§7[§3§lAutoSettings§7] §a§l" + module.getName() + " §7was bound to §c§l" + Keyboard.getKeyName(module.getKeyBind()) + "§7."
                     );
                     {}
                     continue;
                  }

                  Value value = module.getValue(string9);
                  if (value == null) {
                     ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §cValue §a§l" + string9 + "§c don't found in module §a§l" + string7 + "§c.");
                     {}
                     continue;
                  }

                  try {
                     Value value1 = value;
                     if (value1 instanceof BoolValue) {
                        BoolValue boolValue1 = (BoolValue)value;
                        String string3 = string10;
                        BoolValue boolValue = boolValue1;
                        boolean bl2 = false;
                        boolean bl4 = Boolean.parseBoolean(string3);
                        boolValue.changeValue(bl4);
                        {}
                     } else if (value1 instanceof FloatValue) {
                        FloatValue floatValue1 = (FloatValue)value;
                        String string11 = string10;
                        FloatValue floatValue = floatValue1;
                        boolean bl5 = false;
                        float f = Float.parseFloat(string11);
                        floatValue.changeValue(f);
                        {}
                     } else if (value1 instanceof IntegerValue) {
                        IntegerValue integerValue1 = (IntegerValue)value;
                        String string12 = string10;
                        IntegerValue integerValue = integerValue1;
                        boolean bl6 = false;
                        int r = Integer.parseInt(string12);
                        integerValue.changeValue(r);
                        {}
                     } else if (value1 instanceof TextValue) {
                        ((TextValue)value).changeValue(string10);
                        {}
                     } else if (value1 instanceof ListValue) {
                        ((ListValue)value).changeValue(string10);
                        {}
                     }

                     ClientUtils.displayChatMessage(
                        "§7[§3§lAutoSettings§7] §a§l" + module.getName() + "§7 value §8§l" + value.getName() + "§7 set to §c§l" + string10 + "§7."
                     );
                  } catch (Exception exception) {
                     ClientUtils.displayChatMessage(
                        "§7[§3§lAutoSettings§7] §a§l"
                           + exception.getClass().getName()
                           + "§7("
                           + exception.getMessage()
                           + ") §cAn Exception occurred while setting §a§l"
                           + string10
                           + "§c to §a§l"
                           + value.getName()
                           + "§c in §a§l"
                           + module.getName()
                           + "§c."
                     );
                     break label220;
                  }

                  {}
                  break label220;
               }

               EntityUtils.targetPlayer = StringsKt.equals(strings[1], "true", true);
               ClientUtils.displayChatMessage("§7[§3§lAutoSettings§7] §a§l" + strings[0] + "§7 set to §c§l" + EntityUtils.targetPlayer + "§7.");
               {}
            }

            {}
         }
      }

      LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().valuesConfig);
   }

   @NotNull
   public final String generateScript(boolean var1, boolean var2, boolean var3) {
      StringBuilder stringBuilder = new StringBuilder();
      Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();
      int i = 0;
      Iterable iterable1 = iterable;
      ArrayList collection = new ArrayList();
      int j = 0;

      for (Object object : iterable1) {
         Module module = (Module)object;
         int k = 0;
         boolean bl;
         if (module.getCategory() != ModuleCategory.RENDER && !(module instanceof NameProtect) && !(module instanceof Spammer)) {
            bl = true;
            {}
         } else {
            bl = false;
         }

         if (bl) {
            collection.add(object);
            {}
         }
      }

      iterable = (Iterable & List)collection;
      i = 0;

      for (Object object2 : iterable) {
         Module module1 = (Module)object2;
         int m = 0;
         if (var1) {
            Iterable iterable2 = module1.getValues();
            int n = 0;

            for (Object object1 : iterable2) {
               Value value = (Value)object1;
               int l = 0;
               stringBuilder.append(module1.getName()).append(" ").append(value.getName()).append(" ").append(value.get()).append("\n");
               {}
            }
         }

         if (var3) {
            stringBuilder.append(module1.getName()).append(" toggle ").append(module1.getState()).append("\n");
         }

         if (var2) {
            stringBuilder.append(module1.getName()).append(" bind ").append(Keyboard.getKeyName(module1.getKeyBind())).append("\n");
         }

         {}
      }

      String string = stringBuilder.toString();
      Intrinsics.checkExpressionValueIsNotNull(string, "stringBuilder.toString()");
      return string;
   }

   static {
      SettingsUtils settingsUtils = new SettingsUtils();
      INSTANCE = settingsUtils;
   }
}
