/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher
 *  net.minecraft.client.resources.DefaultPlayerSkin
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.client.settings.GameSettings
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 *  net.minecraft.scoreboard.ScorePlayerTeam
 *  net.minecraft.scoreboard.Team
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.registry.RegistryNamespaced
 *  net.minecraft.util.registry.RegistryNamespacedDefaultedByKey
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.ITextComponent$Serializer
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import java.lang.reflect.Field;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.ccbluex.liquidbounce.injection.backend.BlockImpl;
import net.ccbluex.liquidbounce.injection.backend.EnchantmentImpl;
import net.ccbluex.liquidbounce.injection.backend.EnumCreatureAttributeImpl;
import net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl;
import net.ccbluex.liquidbounce.injection.backend.IChatComponentImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.injection.backend.PotionImpl;
import net.ccbluex.liquidbounce.injection.backend.ResourceLocationImpl;
import net.ccbluex.liquidbounce.injection.backend.SlotImpl;
import net.ccbluex.liquidbounce.injection.backend.TeamImpl;
import net.ccbluex.liquidbounce.injection.backend.TileEntityImpl;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.RegistryNamespaced;
import net.minecraft.util.registry.RegistryNamespacedDefaultedByKey;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J)\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0014\"\u00020\u0011H\u0016\u00a2\u0006\u0002\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u0019H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020\u0011H\u0016J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0017H\u0016J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*H\u0016J\u0012\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\u001a\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\n2\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u0004\u0018\u00010*2\u0006\u00104\u001a\u00020\u001eH\u0016J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0019H\u0016J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0011H\u0016J \u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020\u0019H\u0016J\u001a\u0010@\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u0011H\u0016J \u0010D\u001a\u00020\r2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u0011H\u0016J\b\u0010I\u001a\u00020\rH\u0016J\b\u0010J\u001a\u00020\rH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006K"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/ExtractedFunctionsImpl;", "Lnet/ccbluex/liquidbounce/api/IExtractedFunctions;", "()V", "fastRenderField", "Ljava/lang/reflect/Field;", "canAddItemToSlot", "", "slotIn", "Lnet/ccbluex/liquidbounce/api/minecraft/inventory/ISlot;", "stack", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "stackSizeMatters", "disableFastRender", "", "disableStandardItemLighting", "enableStandardItemLighting", "formatI18n", "", "key", "values", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "getBlockById", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "id", "", "getBlockFromName", "name", "getBlockRegistryKeys", "", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "getDefaultSkinLegacy", "getEnchantmentById", "Lnet/ccbluex/liquidbounce/api/minecraft/enchantments/IEnchantment;", "enchantID", "getEnchantmentByLocation", "location", "getEnchantments", "getIdFromBlock", "block", "getIdFromItem", "sb", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItem;", "getItemById", "getItemByName", "getItemRegistryKeys", "getModifierForCreature", "", "heldItem", "creatureAttribute", "Lnet/ccbluex/liquidbounce/api/minecraft/entity/IEnumCreatureAttribute;", "getObjectFromItemRegistry", "res", "getPotionById", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotion;", "potionID", "jsonToComponent", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IIChatComponent;", "toString", "renderTileEntity", "tileEntity", "Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;", "partialTicks", "destroyStage", "scoreboardFormatPlayerName", "scorePlayerTeam", "Lnet/ccbluex/liquidbounce/api/minecraft/scoreboard/ITeam;", "playerName", "sessionServiceJoinServer", "profile", "Lcom/mojang/authlib/GameProfile;", "token", "sessionHash", "setActiveTextureDefaultTexUnit", "setActiveTextureLightMapTexUnit", "LiquidBounce"})
public final class ExtractedFunctionsImpl
implements IExtractedFunctions {
    static private Field fastRenderField;
    public static final ExtractedFunctionsImpl INSTANCE;

    @Override
    @Nullable
    public IBlock getBlockById(int n) {
        BlockImpl blockImpl;
        Block block = Block.func_149729_e((int)n);
        if (block != null) {
            Block block2 = block;
            boolean bl = false;
            boolean bl2 = false;
            Block block3 = block2;
            boolean bl3 = false;
            blockImpl = new BlockImpl(block3);
            {}
        } else {
            blockImpl = null;
        }
        return blockImpl;
    }

    @Override
    public int getIdFromBlock(@NotNull IBlock iBlock) {
        Intrinsics.checkParameterIsNotNull(iBlock, "block");
        IBlock iBlock2 = iBlock;
        boolean bl = false;
        return Block.func_149682_b((Block)((BlockImpl)iBlock2).getWrapped());
    }

    @Override
    @NotNull
    public IResourceLocation getDefaultSkinLegacy() {
        ResourceLocation resourceLocation = DefaultPlayerSkin.func_177335_a();
        Intrinsics.checkExpressionValueIsNotNull(resourceLocation, "DefaultPlayerSkin.getDefaultSkinLegacy()");
        ResourceLocation resourceLocation2 = resourceLocation;
        boolean bl = false;
        return new ResourceLocationImpl(resourceLocation2);
    }

    @Override
    public float getModifierForCreature(@Nullable IItemStack iItemStack, @NotNull IEnumCreatureAttribute iEnumCreatureAttribute) {
        ItemStack itemStack;
        boolean bl;
        Object object;
        Intrinsics.checkParameterIsNotNull(iEnumCreatureAttribute, "creatureAttribute");
        IItemStack iItemStack2 = iItemStack;
        if (iItemStack2 != null) {
            object = iItemStack2;
            bl = false;
            IItemStack iItemStack3 = (IItemStack)object;
            if (iItemStack3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ItemStackImpl");
            }
            itemStack = ((ItemStackImpl)iItemStack3).getWrapped();
            {}
        } else {
            itemStack = null;
        }
        object = iEnumCreatureAttribute;
        ItemStack itemStack2 = itemStack;
        bl = false;
        EnumCreatureAttribute enumCreatureAttribute = ((EnumCreatureAttributeImpl)object).getWrapped();
        return EnchantmentHelper.func_152377_a((ItemStack)itemStack2, (EnumCreatureAttribute)enumCreatureAttribute);
    }

    @Override
    @Nullable
    public IItem getObjectFromItemRegistry(@NotNull IResourceLocation iResourceLocation) {
        IItem iItem;
        Intrinsics.checkParameterIsNotNull(iResourceLocation, "res");
        IResourceLocation iResourceLocation2 = iResourceLocation;
        RegistryNamespaced registryNamespaced = Item.field_150901_e;
        boolean bl = false;
        ResourceLocation resourceLocation = ((ResourceLocationImpl)iResourceLocation2).getWrapped();
        Item item = (Item)registryNamespaced.func_82594_a((Object)resourceLocation);
        if (item != null) {
            Item result = item;
            bl = false;
            iItem = new ItemImpl<Item>(result);
            {}
        } else {
            iItem = null;
        }
        return iItem;
    }

    @Override
    public void renderTileEntity(@NotNull ITileEntity iTileEntity, float f, int n) {
        Intrinsics.checkParameterIsNotNull(iTileEntity, "tileEntity");
        ITileEntity iTileEntity2 = iTileEntity;
        TileEntityRendererDispatcher tileEntityRendererDispatcher = TileEntityRendererDispatcher.field_147556_a;
        boolean bl = false;
        TileEntity tileEntity = ((TileEntityImpl)iTileEntity2).getWrapped();
        tileEntityRendererDispatcher.func_180546_a(tileEntity, f, n);
    }

    @Override
    @Nullable
    public IBlock getBlockFromName(@NotNull String string) {
        IBlock iBlock;
        Intrinsics.checkParameterIsNotNull(string, "name");
        Block block = Block.func_149684_b((String)string);
        if (block != null) {
            Block block2 = block;
            boolean bl = false;
            iBlock = new BlockImpl(block2);
            {}
        } else {
            iBlock = null;
        }
        return iBlock;
    }

    @Override
    @Nullable
    public IItem getItemByName(@NotNull String string) {
        try {
        Intrinsics.checkParameterIsNotNull(string, "name");
        Object object = Items.class.getField(string).get(null);
        if (object == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.item.Item");
        }
        Item item = (Item)object;
        boolean bl = false;
        return new ItemImpl<Item>(item);
    
        } catch (Throwable recoveryFailure) {
            throw ExtractedFunctionsImpl.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    @Override
    @Nullable
    public IEnchantment getEnchantmentByLocation(@NotNull String string) {
        IEnchantment iEnchantment;
        Intrinsics.checkParameterIsNotNull(string, "location");
        Enchantment enchantment = Enchantment.func_180305_b((String)string);
        if (enchantment != null) {
            Enchantment enchantment2 = enchantment;
            boolean bl = false;
            iEnchantment = new EnchantmentImpl(enchantment2);
            {}
        } else {
            iEnchantment = null;
        }
        return iEnchantment;
    }

    @Override
    @Nullable
    public IEnchantment getEnchantmentById(int n) {
        IEnchantment iEnchantment;
        Enchantment enchantment = Enchantment.func_185262_c((int)n);
        if (enchantment != null) {
            Enchantment enchantment2 = enchantment;
            boolean bl = false;
            iEnchantment = new EnchantmentImpl(enchantment2);
            {}
        } else {
            iEnchantment = null;
        }
        return iEnchantment;
    }

    @Override
    @NotNull
    public Collection<IResourceLocation> getEnchantments() {
        RegistryNamespaced registryNamespaced = Enchantment.field_185264_b;
        Intrinsics.checkExpressionValueIsNotNull(registryNamespaced, "Enchantment.REGISTRY");
        return new WrappedCollection(registryNamespaced.func_148742_b(), net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl$getEnchantments$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl$getEnchantments$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<IResourceLocation> getItemRegistryKeys() {
        RegistryNamespaced registryNamespaced = Item.field_150901_e;
        Intrinsics.checkExpressionValueIsNotNull(registryNamespaced, "Item.REGISTRY");
        return new WrappedCollection(registryNamespaced.func_148742_b(), net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl$getItemRegistryKeys$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl$getItemRegistryKeys$2.INSTANCE);
    }

    @Override
    @NotNull
    public Collection<IResourceLocation> getBlockRegistryKeys() {
        RegistryNamespacedDefaultedByKey registryNamespacedDefaultedByKey = Block.field_149771_c;
        Intrinsics.checkExpressionValueIsNotNull(registryNamespacedDefaultedByKey, "Block.REGISTRY");
        return new WrappedCollection(registryNamespacedDefaultedByKey.func_148742_b(), net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl$getBlockRegistryKeys$1.INSTANCE, net.ccbluex.liquidbounce.injection.backend.ExtractedFunctionsImpl$getBlockRegistryKeys$2.INSTANCE);
    }

    @Override
    public void disableStandardItemLighting() {
        RenderHelper.func_74518_a();
    }

    @Override
    @NotNull
    public String formatI18n(@NotNull String string, String ... stringArray) {
        Intrinsics.checkParameterIsNotNull(string, "key");
        Intrinsics.checkParameterIsNotNull(stringArray, "values");
        String string2 = I18n.func_135052_a((String)string, (Object[])new Object[]{stringArray});
        Intrinsics.checkExpressionValueIsNotNull(string2, "I18n.format(key, values)");
        return string2;
    }

    @Override
    public void sessionServiceJoinServer(@NotNull GameProfile gameProfile, @NotNull String string, @NotNull String string2) {
        try {
        Intrinsics.checkParameterIsNotNull(gameProfile, "profile");
        Intrinsics.checkParameterIsNotNull(string, "token");
        Intrinsics.checkParameterIsNotNull(string2, "sessionHash");
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "Minecraft.getMinecraft()");
        minecraft.func_152347_ac().joinServer(gameProfile, string, string2);
    
        } catch (Throwable recoveryFailure) {
            throw ExtractedFunctionsImpl.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    @Override
    @NotNull
    public IPotion getPotionById(int n) {
        Potion potion = Potion.func_188412_a((int)n);
        if (potion == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(potion, "Potion.getPotionById(potionID)!!");
        Potion potion2 = potion;
        boolean bl = false;
        return new PotionImpl(potion2);
    }

    @Override
    public void enableStandardItemLighting() {
        RenderHelper.func_74519_b();
    }

    @Override
    @NotNull
    public String scoreboardFormatPlayerName(@Nullable ITeam iTeam, @NotNull String string) {
        Team team;
        Intrinsics.checkParameterIsNotNull(string, "playerName");
        ITeam iTeam2 = iTeam;
        if (iTeam2 != null) {
            ITeam iTeam3 = iTeam2;
            boolean bl = false;
            ITeam iTeam4 = iTeam3;
            if (iTeam4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.TeamImpl");
            }
            team = ((TeamImpl)iTeam4).getWrapped();
            {}
        } else {
            team = null;
        }
        String string2 = ScorePlayerTeam.func_96667_a(team, (String)string);
        Intrinsics.checkExpressionValueIsNotNull(string2, "ScorePlayerTeam.formatPl\u2026am?.unwrap(), playerName)");
        return string2;
    }

    @Override
    public void disableFastRender() {
        block4: {
            try {
                Field field = fastRenderField;
                if (field == null) break block4;
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                field.setBoolean(Minecraft.func_71410_x().field_71474_y, false);
            }
            catch (IllegalAccessException illegalAccessException) {
                // empty catch block
            }
            {}
        }
    }

    @Override
    @NotNull
    public IIChatComponent jsonToComponent(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "toString");
        ITextComponent iTextComponent = ITextComponent.Serializer.func_150699_a((String)string);
        if (iTextComponent == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "ITextComponent.Serialize\u2026onToComponent(toString)!!");
        ITextComponent iTextComponent2 = iTextComponent;
        boolean bl = false;
        return new IChatComponentImpl(iTextComponent2);
    }

    @Override
    public void setActiveTextureLightMapTexUnit() {
        GlStateManager.func_179138_g((int)OpenGlHelper.field_77476_b);
    }

    @Override
    public void setActiveTextureDefaultTexUnit() {
        GlStateManager.func_179138_g((int)OpenGlHelper.field_77478_a);
    }

    @Override
    @Nullable
    public IItem getItemById(int n) {
        Item item = Item.func_150899_d((int)n);
        Intrinsics.checkExpressionValueIsNotNull(item, "Item.getItemById(id)");
        Item item2 = item;
        boolean bl = false;
        return new ItemImpl<Item>(item2);
    }

    @Override
    public int getIdFromItem(@NotNull IItem iItem) {
        Intrinsics.checkParameterIsNotNull(iItem, "sb");
        IItem iItem2 = iItem;
        boolean bl = false;
        return Item.func_150891_b(((ItemImpl)iItem2).getWrapped());
    }

    @Override
    public boolean canAddItemToSlot(@NotNull ISlot iSlot, @NotNull IItemStack iItemStack, boolean bl) {
        Intrinsics.checkParameterIsNotNull(iSlot, "slotIn");
        Intrinsics.checkParameterIsNotNull(iItemStack, "stack");
        Object object = iSlot;
        boolean bl2 = false;
        Slot slot = ((SlotImpl)object).getWrapped();
        object = iItemStack;
        Slot slot2 = slot;
        bl2 = false;
        ItemStack itemStack = ((ItemStackImpl)object).getWrapped();
        return Container.func_94527_a((Slot)slot2, (ItemStack)itemStack, (boolean)bl);
    }

    private ExtractedFunctionsImpl() {
    }

    static {
        ExtractedFunctionsImpl extractedFunctionsImpl;
        INSTANCE = extractedFunctionsImpl = new ExtractedFunctionsImpl();
        try {
            Field field;
            fastRenderField = field = GameSettings.class.getDeclaredField("ofFastRender");
            Field field2 = field;
            Intrinsics.checkExpressionValueIsNotNull(field2, "declaredField");
            if (!field2.isAccessible()) {
                field.setAccessible(true);
                {}
            }
        }
        catch (NoSuchFieldException noSuchFieldException) {
            // empty catch block
        }
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

