/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.Backend;
import net.ccbluex.liquidbounce.recovered.custom.SoundPlayer;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.NotifyType;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0016\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010<2\u0006\u0010@\u001a\u00020\u0012H\u0016J\b\u0010A\u001a\u00020\u0005H\u0016J\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020CH\u0016J\u0010\u0010E\u001a\u00020C2\u0006\u00103\u001a\u00020\u0005H\u0016J\u0006\u0010F\u001a\u00020CR$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u001a\u0010!\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR$\u0010#\u001a\u00020$2\u0006\u0010#\u001a\u00020$@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0018R\u001a\u0010,\u001a\u00020\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001a\u0010/\u001a\u00020\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001c\"\u0004\b1\u0010\u001eR$\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\tR\u0016\u00106\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b7\u0010\u0014R\u0011\u00108\u001a\u00020\u00128F\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u0014R\u001e\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030<0;8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b=\u0010>\u00a8\u0006G"}, d2={"Lnet/ccbluex/liquidbounce/features/module/Module;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "Lnet/ccbluex/liquidbounce/event/Listenable;", "()V", "array", "", "getArray", "()Z", "setArray", "(Z)V", "canEnable", "category", "Lnet/ccbluex/liquidbounce/features/module/ModuleCategory;", "getCategory", "()Lnet/ccbluex/liquidbounce/features/module/ModuleCategory;", "setCategory", "(Lnet/ccbluex/liquidbounce/features/module/ModuleCategory;)V", "colorlessTagName", "", "getColorlessTagName", "()Ljava/lang/String;", "description", "getDescription", "setDescription", "(Ljava/lang/String;)V", "higt", "", "getHigt", "()F", "setHigt", "(F)V", "hue", "getHue", "isSupported", "setSupported", "keyBind", "", "getKeyBind", "()I", "setKeyBind", "(I)V", "name", "getName", "setName", "slide", "getSlide", "setSlide", "slideStep", "getSlideStep", "setSlideStep", "value", "state", "getState", "setState", "tag", "getTag", "tagName", "getTagName", "values", "", "Lnet/ccbluex/liquidbounce/value/Value;", "getValues", "()Ljava/util/List;", "getValue", "valueName", "handleEvents", "onDisable", "", "onEnable", "onToggle", "toggle", "LiquidBounce"})
public class Module
extends MinecraftInstance
implements Listenable {
    public boolean isSupported;
    @NotNull
    public String name;
    @NotNull
    public String description;
    public float higt;
    @NotNull
    public ModuleCategory category;
    public int keyBind;
    public boolean array = true;
    public final boolean canEnable;
    public float slideStep;
    public boolean state;
    public final float hue;
    public float slide;

    public final boolean isSupported() {
        return this.isSupported;
    }

    public final void setSupported(boolean bl) {
        this.isSupported = bl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.name = string;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "<set-?>");
        this.description = string;
    }

    public final float getHigt() {
        return this.higt;
    }

    public final void setHigt(float f) {
        this.higt = f;
    }

    @NotNull
    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final void setCategory(@NotNull ModuleCategory moduleCategory) {
        Intrinsics.checkParameterIsNotNull((Object)moduleCategory, "<set-?>");
        this.category = moduleCategory;
    }

    public final int getKeyBind() {
        return this.keyBind;
    }

    public final void setKeyBind(int n) {
        this.keyBind = n;
        if (!LiquidBounce.INSTANCE.isStarting()) {
            LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().modulesConfig);
        }
    }

    public final boolean getArray() {
        return this.array;
    }

    public final void setArray(boolean bl) {
        this.array = bl;
        if (!LiquidBounce.INSTANCE.isStarting()) {
            LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().modulesConfig);
        }
    }

    public final float getSlideStep() {
        return this.slideStep;
    }

    public final void setSlideStep(float f) {
        this.slideStep = f;
    }

    public final boolean getState() {
        return this.state;
    }

    public final void setState(boolean bl) {
        if (this.state == bl) {
            return;
        }
        this.onToggle(bl);
        if (!LiquidBounce.INSTANCE.isStarting()) {
            NotifyType notifyType;
            String string;
            float f = LiquidBounce.INSTANCE.getModuleManager().getToggleVolume();
            if (Module.zYJLPGWryreCBlSLvdP(f, 1.0f) == 0) {
                if (bl) {
                    MinecraftInstance.mc.getSoundHandler().playSound("minecraft:block.anvil.break", 0.1f);
                    {}
                } else {
                    MinecraftInstance.mc.getSoundHandler().playSound("minecraft:block.anvil.break", 0.1f);
                    {}
                }
            } else if (Module.zYJLPGWryreCBlSLvdP(f, 2.0f) == 0) {
                if (bl) {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.ENABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                } else {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.DISABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                }
            } else if (Module.zYJLPGWryreCBlSLvdP(f, 3.0f) == 0) {
                if (bl) {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.WINTERENABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                } else {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.WINTERDISABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                }
            } else if (Module.zYJLPGWryreCBlSLvdP(f, 4.0f) == 0) {
                if (bl) {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.PRIDEENABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                } else {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.PRIDEDISABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                }
            } else if (Module.zYJLPGWryreCBlSLvdP(f, 5.0f) == 0) {
                if (bl) {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.SIGMAENABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                } else {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.SIGMAEDISABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                }
            } else if (Module.zYJLPGWryreCBlSLvdP(f, 6.0f) == 0) {
                if (bl) {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.SINKAENABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                } else {
                    new SoundPlayer().playSound(SoundPlayer.SoundType.SINKDISABLE, LiquidBounce.INSTANCE.getModuleManager().getToggleVolume());
                    {}
                }
            }
            HUD hUD = LiquidBounce.INSTANCE.getHud();
            StringBuilder stringBuilder = new StringBuilder();
            if (bl) {
                string = "Enabled ";
                {}
            } else {
                string = "Disabled ";
            }
            String string2 = stringBuilder.append(string).append(this.name).toString();
            if (bl) {
                notifyType = NotifyType.SUCCESS;
                {}
            } else {
                notifyType = NotifyType.ERROR;
            }
            hUD.addNotification(new Notification("Notification", string2, notifyType, 0, 0, 24, null));
        }
        if (bl) {
            this.onEnable();
            if (this.canEnable) {
                this.state = true;
                {}
            }
        } else {
            this.onDisable();
            this.state = false;
        }
        LiquidBounce.INSTANCE.getFileManager().saveConfig(LiquidBounce.INSTANCE.getFileManager().modulesConfig);
    }

    public final float getHue() {
        return this.hue;
    }

    public final float getSlide() {
        return this.slide;
    }

    public final void setSlide(float f) {
        this.slide = f;
    }

    @Nullable
    public String getTag() {
        return null;
    }

    @NotNull
    public final String getTagName() {
        String string;
        StringBuilder stringBuilder = new StringBuilder().append(this.name);
        if (this.getTag() == null) {
            string = "";
            {}
        } else {
            string = " \u00a77" + this.getTag();
        }
        return stringBuilder.append(string).toString();
    }

    @NotNull
    public final String getColorlessTagName() {
        String string;
        StringBuilder stringBuilder = new StringBuilder().append(this.name);
        if (this.getTag() == null) {
            string = "";
            {}
        } else {
            string = " " + ColorUtils.stripColor(this.getTag());
        }
        return stringBuilder.append(string).toString();
    }

    public final void toggle() {
        boolean bl;
        if (!this.state) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        this.setState(bl);
    }

    public void onToggle(boolean bl) {
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    @Nullable
    public Value<?> getValue(@NotNull String string) {
        Object v0;
        block2: {
            Intrinsics.checkParameterIsNotNull(string, "valueName");
            Iterable iterable = this.getValues();
            boolean bl = false;
            Iterable iterable2 = iterable;
            boolean bl2 = false;
            for (Object t : iterable2) {
                Value value = (Value)t;
                boolean bl3 = false;
                if (!StringsKt.equals(value.getName(), string, true)) continue;
                v0 = t;
                {}
                break block2;
            }
            v0 = null;
        }
        return (Value<?>)v0;
    }

    @NotNull
    public List<Value<?>> getValues() {
        try {
            Field[] fields = this.getClass().getDeclaredFields();
            List<Object> candidates = new ArrayList<>(fields.length);
            for (Field field : fields) {
                field.setAccessible(true);
                candidates.add(field.get(this));
            }
            List<Value<?>> values = new ArrayList<>();
            for (Object candidate : candidates) {
                if (candidate instanceof Value && ((Value<?>)candidate).isSupported()) {
                    values.add((Value<?>)candidate);
                }
            }
            return values;
        } catch (Throwable recoveryFailure) {
            throw Module.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    @Override
    public boolean handleEvents() {
        return this.state;
    }

    public Module() {
        ModuleInfo moduleInfo = this.getClass().getAnnotation(ModuleInfo.class);
        if (moduleInfo == null) {
            Intrinsics.throwNpe();
        }
        ModuleInfo moduleInfo2 = moduleInfo;
        this.name = moduleInfo2.name();
        this.description = moduleInfo2.description();
        this.category = moduleInfo2.category();
        this.setKeyBind(moduleInfo2.keyBind());
        this.setArray(moduleInfo2.array());
        this.canEnable = moduleInfo2.canEnable();
        this.isSupported = ArraysKt.contains(moduleInfo2.supportedVersions(), Backend.INSTANCE.getREPRESENTED_BACKEND_VERSION());
        this.hue = (float)Math.random();
    }

    private static int zYJLPGWryreCBlSLvdP(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

