/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorld;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.Fonts;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name="BlockOverlay", description="Allows you to change the design of the block overlay.", category=ModuleCategory.RENDER)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/render/BlockOverlay;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "colorBlueValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "colorGreenValue", "colorRainbow", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "colorRedValue", "currentBlock", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "getCurrentBlock", "()Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "infoValue", "getInfoValue", "()Lnet/ccbluex/liquidbounce/value/BoolValue;", "onRender2D", "", "event", "Lnet/ccbluex/liquidbounce/event/Render2DEvent;", "onRender3D", "Lnet/ccbluex/liquidbounce/event/Render3DEvent;", "LiquidBounce"})
public final class BlockOverlay
extends Module {
    public final IntegerValue colorRedValue = new IntegerValue("R", 68, 0, 255);
    public final IntegerValue colorGreenValue = new IntegerValue("G", 117, 0, 255);
    public final IntegerValue colorBlueValue = new IntegerValue("B", 255, 0, 255);
    public final BoolValue colorRainbow = new BoolValue("Rainbow", false);
    @NotNull
    public final BoolValue infoValue = new BoolValue("Info", false);

    @NotNull
    public final BoolValue getInfoValue() {
        return this.infoValue;
    }

    @Nullable
    public final WBlockPos getCurrentBlock() {
        Object object = MinecraftInstance.mc.getObjectMouseOver();
        if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition)object).getBlockPos()) != null) {
            {}
        } else {
            return null;
        }
        Object object2 = object;
        if (BlockUtils.canBeClicked((WBlockPos)object2)) {
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            if (iWorldClient.getWorldBorder().contains((WBlockPos)object2)) {
                return (WBlockPos)object2;
            }
        }
        return null;
    }

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Color color;
        Intrinsics.checkParameterIsNotNull(render3DEvent, "event");
        WBlockPos wBlockPos = this.getCurrentBlock();
        if (wBlockPos != null) {
            {}
        } else {
            return;
        }
        WBlockPos wBlockPos2 = wBlockPos;
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IBlock iBlock = iWorldClient.getBlockState(wBlockPos2).getBlock();
        float f = render3DEvent.getPartialTicks();
        if (((Boolean)this.colorRainbow.get()).booleanValue()) {
            color = ColorUtils.rainbow(0.4f);
            {}
        } else {
            color = new Color(((Number)this.colorRedValue.get()).intValue(), ((Number)this.colorGreenValue.get()).intValue(), ((Number)this.colorBlueValue.get()).intValue(), 102);
        }
        Color color2 = color;
        MinecraftInstance.classProvider.getGlStateManager().enableBlend();
        MinecraftInstance.classProvider.getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
        RenderUtils.glColor(color2);
        GL11.glLineWidth(2.0f);
        MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
        GL11.glDepthMask((boolean)false);
        {}
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        double d = iEntityPlayerSP2.getLastTickPosX() + (iEntityPlayerSP2.getPosX() - iEntityPlayerSP2.getLastTickPosX()) * (double)f;
        double d2 = iEntityPlayerSP2.getLastTickPosY() + (iEntityPlayerSP2.getPosY() - iEntityPlayerSP2.getLastTickPosY()) * (double)f;
        double d3 = iEntityPlayerSP2.getLastTickPosZ() + (iEntityPlayerSP2.getPosZ() - iEntityPlayerSP2.getLastTickPosZ()) * (double)f;
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 == null) {
            Intrinsics.throwNpe();
        }
        IWorld iWorld = iWorldClient2;
        IWorldClient iWorldClient3 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient3 == null) {
            Intrinsics.throwNpe();
        }
        IAxisAlignedBB iAxisAlignedBB = iBlock.getSelectedBoundingBox(iWorld, iWorldClient3.getBlockState(wBlockPos2), wBlockPos2).expand(0.002f, 0.002f, 0.002f).offset(-d, -d2, -d3);
        RenderUtils.drawSelectionBoundingBox(iAxisAlignedBB);
        RenderUtils.drawFilledBox(iAxisAlignedBB);
        GL11.glDepthMask((boolean)true);
        MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
        MinecraftInstance.classProvider.getGlStateManager().disableBlend();
        MinecraftInstance.classProvider.getGlStateManager().resetColor();
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        Intrinsics.checkParameterIsNotNull(render2DEvent, "event");
        if (((Boolean)this.infoValue.get()).booleanValue()) {
            IBlock iBlock;
            WBlockPos wBlockPos = this.getCurrentBlock();
            if (wBlockPos != null) {
                {}
            } else {
                return;
            }
            WBlockPos wBlockPos2 = wBlockPos;
            boolean bl = false;
            Object object = MinecraftInstance.mc.getTheWorld();
            if (object != null && (object = ((net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient)object).getBlockState(wBlockPos2)) != null) {
                iBlock = ((net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState)object).getBlock();
                {}
            } else {
                iBlock = null;
            }
            if (iBlock != null) {
                {}
            } else {
                return;
            }
            IBlock iBlock2 = iBlock;
            String string = iBlock2.getLocalizedName() + " \u00a77ID: " + MinecraftInstance.functions.getIdFromBlock(iBlock2);
            IMinecraft iMinecraft = MinecraftInstance.mc;
            Intrinsics.checkExpressionValueIsNotNull(iMinecraft, "mc");
            IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(iMinecraft);
            float f = (float)(iScaledResolution.getScaledWidth() / 2) - 2.0f;
            float f2 = (float)(iScaledResolution.getScaledHeight() / 2) + 5.0f;
            float f3 = (float)(iScaledResolution.getScaledWidth() / 2 + Fonts.font40.getStringWidth(string)) + 2.0f;
            float f4 = (float)(iScaledResolution.getScaledHeight() / 2) + 16.0f;
            Color color = Color.BLACK;
            Intrinsics.checkExpressionValueIsNotNull(color, "Color.BLACK");
            int n = color.getRGB();
            Color color2 = Color.BLACK;
            Intrinsics.checkExpressionValueIsNotNull(color2, "Color.BLACK");
            RenderUtils.drawBorderedRect(f, f2, f3, f4, 3.0f, n, color2.getRGB());
            MinecraftInstance.classProvider.getGlStateManager().resetColor();
            float f5 = (float)iScaledResolution.getScaledWidth() / 2.0f;
            float f6 = (float)iScaledResolution.getScaledHeight() / 2.0f + 7.0f;
            Color color3 = Color.WHITE;
            Intrinsics.checkExpressionValueIsNotNull(color3, "Color.WHITE");
            Fonts.font40.drawString(string, f5, f6, color3.getRGB(), false);
        }
    }
}

