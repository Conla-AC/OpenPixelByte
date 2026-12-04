package net.ccbluex.liquidbounce.features.command.special;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.XRay;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.block.Block;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0002\u0010\fJ!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/command/special/XrayCommand;",
         "Lnet/ccbluex/liquidbounce/features/command/Command;",
         "()V",
         "xRay",
         "Lnet/ccbluex/liquidbounce/features/module/modules/render/XRay;",
         "getXRay",
         "()Lnet/ccbluex/liquidbounce/features/module/modules/render/XRay;",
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
public final class XrayCommand extends Command {
   @NotNull
   public final XRay xRay;

   @NotNull
   public final XRay getXRay() {
      return this.xRay;
   }

   @Override
   public void execute(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      if (var1.length > 1) {
         if (StringsKt.equals(var1[1], "add", true)) {
            if (var1.length > 2) {
               try {
                  IBlock iBlock4;
                  label72: {
                     try {
                        String string1 = var1[2];
                        IExtractedFunctions iExtractedFunctions1 = MinecraftInstance.functions;
                        boolean bl1 = false;
                        int l = Integer.parseInt(string1);
                        iBlock4 = iExtractedFunctions1.getBlockById(l);
                     } catch (NumberFormatException numberFormatException) {
                        IBlock iBlock6 = MinecraftInstance.functions.getBlockFromName(var1[2]);
                        if (iBlock6 != null && MinecraftInstance.functions.getIdFromBlock(iBlock6) > 0) {
                           iBlock4 = iBlock6;
                           break label72;
                        }

                        this.chat("§7Block §8" + var1[2] + "§7 does not exist!");
                        return;
                     }

                     {}
                  }

                  IBlock iBlock2 = iBlock4;
                  if (iBlock2 == null || this.xRay.getXrayBlocks().contains(iBlock2)) {
                     this.chat("This block is already on the list.");
                     return;
                  }

                  this.xRay.getXrayBlocks().add(iBlock2);
                  LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().xrayConfig);
                  this.chat("§7Added block §8" + iBlock2.getLocalizedName() + "§7.");
                  this.playEdit();
               } catch (NumberFormatException numberFormatException1) {
                  this.chatSyntaxError();
                  return;
               }

               {}

               return;
            }

            this.chatSyntax("xray add <block_id>");
            return;
         }

         if (StringsKt.equals(var1[1], "remove", true)) {
            if (var1.length > 2) {
               try {
                  IBlock iBlock3;
                  label94: {
                     try {
                        String string = var1[2];
                        IExtractedFunctions iExtractedFunctions = MinecraftInstance.functions;
                        boolean bl = false;
                        int k = Integer.parseInt(string);
                        iBlock3 = iExtractedFunctions.getBlockById(k);
                     } catch (NumberFormatException numberFormatException2) {
                        IBlock iBlock5 = MinecraftInstance.functions.getBlockFromName(var1[2]);
                        if (iBlock5 != null && MinecraftInstance.functions.getIdFromBlock(iBlock5) > 0) {
                           iBlock3 = iBlock5;
                           break label94;
                        }

                        this.chat("§7Block §8" + var1[2] + "§7 does not exist!");
                        return;
                     }

                     {}
                  }

                  IBlock iBlock1 = iBlock3;
                  if (iBlock1 == null || !this.xRay.getXrayBlocks().contains(iBlock1)) {
                     this.chat("This block is not on the list.");
                     return;
                  }

                  this.xRay.getXrayBlocks().remove(iBlock1);
                  LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().xrayConfig);
                  this.chat("§7Removed block §8" + iBlock1.getLocalizedName() + "§7.");
                  this.playEdit();
               } catch (NumberFormatException numberFormatException3) {
                  this.chatSyntaxError();
                  return;
               }

               {}

               return;
            }

            this.chatSyntax("xray remove <block_id>");
            return;
         }

         if (StringsKt.equals(var1[1], "list", true)) {
            this.chat("§8Xray blocks:");
            Iterable iterable = this.xRay.getXrayBlocks();
            int i = 0;

            for (Object object : iterable) {
               IBlock iBlock = (IBlock)object;
               int j = 0;
               this.chat("§8" + iBlock.getLocalizedName() + " §7-§c " + MinecraftInstance.functions.getIdFromBlock(iBlock));
               {}
            }

            return;
         }
      }

      this.chatSyntax("xray <add, remove, list>");
   }

   @NotNull
   @Override
   public List tabComplete(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "args");
      Object[] objects = var1;
      int i = 0;
      boolean bl5;
      if (objects.length == 0) {
         bl5 = true;
         {}
      } else {
         bl5 = false;
      }

      if (bl5) {
         return CollectionsKt.emptyList();
      }

      List list;
      switch (var1.length) {
         case 1:
            objects = new String[]{"add", "remove", "list"};
            i = 0;
            Object[] objects1 = objects;
            ArrayList collection2 = new ArrayList(objects.length);
            int n = 0;
            Object[] objects2 = objects1;
            int p = objects2.length;
            int q = 0;

            while (q < p) {
               Object object8 = objects2[q];
               Object object9 = object8;
               Collection collection5 = collection2;
               int y = 0;
               Object object10 = object9;
               boolean bl4 = false;
               if (object10 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string21 = ((String)object10).toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string21, "(this as java.lang.String).toLowerCase()");
               String string15 = string21;
               collection5.add(string15);
               q++;
               {}
            }

            List iterable2 = (Iterable & List)collection2;
            i = 0;
            Iterable iterable10 = iterable2;
            collection2 = new ArrayList();
            n = 0;

            for (Object object1 : iterable10) {
               String string5 = (String)object1;
               int r = 0;
               if (StringsKt.startsWith(string5, var1[0], true)) {
                  collection2.add(object1);
                  {}
               }
            }

            list = (List)collection2;
            {}
            break;
         case 2:
            String string3 = var1[0];
            i = 0;
            if (string3 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string16 = string3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string16, "(this as java.lang.String).toLowerCase()");
            String string4 = string16;
            switch (string4) {
               case "remove":
                  {
                     {}

                     Iterable iterable7 = MinecraftInstance.functions.getBlockRegistryKeys();
                     int m = 0;
                     Iterable iterable11 = iterable7;
                     ArrayList collection3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable7, 10));
                     int o = 0;

                     for (Object object5 : iterable11) {
                        IResourceLocation iResourceLocation1 = (IResourceLocation)object5;
                        Collection collection4 = collection3;
                        int v = 0;
                        String string13 = iResourceLocation1.getResourcePath();
                        boolean bl3 = false;
                        if (string13 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String string20 = string13.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string20, "(this as java.lang.String).toLowerCase()");
                        String string14 = string20;
                        collection4.add(string14);
                        {}
                     }

                     List iterable8 = (Iterable & List)collection3;
                     m = 0;
                     iterable11 = iterable8;
                     collection3 = new ArrayList();
                     o = 0;

                     for (Object object6 : iterable11) {
                        String string9 = (String)object6;
                        int w = 0;
                        if (CollectionsKt.contains(this.xRay.getXrayBlocks(), MinecraftInstance.functions.getBlockFromName(string9))) {
                           collection3.add(object6);
                           {}
                        }
                     }

                     List iterable9 = (Iterable & List)collection3;
                     m = 0;
                     iterable11 = iterable9;
                     collection3 = new ArrayList();
                     o = 0;

                     for (Object object7 : iterable11) {
                        String string10 = (String)object7;
                        int x = 0;
                        if (StringsKt.startsWith(string10, var1[1], true)) {
                           collection3.add(object7);
                           {}
                        }
                     }

                     return (List)collection3;
                  }
                  
               case "add":
                  {
                     {}

                     Iterable iterable3 = MinecraftInstance.functions.getBlockRegistryKeys();
                     int j = 0;
                     Iterable iterable = iterable3;
                     ArrayList collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
                     int k = 0;

                     for (Object object : iterable) {
                        IResourceLocation iResourceLocation = (IResourceLocation)object;
                        Collection collection1 = collection;
                        int l = 0;
                        String string = iResourceLocation.getResourcePath();
                        boolean bl = false;
                        if (string == null) {
                           throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String string17 = string.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string17, "(this as java.lang.String).toLowerCase()");
                        String string2 = string17;
                        collection1.add(string2);
                        {}
                     }

                     List iterable4 = (Iterable & List)collection;
                     j = 0;
                     iterable = iterable4;
                     collection = new ArrayList();
                     k = 0;

                     for (Object object2 : iterable) {
                        String string6 = (String)object2;
                        int s = 0;
                        String string11 = string6;
                        boolean bl2 = false;
                        if (string11 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String string18 = string11.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string18, "(this as java.lang.String).toLowerCase()");
                        if (Block.func_149684_b(string18) != null) {
                           bl5 = true;
                           {}
                        } else {
                           bl5 = false;
                        }

                        if (bl5) {
                           collection.add(object2);
                           {}
                        }
                     }

                     List iterable5 = (Iterable & List)collection;
                     j = 0;
                     iterable = iterable5;
                     collection = new ArrayList();
                     k = 0;

                     for (Object object3 : iterable) {
                        String string7 = (String)object3;
                        int t = 0;
                        Iterable iterable12 = this.xRay.getXrayBlocks();
                        String string12 = string7;
                        IExtractedFunctions iExtractedFunctions = MinecraftInstance.functions;
                        Iterable iterable1 = iterable12;
                        boolean bl1 = false;
                        if (string12 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String string19 = string12.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string19, "(this as java.lang.String).toLowerCase()");
                        String string1 = string19;
                        if (!CollectionsKt.contains(iterable1, iExtractedFunctions.getBlockFromName(string1))) {
                           bl5 = true;
                           {}
                        } else {
                           bl5 = false;
                        }

                        if (bl5) {
                           collection.add(object3);
                           {}
                        }
                     }

                     List iterable6 = (Iterable & List)collection;
                     j = 0;
                     iterable = iterable6;
                     collection = new ArrayList();
                     k = 0;

                     for (Object object4 : iterable) {
                        String string8 = (String)object4;
                        int u = 0;
                        if (StringsKt.startsWith(string8, var1[1], true)) {
                           collection.add(object4);
                           {}
                        }
                     }

                     return (List)collection;
                  }
            }

            list = CollectionsKt.emptyList();
            {}
            break;
         default:
            list = CollectionsKt.emptyList();
      }

      return list;
   }

   public XrayCommand() {
      super("xray");
      Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(XRay.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.XRay");
      }

      this.xRay = (XRay)module;
   }
}
