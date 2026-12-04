/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.Objects;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class SoundPlayer {
    public void playSound(SoundType soundType, float f) {
        new Thread(() -> {
            try {
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(Objects.requireNonNull(this.getClass().getResourceAsStream("/assets/minecraft/liquidbounce/sound/" + soundType.getName()))));
                Clip clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                clip.start();
                FloatControl floatControl = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
                floatControl.setValue(f);
                clip.start();
                {}
            }
            catch (IOException | LineUnavailableException | UnsupportedAudioFileException exception) {
                exception.printStackTrace();
            }
        }).start();
    }

    public static enum SoundType {
        Enter("enter.wav"),
        Notification("notification.wav"),
        Startup("startup.wav"),
        ClickGuiOpen("clickguiopen.wav"),
        Ding("dingsound.wav"),
        HIT2("hit2.wav"),
        HIT3("hit3.wav"),
        WINTERENABLE("enable2.wav"),
        WINTERDISABLE("disable2.wav"),
        PRIDEENABLE("pride_enable.wav"),
        PRIDEDISABLE("pride_disable.wav"),
        SIGMAENABLE("sigma_enable.wav"),
        SIGMAEDISABLE("sigma_disable.wav"),
        SINKAENABLE("sinka_enable.wav"),
        SINKDISABLE("sinka_disable.wav"),
        ENABLE("enable.wav"),
        DISABLE("disable.wav"),
        Crack("cracksound.wav"),
        EDITION("ingame.wav"),
        VICTORY("victory.wav"),
        BACKDOOL("back.wav"),
        SKEET("skeet.wav"),
        NEKO("neko.wav"),
        SPECIAL("spec.wav");

        public final String name;

        private SoundType(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name;
        }
    }
}

