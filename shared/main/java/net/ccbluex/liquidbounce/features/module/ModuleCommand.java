/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCommand;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import net.ccbluex.liquidbounce.value.BlockValue;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u001b\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016\u00a2\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016\u00a2\u0006\u0002\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/liquidbounce/features/module/ModuleCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "module", "Lnet/ccbluex/liquidbounce/features/module/Module;", "values", "", "Lnet/ccbluex/liquidbounce/value/Value;", "(Lnet/ccbluex/liquidbounce/features/module/Module;Ljava/util/List;)V", "getModule", "()Lnet/ccbluex/liquidbounce/features/module/Module;", "getValues", "()Ljava/util/List;", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "([Ljava/lang/String;)Ljava/util/List;", "LiquidBounce"})
public final class ModuleCommand
extends Command {
    @NotNull
    public final Module module;
    @NotNull
    public final List<Value<?>> values;

    @Override
    public void execute(@NotNull String[] stringArray) {
        block51: {
            Value<?> value;
            boolean bl;
            Object object;
            int n;
            Object object2;
            Object object3;
            block50: {
                String string;
                boolean bl2;
                Intrinsics.checkParameterIsNotNull(stringArray, "args");
                object3 = this.values;
                boolean bl3 = false;
                Iterable iterable = (Iterable)object3;
                object2 = new ArrayList();
                n = 0;
                for (Object t : iterable) {
                    boolean bl4;
                    object = (Value)t;
                    bl = false;
                    if (!(object instanceof FontValue)) {
                        bl4 = true;
                        {}
                    } else {
                        bl4 = false;
                    }
                    if (!bl4) continue;
                    ((java.util.ArrayList)object2).add(t);
                    if ("   ".length() >= 0) continue;
                    return;
                }
                String string2 = CollectionsKt.joinToString$default((List)object2, "/", null, null, 0, null, net.ccbluex.liquidbounce.features.module.ModuleCommand$execute$Recovered1.INSTANCE, 30, null);
                String moduleName = this.module.getName();
                boolean bl5 = false;
                String string3 = moduleName;
                if (string3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String string4 = string3.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
                object3 = string4;
                if (stringArray.length < 2) {
                    String string5;
                    if (this.values.size() == 1) {
                        string5 = (String)object3 + ' ' + string2 + " <value>";
                        {}
                    } else {
                        string5 = (String)object3 + " <" + string2 + '>';
                    }
                    this.chatSyntax(string5);
                    return;
                }
                value = this.module.getValue(stringArray[1]);
                if (value == null) {
                    this.chatSyntax((String)object3 + " <" + string2 + '>');
                    return;
                }
                if (!(value instanceof BoolValue)) break block50;
                if (!((Boolean)((BoolValue)value).get()).booleanValue()) {
                    bl2 = true;
                    {}
                } else {
                    bl2 = false;
                }
                bl5 = bl2;
                ((BoolValue)value).set(bl5);
                StringBuilder stringBuilder = new StringBuilder().append("\u00a77").append(this.module.getName()).append(" \u00a78").append(stringArray[1]).append("\u00a77 was toggled ");
                if (bl5) {
                    string = "\u00a78on\u00a77";
                    {}
                } else {
                    string = "\u00a78off\u00a77.";
                }
                this.chat(stringBuilder.append(string).toString());
                this.playEdit();
                {}
                break block51;
            }
            if (stringArray.length < 3) {
                if (value instanceof IntegerValue || value instanceof FloatValue || value instanceof TextValue) {
                    String string = stringArray[1];
                    StringBuilder stringBuilder = new StringBuilder().append((String)object3).append(' ');
                    ModuleCommand moduleCommand = this;
                    boolean bl6 = false;
                    String string6 = string;
                    if (string6 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string7 = string6.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string7, "(this as java.lang.String).toLowerCase()");
                    String string8 = string7;
                    moduleCommand.chatSyntax(stringBuilder.append(string8).append(" <value>").toString());
                    {}
                } else if (value instanceof ListValue) {
                    String string = stringArray[1];
                    StringBuilder stringBuilder = new StringBuilder().append((String)object3).append(' ');
                    ModuleCommand moduleCommand = this;
                    boolean bl7 = false;
                    String string9 = string;
                    if (string9 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string10 = string9.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string10, "(this as java.lang.String).toLowerCase()");
                    String string11 = string10;
                    string = ArraysKt.joinToString$default(((ListValue)value).getValues(), (CharSequence)"/", null, null, 0, null, null, 62, null);
                    stringBuilder = stringBuilder.append(string11).append(" <");
                    bl7 = false;
                    String string12 = string;
                    if (string12 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string13 = string12.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string13, "(this as java.lang.String).toLowerCase()");
                    string11 = string13;
                    moduleCommand.chatSyntax(stringBuilder.append(string11).append('>').toString());
                }
                return;
            }
            try {
                Value<?> value2;
                block52: {
                    value2 = value;
                    if (!(value2 instanceof BlockValue)) break block52;
                    int n2 = 0;
                    try {
                        String string = stringArray[2];
                        boolean bl8 = false;
                        n = Integer.parseInt(string);
                    }
                    catch (NumberFormatException numberFormatException) {
                        Integer n3;
                        Object t;
                        IBlock iBlock = MinecraftInstance.functions.getBlockFromName(stringArray[2]);
                        if (iBlock != null) {
                            object = iBlock;
                            bl = false;
                            boolean bl9 = false;
                            Object object4 = object;
                            boolean bl10 = false;
                            n3 = MinecraftInstance.functions.getIdFromBlock((IBlock)object4);
                            {}
                        } else {
                            n3 = null;
                        }
                        if ((t = n3) == null || (Integer)t <= 0) {
                            this.chat("\u00a77Block \u00a78" + stringArray[2] + "\u00a77 does not exist!");
                            return;
                        }
                        n = (Integer)t;
                    }
                    {}
                    n2 = n;
                    ((BlockValue)value).set(n2);
                    String string = stringArray[1];
                    StringBuilder stringBuilder = new StringBuilder().append("\u00a77").append(this.module.getName()).append(" \u00a78");
                    ModuleCommand moduleCommand = this;
                    boolean bl11 = false;
                    String string14 = string;
                    if (string14 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string15 = string14.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string15, "(this as java.lang.String).toLowerCase()");
                    String string16 = string15;
                    moduleCommand.chat(stringBuilder.append(string16).append("\u00a77 was set to \u00a78").append(BlockUtils.getBlockName(n2)).append("\u00a77.").toString());
                    this.playEdit();
                    return;
                }
                if (value2 instanceof IntegerValue) {
                    object2 = stringArray[2];
                    IntegerValue integerValue = (IntegerValue)value;
                    n = 0;
                    int n4 = Integer.parseInt((String)object2);
                    integerValue.set(n4);
                    {}
                } else if (value2 instanceof FloatValue) {
                    object2 = stringArray[2];
                    FloatValue floatValue = (FloatValue)value;
                    n = 0;
                    float f = Float.parseFloat((String)object2);
                    floatValue.set(Float.valueOf(f));
                    {}
                } else if (value2 instanceof ListValue) {
                    if (!((ListValue)value).contains(stringArray[2])) {
                        object2 = stringArray[1];
                        StringBuilder stringBuilder = new StringBuilder().append((String)object3).append(' ');
                        ModuleCommand moduleCommand = this;
                        n = 0;
                        Object object5 = object2;
                        if (object5 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String string = ((String)object5).toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string, "(this as java.lang.String).toLowerCase()");
                        String string17 = string;
                        object2 = ArraysKt.joinToString$default(((ListValue)value).getValues(), (CharSequence)"/", null, null, 0, null, null, 62, null);
                        stringBuilder = stringBuilder.append(string17).append(" <");
                        n = 0;
                        Object object6 = object2;
                        if (object6 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String string18 = ((String)object6).toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(string18, "(this as java.lang.String).toLowerCase()");
                        string17 = string18;
                        moduleCommand.chatSyntax(stringBuilder.append(string17).append('>').toString());
                        return;
                    }
                    ((ListValue)value).set(stringArray[2]);
                    {}
                } else if (value2 instanceof TextValue) {
                    TextValue textValue = (TextValue)value;
                    String string = StringUtils.toCompleteString(stringArray, 2);
                    Intrinsics.checkExpressionValueIsNotNull(string, "StringUtils.toCompleteString(args, 2)");
                    textValue.set(string);
                    {}
                }
                this.chat("\u00a77" + this.module.getName() + " \u00a78" + stringArray[1] + "\u00a77 was set to \u00a78" + value.get() + "\u00a77.");
                this.playEdit();
            }
            catch (NumberFormatException numberFormatException) {
                this.chat("\u00a78" + stringArray[2] + "\u00a77 cannot be converted to number!");
            }
            {}
        }
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] stringArray) {
        List<String> list;
        boolean bl;
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        Object object = stringArray;
        boolean bl2 = false;
        if (((String[])object).length == 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            return CollectionsKt.emptyList();
        }
        switch (stringArray.length) {
            case 1: {
                boolean bl3;
                Value value;
                Object t;
                object = this.values;
                bl2 = false;
                Object object2 = object;
                Collection collection = new ArrayList();
                boolean bl4 = false;
                Iterator iterator2 = ((java.util.List)object2).iterator();
                while (iterator2.hasNext()) {
                    boolean bl5;
                    t = iterator2.next();
                    value = (Value)t;
                    bl3 = false;
                    if (!(value instanceof FontValue) && StringsKt.startsWith(value.getName(), stringArray[0], true)) {
                        bl5 = true;
                        {}
                    } else {
                        bl5 = false;
                    }
                    if (!bl5) continue;
                    collection.add(t);
                    if (null == null) continue;
                    return null;
                }
                object = (List)collection;
                bl2 = false;
                object2 = object;
                collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(((java.util.List)object), 10));
                bl4 = false;
                iterator2 = ((java.util.List)object2).iterator();
                while (iterator2.hasNext()) {
                    String string;
                    t = iterator2.next();
                    value = (Value)t;
                    Collection collection2 = collection;
                    bl3 = false;
                    String string2 = value.getName();
                    boolean bl6 = false;
                    String string3 = string2;
                    if (string3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    string = string3.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string, "(this as java.lang.String).toLowerCase()");
                    collection2.add(string);
                    if ("  ".length() != -" ".length()) continue;
                    return null;
                }
                list = (List)collection;
                if (null == null) break;
                return null;
            }
            case 2: {
                object = this.module.getValue(stringArray[0]);
                if (object instanceof BlockValue) {
                    boolean bl7;
                    Object object3;
                    Iterable iterable = MinecraftInstance.functions.getItemRegistryKeys();
                    boolean bl8 = false;
                    Iterable iterable2 = iterable;
                    Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                    boolean bl9 = false;
                    for (Object t : iterable2) {
                        String string;
                        object3 = (IResourceLocation)t;
                        Collection collection3 = collection;
                        bl7 = false;
                        String string4 = ((net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation)object3).getResourcePath();
                        boolean bl10 = false;
                        String string5 = string4;
                        if (string5 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        string = string5.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string, "(this as java.lang.String).toLowerCase()");
                        collection3.add(string);
                        if (null == null) continue;
                        return null;
                    }
                    iterable = (List)collection;
                    bl8 = false;
                    iterable2 = iterable;
                    collection = new ArrayList();
                    bl9 = false;
                    for (Object t : iterable2) {
                        object3 = (String)t;
                        bl7 = false;
                        if (!StringsKt.startsWith((String)object3, stringArray[1], true)) continue;
                        collection.add(t);
                        if ("  ".length() == "  ".length()) continue;
                        return null;
                    }
                    return (List)collection;
                }
                if (object instanceof ListValue) {
                    Iterable iterable = this.values;
                    boolean bl11 = false;
                    for (Object t : iterable) {
                        Value value = (Value)t;
                        boolean bl12 = false;
                        if (!StringsKt.equals(value.getName(), stringArray[0], true)) {
                            if (null == null) continue;
                            return null;
                        }
                        if (value instanceof ListValue) {
                            String[] stringArray2 = ((ListValue)value).getValues();
                            boolean bl13 = false;
                            String[] stringArray3 = stringArray2;
                            Collection collection = new ArrayList();
                            boolean bl14 = false;
                            String[] stringArray4 = stringArray3;
                            int n = stringArray4.length;
                            for (int i = 0; i < n; ++i) {
                                String string;
                                String string6 = string = stringArray4[i];
                                boolean bl15 = false;
                                if (!StringsKt.startsWith(string6, stringArray[1], true)) continue;
                                collection.add(string);
                                if (-" ".length() < "  ".length()) continue;
                                return null;
                            }
                            return (List)collection;
                        }
                        if (null == null) continue;
                        return null;
                    }
                    return CollectionsKt.emptyList();
                }
                list = CollectionsKt.emptyList();
                if (-5 < 0) break;
                return null;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    @NotNull
    public final Module getModule() {
        return this.module;
    }

    @NotNull
    public final List<Value<?>> getValues() {
        return this.values;
    }

    public ModuleCommand(@NotNull Module module, @NotNull List<? extends Value<?>> list) {
        super(ModuleCommand.recoverySuperPrefix1(module, list), new String[0]);
        this.module = module;
        this.values = (List<Value<?>>)(List<?>)list;
        if (this.values.isEmpty()) {
            throw (new IllegalArgumentException("Values are empty!"));
        }
    }

    public ModuleCommand(Module module, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (((n & 2) != 0) ? module.getValues() : list));
    }

private static String recoverySuperPrefix1(Module module, List<? extends Value<?>> list) {
Intrinsics.checkParameterIsNotNull(module, "module");
Intrinsics.checkParameterIsNotNull(list, "values");
String string = module.getName();
boolean bl = false;
String string2 = string;
if (string2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
String string3 = string2.toLowerCase();
Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
String string4 = string3;
return string4;
}
}

