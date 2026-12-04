/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.CommandManager;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.script.Script;
import net.ccbluex.liquidbounce.script.ScriptManager;
import net.ccbluex.liquidbounce.ui.client.clickgui.ClickGui;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.misc.MiscUtils;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/ScriptManagerCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class ScriptManagerCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        boolean bl;
        block38: {
            block37: {
                block40: {
                    block39: {
                        Intrinsics.checkParameterIsNotNull(stringArray, "args");
                        if (stringArray.length <= 1) break block38;
                        if (StringsKt.equals(stringArray[1], "import", true)) {
                            try {
                                String string;
                                File file = MiscUtils.openFileChooser();
                                if (file != null) {
                                    {}
                                } else {
                                    return;
                                }
                                File file2 = file;
                                String string2 = string = file2.getName();
                                Intrinsics.checkExpressionValueIsNotNull(string2, "fileName");
                                if (StringsKt.endsWith$default(string2, ".js", false, 2, null)) {
                                    LiquidBounce.INSTANCE.getScriptManager().importScript(file2);
                                    LiquidBounce.INSTANCE.setClickGui(new ClickGui());
                                    LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().clickGuiConfig);
                                    this.chat("Successfully imported script.");
                                    return;
                                }
                                if (StringsKt.endsWith$default(string, ".zip", false, 2, null)) {
                                    Object object;
                                    Object object2;
                                    Object object3;
                                    Object object4;
                                    ZipFile zipFile = new ZipFile(file2);
                                    Enumeration<? extends ZipEntry> enumeration = zipFile.entries();
                                    ArrayList<Object> arrayList = new ArrayList<Object>();
                                    while (enumeration.hasMoreElements()) {
                                        Object object5 = object4 = enumeration.nextElement();
                                        Intrinsics.checkExpressionValueIsNotNull(object5, "entry");
                                        String string3 = ((ZipEntry)object5).getName();
                                        object3 = new File(LiquidBounce.INSTANCE.getScriptManager().getScriptsFolder(), string3);
                                        if (((ZipEntry)object4).isDirectory()) {
                                            ((File)object3).mkdir();
                                            if ("   ".length() == "   ".length()) continue;
                                            return;
                                        }
                                        object2 = zipFile.getInputStream((ZipEntry)object4);
                                        object = new FileOutputStream((File)object3);
                                        IOUtils.copy(((java.io.InputStream)object2), (OutputStream)((OutputStream)object));
                                        ((FileOutputStream)object).close();
                                        ((InputStream)object2).close();
                                        String string4 = string3;
                                        Intrinsics.checkExpressionValueIsNotNull(string4, "entryName");
                                        if (!StringsKt.contains$default((CharSequence)string4, "/", false, 2, null)) {
                                            arrayList.add(object3);
                                        }
                                        if (null == null) continue;
                                        return;
                                    }
                                    object4 = arrayList;
                                    boolean bl2 = false;
                                    object3 = ((java.util.ArrayList)object4).iterator();
                                    while (((java.util.Iterator)object3).hasNext()) {
                                        object2 = ((java.util.Iterator)object3).next();
                                        object = (File)object2;
                                        boolean bl3 = false;
                                        LiquidBounce.INSTANCE.getScriptManager().loadScript((File)object);
                                        if (-" ".length() >= -" ".length()) continue;
                                        return;
                                    }
                                    LiquidBounce.INSTANCE.setClickGui(new ClickGui());
                                    LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().clickGuiConfig);
                                    LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().hudConfig);
                                    this.chat("Successfully imported script.");
                                    return;
                                }
                                this.chat("The file extension has to be .js or .zip");
                                {}
                                break block37;
                            }
                            catch (Throwable throwable) {
                                ClientUtils.getLogger().error("Something went wrong while importing a script.", throwable);
                                this.chat(throwable.getClass().getName() + ": " + throwable.getMessage());
                                {}
                                break block37;
                            }
                        }
                        if (!StringsKt.equals(stringArray[1], "delete", true)) break block39;
                        try {
                            if (stringArray.length <= 2) {
                                this.chatSyntax("scriptmanager delete <index>");
                                return;
                            }
                            Object object = stringArray[2];
                            boolean bl4 = false;
                            int n = Integer.parseInt((String)object);
                            java.util.List<Script> scripts = LiquidBounce.INSTANCE.getScriptManager().getScripts();
                            if (n >= scripts.size()) {
                                this.chat("Index " + n + " is too high.");
                                return;
                            }
                            Script script = scripts.get(n);
                            LiquidBounce.INSTANCE.getScriptManager().deleteScript(script);
                            LiquidBounce.INSTANCE.setClickGui(new ClickGui());
                            LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().clickGuiConfig);
                            LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().hudConfig);
                            this.chat("Successfully deleted script.");
                        }
                        catch (NumberFormatException numberFormatException) {
                            this.chatSyntaxError();
                            {}
                            break block37;
                        }
                        catch (Throwable throwable) {
                            ClientUtils.getLogger().error("Something went wrong while deleting a script.", throwable);
                            this.chat(throwable.getClass().getName() + ": " + throwable.getMessage());
                            {}
                            break block37;
                        }
                        {}
                        break block37;
                    }
                    if (!StringsKt.equals(stringArray[1], "reload", true)) break block40;
                    try {
                        LiquidBounce.INSTANCE.setCommandManager(new CommandManager());
                        LiquidBounce.INSTANCE.getCommandManager().registerCommands();
                        LiquidBounce.INSTANCE.setStarting(true);
                        LiquidBounce.INSTANCE.getScriptManager().reloadScripts();
                        for (Module module : LiquidBounce.INSTANCE.getModuleManager().getModules()) {
                            ModuleManager moduleManager = LiquidBounce.INSTANCE.getModuleManager();
                            Module module2 = module;
                            Intrinsics.checkExpressionValueIsNotNull(module2, "module");
                            moduleManager.generateCommand$LiquidBounce(module2);
                            if (5 != 0) continue;
                            return;
                        }
                        LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().modulesConfig);
                        LiquidBounce.INSTANCE.setStarting(false);
                        LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().valuesConfig);
                        LiquidBounce.INSTANCE.setClickGui(new ClickGui());
                        LiquidBounce.INSTANCE.getFileManager().loadConfig(LiquidBounce.INSTANCE.getFileManager().clickGuiConfig);
                        this.chat("Successfully reloaded all scripts.");
                    }
                    catch (Throwable throwable) {
                        ClientUtils.getLogger().error("Something went wrong while reloading all scripts.", throwable);
                        this.chat(throwable.getClass().getName() + ": " + throwable.getMessage());
                        {}
                        break block37;
                    }
                    {}
                    break block37;
                }
                if (StringsKt.equals(stringArray[1], "folder", true)) {
                    try {
                        Desktop.getDesktop().open(LiquidBounce.INSTANCE.getScriptManager().getScriptsFolder());
                        this.chat("Successfully opened scripts folder.");
                    }
                    catch (Throwable throwable) {
                        ClientUtils.getLogger().error("Something went wrong while trying to open your scripts folder.", throwable);
                        this.chat(throwable.getClass().getName() + ": " + throwable.getMessage());
                        if (-" ".length() < " ".length()) break block37;
                        return;
                    }
                    {}
                }
            }
            return;
        }
        ScriptManager scriptManager = LiquidBounce.INSTANCE.getScriptManager();
        Iterable iterable = scriptManager.getScripts();
        boolean bl5 = false;
        if (!((java.util.List)iterable).isEmpty()) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            this.chat("\u00a7c\u00a7lScripts");
            iterable = scriptManager.getScripts();
            bl5 = false;
            int n = 0;
            for (Object e : iterable) {
                int n2 = n++;
                boolean bl6 = false;
                if (n2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int n3 = n2;
                Script script = (Script)e;
                int n4 = n3;
                boolean bl7 = false;
                this.chat(n4 + ": \u00a7a\u00a7l" + script.getScriptName() + " \u00a7a\u00a7lv" + script.getScriptVersion() + " \u00a73by \u00a7a\u00a7l" + ArraysKt.joinToString$default(script.getScriptAuthors(), (CharSequence)", ", null, null, 0, null, null, 62, null));
                if (5 != 0) continue;
                return;
            }
        }
        this.chatSyntax("scriptmanager <import/delete/reload/folder>");
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] stringArray) {
        List list;
        boolean bl;
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        Object object = stringArray;
        boolean bl2 = false;
        if (((String[])object).length == 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            return CollectionsKt.emptyList();
        }
        switch (stringArray.length) {
            case 1: {
                object = CollectionsKt.listOf("delete", "import", "folder", "reload");
                bl2 = false;
                Object object2 = object;
                Collection collection = new ArrayList();
                boolean bl3 = false;
                Iterator iterator2 = ((java.util.List)object2).iterator();
                while (iterator2.hasNext()) {
                    Object t = iterator2.next();
                    String string = (String)t;
                    boolean bl4 = false;
                    if (!StringsKt.startsWith(string, stringArray[0], true)) continue;
                    collection.add(t);
                    if ("   ".length() > "  ".length()) continue;
                    return null;
                }
                list = (List)collection;
                if (null == null) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    public ScriptManagerCommand() {
        super("scriptmanager", "scripts");
    }
}

