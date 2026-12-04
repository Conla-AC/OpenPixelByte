/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.FadeState;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotifyType;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Notifications")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Notifications;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;", "(DDFLnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V", "backGroundAlphaValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "contentShadow", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "exampleNotification", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Notification;", "modeColored", "motionBlur", "titleShadow", "whiteText", "drawBoarderBlur", "", "blurRadius", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "Companion", "LiquidBounce"})
public final class Notifications
extends Element {
    public final IntegerValue backGroundAlphaValue;
    public final BoolValue titleShadow;
    public final BoolValue motionBlur;
    public final BoolValue contentShadow;
    public final BoolValue whiteText;
    public final BoolValue modeColored;
    public final Notification exampleNotification;
    @NotNull
    public static final ListValue styleValue;
    public static final Companion Companion;

    @Override
    @Nullable
    public Border drawElement() {
        Iterable iterable = LiquidBounce.INSTANCE.getHud().getNotifications();
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        boolean bl2 = false;
        for (Object t : iterable2) {
            Notification notification = (Notification)t;
            Collection collection2 = collection;
            boolean bl3 = false;
            Notification notification2 = notification;
            collection2.add(notification2);
            if (-"  ".length() < 0) continue;
            return null;
        }
        iterable = (List)collection;
        bl = false;
        int n = 0;
        for (Object e : iterable) {
            int n2 = n++;
            boolean bl4 = false;
            if (n2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int n3 = n2;
            Notification notification = (Notification)e;
            int n4 = n3;
            boolean bl5 = false;
            GL11.glPushMatrix();
            IFontRenderer iFontRenderer = Fonts.font30;
            Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.font30");
            if (notification.drawNotification(n4, iFontRenderer, ((Number)this.backGroundAlphaValue.get()).intValue(), 0.0f, (float)this.getRenderX(), (float)this.getRenderY(), this.getScale(), (Boolean)this.contentShadow.get(), (Boolean)this.titleShadow.get(), (Boolean)this.motionBlur.get(), (Boolean)this.whiteText.get(), (Boolean)this.modeColored.get(), Companion)) {
                LiquidBounce.INSTANCE.getHud().getNotifications().remove(notification);
            }
            GL11.glPopMatrix();
            if ((0x1A & (0x1A ^ -" ".length())) <= "   ".length()) continue;
            return null;
        }
        if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            if (!LiquidBounce.INSTANCE.getHud().getNotifications().contains(this.exampleNotification)) {
                LiquidBounce.INSTANCE.getHud().addNotification(this.exampleNotification);
            }
            this.exampleNotification.setFadeState(FadeState.STAY);
            this.exampleNotification.setDisplayTime(System.currentTimeMillis());
            return new Border(-((float)this.exampleNotification.getWidth()), -((float)this.exampleNotification.getHeight()), 0.0f, 0.0f);
        }
        return null;
    }

    public final void drawBoarderBlur(float f) {
    }

    public Notifications(double d, double d2, float f, @NotNull Side side) {
        super(recoveryCheckedConstructor1(d, side), d2, f, side);
        this.backGroundAlphaValue = new IntegerValue("BackGroundAlpha", 170, 0, 255);
        this.titleShadow = new BoolValue("TitleShadow", false);
        this.motionBlur = new BoolValue("Motionblur", false);
        this.contentShadow = new BoolValue("ContentShadow", true);
        this.whiteText = new BoolValue("WhiteTextColor", true);
        this.modeColored = new BoolValue("CustomModeColored", true);
        this.exampleNotification = new Notification("Notification", "This is an example notification.", NotifyType.INFO, 0, 0, 24, null);
    }

    public Notifications(double d, double d2, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? 0.0 : d), (((n & 2) != 0) ? 0.0 : d2), (((n & 4) != 0) ? 1.0f : f), (((n & 8) != 0) ? new Side(Side.Horizontal.RIGHT, Side.Vertical.DOWN) : side));
    }

    public Notifications() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        Companion = new Companion(null);
        styleValue = new ListValue("Mode", new String[]{"Classic", "FDP", "Modern", "Tenacity", "Skid", "Tena-Classic", "Astolfo"}, "Tenacity");
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Notifications$Companion;", "", "()V", "styleValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "getStyleValue", "()Lnet/ccbluex/liquidbounce/value/ListValue;", "LiquidBounce"})
    public static final class Companion {
        @NotNull
        public final ListValue getStyleValue() {
            return styleValue;
        }

        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static double recoveryCheckedConstructor1(double result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "side");
        return result;
    }
}

