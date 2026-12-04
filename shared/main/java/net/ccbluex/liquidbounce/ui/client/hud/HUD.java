/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.recovered.custom.Effects;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Armor;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Arraylist;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.GameInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Image;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Inventory;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Model;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notifications;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Radar;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ScoreboardElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.TabGUI;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Target;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Target2;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Text;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0016\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017J\u0016\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001d\u001a\u00020\u0012J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000fJ\u0006\u0010\"\u001a\u00020\u0012R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\n\n\u0002\b\b\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007\u00a8\u0006$"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "elements", "", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "getElements", "()Ljava/util/List;", "elements$1", "notifications", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Notification;", "getNotifications", "addElement", "element", "addNotification", "", "notification", "clearElements", "", "handleKey", "c", "", "keyCode", "", "handleMouseClick", "mouseX", "mouseY", "button", "handleMouseMove", "handleMouseReleased", "removeElement", "removeNotification", "render", "designer", "update", "Companion", "LiquidBounce"})
public class HUD
extends MinecraftInstance {
    @NotNull
    public final List<Element> elements$1;
    @NotNull
    public final List<Notification> notifications;
    @NotNull
    public static final Class<? extends Element>[] elements;
    public static final Companion Companion;

    @NotNull
    public final List<Element> getElements() {
        return this.elements$1;
    }

    @NotNull
    public final List<Notification> getNotifications() {
        return this.notifications;
    }

    public final void render(boolean bl) {
        Iterable iterable = this.elements$1;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        boolean bl3 = false;
        Object object = new HUD$render$Recovered1();
        iterable = CollectionsKt.sortedWith(iterable2, (Comparator)object);
        bl2 = false;
        for (Object e : iterable) {
            object = (Element)e;
            boolean bl4 = false;
            GL11.glPushMatrix();
            if (!((Element)object).getInfo().disableScale()) {
                GL11.glScalef((float)((Element)object).getScale(), (float)((Element)object).getScale(), (float)((Element)object).getScale());
            }
            GL11.glTranslated((double)((Element)object).getRenderX(), (double)((Element)object).getRenderY(), 0.0);
            try {
                ((Element)object).setBorder(((Element)object).drawElement());
                if (bl) {
                    Border border = ((Element)object).getBorder();
                    if (border != null) {
                        border.draw();
                        {}
                    } else {}
                }
            }
            catch (Exception exception) {
                ClientUtils.getLogger().error("Something went wrong while drawing " + ((Element)object).getName() + " element in HUD.", (Throwable)exception);
            }
            GL11.glPopMatrix();
            if ("  ".length() != -" ".length()) continue;
            return;
        }
    }

    public final void update() {
        for (Element element : this.elements$1) {
            element.updateElement();
            if ("  ".length() < 4) continue;
            return;
        }
    }

    public final void handleMouseClick(int n, int n2, int n3) {
        for (Element element : this.elements$1) {
            element.handleMouseClick((double)((float)n / element.getScale()) - element.getRenderX(), (double)((float)n2 / element.getScale()) - element.getRenderY(), n3);
            if (5 > 0) continue;
            return;
        }
        if (n3 == 0) {
            for (Element element : CollectionsKt.<Element>reversed(this.elements$1)) {
                if (!element.isInBorder((double)((float)n / element.getScale()) - element.getRenderX(), (double)((float)n2 / element.getScale()) - element.getRenderY())) {
                    {}
                } else {
                    element.setDrag(true);
                    this.elements$1.remove(element);
                    this.elements$1.add(element);
                    if (-" ".length() < "  ".length()) break;
                    return;
                }
                if (-" ".length() != " ".length()) continue;
                return;
            }
        }
    }

    public final void handleMouseReleased() {
        for (Element element : this.elements$1) {
            element.setDrag(false);
            if (-" ".length() == -" ".length()) continue;
            return;
        }
    }

    public final void handleMouseMove(int n, int n2) {
        if (!MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            return;
        }
        IMinecraft iMinecraft = MinecraftInstance.mc;
        Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
        IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(iMinecraft);
        for (Element element : this.elements$1) {
            float f = (float)n / element.getScale();
            float f2 = (float)n2 / element.getScale();
            float f3 = element.getPrevMouseX();
            float f4 = element.getPrevMouseY();
            element.setPrevMouseX(f);
            element.setPrevMouseY(f2);
            Border border;
            if (element.getDrag()) {
                float f5 = f - f3;
                float f6 = f2 - f4;
                if (HUD.ebHbCoKvvELeYXAVEm(f5, 0.0f) == 0 && HUD.ebHbCoKvvELeYXAVEm(f6, 0.0f) == 0) {
                    {}
                } else if ((border = element.getBorder()) == null) {
                    {}
                } else {

                    {}
                    float f7 = border.getX();
                    float f8 = border.getX2();
                    boolean bl = false;
                    float f9 = Math.min(f7, f8) + 1.0f;
                    f8 = border.getY();
                    float f10 = border.getY2();
                    boolean bl2 = false;
                    f7 = Math.min(f8, f10) + 1.0f;
                    f10 = border.getX();
                    float f11 = border.getX2();
                    boolean bl3 = false;
                    f8 = Math.max(f10, f11) - 1.0f;
                    f11 = border.getY();
                    float f12 = border.getY2();
                    boolean bl4 = false;
                    f10 = Math.max(f11, f12) - 1.0f;
                    f11 = (float)iScaledResolution.getScaledWidth() / element.getScale();
                    f12 = (float)iScaledResolution.getScaledHeight() / element.getScale();
                    if (!(HUD.RDdlALlfWqEaZitYhuT(element.getRenderX() + (double)f9 + (double)f5, 0.0) < 0 && HUD.DLdgCqfKGqIrdiCuYX(f5, 0.0f) <= 0 || HUD.LnwqlJvYKVysIMKifJM(element.getRenderX() + (double)f8 + (double)f5, f11) > 0 && HUD.ebHbCoKvvELeYXAVEm(f5, 0.0f) >= 0)) {
                        element.setRenderX(f5);
                    }
                    if (!(HUD.RDdlALlfWqEaZitYhuT(element.getRenderY() + (double)f7 + (double)f6, 0.0) < 0 && HUD.DLdgCqfKGqIrdiCuYX(f6, 0.0f) <= 0 || HUD.LnwqlJvYKVysIMKifJM(element.getRenderY() + (double)f10 + (double)f6, f12) > 0 && HUD.ebHbCoKvvELeYXAVEm(f6, 0.0f) >= 0)) {
                        element.setRenderY(f6);
                    }
                }
            }
            if (null == null) continue;
            return;
        }
    }

    public final void handleKey(char c, int n) {
        for (Element element : this.elements$1) {
            element.handleKey(c, n);
            if ("  ".length() >= 0) continue;
            return;
        }
    }

    @NotNull
    public final HUD addElement(@NotNull Element element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        this.elements$1.add(element);
        element.updateElement();
        return this;
    }

    @NotNull
    public final HUD removeElement(@NotNull Element element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        element.destroyElement();
        this.elements$1.remove(element);
        return this;
    }

    public final void clearElements() {
        for (Element element : this.elements$1) {
            element.destroyElement();
            if ("   ".length() == "   ".length()) continue;
            return;
        }
        this.elements$1.clear();
    }

    public final boolean addNotification(@NotNull Notification notification) {
        boolean bl;
        boolean bl2;
        block8: {
            Intrinsics.checkParameterIsNotNull(notification, "notification");
            Iterable iterable = this.elements$1;
            boolean bl3 = false;
            if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                bl2 = false;
                {}
            } else {
                for (Object t : iterable) {
                    Element element = (Element)t;
                    boolean bl4 = false;
                    if (!(element instanceof Notifications)) continue;
                    bl2 = true;
                    {}
                    break block8;
                }
                bl2 = false;
            }
        }
        if (bl2 && this.notifications.add(notification)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    public final boolean removeNotification(@NotNull Notification notification) {
        Intrinsics.checkParameterIsNotNull(notification, "notification");
        return this.notifications.remove(notification);
    }

    public HUD() {
        List list;
        HUD hUD = this;
        boolean bl = false;
        this.elements$1 = list = (List)new ArrayList();
        hUD = this;
        bl = false;
        this.notifications = list = (List)new ArrayList();
    }

    static {
        Companion = new Companion(null);
        elements = new Class[]{Armor.class, Arraylist.class, Effects.class, Image.class, GameInfo.class, Inventory.class, Model.class, Notifications.class, TabGUI.class, Text.class, ScoreboardElement.class, Target.class, Target2.class, Radar.class};
    }

    @JvmStatic
    @NotNull
    public static final HUD createDefault() {
        return Companion.createDefault();
    }

    private static int DLdgCqfKGqIrdiCuYX(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int ebHbCoKvvELeYXAVEm(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int RDdlALlfWqEaZitYhuT(double d, double d2) { return d > d2 ? 1 : (d == d2 ? 0 : -1); }

    private static int LnwqlJvYKVysIMKifJM(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0007R!\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u0004\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/HUD$Companion;", "", "()V", "elements", "", "Ljava/lang/Class;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "getElements", "()[Ljava/lang/Class;", "[Ljava/lang/Class;", "createDefault", "Lnet/ccbluex/liquidbounce/ui/client/hud/HUD;", "LiquidBounce"})
    public static final class Companion {
        @NotNull
        public final Class<? extends Element>[] getElements() {
            return elements;
        }

        @JvmStatic
        @NotNull
        public final HUD createDefault() {
            return new HUD().addElement(Text.Companion.defaultClient()).addElement(new Arraylist(0.0, 0.0, 0.0f, null, 15, null)).addElement(new ScoreboardElement(0.0, 0.0, 0.0f, null, 15, null)).addElement(new Armor(0.0, 0.0, 0.0f, null, 15, null)).addElement(new Effects()).addElement(new Notifications(0.0, 0.0, 0.0f, null, 15, null));
        }

        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

