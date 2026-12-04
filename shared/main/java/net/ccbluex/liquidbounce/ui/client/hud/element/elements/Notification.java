/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.recovered.custom.Stencil;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.FadeState;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification$WhenMappings;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notifications;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotifyType;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.EaseUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJn\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020!2\u0006\u00104\u001a\u00020!2\u0006\u0010>\u001a\u00020!2\u0006\u0010?\u001a\u00020!2\u0006\u0010@\u001a\u0002082\u0006\u0010A\u001a\u0002082\u0006\u0010B\u001a\u0002082\u0006\u0010C\u001a\u0002082\u0006\u0010D\u001a\u0002082\u0006\u0010E\u001a\u00020FR\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\bX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010)R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u00101\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001e\"\u0004\b3\u0010)R\u001a\u00104\u001a\u00020!X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%\u00a8\u0006G"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Notification;", "", "title", "", "content", "type", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/NotifyType;", "time", "", "animeTime", "(Ljava/lang/String;Ljava/lang/String;Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/NotifyType;II)V", "animeXTime", "", "animeYTime", "classicHeight", "getContent", "()Ljava/lang/String;", "displayTime", "getDisplayTime", "()J", "setDisplayTime", "(J)V", "fadeState", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/FadeState;", "getFadeState", "()Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/FadeState;", "setFadeState", "(Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/FadeState;)V", "height", "getHeight", "()I", "nowY", "textLength", "", "getTextLength", "()F", "setTextLength", "(F)V", "textLengthcontent", "getTextLengthcontent", "setTextLengthcontent", "(I)V", "textLengthtitle", "getTextLengthtitle", "setTextLengthtitle", "getTime", "getTitle", "getType", "()Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/NotifyType;", "width", "getWidth", "setWidth", "x", "getX", "setX", "drawNotification", "", "index", "font", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;", "alpha", "blurRadius", "y", "scale", "contentShadow", "titleShadow", "motionBlur", "whiteText", "modeColored", "parent", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Notifications$Companion;", "LiquidBounce"})
public final class Notification {
    public int width;
    public final int height = 30;
    public final int classicHeight = 30;
    public float x;
    public int textLengthtitle;
    public int textLengthcontent;
    public float textLength;
    @NotNull
    public FadeState fadeState;
    public int nowY;
    public long displayTime;
    public long animeXTime;
    public long animeYTime;
    @NotNull
    public final String title;
    @NotNull
    public final String content;
    @NotNull
    public final NotifyType type;
    public final int time;
    public final int animeTime;

    public final int getWidth() {
        return this.width;
    }

    public final void setWidth(int n) {
        this.width = n;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getX() {
        return this.x;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final int getTextLengthtitle() {
        return this.textLengthtitle;
    }

    public final void setTextLengthtitle(int n) {
        this.textLengthtitle = n;
    }

    public final int getTextLengthcontent() {
        return this.textLengthcontent;
    }

    public final void setTextLengthcontent(int n) {
        this.textLengthcontent = n;
    }

    public final float getTextLength() {
        return this.textLength;
    }

    public final void setTextLength(float f) {
        this.textLength = f;
    }

    @NotNull
    public final FadeState getFadeState() {
        return this.fadeState;
    }

    public final void setFadeState(@NotNull FadeState fadeState) {
        Intrinsics.checkParameterIsNotNull((Object)fadeState, "<set-?>");
        this.fadeState = fadeState;
    }

    public final long getDisplayTime() {
        return this.displayTime;
    }

    public final void setDisplayTime(long l) {
        this.displayTime = l;
    }

    public final boolean drawNotification(int n, @NotNull IFontRenderer iFontRenderer, int n2, float f, float f2, float f3, float f4, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, @NotNull Notifications.Companion companion) {
        boolean bl6;
        boolean bl7;
        boolean bl8;
        boolean bl9;
        String string;
        int n3;
        float f5;
        long l;
        block110: {
            Color color;
            block112: {
                block111: {
                    block107: {
                        Color color2;
                        block109: {
                            block108: {
                                boolean bl10;
                                boolean bl11;
                                boolean bl12;
                                boolean bl13;
                                double d;
                                Intrinsics.checkParameterIsNotNull(iFontRenderer, "font");
                                Intrinsics.checkParameterIsNotNull(companion, "parent");
                                this.width = RangesKt.coerceAtLeast(100, RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(this.content), iFontRenderer.getStringWidth(this.title)) + 15);
                                int n4 = -(n + 1) * this.height;
                                l = System.currentTimeMillis();
                                double d2 = this.nowY;
                                int n5 = iFontRenderer.getStringWidth(this.title + ": " + this.content);
                                f5 = 0.0f;
                                n3 = new Color(255, 255, 255).getRGB();
                                if (bl4) {
                                    n3 = new Color(255, 255, 255).getRGB();
                                    {}
                                } else {
                                    n3 = new Color(10, 10, 10).getRGB();
                                }
                                if (this.nowY != n4) {
                                    d = (double)(l - this.animeYTime) / (double)this.animeTime;
                                    if (Notification.curWhzwUCcTdS(d, 1.0) > 0) {
                                        this.nowY = n4;
                                        d = 1.0;
                                        {}
                                    } else {
                                        d = EaseUtils.INSTANCE.easeOutExpo(d);
                                    }
                                    d2 += (double)(n4 - this.nowY) * d;
                                    {}
                                } else {
                                    this.animeYTime = l;
                                }
                                d = (double)(l - this.animeXTime) / (double)this.animeTime;
                                switch (Notification$WhenMappings.$EnumSwitchMapping$0[this.fadeState.ordinal()]) {
                                    case 1: {
                                        if (Notification.curWhzwUCcTdS(d, 1.0) > 0) {
                                            this.fadeState = FadeState.STAY;
                                            this.animeXTime = l;
                                            d = 1.0;
                                        }
                                        d = EaseUtils.INSTANCE.easeOutExpo(d);
                                        if ((0x32 & (0x32 ^ -" ".length())) == 0) break;
                                        return (0x4B & (0x4B ^ -" ".length())) != 0;
                                    }
                                    case 2: {
                                        d = 1.0;
                                        if (Notification.JLgnNimKUqcybOPbzS(l - this.animeXTime, this.time) <= 0) break;
                                        this.fadeState = FadeState.OUT;
                                        this.animeXTime = l;
                                        if (4 == 4) break;
                                        return (0x26 & (0x26 ^ -" ".length())) != 0;
                                    }
                                    case 3: {
                                        if (Notification.curWhzwUCcTdS(d, 1.0) > 0) {
                                            this.fadeState = FadeState.END;
                                            this.animeXTime = l;
                                            d = 1.0;
                                        }
                                        d = 1.0 - EaseUtils.INSTANCE.easeInExpo(d);
                                        if (0 <= " ".length()) break;
                                        return 0 != 0;
                                    }
                                    case 4: {
                                        return true;
                                    }
                                }
                                double d3 = (double)this.width - (double)this.width * d - (double)this.width;
                                GL11.glTranslated((double)d3, (double)d2, 0.0);
                                string = (String)companion.getStyleValue().get();
                                if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(16121088))) {
                                    bl13 = true;
                                    {}
                                } else {
                                    bl13 = bl9 = false;
                                }
                                if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(6590631))) {
                                    bl12 = true;
                                    {}
                                } else {
                                    bl12 = bl8 = false;
                                }
                                if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(6348946))) {
                                    bl11 = true;
                                    {}
                                } else {
                                    bl11 = bl7 = false;
                                }
                                if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(0xFF2F2F))) {
                                    bl10 = true;
                                    {}
                                } else {
                                    bl10 = bl6 = false;
                                }
                                if (!string.equals("Modern")) break block107;
                                int n6 = this.type.getRenderColor().getRed();
                                int n7 = this.type.getRenderColor().getGreen();
                                int n8 = this.type.getRenderColor().getBlue();
                                if (bl5) {
                                    if (n6 == 60) {
                                        n6 = 36;
                                    }
                                    if (n7 == 224) {
                                        n7 = 211;
                                    }
                                    if (n8 == 92) {
                                        n8 = 99;
                                    }
                                    if (n6 == 255) {
                                        n6 = 248;
                                    }
                                    if (n7 == 47) {
                                        n7 = 72;
                                    }
                                    if (n8 == 47) {
                                        n8 = 72;
                                    }
                                    if (n6 == 245) {
                                        n6 = 251;
                                    }
                                    if (n7 == 253) {
                                        n7 = 189;
                                    }
                                    if (n8 == 0) {
                                        n8 = 23;
                                    }
                                    if (n6 == 64) {
                                        n6 = 242;
                                    }
                                    if (n7 == 90) {
                                        n7 = 242;
                                    }
                                    if (n8 == 167) {
                                        n8 = 242;
                                    }
                                }
                                color2 = new Color(n6, n7, n8, n2 / 3);
                                if (!bl3) break block108;
                                switch (Notification$WhenMappings.$EnumSwitchMapping$1[this.fadeState.ordinal()]) {
                                    case 1: {
                                        RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                                        RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                                        {}
                                        break block109;
                                    }
                                    case 2: {
                                        RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                                        RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                                        {}
                                        break block109;
                                    }
                                    case 3: {
                                        RenderUtils.drawRoundedCornerRect(4.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                                        RenderUtils.drawRoundedCornerRect(5.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                                        {}
                                        break block109;
                                    }
                                    default: {
                                        {}
                                        break block109;
                                    }
                                }
                            }
                            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                        }
                        RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color2.getRGB());
                        float f6 = (float)this.width - (float)this.width * ((float)(l - this.displayTime) / ((float)this.animeTime * 2.0f + (float)this.time)) + 5.0f;
                        float f7 = 0.0f;
                        float f8 = 0.0f;
                        float f9 = 3.0f;
                        boolean bl14 = false;
                        float f10 = Math.max(f6, f7);
                        RenderUtils.drawRoundedCornerRect(f9, f8, f10, 22.0f, 2.0f, new Color(0, 0, 0, 26).getRGB());
                        Fonts.font30.drawString(this.title, 6.0f, 3.0f, n3, bl2);
                        iFontRenderer.drawString(this.content, 6.0f, 12.0f, n3, bl);
                        return false;
                    }
                    if (!string.equals("FDP")) break block110;
                    color = new Color(0, 0, 0, n2 / 4);
                    if (!bl3) break block111;
                    switch (Notification$WhenMappings.$EnumSwitchMapping$2[this.fadeState.ordinal()]) {
                        case 1: {
                            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                            {}
                            break block112;
                        }
                        case 2: {
                            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                            {}
                            break block112;
                        }
                        case 3: {
                            RenderUtils.drawRoundedCornerRect(4.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                            RenderUtils.drawRoundedCornerRect(5.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                            {}
                            break block112;
                        }
                        default: {
                            {}
                            break block112;
                        }
                    }
                }
                RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
                RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
            }
            RenderUtils.drawRoundedCornerRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 2.0f, color.getRGB());
            float f11 = (float)this.width - (float)this.width * ((float)(l - this.displayTime) / ((float)this.animeTime * 2.0f + (float)this.time)) + 5.0f;
            float f12 = 0.0f;
            float f13 = 0.0f;
            float f14 = 3.0f;
            boolean bl15 = false;
            float f15 = Math.max(f11, f12);
            RenderUtils.drawRoundedCornerRect(f14, f13, f15, 22.0f, 2.0f, new Color(0, 0, 0, 40).getRGB());
            Fonts.font30.drawString(this.title, 6.0f, 3.0f, n3, bl2);
            iFontRenderer.drawString(this.content, 6.0f, 12.0f, n3, bl);
            return false;
        }
        if (string.equals("Skid")) {
            Color color = new Color(this.type.getRenderColor().getRed(), this.type.getRenderColor().getGreen(), this.type.getRenderColor().getBlue(), n2 / 3);
            RenderUtils.drawRect(2, 0, 4, 22, color.getRGB());
            RenderUtils.drawRect(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, new Color(0, 0, 0, 150));
            RenderUtils.drawGradientSidewaysH(3.0, 0.0, 20.0, 22.0, color.getRGB(), new Color(0, 0, 0, 0).getRGB());
            float f16 = (float)this.width - (float)this.width * ((float)(l - this.displayTime) / ((float)this.animeTime * 2.0f + (float)this.time)) + 5.0f;
            float f17 = 0.0f;
            float f18 = 21.0f;
            float f19 = 2.0f;
            boolean bl16 = false;
            float f20 = Math.max(f16, f17);
            RenderUtils.drawRect(f19, f18, f20, 22.0f, new Color(52, 97, 237).getRGB());
            RenderUtils.drawShadowWithCustomAlpha(3.0f, 0.0f, (float)this.width + 5.0f, 22.0f, 255.0f);
            Fonts.font30.drawString(this.title, 6.0f, 3.0f, n3, bl2);
            iFontRenderer.drawString(this.content, 6.0f, 12.0f, n3, bl);
            return false;
        }
        if (string.equals("Tenacity")) {
            IFontRenderer iFontRenderer2 = Fonts.font35;
            int n9 = RangesKt.coerceAtLeast(100, RangesKt.coerceAtLeast(iFontRenderer2.getStringWidth(this.title), iFontRenderer2.getStringWidth(this.content)) + 40);
            IResourceLocation iResourceLocation = MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/cross.png");
            IResourceLocation iResourceLocation2 = MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/tick.png");
            IResourceLocation iResourceLocation3 = MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/warning.png");
            IResourceLocation iResourceLocation4 = MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/info.png");
            if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(0xFF2F2F))) {
                RenderUtils.drawRoundedCornerRect(-18.0f, 1.0f, n9, (float)this.height - 2.0f, 5.0f, new Color(180, 0, 0, 190).getRGB());
                RenderUtils.drawImage(iResourceLocation, -13, 5, 18, 18);
                Fonts.font35.drawString(this.title, 9.0f, 16.0f, new Color(255, 255, 255, 255).getRGB());
                Fonts.font40.drawString(this.content, 9.0f, 6.0f, new Color(255, 255, 255, 255).getRGB());
                {}
            } else if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(6348946))) {
                RenderUtils.drawRoundedCornerRect(-16.0f, 1.0f, n9, (float)this.height - 2.0f, 5.0f, new Color(0, 180, 0, 190).getRGB());
                RenderUtils.drawImage(iResourceLocation2, -13, 5, 18, 18);
                Fonts.font35.drawString(this.title, 9.0f, 16.0f, new Color(255, 255, 255, 255).getRGB());
                Fonts.font40.drawString(this.content, 9.0f, 6.0f, new Color(255, 255, 255, 255).getRGB());
                {}
            } else if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(16121088))) {
                RenderUtils.drawRoundedCornerRect(-16.0f, 1.0f, n9, (float)this.height - 2.0f, 5.0f, new Color(0, 0, 0, 190).getRGB());
                RenderUtils.drawImage(iResourceLocation3, -13, 5, 18, 18);
                Fonts.font35.drawString(this.title, 9.0f, 16.0f, new Color(255, 255, 255, 255).getRGB());
                Fonts.font40.drawString(this.content, 9.0f, 6.0f, new Color(255, 255, 255, 255).getRGB());
                {}
            } else {
                RenderUtils.drawRoundedCornerRect(-16.0f, 1.0f, n9, (float)this.height - 2.0f, 5.0f, new Color(0, 0, 0, 190).getRGB());
                RenderUtils.drawImage(iResourceLocation4, -13, 5, 18, 18);
                Fonts.font35.drawString(this.title, 9.0f, 16.0f, new Color(255, 255, 255, 255).getRGB());
                Fonts.font40.drawString(this.content, 9.0f, 6.0f, new Color(255, 255, 255, 255).getRGB());
            }
            return false;
        }
        if (string.equals("Classic")) {
            RenderUtils.drawRect(0.0f, 0.0f, (float)this.width, (float)this.classicHeight, new Color(0, 0, 0, n2));
            RenderUtils.drawShadowWithCustomAlpha(0.0f, 0.0f, this.width, this.classicHeight, 240.0f);
            float f21 = (float)this.width - (float)this.width * ((float)(l - this.displayTime) / ((float)this.animeTime * 2.0f + (float)this.time));
            float f22 = 0.0f;
            float f23 = (float)this.classicHeight - 2.0f;
            float f24 = 0.0f;
            boolean bl17 = false;
            float f25 = Math.max(f21, f22);
            RenderUtils.drawRect(f24, f23, f25, (float)this.classicHeight, this.type.getRenderColor());
            iFontRenderer.drawString(this.title, 4.0f, 4.0f, n3, false);
            iFontRenderer.drawString(this.content, 4.0f, 17.0f, n3, false);
            return false;
        }
        if (string.equals("Tena-Classic")) {
            int n10 = RangesKt.coerceAtLeast(116, RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(this.title), iFontRenderer.getStringWidth(this.content)) + 56);
            if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(0xFF2F2F))) {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/cross.png"), 3, 5, 18, 18);
                {}
            } else if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(6348946))) {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/tick.png"), 3, 5, 18, 18);
                {}
            } else if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(16121088))) {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/warning.png"), 3, 5, 18, 18);
                {}
            } else {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/info.png"), 3, 5, 18, 18);
            }
            if (Notification.tSbyHoCkIXMoHspZlk(f, 0.0f) != 0) {
                RenderUtils.drawRoundedCornerRect(0.0f, 0.0f, n10, this.classicHeight, 3.0f, new Color(0, 0, 0, n2).getRGB());
            }
            float f26 = (float)this.width - (float)this.width * ((float)(l - this.displayTime) / ((float)this.animeTime * 2.0f + (float)this.time));
            float f27 = 0.0f;
            float f28 = (float)this.classicHeight - 2.0f;
            float f29 = 0.0f;
            boolean bl18 = false;
            float f30 = Math.max(f26, f27);
            RenderUtils.drawRect(f29, f28, f30, (float)this.classicHeight, this.type.getRenderColor());
            iFontRenderer.drawString(this.title, 25.0f, 4.0f, n3, false);
            iFontRenderer.drawString(this.content, 25.0f, 17.0f, n3, false);
            return false;
        }
        if (string.equals("Astolfo")) {
            int n11 = RangesKt.coerceAtLeast(116, RangesKt.coerceAtLeast(iFontRenderer.getStringWidth(this.title), iFontRenderer.getStringWidth(this.content)) + 56);
            if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(0xFF2F2F))) {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/cross.png"), 3, 5, 18, 18);
                {}
            } else if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(6348946))) {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/tick.png"), 3, 5, 18, 18);
                {}
            } else if (Intrinsics.areEqual(this.type.getRenderColor(), new Color(16121088))) {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/warning.png"), 3, 5, 18, 18);
                {}
            } else {
                RenderUtils.drawImage(MinecraftInstance.classProvider.createResourceLocation("liquidbounce/notifications/icons/tenacity/info.png"), 3, 5, 18, 18);
            }
            RenderUtils.drawRoundedCornerRect(0.0f, 0.0f, n11, this.classicHeight, 3.0f, new Color(72, 71, 89).getRGB());
            RenderUtils.drawRect(2.0f, (float)this.classicHeight - 4.0f, (float)n11 - 2.0f, (float)this.classicHeight - 2.0f, new Color(0, 0, 0, 50));
            float f31 = (float)n11 - 4.0f - ((float)n11 - 4.0f) * ((float)(l - this.displayTime) / ((float)this.animeTime * 2.0f + (float)this.time));
            float f32 = 0.0f;
            float f33 = 2.0f;
            float f34 = (float)this.classicHeight - 4.0f;
            float f35 = 2.0f;
            boolean bl19 = false;
            float f36 = Math.max(f31, f32);
            RenderUtils.drawRect(f35, f34, f33 + f36, (float)this.classicHeight - 2.0f, this.type.getRenderColor());
            iFontRenderer.drawString(this.title, 25.0f, 4.0f, n3, false);
            iFontRenderer.drawString(this.content, 25.0f, 17.0f, n3, false);
            return false;
        }
        if (string.equals("Intellij")) {
            bl6 = Intrinsics.areEqual(this.type.getRenderColor(), new Color(0xFF2F2F));
            bl8 = Intrinsics.areEqual(this.type.getRenderColor(), new Color(6590631));
            bl7 = Intrinsics.areEqual(this.type.getRenderColor(), new Color(6348946));
            bl9 = Intrinsics.areEqual(this.type.getRenderColor(), new Color(16121088));
            IResourceLocation iResourceLocation;
            String string2 = "liquidbounce/notifications/icons/noti/intellij/";
            IResourceLocation iResourceLocation5 = LiquidBounce.INSTANCE.getWrapper().getClassProvider().createResourceLocation(string2 + "checkmark.png");
            IResourceLocation iResourceLocation6 = LiquidBounce.INSTANCE.getWrapper().getClassProvider().createResourceLocation(string2 + "error.png");
            IResourceLocation iResourceLocation7 = LiquidBounce.INSTANCE.getWrapper().getClassProvider().createResourceLocation(string2 + "warning.png");
            IResourceLocation iResourceLocation8 = LiquidBounce.INSTANCE.getWrapper().getClassProvider().createResourceLocation(string2 + "info.png");
            float f37 = f5 + 1.0f + 26.0f - (f5 - 8.0f - this.textLength);
            float f38 = -f5 - 1.0f - 20.0f;
            GlStateManager.func_179117_G();
            Stencil.write(true);
            if (bl6) {
                RenderUtils.drawRoundedRect(-f5 + 9.0f + this.textLength, 1.0f, f38 - 1.0f, -29.0f, 0.0f, new Color(115, 69, 75).getRGB());
                RenderUtils.drawRoundedRect(-f5 + 8.0f + this.textLength, 0.0f, f38, -28.0f, 0.0f, new Color(89, 61, 65).getRGB());
                Fonts.com18.drawString(this.title, -f5 + 6.0f, -25.0f, new Color(249, 130, 108).getRGB(), true);
            }
            if (bl8) {
                RenderUtils.drawRoundedRect(-f5 + 9.0f + this.textLength, 1.0f, f38 - 1.0f, -29.0f, 0.0f, new Color(70, 94, 115).getRGB());
                RenderUtils.drawRoundedRect(-f5 + 8.0f + this.textLength, 0.0f, f38, -28.0f, 0.0f, new Color(61, 72, 87).getRGB());
                Fonts.com18.drawString(this.title, -f5 + 6.0f, -25.0f, new Color(119, 145, 147).getRGB(), true);
            }
            if (bl7) {
                RenderUtils.drawRoundedRect(-f5 + 9.0f + this.textLength, 1.0f, f38 - 1.0f, -29.0f, 0.0f, new Color(67, 104, 67).getRGB());
                RenderUtils.drawRoundedRect(-f5 + 8.0f + this.textLength, 0.0f, f38, -28.0f, 0.0f, new Color(55, 78, 55).getRGB());
                Fonts.com18.drawString(this.title, -f5 + 6.0f, -25.0f, new Color(10, 142, 2).getRGB(), true);
            }
            if (bl9) {
                RenderUtils.drawRoundedRect(-f5 + 9.0f + this.textLength, 1.0f, f38 - 1.0f, -29.0f, 0.0f, new Color(103, 103, 63).getRGB());
                RenderUtils.drawRoundedRect(-f5 + 8.0f + this.textLength, 0.0f, f38, -28.0f, 0.0f, new Color(80, 80, 57).getRGB());
                Fonts.com18.drawString(this.title, -f5 + 6.0f, -25.0f, new Color(175, 163, 0).getRGB(), true);
            }
            Stencil.erase(true);
            GlStateManager.func_179117_G();
            Stencil.dispose();
            GL11.glPushMatrix();
            GlStateManager.func_179118_c();
            GlStateManager.func_179117_G();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            if (bl7) {
                iResourceLocation = iResourceLocation5;
                {}
            } else if (bl6) {
                iResourceLocation = iResourceLocation6;
                {}
            } else if (bl9) {
                iResourceLocation = iResourceLocation7;
                {}
            } else {
                iResourceLocation = iResourceLocation8;
            }
            RenderUtils.drawImage(iResourceLocation, (int)(f38 + 5.0f), (int)(-25.0f - f3), 7, 7);
            GlStateManager.func_179141_d();
            GL11.glPopMatrix();
            Fonts.com18.drawString(this.content, -f5 + 6.0f, -13.0f, -1, true);
            return false;
        }
        return false;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final NotifyType getType() {
        return this.type;
    }

    public final int getTime() {
        return this.time;
    }

    public Notification(@NotNull String string, @NotNull String string2, @NotNull NotifyType notifyType, int n, int n2) {
        Intrinsics.checkParameterIsNotNull(string, "title");
        Intrinsics.checkParameterIsNotNull(string2, "content");
        Intrinsics.checkParameterIsNotNull((Object)notifyType, "type");
        this.title = string;
        this.content = string2;
        this.type = notifyType;
        this.time = n;
        this.animeTime = -1;
        this.width = 100;

        this.textLengthtitle = Fonts.font35.getStringWidth(this.title);
        this.textLengthcontent = Fonts.font35.getStringWidth(this.content);
        this.textLength = (float)this.textLengthcontent + (float)this.textLengthtitle;
        this.fadeState = FadeState.IN;
        this.nowY = -this.height;
        this.displayTime = System.currentTimeMillis();
        this.animeXTime = System.currentTimeMillis();
        this.animeYTime = System.currentTimeMillis();
    }

    public Notification(String string, String string2, NotifyType notifyType, int n, int n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        this(string, string2, notifyType, (n3 & 8) != 0 ? 1500 : n, -1);
    }

    private static int JLgnNimKUqcybOPbzS(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int tSbyHoCkIXMoHspZlk(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int curWhzwUCcTdS(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }
}

