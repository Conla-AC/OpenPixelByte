/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemArmor;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="Teams", description="Prevents Killaura from attacking team mates.", category=ModuleCategory.MISC)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/Teams;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "AntiBot1Value", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "armorColor2Value", "armorColorValue", "armorIndexValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "colorValue", "gommeSWValue", "scoreboardValue", "isInYourTeam", "", "entity", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "LiquidBounce"})
public final class Teams
extends Module {
    public final BoolValue scoreboardValue = new BoolValue("ScoreboardTeam", true);
    public final BoolValue colorValue = new BoolValue("Color", true);
    public final BoolValue gommeSWValue = new BoolValue("GommeSW", false);
    public final BoolValue armorColorValue = new BoolValue("ArmorColor", false);
    public final BoolValue armorColor2Value = new BoolValue("Hyt4v4", false);
    public final BoolValue AntiBot1Value = new BoolValue("Hyt4v4Anti", false);
    public final IntegerValue armorIndexValue = new IntegerValue("ArmorIndex", 3, 0, 3);

    public final boolean isInYourTeam(@NotNull IEntityLivingBase iEntityLivingBase) {
        IItemArmor iItemArmor;
        IItemStack iItemStack;
        IItemArmor iItemArmor2;
        Object object;
        Object object2;
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "entity");
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return false;
        }
        IEntityPlayerSP iEntityPlayerSP2 = iEntityPlayerSP;
        if (((Boolean)this.scoreboardValue.get()).booleanValue() && iEntityPlayerSP2.getTeam() != null && iEntityLivingBase.getTeam() != null) {
            ITeam iTeam = iEntityPlayerSP2.getTeam();
            if (iTeam == null) {
                Intrinsics.throwNpe();
            }
            ITeam iTeam2 = iEntityLivingBase.getTeam();
            if (iTeam2 == null) {
                Intrinsics.throwNpe();
            }
            if (iTeam.isSameTeam(iTeam2)) {
                return true;
            }
        }
        IIChatComponent iIChatComponent = iEntityPlayerSP2.getDisplayName();
        if (((Boolean)this.AntiBot1Value.get()).booleanValue()) {
            if (iEntityPlayerSP2.getInventory().getArmorInventory().get(3) != null) {
                Object object3 = object2 = iEntityPlayerSP2.getInventory().getArmorInventory().get(3);
                if (object3 == null) {
                    Intrinsics.throwNpe();
                }
                IItem iItem = ((IItemStack)object3).getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                object = iItem.asItemArmor();
            }
            object2 = iEntityLivingBase.asEntityPlayer();
            if (iEntityPlayerSP2.getInventory().getArmorInventory().get(3) != null && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object2).getInventory().getArmorInventory().get(3) != null) {
                Object object4 = object = iEntityPlayerSP2.getInventory().getArmorInventory().get(3);
                if (object4 == null) {
                    Intrinsics.throwNpe();
                }
                IItem iItem = ((IItemStack)object4).getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                iItemArmor2 = iItem.asItemArmor();
                iItemStack = ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object2).getInventory().getArmorInventory().get(3);
                IItem iItem2 = ((IItemStack)object).getItem();
                if (iItem2 == null) {
                    Intrinsics.throwNpe();
                }
                iItemArmor = iItem2.asItemArmor();
                IItemStack iItemStack2 = iItemStack;
                if (iItemStack2 == null) {
                    Intrinsics.throwNpe();
                }
                if (Intrinsics.areEqual(String.valueOf(iItemArmor.getColor(iItemStack2)), "10511680")) {
                    return true;
                }
                if (iItemArmor2.getColor((IItemStack)object) == iItemArmor.getColor(iItemStack)) {
                    return true;
                }
            }
        }
        if (((Boolean)this.armorColor2Value.get()).booleanValue()) {
            if (iEntityPlayerSP2.getInventory().getArmorInventory().get(3) != null) {
                Object object5 = object2 = iEntityPlayerSP2.getInventory().getArmorInventory().get(3);
                if (object5 == null) {
                    Intrinsics.throwNpe();
                }
                IItem iItem = ((IItemStack)object5).getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                object = iItem.asItemArmor();
            }
            object2 = iEntityLivingBase.asEntityPlayer();
            if (iEntityPlayerSP2.getInventory().getArmorInventory().get(3) != null && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object2).getInventory().getArmorInventory().get(3) != null) {
                Object object6 = object = iEntityPlayerSP2.getInventory().getArmorInventory().get(3);
                if (object6 == null) {
                    Intrinsics.throwNpe();
                }
                IItem iItem = ((IItemStack)object6).getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                iItemArmor2 = iItem.asItemArmor();
                iItemStack = ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object2).getInventory().getArmorInventory().get(3);
                IItem iItem3 = ((IItemStack)object).getItem();
                if (iItem3 == null) {
                    Intrinsics.throwNpe();
                }
                iItemArmor = iItem3.asItemArmor();
                int n = iItemArmor2.getColor((IItemStack)object);
                IItemStack iItemStack3 = iItemStack;
                if (iItemStack3 == null) {
                    Intrinsics.throwNpe();
                }
                if (n == iItemArmor.getColor(iItemStack3)) {
                    return true;
                }
            }
        }
        if (((Boolean)this.armorColorValue.get()).booleanValue()) {
            object2 = iEntityLivingBase.asEntityPlayer();
            if (iEntityPlayerSP2.getInventory().getArmorInventory().get(((Number)this.armorIndexValue.get()).intValue()) != null && ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object2).getInventory().getArmorInventory().get(((Number)this.armorIndexValue.get()).intValue()) != null) {
                Object object7 = object = iEntityPlayerSP2.getInventory().getArmorInventory().get(((Number)this.armorIndexValue.get()).intValue());
                if (object7 == null) {
                    Intrinsics.throwNpe();
                }
                IItem iItem = ((IItemStack)object7).getItem();
                if (iItem == null) {
                    Intrinsics.throwNpe();
                }
                iItemArmor2 = iItem.asItemArmor();
                iItemStack = ((net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer)object2).getInventory().getArmorInventory().get(((Number)this.armorIndexValue.get()).intValue());
                IItem iItem4 = ((IItemStack)object).getItem();
                if (iItem4 == null) {
                    Intrinsics.throwNpe();
                }
                iItemArmor = iItem4.asItemArmor();
                int n = iItemArmor2.getColor((IItemStack)object);
                IItemStack iItemStack4 = iItemStack;
                if (iItemStack4 == null) {
                    Intrinsics.throwNpe();
                }
                if (n == iItemArmor.getColor(iItemStack4)) {
                    return true;
                }
            }
        }
        if (((Boolean)this.gommeSWValue.get()).booleanValue() && iIChatComponent != null && iEntityLivingBase.getDisplayName() != null) {
            IIChatComponent iIChatComponent2 = iEntityLivingBase.getDisplayName();
            if (iIChatComponent2 == null) {
                Intrinsics.throwNpe();
            }
            object2 = StringsKt.replace$default(iIChatComponent2.getFormattedText(), "\u00a7r", "", false, 4, null);
            object = StringsKt.replace$default(iIChatComponent.getFormattedText(), "\u00a7r", "", false, 4, null);
            if (StringsKt.startsWith$default((String)object2, "T", false, 2, null) && StringsKt.startsWith$default((String)object, "T", false, 2, null)) {
                char c = ((String)object2).charAt(1);
                boolean bl = false;
                if (Character.isDigit(c)) {
                    c = ((String)object).charAt(1);
                    bl = false;
                    if (Character.isDigit(c)) {
                        boolean bl2;
                        if (((String)object2).charAt(1) == ((String)object).charAt(1)) {
                            bl2 = true;
                            {}
                        } else {
                            bl2 = false;
                        }
                        return bl2;
                    }
                }
            }
        }
        if (((Boolean)this.colorValue.get()).booleanValue() && iIChatComponent != null && iEntityLivingBase.getDisplayName() != null) {
            IIChatComponent iIChatComponent3 = iEntityLivingBase.getDisplayName();
            if (iIChatComponent3 == null) {
                Intrinsics.throwNpe();
            }
            object2 = StringsKt.replace$default(iIChatComponent3.getFormattedText(), "\u00a7r", "", false, 4, null);
            object = StringsKt.replace$default(iIChatComponent.getFormattedText(), "\u00a7r", "", false, 4, null);
            return StringsKt.startsWith$default((String)object2, "" + '\u00a7' + ((String)object).charAt(1), false, 2, null);
        }
        return false;
    }
}

