package net.ccbluex.liquidbounce.value;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Arrays;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
public final class ListValue$contains$Recovered1 implements Predicate<String> {
public final String $string;
public ListValue$contains$Recovered1(String arg0) { super(); this.$string = arg0; }
public final boolean test(@NotNull String string) {
                Intrinsics.checkParameterIsNotNull(string, "s");
                return StringsKt.equals(string, this.$string, true);
            }
}
