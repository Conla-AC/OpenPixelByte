package net.ccbluex.liquidbounce.script;

import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import javax.script.ScriptEngine;
import jdk.internal.dynalink.beans.StaticClass;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.NashornScriptEngineFactory;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.injection.backend.MinecraftImpl;
import net.ccbluex.liquidbounce.script.api.ScriptCommand;
import net.ccbluex.liquidbounce.script.api.ScriptModule;
import net.ccbluex.liquidbounce.script.api.ScriptTab;
import net.ccbluex.liquidbounce.script.api.global.Chat;
import net.ccbluex.liquidbounce.script.api.global.Item;
import net.ccbluex.liquidbounce.script.api.global.Setting;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u00018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002J\u000e\u0010*\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020\u0007J\u0006\u0010+\u001a\u00020&J\u0016\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\bJ\u0006\u0010.\u001a\u00020&J\u0006\u0010/\u001a\u00020&J\u0016\u00100\u001a\u00020&2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bJ\u0016\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\b2\u0006\u00102\u001a\u00020\bJ\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020\bJ\b\u00107\u001a\u00020&H\u0002R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010X\u0086.¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069",
   d2 = {
         "Lnet/ccbluex/liquidbounce/script/Script;",
         "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;",
         "scriptFile",
         "Ljava/io/File;",
         "(Ljava/io/File;)V",
         "events",
         "Ljava/util/HashMap;",
         "",
         "Ljdk/nashorn/api/scripting/JSObject;",
         "Lkotlin/collections/HashMap;",
         "registeredCommands",
         "",
         "Lnet/ccbluex/liquidbounce/features/command/Command;",
         "registeredModules",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "scriptAuthors",
         "",
         "getScriptAuthors",
         "()[Ljava/lang/String;",
         "setScriptAuthors",
         "([Ljava/lang/String;)V",
         "[Ljava/lang/String;",
         "scriptEngine",
         "Ljavax/script/ScriptEngine;",
         "getScriptFile",
         "()Ljava/io/File;",
         "scriptName",
         "getScriptName",
         "()Ljava/lang/String;",
         "setScriptName",
         "(Ljava/lang/String;)V",
         "scriptText",
         "scriptVersion",
         "getScriptVersion",
         "setScriptVersion",
         "state",
         "",
         "callEvent",
         "",
         "eventName",
         "getMagicComment",
         "name",
         "import",
         "initScript",
         "on",
         "handler",
         "onDisable",
         "onEnable",
         "registerCommand",
         "commandObject",
         "callback",
         "registerModule",
         "moduleObject",
         "registerTab",
         "tabObject",
         "supportLegacyScripts",
         "RegisterScript",
         "LiquidBounce"
   }
)
public final class Script extends MinecraftInstance {
   public final ScriptEngine scriptEngine;
   public final String scriptText;
   @NotNull
   public String scriptName;
   @NotNull
   public String scriptVersion;
   @NotNull
   public String[] scriptAuthors;
   public boolean state;
   public final HashMap events;
   public final List registeredModules;
   public final List registeredCommands;
   @NotNull
   public final File scriptFile;

   @NotNull
   public final String getScriptName() {
      if (this.scriptName == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scriptName");
      }

      return this.scriptName;
   }

   public final void setScriptName(@NotNull String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
      this.scriptName = var1;
   }

   @NotNull
   public final String getScriptVersion() {
      if (this.scriptVersion == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scriptVersion");
      }

      return this.scriptVersion;
   }

   public final void setScriptVersion(@NotNull String var1) {
      Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
      this.scriptVersion = var1;
   }

   @NotNull
   public final String[] getScriptAuthors() {
      if (this.scriptAuthors == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scriptAuthors");
      }

      return this.scriptAuthors;
   }

   public final void setScriptAuthors(@NotNull String[] var1) {
      Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
      this.scriptAuthors = var1;
   }

   public final void initScript() {
        try {
      this.scriptEngine.eval(this.scriptText);
      this.callEvent("load");
      ClientUtils.getLogger().info("[ScriptAPI] Successfully loaded script '" + this.scriptFile.getName() + "'.");
   
        } catch (Throwable recoveryFailure) {
            throw Script.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

   public final void registerModule(@NotNull JSObject var1, @NotNull JSObject var2) {
      Intrinsics.checkParameterIsNotNull(var1, "moduleObject");
      Intrinsics.checkParameterIsNotNull(var2, "callback");
      ScriptModule scriptModule = new ScriptModule(var1);
      LiquidBounce.INSTANCE.getModuleManager().registerModule(scriptModule);
      Collection collection = this.registeredModules;
      boolean bl = false;
      collection.add(scriptModule);
      var2.call(var1, scriptModule);
   }

   public final void registerCommand(@NotNull JSObject var1, @NotNull JSObject var2) {
      Intrinsics.checkParameterIsNotNull(var1, "commandObject");
      Intrinsics.checkParameterIsNotNull(var2, "callback");
      ScriptCommand scriptCommand = new ScriptCommand(var1);
      LiquidBounce.INSTANCE.getCommandManager().registerCommand(scriptCommand);
      Collection collection = this.registeredCommands;
      boolean bl = false;
      collection.add(scriptCommand);
      var2.call(var1, scriptCommand);
   }

   public final void registerTab(@NotNull JSObject var1) {
      Intrinsics.checkParameterIsNotNull(var1, "tabObject");
      new ScriptTab(var1);
   }

   public final String getMagicComment(String var1) {
      String string = "///";
      Iterable iterable = StringsKt.lines(this.scriptText);
      int i = 0;

      for (Object object : iterable) {
         String string1 = (String)object;
         int j = 0;
         if (!StringsKt.startsWith$default(string1, string, false, 2, null)) {
            return null;
         }

         String string2 = string1;
         int k = string.length();
         byte b = 0;
         if (string2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         CharSequence charSequence = string2.substring(k);
         Intrinsics.checkExpressionValueIsNotNull(charSequence, "(this as java.lang.String).substring(startIndex)");
         charSequence = charSequence;
         String[] strings = new String[]{"="};
         boolean bl = false;
         b = 2;
         List list = StringsKt.split$default(charSequence, strings, bl, b, 2, null);
         string2 = (String)CollectionsKt.first(list);
         bl = false;
         if (string2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
         }

         if (Intrinsics.areEqual(StringsKt.trim(string2).toString(), var1)) {
            string2 = (String)CollectionsKt.last(list);
            bl = false;
            if (string2 == null) {
               throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }

            return StringsKt.trim(string2).toString();
         }

         {}
      }

      return null;
   }

   public final void supportLegacyScripts() {
        try {
      if (Intrinsics.areEqual(this.getMagicComment("api_version"), "2") ^ true) {
         ClientUtils.getLogger().info("[ScriptAPI] Running script '" + this.scriptFile.getName() + "' with legacy support.");
         URL uRL1 = LiquidBounce.class.getResource("/assets/minecraft/liquidbounce/scriptapi/legacy.js");
         Intrinsics.checkExpressionValueIsNotNull(uRL1, "LiquidBounce::class.java…nce/scriptapi/legacy.js\")");
         URL uRL = uRL1;
         Charset charset = Charsets.UTF_8;
         boolean bl = false;
         byte[] b = TextStreamsKt.readBytes(uRL);
         boolean bl1 = false;
         boolean bl2 = false;
         String string = new String(b, charset);
         this.scriptEngine.eval(string);
      }
   
        } catch (Throwable recoveryFailure) {
            throw Script.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

   public final void on(@NotNull String var1, @NotNull JSObject var2) {
      Intrinsics.checkParameterIsNotNull(var1, "eventName");
      Intrinsics.checkParameterIsNotNull(var2, "handler");
      this.events.put(var1, var2);
   }

   public final void onEnable() {
      if (!this.state) {
         this.callEvent("enable");
         this.state = true;
      }
   }

   public final void onDisable() {
      if (this.state) {
         Iterable iterable = this.registeredModules;
         int i = 0;

         for (Object object : iterable) {
            Module module = (Module)object;
            int j = 0;
            LiquidBounce.INSTANCE.getModuleManager().unregisterModule(module);
            {}
         }

         iterable = this.registeredCommands;
         i = 0;

         for (Object object1 : iterable) {
            Command command = (Command)object1;
            int k = 0;
            LiquidBounce.INSTANCE.getCommandManager().unregisterCommand(command);
            {}
         }

         this.callEvent("disable");
         this.state = false;
      }
   }

   public final void importScript(@NotNull String var1) {
        try {
      Intrinsics.checkParameterIsNotNull(var1, "scriptFile");
      String string = FilesKt.readText$default(new File(LiquidBounce.INSTANCE.getScriptManager().getScriptsFolder(), var1), null, 1, null);
      this.scriptEngine.eval(string);
   
        } catch (Throwable recoveryFailure) {
            throw Script.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

   public final void callEvent(String var1) {
      try {
         JSObject jSObject = (JSObject)this.events.get(var1);
         if (jSObject != null) {
            jSObject.call(null);
            {}

            return;
         }
      } catch (Throwable throwable) {
         Logger logger = ClientUtils.getLogger();
         StringBuilder stringBuilder = new StringBuilder().append("[ScriptAPI] Exception in script '");
         if (this.scriptName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scriptName");
         }

         logger.error(stringBuilder.append(this.scriptName).append("'!").toString(), throwable);
         return;
      }

      if (-"   ".length() <= 0) {
         ;
      }
   }

   @NotNull
   public final File getScriptFile() {
      return this.scriptFile;
   }

   public Script(@NotNull File var1) {
      String[] strings1;
      label24: {
         Intrinsics.checkParameterIsNotNull(var1, "scriptFile");
         this.scriptFile = var1;
         this.scriptText = FilesKt.readText$default(this.scriptFile, null, 1, null);
         this.events = new HashMap();
         Script script = this;
         boolean bl = false;
         List list = new ArrayList();
         this.registeredModules = list;
         script = this;
         bl = false;
         list = new ArrayList();
         this.registeredCommands = list;
         String string1 = this.getMagicComment("engine_flags");
         if (string1 != null) {
            List list1 = StringsKt.split$default(string1, new String[]{","}, false, 0, 6, null);
            if (list1 != null) {
               Collection collection = list1;
               int i = 0;
               Collection collection1 = collection;
               strings1 = (String[])collection1.toArray(new String[0]);
               if (strings1 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
               }

               strings1 = strings1;
               if (strings1 != null) {
                  {}
                  break label24;
               }
            }
         }

         strings1 = new String[0];
      }

      String[] strings = strings1;
      ScriptEngine scriptEngine2 = new NashornScriptEngineFactory().getScriptEngine((String[])Arrays.copyOf(strings, strings.length));
      Intrinsics.checkExpressionValueIsNotNull(scriptEngine2, "NashornScriptEngineFacto…criptEngine(*engineFlags)");
      this.scriptEngine = scriptEngine2;
      this.scriptEngine.put("Chat", StaticClass.forClass(Chat.class));
      this.scriptEngine.put("Setting", StaticClass.forClass(Setting.class));
      this.scriptEngine.put("Item", StaticClass.forClass(Item.class));
      ScriptEngine scriptEngine1 = this.scriptEngine;
      IMinecraft iMinecraft1 = MinecraftInstance.mc;
      Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc, "mc");
      IMinecraft iMinecraft = iMinecraft1;
      String string = "mc";
      ScriptEngine scriptEnginex = scriptEngine1;
      int j = 0;
      if (iMinecraft == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.MinecraftImpl");
      }

      Minecraft minecraft = ((MinecraftImpl)iMinecraft).getWrapped();
      scriptEnginex.put(string, minecraft);
      this.scriptEngine.put("moduleManager", LiquidBounce.INSTANCE.getModuleManager());
      this.scriptEngine.put("commandManager", LiquidBounce.INSTANCE.getCommandManager());
      this.scriptEngine.put("scriptManager", LiquidBounce.INSTANCE.getScriptManager());
      this.scriptEngine.put("imc", MinecraftInstance.mc);
      this.scriptEngine.put("classProvider", MinecraftInstance.classProvider);
      this.scriptEngine.put("registerScript", new Script.RegisterScript());
      this.supportLegacyScripts();
   }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007",
      d2 = {
            "Lnet/ccbluex/liquidbounce/script/Script$RegisterScript;",
            "Ljava/util/function/Function;",
            "Ljdk/nashorn/api/scripting/JSObject;",
            "Lnet/ccbluex/liquidbounce/script/Script;",
            "(Lnet/ccbluex/liquidbounce/script/Script;)V",
            "apply",
            "scriptObject",
            "LiquidBounce"
      }
   )
   public final class RegisterScript implements Function<JSObject, Script> {
      @NotNull
      public Script apply(@NotNull JSObject var1) {
         Intrinsics.checkParameterIsNotNull(var1, "scriptObject");
         Script script = Script.this;
         Object object = var1.getMember("name");
         if (object == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
         }

         script.setScriptName((String)object);
         script = Script.this;
         object = var1.getMember("version");
         if (object == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
         }

         script.setScriptVersion((String)object);
         script = Script.this;
         object = ScriptUtils.convert(var1.getMember("authors"), String[].class);
         if (object == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
         }

         script.setScriptAuthors((String[])object);
         return Script.this;
      }
   }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}
