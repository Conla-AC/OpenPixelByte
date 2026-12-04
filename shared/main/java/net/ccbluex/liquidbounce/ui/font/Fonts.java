/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.ResourceLocation
 */
package net.ccbluex.liquidbounce.ui.font;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.recovered.custom.TTFFontRenderer;
import net.ccbluex.liquidbounce.ui.font.FontDetails;
import net.ccbluex.liquidbounce.ui.font.GameFontRenderer;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class Fonts
extends MinecraftInstance {
    @FontDetails(fontName="Minecraft Font")
    public static final IFontRenderer minecraftFont = mc.getFontRendererObj();
    public static final HashMap<FontInfo, IFontRenderer> CUSTOM_FONT_RENDERERS = new HashMap();
    @FontDetails(fontName="Roboto Medium", fontSize=35)
    public static IFontRenderer font35;
    @FontDetails(fontName="comfortaa", fontSize=30)
    public static IFontRenderer com30;
    @FontDetails(fontName="flux", fontSize=35)
    public static IFontRenderer flux;
    public static TTFFontRenderer fontTahomaSmall;
    @FontDetails(fontName="Bold", fontSize=30)
    public static IFontRenderer bold30;
    @FontDetails(fontName="Newuifont", fontSize=15)
    public static IFontRenderer Newuifont12;
    @FontDetails(fontName="Bold", fontSize=35)
    public static IFontRenderer bold35;
    @FontDetails(fontName="comfortaa", fontSize=35)
    public static IFontRenderer com35;
    @FontDetails(fontName="Bold", fontSize=40)
    public static IFontRenderer bold40;
    @FontDetails(fontName="MiSans", fontSize=30)
    public static IFontRenderer font30;
    @FontDetails(fontName="Roboto Medium", fontSize=40)
    public static IFontRenderer font40;
    @FontDetails(fontName="SFUI Regular", fontSize=35)
    public static IFontRenderer fontSFUI35;
    @FontDetails(fontName="comfortaa", fontSize=18)
    public static IFontRenderer com18;
    @FontDetails(fontName="Roboto Bold", fontSize=180)
    public static IFontRenderer fontBold180;

    public static void loadFonts() {
        long l = System.currentTimeMillis();
        ClientUtils.getLogger().info("Loading Fonts.");
        Fonts.downloadFonts();
        font35 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getFont("Roboto-Medium.ttf", 35)));
        font40 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getFont("Roboto-Medium.ttf", 40)));
        fontBold180 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getFont("Roboto-Bold.ttf", 180)));
        fontSFUI35 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getSFUI(35)));
        font30 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getFont("liquidbounce/font/MiSans.ttf", 30)));
        com18 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getCom(18)));
        bold40 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getBold(40)));
        flux = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getFlux(30)));
        bold35 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getBold(35)));
        bold30 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getBold(30)));
        Newuifont12 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getFont("liquidbounce/font/tenacitybold.ttf", 13)));
        fontTahomaSmall = new TTFFontRenderer(Fonts.getFont("liquidbounce/font/Tahoma.ttf", 11));
        com30 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getCom(30)));
        com35 = classProvider.wrapFontRenderer(new GameFontRenderer(Fonts.getCom(35)));
        try {
            CUSTOM_FONT_RENDERERS.clear();
            File file = new File(LiquidBounce.fileManager.fontsDir, "fonts.json");
            if (file.exists()) {
                JsonElement jsonElement = new JsonParser().parse((Reader)new BufferedReader(new FileReader(file)));
                if (jsonElement instanceof JsonNull) {
                    return;
                }
                JsonArray jsonArray = (JsonArray)jsonElement;
                for (JsonElement jsonElement2 : jsonArray) {
                    if (jsonElement2 instanceof JsonNull) {
                        return;
                    }
                    JsonObject jsonObject = (JsonObject)jsonElement2;
                    Font font = Fonts.getFont(jsonObject.get("fontFile").getAsString(), jsonObject.get("fontSize").getAsInt());
                    CUSTOM_FONT_RENDERERS.put(new FontInfo(font), classProvider.wrapFontRenderer(new GameFontRenderer(font)));
                    if (-"  ".length() <= 0) continue;
                    return;
                }
                {}
            } else {
                file.createNewFile();
                PrintWriter printWriter = new PrintWriter(new FileWriter(file));
                printWriter.println(new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)new JsonArray()));
                printWriter.close();
            }
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        ClientUtils.getLogger().info("Loaded Fonts. (" + (System.currentTimeMillis() - l) + "ms)");
    }

    public static void downloadFonts() {
        try {
            File file = new File(LiquidBounce.fileManager.fontsDir, "roboto.zip");
            if (!file.exists()) {
                ClientUtils.getLogger().info("Downloading fonts...");
                HttpUtils.download("https://cloud.liquidbounce.net/LiquidBounce/fonts/Roboto.zip", file);
                ClientUtils.getLogger().info("Extract fonts...");
                Fonts.extractZip(file.getPath(), LiquidBounce.fileManager.fontsDir.getPath());
            }
            {}
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public static Font getFlux(int n) {
        Font font;
        try {
            InputStream inputStream = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/fluxicon.ttf")).func_110527_b();
            font = Font.createFont(0, inputStream);
            font = font.deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static Font getBold(int n) {
        Font font;
        try {
            InputStream inputStream = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/bold.ttf")).func_110527_b();
            font = Font.createFont(0, inputStream);
            font = font.deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static IFontRenderer getFontRenderer(String string, int n) {
        for (Field field : Fonts.class.getDeclaredFields()) {
            try {
                FontDetails fontDetails;
                field.setAccessible(true);
                Object object = field.get(null);
                if (object instanceof IFontRenderer && (fontDetails = field.getAnnotation(FontDetails.class)).fontName().equals(string) && fontDetails.fontSize() == n) {
                    return (IFontRenderer)object;
                }
                if (null == null) continue;
                return null;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
            }
            if (5 > 0) continue;
            return null;
        }
        return CUSTOM_FONT_RENDERERS.getOrDefault(new FontInfo(string, n), minecraftFont);
    }

    public static Font getCom(int n) {
        Font font;
        try {
            InputStream inputStream = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/comfortaa.ttf")).func_110527_b();
            font = Font.createFont(0, inputStream);
            font = font.deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static FontInfo getFontDetails(IFontRenderer iFontRenderer) {
        for (Field field : Fonts.class.getDeclaredFields()) {
            block5: {
                try {
                    field.setAccessible(true);
                    Object object = field.get(null);
                    if (!object.equals(iFontRenderer)) break block5;
                    FontDetails fontDetails = field.getAnnotation(FontDetails.class);
                    return new FontInfo(fontDetails.fontName(), fontDetails.fontSize());
                }
                catch (IllegalAccessException illegalAccessException) {
                    illegalAccessException.printStackTrace();
                }
            }
            if (" ".length() >= (0x13 & (0x12 ^ " ".length() ^ -" ".length()))) continue;
            return null;
        }
        for (Map.Entry entry : CUSTOM_FONT_RENDERERS.entrySet()) {
            if (entry.getValue() == iFontRenderer) {
                return (FontInfo)entry.getKey();
            }
            if (-5 < 0) continue;
            return null;
        }
        return null;
    }

    public static Font getSFUI(int n) {
        Font font;
        try {
            InputStream inputStream = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation("liquidbounce/font/sfuidisplayregular.ttf")).func_110527_b();
            font = Font.createFont(0, inputStream);
            font = font.deriveFont(0, n);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Error loading font");
            font = new Font("default", 0, n);
        }
        return font;
    }

    public static List<IFontRenderer> getFonts() {
        ArrayList<IFontRenderer> arrayList = new ArrayList<IFontRenderer>();
        for (Field field : Fonts.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                Object object = field.get(null);
                if (object instanceof IFontRenderer) {
                    arrayList.add((IFontRenderer)object);
                }
                if (4 != "   ".length()) continue;
                return null;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
            }
            if ("  ".length() > 0) continue;
            return null;
        }
        arrayList.addAll(CUSTOM_FONT_RENDERERS.values());
        return arrayList;
    }

    public static Font getFont(String string, int n) {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(LiquidBounce.fileManager.fontsDir, string));
            Font font = Font.createFont(0, fileInputStream);
            font = font.deriveFont(0, n);
            ((InputStream)fileInputStream).close();
            return font;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new Font("default", 0, n);
        }
    }

    public static void extractZip(String string, String string2) {
        byte[] byArray = new byte[1024];
        try {
            File file = new File(string2);
            if (!file.exists()) {
                file.mkdir();
            }
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(string));
            ZipEntry zipEntry = zipInputStream.getNextEntry();
            while (zipEntry != null) {
                int n;
                File file2 = new File(string2 + File.separator + zipEntry.getName());
                new File(file2.getParent()).mkdirs();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                while ((n = zipInputStream.read(byArray)) > 0) {
                    fileOutputStream.write(byArray, 0, n);
                    if ("  ".length() >= 0) continue;
                    return;
                }
                fileOutputStream.close();
                zipEntry = zipInputStream.getNextEntry();
                if (-"   ".length() <= 0) continue;
                return;
            }
            zipInputStream.closeEntry();
            zipInputStream.close();
            {}
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public static class FontInfo {
        public final String name;
        public final int fontSize;

        public FontInfo(String string, int n) {
            this.name = string;
            this.fontSize = n;
        }

        public FontInfo(Font font) {
            this(font.getName(), font.getSize());
        }

        public String getName() {
            return this.name;
        }

        public int getFontSize() {
            return this.fontSize;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            FontInfo fontInfo = (FontInfo)object;
            if (this.fontSize != fontInfo.fontSize) {
                return false;
            }
            return Objects.equals(this.name, fontInfo.name);
        }

        public int hashCode() {
            int n;
            if (this.name != null) {
                n = this.name.hashCode();
                {}
            } else {
                n = 0;
            }
            int n2 = n;
            n2 = 31 * n2 + this.fontSize;
            return n2;
        }
    }
}

