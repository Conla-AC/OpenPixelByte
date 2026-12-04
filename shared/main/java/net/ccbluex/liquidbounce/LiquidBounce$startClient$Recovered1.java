/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce;

import java.awt.AWTException;
import java.awt.Image;
import java.awt.SystemTray;
import java.awt.Toolkit;
import java.awt.TrayIcon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2={"NotificationPublisher", "", "title", "", "msg", "msgType", "Ljava/awt/TrayIcon$MessageType;", "invoke"})
public final class LiquidBounce$startClient$Recovered1
extends Lambda
implements kotlin.jvm.functions.Function3 {

    public static final LiquidBounce$startClient$Recovered1 INSTANCE = new LiquidBounce$startClient$Recovered1();

    public final void invoke(@Nullable String title, @Nullable String msg, @Nullable TrayIcon.MessageType msgType) throws AWTException {
        SystemTray tray = SystemTray.getSystemTray();
        Image image = Toolkit.getDefaultToolkit().createImage("icon.png");
        Intrinsics.checkExpressionValueIsNotNull(image, "Toolkit.getDefaultToolki\u2026).createImage(\"icon.png\")");
        Image image2 = image;
        TrayIcon trayIcon = new TrayIcon(image2, "Tray Demo");
        trayIcon.setImageAutoSize(true);
        trayIcon.setToolTip("PixelByteCN");
        tray.add(trayIcon);
        trayIcon.displayMessage(title, msg, msgType);
    }

    public LiquidBounce$startClient$Recovered1() { super(3); }
    public java.lang.Object invoke(Object p0,Object p1,Object p2) { try { this.invoke((java.lang.String)p0,(java.lang.String)p1,(java.awt.TrayIcon.MessageType)p2); return kotlin.Unit.INSTANCE; } catch (Throwable failure) { return LiquidBounce$startClient$Recovered1.<RuntimeException,Object>recoveryRethrow(failure); } }
@SuppressWarnings("unchecked") private static <E extends Throwable,R> R recoveryRethrow(Throwable failure) throws E { throw (E)failure; }
}
