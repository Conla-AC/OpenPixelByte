/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IShaderGroup;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.KeyEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.ScreenEvent;
import net.ccbluex.liquidbounce.event.TickEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="HUD", description="Toggles visibility of the HUD.", category=ModuleCategory.RENDER, array=false)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u001bH\u0007J\u0012\u0010\u001c\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u001dH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/HUD;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "Radius", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "getRadius", "()Lnet/ccbluex/liquidbounce/value/IntegerValue;", "blackHotbarValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "getBlackHotbarValue", "()Lnet/ccbluex/liquidbounce/value/BoolValue;", "blurValue", "fontChatValue", "getFontChatValue", "inventoryParticle", "getInventoryParticle", "toggleSoundValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "onKey", "", "event", "Lnet/ccbluex/liquidbounce/event/KeyEvent;", "onRender2D", "Lnet/ccbluex/liquidbounce/event/Render2DEvent;", "onScreen", "Lnet/ccbluex/liquidbounce/event/ScreenEvent;", "onTick", "Lnet/ccbluex/liquidbounce/event/TickEvent;", "onUpdate", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "Companion", "LiquidBounce"})
public final class HUD
extends Module {
    @NotNull
    public final BoolValue blackHotbarValue = new BoolValue("BlackHotbar", true);
    @NotNull
    public final BoolValue inventoryParticle = new BoolValue("InventoryParticle", false);
    public final BoolValue blurValue = new BoolValue("Blur", false);
    public final ListValue toggleSoundValue = new ListValue("ToggleSound", new String[]{"None", "Default", "Custom", "PixelByte", "Pride", "Sigma", "Sinka"}, "Custom");
    @NotNull
    public final BoolValue fontChatValue = new BoolValue("FontChat", false);
    @NotNull
    public final IntegerValue Radius = new IntegerValue("BlurRadius", 10, 1, 50);
    @NotNull
    public static final FloatValue rainbowStartValue;
    @NotNull
    public static final FloatValue rainbowStopValue;
    public static final Companion Companion;

    @NotNull
    public final BoolValue getBlackHotbarValue() {
        return this.blackHotbarValue;
    }

    @NotNull
    public final BoolValue getInventoryParticle() {
        return this.inventoryParticle;
    }

    @NotNull
    public final BoolValue getFontChatValue() {
        return this.fontChatValue;
    }

    @NotNull
    public final IntegerValue getRadius() {
        return this.Radius;
    }

    @EventTarget
    public final void onRender2D(@Nullable Render2DEvent render2DEvent) {
        if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            return;
        }
        LiquidBounce.INSTANCE.getHud().render(false);
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        LiquidBounce.INSTANCE.getHud().update();
    }

    @EventTarget
    public final void onTick(@NotNull TickEvent tickEvent) {
        Intrinsics.checkParameterIsNotNull(tickEvent, "event");
        LiquidBounce.INSTANCE.getModuleManager().setToggleVolume(ArraysKt.indexOf(this.toggleSoundValue.getValues(), this.toggleSoundValue.get()));
    }

    @EventTarget
    public final void onKey(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkParameterIsNotNull(keyEvent, "event");
        LiquidBounce.INSTANCE.getHud().handleKey('a', keyEvent.getKey());
    }

    @EventTarget(ignoreCondition=true)
    public final void onScreen(@NotNull ScreenEvent screenEvent) {
        Intrinsics.checkParameterIsNotNull(screenEvent, "event");
        if (MinecraftInstance.mc.getTheWorld() == null || MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (this.getState() && ((Boolean)this.blurValue.get()).booleanValue() && !MinecraftInstance.mc.getEntityRenderer().isShaderActive() && screenEvent.getGuiScreen() != null && !MinecraftInstance.classProvider.isGuiChat(screenEvent.getGuiScreen()) && !MinecraftInstance.classProvider.isGuiHudDesigner(screenEvent.getGuiScreen())) {
            MinecraftInstance.mc.getEntityRenderer().loadShader(MinecraftInstance.classProvider.createResourceLocation("liquidbounce//blur.json"));
            {}
        } else if (MinecraftInstance.mc.getEntityRenderer().getShaderGroup() != null) {
            IShaderGroup iShaderGroup = MinecraftInstance.mc.getEntityRenderer().getShaderGroup();
            if (iShaderGroup == null) {
                Intrinsics.throwNpe();
            }
            if (StringsKt.contains$default((CharSequence)iShaderGroup.getShaderGroupName(), "liquidbounce/blur.json", false, 2, null)) {
                MinecraftInstance.mc.getEntityRenderer().stopUseShader();
            }
        }
    }

    public HUD() {
        this.setState(true);
    }

    static {
        Companion = new Companion(null);
        rainbowStartValue = new FloatValue("RainbowStart", 0.55f, 0.0f, 1.0f);
        rainbowStopValue = new FloatValue("RainbowStop", 0.85f, 0.0f, 1.0f);
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/HUD$Companion;", "", "()V", "rainbowStartValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "getRainbowStartValue", "()Lnet/ccbluex/liquidbounce/value/FloatValue;", "rainbowStopValue", "getRainbowStopValue", "LiquidBounce"})
    public static final class Companion {
        @NotNull
        public final FloatValue getRainbowStartValue() {
            return rainbowStartValue;
        }

        @NotNull
        public final FloatValue getRainbowStopValue() {
            return rainbowStopValue;
        }

        public Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

