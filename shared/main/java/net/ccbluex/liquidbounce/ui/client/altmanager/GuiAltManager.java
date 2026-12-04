/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package net.ccbluex.liquidbounce.ui.client.altmanager;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.thealtening.AltService;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.GuiAdd;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.GuiChangeName;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.GuiDirectLogin;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.GuiDonatorCape;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.GuiSessionLogin;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.altgenerator.GuiMCLeaks;
import net.ccbluex.liquidbounce.ui.client.altmanager.sub.altgenerator.GuiTheAltening;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.login.LoginUtils;
import net.ccbluex.liquidbounce.utils.login.MinecraftAccount;
import net.ccbluex.liquidbounce.utils.login.UserUtils;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import net.ccbluex.liquidbounce.utils.misc.MiscUtils;
import net.mcleaks.MCLeaks;

public class GuiAltManager
extends WrappedGuiScreen {
    public static final AltService altService = new AltService();
    public static final Map<String, Boolean> GENERATORS = new HashMap<String, Boolean>();
    public final IGuiScreen prevGui;
    public String status = "\u00a77Idle...";
    public IGuiButton loginButton;
    public IGuiButton randomButton;
    public GuiList altsList;
    public IGuiTextField searchField;

    public GuiAltManager(IGuiScreen iGuiScreen) {
        this.prevGui = iGuiScreen;
    }

    public static void loadGenerators() {
        block3: {
            try {
                JsonElement jsonElement = new JsonParser().parse(HttpUtils.get("https://cloud.liquidbounce.net/LiquidBounce/generators.json"));
                if (!jsonElement.isJsonObject()) break block3;
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                jsonObject.entrySet().forEach(entry -> GENERATORS.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsBoolean()));
            }
            catch (Throwable throwable) {
                ClientUtils.getLogger().error("Failed to load enabled generators.", throwable);
            }
        }
        {}
    }

    public static String login(MinecraftAccount minecraftAccount) {
        if (minecraftAccount == null) {
            return "";
        }
        if (altService.getCurrentService() != AltService.EnumAltService.MOJANG) {
            try {
                altService.switchService(AltService.EnumAltService.MOJANG);
            }
            catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
                ClientUtils.getLogger().error("Something went wrong while trying to switch alt service.", (Throwable)reflectiveOperationException);
            }
            {}
        }
        if (minecraftAccount.isCracked()) {
            LoginUtils.loginCracked(minecraftAccount.getName());
            MCLeaks.remove();
            return "\u00a7cYour name is now \u00a78" + minecraftAccount.getName() + "\u00a7c.";
        }
        LoginUtils.LoginResult loginResult = LoginUtils.login(minecraftAccount.getName(), minecraftAccount.getPassword());
        if (loginResult == LoginUtils.LoginResult.LOGGED) {
            MCLeaks.remove();
            String string = mc.getSession().getUsername();
            minecraftAccount.setAccountName(string);
            LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.accountsConfig);
            return "\u00a7cYour name is now \u00a7f\u00a7l" + string + "\u00a7c.";
        }
        if (loginResult == LoginUtils.LoginResult.WRONG_PASSWORD) {
            return "\u00a7cWrong password.";
        }
        if (loginResult == LoginUtils.LoginResult.NO_CONTACT) {
            return "\u00a7cCannot contact authentication server.";
        }
        if (loginResult == LoginUtils.LoginResult.INVALID_ACCOUNT_DATA) {
            return "\u00a7cInvalid username or password.";
        }
        if (loginResult == LoginUtils.LoginResult.MIGRATED) {
            return "\u00a7cAccount migrated.";
        }
        return "";
    }

    @Override
    public void initGui() {
        int n;
        int n2 = Math.max(this.representedScreen.getWidth() / 8, 70);
        this.searchField = classProvider.createGuiTextField(2, Fonts.font40, this.representedScreen.getWidth() - n2 - 10, 10, n2, 20);
        this.searchField.setMaxStringLength(Integer.MAX_VALUE);
        this.altsList = new GuiList(this.representedScreen);
        this.altsList.represented.registerScrollButtons(7, 8);
        int n3 = -1;
        for (n = 0; n < LiquidBounce.fileManager.accountsConfig.getAccounts().size(); ++n) {
            MinecraftAccount minecraftAccount = LiquidBounce.fileManager.accountsConfig.getAccounts().get(n);
            if (minecraftAccount == null || (minecraftAccount.getPassword() != null && !minecraftAccount.getPassword().isEmpty() || minecraftAccount.getName() == null || !minecraftAccount.getName().equals(mc.getSession().getUsername())) && (minecraftAccount.getAccountName() == null || !minecraftAccount.getAccountName().equals(mc.getSession().getUsername()))) continue;
            n3 = n;
            if (null == null) break;
            return;
        }
        this.altsList.elementClicked(n3, false, 0, 0);
        this.altsList.represented.scrollBy(n3 * this.altsList.represented.getSlotHeight());
        n = 22;
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(1, this.representedScreen.getWidth() - 80, n + 24, 70, 20, "Add"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(2, this.representedScreen.getWidth() - 80, n + 48, 70, 20, "Remove"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(7, this.representedScreen.getWidth() - 80, n + 72, 70, 20, "Import"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(12, this.representedScreen.getWidth() - 80, n + 96, 70, 20, "Export"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(8, this.representedScreen.getWidth() - 80, n + 120, 70, 20, "Copy"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(0, this.representedScreen.getWidth() - 80, this.representedScreen.getHeight() - 65, 70, 20, "Back"));
        this.loginButton = classProvider.createGuiButton(3, 5, n + 24, 90, 20, "Login");
        this.representedScreen.getButtonList().add(this.loginButton);
        this.randomButton = classProvider.createGuiButton(4, 5, n + 48, 90, 20, "Random");
        this.representedScreen.getButtonList().add(this.randomButton);
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(6, 5, n + 72, 90, 20, "Direct Login"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(88, 5, n + 96, 90, 20, "Change Name"));
        if (GENERATORS.getOrDefault("mcleaks", true).booleanValue()) {
            this.representedScreen.getButtonList().add(classProvider.createGuiButton(5, 5, n + 120 + 5, 90, 20, "MCLeaks"));
        }
        if (GENERATORS.getOrDefault("thealtening", true).booleanValue()) {
            this.representedScreen.getButtonList().add(classProvider.createGuiButton(9, 5, n + 144 + 5, 90, 20, "TheAltening"));
        }
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(10, 5, n + 168 + 5, 90, 20, "Session Login"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(11, 5, n + 192 + 10, 90, 20, "Cape"));
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        String string;
        String string2;
        String string3;
        this.representedScreen.drawBackground(0);
        this.altsList.represented.drawScreen(n, n2, f);
        Fonts.font40.drawCenteredString("AltManager", (float)this.representedScreen.getWidth() / 2.0f, 6.0f, 0xFFFFFF);
        if (this.searchField.getText().isEmpty()) {
            string3 = LiquidBounce.fileManager.accountsConfig.getAccounts().size() + " Alts";
            {}
        } else {
            string3 = this.altsList.accounts.size() + " Search Results";
        }
        Fonts.font35.drawCenteredString(string3, (float)this.representedScreen.getWidth() / 2.0f, 18.0f, 0xFFFFFF);
        Fonts.font35.drawCenteredString(this.status, (float)this.representedScreen.getWidth() / 2.0f, 32.0f, 0xFFFFFF);
        StringBuilder stringBuilder = new StringBuilder().append("\u00a77User: \u00a7a");
        if (MCLeaks.isAltActive()) {
            string2 = MCLeaks.getSession().getUsername();
            {}
        } else {
            string2 = mc.getSession().getUsername();
        }
        Fonts.font35.drawStringWithShadow(stringBuilder.append(string2).toString(), 6, 6, 0xFFFFFF);
        StringBuilder stringBuilder2 = new StringBuilder().append("\u00a77Type: \u00a7a");
        if (altService.getCurrentService() == AltService.EnumAltService.THEALTENING) {
            string = "TheAltening";
            {}
        } else if (MCLeaks.isAltActive()) {
            string = "MCLeaks";
            {}
        } else if (UserUtils.INSTANCE.isValidTokenOffline(mc.getSession().getToken())) {
            string = "Premium";
            {}
        } else {
            string = "Cracked";
        }
        Fonts.font35.drawStringWithShadow(stringBuilder2.append(string).toString(), 6, 15, 0xFFFFFF);
        this.searchField.drawTextBox();
        if (this.searchField.getText().isEmpty() && !this.searchField.isFocused()) {
            Fonts.font40.drawStringWithShadow("\u00a77Search...", this.searchField.getXPosition() + 4, 17, 0xFFFFFF);
        }
        super.drawScreen(n, n2, f);
    }

    @Override
    public void actionPerformed(IGuiButton iGuiButton) throws IOException {
        if (!iGuiButton.getEnabled()) {
            return;
        }
        switch (iGuiButton.getId()) {
            case 0: {
                mc.displayGuiScreen(this.prevGui);
                if ("  ".length() > -" ".length()) break;
                return;
            }
            case 1: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiAdd(this)));
                if (-"   ".length() < 0) break;
                return;
            }
            case 2: {
                if (this.altsList.getSelectedSlot() != -1 && this.altsList.getSelectedSlot() < this.altsList.getSize()) {
                    LiquidBounce.fileManager.accountsConfig.removeAccount((MinecraftAccount)this.altsList.accounts.get(this.altsList.getSelectedSlot()));
                    LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.accountsConfig);
                    this.status = "\u00a7aThe account has been removed.";
                    this.altsList.updateAccounts(this.searchField.getText());
                    if (null == null) break;
                    return;
                }
                this.status = "\u00a7cSelect an account.";
                if (null == null) break;
                return;
            }
            case 3: {
                if (this.altsList.getSelectedSlot() != -1 && this.altsList.getSelectedSlot() < this.altsList.getSize()) {
                    this.loginButton.setEnabled(false);
                    this.randomButton.setEnabled(false);
                    Thread thread2 = new Thread(() -> {
                        MinecraftAccount minecraftAccount = (MinecraftAccount)this.altsList.accounts.get(this.altsList.getSelectedSlot());
                        this.status = "\u00a7aLogging in...";
                        this.status = GuiAltManager.login(minecraftAccount);
                        this.loginButton.setEnabled(true);
                        this.randomButton.setEnabled(true);
                    }, "AltLogin");
                    thread2.start();
                    if (" ".length() <= 4) break;
                    return;
                }
                this.status = "\u00a7cSelect an account.";
                if (0 != 4) break;
                return;
            }
            case 4: {
                if (this.altsList.accounts.size() <= 0) {
                    this.status = "\u00a7cThe list is empty.";
                    return;
                }
                int n = new Random().nextInt(this.altsList.accounts.size());
                if (n < this.altsList.getSize()) {
                    this.altsList.selectedSlot = n;
                }
                this.loginButton.setEnabled(false);
                this.randomButton.setEnabled(false);
                Thread thread3 = new Thread(() -> {
                    MinecraftAccount minecraftAccount = (MinecraftAccount)this.altsList.accounts.get(n);
                    this.status = "\u00a7aLogging in...";
                    this.status = GuiAltManager.login(minecraftAccount);
                    this.loginButton.setEnabled(true);
                    this.randomButton.setEnabled(true);
                }, "AltLogin");
                thread3.start();
                if (-" ".length() <= "  ".length()) break;
                return;
            }
            case 5: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiMCLeaks(this)));
                if (-"  ".length() <= 0) break;
                return;
            }
            case 6: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiDirectLogin(this)));
                if ((0xF & (0xF ^ -" ".length())) == 0) break;
                return;
            }
            case 7: {
                String string;
                File file = MiscUtils.openFileChooser();
                if (file == null) {
                    return;
                }
                FileReader fileReader = new FileReader(file);
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while ((string = bufferedReader.readLine()) != null) {
                    String[] stringArray = string.split(":", 2);
                    if (!LiquidBounce.fileManager.accountsConfig.accountExists(stringArray[0])) {
                        if (stringArray.length > 1) {
                            LiquidBounce.fileManager.accountsConfig.addAccount(stringArray[0], stringArray[1]);
                            {}
                        } else {
                            LiquidBounce.fileManager.accountsConfig.addAccount(stringArray[0]);
                        }
                    }
                    if ("   ".length() >= 0) continue;
                    return;
                }
                fileReader.close();
                bufferedReader.close();
                this.altsList.updateAccounts(this.searchField.getText());
                LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.accountsConfig);
                this.status = "\u00a7aThe accounts were imported successfully.";
                if (" ".length() > -" ".length()) break;
                return;
            }
            case 8: {
                if (this.altsList.getSelectedSlot() != -1 && this.altsList.getSelectedSlot() < this.altsList.getSize()) {
                    MinecraftAccount minecraftAccount = (MinecraftAccount)this.altsList.accounts.get(this.altsList.getSelectedSlot());
                    if (minecraftAccount == null) {
                        if (-" ".length() == -" ".length()) break;
                        return;
                    }
                    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(minecraftAccount.getName() + ":" + minecraftAccount.getPassword()), null);
                    this.status = "\u00a7aCopied account into your clipboard.";
                    if ((0x2D & (0x2D ^ -" ".length())) < " ".length()) break;
                    return;
                }
                this.status = "\u00a7cSelect an account.";
                if ((0x53 & (0x53 ^ -" ".length())) == (0x51 & (0x51 ^ -" ".length()))) break;
                return;
            }
            case 88: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiChangeName(this)));
                if (4 > -" ".length()) break;
                return;
            }
            case 9: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiTheAltening(this)));
                if (" ".length() == " ".length()) break;
                return;
            }
            case 10: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiSessionLogin(this)));
                if (0 <= 0) break;
                return;
            }
            case 11: {
                mc.displayGuiScreen(classProvider.wrapGuiScreen(new GuiDonatorCape(this)));
                if (-"   ".length() < 0) break;
                return;
            }
            case 12: {
                if (LiquidBounce.fileManager.accountsConfig.getAccounts().size() == 0) {
                    this.status = "\u00a7cThe list is empty.";
                    return;
                }
                File file = MiscUtils.saveFileChooser();
                if (file == null || file.isDirectory()) {
                    return;
                }
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    for (MinecraftAccount minecraftAccount : LiquidBounce.fileManager.accountsConfig.getAccounts()) {
                        if (minecraftAccount.isCracked()) {
                            fileWriter.write(minecraftAccount.getName() + "\r\n");
                            {}
                        } else {
                            fileWriter.write(minecraftAccount.getName() + ":" + minecraftAccount.getPassword() + "\r\n");
                        }
                        if (" ".length() != 0) continue;
                        return;
                    }
                    fileWriter.flush();
                    fileWriter.close();
                    JOptionPane.showMessageDialog(null, "Exported successfully!", "AltManager", 1);
                    if (" ".length() != 4) break;
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    MiscUtils.showErrorPopup("Error", "Exception class: " + exception.getClass().getName() + "\nMessage: " + exception.getMessage());
                }
            }
        }
    }

    @Override
    public void keyTyped(char c, int n) throws IOException {
        if (this.searchField.isFocused()) {
            this.searchField.textboxKeyTyped(c, n);
            this.altsList.updateAccounts(this.searchField.getText());
        }
        switch (n) {
            case 1: {
                mc.displayGuiScreen(this.prevGui);
                return;
            }
            case 200: {
                int n2 = this.altsList.getSelectedSlot() - 1;
                if (n2 < 0) {
                    n2 = 0;
                }
                this.altsList.elementClicked(n2, false, 0, 0);
                if (null == null) break;
                return;
            }
            case 208: {
                int n3 = this.altsList.getSelectedSlot() + 1;
                if (n3 >= this.altsList.getSize()) {
                    n3 = this.altsList.getSize() - 1;
                }
                this.altsList.elementClicked(n3, false, 0, 0);
                if ("  ".length() > 0) break;
                return;
            }
            case 28: {
                this.altsList.elementClicked(this.altsList.getSelectedSlot(), true, 0, 0);
                if (0 <= 0) break;
                return;
            }
            case 209: {
                this.altsList.represented.scrollBy(this.representedScreen.getHeight() - 100);
                if (null == null) break;
                return;
            }
            case 201: {
                this.altsList.represented.scrollBy(-this.representedScreen.getHeight() + 100);
                return;
            }
        }
        this.representedScreen.superKeyTyped(c, n);
    }

    @Override
    public void handleMouseInput() throws IOException {
        this.representedScreen.superHandleMouseInput();
        this.altsList.represented.handleMouseInput();
    }

    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        this.searchField.mouseClicked(n, n2, n3);
        this.representedScreen.superMouseClicked(n, n2, n3);
    }

    @Override
    public void updateScreen() {
        this.searchField.updateCursorCounter();
    }

    private class GuiList
    extends WrappedGuiSlot {
        public List<MinecraftAccount> accounts;
        public int selectedSlot;

        public GuiList(IGuiScreen iGuiScreen) {
            super(MinecraftInstance.mc, iGuiScreen.getWidth(), iGuiScreen.getHeight(), 40, iGuiScreen.getHeight() - 40, 30);
            this.updateAccounts(null);
        }

        public void updateAccounts(String string) {
            if (string == null || string.isEmpty()) {
                this.accounts = LiquidBounce.fileManager.accountsConfig.getAccounts();
                return;
            }
            string = string.toLowerCase();
            this.accounts = new ArrayList<MinecraftAccount>();
            for (MinecraftAccount minecraftAccount : LiquidBounce.fileManager.accountsConfig.getAccounts()) {
                if (minecraftAccount.getName() != null && minecraftAccount.getName().toLowerCase().contains(string) || minecraftAccount.getAccountName() != null && minecraftAccount.getAccountName().toLowerCase().contains(string)) {
                    this.accounts.add(minecraftAccount);
                }
                if (null == null) continue;
                return;
            }
        }

        @Override
        public boolean isSelected(int n) {
            boolean bl;
            if (this.selectedSlot == n) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            return bl;
        }

        public int getSelectedSlot() {
            if (this.selectedSlot > this.accounts.size()) {
                this.selectedSlot = -1;
            }
            return this.selectedSlot;
        }

        public void setSelectedSlot(int n) {
            this.selectedSlot = n;
        }

        @Override
        public int getSize() {
            return this.accounts.size();
        }

        @Override
        public void elementClicked(int n, boolean bl, int n2, int n3) {
            this.selectedSlot = n;
            if (bl) {
                if (GuiAltManager.this.altsList.getSelectedSlot() != -1 && GuiAltManager.this.altsList.getSelectedSlot() < GuiAltManager.this.altsList.getSize() && GuiAltManager.this.loginButton.getEnabled()) {
                    GuiAltManager.this.loginButton.setEnabled(false);
                    GuiAltManager.this.randomButton.setEnabled(false);
                    new Thread(() -> {
                        MinecraftAccount minecraftAccount = this.accounts.get(GuiAltManager.this.altsList.getSelectedSlot());
                        GuiAltManager.this.status = "\u00a7aLogging in...";
                        GuiAltManager.this.status = "\u00a7c" + GuiAltManager.login(minecraftAccount);
                        GuiAltManager.this.loginButton.setEnabled(true);
                        GuiAltManager.this.randomButton.setEnabled(true);
                    }, "AltManagerLogin").start();
                    {}
                } else {
                    GuiAltManager.this.status = "\u00a7cSelect an account.";
                }
            }
        }

        @Override
        public void drawSlot(int n, int n2, int n3, int n4, int n5, int n6) {
            int n7;
            String string;
            String string2;
            MinecraftAccount minecraftAccount = this.accounts.get(n);
            if (minecraftAccount.getAccountName() == null) {
                string2 = minecraftAccount.getName();
                {}
            } else {
                string2 = minecraftAccount.getAccountName();
            }
            Fonts.font40.drawCenteredString(string2, GuiAltManager.this.representedScreen.getWidth() / 2, n3 + 2, Color.WHITE.getRGB(), true);
            if (minecraftAccount.isCracked()) {
                string = "Cracked";
                {}
            } else if (minecraftAccount.getAccountName() == null) {
                string = "Premium";
                {}
            } else {
                string = minecraftAccount.getName();
            }
            float f = GuiAltManager.this.representedScreen.getWidth() / 2;
            float f2 = n3 + 15;
            if (minecraftAccount.isCracked()) {
                n7 = Color.GRAY.getRGB();
                {}
            } else if (minecraftAccount.getAccountName() == null) {
                n7 = Color.GREEN.getRGB();
                {}
            } else {
                n7 = Color.LIGHT_GRAY.getRGB();
            }
            Fonts.font40.drawCenteredString(string, f, f2, n7, true);
        }

        @Override
        public void drawBackground() {
        }
    }
}

