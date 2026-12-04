/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.GlStateManager
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreObjective;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScoreboard;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.WEnumChatFormatting;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.Element;
import net.ccbluex.liquidbounce.ui.client.hud.element.ElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.Side;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ScoreboardElement;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementInfo(name="Scoreboard")
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\b\u0010#\u001a\u00020$H\u0002J\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020$H\u0002R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2={"Lnet/ccbluex/liquidbounce/ui/client/hud/element/elements/ScoreboardElement;", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Element;", "x", "", "y", "scale", "", "side", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Side;", "(DDFLnet/ccbluex/liquidbounce/ui/client/hud/element/Side;)V", "allowedDomains", "", "", "[Ljava/lang/String;", "backgroundColorAlphaValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "backgroundColorBlueValue", "backgroundColorGreenValue", "backgroundColorRedValue", "fontValue", "Lnet/ccbluex/liquidbounce/value/FontValue;", "noPointValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "rectColorBlueAlpha", "rectColorBlueValue", "rectColorGreenValue", "rectColorModeValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "rectColorRedValue", "rectValue", "serverValue", "shadowValue", "textBlueValue", "textGreenValue", "textRedValue", "backgroundColor", "Ljava/awt/Color;", "drawElement", "Lnet/ccbluex/liquidbounce/ui/client/hud/element/Border;", "textColor", "LiquidBounce"})
public final class ScoreboardElement
extends Element {
    public final IntegerValue textRedValue;
    public final IntegerValue textGreenValue;
    public final IntegerValue textBlueValue;
    public final IntegerValue backgroundColorRedValue;
    public final IntegerValue backgroundColorGreenValue;
    public final IntegerValue backgroundColorBlueValue;
    public final IntegerValue backgroundColorAlphaValue;
    public final BoolValue rectValue;
    public final ListValue rectColorModeValue;
    public final IntegerValue rectColorRedValue;
    public final IntegerValue rectColorGreenValue;
    public final IntegerValue rectColorBlueValue;
    public final IntegerValue rectColorBlueAlpha;
    public final BoolValue shadowValue;
    public final ListValue serverValue;
    public final BoolValue noPointValue;
    public final FontValue fontValue;
    public final String[] allowedDomains;

    @Override
    @Nullable
    public Border drawElement() {
        int n;
        int n2;
        Object object;
        Collection collection;
        IScoreObjective iScoreObjective;
        int n3;
        ITeam iTeam;
        IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
        int n4 = this.textColor().getRGB();
        int n5 = this.backgroundColor().getRGB();
        String string = (String)this.rectColorModeValue.get();
        int n6 = new Color(((Number)this.rectColorRedValue.get()).intValue(), ((Number)this.rectColorGreenValue.get()).intValue(), ((Number)this.rectColorBlueValue.get()).intValue(), ((Number)this.rectColorBlueAlpha.get()).intValue()).getRGB();
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IScoreboard iScoreboard = iWorldClient.getScoreboard();
        IScoreObjective iScoreObjective2 = null;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
        }
        if ((iTeam = iScoreboard.getPlayersTeam(iEntityPlayerSP.getName())) != null && (n3 = iTeam.getChatFormat().getColorIndex()) >= 0) {
            iScoreObjective2 = iScoreboard.getObjectiveInDisplaySlot(3 + n3);
        }
        if ((iScoreObjective = iScoreObjective2) != null) {
            {}
        } else {
            iScoreObjective = iScoreboard.getObjectiveInDisplaySlot(1);
        }
        if (iScoreObjective != null) {
            {}
        } else {
            return null;
        }
        IScoreObjective iScoreObjective3 = iScoreObjective;
        IScoreboard iScoreboard2 = iScoreObjective3.getScoreboard();
        Collection collection2 = iScoreboard2.getSortedScores(iScoreObjective3);
        ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.filter((Iterable)collection2, (Predicate)net.ccbluex.liquidbounce.ui.client.hud.element.elements.ScoreboardElement$drawElement$Recovered1.INSTANCE));
        if (arrayList.size() > 15) {
            ArrayList arrayList2 = Lists.newArrayList((Iterable)Iterables.skip((Iterable)arrayList, (int)(collection2.size() - 15)));
            Intrinsics.checkExpressionValueIsNotNull(arrayList2, "Lists.newArrayList(Itera\u2026oreCollection.size - 15))");
            collection = arrayList2;
            {}
        } else {
            ArrayList arrayList3 = arrayList;
            Intrinsics.checkExpressionValueIsNotNull(arrayList3, "scores");
            collection = arrayList3;
        }
        collection2 = collection;
        int n7 = iFontRenderer.getStringWidth(iScoreObjective3.getDisplayName());
        for (IScore iScore : (ArrayList<IScore>)collection2) {
            object = iScoreboard2.getPlayersTeam(iScore.getPlayerName());
            String string2 = MinecraftInstance.functions.scoreboardFormatPlayerName((ITeam)object, iScore.getPlayerName()) + ": " + (Object)((Object)WEnumChatFormatting.RED) + iScore.getScorePoints();
            n7 = RangesKt.coerceAtLeast(n7, iFontRenderer.getStringWidth(string2));
            if ("  ".length() >= 0) continue;
            return null;
        }
        int n8 = collection2.size() * iFontRenderer.getFontHeight();
        int n9 = -n7 - 3;
        if (((Boolean)this.rectValue.get()).booleanValue()) {
            n2 = 3;
            {}
        } else {
            n2 = 0;
        }
        int n10 = n9 - n2;
        Gui.func_73734_a((int)(n10 - 7), -5, 9, (int)(n8 + iFontRenderer.getFontHeight() + 5), (int)n5);
        RenderUtils.drawShadowWithCustomAlpha((float)n10 - 7.0f, -5.0f, (float)(-n10) + 16.0f, (float)(n8 + iFontRenderer.getFontHeight()) + 10.0f, 255.0f);
        object = collection2;
        boolean bl = false;
        int n11 = 0;
        Iterator iterator2 = ((java.util.Collection)object).iterator();
        while (iterator2.hasNext()) {
            int n12;
            Object t = iterator2.next();
            int n13 = n11++;
            boolean bl2 = false;
            if (n13 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int n14 = n13;
            IScore iScore = (IScore)t;
            int n15 = n14;
            boolean bl3 = false;
            ITeam iTeam2 = iScoreboard2.getPlayersTeam(iScore.getPlayerName());
            String string3 = MinecraftInstance.functions.scoreboardFormatPlayerName(iTeam2, iScore.getPlayerName());
            String string4 = "" + (Object)((Object)WEnumChatFormatting.RED) + iScore.getScorePoints();
            if (((Boolean)this.rectValue.get()).booleanValue()) {
                n12 = 4;
                {}
            } else {
                n12 = 0;
            }
            int n16 = 5 - n12;
            int n17 = n8 - n15 * iFontRenderer.getFontHeight();
            GlStateManager.func_179117_G();
            int n18 = n4;
            if (!this.serverValue.equals("none")) {
                for (String string5 : this.allowedDomains) {
                    String string6;
                    if (!StringsKt.contains((CharSequence)string3, string5, true)) continue;
                    String string7 = (String)this.serverValue.get();
                    boolean bl4 = false;
                    String string8 = string7;
                    if (string8 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string9 = string8.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string9, "(this as java.lang.String).toLowerCase()");
                    string7 = string9;
                    switch (string7) {
                        case "clientname": {
                            {
                                string6 = "PixelByte.today";
                                {break;}
                                
                            }
                        }
                        default: {
                            string6 = "null";
                        }
                    }
                    string3 = string6;
                    n18 = ColorUtils.rainbow().getRGB();
                    if (" ".length() == " ".length()) break;
                    return null;
                }
            }
            iFontRenderer.drawString(string3, n10, n17, n18, (Boolean)this.shadowValue.get());
            if (!((Boolean)this.noPointValue.get()).booleanValue()) {
                iFontRenderer.drawString(string4, n16 - iFontRenderer.getStringWidth(string4), n17, n4, (Boolean)this.shadowValue.get());
            }
            if (n15 == collection2.size() - 1) {
                String string5;
                string5 = iScoreObjective3.getDisplayName();
                GlStateManager.func_179117_G();
                iFontRenderer.drawString(string5, n10 + n7 / 2 - iFontRenderer.getStringWidth(string5) / 2, n17 - iFontRenderer.getFontHeight(), n4, (Boolean)this.shadowValue.get());
            }
            if (((Boolean)this.rectValue.get()).booleanValue()) {
                float f;
                float f2;
                int n19;
                int n20;
                if (StringsKt.equals(string, "Rainbow", true)) {
                    n20 = ColorUtils.rainbow(n15).getRGB();
                    {}
                } else {
                    n20 = n19 = n6;
                }
                if (n15 == collection2.size() - 1) {
                    f2 = -2.0f;
                    {}
                } else {
                    f2 = n17;
                }
                if (n15 == 0) {
                    f = iFontRenderer.getFontHeight();
                    {}
                } else {
                    f = (float)n17 + (float)iFontRenderer.getFontHeight() * 2.0f;
                }
                RenderUtils.drawRect(2.0f, f2, 5.0f, f, n20);
            }
            if (4 != "  ".length()) continue;
            return null;
        }
        float f = -((float)n7) - 10.0f;
        if (((Boolean)this.rectValue.get()).booleanValue()) {
            n = 3;
            {}
        } else {
            n = 0;
        }
        return new Border(f - (float)n, -5.0f, 9.0f, (float)n8 + (float)iFontRenderer.getFontHeight() + 5.0f);
    }

    public final Color backgroundColor() {
        return new Color(((Number)this.backgroundColorRedValue.get()).intValue(), ((Number)this.backgroundColorGreenValue.get()).intValue(), ((Number)this.backgroundColorBlueValue.get()).intValue(), ((Number)this.backgroundColorAlphaValue.get()).intValue());
    }

    public final Color textColor() {
        return new Color(((Number)this.textRedValue.get()).intValue(), ((Number)this.textGreenValue.get()).intValue(), ((Number)this.textBlueValue.get()).intValue());
    }

    public ScoreboardElement(double d, double d2, float f, @NotNull Side side) {
        super(recoveryCheckedConstructor1(d, side), d2, f, side);
        this.textRedValue = new IntegerValue("Text-R", 255, 0, 255);
        this.textGreenValue = new IntegerValue("Text-G", 255, 0, 255);
        this.textBlueValue = new IntegerValue("Text-B", 255, 0, 255);
        this.backgroundColorRedValue = new IntegerValue("Background-R", 0, 0, 255);
        this.backgroundColorGreenValue = new IntegerValue("Background-G", 0, 0, 255);
        this.backgroundColorBlueValue = new IntegerValue("Background-B", 0, 0, 255);
        this.backgroundColorAlphaValue = new IntegerValue("Background-Alpha", 95, 0, 255);
        this.rectValue = new BoolValue("Rect", false);
        this.rectColorModeValue = new ListValue("Rect-Color", new String[]{"Custom", "Rainbow"}, "Custom");
        this.rectColorRedValue = new IntegerValue("Rect-R", 0, 0, 255);
        this.rectColorGreenValue = new IntegerValue("Rect-G", 111, 0, 255);
        this.rectColorBlueValue = new IntegerValue("Rect-B", 255, 0, 255);
        this.rectColorBlueAlpha = new IntegerValue("Rect-Alpha", 255, 0, 255);
        this.shadowValue = new BoolValue("Shadow", false);
        this.serverValue = new ListValue("ServerIp", new String[]{"None", "ClientName"}, "ClientName");
        this.noPointValue = new BoolValue("NoPoints", false);
        IFontRenderer iFontRenderer = Fonts.minecraftFont;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.minecraftFont");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.allowedDomains = new String[]{".ac", ".academy", ".accountant", ".accountants", ".actor", ".adult", ".ag", ".agency", ".ai", ".airforce", ".am", ".amsterdam", ".apartments", ".app", ".archi", ".army", ".art", ".asia", ".associates", ".at", ".attorney", ".au", ".auction", ".auto", ".autos", ".baby", ".band", ".bar", ".barcelona", ".bargains", ".bayern", ".be", ".beauty", ".beer", ".berlin", ".best", ".bet", ".bid", ".bike", ".bingo", ".bio", ".biz", ".biz.pl", ".black", ".blog", ".blue", ".boats", ".boston", ".boutique", ".build", ".builders", ".business", ".buzz", ".bz", ".ca", ".cab", ".cafe", ".camera", ".camp", ".capital", ".car", ".cards", ".care", ".careers", ".cars", ".casa", ".cash", ".casino", ".catering", ".cc", ".center", ".ceo", ".ch", ".charity", ".chat", ".cheap", ".church", ".city", ".cl", ".claims", ".cleaning", ".clinic", ".clothing", ".cloud", ".club", ".cn", ".co", ".co.in", ".co.jp", ".co.kr", ".co.nz", ".co.uk", ".co.za", ".coach", ".codes", ".coffee", ".college", ".com", ".com.ag", ".com.au", ".com.br", ".com.bz", ".com.cn", ".com.co", ".com.es", ".com.mx", ".com.pe", ".com.ph", ".com.pl", ".com.ru", ".com.tw", ".community", ".company", ".computer", ".condos", ".construction", ".consulting", ".contact", ".contractors", ".cooking", ".cool", ".country", ".coupons", ".courses", ".credit", ".creditcard", ".cricket", ".cruises", ".cymru", ".cz", ".dance", ".date", ".dating", ".de", ".deals", ".degree", ".delivery", ".democrat", ".dental", ".dentist", ".design", ".dev", ".diamonds", ".digital", ".direct", ".directory", ".discount", ".dk", ".doctor", ".dog", ".domains", ".download", ".earth", ".education", ".email", ".energy", ".engineer", ".engineering", ".enterprises", ".equipment", ".es", ".estate", ".eu", ".events", ".exchange", ".expert", ".exposed", ".express", ".fail", ".faith", ".family", ".fan", ".fans", ".farm", ".fashion", ".film", ".finance", ".financial", ".firm.in", ".fish", ".fishing", ".fit", ".fitness", ".flights", ".florist", ".fm", ".football", ".forsale", ".foundation", ".fr", ".fun", ".fund", ".furniture", ".futbol", ".fyi", ".gallery", ".games", ".garden", ".gay", ".gen.in", ".gg", ".gifts", ".gives", ".glass", ".global", ".gmbh", ".gold", ".golf", ".graphics", ".gratis", ".green", ".gripe", ".group", ".gs", ".guide", ".guru", ".hair", ".haus", ".health", ".healthcare", ".hockey", ".holdings", ".holiday", ".homes", ".horse", ".hospital", ".host", ".house", ".idv.tw", ".immo", ".immobilien", ".in", ".inc", ".ind.in", ".industries", ".info", ".info.pl", ".ink", ".institute", ".insure", ".international", ".investments", ".io", ".irish", ".ist", ".istanbul", ".it", ".jetzt", ".jewelry", ".jobs", ".jp", ".kaufen", ".kim", ".kitchen", ".kiwi", ".kr", ".la", ".land", ".law", ".lawyer", ".lease", ".legal", ".lgbt", ".life", ".lighting", ".limited", ".limo", ".live", ".llc", ".loan", ".loans", ".london", ".love", ".ltd", ".ltda", ".luxury", ".maison", ".makeup", ".management", ".market", ".marketing", ".mba", ".me", ".me.uk", ".media", ".melbourne", ".memorial", ".men", ".menu", ".miami", ".mobi", ".moda", ".moe", ".money", ".monster", ".mortgage", ".motorcycles", ".movie", ".ms", ".mx", ".nagoya", ".name", ".navy", ".ne.kr", ".net", ".net.ag", ".net.au", ".net.br", ".net.bz", ".net.cn", ".net.co", ".net.in", ".net.nz", ".net.pe", ".net.ph", ".net.pl", ".net.ru", ".network", ".news", ".ninja", ".nl", ".no", ".nom.co", ".nom.es", ".nom.pe", ".nrw", ".nyc", ".okinawa", ".one", ".onl", ".online", ".org", ".org.ag", ".org.au", ".org.cn", ".org.es", ".org.in", ".org.nz", ".org.pe", ".org.ph", ".org.pl", ".org.ru", ".org.uk", ".page", ".paris", ".partners", ".parts", ".party", ".pe", ".pet", ".ph", ".photography", ".photos", ".pictures", ".pink", ".pizza", ".pl", ".place", ".plumbing", ".plus", ".poker", ".porn", ".press", ".pro", ".productions", ".promo", ".properties", ".protection", ".pub", ".pw", ".quebec", ".quest", ".racing", ".re.kr", ".realestate", ".recipes", ".red", ".rehab", ".reise", ".reisen", ".rent", ".rentals", ".repair", ".report", ".republican", ".rest", ".restaurant", ".review", ".reviews", ".rich", ".rip", ".rocks", ".rodeo", ".ru", ".run", ".ryukyu", ".sale", ".salon", ".sarl", ".school", ".schule", ".science", ".se", ".security", ".services", ".sex", ".sg", ".sh", ".shiksha", ".shoes", ".shop", ".shopping", ".show", ".singles", ".site", ".ski", ".skin", ".soccer", ".social", ".software", ".solar", ".solutions", ".space", ".storage", ".store", ".stream", ".studio", ".study", ".style", ".supplies", ".supply", ".support", ".surf", ".surgery", ".sydney", ".systems", ".tax", ".taxi", ".team", ".tech", ".technology", ".tel", ".tennis", ".theater", ".theatre", ".tienda", ".tips", ".tires", ".today", ".tokyo", ".tools", ".tours", ".town", ".toys", ".top", ".trade", ".training", ".travel", ".tube", ".tv", ".tw", ".uk", ".university", ".uno", ".us", ".vacations", ".vegas", ".ventures", ".vet", ".viajes", ".video", ".villas", ".vin", ".vip", ".vision", ".vodka", ".vote", ".voto", ".voyage", ".wales", ".watch", ".webcam", ".website", ".wedding", ".wiki", ".win", ".wine", ".work", ".works", ".world", ".ws", ".wtf", ".xxx", ".xyz", ".yachts", ".yoga", ".yokohama", ".zone", "\u82b1\u96e8\u5ead", "855712180"};
    }

    public ScoreboardElement(double d, double d2, float f, Side side, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this((((n & 1) != 0) ? 5.0 : d), (((n & 2) != 0) ? 0.0 : d2), (((n & 4) != 0) ? 1.0f : f), (((n & 8) != 0) ? new Side(Side.Horizontal.RIGHT, Side.Vertical.MIDDLE) : side));
    }

    public ScoreboardElement() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    private static double recoveryCheckedConstructor1(double result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "side");
        return result;
    }
}

