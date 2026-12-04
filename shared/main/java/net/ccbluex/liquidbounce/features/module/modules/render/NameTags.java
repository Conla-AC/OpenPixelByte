/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.AWTFontRenderer;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="NameTags", description="Changes the scale of the nametags so you can always read them.", category=ModuleCategory.RENDER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/NameTags;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "armorValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "borderValue", "botValue", "clearNamesValue", "distanceValue", "fontValue", "Lnet/ccbluex/liquidbounce/value/FontValue;", "healthValue", "pingValue", "scaleValue", "Lnet/ccbluex/liquidbounce/value/FloatValue;", "onRender3D", "", "event", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "renderNameTag", "entity", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "tag", "", "LiquidBounce"})
public final class NameTags
extends Module {
    public final BoolValue healthValue = new BoolValue("Health", true);
    public final BoolValue pingValue = new BoolValue("Ping", true);
    public final BoolValue distanceValue = new BoolValue("Distance", false);
    public final BoolValue armorValue = new BoolValue("Armor", true);
    public final BoolValue clearNamesValue = new BoolValue("ClearNames", false);
    public final FontValue fontValue;
    public final BoolValue borderValue;
    public final FloatValue scaleValue;
    public final BoolValue botValue;

    /*
     * Enabled aggressive block sorting
     */
    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        GL11.glEnable(2848);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        Iterator<IEntity> iterator2 = iWorldClient.getLoadedEntityList().iterator();
        while (true) {
            String string;
            if (!iterator2.hasNext()) {
                GL11.glPopMatrix();
                GL11.glPopAttrib();
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            IEntity iEntity = iterator2.next();
            if (!EntityUtils.isSelected(iEntity, false)) {
                if (" ".length() <= 4) continue;
                return;
            }
            if (AntiBot.isBot(iEntity.asEntityLivingBase()) && !((Boolean)this.botValue.get()).booleanValue()) {
                if ((0x16 & (0x16 ^ -" ".length())) <= 4) continue;
                return;
            }
            IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
            if (((Boolean)this.clearNamesValue.get()).booleanValue()) {
                String string2;
                IIChatComponent iIChatComponent = iEntity.getDisplayName();
                if (iIChatComponent != null) {
                    string2 = iIChatComponent.getUnformattedText();
                    {}
                } else {
                    string2 = null;
                }
                if ((string = ColorUtils.stripColor(string2)) == null) {
                    if ("   ".length() >= 0) continue;
                    return;
                }
            } else {
                IIChatComponent iIChatComponent = iEntity.getDisplayName();
                if (iIChatComponent == null) continue;
                {}
                string = iIChatComponent.getUnformattedText();
            }
            this.renderNameTag(iEntityLivingBase, string);
        }
    }

    public final void renderNameTag(IEntityLivingBase iEntityLivingBase, String string) {
        float f;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        int n;
        int n2;
        String string9;
        String string10;
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        IFontRenderer iFontRenderer = (IFontRenderer)this.fontValue.get();
        boolean bl = AntiBot.isBot(iEntityLivingBase);
        if (bl) {
            string10 = "\u00a73";
            {}
        } else if (iEntityLivingBase.isInvisible()) {
            string10 = "\u00a76";
            {}
        } else if (iEntityLivingBase.isSneaking()) {
            string10 = "\u00a74";
            {}
        } else {
            string10 = string9 = "\u00a77";
        }
        if (MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            n2 = PlayerExtensionKt.getPing(iEntityLivingBase.asEntityPlayer());
            {}
        } else {
            n2 = 0;
        }
        if (((Boolean)this.distanceValue.get()).booleanValue()) {
            string8 = "\u00a77" + MathKt.roundToInt(iEntityPlayerSP2.getDistanceToEntity(iEntityLivingBase)) + "m ";
            {}
        } else {
            string8 = string7 = "";
        }
        if (((Boolean)this.pingValue.get()).booleanValue() && MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            String string11;
            StringBuilder stringBuilder = new StringBuilder();
            if (0 > 200) {
                string11 = "\u00a7c";
                {}
            } else if (0 > 100) {
                string11 = "\u00a7e";
                {}
            } else {
                string11 = "\u00a7a";
            }
            string6 = stringBuilder.append(string11).append(0).append("ms \u00a77").toString();
            {}
        } else {
            string6 = string5 = "";
        }
        if (((Boolean)this.healthValue.get()).booleanValue()) {
            string4 = "\u00a77\u00a7c " + (int)iEntityLivingBase.getHealth() + " HP";
            {}
        } else {
            string4 = string3 = "";
        }
        if (bl) {
            string2 = " \u00a7c\u00a7lBot";
            {}
        } else {
            string2 = "";
        }
        String string12 = string2;
        String string13 = string8 + string6 + string10 + string + string4 + string12;
        GL11.glPushMatrix();
        ITimer iTimer = MinecraftInstance.mc.getTimer();
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        GL11.glTranslated((double)(iEntityLivingBase.getLastTickPosX() + (iEntityLivingBase.getPosX() - iEntityLivingBase.getLastTickPosX()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX()), (double)(iEntityLivingBase.getLastTickPosY() + (iEntityLivingBase.getPosY() - iEntityLivingBase.getLastTickPosY()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosY() + (double)iEntityLivingBase.getEyeHeight() + 0.55), (double)(iEntityLivingBase.getLastTickPosZ() + (iEntityLivingBase.getPosZ() - iEntityLivingBase.getLastTickPosZ()) * (double)iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosZ()));
        GL11.glRotatef((float)(-MinecraftInstance.mc.getRenderManager().getPlayerViewY()), 0.0f, 1.0f, 0.0f);
        GL11.glRotatef((float)MinecraftInstance.mc.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
        float f2 = iEntityPlayerSP2.getDistanceToEntity(iEntityLivingBase) * 0.25f;
        if (NameTags.hbjZwPZRhzlhqEFq(f2, 1.0f) < 0) {
            f2 = 1.0f;
        }
        float f3 = f2 / 100.0f * ((Number)this.scaleValue.get()).floatValue();
        GL11.glScalef((float)(-f3), (float)(-f3), (float)f3);
        AWTFontRenderer.Companion.setAssumeNonVolatile(true);
        float f4 = (float)iFontRenderer.getStringWidth(string13) * 0.5f;
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        if (((Boolean)this.borderValue.get()).booleanValue()) {
            RenderUtils.quickDrawBorderedRect(-f4 - 2.0f, -2.0f, f4 + 4.0f, (float)iFontRenderer.getFontHeight() + 2.0f, 2.0f, new Color(255, 255, 255, 90).getRGB(), Integer.MIN_VALUE);
            {}
        } else {
            RenderUtils.quickDrawRect(-f4 - 2.0f, -2.0f, f4 + 4.0f, (float)iFontRenderer.getFontHeight() + 2.0f, Integer.MIN_VALUE);
        }
        GL11.glEnable(3553);
        float f5 = 1.0f + -f4;
        if (Intrinsics.areEqual(iFontRenderer, Fonts.minecraftFont)) {
            f = 1.0f;
            {}
        } else {
            f = 1.5f;
        }
        iFontRenderer.drawString(string13, f5, f, 0xFFFFFF, true);
        AWTFontRenderer.Companion.setAssumeNonVolatile(false);
        if (((Boolean)this.armorValue.get()).booleanValue() && MinecraftInstance.classProvider.isEntityPlayer(iEntityLivingBase)) {
            int[] nArray;
            MinecraftInstance.mc.getRenderItem().setZLevel(-147.0f);
            for (int n3 : nArray = new int[]{0, 1, 2, 3, 5, 4}) {
                IItemStack iItemStack;
                if ((iItemStack = iEntityLivingBase.getEquipmentInSlot(n3)) != null) {
                    {}
                } else {
                    if (null == null) continue;
                    return;
                }
                MinecraftInstance.mc.getRenderItem().renderItemAndEffectIntoGUI(iItemStack, -50 + n3 * 20, -22);
                if (null == null) continue;
                return;
            }
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
        }
        GL11.glPopMatrix();
    }

    public NameTags() {
        IFontRenderer iFontRenderer = Fonts.font40;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "Fonts.font40");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.borderValue = new BoolValue("Border", true);
        this.scaleValue = new FloatValue("Scale", 1.0f, 1.0f, 4.0f);
        this.botValue = new BoolValue("Bots", true);
    }

    private static int hbjZwPZRhzlhqEFq(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

