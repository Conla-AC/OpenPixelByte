/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.liquidbounce.features.module;

import java.util.Comparator;
import kotlin.Metadata;
import net.ccbluex.liquidbounce.features.module.Module;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=3, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0006"}, d2={"<anonymous>", "", "module1", "Lnet/ccbluex/liquidbounce/features/module/Module;", "kotlin.jvm.PlatformType", "module2", "compare"})
public final class ModuleManager$_init_$Recovered1
implements java.util.Comparator {

    public static final ModuleManager$_init_$Recovered1 INSTANCE = new ModuleManager$_init_$Recovered1();

    public final int compare(Module module1, Module module2) {
        return module1.getName().compareTo(module2.getName());
    }

    public ModuleManager$_init_$Recovered1() { super(); }
    public int compare(Object p0,Object p1) { return this.compare((net.ccbluex.liquidbounce.features.module.Module)p0,(net.ccbluex.liquidbounce.features.module.Module)p1); }
}
