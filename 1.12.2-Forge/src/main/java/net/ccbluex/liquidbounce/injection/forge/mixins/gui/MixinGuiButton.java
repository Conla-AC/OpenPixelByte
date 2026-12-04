/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import java.awt.Color;
import net.ccbluex.liquidbounce.recovered.custom.FontDrawer;
import net.ccbluex.liquidbounce.recovered.custom.FontLoaders;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@SideOnly(value=Side.CLIENT)
@Mixin(value={GuiButton.class})
public abstract class MixinGuiButton
extends Gui {
    @Shadow
    @Final
    static protected ResourceLocation field_146122_a;
    @Shadow
    public boolean field_146125_m;
    @Shadow
    public int field_146128_h;
    @Shadow
    public int field_146129_i;
    @Shadow
    public int field_146120_f;
    @Shadow
    public int field_146121_g;
    @Shadow
    public boolean field_146124_l;
    @Shadow
    public String field_146126_j;
    @Shadow
    protected boolean field_146123_n;
    private float cut;
    private float alpha;

    @Shadow
    protected abstract void func_146119_b(Minecraft var1, int var2, int var3);

    @Overwrite
    public void func_191745_a(Minecraft minecraft, int n, int n2, float f) {
        if (this.field_146125_m) {
            FontDrawer fontDrawer = FontLoaders.C18;
            this.field_146123_n = n >= this.field_146128_h && n2 >= this.field_146129_i && n < this.field_146128_h + this.field_146120_f && n2 < this.field_146129_i + this.field_146121_g;
            int n3 = RenderUtils.deltaTime;
            if (this.field_146124_l && this.field_146123_n) {
                this.cut += 0.05f * (float)n3;
                if (this.cut >= 4.0f) {
                    this.cut = 4.0f;
                }
                this.alpha += 0.3f * (float)n3;
                if (this.alpha >= 210.0f) {
                    this.alpha = 210.0f;
                }
            } else {
                this.cut -= 0.05f * (float)n3;
                if (this.cut <= 0.0f) {
                    this.cut = 0.0f;
                }
                this.alpha -= 0.3f * (float)n3;
                if (this.alpha <= 120.0f) {
                    this.alpha = 120.0f;
                }
            }
            RenderUtils.drawRect((float)this.field_146128_h + this.cut, (float)this.field_146129_i, (float)this.field_146128_h + (float)this.field_146120_f - this.cut, (float)this.field_146129_i + (float)this.field_146121_g, this.field_146124_l ? new Color(0.0f, 0.0f, 0.0f, this.alpha / 255.0f).getRGB() : new Color(0.5f, 0.5f, 0.5f, 0.5f).getRGB());
            RenderUtils.drawShadowWithCustomAlpha(this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g, 255.0f);
            minecraft.func_110434_K().func_110577_a(field_146122_a);
            this.func_146119_b(minecraft, n, n2);
            fontDrawer.drawStringWithShadow(this.field_146126_j, this.field_146128_h + this.field_146120_f / 2 - fontDrawer.getStringWidth(this.field_146126_j) / 2, (float)this.field_146129_i + (float)(this.field_146121_g - 5) / 2.0f - 1.0f, Color.WHITE.getRGB());
        }
    }
}

