/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

import net.ccbluex.liquidbounce.recovered.custom.AnimationUtil;
import net.ccbluex.liquidbounce.utils.render.AnimationUtils;

public final class Translate {
    public float x;
    public float y;
    public boolean first = false;

    public Translate(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final void interpolate(float f, float f2, double d) {
        if (this.first) {
            this.x = AnimationUtil.animate(f, this.x, d);
            this.y = AnimationUtil.animate(f2, this.y, d);
            {}
        } else {
            this.x = f;
            this.y = f2;
            this.first = true;
        }
    }

    public void translate(float f, float f2) {
        this.x = AnimationUtils.lstransition(this.x, f, 0.0);
        this.y = AnimationUtils.lstransition(this.y, f2, 0.0);
    }

    public void translate(float f, float f2, double d) {
        this.x = AnimationUtils.lstransition(this.x, f, d);
        this.y = AnimationUtils.lstransition(this.y, f2, d);
    }

    public final void interpolate2(float f, float f2, double d) {
        this.x = f;
        this.y = AnimationUtil.animate(f2, this.y, d);
    }

    public float getX() {
        return this.x;
    }

    public void setX(float f) {
        this.x = f;
    }

    public float getY() {
        return this.y;
    }

    public void setY(float f) {
        this.y = f;
    }
}

