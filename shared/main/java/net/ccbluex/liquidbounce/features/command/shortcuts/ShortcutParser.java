/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.shortcuts;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.PrimitiveIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.features.command.shortcuts.Literal;
import net.ccbluex.liquidbounce.features.command.shortcuts.StatementEnd;
import net.ccbluex.liquidbounce.features.command.shortcuts.Token;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0002J\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/features/command/shortcuts/ShortcutParser;", "", "()V", "SEPARATOR", "", "finishLiteral", "", "tokens", "", "Lnet/ccbluex/liquidbounce/features/command/shortcuts/Token;", "tokenBuf", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "parse", "", "", "script", "tokenize", "LiquidBounce"})
public final class ShortcutParser {
    public static final int SEPARATOR;
    public static final ShortcutParser INSTANCE;

    @NotNull
    public final List<List<String>> parse(@NotNull String string) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(string, "script");
        List<Token> list = this.tokenize(string);
        boolean bl2 = false;
        List list2 = new ArrayList();
        boolean bl3 = false;
        List list3 = new ArrayList();
        for (Token token : list) {
            boolean bl4;
            Object object;
            Collection collection;
            Token token2 = token;
            if (token2 instanceof Literal) {
                collection = list3;
                object = ((Literal)token).getLiteral();
                bl4 = false;
                collection.add(object);
                {}
            } else if (token2 instanceof StatementEnd) {
                collection = list2;
                object = CollectionsKt.toList(list3);
                bl4 = false;
                collection.add(object);
                list3.clear();
                {}
            }
            if (-" ".length() != " ".length()) continue;
            return null;
        }
        Collection collection = list3;
        boolean bl5 = false;
        if (!collection.isEmpty()) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            throw (new IllegalArgumentException("Unexpected end of statement!"));
        }
        return list2;
    }

    public final List<Token> tokenize(String string) {
        boolean bl;
        Object object;
        boolean bl2 = false;
        List list = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        PrimitiveIterator.OfInt ofInt = string.codePoints().iterator();
        while (ofInt.hasNext()) {
            object = ofInt.next();
            Object object2 = object;
            Intrinsics.checkExpressionValueIsNotNull(object2, "code");
            if (Character.isWhitespace((Integer)object2)) {
                this.finishLiteral(list, stringBuilder);
                {}
            } else {
                int n = SEPARATOR;
                if ((Integer)object == n) {
                    this.finishLiteral(list, stringBuilder);
                    Collection collection = list;
                    StatementEnd statementEnd = new StatementEnd();
                    boolean bl3 = false;
                    collection.add(statementEnd);
                    {}
                } else {
                    stringBuilder.appendCodePoint((Integer)object);
                }
            }
            if ("  ".length() > 0) continue;
            return null;
        }
        object = stringBuilder;
        boolean bl4 = false;
        if (((java.lang.StringBuilder)object).length() > 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            throw (new IllegalArgumentException("Unexpected end of literal!"));
        }
        return list;
    }

    public final void finishLiteral(List<Token> list, StringBuilder stringBuilder) {
        boolean bl;
        Object object = stringBuilder;
        boolean bl2 = false;
        if (((java.lang.StringBuilder)object).length() > 0) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        if (bl) {
            object = list;
            String string = stringBuilder.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "tokenBuf.toString()");
            Literal literal = new Literal(string);
            boolean bl3 = false;
            ((java.util.List)object).add(literal);
            StringsKt.clear(stringBuilder);
        }
    }

    static {
        ShortcutParser shortcutParser;
        INSTANCE = shortcutParser = new ShortcutParser();
        String string = ";";
        int n = 0;
        boolean bl = false;
        SEPARATOR = string.codePointAt(n);
    }
}

