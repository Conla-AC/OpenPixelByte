/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.script;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.script.Script;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/liquidbounce/script/ScriptManager;", "", "()V", "scriptFileExtension", "", "scripts", "", "Lnet/ccbluex/liquidbounce/script/Script;", "getScripts", "()Ljava/util/List;", "scriptsFolder", "Ljava/io/File;", "getScriptsFolder", "()Ljava/io/File;", "deleteScript", "", "script", "disableScripts", "enableScripts", "importScript", "file", "loadScript", "scriptFile", "loadScripts", "reloadScripts", "unloadScripts", "LiquidBounce"})
public final class ScriptManager {
    @NotNull
    public final List<Script> scripts;
    @NotNull
    public final File scriptsFolder;
    public final String scriptFileExtension = ".js";

    @NotNull
    public final List<Script> getScripts() {
        return this.scripts;
    }

    @NotNull
    public final File getScriptsFolder() {
        return this.scriptsFolder;
    }

    public final void loadScripts() {
        if (!this.scriptsFolder.exists()) {
            this.scriptsFolder.mkdir();
        }
        File[] fileArray = this.scriptsFolder.listFiles(new FileFilter(){

            @Override
            public final boolean accept(File file) {
                File file2 = file;
                Intrinsics.checkExpressionValueIsNotNull(file2, "it");
                String string = file2.getName();
                Intrinsics.checkExpressionValueIsNotNull(string, "it.name");
                return StringsKt.endsWith$default(string, scriptFileExtension, false, 2, null);
            }
        });
        if (fileArray != null) {
            File[] fileArray2 = fileArray;
            ScriptManager scriptManager = this;
            boolean bl = false;
            File[] fileArray3 = fileArray2;
            int n = fileArray3.length;
            for (int i = 0; i < n; ++i) {
                File file;
                File file2 = file = fileArray3[i];
                boolean bl2 = false;
                scriptManager.loadScript(file2);
                if (" ".length() <= " ".length()) continue;
                return;
            }
            {}
        }
    }

    public final void unloadScripts() {
        this.scripts.clear();
    }

    public final void loadScript(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "scriptFile");
        try {
            Script script = new Script(file);
            script.initScript();
            this.scripts.add(script);
        }
        catch (Throwable throwable) {
            ClientUtils.getLogger().error("[ScriptAPI] Failed to load script '" + file.getName() + "'.", throwable);
        }
        {}
    }

    public final void enableScripts() {
        Iterable iterable = this.scripts;
        boolean bl = false;
        for (Object t : iterable) {
            Script script = (Script)t;
            boolean bl2 = false;
            script.onEnable();
            if ("   ".length() > " ".length()) continue;
            return;
        }
    }

    public final void disableScripts() {
        Iterable iterable = this.scripts;
        boolean bl = false;
        for (Object t : iterable) {
            Script script = (Script)t;
            boolean bl2 = false;
            script.onDisable();
            if (4 > "   ".length()) continue;
            return;
        }
    }

    public final void importScript(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        File file2 = new File(this.scriptsFolder, file.getName());
        FilesKt.copyTo$default(file, file2, false, 0, 6, null);
        this.loadScript(file2);
        ClientUtils.getLogger().info("[ScriptAPI] Successfully imported script '" + file2.getName() + "'.");
    }

    public final void deleteScript(@NotNull Script script) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        script.onDisable();
        this.scripts.remove(script);
        script.getScriptFile().delete();
        ClientUtils.getLogger().info("[ScriptAPI]  Successfully deleted script '" + script.getScriptFile().getName() + "'.");
    }

    public final void reloadScripts() {
        this.disableScripts();
        this.unloadScripts();
        this.loadScripts();
        this.enableScripts();
        ClientUtils.getLogger().info("[ScriptAPI]  Successfully reloaded scripts.");
    }

    public ScriptManager() {
        List list;
        ScriptManager scriptManager = this;
        boolean bl = false;
        this.scripts = list = (List)new ArrayList();
        this.scriptsFolder = new File(LiquidBounce.INSTANCE.getFileManager().dir, "scripts");

    }
}

