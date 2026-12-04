/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.color.Gident;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.recovered.custom.BlurBuffer;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ElementInfo(name="Target")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002J&\u0010(\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\b\u0010.\u001a\u00020/H\u0016J \u00100\u001a\u00020$2\u0006\u00101\u001a\u0002022\u0006\u0010&\u001a\u00020-2\u0006\u0010'\u001a\u00020-H\u0002J \u00103\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002J \u00104\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002J \u00105\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002J \u00106\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Target;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "()V", "animProgress", "", "getAnimProgress", "()F", "setAnimProgress", "(F)V", "blur", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "cfont", "decimalFormat", "Ljava/text/DecimalFormat;", "easingHealth", "fadeSpeed", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "fadeSpeed2", "fontRenderer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;", "kotlin.jvm.PlatformType", "getFontRenderer", "()Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;", "setFontRenderer", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;)V", "mainTarget", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "getMainTarget", "()Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "setMainTarget", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;)V", "modeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "outline", "shadow", "astro", "", "target", "width", "height", "calculateCompensation", "current", "delta", "", "speed", "", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "drawHead", "skin", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "liquidbounce", "nameless", "novoline", "wtf", "LiquidBounce"})
public final class Target
extends Element {
    public final ListValue modeValue = new ListValue("Style", new String[]{"Novoline", "LiquidBounce", "Astro", "WTF", "Nameless"}, "LiquidBounce");
    public final BoolValue shadow = new BoolValue("Shadow", true);
    public final BoolValue blur = new BoolValue("Blur ", true);
    public final BoolValue cfont = new BoolValue("CFont", false);
    public final BoolValue outline = new BoolValue("Outline", false);
    public final DecimalFormat decimalFormat = new DecimalFormat("##0.00", new DecimalFormatSymbols(Locale.ENGLISH));
    public final FloatValue fadeSpeed = new FloatValue("HP-FadeSpeed", 2.0f, 1.0f, 9.0f);
    public final FloatValue fadeSpeed2 = new FloatValue("FadeSpeed", 2.0f, 1.0f, 9.0f);
    public float easingHealth;
    public IFontRenderer fontRenderer = Fonts.font40;
    @Nullable
    public IEntityLivingBase mainTarget;
    public float animProgress;

    public final IFontRenderer getFontRenderer() {
        return this.fontRenderer;
    }

    public final void setFontRenderer(IFontRenderer iFontRenderer) {
        this.fontRenderer = iFontRenderer;
    }

    @Nullable
    public final IEntityLivingBase getMainTarget() {
        return this.mainTarget;
    }

    public final void setMainTarget(@Nullable IEntityLivingBase iEntityLivingBase) {
        this.mainTarget = iEntityLivingBase;
    }

    public final float getAnimProgress() {
        return this.animProgress;
    }

    public final void setAnimProgress(float f) {
        this.animProgress = f;
    }

    public final float calculateCompensation(float f, float f2, long l, int n) {
        float f3 = f2;
        long l2 = l;
        float f4 = f3 - f;
        if (Target.hzAKClJuHschEFls(l2, 1L) < 0) {
            l2 = 1L;
        }
        double d = 0.0;
        if (Target.LihACRFzXvOwYHaTM(f4, n) > 0) {
            double d2;
            if (Target.JGYiiuTOZrPWZwUxZXo((long)n * l2 / 16L, 0.25) < 0) {
                d2 = 0.5;
                {}
            } else {
                d2 = (long)n * l2 / 16L;
            }
            if (Target.jZKZkWZeZNXxdQOdi(f3 = (float)((double)f3 - (d = d2)), f) < 0) {
                f3 = f;
                {}
            }
        } else if (Target.jZKZkWZeZNXxdQOdi(f4, -n) < 0) {
            double d3;
            if (Target.JGYiiuTOZrPWZwUxZXo((long)n * l2 / 16L, 0.25) < 0) {
                d3 = 0.5;
                {}
            } else {
                d3 = (long)n * l2 / 16L;
            }
            if (Target.LihACRFzXvOwYHaTM(f3 = (float)((double)f3 + (d = d3)), f) > 0) {
                f3 = f;
                {}
            }
        } else {
            f3 = f;
        }
        return f3;
    }

    @Override
    @NotNull
    public Border drawElement() {
        boolean bl;
        String string;
        boolean bl2;
        float f;
        IEntityLivingBase iEntityLivingBase;
        if (((Boolean)this.cfont.get()).booleanValue()) {
            this.fontRenderer = Fonts.font35;
            {}
        } else {
            this.fontRenderer = MinecraftInstance.mc.getFontRendererObj();
        }
        Module module = LiquidBounce.INSTANCE.getModuleManager().get(KillAura.class);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        IEntityLivingBase iEntityLivingBase2 = ((KillAura)module).getTarget();
        if (iEntityLivingBase2 != null) {
            iEntityLivingBase = iEntityLivingBase2;
            {}
        } else {
            IEntityPlayerSP iEntityPlayerSP;
            if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
                iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                {}
            } else {
                iEntityPlayerSP = null;
            }
            iEntityLivingBase = iEntityPlayerSP;
        }
        IEntityLivingBase iEntityLivingBase3 = iEntityLivingBase;
        float f2 = 80.0f;
        String string2 = (String)this.modeValue.get();
        boolean bl3 = false;
        String string3 = string2;
        if (string3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string4 = string3.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
        if (string4.equals("novoline")) {
            f2 = 80.0f;
            {}
        } else {
            string2 = (String)this.modeValue.get();
            bl3 = false;
            String string5 = string2;
            if (string5 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string6 = string5.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string6, "(this as java.lang.String).toLowerCase()");
            if (string6.equals("astro")) {
                f2 = 90.0f;
                {}
            } else {
                string2 = (String)this.modeValue.get();
                bl3 = false;
                String string7 = string2;
                if (string7 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string8 = string7.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string8, "(this as java.lang.String).toLowerCase()");
                if (string8.equals("wtf")) {
                    f2 = 100.0f;
                    {}
                } else {
                    string2 = (String)this.modeValue.get();
                    bl3 = false;
                    String string9 = string2;
                    if (string9 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string10 = string9.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string10, "(this as java.lang.String).toLowerCase()");
                    if (string10.equals("nameless")) {
                        f2 = 100.0f;
                        {}
                    } else {
                        f2 = 128.0f;
                    }
                }
            }
        }
        float f3 = 34.0f;
        String string11 = (String)this.modeValue.get();
        boolean bl4 = false;
        String string12 = string11;
        if (string12 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string13 = string12.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string13, "(this as java.lang.String).toLowerCase()");
        if (string13.equals("novoline")) {
            f3 = 34.0f;
            {}
        } else {
            string11 = (String)this.modeValue.get();
            bl4 = false;
            String string14 = string11;
            if (string14 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string15 = string14.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string15, "(this as java.lang.String).toLowerCase()");
            if (string15.equals("astro")) {
                f3 = 40.0f;
                {}
            } else {
                string11 = (String)this.modeValue.get();
                bl4 = false;
                String string16 = string11;
                if (string16 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string17 = string16.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string17, "(this as java.lang.String).toLowerCase()");
                if (string17.equals("wtf")) {
                    f3 = 44.0f;
                    {}
                } else {
                    string11 = (String)this.modeValue.get();
                    bl4 = false;
                    String string18 = string11;
                    if (string18 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string19 = string18.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string19, "(this as java.lang.String).toLowerCase()");
                    if (string19.equals("nameless")) {
                        f3 = 36.0f;
                        {}
                    } else {
                        f3 = 36.0f;
                    }
                }
            }
        }
        if (iEntityLivingBase3 != null) {
            f = 0.0f;
            {}
        } else {
            f = 1.0f;
        }
        float f4 = f;
        Target target = this;
        float f5 = 2.0f;
        float f6 = 10.0f - ((Number)this.fadeSpeed2.get()).floatValue();
        float f7 = f4 - this.animProgress;
        float f8 = target.animProgress;
        Target target2 = target;
        boolean bl5 = false;
        float f9 = (float)Math.pow(f5, f6);
        target2.animProgress = f8 + f7 / f9 * (float)RenderUtils.deltaTime;
        this.animProgress = RangesKt.coerceIn(this.animProgress, 0.0f, 1.0f);
        if (iEntityLivingBase3 != null) {
            this.mainTarget = iEntityLivingBase3;
            {}
        } else if (Target.VayOkFcvYlJYS(this.animProgress, 1.0f) >= 0) {
            this.mainTarget = null;
        }
        if (this.mainTarget == null) {
            this.easingHealth = 0.0f;
            return new Border(0.0f, 0.0f, f2, f3);
        }
        String string20 = (String)this.modeValue.get();
        boolean bl6 = false;
        String string21 = string20;
        if (string21 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string22 = string21.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string22, "(this as java.lang.String).toLowerCase()");
        if (string22.equals("novoline")) {
            int n;
            int n2 = 38;
            IEntityLivingBase iEntityLivingBase4 = this.mainTarget;
            if (iEntityLivingBase4 == null) {
                Intrinsics.throwNpe();
            }
            String string23 = iEntityLivingBase4.getName();
            if (string23 != null) {
                string20 = string23;
                IFontRenderer iFontRenderer = MinecraftInstance.mc.getFontRendererObj();
                int n3 = n2;
                bl5 = false;
                bl2 = false;
                string = string20;
                bl = false;
                int n4 = iFontRenderer.getStringWidth(string);
                n2 = n3;
                n = n4;
                {}
            } else {
                n = 0;
            }
            f2 = RangesKt.coerceAtLeast(n2 + n, 80);
            {}
        } else {
            string20 = (String)this.modeValue.get();
            bl6 = false;
            String string24 = string20;
            if (string24 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string25 = string24.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string25, "(this as java.lang.String).toLowerCase()");
            if (string25.equals("astro")) {
                int n;
                int n5 = 38;
                IEntityLivingBase iEntityLivingBase5 = this.mainTarget;
                if (iEntityLivingBase5 == null) {
                    Intrinsics.throwNpe();
                }
                String string26 = iEntityLivingBase5.getName();
                if (string26 != null) {
                    string20 = string26;
                    IFontRenderer iFontRenderer = MinecraftInstance.mc.getFontRendererObj();
                    int n6 = n5;
                    bl5 = false;
                    bl2 = false;
                    string = string20;
                    bl = false;
                    int n7 = iFontRenderer.getStringWidth(string);
                    n5 = n6;
                    n = n7;
                    {}
                } else {
                    n = 0;
                }
                f2 = RangesKt.coerceAtLeast(n5 + n, 90);
                {}
            } else {
                string20 = (String)this.modeValue.get();
                bl6 = false;
                String string27 = string20;
                if (string27 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string28 = string27.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string28, "(this as java.lang.String).toLowerCase()");
                if (string28.equals("wtf")) {
                    int n;
                    int n8 = 38;
                    IEntityLivingBase iEntityLivingBase6 = this.mainTarget;
                    if (iEntityLivingBase6 == null) {
                        Intrinsics.throwNpe();
                    }
                    String string29 = iEntityLivingBase6.getName();
                    if (string29 != null) {
                        string20 = string29;
                        IFontRenderer iFontRenderer = MinecraftInstance.mc.getFontRendererObj();
                        int n9 = n8;
                        bl5 = false;
                        bl2 = false;
                        string = string20;
                        bl = false;
                        int n10 = iFontRenderer.getStringWidth(string);
                        n8 = n9;
                        n = n10;
                        {}
                    } else {
                        n = 0;
                    }
                    f2 = RangesKt.coerceAtLeast(n8 + n, 100);
                    {}
                } else {
                    string20 = (String)this.modeValue.get();
                    bl6 = false;
                    String string30 = string20;
                    if (string30 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string31 = string30.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string31, "(this as java.lang.String).toLowerCase()");
                    if (string31.equals("nameless")) {
                        int n;
                        int n11 = 38;
                        IEntityLivingBase iEntityLivingBase7 = this.mainTarget;
                        if (iEntityLivingBase7 == null) {
                            Intrinsics.throwNpe();
                        }
                        String string32 = iEntityLivingBase7.getName();
                        if (string32 != null) {
                            string20 = string32;
                            IFontRenderer iFontRenderer = MinecraftInstance.mc.getFontRendererObj();
                            int n12 = n11;
                            bl5 = false;
                            bl2 = false;
                            string = string20;
                            bl = false;
                            int n13 = iFontRenderer.getStringWidth(string);
                            n11 = n12;
                            n = n13;
                            {}
                        } else {
                            n = 0;
                        }
                        f2 = RangesKt.coerceAtLeast(n11 + n, 100);
                        {}
                    } else {
                        int n;
                        int n14 = 38;
                        IEntityLivingBase iEntityLivingBase8 = this.mainTarget;
                        if (iEntityLivingBase8 == null) {
                            Intrinsics.throwNpe();
                        }
                        String string33 = iEntityLivingBase8.getName();
                        if (string33 != null) {
                            string20 = string33;
                            IFontRenderer iFontRenderer = MinecraftInstance.mc.getFontRendererObj();
                            int n15 = n14;
                            bl5 = false;
                            bl2 = false;
                            string = string20;
                            bl = false;
                            int n16 = iFontRenderer.getStringWidth(string);
                            n14 = n15;
                            n = n16;
                            {}
                        } else {
                            n = 0;
                        }
                        f2 = RangesKt.coerceAtLeast(n14 + n, 100);
                    }
                }
            }
        }
        float f10 = this.animProgress;
        float f11 = this.animProgress;
        float f12 = f2 / 2.0f * f10;
        float f13 = f3 / 2.0f * f11;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)f12, (float)f13, 0.0f);
        GL11.glScalef((float)(1.0f - f10), (float)(1.0f - f11), (float)(1.0f - f10));
        string = (String)this.modeValue.get();
        bl = false;
        String string34 = string;
        if (string34 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String string35 = string34.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(string35, "(this as java.lang.String).toLowerCase()");
        if (string35.equals("novoline")) {
            IEntityLivingBase iEntityLivingBase9 = this.mainTarget;
            if (iEntityLivingBase9 == null) {
                Intrinsics.throwNpe();
            }
            this.novoline(iEntityLivingBase9, f2, f3);
            {}
        } else {
            string = (String)this.modeValue.get();
            bl = false;
            String string36 = string;
            if (string36 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string37 = string36.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string37, "(this as java.lang.String).toLowerCase()");
            if (string37.equals("astro")) {
                IEntityLivingBase iEntityLivingBase10 = this.mainTarget;
                if (iEntityLivingBase10 == null) {
                    Intrinsics.throwNpe();
                }
                this.astro(iEntityLivingBase10, f2, f3);
                {}
            } else {
                string = (String)this.modeValue.get();
                bl = false;
                String string38 = string;
                if (string38 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string39 = string38.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string39, "(this as java.lang.String).toLowerCase()");
                if (string39.equals("wtf")) {
                    IEntityLivingBase iEntityLivingBase11 = this.mainTarget;
                    if (iEntityLivingBase11 == null) {
                        Intrinsics.throwNpe();
                    }
                    this.wtf(iEntityLivingBase11, f2, f3);
                    {}
                } else {
                    string = (String)this.modeValue.get();
                    bl = false;
                    String string40 = string;
                    if (string40 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string41 = string40.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string41, "(this as java.lang.String).toLowerCase()");
                    if (string41.equals("nameless")) {
                        IEntityLivingBase iEntityLivingBase12 = this.mainTarget;
                        if (iEntityLivingBase12 == null) {
                            Intrinsics.throwNpe();
                        }
                        this.nameless(iEntityLivingBase12, f2, f3);
                        {}
                    } else {
                        IEntityLivingBase iEntityLivingBase13 = this.mainTarget;
                        if (iEntityLivingBase13 == null) {
                            Intrinsics.throwNpe();
                        }
                        this.liquidbounce(iEntityLivingBase13, f2, f3);
                    }
                }
            }
        }
        GL11.glPopMatrix();
        GlStateManager.func_179117_G();
        return new Border(0.0f, 0.0f, f2, f3);
    }

    public final void liquidbounce(IEntityLivingBase iEntityLivingBase, float f, float f2) {
        block21: {
            block23: {
                block22: {
                    if (iEntityLivingBase == null) break block21;
                    if (Target.UhviIbLiwfFZc(this.easingHealth, 0.0f) < 0 || Target.dsjTRKUMABWzchayqBh(this.easingHealth, iEntityLivingBase.getMaxHealth()) > 0) break block22;
                    float f3 = this.easingHealth - iEntityLivingBase.getHealth();
                    boolean bl = false;
                    if (Target.XpCuyEpBBw(Math.abs(f3), 0.01) >= 0) break block23;
                }
                this.easingHealth = iEntityLivingBase.getHealth();
            }
            RenderUtils.rectangle(0.0, 0.0, f, f2, new Color(0, 0, 0, 70).getRGB());
            if (((Boolean)this.shadow.get()).booleanValue()) {
                RenderUtils.drawShadowWithCustomAlpha(0.0f, 0.0f, (float)((double)f), (float)((double)f2), 255.0f);
            }
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea((float)(this.getRenderX() + 0.0), (float)(this.getRenderY() + 0.0), (float)((double)f), (float)((double)f2));
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            Color color = new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue());
            Color color2 = new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue());
            double d = 0.0;
            double d2 = f;
            double cfr_ignored_0 = -d * 2.0;
            RenderUtils.drawGradientSideways(d, (double)f2 - 2.0, d + (double)(this.easingHealth / iEntityLivingBase.getMaxHealth()) * d2, f2, color2.getRGB(), color.getRGB());
            Target target = this;
            float f4 = 2.0f;
            float f5 = 10.0f - ((Number)this.fadeSpeed.get()).floatValue();
            float f6 = iEntityLivingBase.getHealth() - this.easingHealth;
            float f7 = target.easingHealth;
            Target target2 = target;
            boolean bl = false;
            float f8 = (float)Math.pow(f4, f5);
            target2.easingHealth = f7 + f6 / f8 * (float)RenderUtils.deltaTime;
            String string = iEntityLivingBase.getName();
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                bl = false;
                String string3 = string2;
                boolean bl3 = false;
                this.fontRenderer.drawStringWithShadow(string3, 36, 7, 0xFFFFFF);
                {}
            }
            StringBuilder stringBuilder = new StringBuilder().append("Distance: ");
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            this.fontRenderer.drawStringWithShadow(stringBuilder.append(this.decimalFormat.format(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, iEntityLivingBase))).toString(), 36, 19, 0xFFFFFF);
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(iEntityPlayerSP2.getUniqueID());
            if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
            }
            if (iNetworkPlayerInfo != null) {
                float f9;
                float f10;
                IResourceLocation iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
                float f11 = iEntityLivingBase.getHurtTime();
                if (iEntityLivingBase.getHurtTime() != 0) {
                    f10 = Minecraft.func_71410_x().field_71428_T.field_194147_b;
                    {}
                } else {
                    f10 = 0.0f;
                }
                float f12 = f11 - f10;
                float f13 = f12 / 10.0f;
                GL11.glColor4f(1.0f, (float)(1.0f - f13), (float)(1.0f - f13), 1.0f);
                if (Target.UhviIbLiwfFZc(f13, 0.0f) == 0) {
                    f9 = 1.0f;
                    {}
                } else if (Target.UhviIbLiwfFZc(f13, 0.5f) < 0) {
                    f9 = 1.0f - 0.2f * f13 * 2.0f;
                    {}
                } else {
                    f9 = 0.8f + 0.2f * (f13 - 0.5f) * 2.0f;
                }
                float f14 = f9;
                int n = 30;
                GL11.glPushMatrix();
                GL11.glScalef((float)f14, (float)f14, (float)f14);
                GL11.glTranslatef((float)((float)n * 0.5f * (1.0f - f14) / f14), (float)((float)n * 0.5f * (1.0f - f14) / f14), 0.0f);
                MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
                RenderUtils.drawScaledCustomSizeModalRect(2, 2, 8.0f, 8.0f, 8, 8, n, n, 64.0f, 64.0f);
                GL11.glPopMatrix();
            }
        }
    }

    public final void novoline(IEntityLivingBase iEntityLivingBase, float f, float f2) {
        block23: {
            int n;
            block25: {
                block24: {
                    if (iEntityLivingBase == null) break block23;
                    if (Target.LcwXycCUbqz(this.easingHealth, 0.0f) < 0 || Target.UEUoLyVbPDzJOExymn(this.easingHealth, iEntityLivingBase.getMaxHealth()) > 0) break block24;
                    float f3 = this.easingHealth - iEntityLivingBase.getHealth();
                    boolean bl = false;
                    if (Target.eMVdvQpUdBpUeNaLJg(Math.abs(f3), 0.01) >= 0) break block25;
                }
                this.easingHealth = iEntityLivingBase.getHealth();
            }
            Color color = new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue());
            Color color2 = new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue());
            double d = f;
            double d2 = f2;
            int n2 = new Color(0, 0, 0, 30).getRGB();
            if (((Boolean)this.outline.get()).booleanValue()) {
                n = RenderUtils.reAlpha(color.getRGB(), 0.4f);
                {}
            } else {
                n = new Color(0, 0, 0, 80).getRGB();
            }
            RenderUtils.rectangleBordered(0.0, 0.0, d, d2, 0.5, n2, n);
            if (((Boolean)this.shadow.get()).booleanValue()) {
                RenderUtils.drawShadowWithCustomAlpha(0.0f, 0.0f, (float)((double)f), (float)((double)f2), 255.0f);
            }
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea((float)(this.getRenderX() + 0.0), (float)(this.getRenderY() + 0.0), (float)((double)f), (float)((double)f2));
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            RenderUtils.rectangle(36.0, 17.0, (double)f - 4.0, 27.0, new Color(35, 35, 35, 20).getRGB());
            RenderUtils.drawGradientSideways(36.0, 17.0, 36.0 + (double)(this.easingHealth / iEntityLivingBase.getMaxHealth() * (f - 40.0f)), 27.0, color2.getRGB(), color.getRGB());
            this.fontRenderer.drawCenteredString(String.valueOf((float)((int)((double)(iEntityLivingBase.getHealth() / iEntityLivingBase.getMaxHealth()) * 1000.0)) / 10.0f) + "%", 36.0f + (f - 40.0f) / 2.0f, 19.0f, -1, true);
            Target target = this;
            float f4 = 2.0f;
            float f5 = 10.0f - ((Number)this.fadeSpeed.get()).floatValue();
            float f6 = iEntityLivingBase.getHealth() - this.easingHealth;
            float f7 = target.easingHealth;
            Target target2 = target;
            boolean bl = false;
            float f8 = (float)Math.pow(f4, f5);
            target2.easingHealth = f7 + f6 / f8 * (float)RenderUtils.deltaTime;
            String string = iEntityLivingBase.getName();
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                bl = false;
                String string3 = string2;
                boolean bl3 = false;
                this.fontRenderer.drawStringWithShadow(string3, 36, 5, 0xFFFFFF);
                {}
            }
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(iEntityPlayerSP.getUniqueID());
            if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
            }
            if (iNetworkPlayerInfo != null) {
                float f9;
                float f10;
                IResourceLocation iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
                float f11 = iEntityLivingBase.getHurtTime();
                if (iEntityLivingBase.getHurtTime() != 0) {
                    f10 = Minecraft.func_71410_x().field_71428_T.field_194147_b;
                    {}
                } else {
                    f10 = 0.0f;
                }
                float f12 = f11 - f10;
                float f13 = f12 / 10.0f;
                GL11.glColor4f(1.0f, (float)(1.0f - f13), (float)(1.0f - f13), 1.0f);
                if (Target.LcwXycCUbqz(f13, 0.0f) == 0) {
                    f9 = 1.0f;
                    {}
                } else if (Target.LcwXycCUbqz(f13, 0.5f) < 0) {
                    f9 = 1.0f - 0.2f * f13 * 2.0f;
                    {}
                } else {
                    f9 = 0.8f + 0.2f * (f13 - 0.5f) * 2.0f;
                }
                float f14 = f9;
                int n3 = 30;
                GL11.glPushMatrix();
                GL11.glScalef((float)f14, (float)f14, (float)f14);
                GL11.glTranslatef((float)((float)n3 * 0.5f * (1.0f - f14) / f14), (float)((float)n3 * 0.5f * (1.0f - f14) / f14), 0.0f);
                MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
                RenderUtils.drawScaledCustomSizeModalRect(2, 2, 8.0f, 8.0f, 8, 8, n3, n3, 64.0f, 64.0f);
                GL11.glPopMatrix();
            }
        }
    }

    public final void astro(IEntityLivingBase iEntityLivingBase, float f, float f2) {
        block14: {
            block16: {
                block15: {
                    if (iEntityLivingBase == null) break block14;
                    if (Target.BkzyHjLUAAg(this.easingHealth, 0.0f) < 0 || Target.CRNjLxBRmsiq(this.easingHealth, iEntityLivingBase.getMaxHealth()) > 0) break block15;
                    float f3 = this.easingHealth - iEntityLivingBase.getHealth();
                    boolean bl = false;
                    if (Target.cCsHciJGVwjzYTPip(Math.abs(f3), 0.01) >= 0) break block16;
                }
                this.easingHealth = iEntityLivingBase.getHealth();
            }
            Color color = new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue());
            Color color2 = new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue());
            RenderUtils.rectangle(0.0, 0.0, f, f2, new Color(0, 0, 0, 120).getRGB());
            if (((Boolean)this.shadow.get()).booleanValue()) {
                RenderUtils.drawShadowWithCustomAlpha(0.0f, 0.0f, (float)((double)f), (float)((double)f2), 255.0f);
            }
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea((float)(this.getRenderX() + 0.0), (float)(this.getRenderY() + 0.0), (float)((double)f), (float)((double)f2));
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            RenderUtils.rectangle(2.0, (double)f2 - 6.0, 2.0 + (double)(f - 4.0f), (double)f2 - 2.0, new Color(25, 25, 25, 70).getRGB());
            RenderUtils.drawGradientSideways(2.0, (double)f2 - 6.0, 2.0 + (double)(this.easingHealth / iEntityLivingBase.getMaxHealth() * (f - 4.0f)), (double)f2 - 2.0, color2.getRGB(), color.getRGB());
            Target target = this;
            float f4 = 2.0f;
            float f5 = 10.0f - ((Number)this.fadeSpeed.get()).floatValue();
            float f6 = iEntityLivingBase.getHealth() - this.easingHealth;
            float f7 = target.easingHealth;
            Target target2 = target;
            boolean bl = false;
            float f8 = (float)Math.pow(f4, f5);
            target2.easingHealth = f7 + f6 / f8 * (float)RenderUtils.deltaTime;
            String string = iEntityLivingBase.getName();
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                bl = false;
                String string3 = string2;
                boolean bl3 = false;
                this.fontRenderer.drawStringWithShadow(string3, 34, 5, 0xFFFFFF);
                {}
            }
            if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
                if (iNetworkPlayerInfo != null) {
                    IResourceLocation iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
                    this.drawHead(iResourceLocation, 30, 30);
                    {}
                }
            } else {
                INetworkPlayerInfo iNetworkPlayerInfo;
                IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if ((iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(iEntityPlayerSP.getUniqueID())) != null) {
                    IResourceLocation iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
                    this.drawHead(iResourceLocation, 30, 30);
                }
            }
        }
    }

    public final void wtf(IEntityLivingBase iEntityLivingBase, float f, float f2) {
        block7: {
            block9: {
                block8: {
                    if (iEntityLivingBase == null) break block7;
                    if (Target.qEuVmXQTgZDH(this.easingHealth, 0.0f) < 0 || Target.uNekUkGFGC(this.easingHealth, iEntityLivingBase.getMaxHealth()) > 0) break block8;
                    float f3 = this.easingHealth - iEntityLivingBase.getHealth();
                    boolean bl = false;
                    if (Target.SlMnbFIDUeIiQ(Math.abs(f3), 0.01) >= 0) break block9;
                }
                this.easingHealth = iEntityLivingBase.getHealth();
            }
            Color color = new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue());
            Color color2 = new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue());
            if (((Boolean)this.shadow.get()).booleanValue()) {
                RenderUtils.drawShadowWithCustomAlpha(0.0f, 0.0f, (float)((double)f), (float)((double)f2), 255.0f);
            }
            RenderUtils.rectangleBordered(0.0, 0.0, f, f2, 1.0, new Color(95, 95, 95, 255).getRGB(), new Color(0, 0, 0, 255).getRGB());
            RenderUtils.rectangleBordered(1.5, 1.5, (double)f - 1.5, (double)f2 - 1.5, 1.0, new Color(45, 45, 45, 255).getRGB(), new Color(65, 65, 65, 255).getRGB());
            double d = 6.0;
            double d2 = (double)f - d * 2.0;
            RenderUtils.rectangle(d - 0.5, 15.5, d + d2 + 0.5, 26.5, new Color(25, 25, 25, 255).getRGB());
            RenderUtils.drawGradientSideways(d, 16.0, d + (double)(this.easingHealth / iEntityLivingBase.getMaxHealth()) * d2, 26.0, color2.getRGB(), color.getRGB());
            Fonts.font35.drawCenteredString(String.valueOf((float)((int)(iEntityLivingBase.getHealth() * 10.0f)) / 10.0f) + " HP", f / 2.0f, 19.0f, -1, true);
            Target target = this;
            float f4 = 2.0f;
            float f5 = 10.0f - ((Number)this.fadeSpeed.get()).floatValue();
            float f6 = iEntityLivingBase.getHealth() - this.easingHealth;
            float f7 = target.easingHealth;
            Target target2 = target;
            boolean bl = false;
            float f8 = (float)Math.pow(f4, f5);
            target2.easingHealth = f7 + f6 / f8 * (float)RenderUtils.deltaTime;
            String string = iEntityLivingBase.getName();
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                bl = false;
                String string3 = string2;
                boolean bl3 = false;
                this.fontRenderer.drawStringWithShadow(string3, (int)d + 2, 6, 0xFFFFFF);
                {}
            }
            StringBuilder stringBuilder = new StringBuilder().append("Distance: ");
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            this.fontRenderer.drawStringWithShadow(stringBuilder.append((int)iEntityPlayerSP.getDistanceToEntity(iEntityLivingBase)).append("m").toString(), (int)d + 2, 30, 0xFFFFFF);
        }
    }

    public final void nameless(IEntityLivingBase iEntityLivingBase, float f, float f2) {
        block21: {
            block23: {
                block22: {
                    if (iEntityLivingBase == null) break block21;
                    if (Target.rBzoKlumBcTGxzV(this.easingHealth, 0.0f) < 0 || Target.rShIPpOVEAYjb(this.easingHealth, iEntityLivingBase.getMaxHealth()) > 0) break block22;
                    float f3 = this.easingHealth - iEntityLivingBase.getHealth();
                    boolean bl = false;
                    if (Target.CTeeKXaemHyTRza(Math.abs(f3), 0.01) >= 0) break block23;
                }
                this.easingHealth = iEntityLivingBase.getHealth();
            }
            RenderUtils.drawRoundedRect(0.0f, 0.0f, f, f2, 2, new Color(0, 0, 0, 100).getRGB());
            if (((Boolean)this.shadow.get()).booleanValue()) {
                RenderUtils.drawShadowWithCustomAlpha(0.0f, 0.0f, (float)((double)f), (float)((double)f2), 255.0f);
            }
            if (((Boolean)this.blur.get()).booleanValue()) {
                GL11.glTranslated((double)(-this.getRenderX()), (double)(-this.getRenderY()), 0.0);
                BlurBuffer.blurArea((float)(this.getRenderX() + 0.0), (float)(this.getRenderY() + 0.0), (float)((double)f), (float)((double)f2));
                GL11.glTranslated((double)this.getRenderX(), (double)this.getRenderY(), 0.0);
            }
            Color color = new Color(((Number)Gident.redValue.get()).intValue(), ((Number)Gident.greenValue.get()).intValue(), ((Number)Gident.blueValue.get()).intValue());
            Color color2 = new Color(((Number)Gident.redValue2.get()).intValue(), ((Number)Gident.greenValue2.get()).intValue(), ((Number)Gident.blueValue2.get()).intValue());
            double d = 2.0;
            double d2 = (double)f - d * 2.0;
            RenderUtils.drawGradientSideways(d, (double)f2 - 3.0, d + (double)(this.easingHealth / iEntityLivingBase.getMaxHealth()) * d2, (double)f2 - 2.0, color2.getRGB(), color.getRGB());
            Target target = this;
            float f4 = 2.0f;
            float f5 = 10.0f - ((Number)this.fadeSpeed.get()).floatValue();
            float f6 = iEntityLivingBase.getHealth() - this.easingHealth;
            float f7 = target.easingHealth;
            Target target2 = target;
            boolean bl = false;
            float f8 = (float)Math.pow(f4, f5);
            target2.easingHealth = f7 + f6 / f8 * (float)RenderUtils.deltaTime;
            String string = iEntityLivingBase.getName();
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                bl = false;
                String string3 = string2;
                boolean bl3 = false;
                this.fontRenderer.drawStringWithShadow(string3, 34, 7, 0xFFFFFF);
                {}
            }
            StringBuilder stringBuilder = new StringBuilder().append("Distance: ");
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
                Intrinsics.throwNpe();
            }
            this.fontRenderer.drawStringWithShadow(stringBuilder.append(this.decimalFormat.format(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, iEntityLivingBase))).toString(), 34, 19, 0xFFFFFF);
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
                Intrinsics.throwNpe();
            }
            INetworkPlayerInfo iNetworkPlayerInfo = iINetHandlerPlayClient.getPlayerInfo(iEntityPlayerSP2.getUniqueID());
            if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
                iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityLivingBase.getUniqueID());
            }
            if (iNetworkPlayerInfo != null) {
                float f9;
                float f10;
                IResourceLocation iResourceLocation = iNetworkPlayerInfo.getLocationSkin();
                float f11 = iEntityLivingBase.getHurtTime();
                if (iEntityLivingBase.getHurtTime() != 0) {
                    f10 = Minecraft.func_71410_x().field_71428_T.field_194147_b;
                    {}
                } else {
                    f10 = 0.0f;
                }
                float f12 = f11 - f10;
                float f13 = f12 / 10.0f;
                GL11.glColor4f(1.0f, (float)(1.0f - f13), (float)(1.0f - f13), 1.0f);
                if (Target.rBzoKlumBcTGxzV(f13, 0.0f) == 0) {
                    f9 = 1.0f;
                    {}
                } else if (Target.rBzoKlumBcTGxzV(f13, 0.5f) < 0) {
                    f9 = 1.0f - 0.2f * f13 * 2.0f;
                    {}
                } else {
                    f9 = 0.8f + 0.2f * (f13 - 0.5f) * 2.0f;
                }
                float f14 = f9;
                int n = 30;
                GL11.glPushMatrix();
                GL11.glScalef((float)f14, (float)f14, (float)f14);
                GL11.glTranslatef((float)((float)n * 0.5f * (1.0f - f14) / f14), (float)((float)n * 0.5f * (1.0f - f14) / f14), 0.0f);
                MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
                RenderUtils.drawScaledCustomSizeModalRect(2, 2, 8.0f, 8.0f, 8, 8, n, n, 64.0f, 64.0f);
                GL11.glPopMatrix();
            }
        }
    }

    public final void drawHead(IResourceLocation iResourceLocation, int n, int n2) {
        MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtils.drawScaledCustomSizeModalRect(2, 2, 8.0f, 8.0f, 8, 8, n, n2, 64.0f, 64.0f);
    }

    public Target() {
        super(0.0, 0.0, 0.0f, null, 15, null);
    }

    private static int hzAKClJuHschEFls(long l, long l2) { return l > l2 ? 1 : (l == l2 ? 0 : -1); }

    private static int LihACRFzXvOwYHaTM(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int jZKZkWZeZNXxdQOdi(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int JGYiiuTOZrPWZwUxZXo(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int VayOkFcvYlJYS(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int dsjTRKUMABWzchayqBh(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int UhviIbLiwfFZc(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int XpCuyEpBBw(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int UEUoLyVbPDzJOExymn(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int LcwXycCUbqz(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int eMVdvQpUdBpUeNaLJg(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int CRNjLxBRmsiq(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int BkzyHjLUAAg(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int cCsHciJGVwjzYTPip(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int uNekUkGFGC(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int qEuVmXQTgZDH(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int SlMnbFIDUeIiQ(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }

    private static int rShIPpOVEAYjb(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int rBzoKlumBcTGxzV(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int CTeeKXaemHyTRza(double d, double d2) { return d < d2 ? -1 : (d == d2 ? 0 : 1); }
}

