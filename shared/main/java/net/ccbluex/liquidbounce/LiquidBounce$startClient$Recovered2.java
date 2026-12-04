/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.utils.ClientUtils;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2={"<anonymous>", "", "invoke"})
public final class LiquidBounce$startClient$Recovered2
extends Lambda
implements kotlin.jvm.functions.Function0 {

    public static final LiquidBounce$startClient$Recovered2 INSTANCE = new LiquidBounce$startClient$Recovered2();

    public final void recoveryUnitInvokePrimitive() {
        try {
            LiquidBounce.INSTANCE.getClientRichPresence().setup();
            {}
        }
        catch (Throwable throwable) {
            ClientUtils.getLogger().error("Failed to setup Discord RPC.", throwable);
        }
    }

    public LiquidBounce$startClient$Recovered2() { super(0); }
    public Object invoke() { this.recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}
