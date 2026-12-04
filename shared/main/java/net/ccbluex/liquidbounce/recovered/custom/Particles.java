/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.recovered.custom;

import net.ccbluex.liquidbounce.recovered.custom.Location;

public class Particles {
    public int ticks;
    public Location location;
    public String text;

    public Particles(Location location, String string) {
        this.location = location;
        this.text = string;
        this.ticks = 1;
    }
}

