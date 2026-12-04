/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name="PotionHelp", description="Check Potion Warn for ryf", category=ModuleCategory.MISC)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/PotionWarn;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "checkDelayValue", "Lnet/ccbluex/liquidbounce/value/IntegerValue;", "checkPotionName", "", "checkPotionNameValue", "Lnet/ccbluex/liquidbounce/value/ListValue;", "onUpdate", "", "event", "Lnet/ccbluex/liquidbounce/event/UpdateEvent;", "potionActiveName", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotion;", "potionName", "LiquidBounce"})
public final class PotionWarn
extends Module {
    public final ListValue checkPotionNameValue = new ListValue("CheckPotionName", new String[]{"DamageBoost", "MoveSpeed", "Jump", "Regen"}, "DamageBoost");
    public final IntegerValue checkDelayValue = new IntegerValue("CheckDelay", 2, 2, 100);
    public String checkPotionName = "";

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        block20: {
            block19: {
                block18: {
                    Intrinsics.checkParameterIsNotNull(updateEvent, "event");
                    IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                    if (iEntityPlayerSP == null) {
                        Intrinsics.throwNpe();
                    }
                    if (iEntityPlayerSP.getTicksExisted() % ((Number)this.checkDelayValue.get()).intValue() == 0) {
                        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient == null) {
                            Intrinsics.throwNpe();
                        }
                        for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
                            if (iEntity != null && Intrinsics.areEqual(iEntity, MinecraftInstance.mc.getThePlayer()) ^ true && MinecraftInstance.classProvider.isEntityPlayer(iEntity)) {
                                IEntityLivingBase iEntityLivingBase = iEntity.asEntityLivingBase();
                                IPotion iPotion = this.potionActiveName((String)this.checkPotionNameValue.get());
                                if (iPotion == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (iEntityLivingBase.isPotionActive(iPotion) && EntityUtils.isSelected(iEntity, true)) {
                                    StringBuilder stringBuilder = new StringBuilder().append("PotionHelp\u68c0\u6d4b\u5230").append(iEntity.getName()).append("l\u559d\u4e86").append(this.checkPotionName).append("\uff0c\u79bb\u4f60:[");
                                    IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                                    if (iEntityPlayerSP2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    ClientUtils.displayChatMessage(stringBuilder.append(iEntityPlayerSP2.getDistanceToEntity(iEntity)).append("]").toString());
                                }
                            }
                            if (0 == 0) continue;
                            return;
                        }
                    }
                    String string = (String)this.checkPotionNameValue.get();
                    boolean bl = false;
                    String string2 = string;
                    if (string2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string3 = string2.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                    String string4 = string3;
                    switch (string4) {
                        case "movespeed": {
                            
                            {}
                            break block18;
                        }
                        case "jump\u2018": {
                            
                            {}
                            break block19;
                        }
                        case "damageboost": {
                            
                            {break;}
                            
                        }
                        case "regen": {
                            
                            {}
                            break block20;
                        }
                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string4.hashCode() == 1086816022 || string4.hashCode() == 101495210 || string4.hashCode() == 825451924 || string4.hashCode() == 108392509) {
                return;
            }
}
                    this.checkPotionName = "\u529b\u91cf";
                    if (null == null) return;
                    return;
                }
                this.checkPotionName = "\u901f\u5ea6";
                if (null == null) return;
                return;
            }
            this.checkPotionName = "\u8df3\u8dc3";
            if ((0x4B & (0x4B ^ -" ".length())) <= 0) return;
            return;
        }
        this.checkPotionName = "\u6062\u590d";
        if (-"  ".length() <= 0) return;
        return;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Nullable
    public final IPotion potionActiveName(@NotNull String string) {
        IPotion iPotion;
        block10: {
            block11: {
                block9: {
                    Intrinsics.checkParameterIsNotNull(string, "potionName");
                    String string2 = string;
                    boolean bl = false;
                    String string3 = string2.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).toLowerCase()");
                    string2 = string3;
                    switch (string2) {
                        case "movespeed": {
                            
                            {}
                            break block9;
                        }
                        case "damageboost": {
                            
                            {break;}
                            
                        }
                        case "regen": {
                            
                            {}
                            break block10;
                        }
                        case "jump": {
                            
                            {}
                            break block11;
                        }
                    
        default:
            // Preserve unmatched hash-collision exits from the recovered source.
            if (string2.hashCode() == 1086816022 || string2.hashCode() == 825451924 || string2.hashCode() == 108392509 || string2.hashCode() == 3273774) {
                return null;
            }
}
                    iPotion = MinecraftInstance.classProvider.getPotionEnum(PotionType.STRENGTH);
                    if (null == null) return iPotion;
                    return null;
                }
                iPotion = MinecraftInstance.classProvider.getPotionEnum(PotionType.MOVE_SPEED);
                if (null == null) return iPotion;
                return null;
            }
            iPotion = MinecraftInstance.classProvider.getPotionEnum(PotionType.JUMP);
            if (4 >= "  ".length()) return iPotion;
            return null;
        }
        iPotion = MinecraftInstance.classProvider.getPotionEnum(PotionType.REGENERATION);
        if (5 > 0) return iPotion;
        return null;
    }
}

