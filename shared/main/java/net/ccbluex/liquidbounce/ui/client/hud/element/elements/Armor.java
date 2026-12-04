/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementInfo(name="Armor")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/Armor;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;", "(DDFLnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V", "alignment", "Lnet/ccbluex/liquidbounce/value/ListValue;", "modeValue", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "LiquidBounce"})
public final class Armor
extends Element {
    public final ListValue modeValue;
    public final ListValue alignment;

    @Override
    @Nullable
    public Border drawElement() {
        Border border;
        if (MinecraftInstance.mc.getPlayerController().isNotCreative()) {
            int n;
            IRenderItem iRenderItem = MinecraftInstance.mc.getRenderItem();
            boolean bl = MinecraftInstance.mc2.field_71439_g.func_70055_a(Material.field_151586_h);
            String string = (String)this.modeValue.get();
            String string2 = (String)this.alignment.get();
            int n2 = 1;
            if (bl) {
                n = -10;
                {}
            } else {
                n = 0;
            }
            int n3 = n;
            RenderHelper.func_74520_c();
            boolean bl2 = false;
            for (int i = 3; i >= 0; --i) {
                IItemStack iItemStack;
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if ((iItemStack = iEntityPlayerSP.getInventory().getArmorInventory().get(i)) != null) {
                    {}
                } else {
                    if ("   ".length() != -" ".length()) continue;
                    return null;
                }
                iRenderItem.renderItemIntoGUI(iItemStack, -1, n3);
                iRenderItem.renderItemOverlays(MinecraftInstance.mc.getFontRendererObj(), iItemStack, -1, n3);
                if (StringsKt.equals(string, "Exhibition", true)) {
                    RenderUtils.drawExhiEnchants(iItemStack, -1, n3);
                    if (StringsKt.equals(string2, "Horizontal", true)) {
                        n2 += 16;
                        if ("   ".length() > " ".length()) continue;
                        return null;
                    }
                    if (!StringsKt.equals(string2, "Vertical", true)) continue;
                    n3 += 16;
                    if (5 != 0) continue;
                    return null;
                }
                if (StringsKt.equals(string2, "Horizontal", true)) {
                    n2 += 18;
                    if ("   ".length() == "   ".length()) continue;
                    return null;
                }
                if (!StringsKt.equals(string2, "Vertical", true)) continue;
                n3 += 18;
                if (4 != " ".length()) continue;
                return null;
            }
            if (StringsKt.equals(string, "Exhibition", true)) {
                IItemStack iItemStack;
                IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) {
                    Intrinsics.throwNpe();
                }
                if ((iItemStack = iEntityPlayerSP.getHeldItem()) != null && iItemStack.getItem() != null) {
                    iRenderItem.renderItemIntoGUI(iItemStack, -1, n3);
                    iRenderItem.renderItemOverlays(MinecraftInstance.mc.getFontRendererObj(), iItemStack, -1, n3);
                    RenderUtils.drawExhiEnchants(iItemStack, -1, n3);
                }
            }
            RenderHelper.func_74518_a();
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179140_f();
            GlStateManager.func_179129_p();
        }
        if (StringsKt.equals((String)this.modeValue.get(), "Exhibition", true)) {
            if (StringsKt.equals((String)this.alignment.get(), "Horizontal", true)) {
                border = new Border(0.0f, 0.0f, 80.0f, 17.0f);
                {}
            } else {
                border = new Border(0.0f, 0.0f, 18.0f, 80.0f);
                {}
            }
        } else if (StringsKt.equals((String)this.alignment.get(), "Horizontal", true)) {
            border = new Border(0.0f, 0.0f, 72.0f, 17.0f);
            {}
        } else {
            border = new Border(0.0f, 0.0f, 18.0f, 72.0f);
        }
        return border;
    }

    public Armor(double d, double d2, float f, @NotNull Side side) {
        super(recoveryCheckedConstructor1(d, side), d2, f, side);
        this.modeValue = new ListValue("Mode", new String[]{"LiquidBounce", "Exhibition"}, "Exhibition");
        this.alignment = new ListValue("Alignment", new String[]{"Horizontal", "Vertical"}, "Horizontal");
    }

    public Armor(double d, double d2, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? -8.0 : d), (((n & 2) != 0) ? 57.0 : d2), (((n & 4) != 0) ? 1.0f : f), (((n & 8) != 0) ? new Side(Side.Horizontal.MIDDLE, Side.Vertical.DOWN) : side));
    }

    public Armor() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    private static double recoveryCheckedConstructor1(double result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "side");
        return result;
    }
}

