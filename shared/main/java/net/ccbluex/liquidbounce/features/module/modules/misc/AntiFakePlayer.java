package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "AntiFakePlayer", description = "Made and Fixed by RyF with ❤", category = ModuleCategory.MISC)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000209H\u0017J\u0010\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020=H\u0007J\u0010\u0010>\u001a\u0002092\u0006\u0010<\u001a\u00020?H\u0007J\u0018\u0010@\u001a\u0002092\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020CH\u0002J\u0010\u0010D\u001a\u0002092\u0006\u0010<\u001a\u00020=H\u0002J\u0018\u0010$\u001a\u0002092\u0006\u0010A\u001a\u00020\n2\u0006\u0010E\u001a\u00020\nH\u0002J\b\u0010F\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010$\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00105\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006G",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/misc/AntiFakePlayer;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "autoBotGetter",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "autoSwitchDelay",
         "Lnet/ccbluex/liquidbounce/value/Value;",
         "",
         "autoSwitchLogger",
         "autoSwitchMode",
         "",
         "botGetterModeValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "bots",
         "hideKillChatValue",
         "hideKitCoinGetChat",
         "",
         "hideKitDeathStreakChat",
         "hideKitSkillChat",
         "hideKitSpecialDeathChat",
         "hideKitUpgradeChat",
         "hideMultiKillChat",
         "hideValue",
         "isFriendDebuggerChat",
         "kitCustomDelay",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "kitSpecialDeathChats",
         "",
         "[Ljava/lang/String;",
         "kitSpecialSkillChats",
         "logNumber",
         "logStyleValue",
         "logStyles",
         "ms",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "multiKillMessageList",
         "printLogger",
         "protectDeadPlayerName",
         "protectedname",
         "sTHideAll",
         "sTHideAllAutoSwitcher",
         "sTHideAutoSwitcherDelay",
         "sTHideAutoSwitcherMode",
         "sTHideAutoSwitcherState",
         "sTHideAutoSwitcherStateSetting",
         "sTHideBotsCounter",
         "sTHideBotsCounterSetting",
         "sTHideLogStyle",
         "sTHideMode",
         "sTShowOptions",
         "showHideChat",
         "showMyKillDeathChatValue",
         "showMyMultiKillChat",
         "tag",
         "getTag",
         "()Ljava/lang/String;",
         "clearAll",
         "",
         "onDisable",
         "onPacket",
         "event",
         "Lnet/ccbluex/liquidbounce/event/PacketEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "playerDeathAction",
         "name",
         "cd",
         "",
         "playerDeathMsgAction",
         "mode",
         "tagReturner",
         "LiquidBounce"
   }
)
public final class AntiFakePlayer extends Module {
   public final String[] logStyles = new String[]{
      "RyFNew", "FDPAntibot", "FDPChat", "Leave", "Special", "Special2", "Shitty", "WaWa1", "WaWa2", "NullClient", "Normal", "WindX", "Old", "Old1", "Arene"
   };
   public final String[] multiKillMessageList = new String[]{"正在大杀特杀！", "主宰服务器！", "杀人如麻！", "无人能挡！", "杀得变态了！", "正在像妖怪般杀戮！", "如同神一般！", "已经超越神了！拜托谁去杀了他吧！"};
   public final String[] kitSpecialDeathChats = new String[]{"走着走着突然暴毙了!", "Boom！！!", "", ""};
   public final String[] kitSpecialSkillChats = new String[]{"对你眨眼了!", "诅咒了!", "并没有使用作弊!", "", ""};
   public final ListValue botGetterModeValue = new ListValue("Mode", new String[]{"4v4/2v2/1v1", "BWXP32", "BWXP16", "KitBattle"}, "4V4/2v2/1V1");
   public final BoolValue autoBotGetter = new BoolValue("AutoSwitchMode(Test", false);
   public final BoolValue isFriendDebuggerChat = new BoolValue("isFriendDebuggerChat", false);
   public final BoolValue printLogger = new BoolValue("ShowChatMessage", false);
   public final Value logStyleValue = new ListValue("LogStyle", this.logStyles, "Normal").displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)AntiFakePlayer.this.printLogger.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final BoolValue hideKillChatValue = new BoolValue("HideKillChat", false);
   public final Value showMyKillDeathChatValue = new BoolValue("ShowMyKillDeathChat", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)AntiFakePlayer.this.hideKillChatValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final IntegerValue kitCustomDelay = new IntegerValue("KitCustomDelay", 4700, 4000, 8000);
   public final Value hideKitCoinGetChat = new BoolValue("HideKitBattleCoinChat", true).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         String string = (String)AntiFakePlayer.this.botGetterModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         return Intrinsics.areEqual(string1, "kitbattle");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value hideKitDeathStreakChat = new BoolValue("HideKitDeathStreakChat", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         String string = (String)AntiFakePlayer.this.botGetterModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         return Intrinsics.areEqual(string1, "kitbattle");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value hideKitSpecialDeathChat = new BoolValue("HideKitSpecialDeathChat", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         String string = (String)AntiFakePlayer.this.botGetterModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         return Intrinsics.areEqual(string1, "kitbattle");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value hideKitSkillChat = new BoolValue("HideKitSkillChat", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         String string = (String)AntiFakePlayer.this.botGetterModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         return Intrinsics.areEqual(string1, "kitbattle");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value hideKitUpgradeChat = new BoolValue("HideKitUpgradeChat", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         String string = (String)AntiFakePlayer.this.botGetterModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         return Intrinsics.areEqual(string1, "kitbattle");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final BoolValue hideMultiKillChat = new BoolValue("HideMultiKillChat", true);
   public final BoolValue showMyMultiKillChat = new BoolValue("ShowMyMultiKillChat", true);
   public final BoolValue protectDeadPlayerName = new BoolValue("ShittyNameProtect(OnlyEnglish", false);
   public final BoolValue hideValue = new BoolValue("IgnoreAntiGetname", false);
   public final BoolValue showHideChat = new BoolValue("IgnoredChat", false);
   public final BoolValue autoSwitchLogger = new BoolValue("AutoSwitchLogger", false);
   public final Value autoSwitchMode = new ListValue("AutoSwitchMode", new String[]{"Random", "List"}, "Random").displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)AntiFakePlayer.this.autoSwitchLogger.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value autoSwitchDelay = new IntegerValue("AutoSwitchDelay", 3000, 1500, 7000).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)AntiFakePlayer.this.autoSwitchLogger.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final BoolValue sTShowOptions = new BoolValue("ShowShortTagOptions", false);
   public final Value sTHideAll = new BoolValue("HideAllTag", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)AntiFakePlayer.this.sTShowOptions.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value sTHideMode = new BoolValue("HideMode", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         boolean bl;
         if ((Boolean)AntiFakePlayer.this.sTShowOptions.get() && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
            bl = true;
            {}
         } else {
            bl = false;
         }

         return bl;
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value sTHideLogStyle = new BoolValue("HideLogStyle", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         boolean bl;
         if ((Boolean)AntiFakePlayer.this.sTShowOptions.get() && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
            bl = true;
            {}
         } else {
            bl = false;
         }

         return bl;
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value sTHideBotsCounter = new BoolValue("HideBotsCounter", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         boolean bl;
         if ((Boolean)AntiFakePlayer.this.sTShowOptions.get() && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
            bl = true;
            {}
         } else {
            bl = false;
         }

         return bl;
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value sTHideBotsCounterSetting = new ListValue("HideBotsCounterMode", new String[]{"FullHide", "OnlyNumber"}, "OnlyNumber")
      .displayable(
         new Function0() {
            public final boolean recoveryBooleanInvokePrimitive() {
               boolean bl;
               if ((Boolean)AntiFakePlayer.this.sTShowOptions.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAll.get()
                  && (Boolean)AntiFakePlayer.this.sTHideBotsCounter.get()) {
                  bl = true;
                  {}
               } else {
                  bl = false;
               }

               return bl;
            }
         
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
}
      );
   public final Value sTHideAllAutoSwitcher = new BoolValue("HideAllAutoSwitcher", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         boolean bl;
         if ((Boolean)AntiFakePlayer.this.sTShowOptions.get() && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
            bl = true;
            {}
         } else {
            bl = false;
         }

         return bl;
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value sTHideAutoSwitcherState = new BoolValue("HideAutoSwitcherState", false)
      .displayable(
         new Function0() {
            public final boolean recoveryBooleanInvokePrimitive() {
               boolean bl;
               if ((Boolean)AntiFakePlayer.this.sTShowOptions.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAllAutoSwitcher.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
                  bl = true;
                  {}
               } else {
                  bl = false;
               }

               return bl;
            }
         
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
}
      );
   public final Value sTHideAutoSwitcherStateSetting = new ListValue("HideAutoSwitcherMode", new String[]{"FullHide", "OnlyShowState"}, "FullHide")
      .displayable(
         new Function0() {
            public final boolean recoveryBooleanInvokePrimitive() {
               boolean bl;
               if ((Boolean)AntiFakePlayer.this.sTShowOptions.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAllAutoSwitcher.get()
                  && (Boolean)AntiFakePlayer.this.sTHideAutoSwitcherState.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
                  bl = true;
                  {}
               } else {
                  bl = false;
               }

               return bl;
            }
         
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
}
      );
   public final Value sTHideAutoSwitcherMode = new BoolValue("HideAutoSwitcherMode", false)
      .displayable(
         new Function0() {
            public final boolean recoveryBooleanInvokePrimitive() {
               boolean bl;
               if ((Boolean)AntiFakePlayer.this.sTShowOptions.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAllAutoSwitcher.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
                  bl = true;
                  {}
               } else {
                  bl = false;
               }

               return bl;
            }
         
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
}
      );
   public final Value sTHideAutoSwitcherDelay = new BoolValue("HideAutoSwitcherDelay", false)
      .displayable(
         new Function0() {
            public final boolean recoveryBooleanInvokePrimitive() {
               boolean bl;
               if ((Boolean)AntiFakePlayer.this.sTShowOptions.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAllAutoSwitcher.get()
                  && !(Boolean)AntiFakePlayer.this.sTHideAll.get()) {
                  bl = true;
                  {}
               } else {
                  bl = false;
               }

               return bl;
            }
         
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
}
      );
   public int bots;
   public int logNumber;
   public final MSTimer ms = new MSTimer();
   public String protectedname = "";

   @EventTarget
   @Override
   public void onDisable() {
      this.bots = 0;
      this.clearAll();
      super.onDisable();
   }

   @EventTarget
   public final void onPacket(@NotNull PacketEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IPacket iPacket = var1.getPacket();
      int i = 0;
      if (iPacket == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
      }

      Packet packet = ((PacketImpl)iPacket).getWrapped();
      if (packet instanceof SPacketChat) {
         ITextComponent iTextComponent4 = ((SPacketChat)packet).func_148915_c();
         Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "packet.chatComponent");
         String string26 = iTextComponent4.func_150260_c();
         Intrinsics.checkExpressionValueIsNotNull(string26, "packet.chatComponent.unformattedText");
         label310:
         if (!StringsKt.contains$default(string26, ":", false, 2, null)) {
            iTextComponent4 = ((SPacketChat)packet).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "packet.chatComponent");
            String string27 = iTextComponent4.func_150260_c();
            Intrinsics.checkExpressionValueIsNotNull(string27, "packet.chatComponent.unformattedText");
            if (!StringsKt.startsWith$default(string27, "起床战争", false, 2, null)) {
               iTextComponent4 = ((SPacketChat)packet).func_148915_c();
               Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "packet.chatComponent");
               String string28 = iTextComponent4.func_150260_c();
               Intrinsics.checkExpressionValueIsNotNull(string28, "packet.chatComponent.unformattedText");
               if (!StringsKt.startsWith$default(string28, "[起床战争", false, 2, null)) {
                  iTextComponent4 = ((SPacketChat)packet).func_148915_c();
                  Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "packet.chatComponent");
                  String string29 = iTextComponent4.func_150260_c();
                  Intrinsics.checkExpressionValueIsNotNull(string29, "packet.chatComponent.unformattedText");
                  if (!StringsKt.startsWith$default(string29, "花雨庭", false, 2, null)) {
                     break label310;
                  }
               }
            }

            iTextComponent4 = ((SPacketChat)packet).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "packet.chatComponent");
            String string2 = iTextComponent4.func_150260_c();
            String string6 = (String)this.botGetterModeValue.get();
            boolean bl = false;
            if (string6 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string30 = string6.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string30, "(this as java.lang.String).toLowerCase()");
            String string7 = string30;
            switch (string7) {
               case "bwxp16":
                  {
                     {}

                     Matcher matcher4 = Pattern.compile("击败了 (.*?)!").matcher(string2);
                     Matcher matcher7 = Pattern.compile("玩家 (.*?)死了！").matcher(string2);
                     if (matcher4.find()) {
                        String string37 = matcher4.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string37, "matcher.group(1)");
                        String string24 = string37;
                        boolean bl7 = false;
                        if (string24 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string17 = StringsKt.trim(string24).toString();
                        this.playerDeathAction(string17, 9700L);
                        this.playerDeathMsgAction(var1);
                     }

                     if (matcher7.find()) {
                        String string38 = matcher7.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string38, "matcher2.group(1)");
                        String string25 = string38;
                        boolean bl8 = false;
                        if (string25 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string18 = StringsKt.trim(string25).toString();
                        this.playerDeathAction(string18, 9700L);
                        this.playerDeathMsgAction(var1);
                        {}
                     }
                  }
                  break;
               case "bwxp32":
                  {
                     {}

                     Matcher matcher3 = Pattern.compile("杀死了 (.*?)\\(").matcher(string2);
                     Matcher matcher6 = Pattern.compile("起床战争 >> (.*?) (\\(((.*?)死了!))").matcher(string2);
                     if (matcher3.find()) {
                        String string35 = matcher3.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string35, "matcher.group(1)");
                        String string22 = string35;
                        boolean bl5 = false;
                        if (string22 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string15 = StringsKt.trim(string22).toString();
                        this.playerDeathAction(string15, 7400L);
                        this.playerDeathMsgAction(var1);
                     }

                     if (matcher6.find()) {
                        String string36 = matcher6.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string36, "matcher2.group(1)");
                        String string23 = string36;
                        boolean bl6 = false;
                        if (string23 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string16 = StringsKt.trim(string23).toString();
                        this.playerDeathAction(string16, 4988L);
                        this.playerDeathMsgAction(var1);
                        {}
                     }
                  }
                  break;
               case "4v4/2v2/1v1":
                  {
                     {}

                     Matcher matcher2 = Pattern.compile("杀死了 (.*?)\\(").matcher(string2);
                     Matcher matcher5 = Pattern.compile("起床战争>> (.*?) (\\(((.*?)死了!))").matcher(string2);
                     if (matcher2.find()) {
                        String string33 = matcher2.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string33, "matcher.group(1)");
                        String string20 = string33;
                        boolean bl3 = false;
                        if (string20 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string13 = StringsKt.trim(string20).toString();
                        this.playerDeathAction(string13, 4988L);
                        this.playerDeathMsgAction(var1);
                     }

                     if (matcher5.find()) {
                        String string34 = matcher5.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string34, "matcher2.group(1)");
                        String string21 = string34;
                        boolean bl4 = false;
                        if (string21 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string14 = StringsKt.trim(string21).toString();
                        this.playerDeathAction(string14, 4988L);
                        this.playerDeathMsgAction(var1);
                        {}
                     }
                  }
                  break;
               case "kitbattle":
                  {
                     {}

                     Matcher matcher1 = Pattern.compile("击杀了(.*?) !").matcher(string2);
                     Matcher matcher = Pattern.compile("花雨庭 >>(.*?) 被").matcher(string2);
                     if (matcher1.find()) {
                        String string31 = matcher1.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string31, "matcher.group(1)");
                        String string1 = string31;
                        boolean bl1 = false;
                        if (string1 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string = StringsKt.trim(string1).toString();
                        this.playerDeathAction(string, ((Number)this.kitCustomDelay.get()).intValue());
                        this.playerDeathMsgAction(var1);
                     }

                     if (matcher.find()) {
                        String string32 = matcher.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(string32, "matcher2.group(1)");
                        String string19 = string32;
                        boolean bl2 = false;
                        if (string19 == null) {
                           throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }

                        String string12 = StringsKt.trim(string19).toString();
                        this.playerDeathAction(string12, ((Number)this.kitCustomDelay.get()).intValue());
                        this.playerDeathMsgAction(var1);
                        {}
                     }
                  }
            }
         }
      }

      if (packet instanceof SPacketChat) {
         ITextComponent iTextComponent = ((SPacketChat)packet).func_148915_c();
         Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
         String string39 = iTextComponent.func_150260_c();
         Intrinsics.checkExpressionValueIsNotNull(string39, "packet.chatComponent.unformattedText");
         if (StringsKt.contains$default(string39, ":", false, 2, null)) {
            iTextComponent = ((SPacketChat)packet).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
            String string40 = iTextComponent.func_150260_c();
            Intrinsics.checkExpressionValueIsNotNull(string40, "packet.chatComponent.unformattedText");
            CharSequence charSequence = string40;
            StringBuilder stringBuilder = new StringBuilder();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
               Intrinsics.throwNpe();
            }

            if (!StringsKt.contains$default(charSequence, stringBuilder.append(iEntityPlayerSP2.getDisplayNameString()).append(":").toString(), false, 2, null)
               )
             {
               iTextComponent = ((SPacketChat)packet).func_148915_c();
               Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
               String string41 = iTextComponent.func_150260_c();
               Intrinsics.checkExpressionValueIsNotNull(string41, "packet.chatComponent.unformattedText");
               if (StringsKt.contains$default(string41, "起床战争", false, 2, null)) {
                  iTextComponent = ((SPacketChat)packet).func_148915_c();
                  Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
                  String string42 = iTextComponent.func_150260_c();
                  Intrinsics.checkExpressionValueIsNotNull(string42, "packet.chatComponent.unformattedText");
                  if (!StringsKt.contains$default(string42, "01:00:00 是这个地图的记录!", false, 2, null)) {
                     iTextComponent = ((SPacketChat)packet).func_148915_c();
                     Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
                     String string43 = iTextComponent.func_150260_c();
                     Intrinsics.checkExpressionValueIsNotNull(string43, "packet.chatComponent.unformattedText");
                     if (!StringsKt.contains$default(string43, "之队队设置一个新的记录:", false, 2, null) && (Boolean)this.hideValue.get()) {
                        var1.cancelEvent();
                        if ((Boolean)this.showHideChat.get()) {
                           ClientUtils.displayChatMessage("§bPixelByte §7» §c隐藏了AntiGetname消息。");
                        }
                     }
                  }
               }
            }
         }
      }

      if (packet instanceof SPacketChat) {
         ITextComponent iTextComponent1 = ((SPacketChat)packet).func_148915_c();
         Intrinsics.checkExpressionValueIsNotNull(iTextComponent1, "packet.chatComponent");
         String string3 = iTextComponent1.func_150260_c();
         String[] strings = this.multiKillMessageList;
         int l = strings.length;
         int j = 0;

         while (j < l) {
            String string8 = strings[j];
            Intrinsics.checkExpressionValueIsNotNull(string3, "chat");
            label294:
            if (StringsKt.contains$default(string3, string8, false, 2, null) || string3.equals(string8)) {
               if ((Boolean)this.showMyMultiKillChat.get()) {
                  CharSequence charSequence1 = string3;
                  IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP == null) {
                     Intrinsics.throwNpe();
                  }

                  if (StringsKt.contains$default(charSequence1, iEntityPlayerSP.getDisplayNameString(), false, 2, null)) {
                     break label294;
                  }
               }

               if ((Boolean)this.hideMultiKillChat.get()) {
                  var1.cancelEvent();
               }
            }

            j++;
            {}
         }
      }

      if (packet instanceof SPacketChat) {
         ITextComponent iTextComponent2 = ((SPacketChat)packet).func_148915_c();
         Intrinsics.checkExpressionValueIsNotNull(iTextComponent2, "packet.chatComponent");
         String string4 = iTextComponent2.func_150260_c();
         String string9 = (String)this.botGetterModeValue.get();
         int k = 0;
         if (string9 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string44 = string9.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string44, "(this as java.lang.String).toLowerCase()");
         if (Intrinsics.areEqual(string44, "kitbattle")) {
            Intrinsics.checkExpressionValueIsNotNull(string4, "chat");
            if (StringsKt.startsWith$default(string4, "花雨庭", false, 2, null)) {
               if ((Boolean)this.hideKitCoinGetChat.get()
                  && (
                     StringsKt.contains$default(string4, "花雨庭 >>你消灭", false, 2, null)
                           && StringsKt.contains$default(string4, "% 的伤害并且获得了", false, 2, null)
                           && StringsKt.contains$default(string4, "硬币!", false, 2, null)
                        || StringsKt.contains$default(string4, "你的 coins 被修正为", false, 2, null)
                  )) {
                  var1.cancelEvent();
               }

               label267:
               if (StringsKt.contains$default(string4, "花雨庭 >>", false, 2, null)
                  && StringsKt.contains$default(string4, "完成了", false, 2, null)
                  && StringsKt.contains$default(string4, "连杀!", false, 2, null)) {
                  if ((Boolean)this.showMyMultiKillChat.get()) {
                     CharSequence charSequence2 = string4;
                     IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     if (StringsKt.contains$default(charSequence2, iEntityPlayerSP1.getDisplayNameString(), false, 2, null)) {
                        break label267;
                     }
                  }

                  if ((Boolean)this.hideMultiKillChat.get()) {
                     var1.cancelEvent();
                  }
               }

               if (StringsKt.contains$default(string4, "花雨庭 >>", false, 2, null)
                  && (
                     StringsKt.contains$default(string4, "has ended his deathstreak and lost his buff", false, 2, null)
                        || StringsKt.contains$default(string4, "is now receiving a buff for his deathstreak", false, 2, null)
                        || StringsKt.contains$default(string4, "终结了他的连续死亡", false, 2, null)
                        || StringsKt.contains$default(string4, "获得了一个buff因为他刚刚完成了", false, 2, null)
                  )
                  && (Boolean)this.hideKitDeathStreakChat.get()) {
                  var1.cancelEvent();
               }

               String[] strings1 = this.kitSpecialDeathChats;
               int m = strings1.length;
               k = 0;

               while (k < m) {
                  String string10 = strings1[k];
                  if ((StringsKt.contains$default(string4, string10, false, 2, null) || string4.equals(string10))
                     && (Boolean)this.hideKitSpecialDeathChat.get()) {
                     var1.cancelEvent();
                  }

                  k++;
                  {}
               }

               strings1 = this.kitSpecialSkillChats;
               m = strings1.length;
               k = 0;

               while (k < m) {
                  String string11 = strings1[k];
                  if ((StringsKt.contains$default(string4, string11, false, 2, null) || string4.equals(string11)) && (Boolean)this.hideKitSkillChat.get()) {
                     var1.cancelEvent();
                  }

                  k++;
                  {}
               }

               if ((Boolean)this.hideKitUpgradeChat.get() && StringsKt.contains$default(string4, "通过击杀获得胜点的方式晋级为", false, 2, null)) {
                  var1.cancelEvent();
               }
            }
         }
      }

      if (packet instanceof SPacketChat && (Boolean)this.autoBotGetter.get()) {
         ITextComponent iTextComponent3 = ((SPacketChat)packet).func_148915_c();
         Intrinsics.checkExpressionValueIsNotNull(iTextComponent3, "packet.chatComponent");
         String string5 = iTextComponent3.func_150254_d();
         Intrinsics.checkExpressionValueIsNotNull(string5, "ftchat");
         if (StringsKt.contains$default(string5, "§b花雨庭 §7>>", false, 2, null)) {
            this.botGetterModeValue.set("KitBattle");
         }

         if (StringsKt.contains$default(string5, "§b起床战争§7>>", false, 2, null)) {
            this.botGetterModeValue.set("4v4/2v2/1v1");
         }

         if (StringsKt.contains$default(string5, "§b起床战争 §f>>", false, 2, null)) {
            this.botGetterModeValue.set("BWXP32");
         }

         if (StringsKt.contains$default(string5, "§f[起床战争]", false, 2, null)) {
            this.botGetterModeValue.set("BWXP16");
         }
      }
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.autoSwitchLogger.get() && this.ms.hasTimePassed(((Number)this.autoSwitchDelay.get()).intValue())) {
         String string = (String)this.autoSwitchMode.get();
         int i = 0;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         string = string1;
         switch (string) {
            case "random":
               {
                  {}

                  this.logStyleValue.set(this.logStyles[RandomUtils.nextInt(0, this.logStyles.length - 1)]);
                  {}
               }
               break;
            case "list":
               {
                  {}

                  if (this.logNumber != this.logStyles.length - 1) {
                     i = this.logNumber++;
                     this.logStyleValue.set(this.logStyles[this.logNumber]);
                     {}
                  } else {
                     this.logNumber = 0;
                     this.logStyleValue.set(this.logStyles[this.logNumber]);
                     {}
                  }
               }
         }

         this.ms.reset();
      }
   }

   public final void playerDeathMsgAction(PacketEvent var1) {
      IPacket iPacket = var1.getPacket();
      int i = 0;
      if (iPacket == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
      }

      Packet packet = ((PacketImpl)iPacket).getWrapped();
      if (packet instanceof SPacketChat && (Boolean)this.hideKillChatValue.get()) {
         if ((Boolean)this.showMyKillDeathChatValue.get()) {
            ITextComponent iTextComponent = ((SPacketChat)packet).func_148915_c();
            Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "packet.chatComponent");
            String string = iTextComponent.func_150260_c();
            Intrinsics.checkExpressionValueIsNotNull(string, "packet.chatComponent.unformattedText");
            CharSequence charSequence = string;
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (StringsKt.contains$default(charSequence, iEntityPlayerSP.getDisplayNameString(), false, 2, null)) {
               return;
            }
         }

         var1.cancelEvent();
      }
   }

   public final void playerDeathAction(final String var1, final long var2) {
      int i = this.bots++;
      if (!LiquidBounce.INSTANCE.getFileManager().friendsConfig.isFriend(var1)) {
         if ((Boolean)this.isFriendDebuggerChat.get()) {
            ClientUtils.displayChatMessage("§f[§c!§f] §7[§bPixelByte§7] §f判定 §7" + var1 + " §f是否在好友列表。");
         }

         LiquidBounce.INSTANCE.getFileManager().friendsConfig.addFriend(var1);
      }

      String string;
      if ((Boolean)this.protectDeadPlayerName.get()) {
         string = "§7§k" + var1;
         {}
      } else {
         string = "§7" + var1;
      }

      this.protectedname = string;
      if ((Boolean)this.printLogger.get()) {
         this.printLogger(this.protectedname, "add");
      }

      new Thread(new Runnable() {
         @Override
         public final void run() {
            try {
               Thread.sleep(var2);
               AntiFakePlayer antiFakePlayer = AntiFakePlayer.this;
               String string1;
               if ((Boolean)AntiFakePlayer.this.protectDeadPlayerName.get()) {
                  string1 = "§7§k" + var1;
                  {}
               } else {
                  string1 = "§7" + var1;
               }

               antiFakePlayer.protectedname = string1;
               if (LiquidBounce.INSTANCE.getFileManager().friendsConfig.isFriend(var1)) {
                  if ((Boolean)AntiFakePlayer.this.isFriendDebuggerChat.get()) {
                     ClientUtils.displayChatMessage("§f[§c!§f] §7[§bPixelByte§7] §f判定 §7" + var1 + " §f是否在好友列表。");
                  }

                  LiquidBounce.INSTANCE.getFileManager().friendsConfig.removeFriend(var1);
               }

               AntiFakePlayer.this.bots = AntiFakePlayer.this.bots + -1;
               if (!(Boolean)AntiFakePlayer.this.printLogger.get()) {
                  return;
               }

               AntiFakePlayer.this.printLogger(AntiFakePlayer.this.protectedname, "remove");
            } catch (InterruptedException interruptedException) {
               interruptedException.printStackTrace();
               return;
            }

            if (-" ".length() <= (135 ^ 131)) {
               ;
            }
         }
      }).start();
   }

   public final void printLogger(String var1, String var2) {
      String string = var2;
      boolean bl = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string5 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toLowerCase()");
      string = string5;
      switch (string) {
         case "remove":
            {
               {}

               String string3 = (String)this.logStyleValue.get();
               boolean bl2 = false;
               if (string3 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               string5 = string3.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toLowerCase()");
               String string4 = string5;
               switch (string4) {
                  case "fdpantibot":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§cAntiBot§7] §fRemoved §7" + var1 + "§f due to respawn.");
                        {}
                     }
                     break;
                  case "special2":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§bPixelByte§8] §a" + var1 + "§b被RyF吐出来咯~ Ciallo(∠・ω< )⌒☆");
                        {}
                     }
                     break;
                  case "special":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§dPixelByte§8] §a" + var1 + "§d被§bRyF§d吐出来咯~ §bCiallo(∠・ω< )⌒☆");
                        {}
                     }
                     break;
                  case "nullclient":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§cAntiBots§7] §fRemoved a bot(§7" + var1 + "§f)");
                        {}
                     }
                     break;
                  case "normal":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§6PixelByte§7] §fRemoved HYT Bot: §7" + var1);
                        {}
                     }
                     break;
                  case "fdpchat":
                     {
                        {}

                        ClientUtils.displayChatMessage("§f[§c!§f] §7[§b§lPixelByte§7] §cRemoved §6HYT bot§f[" + var1 + "§f]§6.");
                        {}
                     }
                     break;
                  case "ryfnew":
                     {
                        {}

                        ClientUtils.displayChatMessage("§bPixelByte §7» §cRemoved§f HYT Bot §7-> §e" + var1);
                        {}
                     }
                     break;
                  case "shitty":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§bPixelByte§7] §7" + var1 + "§f被§bRyF§f吐出来咯~ §dqwq");
                        {}
                     }
                     break;
                  case "old":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§c§lPixelByte提醒您§8] §d删除无敌人：§7" + var1);
                        {}
                     }
                     break;
                  case "old1":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§c§lPixelByte§8] §d删除无敌人：§7" + var1);
                        {}
                     }
                     break;
                  case "arene":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§fPixelByte§7] §fDel a Bot(§7" + var1 + "§f)");
                        {}
                     }
                     break;
                  case "leave":
                     {
                        {}

                        ClientUtils.displayChatMessage("§bPixelByte §8[§eWARNING§8] §6删除无敌人: " + var1);
                        {}
                     }
                     break;
                  case "wawa1":
                     {
                        {}

                        ClientUtils.displayChatMessage("§6PixelByte §7=> §fRemoved Bot §7" + var1 + "§f.");
                        {}
                     }
                     break;
                  case "wawa2":
                     {
                        {}

                        ClientUtils.displayChatMessage("§6PixelByte §7» §f玩家重生: §7" + var1);
                        {}
                     }
                     break;
                  case "windx":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§c!§7] §bColorByte §aClient §7=> §cRemoved §fa bot(§7" + var1 + "§f)");
                        {}
                     }
                     break;
                  default:
                     {}
               }
            }
            break;
         case "add":
            {
               {}

               String string1 = (String)this.logStyleValue.get();
               boolean bl1 = false;
               if (string1 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               string5 = string1.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toLowerCase()");
               String string2 = string5;
               switch (string2) {
                  case "fdpantibot":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§cAntiBot§7] §fAdded §7" + var1 + "§f due to it being a bot.");
                        {}
                     }
                     break;
                  case "special2":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§bPixelByte§8] §a" + var1 + "§b被RyF吃掉啦! Ciallo(∠・ω< )⌒☆");
                        {}
                     }
                     break;
                  case "special":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§dPixelByte§8] §a" + var1 + "§d被§bRyF§d吃掉啦! §bCiallo(∠・ω< )⌒☆");
                        {}
                     }
                     break;
                  case "nullclient":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§cAntiBots§7] §fAdded a bot(§7" + var1 + "§f)");
                        {}
                     }
                     break;
                  case "normal":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§6PixelByte§7] §fAdded HYT Bot: §7" + var1);
                        {}
                     }
                     break;
                  case "fdpchat":
                     {
                        {}

                        ClientUtils.displayChatMessage("§f[§c!§f] §7[§b§lPixelByte§7] §aAdded §6HYT bot§f[" + var1 + "§f]§6.");
                        {}
                     }
                     break;
                  case "ryfnew":
                     {
                        {}

                        ClientUtils.displayChatMessage("§bPixelByte §7» §aAdded§f HYT Bot §7-> §e" + var1);
                        {}
                     }
                     break;
                  case "shitty":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§aPixelByte§7] §7" + var1 + "§f被§bRyF§f吃掉啦! §aawa~");
                        {}
                     }
                     break;
                  case "old":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§c§lPixelByte提醒您§8] §d添加无敌人：§7" + var1);
                        {}
                     }
                     break;
                  case "old1":
                     {
                        {}

                        ClientUtils.displayChatMessage("§8[§c§lPixelByte§8] §d添加无敌人：§7" + var1);
                        {}
                     }
                     break;
                  case "arene":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§fPixelByte§7] §fAdd a Bot(§7" + var1 + "§f)");
                        {}
                     }
                     break;
                  case "leave":
                     {
                        {}

                        ClientUtils.displayChatMessage("§bPixelByte §8[§eWARNING§8] §6添加无敌人: " + var1);
                        {}
                     }
                     break;
                  case "wawa1":
                     {
                        {}

                        ClientUtils.displayChatMessage("§6PixelByte §7=> §fAdded Bot §7" + var1 + "§f.");
                        {}
                     }
                     break;
                  case "wawa2":
                     {
                        {}

                        ClientUtils.displayChatMessage("§6PixelByte §7» §f玩家死亡: §7" + var1);
                        {}
                     }
                     break;
                  case "windx":
                     {
                        {}

                        ClientUtils.displayChatMessage("§7[§c!§7] §bColorByte §aClient §7=> §aAdded §fa bot(§7" + var1 + "§f)");
                        {}
                     }
                     break;
                  default:
                     {}
               }
            }
      }
   }

   public final void clearAll() {
      LiquidBounce.INSTANCE.getFileManager().friendsConfig.clearFriends();
   }

   public final String tagReturner() {
      String string = "";
      if ((Boolean)this.sTHideAll.get()) {
         string = "";
         {}
      } else {
         if (!(Boolean)this.sTHideMode.get()) {
            string = (String)this.botGetterModeValue.get();
         }

         if (!(Boolean)this.sTHideLogStyle.get() && (Boolean)this.printLogger.get()) {
            String string8;
            if (Intrinsics.areEqual(string, "") ^ true) {
               string8 = string + ", " + (String)this.logStyleValue.get();
               {}
            } else {
               string8 = (String)this.logStyleValue.get();
            }

            string = string8;
         }

         if (!(Boolean)this.sTHideBotsCounter.get()) {
            if (Intrinsics.areEqual(string, "") ^ true) {
               string = string + ", Bots: " + this.bots;
               {}
            } else {
               new StringBuilder().append("Bots: ").append(this.bots).toString();
               {}
            }
         } else {
            String string1 = (String)this.sTHideBotsCounterSetting.get();
            boolean bl = false;
            if (string1 == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string3 = string1.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
            if (Intrinsics.areEqual(string3, "onlynumber")) {
               if (Intrinsics.areEqual(string, "") ^ true) {
                  string = string + ", " + this.bots;
                  {}
               }
            }
         }

         if ((Boolean)this.autoSwitchLogger.get() && !(Boolean)this.sTHideAllAutoSwitcher.get()) {
            if (Intrinsics.areEqual(string, "") ^ true && !(Boolean)this.sTHideAutoSwitcherState.get()) {
               StringBuilder stringBuilder = new StringBuilder().append(string).append(", AutoSwitch:");
               String string9;
               if ((Boolean)this.autoSwitchLogger.get()) {
                  string9 = "On";
                  {}
               } else {
                  string9 = "Off";
               }

               string = stringBuilder.append(string9).toString();
            }

            if ((Boolean)this.sTHideAutoSwitcherState.get()) {
               String string2 = (String)this.sTHideAutoSwitcherStateSetting.get();
               boolean bl1 = false;
               if (string2 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string4 = string2.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
               if (Intrinsics.areEqual(string4, "onlyshowstate")) {
                  if (Intrinsics.areEqual(string, "") ^ true) {
                     StringBuilder stringBuilder1 = new StringBuilder().append(string).append(", ");
                     String string7;
                     if ((Boolean)this.autoSwitchLogger.get()) {
                        string7 = "On";
                        {}
                     } else {
                        string7 = "Off";
                     }

                     string4 = stringBuilder1.append(string7).toString();
                     {}
                  } else if ((Boolean)this.autoSwitchLogger.get()) {
                     string4 = "On";
                     {}
                  } else {
                     string4 = "Off";
                  }

                  string = string4;
               }
            }

            if (!(Boolean)this.sTHideAutoSwitcherMode.get()) {
               String string5;
               if (Intrinsics.areEqual(string, "") ^ true) {
                  string5 = string + ", " + (String)this.autoSwitchMode.get();
                  {}
               } else {
                  string5 = (String)this.autoSwitchMode.get();
               }

               string = string5;
            }

            if (!(Boolean)this.sTHideAutoSwitcherDelay.get()) {
               String string6;
               if (Intrinsics.areEqual(string, "") ^ true) {
                  string6 = string + ", " + ((Number)this.autoSwitchDelay.get()).intValue();
                  {}
               } else {
                  string6 = String.valueOf(((Number)this.autoSwitchDelay.get()).intValue());
               }

               string = string6;
            }
         }
      }

      return string;
   }

   @Nullable
   @Override
   public String getTag() {
      String string;
      if (!(Boolean)this.sTHideAll.get()) {
         string = this.tagReturner();
         {}
      } else {
         string = null;
      }

      return string;
   }
}
