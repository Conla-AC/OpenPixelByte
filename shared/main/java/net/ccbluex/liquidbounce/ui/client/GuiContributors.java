/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.annotations.SerializedName
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.ui.client;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import javax.imageio.ImageIO;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import net.ccbluex.liquidbounce.utils.render.CustomTexture;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0006\u001f !\"#$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00000\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\rR\u00020\u0000X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "prevGui", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "(Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;)V", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;", "credits", "", "Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$Credit;", "failed", "", "list", "Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GuiList;", "actionPerformed", "", "button", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "handleMouseInput", "initGui", "keyTyped", "typedChar", "", "keyCode", "loadCredits", "ContributorInformation", "Credit", "GitHubAuthor", "GitHubContributor", "GitHubWeek", "GuiList", "LiquidBounce"})
public final class GuiContributors
extends WrappedGuiScreen {
    public final DecimalFormat DECIMAL_FORMAT;
    public GuiList list;
    public List<Credit> credits;
    public boolean failed;
    public final IGuiScreen prevGui;

    @Override
    public void initGui() {
        GuiList guiList = this.list = new GuiList(this.getRepresentedScreen());
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        }
        guiList.getRepresented().registerScrollButtons(7, 8);
        GuiList guiList2 = this.list;
        if (guiList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        }
        guiList2.getRepresented().elementClicked(-1, false, 0, 0);
        this.getRepresentedScreen().getButtonList().add(MinecraftInstance.classProvider.createGuiButton(1, this.getRepresentedScreen().getWidth() / 2 - 100, this.getRepresentedScreen().getHeight() - 30, "Back"));
        this.failed = false;
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(){

            

            
            public final void recoveryUnitInvokePrimitive() {
                GuiContributors.this.loadCredits();
            }
        
                @Override public kotlin.Unit invoke() { recoveryUnitInvokePrimitive(); return kotlin.Unit.INSTANCE; }
}, 31, null);
    }

    @Override
    public void drawScreen(int n, int n2, float f) {
        int n3;
        this.getRepresentedScreen().drawBackground(0);
        GuiList guiList = this.list;
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        }
        guiList.getRepresented().drawScreen(n, n2, f);
        RenderUtils.drawRect((float)this.getRepresentedScreen().getWidth() / 4.0f, 40.0f, (float)this.getRepresentedScreen().getWidth(), (float)this.getRepresentedScreen().getHeight() - 40.0f, Integer.MIN_VALUE);
        GuiList guiList2 = this.list;
        if (guiList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        }
        if (guiList2.getSelectedSlot$LiquidBounce() != -1) {
            GuiList guiList3 = this.list;
            if (guiList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
            }
            Credit credit = this.credits.get(guiList3.getSelectedSlot$LiquidBounce());
            int n4 = 45;
            int n5 = this.getRepresentedScreen().getWidth() / 4 + 5;
            n3 = 0;
            CustomTexture customTexture = credit.getAvatar();
            int n6 = this.getRepresentedScreen().getFontRendererObj().getFontHeight() * 4;
            if (customTexture != null) {
                GL11.glPushAttrib(1048575);
                MinecraftInstance.classProvider.getGlStateManager().enableAlpha();
                MinecraftInstance.classProvider.getGlStateManager().enableBlend();
                MinecraftInstance.classProvider.getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
                MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                MinecraftInstance.classProvider.getGlStateManager().bindTexture(customTexture.getTextureId());
                GL11.glBegin(7);
                GL11.glTexCoord2f(0.0f, 0.0f);
                GL11.glVertex2i((int)n5, (int)n4);
                GL11.glTexCoord2f(0.0f, 1.0f);
                GL11.glVertex2i((int)n5, (int)(n4 + n6));
                GL11.glTexCoord2f(1.0f, 1.0f);
                GL11.glVertex2i((int)(n5 + n6), (int)(n4 + n6));
                GL11.glTexCoord2f(1.0f, 0.0f);
                GL11.glVertex2i((int)(n5 + n6), (int)n4);
                GL11.glEnd();
                MinecraftInstance.classProvider.getGlStateManager().bindTexture(0);
                MinecraftInstance.classProvider.getGlStateManager().disableBlend();
                n3 = n6;
                GL11.glPopAttrib();
            }
            n4 += n6;
            String string = "@" + credit.getName();
            float f2 = n5 + n3 + 5;
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
            Fonts.font40.drawString(string, f2, 48.0f, color.getRGB(), true);
            String string2 = credit.getCommits() + " commits \u00a7a" + this.DECIMAL_FORMAT.format((Object)credit.getAdditions()) + "++ \u00a74" + this.DECIMAL_FORMAT.format((Object)credit.getDeletions()) + "--";
            float f3 = n5 + n3 + 5;
            float f4 = n4 - Fonts.font40.getFontHeight();
            Color color2 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color2, "Color.WHITE");
            Fonts.font40.drawString(string2, f3, f4, color2.getRGB(), true);
            for (String string3 : credit.getContributions()) {
                MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                GL11.glBegin(1);
                GL11.glVertex2f((float)n5, (float)((float)(n4 += Fonts.font40.getFontHeight() + 2) + (float)Fonts.font40.getFontHeight() / 2.0f - 1.0f));
                GL11.glVertex2f((float)((float)n5 + 3.0f), (float)((float)n4 + (float)Fonts.font40.getFontHeight() / 2.0f - 1.0f));
                GL11.glEnd();
                float f5 = (float)n5 + 5.0f;
                float f6 = n4;
                Color color3 = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color3, "Color.WHITE");
                Fonts.font40.drawString(string3, f5, f6, color3.getRGB(), true);
                if ((4 & (4 ^ -" ".length())) <= 0) continue;
                return;
            }
        }
        Fonts.font40.drawCenteredString("Contributors", (float)this.getRepresentedScreen().getWidth() / 2.0f, 6.0f, 0xFFFFFF);
        if (this.credits.isEmpty()) {
            if (this.failed) {
                double d = (double)System.currentTimeMillis() * 0.003003003003003003;
                n3 = 0;
                int n7 = (int)((Math.sin(d) + 1.0) * 127.5);
                Fonts.font40.drawCenteredString("Failed to load", (float)this.getRepresentedScreen().getWidth() / 8.0f, (float)this.getRepresentedScreen().getHeight() / 2.0f, new Color(255, n7, n7).getRGB());
                {}
            } else {
                float f7 = (float)this.getRepresentedScreen().getWidth() / 8.0f;
                float f8 = (float)this.getRepresentedScreen().getHeight() / 2.0f;
                Color color = Color.WHITE;
                Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
                Fonts.font40.drawCenteredString("Loading...", f7, f8, color.getRGB());
                RenderUtils.drawLoadingCircle(this.getRepresentedScreen().getWidth() / 8, this.getRepresentedScreen().getHeight() / 2 - 40);
            }
        }
        super.drawScreen(n, n2, f);
    }

    @Override
    public void actionPerformed(@NotNull IGuiButton iGuiButton) {
        Intrinsics.checkParameterIsNotNull(iGuiButton, "button");
        if (iGuiButton.getId() == 1) {
            MinecraftInstance.mc.displayGuiScreen(this.prevGui);
        }
    }

    @Override
    public void keyTyped(char c, int n) {
        try {
        if (1 == n) {
            MinecraftInstance.mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(c, n);
    
        } catch (Throwable recoveryFailure) {
            throw GuiContributors.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    @Override
    public void handleMouseInput() {
        try {
        super.handleMouseInput();
        GuiList guiList = this.list;
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        }
        guiList.getRepresented().handleMouseInput();
    
        } catch (Throwable recoveryFailure) {
            throw GuiContributors.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void loadCredits() {
        try {
            int n;
            Object object;
            Object object2;
            Gson gson = new Gson();
            JsonParser jsonParser = new JsonParser();
            GitHubContributor[] gitHubContributorArray = (GitHubContributor[])gson.fromJson(HttpUtils.get("https://api.github.com/repos/CCBlueX/LiquidBounce/stats/contributors"), GitHubContributor[].class);
            JsonElement jsonElement = jsonParser.parse(HttpUtils.get("https://raw.githubusercontent.com/CCBlueX/LiquidCloud/master/LiquidBounce/contributors.json"));
            Intrinsics.checkExpressionValueIsNotNull(jsonElement, "jsonParser.parse(HttpUti\u2026unce/contributors.json\"))");
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            ArrayList<Credit> arrayList = new ArrayList<Credit>(gitHubContributorArray.length);
            for (GitHubContributor gitHubContributor : gitHubContributorArray) {
                List<String> list;
                boolean bl;
                object2 = null;
                object = jsonObject.get(String.valueOf(gitHubContributor.getAuthor().getId()));
                if (object != null) {
                    object2 = (ContributorInformation)gson.fromJson(((com.google.gson.JsonElement)object), ContributorInformation.class);
                }
                n = 0;
                int n2 = 0;
                int n3 = 0;
                for (GitHubWeek gitHubWeek : gitHubContributor.getWeeks()) {
                    n += gitHubWeek.getAdditions();
                    n2 += gitHubWeek.getDeletions();
                    n3 += gitHubWeek.getCommits();
                    if ("  ".length() > " ".length()) continue;
                    return;
                }
                String string = gitHubContributor.getAuthor().getName();
                String string2 = gitHubContributor.getAuthor().getAvatarUrl();
                ContributorInformation contributorInformation = (ContributorInformation)object2;
                if (contributorInformation != null) {
                    bl = contributorInformation.getTeamMember();
                    {}
                } else {
                    bl = false;
                }
                if (object2 != null && (list = ((ContributorInformation)object2).getContributions()) != null) {
                    {}
                } else {
                    List<String> list2 = Collections.emptyList();
                    list = list2;
                    Intrinsics.checkExpressionValueIsNotNull(list2, "Collections.emptyList()");
                }
                arrayList.add(new Credit(string, string2, null, n, n2, n3, bl, list));
                if (" ".length() != 0) continue;
                return;
            }
            CollectionsKt.sortWith((List)arrayList, (Comparator)new Comparator<Credit>(){

                public int compare(@NotNull Credit credit, @NotNull Credit credit2) {
                    Intrinsics.checkParameterIsNotNull(credit, "o1");
                    Intrinsics.checkParameterIsNotNull(credit2, "o2");
                    if (credit.isTeamMember() && credit2.isTeamMember()) {
                        return -Intrinsics.compare(credit.getCommits(), credit2.getCommits());
                    }
                    if (credit.isTeamMember()) {
                        return -1;
                    }
                    if (credit2.isTeamMember()) {
                        return 1;
                    }
                    return -Intrinsics.compare(credit.getAdditions(), credit2.getAdditions());
                }

            });
            this.credits = arrayList;
            for (Credit credit : arrayList) {
                block23: {
                    try {
                        InputStream inputStream = HttpUtils.requestStream$default(HttpUtils.INSTANCE, credit.getAvatarUrl() + "?s=" + this.getRepresentedScreen().getFontRendererObj().getFontHeight() * 4, "GET", null, 4, null);
                        if (inputStream != null) {
                            Closeable closeable = inputStream;
                            int n4 = 0;
                            object2 = null;
                            try {
                                object = (InputStream)closeable;
                                n = 0;
                                BufferedImage bufferedImage = ImageIO.read((InputStream)object);
                                if (bufferedImage == null) {
                                    Intrinsics.throwNpe();
                                }
                                credit.setAvatar(new CustomTexture(bufferedImage));
                                object = Unit.INSTANCE;
                                {}
                                break block23;
                            }
                            catch (Throwable throwable) {
                                object2 = throwable;
                                throw throwable;
                            }
                            finally {
                                CloseableKt.closeFinally(closeable, (Throwable)object2);
                            }
                        }
                        {}
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                if (5 > 0) continue;
                return;
            }
        }
        catch (Exception exception) {
            ClientUtils.getLogger().error("Failed to load credits.", (Throwable)exception);
            this.failed = true;
        }
    }

    public GuiContributors(@NotNull IGuiScreen iGuiScreen) {
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "prevGui");
        this.prevGui = iGuiScreen;
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        if (numberFormat == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.text.DecimalFormat");
        }
        this.DECIMAL_FORMAT = (DecimalFormat)numberFormat;
        List list = Collections.emptyList();
        Intrinsics.checkExpressionValueIsNotNull(list, "Collections.emptyList()");
        this.credits = list;
    }

    public static final void access$setCredits$p(GuiContributors guiContributors, List list) {
        guiContributors.credits = list;
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0010\bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$ContributorInformation;", "", "name", "", "teamMember", "", "contributions", "", "(Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;Ljava/lang/String;ZLjava/util/List;)V", "getContributions", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getTeamMember", "()Z", "LiquidBounce"})
    public final class ContributorInformation {
        @NotNull
        public final String name;
        public final boolean teamMember;
        @NotNull
        public final List<String> contributions;

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final boolean getTeamMember() {
            return this.teamMember;
        }

        @NotNull
        public final List<String> getContributions() {
            return this.contributions;
        }

        public ContributorInformation(String string, @NotNull boolean bl, List<String> list) {
            Intrinsics.checkParameterIsNotNull(string, "name");
            Intrinsics.checkParameterIsNotNull(list, "contributions");
            this.name = string;
            this.teamMember = bl;
            this.contributions = list;
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006R\u00020\u00070\u0005\u0012\n\u0010\b\u001a\u00060\tR\u00020\u0007\u00a2\u0006\u0002\u0010\nR\u0015\u0010\b\u001a\u00060\tR\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0006R\u00020\u00070\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubContributor;", "", "totalContributions", "", "weeks", "", "Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubWeek;", "Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;", "author", "Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubAuthor;", "(Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;ILjava/util/List;Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubAuthor;)V", "getAuthor", "()Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubAuthor;", "getTotalContributions", "()I", "getWeeks", "()Ljava/util/List;", "LiquidBounce"})
    public final class GitHubContributor {
        @SerializedName(value="total")
        public final int totalContributions;
        @NotNull
        public final List<GitHubWeek> weeks;
        @NotNull
        public final GitHubAuthor author;

        public final int getTotalContributions() {
            return this.totalContributions;
        }

        @NotNull
        public final List<GitHubWeek> getWeeks() {
            return this.weeks;
        }

        @NotNull
        public final GitHubAuthor getAuthor() {
            return this.author;
        }

        public GitHubContributor(@NotNull int n, @NotNull List<GitHubWeek> list, GitHubAuthor gitHubAuthor) {
            Intrinsics.checkParameterIsNotNull(list, "weeks");
            Intrinsics.checkParameterIsNotNull(gitHubAuthor, "author");
            this.totalContributions = n;
            this.weeks = list;
            this.author = gitHubAuthor;
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubWeek;", "", "timestamp", "", "additions", "", "deletions", "commits", "(Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;JIII)V", "getAdditions", "()I", "getCommits", "getDeletions", "getTimestamp", "()J", "LiquidBounce"})
    public final class GitHubWeek {
        @SerializedName(value="w")
        public final long timestamp;
        @SerializedName(value="a")
        public final int additions;
        @SerializedName(value="d")
        public final int deletions;
        @SerializedName(value="c")
        public final int commits;

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final int getAdditions() {
            return this.additions;
        }

        public final int getDeletions() {
            return this.deletions;
        }

        public final int getCommits() {
            return this.commits;
        }

        public GitHubWeek(long l, int n, int n2, int n3) {
            this.timestamp = l;
            this.additions = n;
            this.deletions = n2;
            this.commits = n3;
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\r"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GitHubAuthor;", "", "name", "", "id", "", "avatarUrl", "(Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;Ljava/lang/String;ILjava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "getId", "()I", "getName", "LiquidBounce"})
    public final class GitHubAuthor {
        @SerializedName(value="login")
        @NotNull
        public final String name;
        public final int id;
        @SerializedName(value="avatar_url")
        @NotNull
        public final String avatarUrl;

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final int getId() {
            return this.id;
        }

        @NotNull
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        public GitHubAuthor(String string, @NotNull int n, String string2) {
            Intrinsics.checkParameterIsNotNull(string, "name");
            Intrinsics.checkParameterIsNotNull(string2, "avatarUrl");
            this.name = string;
            this.id = n;
            this.avatarUrl = string2;
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\b\u0080\u0004\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\u0002\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$Credit;", "", "name", "", "avatarUrl", "avatar", "Lnet/ccbluex/liquidbounce/utils/render/CustomTexture;", "additions", "", "deletions", "commits", "isTeamMember", "", "contributions", "", "(Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;Ljava/lang/String;Ljava/lang/String;Lnet/ccbluex/liquidbounce/utils/render/CustomTexture;IIIZLjava/util/List;)V", "getAdditions", "()I", "getAvatar", "()Lnet/ccbluex/liquidbounce/utils/render/CustomTexture;", "setAvatar", "(Lnet/ccbluex/liquidbounce/utils/render/CustomTexture;)V", "getAvatarUrl", "()Ljava/lang/String;", "getCommits", "getContributions", "()Ljava/util/List;", "getDeletions", "()Z", "getName", "LiquidBounce"})
    public final class Credit {
        @NotNull
        public final String name;
        @NotNull
        public final String avatarUrl;
        @Nullable
        public CustomTexture avatar;
        public final int additions;
        public final int deletions;
        public final int commits;
        public final boolean isTeamMember;
        @NotNull
        public final List<String> contributions;

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        @Nullable
        public final CustomTexture getAvatar() {
            return this.avatar;
        }

        public final void setAvatar(@Nullable CustomTexture customTexture) {
            this.avatar = customTexture;
        }

        public final int getAdditions() {
            return this.additions;
        }

        public final int getDeletions() {
            return this.deletions;
        }

        public final int getCommits() {
            return this.commits;
        }

        public final boolean isTeamMember() {
            return this.isTeamMember;
        }

        @NotNull
        public final List<String> getContributions() {
            return this.contributions;
        }

        public Credit(@NotNull String string, @Nullable String string2, CustomTexture customTexture, int n, int n2, int n3, @NotNull boolean bl, List<String> list) {
            Intrinsics.checkParameterIsNotNull(string, "name");
            Intrinsics.checkParameterIsNotNull(string2, "avatarUrl");
            Intrinsics.checkParameterIsNotNull(list, "contributions");
            this.name = string;
            this.avatarUrl = string2;
            this.avatar = customTexture;
            this.additions = n;
            this.deletions = n2;
            this.commits = n3;
            this.isTeamMember = bl;
            this.contributions = list;
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J8\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J(\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\r\u0010\u0016\u001a\u00020\u0006H\u0000\u00a2\u0006\u0002\b\u0017J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/liquidbounce/ui/client/GuiContributors$GuiList;", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiSlot;", "gui", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "(Lnet/ccbluex/liquidbounce/ui/client/GuiContributors;Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;)V", "selectedSlot", "", "drawBackground", "", "drawSlot", "entryID", "p_180791_2_", "p_180791_3_", "p_180791_4_", "mouseXIn", "mouseYIn", "elementClicked", "index", "doubleClick", "", "var3", "var4", "getSelectedSlot", "getSelectedSlot$LiquidBounce", "getSize", "isSelected", "id", "LiquidBounce"})
    private final class GuiList
    extends WrappedGuiSlot {
        public int selectedSlot;

        @Override
        public boolean isSelected(int n) {
            boolean bl;
            if (this.selectedSlot == n) {
                bl = true;
                {}
            } else {
                bl = false;
            }
            return bl;
        }

        @Override
        public int getSize() {
            return GuiContributors.this.credits.size();
        }

        public final int getSelectedSlot$LiquidBounce() {
            int n;
            if (this.selectedSlot > GuiContributors.this.credits.size()) {
                n = -1;
                {}
            } else {
                n = this.selectedSlot;
            }
            return n;
        }

        @Override
        public void elementClicked(int n, boolean bl, int n2, int n3) {
            this.selectedSlot = n;
        }

        @Override
        public void drawSlot(int n, int n2, int n3, int n4, int n5, int n6) {
            Credit credit = (Credit)GuiContributors.this.credits.get(n);
            String string = credit.getName();
            float f = (float)this.getRepresented().getWidth() / 2.0f;
            float f2 = (float)n3 + 2.0f;
            Color color = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.WHITE");
            Fonts.font40.drawCenteredString(string, f, f2, color.getRGB(), true);
        }

        @Override
        public void drawBackground() {
        }

        public GuiList(IGuiScreen iGuiScreen) {
            super(GuiContributors.recoverySuperPrefix1(iGuiScreen), iGuiScreen.getWidth() / 4, iGuiScreen.getHeight(), 40, iGuiScreen.getHeight() - 40, 15);
            this.getRepresented().setListWidth(iGuiScreen.getWidth() * 3 / 13);
            this.getRepresented().setEnableScissor(true);
        }
    }

private static IMinecraft recoverySuperPrefix1(IGuiScreen iGuiScreen) {
Intrinsics.checkParameterIsNotNull(iGuiScreen, "gui");
IMinecraft iMinecraft = MinecraftInstance.mc;
Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
return iMinecraft;
}
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

