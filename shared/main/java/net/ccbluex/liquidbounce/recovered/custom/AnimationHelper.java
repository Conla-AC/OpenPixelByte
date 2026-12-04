/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.value.BoolValue;

public class AnimationHelper {
    public float animationX;
    public int alpha;

    public int getAlpha() {
        return this.alpha;
    }

    public float getAnimationX() {
        return this.animationX;
    }

    public void resetAlpha() {
        this.alpha = 0;
    }

    public AnimationHelper() {
        this.alpha = 0;
    }

    public void updateAlpha(int n) {
        if (this.alpha < 255) {
            this.alpha += n;
        }
    }

    public AnimationHelper(BoolValue boolValue) {
        float f;
        if (((Boolean)boolValue.get()).booleanValue()) {
            f = 5.0f;
            {}
        } else {
            f = -5.0f;
        }
        this.animationX = f;
    }

    public AnimationHelper(Module module) {
        float f;
        if (module.getState()) {
            f = 5.0f;
            {}
        } else {
            f = -5.0f;
        }
        this.animationX = f;
    }
}

