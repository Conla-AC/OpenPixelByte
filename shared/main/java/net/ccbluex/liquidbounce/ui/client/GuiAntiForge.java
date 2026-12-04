/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.ui.client;

import java.io.IOException;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.special.AntiForge;
import net.ccbluex.liquidbounce.ui.font.Fonts;

public class GuiAntiForge
extends WrappedGuiScreen {
    public final IGuiScreen prevGui;
    public IGuiButton enabledButton;
    public IGuiButton fmlButton;
    public IGuiButton proxyButton;
    public IGuiButton payloadButton;

    public GuiAntiForge(IGuiScreen iGuiScreen) {
        this.prevGui = iGuiScreen;
    }

    @Override
    public void initGui() {
        String string;
        String string2;
        String string3;
        String string4;
        List<IGuiButton> list = this.representedScreen.getButtonList();
        int n = this.representedScreen.getWidth() / 2 - 100;
        int n2 = this.representedScreen.getHeight() / 4 + 35;
        StringBuilder stringBuilder = new StringBuilder().append("Enabled (");
        if (AntiForge.enabled) {
            string4 = "On";
            {}
        } else {
            string4 = "Off";
        }
        this.enabledButton = classProvider.createGuiButton(1, n, n2, stringBuilder.append(string4).append(")").toString());
        list.add(this.enabledButton);
        List<IGuiButton> list2 = this.representedScreen.getButtonList();
        int n3 = this.representedScreen.getWidth() / 2 - 100;
        int n4 = this.representedScreen.getHeight() / 4 + 50 + 25;
        StringBuilder stringBuilder2 = new StringBuilder().append("Block FML (");
        if (AntiForge.blockFML) {
            string3 = "On";
            {}
        } else {
            string3 = "Off";
        }
        this.fmlButton = classProvider.createGuiButton(2, n3, n4, stringBuilder2.append(string3).append(")").toString());
        list2.add(this.fmlButton);
        List<IGuiButton> list3 = this.representedScreen.getButtonList();
        int n5 = this.representedScreen.getWidth() / 2 - 100;
        int n6 = this.representedScreen.getHeight() / 4 + 50 + 50;
        StringBuilder stringBuilder3 = new StringBuilder().append("Block FML Proxy Packet (");
        if (AntiForge.blockProxyPacket) {
            string2 = "On";
            {}
        } else {
            string2 = "Off";
        }
        this.proxyButton = classProvider.createGuiButton(3, n5, n6, stringBuilder3.append(string2).append(")").toString());
        list3.add(this.proxyButton);
        List<IGuiButton> list4 = this.representedScreen.getButtonList();
        int n7 = this.representedScreen.getWidth() / 2 - 100;
        int n8 = this.representedScreen.getHeight() / 4 + 50 + 75;
        StringBuilder stringBuilder4 = new StringBuilder().append("Block Payload Packets (");
        if (AntiForge.blockPayloadPackets) {
            string = "On";
            {}
        } else {
            string = "Off";
        }
        this.payloadButton = classProvider.createGuiButton(4, n7, n8, stringBuilder4.append(string).append(")").toString());
        list4.add(this.payloadButton);
        this.representedScreen.getButtonList().add(classProvider.createGuiButton(0, this.representedScreen.getWidth() / 2 - 100, this.representedScreen.getHeight() / 4 + 55 + 100 + 5, "Back"));
    }

    @Override
    public void actionPerformed(IGuiButton iGuiButton) {
        switch (iGuiButton.getId()) {
            case 1: {
                String string;
                boolean bl;
                if (!AntiForge.enabled) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                AntiForge.enabled = bl;
                StringBuilder stringBuilder = new StringBuilder().append("Enabled (");
                if (AntiForge.enabled) {
                    string = "On";
                    {}
                } else {
                    string = "Off";
                }
                this.enabledButton.setDisplayString(stringBuilder.append(string).append(")").toString());
                LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.valuesConfig);
                if ((0x61 & (0x61 ^ -" ".length())) <= "  ".length()) break;
                return;
            }
            case 2: {
                String string;
                boolean bl;
                if (!AntiForge.blockFML) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                AntiForge.blockFML = bl;
                StringBuilder stringBuilder = new StringBuilder().append("Block FML (");
                if (AntiForge.blockFML) {
                    string = "On";
                    {}
                } else {
                    string = "Off";
                }
                this.fmlButton.setDisplayString(stringBuilder.append(string).append(")").toString());
                LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.valuesConfig);
                if (-"   ".length() < 0) break;
                return;
            }
            case 3: {
                String string;
                boolean bl;
                if (!AntiForge.blockProxyPacket) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                AntiForge.blockProxyPacket = bl;
                StringBuilder stringBuilder = new StringBuilder().append("Block FML Proxy Packet (");
                if (AntiForge.blockProxyPacket) {
                    string = "On";
                    {}
                } else {
                    string = "Off";
                }
                this.proxyButton.setDisplayString(stringBuilder.append(string).append(")").toString());
                LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.valuesConfig);
                if (null == null) break;
                return;
            }
            case 4: {
                String string;
                boolean bl;
                if (!AntiForge.blockPayloadPackets) {
                    bl = true;
                    {}
                } else {
                    bl = false;
                }
                AntiForge.blockPayloadPackets = bl;
                StringBuilder stringBuilder = new StringBuilder().append("Block Payload Packets (");
                if (AntiForge.blockPayloadPackets) {
                    string = "On";
                    {}
                } else {
                    string = "Off";
                }
                this.payloadButton.setDisplayString(stringBuilder.append(string).append(")").toString());
                LiquidBounce.fileManager.saveConfig(LiquidBounce.fileManager.valuesConfig);
                if (0 < "  ".length()) break;
                return;
            }
            case 0: {
                mc.displayGuiScreen(this.prevGui);
            }
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        this.representedScreen.drawBackground(0);
        Fonts.fontBold180.drawCenteredString("AntiForge", (int)((float)this.representedScreen.getWidth() / 2.0f), (int)((float)this.representedScreen.getHeight() / 8.0f + 5.0f), 4673984, true);
        super.drawScreen(n, n2, f);
    }

    @Override
    public void keyTyped(char c, int n) throws IOException {
        if (1 == n) {
            mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(c, n);
    }
}

