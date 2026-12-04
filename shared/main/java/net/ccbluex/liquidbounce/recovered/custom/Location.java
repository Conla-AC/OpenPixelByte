/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 */
package net.ccbluex.liquidbounce.recovered.custom;

import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.minecraft.entity.EntityLivingBase;

public class Location {
    public double x;
    public double y;
    public double z;
    public float yaw;
    public float pitch;

    public Location(double d, double d2, double d3, float f, float f2) {
        this.x = d;
        this.y = d2;
        this.z = d3;
        this.yaw = f;
        this.pitch = f2;
    }

    public Location(double d, double d2, double d3) {
        this.x = d;
        this.y = d2;
        this.z = d3;
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }

    public Location(WBlockPos wBlockPos) {
        this.x = wBlockPos.getX();
        this.y = wBlockPos.getY();
        this.z = wBlockPos.getZ();
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }

    public Location(int n, int n2, int n3) {
        this.x = n;
        this.y = n2;
        this.z = n3;
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }

    public Location(EntityLivingBase entityLivingBase) {
        this.x = entityLivingBase.field_70165_t;
        this.y = entityLivingBase.field_70163_u;
        this.z = entityLivingBase.field_70161_v;
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }

    public Location add(int n, int n2, int n3) {
        this.x += (double)n;
        this.y += (double)n2;
        this.z += (double)n3;
        return this;
    }

    public Location add(double d, double d2, double d3) {
        this.x += d;
        this.y += d2;
        this.z += d3;
        return this;
    }

    public double getX() {
        return this.x;
    }

    public Location setX(double d) {
        this.x = d;
        return this;
    }

    public double getY() {
        return this.y;
    }

    public Location setY(double d) {
        this.y = d;
        return this;
    }

    public double getZ() {
        return this.z;
    }

    public Location setZ(double d) {
        this.z = d;
        return this;
    }

    public float getYaw() {
        return this.yaw;
    }

    public Location setYaw(float f) {
        this.yaw = f;
        return this;
    }

    public float getPitch() {
        return this.pitch;
    }

    public Location setPitch(float f) {
        this.pitch = f;
        return this;
    }

    public double distanceTo(Location location) {
        double d = location.x - this.x;
        double d2 = location.z - this.z;
        double d3 = location.y - this.y;
        return Math.sqrt(d * d + d3 * d3 + d2 * d2);
    }
}

