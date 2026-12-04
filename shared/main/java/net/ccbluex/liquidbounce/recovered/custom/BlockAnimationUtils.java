/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.util.EnumHandSide
 */
package net.ccbluex.liquidbounce.recovered.custom;

import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumHandSide;

public class BlockAnimationUtils
extends MinecraftInstance {
    public static Boolean thePlayerisBlocking = false;

    public static void doOld(EnumHandSide enumHandSide, float f, float f2) {
        int n;
        if (enumHandSide == EnumHandSide.RIGHT) {
            n = 1;
            {}
        } else {
            n = -1;
        }
        int n2 = n;
        GlStateManager.func_179137_b((double)((double)n2 * 0.56), (double)(-0.52 + (double)f * -0.6), -0.72);
        GlStateManager.func_179137_b((double)((double)n2 * -0.1414214), 0.08, 0.1414214);
        GlStateManager.func_179114_b(-102.25f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float)((float)n2 * 13.365f), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float)((float)n2 * 78.05f), 0.0f, 0.0f, 1.0f);
        double d = Math.sin((double)(f2 * f2) * Math.PI);
        double d2 = Math.sin(Math.sqrt(f2) * Math.PI);
        GlStateManager.func_179114_b((float)((float)(d * -20.0)), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float)((float)(d2 * -20.0)), 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float)((float)(d2 * -80.0)), 1.0f, 0.0f, 0.0f);
    }
}

