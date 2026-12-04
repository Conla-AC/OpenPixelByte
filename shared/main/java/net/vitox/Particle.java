/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.vitox;

import java.util.Random;
import net.ccbluex.liquidbounce.recovered.custom.variant1.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public class Particle {
    public float x;
    public float y;
    public final float size;
    public final float ySpeed = new Random().nextInt(5);
    public final float xSpeed = new Random().nextInt(5);
    public int height;
    public int width;

    public Particle(int n, int n2) {
        this.x = n;
        this.y = n2;
        this.size = this.genRandom();
    }

    public float lint1(float f) {
        return 1.02f * (1.0f - f) + 1.0f * f;
    }

    public float lint2(float f) {
        return 1.02f + f * -0.01999998f;
    }

    public void connect(float f, float f2) {
        RenderUtils.connectPoints(this.getX(), this.getY(), f, f2);
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int n) {
        this.height = n;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int n) {
        this.width = n;
    }

    public float getX() {
        return this.x;
    }

    public void setX(int n) {
        this.x = n;
    }

    public float getY() {
        return this.y;
    }

    public void setY(int n) {
        this.y = n;
    }

    public void interpolation() {
        for (int i = 0; i <= 64; ++i) {
            float f;
            float f2 = (float)i / 64.0f;
            float f3 = this.lint1(f2);
            if (Particle.JPpNufpQqwzv(f3, f = this.lint2(f2)) == 0) continue;
            this.y -= f2;
            this.x -= f2;
            if (-" ".length() < 0) continue;
            return;
        }
    }

    public void fall() {
        Minecraft minecraft = Minecraft.func_71410_x();
        ScaledResolution scaledResolution = new ScaledResolution(minecraft);
        this.y += this.ySpeed;
        this.x += this.xSpeed;
        if (Particle.XefPArFtjYNShGbTm(this.y, minecraft.field_71440_d) > 0) {
            this.y = 1.0f;
        }
        if (Particle.XefPArFtjYNShGbTm(this.x, minecraft.field_71443_c) > 0) {
            this.x = 1.0f;
        }
        if (Particle.kHfeqsNkkvNZQlFac(this.x, 1.0f) < 0) {
            this.x = scaledResolution.func_78326_a();
        }
        if (Particle.kHfeqsNkkvNZQlFac(this.y, 1.0f) < 0) {
            this.y = scaledResolution.func_78328_b();
        }
    }

    public float genRandom() {
        return (float)((double)0.3f + Math.random() * (double)1.3f);
    }

    private static int JPpNufpQqwzv(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int XefPArFtjYNShGbTm(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int kHfeqsNkkvNZQlFac(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

