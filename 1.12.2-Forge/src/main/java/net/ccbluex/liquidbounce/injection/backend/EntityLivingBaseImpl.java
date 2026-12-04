/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.scoreboard.Team
 *  net.minecraft.util.EnumHand
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityLivingBaseImpl;
import net.ccbluex.liquidbounce.injection.backend.EnumCreatureAttributeImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.injection.backend.PotionEffectImpl;
import net.ccbluex.liquidbounce.injection.backend.PotionImpl;
import net.ccbluex.liquidbounce.injection.backend.TeamImpl;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.EnumHand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\tH\u0016J\u0010\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020AH\u0016J\u0012\u0010B\u001a\u0004\u0018\u00010\t2\u0006\u0010C\u001a\u00020DH\u0016J\u0012\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020\u001bH\u0016J\u0010\u0010H\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020\u001bH\u0016J\b\u0010K\u001a\u00020=H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010 R\u0014\u0010!\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010\"\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u0014\u0010%\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u0014\u0010'\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0014\u0010)\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u0010R$\u0010+\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R$\u0010.\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R$\u00101\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012R\u0016\u00104\u001a\u0004\u0018\u0001058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u001dR\u0014\u0010:\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u001d\u00a8\u0006L"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/EntityLivingBaseImpl;", "T", "Lnet/minecraft/entity/EntityLivingBase;", "Lnet/ccbluex/liquidbounce/injection/backend/EntityImpl;", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;", "wrapped", "(Lnet/minecraft/entity/EntityLivingBase;)V", "activePotionEffects", "", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotionEffect;", "getActivePotionEffects", "()Ljava/util/Collection;", "value", "", "cameraPitch", "getCameraPitch", "()F", "setCameraPitch", "(F)V", "creatureAttribute", "Lnet/ccbluex/liquidbounce/api/minecraft/entity/IEnumCreatureAttribute;", "getCreatureAttribute", "()Lnet/ccbluex/liquidbounce/api/minecraft/entity/IEnumCreatureAttribute;", "health", "getHealth", "setHealth", "hurtTime", "", "getHurtTime", "()I", "isOnLadder", "", "()Z", "isSwingInProgress", "jumpMovementFactor", "getJumpMovementFactor", "setJumpMovementFactor", "maxHealth", "getMaxHealth", "moveForward", "getMoveForward", "moveStrafing", "getMoveStrafing", "prevRotationYawHead", "getPrevRotationYawHead", "setPrevRotationYawHead", "renderYawOffset", "getRenderYawOffset", "setRenderYawOffset", "rotationYawHead", "getRotationYawHead", "setRotationYawHead", "team", "Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/ITeam;", "getTeam", "()Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/ITeam;", "totalArmorValue", "getTotalArmorValue", "totalArmorValue2", "getTotalArmorValue2", "addPotionEffect", "", "effect", "canEntityBeSeen", "it", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "getActivePotionEffect", "potion", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotion;", "getEquipmentInSlot", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "index", "isPotionActive", "removePotionEffectClient", "id", "swingItem", "LiquidBounce"})
public class EntityLivingBaseImpl<T extends EntityLivingBase>
extends EntityImpl<T>
implements IEntityLivingBase {
    @Override
    public float getMaxHealth() {
        return ((EntityLivingBase)this.getWrapped()).func_110138_aP();
    }

    @Override
    public int getTotalArmorValue2() {
        return ((EntityLivingBase)this.getWrapped()).func_70658_aO();
    }

    @Override
    public float getPrevRotationYawHead() {
        return ((EntityLivingBase)this.getWrapped()).field_70758_at;
    }

    @Override
    public void setPrevRotationYawHead(float f) {
        ((EntityLivingBase)this.getWrapped()).field_70758_at = f;
    }

    @Override
    public float getRenderYawOffset() {
        return ((EntityLivingBase)this.getWrapped()).field_70761_aq;
    }

    @Override
    public void setRenderYawOffset(float f) {
        ((EntityLivingBase)this.getWrapped()).field_70761_aq = f;
    }

    @Override
    @NotNull
    public Collection<IPotionEffect> getActivePotionEffects() {
        Collection collection = ((EntityLivingBase)this.getWrapped()).func_70651_bq();
        Intrinsics.checkExpressionValueIsNotNull(collection, "wrapped.activePotionEffects");
        return new WrappedCollection(collection, net.ccbluex.liquidbounce.injection.backend.EntityLivingBaseImpl$activePotionEffects$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.EntityLivingBaseImpl$activePotionEffects$2.INSTANCE);
    }

    @Override
    public boolean isSwingInProgress() {
        return ((EntityLivingBase)this.getWrapped()).field_82175_bq;
    }

    @Override
    public float getCameraPitch() {
        return ((EntityLivingBase)this.getWrapped()).field_70726_aT;
    }

    @Override
    public void setCameraPitch(float f) {
        ((EntityLivingBase)this.getWrapped()).field_70726_aT = f;
    }

    @Override
    @Nullable
    public ITeam getTeam() {
        ITeam iTeam;
        Team team = ((EntityLivingBase)this.getWrapped()).func_96124_cp();
        if (team != null) {
            Team team2 = team;
            boolean bl = false;
            iTeam = new TeamImpl(team2);
            {}
        } else {
            iTeam = null;
        }
        return iTeam;
    }

    @Override
    @NotNull
    public IEnumCreatureAttribute getCreatureAttribute() {
        EnumCreatureAttribute enumCreatureAttribute = ((EntityLivingBase)this.getWrapped()).func_70668_bt();
        Intrinsics.checkExpressionValueIsNotNull(enumCreatureAttribute, "wrapped.creatureAttribute");
        EnumCreatureAttribute enumCreatureAttribute2 = enumCreatureAttribute;
        boolean bl = false;
        return new EnumCreatureAttributeImpl(enumCreatureAttribute2);
    }

    @Override
    public int getHurtTime() {
        return ((EntityLivingBase)this.getWrapped()).field_70737_aN;
    }

    @Override
    public int getTotalArmorValue() {
        return ((EntityLivingBase)this.getWrapped()).func_70658_aO();
    }

    @Override
    public boolean isOnLadder() {
        return ((EntityLivingBase)this.getWrapped()).func_70617_f_();
    }

    @Override
    public float getJumpMovementFactor() {
        return ((EntityLivingBase)this.getWrapped()).field_70747_aH;
    }

    @Override
    public void setJumpMovementFactor(float f) {
        ((EntityLivingBase)this.getWrapped()).field_70747_aH = f;
    }

    @Override
    public float getMoveStrafing() {
        return ((EntityLivingBase)this.getWrapped()).field_70702_br;
    }

    @Override
    public float getMoveForward() {
        return ((EntityLivingBase)this.getWrapped()).field_191988_bg;
    }

    @Override
    public float getHealth() {
        return ((EntityLivingBase)this.getWrapped()).func_110143_aJ();
    }

    @Override
    public void setHealth(float f) {
        ((EntityLivingBase)this.getWrapped()).func_70606_j(f);
    }

    @Override
    public float getRotationYawHead() {
        return ((EntityLivingBase)this.getWrapped()).field_70759_as;
    }

    @Override
    public void setRotationYawHead(float f) {
        ((EntityLivingBase)this.getWrapped()).field_70759_as = f;
    }

    @Override
    public boolean canEntityBeSeen(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "it");
        IEntity iEntity2 = iEntity;
        EntityLivingBase entityLivingBase = (EntityLivingBase)this.getWrapped();
        boolean bl = false;
        net.minecraft.entity.Entity t = ((EntityImpl)iEntity2).getWrapped();
        return entityLivingBase.func_70685_l(t);
    }

    @Override
    public boolean isPotionActive(@NotNull IPotion iPotion) {
        Intrinsics.checkParameterIsNotNull(iPotion, "potion");
        IPotion iPotion2 = iPotion;
        EntityLivingBase entityLivingBase = (EntityLivingBase)this.getWrapped();
        boolean bl = false;
        Potion potion = ((PotionImpl)iPotion2).getWrapped();
        return entityLivingBase.func_70644_a(potion);
    }

    @Override
    public void swingItem() {
        ((EntityLivingBase)this.getWrapped()).func_184609_a(EnumHand.MAIN_HAND);
    }

    @Override
    @Nullable
    public IPotionEffect getActivePotionEffect(@NotNull IPotion iPotion) {
        IPotionEffect iPotionEffect;
        Intrinsics.checkParameterIsNotNull(iPotion, "potion");
        IPotion iPotion2 = iPotion;
        EntityLivingBase entityLivingBase = (EntityLivingBase)this.getWrapped();
        boolean bl = false;
        Potion potion = ((PotionImpl)iPotion2).getWrapped();
        PotionEffect potionEffect = entityLivingBase.func_70660_b(potion);
        if (potionEffect != null) {
            PotionEffect result = potionEffect;
            bl = false;
            iPotionEffect = new PotionEffectImpl(result);
            {}
        } else {
            iPotionEffect = null;
        }
        return iPotionEffect;
    }

    @Override
    public void removePotionEffectClient(int n) {
        ((EntityLivingBase)this.getWrapped()).func_184596_c(Potion.func_188412_a((int)n));
    }

    @Override
    public void addPotionEffect(@NotNull IPotionEffect iPotionEffect) {
        Intrinsics.checkParameterIsNotNull(iPotionEffect, "effect");
        IPotionEffect iPotionEffect2 = iPotionEffect;
        EntityLivingBase entityLivingBase = (EntityLivingBase)this.getWrapped();
        boolean bl = false;
        PotionEffect potionEffect = ((PotionEffectImpl)iPotionEffect2).getWrapped();
        entityLivingBase.func_70690_d(potionEffect);
    }

    @Override
    @Nullable
    public IItemStack getEquipmentInSlot(int n) {
        EntityEquipmentSlot entityEquipmentSlot;
        int n2 = n;
        EntityLivingBase entityLivingBase = (EntityLivingBase)this.getWrapped();
        boolean bl = false;
        switch (n2) {
            case 0: {
                entityEquipmentSlot = EntityEquipmentSlot.FEET;
                if (4 != " ".length()) break;
                return null;
            }
            case 1: {
                entityEquipmentSlot = EntityEquipmentSlot.LEGS;
                if (null == null) break;
                return null;
            }
            case 2: {
                entityEquipmentSlot = EntityEquipmentSlot.CHEST;
                if ("  ".length() != 4) break;
                return null;
            }
            case 3: {
                entityEquipmentSlot = EntityEquipmentSlot.HEAD;
                if (-" ".length() < 4) break;
                return null;
            }
            case 4: {
                entityEquipmentSlot = EntityEquipmentSlot.MAINHAND;
                if (-" ".length() <= 0) break;
                return null;
            }
            case 5: {
                entityEquipmentSlot = EntityEquipmentSlot.OFFHAND;
                if (4 != "   ".length()) break;
                return null;
            }
            default: {
                throw (new IllegalArgumentException("Invalid armorType " + n2));
            }
        }
        EntityEquipmentSlot entityEquipmentSlot2 = entityEquipmentSlot;
        ItemStack itemStack = entityLivingBase.func_184582_a(entityEquipmentSlot2);
        Intrinsics.checkExpressionValueIsNotNull(itemStack, "wrapped.getItemStackFrom\u2026.toEntityEquipmentSlot())");
        ItemStack itemStack2 = itemStack;
        bl = false;
        return new ItemStackImpl(itemStack2);
    }

    public EntityLivingBaseImpl(@NotNull T t) {
        super(recoveryCheckedConstructor1(t, t));
    }

    private static <R> R recoveryCheckedConstructor1(R result, Object checked0) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(checked0, "wrapped");
        return result;
    }
}

