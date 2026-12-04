/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.ccbluex.liquidbounce.utils.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.vitox.ParticleGenerator;

@SideOnly(value=Side.CLIENT)
public final class ParticleUtils {
    public static final ParticleGenerator particleGenerator = new ParticleGenerator(100);

    public static void drawParticles(int n, int n2) {
        particleGenerator.draw(n, n2);
    }
}

