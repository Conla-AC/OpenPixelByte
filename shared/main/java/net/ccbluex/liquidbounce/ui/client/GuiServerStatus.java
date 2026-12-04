/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.ui.client;

import com.google.gson.Gson;
import java.awt.Color;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiServerStatus;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "prevGui", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;)V", "status", "Ljava/util/HashMap;", "", "actionPerformed", "", "button", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "initGui", "keyTyped", "typedChar", "", "keyCode", "loadInformation", "LiquidBounce"})
public final class GuiServerStatus
extends WrappedGuiScreen {
    public final HashMap<String, String> status;
    public final IGuiScreen prevGui;

    @Override
    public void initGui() {
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(1, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() / 4 + 145, "Back"));
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(){

            

            
            public final void recoveryUnitInvokePrimitive() {
                GuiServerStatus.this.loadInformation();
            }
        
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}, 31, null);
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        int n3;
        this.getRepresentedScreen().drawBackground(0);
        int n4 = this.getRepresentedScreen().getHeight() / 4 + 40;
        float f2 = (float)this.getRepresentedScreen().getWidth() / 2.0f - 115.0f;
        float f3 = -6.0f;
        float f4 = (float)this.getRepresentedScreen().getWidth() / 2.0f + 115.0f;
        float f5 = (float)this.getRepresentedScreen().getHeight() / 4.0f + 43.0f;
        if (this.status.keySet().isEmpty()) {
            n3 = 10;
            {}
        } else {
            n3 = this.status.keySet().size() * Fonts.font40.getFontHeight();
        }
        RenderUtils.drawRect(f2, f3, f4, f5 + (float)n3, Integer.MIN_VALUE);
        if (this.status.isEmpty()) {
            float f6 = (float)this.getRepresentedScreen().getWidth() / 2.0f;
            float f7 = (float)this.getRepresentedScreen().getHeight() / 4.0f + 40.0f;
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
            Fonts.font40.drawCenteredString("Loading...", f6, f7, color.getRGB());
            {}
        } else {
            for (String string : this.status.keySet()) {
                String string2;
                String string3;
                String string4 = this.status.get(string);
                StringBuilder stringBuilder = new StringBuilder().append(string).append(": ");
                if (StringsKt.equals(string4, "red", true)) {
                    string3 = "\u00a7c";
                    {}
                } else if (StringsKt.equals(string4, "yellow", true)) {
                    string3 = "\u00a7e";
                    {}
                } else {
                    string3 = "\u00a7a";
                }
                StringBuilder stringBuilder2 = stringBuilder.append(string3);
                if (StringsKt.equals(string4, "red", true)) {
                    string2 = "Offline";
                    {}
                } else if (StringsKt.equals(string4, "yellow", true)) {
                    string2 = "Slow";
                    {}
                } else {
                    string2 = "Online";
                }
                String string5 = stringBuilder2.append(string2).toString();
                float f8 = (float)this.getRepresentedScreen().getWidth() / 2.0f;
                float f9 = -1;
                Color color = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
                Fonts.font40.drawCenteredString(string5, f8, f9, color.getRGB());
                n4 += Fonts.font40.getFontHeight();
                if (-4 <= 0) continue;
                return;
            }
        }
        Fonts.fontBold180.drawCenteredString("Server Status", (float)this.getRepresentedScreen().getWidth() / 2.0f, (float)this.getRepresentedScreen().getHeight() / 8.0f + 5.0f, 4673984, true);
        super.drawScreen(n, n2, f);
    }

    public final void loadInformation() {
        this.status.clear();
        try {
            Object object = new Gson().fromJson(HttpUtils.get("https://status.mojang.com/check"), List.class);
            if (object == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
            }
            List list = (List)object;
            Iterator iterator2 = list.iterator();
            while (iterator2.hasNext()) {
                Map map;
                Map map2 = map = (Map)iterator2.next();
                boolean bl = false;
                for (Map.Entry entry : ((java.util.Map<?, ?>)map2).entrySet()) {
                    ((Map)this.status).put(entry.getKey(), entry.getValue());
                    if (0 == 0) continue;
                    return;
                }
                if ((0x17 & (0x17 ^ -" ".length())) >= 0) continue;
                return;
            }
        }
        catch (IOException iOException) {
            ((Map)this.status).put("status.mojang.com/check", "red");
        }
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "button");
        if (iGuiButton.getId() == 1) {
            MinecraftInstance.mc.displayGuiScreen(this.prevGui);
        }
    }

    @Override
    public void keyTyped(char c, int n) {
        try {
        if (1 == n) {
            MinecraftInstance.mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(c, n);
    
        } catch (Throwable recoveryFailure) {
            throw GuiServerStatus.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public GuiServerStatus(@NotNull IGuiScreen iGuiScreen) {
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "prevGui");
        this.prevGui = iGuiScreen;
        this.status = new HashMap();
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

