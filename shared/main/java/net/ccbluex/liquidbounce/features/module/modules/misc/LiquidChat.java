package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.chat.Client;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientErrorPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientMessagePacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientNewJWTPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientPrivateMessagePacket;
import net.ccbluex.liquidbounce.chat.packet.packets.ClientSuccessPacket;
import net.ccbluex.liquidbounce.chat.packet.packets.Packet;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.SessionEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.login.UserUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "LiquidChat", description = "Allows you to chat with other LiquidBounce users.", category = ModuleCategory.MISC)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\"",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/misc/LiquidChat;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "client",
         "Lnet/ccbluex/liquidbounce/chat/Client;",
         "getClient",
         "()Lnet/ccbluex/liquidbounce/chat/Client;",
         "connectTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "jwtValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "getJwtValue",
         "()Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "loggedIn",
         "",
         "loginThread",
         "Ljava/lang/Thread;",
         "urlPattern",
         "Ljava/util/regex/Pattern;",
         "kotlin.jvm.PlatformType",
         "connect",
         "",
         "onDisable",
         "onSession",
         "sessionEvent",
         "Lnet/ccbluex/liquidbounce/event/SessionEvent;",
         "onUpdate",
         "updateEvent",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "toChatComponent",
         "Lnet/ccbluex/liquidbounce/api/minecraft/util/IIChatComponent;",
         "string",
         "",
         "Companion",
         "LiquidBounce"
   }
)
public final class LiquidChat extends Module {
   @NotNull
   public final BoolValue jwtValue;
   @NotNull
   public final Client client;
   public boolean loggedIn;
   public Thread loginThread;
   public final MSTimer connectTimer;
   public final Pattern urlPattern;
   @NotNull
   public static String jwtToken = "";
   public static final LiquidChat.Companion Companion = new LiquidChat.Companion(null);

   @NotNull
   public final BoolValue getJwtValue() {
      return this.jwtValue;
   }

   @NotNull
   public final Client getClient() {
      return this.client;
   }

   @Override
   public void onDisable() {
      this.loggedIn = false;
      this.client.disconnect();
   }

   @EventTarget
   public final void onSession(@NotNull SessionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "sessionEvent");
      this.client.disconnect();
      this.connect();
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "updateEvent");
      if (!this.client.isConnected()) {
         if (this.loginThread != null) {
            if (this.loginThread == null) {
               Intrinsics.throwNpe();
            }

            if (this.loginThread.isAlive()) {
               return;
            }
         }

         if (this.connectTimer.hasTimePassed(5000L)) {
            this.connect();
            this.connectTimer.reset();
         }
      }
   }

   public final void connect() {
      if (!this.client.isConnected()) {
         if (this.loginThread != null) {
            if (this.loginThread == null) {
               Intrinsics.throwNpe();
            }

            if (this.loginThread.isAlive()) {
               return;
            }
         }

         if ((Boolean)this.jwtValue.get()) {
            CharSequence charSequence = jwtToken;
            boolean bl = false;
            boolean bl1;
            if (charSequence.length() == 0) {
               bl1 = true;
               {}
            } else {
               bl1 = false;
            }

            if (bl1) {
               ClientUtils.displayChatMessage("§7[§a§lChat§7] §cError: §7No token provided!");
               this.setState(false);
               return;
            }
         }

         this.loggedIn = false;
         this.loginThread = ThreadsKt.thread$default(
            false,
            false,
            null,
            null,
            0,
            new Function0() {
               public final void recoveryUnitInvokePrimitive() {
                  label24: {
                     try {
                        LiquidChat.this.getClient().connect();
                        if ((Boolean)LiquidChat.this.getJwtValue().get()) {
                           LiquidChat.this.getClient().loginJWT(LiquidChat.Companion.getJwtToken());
                           {}
                           break label24;
                        }

                        if (!UserUtils.INSTANCE.isValidToken(MinecraftInstance.mc.getSession().getToken())) {
                           break label24;
                        }

                        LiquidChat.this.getClient().loginMojang();
                     } catch (Exception exception) {
                        ClientUtils.getLogger().error("LiquidChat error", exception);
                        ClientUtils.displayChatMessage("§7[§a§lChat§7] §cError: §7" + exception.getClass().getName() + ": " + exception.getMessage());
                        break label24;
                     }

                     {}
                  }

                  LiquidChat.this.loginThread = (Thread)null;
               }
            
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
},
            31,
            null
         );
      }
   }

   public final IIChatComponent toChatComponent(String var1) {
      IIChatComponent iIChatComponent = (IIChatComponent)null;
      Matcher matcher = this.urlPattern.matcher(var1);
      int i = 0;

      while (matcher.find()) {
         int j = matcher.start();
         int k = matcher.end();
         String string1 = var1;
         boolean bl = false;
         if (string1 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string9 = string1.substring(i, j);
         Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.Strin…ing(startIndex, endIndex)");
         String string = string9;
         String string6 = string;
         bl = false;
         boolean bl3;
         if (string6.length() > 0) {
            bl3 = true;
            {}
         } else {
            bl3 = false;
         }

         if (bl3) {
            if (iIChatComponent == null) {
               iIChatComponent = MinecraftInstance.classProvider.createChatComponentText(string);
               iIChatComponent.getChatStyle().setColor(WEnumChatFormatting.GRAY);
               {}
            } else {
               iIChatComponent.appendText(string);
            }
         }

         i = k;
         String string7 = var1;
         boolean bl1 = false;
         if (string7 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         string9 = string7.substring(j, k);
         Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.Strin…ing(startIndex, endIndex)");
         string6 = string9;

         try {
            if (new URI(string6).getScheme() != null) {
               IIChatComponent iIChatComponent2 = MinecraftInstance.classProvider.createChatComponentText(string6);
               iIChatComponent2.getChatStyle().setChatClickEvent(MinecraftInstance.classProvider.createClickEvent(IClickEvent.WAction.OPEN_URL, string6));
               iIChatComponent2.getChatStyle().setUnderlined(true);
               iIChatComponent2.getChatStyle().setColor(WEnumChatFormatting.GRAY);
               if (iIChatComponent == null) {
                  iIChatComponent = iIChatComponent2;
                  {}
               } else {
                  iIChatComponent.appendSibling(iIChatComponent2);
               }

               {}
               continue;
            }
         } catch (URISyntaxException uRISyntaxException) {
         }

         if (iIChatComponent == null) {
            iIChatComponent = MinecraftInstance.classProvider.createChatComponentText(string6);
            iIChatComponent.getChatStyle().setColor(WEnumChatFormatting.GRAY);
            {}
         } else {
            iIChatComponent.appendText(string6);
         }

         {}
      }

      String string4 = var1;
      boolean bl2 = false;
      if (string4 == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string8 = string4.substring(i);
      Intrinsics.checkExpressionValueIsNotNull(string8, "(this as java.lang.String).substring(startIndex)");
      String string3 = string8;
      if (iIChatComponent == null) {
         iIChatComponent = MinecraftInstance.classProvider.createChatComponentText(string3);
         iIChatComponent.getChatStyle().setColor(WEnumChatFormatting.GRAY);
         {}
      } else {
         String string5 = string3;
         bl2 = false;
         boolean bl4;
         if (string5.length() > 0) {
            bl4 = true;
            {}
         } else {
            bl4 = false;
         }

         if (bl4) {
            string5 = var1;
            IIChatComponent iIChatComponent1 = iIChatComponent;
            bl2 = false;
            if (string5 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            string8 = string5.substring(i);
            Intrinsics.checkExpressionValueIsNotNull(string8, "(this as java.lang.String).substring(startIndex)");
            String string2 = string8;
            iIChatComponent1.appendText(string2);
         }
      }

      return iIChatComponent;
   }

   public LiquidChat() {
      this.setState(true);
      this.setArray(false);
      this.jwtValue = new BoolValue("JWT", false) {
         public void onChanged(boolean var1, boolean var2) {
            if (LiquidChat.this.getState()) {
               LiquidChat.this.setState(false);
               LiquidChat.this.setState(true);
            }
         }
      };
      this.client = new Client() {
         @Override
         public void onConnect() {
            ClientUtils.displayChatMessage("§7[§a§lChat§7] §9Connecting to chat server...");
         }

         @Override
         public void onConnected() {
            ClientUtils.displayChatMessage("§7[§a§lChat§7] §9Connected to chat server!");
         }

         @Override
         public void onHandshake(boolean var1) {
         }

         @Override
         public void onDisconnect() {
            ClientUtils.displayChatMessage("§7[§a§lChat§7] §cDisconnected from chat server!");
         }

         @Override
         public void onLogon() {
            ClientUtils.displayChatMessage("§7[§a§lChat§7] §9Logging in...");
         }

         @Override
         public void onPacket(@NotNull Packet var1) {
            Intrinsics.checkParameterIsNotNull(var1, "packet");
            Packet packet = var1;
            if (packet instanceof ClientMessagePacket) {
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  ClientUtils.getLogger()
                     .info("[LiquidChat] " + ((ClientMessagePacket)var1).getUser().getName() + ": " + ((ClientMessagePacket)var1).getContent());
                  return;
               }

               IIChatComponent iIChatComponent = MinecraftInstance.classProvider
                  .createChatComponentText("§7[§a§lChat§7] §9" + ((ClientMessagePacket)var1).getUser().getName() + ": ");
               IIChatComponent iIChatComponent1 = LiquidChat.this.toChatComponent(((ClientMessagePacket)var1).getContent());
               iIChatComponent.appendSibling(iIChatComponent1);
               iEntityPlayerSP.addChatMessage(iIChatComponent);
               {}
            } else if (packet instanceof ClientPrivateMessagePacket) {
               ClientUtils.displayChatMessage(
                  "§7[§a§lChat§7] §c(P)§9 " + ((ClientPrivateMessagePacket)var1).getUser().getName() + ": §7" + ((ClientPrivateMessagePacket)var1).getContent()
               );
               {}
            } else if (packet instanceof ClientErrorPacket) {
               String string3;
               label200: {
                  String string2 = ((ClientErrorPacket)var1).getMessage();
                  switch (string2) {
                     case "LoginFailed":
                        {
                           {}

                           string3 = "Login Failed!";
                           {}
                           break label200;
                        }
                        
                     case "NotBanned":
                        {
                           {}

                           string3 = "You are not banned!";
                           {}
                           break label200;
                        }
                        
                     case "MessageTooLong":
                        {
                           {}

                           string3 = "Message is too long!";
                           {}
                           break label200;
                        }
                        
                     case "AlreadyLoggedIn":
                        {
                           {}

                           string3 = "You are already logged in!";
                           {}
                           break label200;
                        }
                        
                     case "RateLimited":
                        {
                           {}

                           string3 = "You have been rate limited. Please try again later.";
                           {}
                           break label200;
                        }
                        
                     case "NotLoggedIn":
                        {
                           {}

                           string3 = "You must be logged in to use the chat! Enable LiquidChat.";
                           {}
                           break label200;
                        }
                        
                     case "InvalidId":
                        {
                           {}

                           string3 = "The given ID is invalid!";
                           {}
                           break label200;
                        }
                        
                     case "InvalidCharacter":
                        {
                           {}

                           string3 = "Message contains a non-ASCII character!";
                           {}
                           break label200;
                        }
                        
                     case "PrivateMessageNotAccepted":
                        {
                           {}

                           string3 = "Private message not accepted!";
                           {}
                           break label200;
                        }
                        
                     case "NotSupported":
                        {
                           {}

                           string3 = "This method is not supported!";
                           {}
                           break label200;
                        }
                        
                     case "Internal":
                        {
                           {}

                           string3 = "An internal server error occurred!";
                           {}
                           break label200;
                        }
                        
                     case "NotPermitted":
                        {
                           {}

                           string3 = "You are missing the required permissions!";
                           {}
                           break label200;
                        }
                        
                     case "EmptyMessage":
                        {
                           {}

                           string3 = "You are trying to send an empty message!";
                           {}
                           break label200;
                        }
                        
                     case "Banned":
                        {
                           {}

                           string3 = "You are banned!";
                           {}
                           break label200;
                        }
                        
                     case "MojangRequestMissing":
                        {
                           {}

                           string3 = "Mojang request missing!";
                           {}
                           break label200;
                        }
                  }

                  string3 = ((ClientErrorPacket)var1).getMessage();
               }

               String string = string3;
               ClientUtils.displayChatMessage("§7[§a§lChat§7] §cError: §7" + string);
               {}
            } else if (packet instanceof ClientSuccessPacket) {
               String string1 = ((ClientSuccessPacket)var1).getReason();
               switch (string1) {
                  case "Ban":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§a§lChat§7] §9Successfully banned user!");
                        {}
                     }
                     break;
                  case "Login":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§a§lChat§7] §9Logged in!");
                        ClientUtils.displayChatMessage("====================================");
                        ClientUtils.displayChatMessage("§c>> §lLiquidChat");
                        ClientUtils.displayChatMessage("§7Write message: §a.chat <message>");
                        ClientUtils.displayChatMessage("§7Write private message: §a.pchat <user> <message>");
                        ClientUtils.displayChatMessage("====================================");
                        this.setLoggedIn(true);
                        {}
                     }
                     break;
                  case "Unban":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§a§lChat§7] §9Successfully unbanned user!");
                        {}
                     }
                     break;
                  default:
                     {}
               }
            } else if (packet instanceof ClientNewJWTPacket) {
               LiquidChat.Companion.setJwtToken(((ClientNewJWTPacket)var1).getToken());
               LiquidChat.this.getJwtValue().set(true);
               LiquidChat.this.setState(false);
               LiquidChat.this.setState(true);
               {}
            }
         }

         @Override
         public void onError(@NotNull Throwable var1) {
            Intrinsics.checkParameterIsNotNull(var1, "cause");
            ClientUtils.displayChatMessage("§7[§a§lChat§7] §c§lError: §7" + var1.getClass().getName() + ": " + var1.getMessage());
         }
      };
      this.connectTimer = new MSTimer();
      this.urlPattern = Pattern.compile(
         "((?:[a-z0-9]{2,}:\\/\\/)?(?:(?:[0-9]{1,3}\\.){3}[0-9]{1,3}|(?:[-\\w_\\.]{1,}\\.[a-z]{2,}?))(?::[0-9]{1,5})?.*?(?=[!\"§ \n]|$))", 2
      );
   }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t",
      d2 = {
            "Lnet/ccbluex/liquidbounce/features/module/modules/misc/LiquidChat$Companion;",
            "",
            "()V",
            "jwtToken",
            "",
            "getJwtToken",
            "()Ljava/lang/String;",
            "setJwtToken",
            "(Ljava/lang/String;)V",
            "LiquidBounce"
      }
   )
   public static final class Companion {
      @NotNull
      public final String getJwtToken() {
         return LiquidChat.jwtToken;
      }

      public final void setJwtToken(@NotNull String var1) {
         Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
         LiquidChat.jwtToken = var1;
      }

      public Companion() {
      }
   
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { this(); }
}
}
