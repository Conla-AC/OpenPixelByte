/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.RenderWings;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Wings", category=ModuleCategory.RENDER, description="skid fdp")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/Wings;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "CB", "Lnet/ccbluex/liquidbounce/value/Value;", "", "getCB", "()Lnet/ccbluex/liquidbounce/value/Value;", "CG", "getCG", "CR", "getCR", "ColourType", "Lnet/ccbluex/liquidbounce/value/ListValue;", "getColourType", "()Lnet/ccbluex/liquidbounce/value/ListValue;", "onlyThirdPerson", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "wingStyle", "getWingStyle", "setWingStyle", "(Lnet/ccbluex/liquidbounce/value/ListValue;)V", "onRenderPlayer", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "LiquidBounce"})
public final class Wings
extends Module {
    public final BoolValue onlyThirdPerson = new BoolValue("OnlyThirdPerson", true);
    @NotNull
    public final ListValue ColourType = new ListValue("Color Type", new String[]{"Custom", "Chroma", "None"}, "Chroma");
    @NotNull
    public final Value<Integer> CR = new IntegerValue("R", 255, 0, 255).displayable(new Wings$RecoveredAnonymous1(this));
    @NotNull
    public final Value<Integer> CG = new IntegerValue("G", 255, 0, 255).displayable(new Wings$RecoveredAnonymous2(this));
    @NotNull
    public final Value<Integer> CB = new IntegerValue("B", 255, 0, 255).displayable(new Wings$RecoveredAnonymous3(this));
    @NotNull
    public ListValue wingStyle = new ListValue("WingStyle", new String[]{"Dragon", "Simple"}, "Dragon");

    @NotNull
    public final ListValue getColourType() {
        return this.ColourType;
    }

    @NotNull
    public final Value<Integer> getCR() {
        return this.CR;
    }

    @NotNull
    public final Value<Integer> getCG() {
        return this.CG;
    }

    @NotNull
    public final Value<Integer> getCB() {
        return this.CB;
    }

    @NotNull
    public final ListValue getWingStyle() {
        return this.wingStyle;
    }

    public final void setWingStyle(@NotNull ListValue listValue) {
        Intrinsics.checkParameterIsNotNull(listValue, "<set-?>");
        this.wingStyle = listValue;
    }

    @EventTarget
    public final void onRenderPlayer(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        if (((Boolean)this.onlyThirdPerson.get()).booleanValue() && MinecraftInstance.mc2.field_71474_y.field_74320_O == 0) {
            return;
        }
        RenderWings renderWings = new RenderWings();
        renderWings.renderWings(render3DEvent.getPartialTicks());
    }
}

