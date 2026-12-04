/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.fun;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Derp", description="Makes it look like you were derping around.", category=ModuleCategory.FUN)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/fun/Derp;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "currentSpin", "", "headlessValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "incrementValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "rotation", "", "getRotation", "()[F", "spinnyValue", "LiquidBounce"})
public final class Derp
extends Module {
    public final BoolValue headlessValue = new BoolValue("Headless", false);
    public final BoolValue spinnyValue = new BoolValue("Spinny", false);
    public final FloatValue incrementValue = new FloatValue("Increment", 1.0f, 0.0f, 50.0f);
    public float currentSpin;

    @NotNull
    public final float[] getRotation() {
        float[] fArray = new float[2];
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        fArray[0] = iEntityPlayerSP.getRotationYaw() + (float)(Math.random() * 360.0 - 180.0);
        fArray[1] = (float)(Math.random() * 180.0 - 90.0);
        float[] fArray2 = fArray;
        if (((Boolean)this.headlessValue.get()).booleanValue()) {
            fArray2[1] = 180.0f;
        }
        if (((Boolean)this.spinnyValue.get()).booleanValue()) {
            fArray2[0] = this.currentSpin + ((Number)this.incrementValue.get()).floatValue();
            this.currentSpin = fArray2[0];
        }
        return fArray2;
    }
}

