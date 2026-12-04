/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.inventory.Slot
 *  org.lwjgl.opengl.GL11
 */
package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import java.util.List;
import me.animation.EaseUtils;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.player.InvManager;
import net.ccbluex.liquidbounce.injection.forge.mixins.gui.MixinGuiScreen;
import net.ccbluex.liquidbounce.injection.implementations.IMixinGuiContainer;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GuiContainer.class})
public abstract class MixinGuiContainer
extends MixinGuiScreen
implements IMixinGuiContainer {
    private GuiButton invManagerButton;
    private GuiButton killAuraButton;
    private float progress = 0.0f;
    private long lastMS = 0L;
    @Shadow
    protected int field_146999_f;
    @Shadow
    protected int field_147000_g;

    @Shadow
    protected abstract void func_184098_a(Slot var1, int var2, int var3, ClickType var4);

    @Inject(method={"initGui"}, at={@At(value="HEAD")}, cancellable=true)
    public void injectInitGui(CallbackInfo callbackInfo) {
        GuiButton guiButton;
        GuiButton guiButton2;
        GuiScreen guiScreen = Minecraft.func_71410_x().field_71462_r;
        List list = this.field_146292_n;
        this.killAuraButton = guiButton2 = new GuiButton(1024576, 5, 5, 140, 20, "Disable KillAura");
        list.add(guiButton2);
        int n = 20;
        List list2 = this.field_146292_n;
        this.invManagerButton = guiButton = new GuiButton(321123, 5, 10 + n, 140, 20, "Disable InvManager");
        list2.add(guiButton);
        this.lastMS = System.currentTimeMillis();
        this.progress = 0.0f;
    }

    @Inject(method={"drawScreen"}, at={@At(value="HEAD")}, cancellable=true)
    protected void drawScreenHead(CallbackInfo callbackInfo) {
        this.progress = this.progress >= 1.0f ? 1.0f : (float)(System.currentTimeMillis() - this.lastMS) / 300.0f;
        double d = EaseUtils.easeOutQuart(this.progress);
        RenderUtils.drawGradientSideways(0.0, 0.0, this.field_146999_f, this.field_147000_g, 3, 2);
        GL11.glPushMatrix();
    }

    @Inject(method={"drawScreen"}, at={@At(value="RETURN")}, cancellable=true)
    protected void drawScreenReturn(CallbackInfo callbackInfo) {
        GL11.glPopMatrix();
    }

    @Inject(method={"mouseClicked"}, at={@At(value="RETURN")})
    private void mouseClicked(int n, int n2, int n3, CallbackInfo callbackInfo) {
        for (Object e : this.field_146292_n) {
            GuiButton guiButton = (GuiButton)e;
            if (guiButton.func_146116_c(this.field_146297_k, n, n2) && guiButton.field_146127_k == 1024576) {
                LiquidBounce.moduleManager.getModule(KillAura.class).setState(false);
            }
            if (!guiButton.func_146116_c(this.field_146297_k, n, n2) || guiButton.field_146127_k != 321123) continue;
            LiquidBounce.moduleManager.getModule(InvManager.class).setState(false);
        }
    }

    @Override
    public void publicHandleMouseClick(Slot slot, int n, int n2, ClickType clickType) {
        this.func_184098_a(slot, n, n2, clickType);
    }
}

