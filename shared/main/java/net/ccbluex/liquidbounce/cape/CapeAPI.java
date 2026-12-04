package net.ccbluex.liquidbounce.cape;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IThreadDownloadImageData;
import net.ccbluex.liquidbounce.api.minecraft.client.render.WIImageBuffer;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r",
   d2 = {
         "Lnet/ccbluex/liquidbounce/cape/CapeAPI;",
         "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;",
         "()V",
         "capeService",
         "Lnet/ccbluex/liquidbounce/cape/CapeService;",
         "hasCapeService",
         "",
         "loadCape",
         "Lnet/ccbluex/liquidbounce/cape/CapeInfo;",
         "uuid",
         "Ljava/util/UUID;",
         "registerCapeService",
         "",
         "LiquidBounce"
   }
)
public final class CapeAPI extends MinecraftInstance {
   public static CapeService capeService;
   public static final CapeAPI INSTANCE;

   public final void registerCapeService() throws java.io.IOException {
      JsonElement jsonElement1 = new JsonParser().parse(HttpUtils.get("https://cloud.liquidbounce.net/LiquidBounce/capes.json"));
      Intrinsics.checkExpressionValueIsNotNull(jsonElement1, "JsonParser()\n           …IENT_CLOUD}/capes.json\"))");
      JsonObject jsonObject = jsonElement1.getAsJsonObject();
      jsonElement1 = jsonObject.get("serviceType");
      Intrinsics.checkExpressionValueIsNotNull(jsonElement1, "jsonObject.get(\"serviceType\")");
      String string = jsonElement1.getAsString();
      Intrinsics.checkExpressionValueIsNotNull(string, "serviceType");
      String string1 = string;
      boolean bl = false;
      if (string1 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string4 = string1.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
      string1 = string4;
      switch (string1) {
         case "api":
            {
               {}

               jsonElement1 = jsonObject.get("api");
               Intrinsics.checkExpressionValueIsNotNull(jsonElement1, "jsonObject.get(\"api\")");
               jsonElement1 = jsonElement1.getAsJsonObject().get("url");
               Intrinsics.checkExpressionValueIsNotNull(jsonElement1, "jsonObject.get(\"api\").asJsonObject.get(\"url\")");
               String string3 = jsonElement1.getAsString();
               Intrinsics.checkExpressionValueIsNotNull(string3, "url");
               capeService = new ServiceAPI(string3);
               ClientUtils.getLogger().info("Registered " + string3 + " as '" + string + "' service type.");
               {}
            }
            break;
         case "list":
            {
               {}

               HashMap hashMap = new HashMap();
               jsonElement1 = jsonObject.get("users");
               Intrinsics.checkExpressionValueIsNotNull(jsonElement1, "jsonObject.get(\"users\")");

               for (Entry entry : jsonElement1.getAsJsonObject().entrySet()) {
                  Entry entry1 = entry;
                  boolean bl1 = false;
                  String string2 = (String)entry1.getKey();
                  entry1 = entry;
                  bl1 = false;
                  JsonElement jsonElement = (JsonElement)entry1.getValue();
                  Map map = hashMap;
                  Intrinsics.checkExpressionValueIsNotNull(string2, "key");
                  Intrinsics.checkExpressionValueIsNotNull(jsonElement, "value");
                  String string5 = jsonElement.getAsString();
                  Intrinsics.checkExpressionValueIsNotNull(string5, "value.asString");
                  map.put(string2, string5);
                  ClientUtils.getLogger().info("Loaded user cape for '" + string2 + "'.");
                  {}
               }

               capeService = new ServiceList(hashMap);
               ClientUtils.getLogger().info("Registered '" + string + "' service type.");
               {}
            }
      }

      ClientUtils.getLogger().info("Loaded.");
   }

   @Nullable
   public final CapeInfo loadCape(@NotNull UUID var1) {
      Intrinsics.checkParameterIsNotNull(var1, "uuid");
      CapeService capeServicex = capeService;
      if (capeService != null) {
         {}

         String string3 = capeServicex.getCape(var1);
         if (string3 != null) {
            {}

            String string = string3;
            IClassProvider iClassProvider1 = LiquidBounce.INSTANCE.getWrapper().getClassProvider();
            String string1 = "capes/%s.png";
            Object[] objects = new Object[]{var1.toString()};
            IClassProvider iClassProvider = iClassProvider1;
            boolean bl = false;
            String string4 = String.format(string1, Arrays.copyOf(objects, objects.length));
            Intrinsics.checkExpressionValueIsNotNull(string4, "java.lang.String.format(this, *args)");
            String string2 = string4;
            IResourceLocation iResourceLocation = iClassProvider.createResourceLocation(string2);
            final CapeInfo capeInfo = new CapeInfo(iResourceLocation, false, 2, null);
            IThreadDownloadImageData iThreadDownloadImageData = LiquidBounce.INSTANCE
               .getWrapper()
               .getClassProvider()
               .createThreadDownloadImageData(null, string, null, new WIImageBuffer() {
                  @Nullable
                  @Override
                  public BufferedImage parseUserSkin(@Nullable BufferedImage var1) {
                     return var1;
                  }

                  @Override
                  public void skinAvailable() {
                     capeInfo.setCapeAvailable(true);
                  }
               });
            MinecraftInstance.mc.getTextureManager().loadTexture(iResourceLocation, iThreadDownloadImageData);
            return capeInfo;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public final boolean hasCapeService() {
      boolean bl;
      if (capeService != null) {
         bl = true;
         {}
      } else {
         bl = false;
      }

      return bl;
   }

   static {
      CapeAPI capeAPI = new CapeAPI();
      INSTANCE = capeAPI;
   }
}
