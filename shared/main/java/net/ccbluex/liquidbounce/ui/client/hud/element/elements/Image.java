/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import com.google.gson.JsonElement;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Files;
import java.util.Base64;
import javax.imageio.ImageIO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.MiscUtils;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.value.TextValue;
import org.jetbrains.annotations.NotNull;

@ElementInfo(name="Image")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000fJ\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Image;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "()V", "height", "", "image", "Lnet/ccbluex/liquidbounce/value/TextValue;", "resourceLocation", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "width", "createElement", "", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "setImage", "Ljava/io/File;", "", "Companion", "LiquidBounce"})
public final class Image
extends Element {
    public final TextValue image = new TextValue("Image", ""){

        @Override
        public void fromJson(@NotNull JsonElement jsonElement) {
            boolean bl;
            Intrinsics.checkParameterIsNotNull(jsonElement, "element");
            super.fromJson(jsonElement);
            CharSequence charSequence = (CharSequence)this.get();
            boolean bl2 = false;
            if (charSequence.length() == 0) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            if (bl) {
                return;
            }
            Image.this.setImage((String)this.get());
        }

        @Override
        public void onChanged(@NotNull String string, @NotNull String string2) {
            boolean bl;
            Intrinsics.checkParameterIsNotNull(string, "oldValue");
            Intrinsics.checkParameterIsNotNull(string2, "newValue");
            CharSequence charSequence = (CharSequence)this.get();
            boolean bl2 = false;
            if (charSequence.length() == 0) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            if (bl) {
                return;
            }
            Image.this.setImage((String)this.get());
        }

        
        public void recoveryErasedHook_onChanged(Object object, Object object2) {
            this.onChanged((String)object, (String)object2);
        }
    };
    public final IResourceLocation resourceLocation = MinecraftInstance.classProvider.createResourceLocation(RandomUtils.INSTANCE.randomNumber(128));
    public int width = 64;
    public int height = 64;
    public static final Companion Companion = new Companion(null);

    @Override
    @NotNull
    public Border drawElement() {
        RenderUtils.drawImage(this.resourceLocation, 0, 0, this.width / 2, this.height / 2);
        return new Border(0.0f, 0.0f, (float)this.width / 2.0f, (float)this.height / 2.0f);
    }

    @Override
    public boolean createElement() {
        File file = MiscUtils.openFileChooser();
        if (file != null) {
            {}
        } else {
            return false;
        }
        File file2 = file;
        if (!file2.exists()) {
            MiscUtils.showErrorPopup("Error", "The file does not exist.");
            return false;
        }
        if (file2.isDirectory()) {
            MiscUtils.showErrorPopup("Error", "The file is a directory.");
            return false;
        }
        this.setImage(file2);
        return true;
    }

    public final Image setImage(String string) {
        try {
            this.image.changeValue(string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.getDecoder().decode(string));
            BufferedImage bufferedImage = ImageIO.read(byteArrayInputStream);
            byteArrayInputStream.close();
            BufferedImage bufferedImage2 = bufferedImage;
            Intrinsics.checkExpressionValueIsNotNull(bufferedImage2, "bufferedImage");
            this.width = bufferedImage2.getWidth();
            this.height = bufferedImage.getHeight();
            MinecraftInstance.mc.getTextureManager().loadTexture(this.resourceLocation, MinecraftInstance.classProvider.createDynamicTexture(bufferedImage));
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return this;
    }

    @NotNull
    public final Image setImage(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "image");
        try {
            String string = Base64.getEncoder().encodeToString(Files.readAllBytes(file.toPath()));
            Intrinsics.checkExpressionValueIsNotNull(string, "Base64.getEncoder().enco\u2026AllBytes(image.toPath()))");
            this.setImage(string);
            {}
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return this;
    }

    public Image() {
        super(0.0, 0.0, 0.0f, null, 15, null);
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Image$Companion;", "", "()V", "default", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Image;", "LiquidBounce"})
    public static final class Companion {
        @NotNull
        public final Image cfr_renamed_0() {
            Image image = new Image();
            image.setX(0.0);
            image.setY(0.0);
            return image;
        }

        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

