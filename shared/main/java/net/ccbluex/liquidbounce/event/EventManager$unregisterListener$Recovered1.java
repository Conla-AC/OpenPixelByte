package net.ccbluex.liquidbounce.event;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.EventHook;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import org.jetbrains.annotations.NotNull;
public final class EventManager$unregisterListener$Recovered1 implements Predicate<EventHook> {
public final Listenable $listenable;
public EventManager$unregisterListener$Recovered1(Listenable arg0) { super(); this.$listenable = arg0; }
public final boolean test(@NotNull EventHook eventHook) {
                    Intrinsics.checkParameterIsNotNull(eventHook, "it");
                    return Intrinsics.areEqual(eventHook.getEventClass(), this.$listenable);
                }
}
