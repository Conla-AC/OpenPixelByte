/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.script.remapper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\fH\u0002J\u001a\u0010\u000e\u001a\u00020\u00052\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\"\u0010\u0012\u001a\u00020\u00052\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005RR\u0010\u0003\u001aF\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006`\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000RR\u0010\u0007\u001aF\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0004j*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006`\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/liquidbounce/script/remapper/Remapper;", "", "()V", "fields", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "methods", "srgFile", "Ljava/io/File;", "srgName", "loadSrg", "", "parseSrg", "remapField", "clazz", "Ljava/lang/Class;", "name", "remapMethod", "desc", "LiquidBounce"})
public final class Remapper {
    public static final String srgName;
    public static final File srgFile;
    public static final HashMap<String, HashMap<String, String>> fields;
    public static final HashMap<String, HashMap<String, String>> methods;
    public static final Remapper INSTANCE;

    public final void loadSrg() {
        try {
        if (!srgFile.exists()) {
            srgFile.createNewFile();
            ClientUtils.getLogger().info("[Remapper] Downloading stable_22 srg...");
            HttpUtils.download("https://cloud.liquidbounce.net/LiquidBounce/srgs/mcp-stable_22.srg", srgFile);
            ClientUtils.getLogger().info("[Remapper] Downloaded stable_22.");
        }
        ClientUtils.getLogger().info("[Remapper] Loading srg...");
        this.parseSrg();
        ClientUtils.getLogger().info("[Remapper] Loaded srg.");
    
        } catch (Throwable recoveryFailure) {
            throw Remapper.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public final void parseSrg() {
        Iterable iterable = FilesKt.readLines$default(srgFile, null, 1, null);
        boolean bl = false;
        for (Object t : iterable) {
            HashMap hashMap;
            Map map;
            String string;
            boolean bl2;
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            String string7 = (String)t;
            boolean bl3 = false;
            List list = StringsKt.split$default((CharSequence)string7, new String[]{" "}, false, 0, 6, null);
            if (StringsKt.startsWith$default(string7, "FD:", false, 2, null)) {
                string6 = (String)list.get(1);
                string5 = (String)list.get(2);
                string4 = string6;
                int n = 0;
                int n2 = StringsKt.lastIndexOf$default((CharSequence)string6, '/', 0, false, 6, null);
                int n3 = 0;
                String string8 = string4;
                if (string8 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string9 = string8.substring(n, n2);
                Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                string3 = StringsKt.replace$default(string9, '/', '.', false, 4, null);
                string2 = string6;
                n2 = StringsKt.lastIndexOf$default((CharSequence)string6, '/', 0, false, 6, null) + 1;
                n3 = 0;
                String string10 = string2;
                if (string10 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string11 = string10.substring(n2);
                Intrinsics.checkExpressionValueIsNotNull(string11, "(this as java.lang.String).substring(startIndex)");
                string4 = string11;
                Object object = string5;
                n3 = StringsKt.lastIndexOf$default((CharSequence)string5, '/', 0, false, 6, null) + 1;
                boolean bl4 = false;
                String string12 = (String)object;
                if (string12 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string13 = string12.substring(n3);
                Intrinsics.checkExpressionValueIsNotNull(string13, "(this as java.lang.String).substring(startIndex)");
                string2 = string13;
                object = fields;
                n3 = 0;
                Object object2 = object;
                bl2 = false;
                if (!((java.util.HashMap)object2).containsKey(string3)) {
                    string = string3;
                    map = fields;
                    boolean bl5 = false;
                    hashMap = new HashMap();
                    map.put(string, hashMap);
                }
                HashMap<String, String> hashMap2 = fields.get(string3);
                if (hashMap2 == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(hashMap2, "fields[className]!!");
                ((Map)hashMap2).put(string2, string4);
                {}
            } else if (StringsKt.startsWith$default(string7, "MD:", false, 2, null)) {
                string6 = (String)list.get(1);
                string5 = (String)list.get(2);
                string3 = (String)list.get(3);
                string2 = string6;
                int n = 0;
                int n4 = StringsKt.lastIndexOf$default((CharSequence)string6, '/', 0, false, 6, null);
                int n5 = 0;
                String string14 = string2;
                if (string14 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string15 = string14.substring(n, n4);
                Intrinsics.checkExpressionValueIsNotNull(string15, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                string4 = StringsKt.replace$default(string15, '/', '.', false, 4, null);
                String string16 = string6;
                n4 = StringsKt.lastIndexOf$default((CharSequence)string6, '/', 0, false, 6, null) + 1;
                n5 = 0;
                String string17 = string16;
                if (string17 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string18 = string17.substring(n4);
                Intrinsics.checkExpressionValueIsNotNull(string18, "(this as java.lang.String).substring(startIndex)");
                string2 = string18;
                Object object = string3;
                n5 = StringsKt.lastIndexOf$default((CharSequence)string3, '/', 0, false, 6, null) + 1;
                bl2 = false;
                String string19 = (String)object;
                if (string19 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string20 = string19.substring(n5);
                Intrinsics.checkExpressionValueIsNotNull(string20, "(this as java.lang.String).substring(startIndex)");
                string16 = string20;
                object = methods;
                n5 = 0;
                Object object3 = object;
                boolean bl6 = false;
                if (!((java.util.HashMap)object3).containsKey(string4)) {
                    string = string4;
                    map = methods;
                    boolean bl7 = false;
                    hashMap = new HashMap();
                    map.put(string, hashMap);
                }
                HashMap<String, String> hashMap3 = methods.get(string4);
                if (hashMap3 == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(hashMap3, "methods[className]!!");
                ((Map)hashMap3).put(string16 + string5, string2);
                {}
            }
            if (0 <= 4) continue;
            return;
        }
    }

    @NotNull
    public final String remapField(@NotNull Class<?> clazz, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(string, "name");
        if (!fields.containsKey(clazz.getName())) {
            return string;
        }
        HashMap<String, String> hashMap = fields.get(clazz.getName());
        if (hashMap == null) {
            Intrinsics.throwNpe();
        }
        String string2 = hashMap.getOrDefault(string, string);
        Intrinsics.checkExpressionValueIsNotNull(string2, "fields[clazz.name]!!.getOrDefault(name, name)");
        return string2;
    }

    @NotNull
    public final String remapMethod(@NotNull Class<?> clazz, @NotNull String string, @NotNull String string2) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(string, "name");
        Intrinsics.checkParameterIsNotNull(string2, "desc");
        if (!methods.containsKey(clazz.getName())) {
            return string;
        }
        HashMap<String, String> hashMap = methods.get(clazz.getName());
        if (hashMap == null) {
            Intrinsics.throwNpe();
        }
        String string3 = hashMap.getOrDefault(string + string2, string);
        Intrinsics.checkExpressionValueIsNotNull(string3, "methods[clazz.name]!!.ge\u2026efault(name + desc, name)");
        return string3;
    }

    static {
        Remapper remapper;
        srgName = "stable_22";
        INSTANCE = remapper = new Remapper();
        srgFile = new File(LiquidBounce.INSTANCE.getFileManager().dir, "mcp-stable_22.srg");
        boolean bl = false;
        fields = new HashMap();
        bl = false;
        methods = new HashMap();
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

