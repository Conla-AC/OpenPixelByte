package net.ccbluex.liquidbounce.ui.client;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.special.ClientRichPresence;
import net.ccbluex.liquidbounce.ui.client.GuiScripts;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;
public final class GuiModsMenu$actionPerformed$Recovered1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
public final Ref.BooleanRef $value;
public final ClientRichPresence $rpc;
public GuiModsMenu$actionPerformed$Recovered1(Ref.BooleanRef arg0, ClientRichPresence arg1) { super(0); this.$value = arg0; this.$rpc = arg1; }
public Object invoke() {
                        this.recoveryUnitInvokePrimitive();
                        return Unit.INSTANCE;
                    }
public final void recoveryUnitInvokePrimitive() {
                        boolean bl;
                        Ref.BooleanRef booleanRef;
                        Ref.BooleanRef booleanRef2 = this.$value;
                        try {
                            booleanRef = booleanRef2;
                            this.$rpc.setup();
                            bl = true;
                            {}
                        }
                        catch (Throwable throwable) {
                            booleanRef = booleanRef2;
                            ClientUtils.getLogger().error("Failed to setup Discord RPC.", throwable);
                            bl = false;
                        }
                        booleanRef.element = bl;
                    }
}
