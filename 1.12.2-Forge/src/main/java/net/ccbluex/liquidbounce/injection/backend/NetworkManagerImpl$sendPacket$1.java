package net.ccbluex.liquidbounce.injection.backend;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.minecraft.network.NetworkManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
public final class NetworkManagerImpl$sendPacket$1 implements GenericFutureListener<Future<? super Void>> {
public final Function0 $listener;
public NetworkManagerImpl$sendPacket$1(Function0 arg0) { super(); this.$listener = arg0; }
public final void operationComplete(Future<? super Void> future) {
                this.$listener.invoke();
            }
}
