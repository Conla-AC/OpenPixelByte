/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import java.util.Random;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.TextValue;

@ModuleInfo(name="Spammer", description="Spams the chat with a given message.", category=ModuleCategory.MISC)
public class Spammer
extends Module {
    public final IntegerValue maxDelayValue = new IntegerValue("MaxDelay", 1000, 0, 5000){

        @Override
        public void onChanged(Integer n, Integer n2) {
            int n3 = (Integer)Spammer.this.minDelayValue.get();
            if (n3 > n2) {
                this.set(n3);
            }
            Spammer.this.delay = TimeUtils.randomDelay((Integer)Spammer.this.minDelayValue.get(), (Integer)Spammer.this.maxDelayValue.get());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final IntegerValue minDelayValue = new IntegerValue("MinDelay", 500, 0, 5000){

        @Override
        public void onChanged(Integer n, Integer n2) {
            int n3 = (Integer)Spammer.this.maxDelayValue.get();
            if (n3 < n2) {
                this.set(n3);
            }
            Spammer.this.delay = TimeUtils.randomDelay((Integer)Spammer.this.minDelayValue.get(), (Integer)Spammer.this.maxDelayValue.get());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((Integer)object, (Integer)object2);
        }
    };
    public final TextValue messageValue = new TextValue("Message", "PixelByte Client | liquidbounce(.net) | CCBlueX on yt");
    public final BoolValue customValue = new BoolValue("Custom", false);
    public final MSTimer msTimer = new MSTimer();
    public long delay = TimeUtils.randomDelay((Integer)this.minDelayValue.get(), (Integer)this.maxDelayValue.get());

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        if (this.msTimer.hasTimePassed(this.delay)) {
            String string;
            IEntityPlayerSP iEntityPlayerSP = mc.getThePlayer();
            if (((Boolean)this.customValue.get()).booleanValue()) {
                string = this.replace((String)this.messageValue.get());
                {}
            } else {
                string = (String)this.messageValue.get() + " >" + RandomUtils.randomString(5 + new Random().nextInt(5)) + "<";
            }
            iEntityPlayerSP.sendChatMessage(string);
            this.msTimer.reset();
            this.delay = TimeUtils.randomDelay((Integer)this.minDelayValue.get(), (Integer)this.maxDelayValue.get());
        }
    }

    public String replace(String string) {
        Random random = new Random();
        while (string.contains("%f")) {
            string = string.substring(0, string.indexOf("%f")) + random.nextFloat() + string.substring(string.indexOf("%f") + "%f".length());
            if (" ".length() > 0) continue;
            return null;
        }
        while (string.contains("%i")) {
            string = string.substring(0, string.indexOf("%i")) + random.nextInt(10000) + string.substring(string.indexOf("%i") + "%i".length());
            if ("  ".length() > (0x62 & (0x62 ^ -" ".length()))) continue;
            return null;
        }
        while (string.contains("%s")) {
            string = string.substring(0, string.indexOf("%s")) + RandomUtils.randomString(random.nextInt(8) + 1) + string.substring(string.indexOf("%s") + "%s".length());
            if ((0x42 & (0x42 ^ -" ".length())) != "  ".length()) continue;
            return null;
        }
        while (string.contains("%ss")) {
            string = string.substring(0, string.indexOf("%ss")) + RandomUtils.randomString(random.nextInt(4) + 1) + string.substring(string.indexOf("%ss") + "%ss".length());
            if (-" ".length() <= 0) continue;
            return null;
        }
        while (string.contains("%ls")) {
            string = string.substring(0, string.indexOf("%ls")) + RandomUtils.randomString(random.nextInt(15) + 1) + string.substring(string.indexOf("%ls") + "%ls".length());
            if (-" ".length() < 0) continue;
            return null;
        }
        return string;
    }
}

