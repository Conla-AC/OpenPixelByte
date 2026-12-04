package net.ccbluex.liquidbounce.recovered.custom;

import java.util.concurrent.ThreadLocalRandom;

public class StringUtils {
   public static String randomStringDefault(int var0) {
      return randomString("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ_", var0);
   }

   public static String randomString(String var0, int var1) {
      StringBuilder stringBuilder = new StringBuilder();
      int i = 0;

      while (i < var1) {
         stringBuilder.append(var0.charAt(ThreadLocalRandom.current().nextInt(0, var0.length() - 1)));
         i++;
         {}
      }

      return stringBuilder.toString();
   }

   public static boolean isBlank(String var0) {
      if (var0 == null) {
         return true;
      }

      int i = 0;

      while (i < var0.length()) {
         if (!Character.isWhitespace(var0.charAt(i))) {
            return false;
         }

         i++;
         {}
      }

      return true;
   }

   public static boolean isEmojiCharacter(char var0) {
      boolean bl;
      if (var0 == 0
         || var0 == '\t'
         || var0 == '\n'
         || var0 == '\r'
         || var0 >= ' ' && var0 <= '\ud7ff'
         || var0 >= '\ue000' && var0 <= '�'
         || var0 >= 65536 && var0 <= 1114111) {
         bl = true;
         {}
      } else {
         bl = false;
      }

      return bl;
   }

   public static String filterEmoji(String var0) {
      if (isBlank(var0)) {
         return var0;
      }

      StringBuilder stringBuilder = null;
      int i = var0.length();
      int j = 0;

      while (j < i) {
         char c = var0.charAt(j);
         if (isEmojiCharacter(c)) {
            if (stringBuilder == null) {
               stringBuilder = new StringBuilder(var0.length());
            }

            stringBuilder.append(c);
         }

         j++;
         {}
      }

      if (stringBuilder == null) {
         return var0;
      } else {
         return stringBuilder.length() == i ? var0 : stringBuilder.toString();
      }
   }
}
