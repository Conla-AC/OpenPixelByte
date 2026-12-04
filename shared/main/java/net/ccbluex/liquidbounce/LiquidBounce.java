/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.TrayIcon;
import kotlin.Metadata;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.Wrapper;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.cape.CapeAPI;
import net.ccbluex.liquidbounce.event.ClientShutdownEvent;
import net.ccbluex.liquidbounce.event.EventManager;
import net.ccbluex.liquidbounce.features.command.CommandManager;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.features.special.AntiForge;
import net.ccbluex.liquidbounce.features.special.BungeeCordSpoof;
import net.ccbluex.liquidbounce.features.special.ClientRichPresence;
import net.ccbluex.liquidbounce.features.special.DonatorCape;
import net.ccbluex.liquidbounce.file.FileConfig;
import net.ccbluex.liquidbounce.file.FileManager;
import net.ccbluex.liquidbounce.recovered.custom.FontLoaders;
import net.ccbluex.liquidbounce.script.ScriptManager;
import net.ccbluex.liquidbounce.script.remapper.Remapper;
import net.ccbluex.liquidbounce.tabs.BlocksTab;
import net.ccbluex.liquidbounce.tabs.ExploitsTab;
import net.ccbluex.liquidbounce.tabs.HeadsTab;
import net.ccbluex.liquidbounce.ui.client.altmanager.GuiAltManager;
import net.ccbluex.liquidbounce.ui.client.clickgui.ClickGui;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClassUtils;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.CombatManager;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010W\u001a\u00020XJ\u0006\u0010Y\u001a\u00020XR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000207X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020FX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020LX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001a\u0010Q\u001a\u00020RX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V\u00a8\u0006Z"}, d2={"Lnet/ccbluex/liquidbounce/LiquidBounce;", "", "()V", "CLIENT_CLOUD", "", "CLIENT_CREATOR", "CLIENT_NAME", "CLIENT_VERSION", "", "IN_DEV", "", "MINECRAFT_VERSION", "background", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "getBackground", "()Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "setBackground", "(Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;)V", "clickGui", "Lnet/ccbluex/liquidbounce/ui/client/clickgui/ClickGui;", "getClickGui", "()Lnet/ccbluex/liquidbounce/ui/client/clickgui/ClickGui;", "setClickGui", "(Lnet/ccbluex/liquidbounce/ui/client/clickgui/ClickGui;)V", "clientRichPresence", "Lnet/ccbluex/liquidbounce/features/special/ClientRichPresence;", "getClientRichPresence", "()Lnet/ccbluex/liquidbounce/features/special/ClientRichPresence;", "setClientRichPresence", "(Lnet/ccbluex/liquidbounce/features/special/ClientRichPresence;)V", "combatManager", "Lnet/ccbluex/liquidbounce/utils/CombatManager;", "getCombatManager", "()Lnet/ccbluex/liquidbounce/utils/CombatManager;", "setCombatManager", "(Lnet/ccbluex/liquidbounce/utils/CombatManager;)V", "commandManager", "Lnet/ccbluex/liquidbounce/features/command/CommandManager;", "getCommandManager", "()Lnet/ccbluex/liquidbounce/features/command/CommandManager;", "setCommandManager", "(Lnet/ccbluex/liquidbounce/features/command/CommandManager;)V", "eventManager", "Lnet/ccbluex/liquidbounce/event/EventManager;", "getEventManager", "()Lnet/ccbluex/liquidbounce/event/EventManager;", "setEventManager", "(Lnet/ccbluex/liquidbounce/event/EventManager;)V", "fileManager", "Lnet/ccbluex/liquidbounce/file/FileManager;", "getFileManager", "()Lnet/ccbluex/liquidbounce/file/FileManager;", "setFileManager", "(Lnet/ccbluex/liquidbounce/file/FileManager;)V", "hud", "Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;", "getHud", "()Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;", "setHud", "(Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;)V", "isStarting", "()Z", "setStarting", "(Z)V", "latestVersion", "getLatestVersion", "()I", "setLatestVersion", "(I)V", "moduleManager", "Lnet/ccbluex/liquidbounce/features/module/ModuleManager;", "getModuleManager", "()Lnet/ccbluex/liquidbounce/features/module/ModuleManager;", "setModuleManager", "(Lnet/ccbluex/liquidbounce/features/module/ModuleManager;)V", "scriptManager", "Lnet/ccbluex/liquidbounce/script/ScriptManager;", "getScriptManager", "()Lnet/ccbluex/liquidbounce/script/ScriptManager;", "setScriptManager", "(Lnet/ccbluex/liquidbounce/script/ScriptManager;)V", "wrapper", "Lnet/ccbluex/liquidbounce/api/Wrapper;", "getWrapper", "()Lnet/ccbluex/liquidbounce/api/Wrapper;", "setWrapper", "(Lnet/ccbluex/liquidbounce/api/Wrapper;)V", "startClient", "", "stopClient", "LiquidBounce"})
public final class LiquidBounce {
    @NotNull
    public static final String CLIENT_NAME;
    public static final int CLIENT_VERSION;
    public static final boolean IN_DEV;
    @NotNull
    public static final String CLIENT_CREATOR;
    @NotNull
    public static final String MINECRAFT_VERSION;
    @NotNull
    public static final String CLIENT_CLOUD;
    public static boolean isStarting;
    @NotNull
    public static ModuleManager moduleManager;
    @NotNull
    public static CommandManager commandManager;
    @NotNull
    public static EventManager eventManager;
    @NotNull
    public static FileManager fileManager;
    @NotNull
    public static ScriptManager scriptManager;
    @NotNull
    public static CombatManager combatManager;
    @NotNull
    public static HUD hud;
    @NotNull
    public static ClickGui clickGui;
    public static int latestVersion;
    @Nullable
    public static IResourceLocation background;
    @NotNull
    public static ClientRichPresence clientRichPresence;
    @NotNull
    public static Wrapper wrapper;
    public static final LiquidBounce INSTANCE;

    public final boolean isStarting() {
        return isStarting;
    }

    public final void setStarting(boolean bl) {
        isStarting = bl;
    }

    @NotNull
    public final ModuleManager getModuleManager() {
        ModuleManager moduleManager = LiquidBounce.moduleManager;
        if (moduleManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleManager");
        }
        return moduleManager;
    }

    public final void setModuleManager(@NotNull ModuleManager moduleManager) {
        Intrinsics.checkParameterIsNotNull(moduleManager, "<set-?>");
        LiquidBounce.moduleManager = moduleManager;
    }

    @NotNull
    public final CommandManager getCommandManager() {
        CommandManager commandManager = LiquidBounce.commandManager;
        if (commandManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commandManager");
        }
        return commandManager;
    }

    public final void setCommandManager(@NotNull CommandManager commandManager) {
        Intrinsics.checkParameterIsNotNull(commandManager, "<set-?>");
        LiquidBounce.commandManager = commandManager;
    }

    @NotNull
    public final EventManager getEventManager() {
        EventManager eventManager = LiquidBounce.eventManager;
        if (eventManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventManager");
        }
        return eventManager;
    }

    public final void setEventManager(@NotNull EventManager eventManager) {
        Intrinsics.checkParameterIsNotNull(eventManager, "<set-?>");
        LiquidBounce.eventManager = eventManager;
    }

    @NotNull
    public final FileManager getFileManager() {
        FileManager fileManager = LiquidBounce.fileManager;
        if (fileManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileManager");
        }
        return fileManager;
    }

    public final void setFileManager(@NotNull FileManager fileManager) {
        Intrinsics.checkParameterIsNotNull(fileManager, "<set-?>");
        LiquidBounce.fileManager = fileManager;
    }

    @NotNull
    public final ScriptManager getScriptManager() {
        ScriptManager scriptManager = LiquidBounce.scriptManager;
        if (scriptManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scriptManager");
        }
        return scriptManager;
    }

    public final void setScriptManager(@NotNull ScriptManager scriptManager) {
        Intrinsics.checkParameterIsNotNull(scriptManager, "<set-?>");
        LiquidBounce.scriptManager = scriptManager;
    }

    @NotNull
    public final CombatManager getCombatManager() {
        CombatManager combatManager = LiquidBounce.combatManager;
        if (combatManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("combatManager");
        }
        return combatManager;
    }

    public final void setCombatManager(@NotNull CombatManager combatManager) {
        Intrinsics.checkParameterIsNotNull(combatManager, "<set-?>");
        LiquidBounce.combatManager = combatManager;
    }

    @NotNull
    public final HUD getHud() {
        HUD hUD = hud;
        if (hUD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hud");
        }
        return hUD;
    }

    public final void setHud(@NotNull HUD hUD) {
        Intrinsics.checkParameterIsNotNull(hUD, "<set-?>");
        hud = hUD;
    }

    @NotNull
    public final ClickGui getClickGui() {
        ClickGui clickGui = LiquidBounce.clickGui;
        if (clickGui == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickGui");
        }
        return clickGui;
    }

    public final void setClickGui(@NotNull ClickGui clickGui) {
        Intrinsics.checkParameterIsNotNull(clickGui, "<set-?>");
        LiquidBounce.clickGui = clickGui;
    }

    public final int getLatestVersion() {
        return latestVersion;
    }

    public final void setLatestVersion(int n) {
        latestVersion = n;
    }

    @Nullable
    public final IResourceLocation getBackground() {
        return background;
    }

    public final void setBackground(@Nullable IResourceLocation iResourceLocation) {
        background = iResourceLocation;
    }

    @NotNull
    public final ClientRichPresence getClientRichPresence() {
        ClientRichPresence clientRichPresence = LiquidBounce.clientRichPresence;
        if (clientRichPresence == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientRichPresence");
        }
        return clientRichPresence;
    }

    public final void setClientRichPresence(@NotNull ClientRichPresence clientRichPresence) {
        Intrinsics.checkParameterIsNotNull(clientRichPresence, "<set-?>");
        LiquidBounce.clientRichPresence = clientRichPresence;
    }

    @NotNull
    public final Wrapper getWrapper() {
        Wrapper wrapper = LiquidBounce.wrapper;
        if (wrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wrapper");
        }
        return wrapper;
    }

    public final void setWrapper(@NotNull Wrapper wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapper, "<set-?>");
        LiquidBounce.wrapper = wrapper;
    }

    public final void startClient() {
        try {
        net.ccbluex.liquidbounce.LiquidBounce$startClient$Recovered1 recovered1;
        block34: {
            isStarting = true;
            ClientUtils.getLogger().info("Starting PixelByte b1, by CCBlueX");
            fileManager = new FileManager();
            EventManager eventManager = LiquidBounce.eventManager = new EventManager();
            if (eventManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            eventManager.registerListener(new RotationUtils());
            EventManager eventManager2 = LiquidBounce.eventManager;
            if (eventManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            eventManager2.registerListener(new AntiForge());
            EventManager eventManager3 = LiquidBounce.eventManager;
            if (eventManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            eventManager3.registerListener(new BungeeCordSpoof());
            EventManager eventManager4 = LiquidBounce.eventManager;
            if (eventManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            eventManager4.registerListener(new DonatorCape());
            EventManager eventManager5 = LiquidBounce.eventManager;
            if (eventManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            eventManager5.registerListener(new InventoryUtils());
            clientRichPresence = new ClientRichPresence();
            commandManager = new CommandManager();
            Fonts.loadFonts();
            FontLoaders.initFonts();
            ModuleManager moduleManager = LiquidBounce.moduleManager = new ModuleManager();
            if (moduleManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleManager");
            }
            moduleManager.registerModules();
            try {
                Remapper.INSTANCE.loadSrg();
                ScriptManager scriptManager = LiquidBounce.scriptManager = new ScriptManager();
                if (scriptManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scriptManager");
                }
                scriptManager.loadScripts();
                ScriptManager scriptManager2 = LiquidBounce.scriptManager;
                if (scriptManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scriptManager");
                }
                scriptManager2.enableScripts();
                {}
            }
            catch (Throwable throwable) {
                ClientUtils.getLogger().error("Failed to load scripts.", throwable);
            }
            CommandManager commandManager = LiquidBounce.commandManager;
            if (commandManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commandManager");
            }
            commandManager.registerCommands();
            FileManager fileManager = LiquidBounce.fileManager;
            if (fileManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            FileConfig[] fileConfigArray = new FileConfig[6];
            FileManager fileManager2 = LiquidBounce.fileManager;
            if (fileManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileConfigArray[0] = fileManager2.modulesConfig;
            FileManager fileManager3 = LiquidBounce.fileManager;
            if (fileManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileConfigArray[1] = fileManager3.valuesConfig;
            FileManager fileManager4 = LiquidBounce.fileManager;
            if (fileManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileConfigArray[2] = fileManager4.accountsConfig;
            FileManager fileManager5 = LiquidBounce.fileManager;
            if (fileManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileConfigArray[3] = fileManager5.friendsConfig;
            FileManager fileManager6 = LiquidBounce.fileManager;
            if (fileManager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileConfigArray[4] = fileManager6.xrayConfig;
            FileManager fileManager7 = LiquidBounce.fileManager;
            if (fileManager7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileConfigArray[5] = fileManager7.shortcutsConfig;
            fileManager.loadConfigs(fileConfigArray);
            clickGui = new ClickGui();
            FileManager fileManager8 = LiquidBounce.fileManager;
            if (fileManager8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            FileManager fileManager9 = LiquidBounce.fileManager;
            if (fileManager9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileManager8.loadConfig(fileManager9.clickGuiConfig);
            combatManager = new CombatManager();
            EventManager eventManager6 = LiquidBounce.eventManager;
            if (eventManager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventManager");
            }
            CombatManager combatManager = LiquidBounce.combatManager;
            if (combatManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("combatManager");
            }
            eventManager6.registerListener(combatManager);
            if (ClassUtils.INSTANCE.hasForge()) {
                new BlocksTab();
                new ExploitsTab();
                new HeadsTab();
            }
            recovered1 = net.ccbluex.liquidbounce.LiquidBounce$startClient$Recovered1.INSTANCE;
            try {
                CapeAPI.INSTANCE.registerCapeService();
                {}
            }
            catch (Throwable throwable) {
                ClientUtils.getLogger().error("Failed to register cape service", throwable);
            }
            hud = HUD.Companion.createDefault();
            FileManager fileManager10 = LiquidBounce.fileManager;
            if (fileManager10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            FileManager fileManager11 = LiquidBounce.fileManager;
            if (fileManager11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileManager");
            }
            fileManager10.loadConfig(fileManager11.hudConfig);
            ClientUtils.disableFastRender();
            try {
                JsonElement jsonElement = new JsonParser().parse(HttpUtils.get("https://cloud.liquidbounce.net/LiquidBounce/versions.json"));
                if (!(jsonElement instanceof JsonObject) || !((JsonObject)jsonElement).has("1.12.2")) break block34;
                JsonElement jsonElement2 = ((JsonObject)jsonElement).get("1.12.2");
                Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "jsonObj[MINECRAFT_VERSION]");
                latestVersion = jsonElement2.getAsInt();
            }
            catch (Throwable throwable) {
                ClientUtils.getLogger().error("Failed to check for updates.", throwable);
            }
            {}
        }
        GuiAltManager.loadGenerators();
        recovered1.invoke("\u6b22\u8fce\u60a8", "\u5c0a\u8d35\u7684\u4f7f\u7528\u8005", TrayIcon.MessageType.INFO);
        ClientRichPresence clientRichPresence = LiquidBounce.clientRichPresence;
        if (clientRichPresence == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientRichPresence");
        }
        if (clientRichPresence.getShowRichPresenceValue()) {
            ThreadsKt.thread$default(false, false, null, null, 0, net.ccbluex.liquidbounce.LiquidBounce$startClient$Recovered2.INSTANCE, 31, null);
        }
        isStarting = false;
    
        } catch (Throwable recoveryFailure) {
            throw LiquidBounce.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public final void stopClient() {
        EventManager eventManager = LiquidBounce.eventManager;
        if (eventManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventManager");
        }
        eventManager.callEvent(new ClientShutdownEvent());
        FileManager fileManager = LiquidBounce.fileManager;
        if (fileManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileManager");
        }
        fileManager.saveAllConfigs();
        ClientRichPresence clientRichPresence = LiquidBounce.clientRichPresence;
        if (clientRichPresence == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clientRichPresence");
        }
        clientRichPresence.shutdown();
    }

    static {
        LiquidBounce liquidBounce;
        MINECRAFT_VERSION = "1.12.2";
        CLIENT_VERSION = 1;
        CLIENT_CLOUD = "https://cloud.liquidbounce.net/LiquidBounce";
        IN_DEV = true;
        CLIENT_CREATOR = "CCBlueX";
        CLIENT_NAME = "PixelByte";
        INSTANCE = liquidBounce = new LiquidBounce();
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

