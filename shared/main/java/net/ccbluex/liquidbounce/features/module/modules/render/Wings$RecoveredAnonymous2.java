package net.ccbluex.liquidbounce.features.module.modules.render;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2={"<anonymous>", "", "invoke"})
public final class Wings$RecoveredAnonymous2 extends Lambda implements Function0 {
    public final Wings this$0;
    public Wings$RecoveredAnonymous2(Wings wings) { super(0); this.this$0 = wings; }
    public final boolean recoveryBooleanInvokePrimitive() {
        return ((String)this.this$0.getColourType().get()).equals("Custom");
    }
    @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
    static { }
}
