/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package net.ccbluex.liquidbounce.ui.client.tools;

import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.TabUtils;
import net.ccbluex.liquidbounce.utils.misc.MiscUtils;
import org.lwjgl.input.Keyboard;

public class GuiPortScanner
extends WrappedGuiScreen {
    public final IGuiScreen prevGui;
    public final List<Integer> ports = new ArrayList<Integer>();
    public IGuiTextField hostField;
    public IGuiTextField minPortField;
    public IGuiTextField maxPortField;
    public IGuiTextField threadsField;
    public IGuiButton buttonToggle;
    public boolean running;
    public String status = "\u00a77Waiting...";
    public String host;
    public int currentPort;
    public int maxPort;
    public int minPort;
    public int checkedPort;

    public GuiPortScanner(IGuiScreen iGuiScreen) {
        this.prevGui = iGuiScreen;
    }

    @Override
    public void initGui() {
        String string;
        Keyboard.enableRepeatEvents((boolean)true);
        this.hostField = classProvider.createGuiTextField(0, Fonts.font40, this.representedScreen.getWidth() / 2 - 100, 60, 200, 20);
        this.hostField.setFocused(true);
        this.hostField.setMaxStringLength(Integer.MAX_VALUE);
        this.hostField.setText("localhost");
        this.minPortField = classProvider.createGuiTextField(1, Fonts.font40, this.representedScreen.getWidth() / 2 - 100, 90, 90, 20);
        this.minPortField.setMaxStringLength(5);
        this.minPortField.setText(String.valueOf(1));
        this.maxPortField = classProvider.createGuiTextField(2, Fonts.font40, this.representedScreen.getWidth() / 2 + 10, 90, 90, 20);
        this.maxPortField.setMaxStringLength(5);
        this.maxPortField.setText(String.valueOf(65535));
        this.threadsField = classProvider.createGuiTextField(3, Fonts.font40, this.representedScreen.getWidth() / 2 - 100, 120, 200, 20);
        this.threadsField.setMaxStringLength(Integer.MAX_VALUE);
        this.threadsField.setText(String.valueOf(500));
        List<IGuiButton> list = this.representedScreen.getButtonList();
        int n = this.representedScreen.getWidth() / 2 - 100;
        int n2 = this.representedScreen.getHeight() / 4 + 95;
        if (this.running) {
            string = "Stop";
            {}
        } else {
            string = "Start";
        }
        this.buttonToggle = classProvider.createGuiButton(1, n, n2, string);
        list.add(this.buttonToggle);
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(0, this.representedScreen.getWidth() / 2 - 100, this.representedScreen.getHeight() / 4 + 120, "Back"));
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(2, this.representedScreen.getWidth() / 2 - 100, this.representedScreen.getHeight() / 4 + 155, "Export"));
        super.initGui();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        String string;
        String string2;
        this.representedScreen.drawBackground(0);
        Fonts.font40.drawCenteredString("Port Scanner", (float)this.representedScreen.getWidth() / 2.0f, 34.0f, 0xFFFFFF);
        if (this.running) {
            string2 = "\u00a77" + this.checkedPort + " \u00a78/ \u00a77" + this.maxPort;
            {}
        } else if (this.status == null) {
            string2 = "";
            {}
        } else {
            string2 = this.status;
        }
        Fonts.font35.drawCenteredString(string2, (float)this.representedScreen.getWidth() / 2.0f, (float)this.representedScreen.getHeight() / 4.0f + 80.0f, 0xFFFFFF);
        if (this.running) {
            string = "Stop";
            {}
        } else {
            string = "Start";
        }
        this.buttonToggle.setDisplayString(string);
        this.hostField.drawTextBox();
        this.minPortField.drawTextBox();
        this.maxPortField.drawTextBox();
        this.threadsField.drawTextBox();
        Fonts.font40.drawString("\u00a7c\u00a7lPorts:", 2, 2, Color.WHITE.hashCode());
        List<Integer> list = this.ports;
        synchronized (list) {
            int n3 = 12;
            for (Integer n4 : this.ports) {
                Fonts.font35.drawString(String.valueOf(n4), 2, n3, Color.WHITE.hashCode());
                n3 += Fonts.font35.getFontHeight();
                if (0 == 0) continue;
                return;
            }
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl42 : MonitorExitStatement: MONITOREXIT : var4_4
            {}
        }
        super.drawScreen(n, n2, f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void actionPerformed(IGuiButton iGuiButton) throws IOException {
        switch (iGuiButton.getId()) {
            case 0: {
                mc.displayGuiScreen(this.prevGui);
                if (4 > "   ".length()) break;
                return;
            }
            case 1: {
                String string;
                if (this.running) {
                    this.running = false;
                } else {
                    int n;
                    this.host = this.hostField.getText();
                    if (this.host.isEmpty()) {
                        this.status = "\u00a7cInvalid host";
                        return;
                    }
                    try {
                        this.minPort = Integer.parseInt(this.minPortField.getText());
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.status = "\u00a7cInvalid min port";
                        return;
                    }
                    {}
                    try {
                        this.maxPort = Integer.parseInt(this.maxPortField.getText());
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.status = "\u00a7cInvalid max port";
                        return;
                    }
                    {}
                    try {
                        n = Integer.parseInt(this.threadsField.getText());
                    }
                    catch (NumberFormatException numberFormatException) {
                        this.status = "\u00a7cInvalid threads";
                        return;
                    }
                    this.ports.clear();
                    this.currentPort = this.minPort - 1;
                    this.checkedPort = this.minPort;
                    for (int i = 0; i < n; ++i) {
                        new Thread(() -> {
                            try {
                                while (this.running && this.currentPort < this.maxPort) {
                                    int n$local1 = ++this.currentPort;
                                    try {
                                        Socket socket = new Socket();
                                        socket.connect(new InetSocketAddress(this.host, n$local1), 500);
                                        socket.close();
                                        List<Integer> list = this.ports;
                                        // MONITORENTER : list
                                        if (!this.ports.contains(n$local1)) {
                                            this.ports.add(n$local1);
                                        }
                                        // MONITOREXIT : list
                                        {}
                                        {}
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    if (this.checkedPort < n$local1) {
                                        this.checkedPort = n$local1;
                                    }
                                    if (-"   ".length() <= 0) continue;
                                    return;
                                }
                                this.running = false;
                                this.buttonToggle.setDisplayString("Start");
                                if (0 != " ".length()) return;
                                return;
                            }
                            catch (Exception exception) {
                                this.status = "\u00a7a\u00a7l" + exception.getClass().getSimpleName() + ": \u00a7c" + exception.getMessage();
                            }
                        }).start();
                        if ((0x5B & (0x5B ^ -" ".length())) < 4) continue;
                        return;
                    }
                    this.running = true;
                }
                if (this.running) {
                    string = "Stop";
                    {}
                } else {
                    string = "Start";
                }
                this.buttonToggle.setDisplayString(string);
                if ("  ".length() > 0) break;
                return;
            }
            case 2: {
                File file = MiscUtils.saveFileChooser();
                if (file == null || file.isDirectory()) {
                    return;
                }
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write("Portscan\r\n");
                    fileWriter.write("Host: " + this.host + "\r\n\r\n");
                    fileWriter.write("Ports (" + this.minPort + " - " + this.maxPort + "):\r\n");
                    for (Integer n : this.ports) {
                        fileWriter.write(n + "\r\n");
                    }
                    fileWriter.flush();
                    fileWriter.close();
                    JOptionPane.showMessageDialog(null, "Exported successfully!", "Port Scanner", 1);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    MiscUtils.showErrorPopup("Error", "Exception class: " + exception.getClass().getName() + "\nMessage: " + exception.getMessage());
                }
                break;
            }
        }
        super.actionPerformed(iGuiButton);
    }

    @Override
    public void keyTyped(char c, int n) throws IOException {
        if (1 == n) {
            mc.displayGuiScreen(this.prevGui);
            return;
        }
        if (15 == n) {
            TabUtils.tab(this.hostField, this.minPortField, this.maxPortField);
        }
        if (this.running) {
            return;
        }
        if (this.hostField.isFocused()) {
            this.hostField.textboxKeyTyped(c, n);
        }
        if (this.minPortField.isFocused() && !Character.isLetter(c)) {
            this.minPortField.textboxKeyTyped(c, n);
        }
        if (this.maxPortField.isFocused() && !Character.isLetter(c)) {
            this.maxPortField.textboxKeyTyped(c, n);
        }
        if (this.threadsField.isFocused() && !Character.isLetter(c)) {
            this.threadsField.textboxKeyTyped(c, n);
        }
        super.keyTyped(c, n);
    }

    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        this.hostField.mouseClicked(n, n2, n3);
        this.minPortField.mouseClicked(n, n2, n3);
        this.maxPortField.mouseClicked(n, n2, n3);
        this.threadsField.mouseClicked(n, n2, n3);
        super.mouseClicked(n, n2, n3);
    }

    @Override
    public void updateScreen() {
        this.hostField.updateCursorCounter();
        this.minPortField.updateCursorCounter();
        this.maxPortField.updateCursorCounter();
        this.threadsField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
        this.running = false;
        super.onGuiClosed();
    }
}

