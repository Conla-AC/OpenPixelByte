/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.ResourceLocation
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.recovered.custom.FontDrawer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public abstract class FontLoaders {
    public static FontDrawer C12;
    public static FontDrawer C14;
    public static FontDrawer C16;
    public static FontDrawer C18;
    public static FontDrawer C20;
    public static FontDrawer C22;
    public static FontDrawer C24;
    public static FontDrawer F18;
    public static FontDrawer msFont13;
    public static FontDrawer msFont16;
    public static FontDrawer Check;
    public static List<FontDrawer> fonts;

    public static FontDrawer getFontRender(int n) {
        return fonts.get(n - 10);
    }

    public static void initFonts() {
        Check = new FontDrawer(FontLoaders.getCheck(35), true);
        F18 = new FontDrawer(FontLoaders.getComfortaa(18), true);
        C22 = new FontDrawer(FontLoaders.getComfortaa(22), true);
        C24 = new FontDrawer(FontLoaders.getComfortaa(24), true);
        C20 = new FontDrawer(FontLoaders.getComfortaa(20), true);
        C18 = new FontDrawer(FontLoaders.getComfortaa(18), true);
        C16 = new FontDrawer(FontLoaders.getComfortaa(16), true);
        C14 = new FontDrawer(FontLoaders.getComfortaa(14), true);
        C12 = new FontDrawer(FontLoaders.getComfortaa(12), true);
        msFont16 = new FontDrawer(FontLoaders.getHarmonyOS_Sans_SC_Regular(16), true);
        msFont13 = new FontDrawer(FontLoaders.getHarmonyOS_Sans_SC_Regular(13), true);
        fonts = new ArrayList<FontDrawer>();
    }

    public static Font getFont(int n) {
        Font font;
        try {
            font = Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/misans.ttf")).func_110527_b()).deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static Font getHarmonyOS_Sans_SC_Regular(int n) {
        Font font;
        try {
            font = Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/HarmonyOS_Sans_SC_Regular.ttf")).func_110527_b()).deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static Font getComfortaa(int n) {
        Font font;
        try {
            font = Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/misans.ttf")).func_110527_b()).deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static Font getCheck(int n) {
        Font font;
        try {
            font = Font.createFont(0, Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/check.ttf")).func_110527_b()).deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }
}

