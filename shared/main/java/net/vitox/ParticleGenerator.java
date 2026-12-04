/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.vitox;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.ccbluex.liquidbounce.recovered.custom.variant1.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.vitox.Particle;

@SideOnly(value=Side.CLIENT)
public class ParticleGenerator {
    public final List<Particle> particles = new ArrayList<Particle>();
    public final int amount;
    public int prevWidth;
    public int prevHeight;

    public ParticleGenerator(int n) {
        this.amount = n;
    }

    public void draw(int n, int n2) {
        if (this.particles.isEmpty() || this.prevWidth != Minecraft.func_71410_x().field_71443_c || this.prevHeight != Minecraft.func_71410_x().field_71440_d) {
            this.particles.clear();
            this.create();
        }
        this.prevWidth = Minecraft.func_71410_x().field_71443_c;
        this.prevHeight = Minecraft.func_71410_x().field_71440_d;
        for (Particle particle : this.particles) {
            boolean bl;
            boolean bl2;
            particle.fall();
            particle.interpolation();
            int n3 = 50;
            if (ParticleGenerator.HlchYLXpHfHgBYWq(n, particle.x - (float)n3) >= 0 && ParticleGenerator.HlchYLXpHfHgBYWq(n2, particle.y - (float)n3) >= 0 && ParticleGenerator.CgXOmmazPBEkuYPqLX(n, particle.x + (float)n3) <= 0 && ParticleGenerator.CgXOmmazPBEkuYPqLX(n2, particle.y + (float)n3) <= 0) {
                bl2 = true;
                {}
            } else {
                bl2 = false;
            }
            if (bl = bl2) {
                this.particles.stream().filter(particle2 -> {
                    boolean bl$lambdaLocal;
                    if (ParticleGenerator.meauwbxMvpQzhSt(particle2.getX(), particle.getX()) > 0 && ParticleGenerator.cKSdyLwYwbVwS(particle2.getX() - particle.getX(), n3) < 0 && ParticleGenerator.cKSdyLwYwbVwS(particle.getX() - particle2.getX(), n3) < 0 && (ParticleGenerator.meauwbxMvpQzhSt(particle2.getY(), particle.getY()) > 0 && ParticleGenerator.cKSdyLwYwbVwS(particle2.getY() - particle.getY(), n3) < 0 || ParticleGenerator.meauwbxMvpQzhSt(particle.getY(), particle2.getY()) > 0 && ParticleGenerator.cKSdyLwYwbVwS(particle.getY() - particle2.getY(), n3) < 0)) {
                        bl$lambdaLocal = true;
                        {}
                    } else {
                        bl$lambdaLocal = false;
                    }
                    return bl$lambdaLocal;
                }).forEach(particle2 -> particle.connect(particle2.getX(), particle2.getY()));
            }
            RenderUtils.drawCircle(particle.getX(), particle.getY(), particle.size, -1);
            if ((0x58 & (0x58 ^ -" ".length())) >= (0x2E & (0x2E ^ -" ".length()))) continue;
            return;
        }
    }

    public void create() {
        Random random = new Random();
        for (int i = 0; i < this.amount; ++i) {
            this.particles.add(new Particle(random.nextInt(Minecraft.func_71410_x().field_71443_c), random.nextInt(Minecraft.func_71410_x().field_71440_d)));
            if (0 == 0) continue;
            return;
        }
    }

    private static int HlchYLXpHfHgBYWq(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int CgXOmmazPBEkuYPqLX(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int meauwbxMvpQzhSt(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int cKSdyLwYwbVwS(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

