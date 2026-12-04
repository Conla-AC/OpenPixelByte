/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.ui.client.clickgui.style.styles.LiquidBounceStyle;
import net.ccbluex.liquidbounce.ui.client.clickgui.style.styles.NullStyle;
import net.ccbluex.liquidbounce.ui.client.clickgui.style.styles.SlowlyStyle;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;

@ModuleInfo(name="ClickGUI", description="Opens the ClickGUI.", category=ModuleCategory.RENDER, keyBind=54, canEnable=false)
public class ClickGUI
extends Module {
    public final ListValue styleValue = new ListValue("Style", new String[]{"New", "LiquidBounce", "Null", "Slowly"}, "Null"){

        @Override
        public void onChanged(String string, String string2) {
            ClickGUI.this.updateStyle();
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((String)object, (String)object2);
        }
    };
    public final FloatValue scaleValue = new FloatValue("Scale", 1.0f, 0.7f, 2.0f);
    public final IntegerValue maxElementsValue = new IntegerValue("MaxElements", 15, 1, 20);
    public static final IntegerValue colorRedValue = new IntegerValue("R", 0, 0, 255);
    public static final IntegerValue colorGreenValue = new IntegerValue("G", 160, 0, 255);
    public static final IntegerValue colorBlueValue = new IntegerValue("B", 255, 0, 255);
    public static final BoolValue colorRainbow = new BoolValue("Rainbow", false);
    public final ListValue backgroundValue = new ListValue("Background", new String[]{"Default", "None"}, "Default");
    public final ListValue animationValue = new ListValue("Animation", new String[]{"Azura", "Slide", "SlideBounce", "Zoom", "ZoomBounce", "None"}, "Azura");

    public static Color generateColor() {
        Color color;
        if (((Boolean)colorRainbow.get()).booleanValue()) {
            color = ColorUtils.rainbow();
            {}
        } else {
            color = new Color((Integer)colorRedValue.get(), (Integer)colorGreenValue.get(), (Integer)colorBlueValue.get());
        }
        return color;
    }

    @Override
    public void onEnable() {
        this.updateStyle();
        mc.displayGuiScreen(classProvider.wrapGuiScreen(LiquidBounce.clickGui));
    }

    public void updateStyle() {
        String string = ((String)this.styleValue.get()).toLowerCase();
        int n = -1;
        switch (string) {
            case "new": {
                
                n = 0;
                {break;}
                
            }
            case "liquidbounce": {
                
                n = 1;
                {break;}
                
            }
            case "null": {
                
                n = 2;
                {break;}
                
            }
            case "slowly": {
                
                n = 3;
            }
        }
        switch (n) {
            case 0: {
                if (null == null) break;
                return;
            }
            case 1: {
                LiquidBounce.clickGui.style = new LiquidBounceStyle();
                if (-5 < 0) break;
                return;
            }
            case 2: {
                LiquidBounce.clickGui.style = new NullStyle();
                if (null == null) break;
                return;
            }
            case 3: {
                LiquidBounce.clickGui.style = new SlowlyStyle();
            }
        }
    }

    @EventTarget(ignoreCondition=true)
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (classProvider.isSPacketCloseWindow(iPacket) && classProvider.isClickGui(mc.getCurrentScreen())) {
            packetEvent.cancelEvent();
        }
    }
}

