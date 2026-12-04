/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockAir
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockCactus
 *  net.minecraft.block.BlockCarpet
 *  net.minecraft.block.BlockChest
 *  net.minecraft.block.BlockDynamicLiquid
 *  net.minecraft.block.BlockFence
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.BlockLadder
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockPane
 *  net.minecraft.block.BlockSand
 *  net.minecraft.block.BlockSlab
 *  net.minecraft.block.BlockSlime
 *  net.minecraft.block.BlockSnow
 *  net.minecraft.block.BlockStairs
 *  net.minecraft.block.BlockStaticLiquid
 *  net.minecraft.block.BlockVine
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityOtherPlayerMP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiChat
 *  net.minecraft.client.gui.GuiGameOver
 *  net.minecraft.client.gui.GuiIngameMenu
 *  net.minecraft.client.gui.GuiMultiplayer
 *  net.minecraft.client.gui.GuiOptions
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.gui.GuiWorldSelection
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.gui.inventory.GuiChest
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.gui.inventory.GuiInventory
 *  net.minecraft.client.multiplayer.GuiConnecting
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.renderer.IImageBuffer
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.ThreadDownloadImageData
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.renderer.vertex.VertexBuffer
 *  net.minecraft.client.renderer.vertex.VertexFormat
 *  net.minecraft.client.settings.GameSettings
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.boss.EntityDragon
 *  net.minecraft.entity.item.EntityArmorStand
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityMinecart
 *  net.minecraft.entity.item.EntityMinecartChest
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.entity.monster.EntityGhast
 *  net.minecraft.entity.monster.EntityGolem
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.monster.EntityShulker
 *  net.minecraft.entity.monster.EntitySlime
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.passive.EntityBat
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityFireball
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemAir
 *  net.minecraft.item.ItemAppleGold
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemAxe
 *  net.minecraft.item.ItemBed
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemBoat
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemBucket
 *  net.minecraft.item.ItemBucketMilk
 *  net.minecraft.item.ItemEgg
 *  net.minecraft.item.ItemEnchantedBook
 *  net.minecraft.item.ItemEnderPearl
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemMinecart
 *  net.minecraft.item.ItemPickaxe
 *  net.minecraft.item.ItemPotion
 *  net.minecraft.item.ItemSnowball
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.item.ItemTool
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagDouble
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.network.Packet
 *  net.minecraft.network.PacketBuffer
 *  net.minecraft.network.handshake.client.C00Handshake
 *  net.minecraft.network.login.client.CPacketEncryptionResponse
 *  net.minecraft.network.play.client.CPacketAnimation
 *  net.minecraft.network.play.client.CPacketChatMessage
 *  net.minecraft.network.play.client.CPacketClientStatus
 *  net.minecraft.network.play.client.CPacketClientStatus$State
 *  net.minecraft.network.play.client.CPacketCloseWindow
 *  net.minecraft.network.play.client.CPacketCreativeInventoryAction
 *  net.minecraft.network.play.client.CPacketCustomPayload
 *  net.minecraft.network.play.client.CPacketEntityAction
 *  net.minecraft.network.play.client.CPacketEntityAction$Action
 *  net.minecraft.network.play.client.CPacketHeldItemChange
 *  net.minecraft.network.play.client.CPacketKeepAlive
 *  net.minecraft.network.play.client.CPacketPlayer
 *  net.minecraft.network.play.client.CPacketPlayer$Position
 *  net.minecraft.network.play.client.CPacketPlayer$PositionRotation
 *  net.minecraft.network.play.client.CPacketPlayer$Rotation
 *  net.minecraft.network.play.client.CPacketPlayerDigging
 *  net.minecraft.network.play.client.CPacketPlayerDigging$Action
 *  net.minecraft.network.play.client.CPacketPlayerTryUseItem
 *  net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock
 *  net.minecraft.network.play.client.CPacketResourcePackStatus
 *  net.minecraft.network.play.client.CPacketResourcePackStatus$Action
 *  net.minecraft.network.play.client.CPacketTabComplete
 *  net.minecraft.network.play.client.CPacketUseEntity
 *  net.minecraft.network.play.server.SPacketAnimation
 *  net.minecraft.network.play.server.SPacketCloseWindow
 *  net.minecraft.network.play.server.SPacketEntity
 *  net.minecraft.network.play.server.SPacketEntityVelocity
 *  net.minecraft.network.play.server.SPacketPlayerPosLook
 *  net.minecraft.network.play.server.SPacketResourcePackSend
 *  net.minecraft.network.play.server.SPacketTabComplete
 *  net.minecraft.network.play.server.SPacketTimeUpdate
 *  net.minecraft.network.play.server.SPacketWindowItems
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.stats.StatBase
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntityChest
 *  net.minecraft.tileentity.TileEntityDispenser
 *  net.minecraft.tileentity.TileEntityEnderChest
 *  net.minecraft.tileentity.TileEntityFurnace
 *  net.minecraft.tileentity.TileEntityHopper
 *  net.minecraft.tileentity.TileEntityShulkerBox
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Session
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.event.ClickEvent
 *  net.minecraft.util.text.event.ClickEvent$Action
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.client.GuiModList
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import io.netty.buffer.ByteBuf;
import java.awt.image.BufferedImage;
import java.io.File;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.BlockType;
import net.ccbluex.liquidbounce.api.enums.EnchantmentType;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.enums.MaterialType;
import net.ccbluex.liquidbounce.api.enums.StatType;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityOtherPlayerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IThreadDownloadImageData;
import net.ccbluex.liquidbounce.api.minecraft.client.render.WIImageBuffer;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.IDynamicTexture;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IGlStateManager;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.vertex.IVertexBuffer;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IGameSettings;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.nbt.IJsonToNBT;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagDouble;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagString;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketAnimation;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketClientStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCloseWindow;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketHeldItemChange;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketKeepAlive;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerBlockPlacement;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerPosLook;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketResourcePackStatus;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.ISession;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.ccbluex.liquidbounce.api.util.WrappedCreativeTabs;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.AxisAlignedBBImpl;
import net.ccbluex.liquidbounce.injection.backend.Backend;
import net.ccbluex.liquidbounce.injection.backend.BlockImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketAnimationImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketClientStatusImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketCloseWindowImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketCustomPayloadImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketEntityActionImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketHeldItemChangeImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketKeepAliveImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketPlayerBlockPlacementImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketPlayerImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketPlayerPosLookImpl;
import net.ccbluex.liquidbounce.injection.backend.CPacketUseEntityImpl;
import net.ccbluex.liquidbounce.injection.backend.ClassProviderImpl$WhenMappings;
import net.ccbluex.liquidbounce.injection.backend.ClickEventImpl;
import net.ccbluex.liquidbounce.injection.backend.CreativeTabsImpl;
import net.ccbluex.liquidbounce.injection.backend.DynamicTextureImpl;
import net.ccbluex.liquidbounce.injection.backend.EnchantmentImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityImpl;
import net.ccbluex.liquidbounce.injection.backend.EntityOtherPlayerMPImpl;
import net.ccbluex.liquidbounce.injection.backend.EnumFacingImpl;
import net.ccbluex.liquidbounce.injection.backend.FontRendererImpl;
import net.ccbluex.liquidbounce.injection.backend.GameSettingsImpl;
import net.ccbluex.liquidbounce.injection.backend.GlStateManagerImpl;
import net.ccbluex.liquidbounce.injection.backend.GuiButtonImpl;
import net.ccbluex.liquidbounce.injection.backend.GuiImpl;
import net.ccbluex.liquidbounce.injection.backend.GuiScreenImpl;
import net.ccbluex.liquidbounce.injection.backend.GuiTextFieldImpl;
import net.ccbluex.liquidbounce.injection.backend.IChatComponentImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemImpl;
import net.ccbluex.liquidbounce.injection.backend.ItemStackImpl;
import net.ccbluex.liquidbounce.injection.backend.JsonToNBTImpl;
import net.ccbluex.liquidbounce.injection.backend.MaterialImpl;
import net.ccbluex.liquidbounce.injection.backend.MinecraftImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagCompoundImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagDoubleImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagListImpl;
import net.ccbluex.liquidbounce.injection.backend.NBTTagStringImpl;
import net.ccbluex.liquidbounce.injection.backend.PacketBufferImpl;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.injection.backend.PotionEffectImpl;
import net.ccbluex.liquidbounce.injection.backend.PotionImpl;
import net.ccbluex.liquidbounce.injection.backend.ResourceLocationImpl;
import net.ccbluex.liquidbounce.injection.backend.ScaledResolutionImpl;
import net.ccbluex.liquidbounce.injection.backend.ServerDataImpl;
import net.ccbluex.liquidbounce.injection.backend.SessionImpl;
import net.ccbluex.liquidbounce.injection.backend.StatBaseImpl;
import net.ccbluex.liquidbounce.injection.backend.TessellatorImpl;
import net.ccbluex.liquidbounce.injection.backend.ThreadDownloadImageDataImpl;
import net.ccbluex.liquidbounce.injection.backend.TileEntityImpl;
import net.ccbluex.liquidbounce.injection.backend.VertexBufferImpl;
import net.ccbluex.liquidbounce.injection.backend.VertexFormatImpl;
import net.ccbluex.liquidbounce.injection.backend.WorldClientImpl;
import net.ccbluex.liquidbounce.injection.backend.utils.BackendExtentionsKt$WhenMappings;
import net.ccbluex.liquidbounce.injection.backend.utils.CreativeTabsWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.FontRendererWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiPasswordField;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiScreenWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiSlotWrapper;
import net.ccbluex.liquidbounce.injection.backend.utils.SafeVertexBuffer;
import net.ccbluex.liquidbounce.ui.client.clickgui.ClickGui;
import net.ccbluex.liquidbounce.ui.client.hud.designer.GuiHudDesigner;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStaticLiquid;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiWorldSelection;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAir;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBed;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBoat;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemMinecart;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.CPacketEncryptionResponse;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketCloseWindow;
import net.minecraft.network.play.client.CPacketCreativeInventoryAction;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketKeepAlive;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketResourcePackStatus;
import net.minecraft.network.play.client.CPacketTabComplete;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.server.SPacketAnimation;
import net.minecraft.network.play.server.SPacketCloseWindow;
import net.minecraft.network.play.server.SPacketEntity;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraft.network.play.server.SPacketResourcePackSend;
import net.minecraft.network.play.server.SPacketTabComplete;
import net.minecraft.network.play.server.SPacketTimeUpdate;
import net.minecraft.network.play.server.SPacketWindowItems;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.world.World;
import net.minecraftforge.fml.client.GuiModList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u00c4\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b`\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J8\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J \u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\u0010\u00106\u001a\u0002072\u0006\u0010 \u001a\u00020\u001dH\u0016J\b\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0016J\u0012\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\"H\u0016J:\u0010>\u001a\u00020?2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010\"2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020FH\u0016J \u0010I\u001a\u00020\u001f2\u0006\u00104\u001a\u00020J2\u0006\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020MH\u0016J \u0010N\u001a\u00020;2\u0006\u0010O\u001a\u00020F2\u0006\u0010P\u001a\u00020F2\u0006\u0010<\u001a\u00020=H\u0016J8\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020F2\u0006\u0010P\u001a\u00020F2\u0006\u0010<\u001a\u00020=H\u0016J(\u0010V\u001a\u00020;2\u0006\u0010S\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010W\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020&H\u0016J\u0014\u0010Y\u001a\u0006\u0012\u0002\b\u00030Z2\u0006\u0010[\u001a\u00020\\H\u0016J\u0018\u0010]\u001a\u00020^2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020_H\u0016J\u0018\u0010]\u001a\u00020^2\u0006\u0010`\u001a\u0002032\u0006\u0010a\u001a\u00020bH\u0016J\u0010\u0010c\u001a\u00020d2\u0006\u0010X\u001a\u00020&H\u0016J\u0018\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020&H\u0016J\u0010\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020mH\u0016J\u0018\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020sH\u0016J8\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u001d2\u0006\u0010w\u001a\u00020\u001d2\u0006\u0010x\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020&H\u0016J(\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020&H\u0016J \u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007fH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020z2\u0007\u0010\u0081\u0001\u001a\u00020zH\u0016J\u0012\u0010\u0082\u0001\u001a\u00020z2\u0007\u0010\u0081\u0001\u001a\u00020zH\u0016J\u001c\u0010\u0083\u0001\u001a\u00020z2\u0007\u0010\u0081\u0001\u001a\u00020z2\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0016J<\u0010\u0086\u0001\u001a\u00030\u0087\u00012\u0006\u0010v\u001a\u00020\u001d2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0006\u0010S\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u001d2\u0006\u0010w\u001a\u00020\u001d2\u0006\u0010x\u001a\u00020\u001dH\u0016J\u0012\u0010\u008a\u0001\u001a\u00020z2\u0007\u0010\u0081\u0001\u001a\u00020zH\u0016J<\u0010\u008b\u0001\u001a\u00030\u0087\u00012\u0006\u0010v\u001a\u00020\u001d2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0006\u0010S\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u001d2\u0006\u0010w\u001a\u00020\u001d2\u0006\u0010x\u001a\u00020\u001dH\u0016J\u001c\u0010\u008c\u0001\u001a\u00020\u001f2\u0007\u0010\u008d\u0001\u001a\u00020&2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\n\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0016J\u0013\u0010\u0092\u0001\u001a\u00020\"2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0016J\u0013\u0010\u0092\u0001\u001a\u00020\"2\b\u0010\u0095\u0001\u001a\u00030\u0091\u0001H\u0016J%\u0010\u0092\u0001\u001a\u00020\"2\b\u0010\u0095\u0001\u001a\u00030\u0091\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u001d2\u0007\u0010\u0097\u0001\u001a\u00020\u001dH\u0016J\n\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0016J\u0012\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0006\u0010i\u001a\u00020\u000eH\u0016J\n\u0010\u009c\u0001\u001a\u00030\u009d\u0001H\u0016J\u0013\u0010\u009e\u0001\u001a\u00030\u009f\u00012\u0007\u0010\u00a0\u0001\u001a\u00020&H\u0016J\u0013\u0010\u00a1\u0001\u001a\u00020(2\b\u0010\u00a2\u0001\u001a\u00030\u00a3\u0001H\u0016J$\u0010\u00a4\u0001\u001a\u00030\u00a5\u00012\u0006\u0010v\u001a\u00020\u001d2\u0007\u0010\u00a6\u0001\u001a\u00020\u001d2\u0007\u0010\u00a7\u0001\u001a\u00020\u001dH\u0016J\u0013\u0010\u00a8\u0001\u001a\u00030\u00a9\u00012\u0007\u0010\u00aa\u0001\u001a\u00020&H\u0016J\u0014\u0010\u00ab\u0001\u001a\u00030\u00ac\u00012\b\u0010\u00ad\u0001\u001a\u00030\u00ae\u0001H\u0016J\u0012\u0010\u00af\u0001\u001a\u00030\u00b0\u00012\u0006\u0010|\u001a\u00020}H\u0016J.\u0010\u00b1\u0001\u001a\u00030\u00b2\u00012\u0007\u0010\u00b3\u0001\u001a\u00020&2\u0007\u0010\u00b4\u0001\u001a\u00020&2\u0007\u0010\u00b5\u0001\u001a\u00020&2\u0007\u0010\u00b6\u0001\u001a\u00020&H\u0016J5\u0010\u00b7\u0001\u001a\u00030\u00b8\u00012\n\u0010\u00b9\u0001\u001a\u0005\u0018\u00010\u00ba\u00012\u0007\u0010\u00bb\u0001\u001a\u00020&2\n\u0010\u00bc\u0001\u001a\u0005\u0018\u00010\u00a9\u00012\b\u0010\u00bd\u0001\u001a\u00030\u00be\u0001H\u0016J\u0014\u0010\u00bf\u0001\u001a\u00030\u0094\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00c1\u0001H\u0016J\u0014\u0010\u00c2\u0001\u001a\u00030\u00c3\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00c4\u0001H\u0016J\u0013\u0010\u00c5\u0001\u001a\u00020M2\b\u0010\u00c0\u0001\u001a\u00030\u00c6\u0001H\u0016J\n\u0010\u00c7\u0001\u001a\u00030\u00c8\u0001H\u0016J\u0014\u0010\u00c9\u0001\u001a\u00030\u0091\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00ca\u0001H\u0016J\u0014\u0010\u00cb\u0001\u001a\u00030\u00cc\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00cd\u0001H\u0016J\u0014\u0010\u00ce\u0001\u001a\u00030\u00cf\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00d0\u0001H\u0016J\u0014\u0010\u00d1\u0001\u001a\u00030\u00d2\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00d3\u0001H\u0016J\u0014\u0010\u00d4\u0001\u001a\u00030\u00ae\u00012\b\u0010\u00c0\u0001\u001a\u00030\u00d5\u0001H\u0016J\u0015\u0010\u00d6\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00d9\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00da\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00db\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00dc\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00dd\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00de\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00df\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e0\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e1\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e2\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e3\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e4\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e5\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e6\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e7\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e8\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00e9\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ea\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00eb\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ec\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ed\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ee\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ef\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f0\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f1\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f2\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f3\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f4\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f5\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f6\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f7\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f8\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00f9\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00fa\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00fb\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00fc\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00fd\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00fe\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ff\u0001\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0080\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0081\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0082\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0083\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0084\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0085\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0086\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0087\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0088\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0089\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u008a\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u008b\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u008c\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u008d\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u008e\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u008f\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0090\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0091\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0092\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0093\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0094\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0095\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0096\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0097\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0098\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u0099\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u009a\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u009b\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u009c\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u009d\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u009e\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u009f\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a0\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a1\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a2\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a3\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a4\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a5\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a6\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a7\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a8\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00a9\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00aa\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ab\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ac\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ad\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00ae\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00af\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b0\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b1\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b2\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b3\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b4\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b5\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b6\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u0015\u0010\u00b7\u0002\u001a\u00020=2\n\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d8\u0001H\u0016J\u001d\u0010\u00b8\u0002\u001a\u00030\u00b9\u00022\u0007\u0010\u00b3\u0001\u001a\u00020&2\b\u0010\u00ba\u0002\u001a\u00030\u00bb\u0002H\u0016J\u0014\u0010\u00bc\u0002\u001a\u00030\u0089\u00012\b\u0010\u00bd\u0002\u001a\u00030\u00be\u0002H\u0016J\u0013\u0010\u00bf\u0002\u001a\u00020z2\b\u0010\u00c0\u0002\u001a\u00030\u00c1\u0002H\u0016JG\u0010\u00c2\u0002\u001a\u00030\u00b9\u00022\b\u0010\u00c3\u0002\u001a\u00030\u00c4\u00022\u0006\u0010|\u001a\u00020}2\u0006\u0010w\u001a\u00020\u001d2\u0006\u0010x\u001a\u00020\u001d2\u0007\u0010\u00c5\u0002\u001a\u00020\u001d2\u0007\u0010\u00c6\u0002\u001a\u00020\u001d2\u0007\u0010\u00c7\u0002\u001a\u00020\u001dH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u00c8\u0002"}, d2={"Lnet/ccbluex/liquidbounce/injection/backend/ClassProviderImpl;", "Lnet/ccbluex/liquidbounce/api/IClassProvider;", "()V", "jsonToNBTInstance", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/IJsonToNBT;", "getJsonToNBTInstance", "()Lnet/ccbluex/liquidbounce/api/minecraft/nbt/IJsonToNBT;", "tessellatorInstance", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/ITessellator;", "getTessellatorInstance", "()Lnet/ccbluex/liquidbounce/api/minecraft/client/render/ITessellator;", "createAxisAlignedBB", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;", "minX", "", "minY", "minZ", "maxX", "maxY", "maxZ", "createCPacketAnimation", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketAnimation;", "createCPacketClientStatus", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketClientStatus;", "state", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketClientStatus$WEnumState;", "createCPacketCloseWindow", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketCloseWindow;", "windowId", "", "createCPacketCreativeInventoryAction", "Lnet/ccbluex/liquidbounce/api/minecraft/network/IPacket;", "slot", "itemStack", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItemStack;", "createCPacketCustomPayload", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketCustomPayload;", "channel", "", "payload", "Lnet/ccbluex/liquidbounce/api/network/IPacketBuffer;", "createCPacketEncryptionResponse", "secretKey", "Ljavax/crypto/SecretKey;", "publicKey", "Ljava/security/PublicKey;", "verifyToken", "", "createCPacketEntityAction", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketEntityAction;", "player", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;", "wAction", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketEntityAction$WAction;", "createCPacketHeldItemChange", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketHeldItemChange;", "createCPacketKeepAlive", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketKeepAlive;", "createCPacketPlayer", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketPlayer;", "onGround", "", "createCPacketPlayerBlockPlacement", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketPlayerBlockPlacement;", "stack", "positionIn", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WBlockPos;", "placedBlockDirectionIn", "stackIn", "facingXIn", "", "facingYIn", "facingZIn", "createCPacketPlayerDigging", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketPlayerDigging$WAction;", "pos", "facing", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IEnumFacing;", "createCPacketPlayerLook", "yaw", "pitch", "createCPacketPlayerPosLook", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketPlayerPosLook;", "x", "y", "z", "createCPacketPlayerPosition", "createCPacketTabComplete", "text", "createCPacketTryUseItem", "Lnet/ccbluex/liquidbounce/injection/backend/PacketImpl;", "hand", "Lnet/ccbluex/liquidbounce/api/enums/WEnumHand;", "createCPacketUseEntity", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketUseEntity;", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketUseEntity$WAction;", "entity", "positionVector", "Lnet/ccbluex/liquidbounce/api/minecraft/util/WVec3;", "createChatComponentText", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IIChatComponent;", "createClickEvent", "Lnet/ccbluex/liquidbounce/api/minecraft/event/IClickEvent;", "action", "Lnet/ccbluex/liquidbounce/api/minecraft/event/IClickEvent$WAction;", "value", "createDynamicTexture", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/texture/IDynamicTexture;", "image", "Ljava/awt/image/BufferedImage;", "createEntityOtherPlayerMP", "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityOtherPlayerMP;", "world", "Lnet/ccbluex/liquidbounce/api/minecraft/client/multiplayer/IWorldClient;", "gameProfile", "Lcom/mojang/authlib/GameProfile;", "createGuiButton", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiButton;", "id", "width", "height", "createGuiConnecting", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiScreen;", "parent", "mc", "Lnet/ccbluex/liquidbounce/api/minecraft/client/IMinecraft;", "serverData", "Lnet/ccbluex/liquidbounce/api/minecraft/client/multiplayer/IServerData;", "createGuiModList", "parentScreen", "createGuiMultiplayer", "createGuiOptions", "gameSettings", "Lnet/ccbluex/liquidbounce/api/minecraft/client/settings/IGameSettings;", "createGuiPasswordField", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IGuiTextField;", "iFontRenderer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/gui/IFontRenderer;", "createGuiSelectWorld", "createGuiTextField", "createICPacketResourcePackStatus", "hash", "status", "Lnet/ccbluex/liquidbounce/api/minecraft/network/play/client/ICPacketResourcePackStatus$WAction;", "createItem", "Lnet/ccbluex/liquidbounce/api/minecraft/item/IItem;", "createItemStack", "blockEnum", "Lnet/ccbluex/liquidbounce/api/minecraft/client/block/IBlock;", "item", "amount", "meta", "createNBTTagCompound", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagCompound;", "createNBTTagDouble", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagDouble;", "createNBTTagList", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagList;", "createNBTTagString", "Lnet/ccbluex/liquidbounce/api/minecraft/nbt/INBTTagString;", "string", "createPacketBuffer", "buffer", "Lio/netty/buffer/ByteBuf;", "createPotionEffect", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotionEffect;", "time", "strength", "createResourceLocation", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;", "resourceName", "createSafeVertexBuffer", "Lnet/ccbluex/liquidbounce/api/minecraft/client/renderer/vertex/IVertexBuffer;", "vertexFormat", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/vertex/IVertexFormat;", "createScaledResolution", "Lnet/ccbluex/liquidbounce/api/minecraft/util/IScaledResolution;", "createSession", "Lnet/ccbluex/liquidbounce/api/minecraft/util/ISession;", "name", "uuid", "accessToken", "accountType", "createThreadDownloadImageData", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/IThreadDownloadImageData;", "cacheFileIn", "Ljava/io/File;", "imageUrlIn", "textureResourceLocation", "imageBufferIn", "Lnet/ccbluex/liquidbounce/api/minecraft/client/render/WIImageBuffer;", "getBlockEnum", "type", "Lnet/ccbluex/liquidbounce/api/enums/BlockType;", "getEnchantmentEnum", "Lnet/ccbluex/liquidbounce/api/minecraft/enchantments/IEnchantment;", "Lnet/ccbluex/liquidbounce/api/enums/EnchantmentType;", "getEnumFacing", "Lnet/ccbluex/liquidbounce/api/enums/EnumFacingType;", "getGlStateManager", "Lnet/ccbluex/liquidbounce/api/minecraft/client/renderer/IGlStateManager;", "getItemEnum", "Lnet/ccbluex/liquidbounce/api/enums/ItemType;", "getMaterialEnum", "Lnet/ccbluex/liquidbounce/api/minecraft/block/material/IMaterial;", "Lnet/ccbluex/liquidbounce/api/enums/MaterialType;", "getPotionEnum", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/IPotion;", "Lnet/ccbluex/liquidbounce/api/minecraft/potion/PotionType;", "getStatEnum", "Lnet/ccbluex/liquidbounce/api/minecraft/stats/IStatBase;", "Lnet/ccbluex/liquidbounce/api/enums/StatType;", "getVertexFormatEnum", "Lnet/ccbluex/liquidbounce/api/enums/WDefaultVertexFormats;", "isBlockAir", "obj", "", "isBlockBedrock", "isBlockBush", "isBlockCactus", "isBlockCarpet", "isBlockFence", "isBlockLadder", "isBlockLiquid", "isBlockPane", "isBlockSlab", "isBlockSlime", "isBlockSnow", "isBlockStairs", "isBlockVine", "isCPacketAnimation", "isCPacketChatMessage", "isCPacketClientStatus", "isCPacketCloseWindow", "isCPacketCustomPayload", "isCPacketEntityAction", "isCPacketHandshake", "isCPacketHeldItemChange", "isCPacketKeepAlive", "isCPacketPlayer", "isCPacketPlayerBlockPlacement", "isCPacketPlayerDigging", "isCPacketPlayerLook", "isCPacketPlayerPosLook", "isCPacketPlayerPosition", "isCPacketUseEntity", "isClickGui", "isEntityAnimal", "isEntityArmorStand", "isEntityArrow", "isEntityBat", "isEntityBoat", "isEntityDragon", "isEntityFallingBlock", "isEntityFireball", "isEntityGhast", "isEntityGolem", "isEntityItem", "isEntityLivingBase", "isEntityMinecart", "isEntityMinecartChest", "isEntityMob", "isEntityPlayer", "isEntityShulker", "isEntitySlime", "isEntitySquid", "isEntityTNTPrimed", "isEntityVillager", "isGuiChat", "isGuiChest", "isGuiContainer", "isGuiGameOver", "isGuiHudDesigner", "isGuiIngameMenu", "isGuiInventory", "isItemAir", "isItemAppleGold", "isItemArmor", "isItemAxe", "isItemBed", "isItemBlock", "isItemBoat", "isItemBow", "isItemBucket", "isItemBucketMilk", "isItemEgg", "isItemEnchantedBook", "isItemEnderPearl", "isItemFishingRod", "isItemFood", "isItemMinecart", "isItemPickaxe", "isItemPotion", "isItemSnowball", "isItemSword", "isItemTool", "isSPacketAnimation", "isSPacketCloseWindow", "isSPacketEntity", "isSPacketEntityVelocity", "isSPacketExplosion", "isSPacketPlayerPosLook", "isSPacketResourcePackSend", "isSPacketTabComplete", "isSPacketTimeUpdate", "isSPacketWindowItems", "isTileEntityChest", "isTileEntityDispenser", "isTileEntityEnderChest", "isTileEntityFurnace", "isTileEntityHopper", "isTileEntityShulkerBox", "wrapCreativeTab", "", "wrappedCreativeTabs", "Lnet/ccbluex/liquidbounce/api/util/WrappedCreativeTabs;", "wrapFontRenderer", "fontRenderer", "Lnet/ccbluex/liquidbounce/api/util/IWrappedFontRenderer;", "wrapGuiScreen", "clickGui", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiScreen;", "wrapGuiSlot", "wrappedGuiSlot", "Lnet/ccbluex/liquidbounce/api/util/WrappedGuiSlot;", "top", "bottom", "slotHeight", "LiquidBounce"})
public final class ClassProviderImpl
implements IClassProvider {
    public static final ClassProviderImpl INSTANCE;

    @Override
    @NotNull
    public ITessellator getTessellatorInstance() {
        Tessellator tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator, "Tessellator.getInstance()");
        return new TessellatorImpl(tessellator);
    }

    @Override
    @NotNull
    public IJsonToNBT getJsonToNBTInstance() {
        return JsonToNBTImpl.INSTANCE;
    }

    @Override
    @NotNull
    public IResourceLocation createResourceLocation(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "resourceName");
        return new ResourceLocationImpl(new ResourceLocation(string));
    }

    @Override
    @NotNull
    public IThreadDownloadImageData createThreadDownloadImageData(@Nullable File file, @NotNull String string, @Nullable IResourceLocation iResourceLocation, @NotNull WIImageBuffer wIImageBuffer) {
        ResourceLocation resourceLocation;
        Intrinsics.checkParameterIsNotNull(string, "imageUrlIn");
        Intrinsics.checkParameterIsNotNull(wIImageBuffer, "imageBufferIn");
        File file2 = file;
        String string2 = string;
        IResourceLocation iResourceLocation2 = iResourceLocation;
        if (iResourceLocation2 != null) {
            IResourceLocation iResourceLocation3 = iResourceLocation2;
            String string3 = string2;
            File file3 = file2;
            boolean bl = false;
            IResourceLocation iResourceLocation4 = iResourceLocation3;
            if (iResourceLocation4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ResourceLocationImpl");
            }
            ResourceLocation resourceLocation2 = ((ResourceLocationImpl)iResourceLocation4).getWrapped();
            file2 = file3;
            string2 = string3;
            resourceLocation = resourceLocation2;
            {}
        } else {
            resourceLocation = null;
        }
        IImageBuffer iImageBuffer = new net.ccbluex.liquidbounce.injection.backend.ClassProviderImpl$createThreadDownloadImageData$1(wIImageBuffer);
        ResourceLocation resourceLocation3 = resourceLocation;
        String string4 = string2;
        File file4 = file2;
        ThreadDownloadImageData threadDownloadImageData = new ThreadDownloadImageData(file4, string4, resourceLocation3, iImageBuffer);
        return new ThreadDownloadImageDataImpl<ThreadDownloadImageData>(threadDownloadImageData);
    }

    @Override
    @NotNull
    public IPacketBuffer createPacketBuffer(@NotNull ByteBuf byteBuf) {
        Intrinsics.checkParameterIsNotNull(byteBuf, "buffer");
        return new PacketBufferImpl(new PacketBuffer(byteBuf));
    }

    @Override
    @NotNull
    public IIChatComponent createChatComponentText(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "text");
        return new IChatComponentImpl((ITextComponent)new TextComponentString(string));
    }

    @Override
    @NotNull
    public IClickEvent createClickEvent(@NotNull IClickEvent.WAction wAction, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull((Object)wAction, "action");
        Intrinsics.checkParameterIsNotNull(string, "value");
        IClickEvent.WAction wAction2 = wAction;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$9[wAction2.ordinal()]) {
            case 1: {
                if (null == null) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        ClickEvent.Action action = ClickEvent.Action.OPEN_URL;
        String string2 = string;
        ClickEvent.Action action2 = action;
        ClickEvent clickEvent = new ClickEvent(action2, string2);
        return new ClickEventImpl(clickEvent);
    }

    @Override
    @NotNull
    public IGuiTextField createGuiTextField(int n, @NotNull IFontRenderer iFontRenderer, int n2, int n3, int n4, int n5) {
        Intrinsics.checkParameterIsNotNull(iFontRenderer, "iFontRenderer");
        IFontRenderer iFontRenderer2 = iFontRenderer;
        int n6 = n;
        boolean bl = false;
        FontRenderer fontRenderer = ((FontRendererImpl)iFontRenderer2).getWrapped();
        int n7 = n5;
        int n8 = n4;
        int n9 = n3;
        int n10 = n2;
        FontRenderer fontRenderer2 = fontRenderer;
        int n11 = n6;
        GuiTextField guiTextField = new GuiTextField(n11, fontRenderer2, n10, n9, n8, n7);
        return new GuiTextFieldImpl(guiTextField);
    }

    @Override
    @NotNull
    public IGuiTextField createGuiPasswordField(int n, @NotNull IFontRenderer iFontRenderer, int n2, int n3, int n4, int n5) {
        Intrinsics.checkParameterIsNotNull(iFontRenderer, "iFontRenderer");
        IFontRenderer iFontRenderer2 = iFontRenderer;
        int n6 = n;
        boolean bl = false;
        FontRenderer fontRenderer = ((FontRendererImpl)iFontRenderer2).getWrapped();
        int n7 = n5;
        int n8 = n4;
        int n9 = n3;
        int n10 = n2;
        FontRenderer fontRenderer2 = fontRenderer;
        int n11 = n6;
        GuiTextField guiTextField = new GuiPasswordField(n11, fontRenderer2, n10, n9, n8, n7);
        return new GuiTextFieldImpl(guiTextField);
    }

    @Override
    @NotNull
    public IGuiButton createGuiButton(int n, int n2, int n3, int n4, int n5, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "text");
        return new GuiButtonImpl(new GuiButton(n, n2, n3, n4, n5, string));
    }

    @Override
    public boolean isEntityFireball(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityFireball) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketPlayerDigging(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketPlayerDigging) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketTimeUpdate(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketTimeUpdate) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    @NotNull
    public IGuiButton createGuiButton(int n, int n2, int n3, @NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "text");
        return new GuiButtonImpl(new GuiButton(n, n2, n3, string));
    }

    @Override
    @NotNull
    public ISession createSession(@NotNull String string, @NotNull String string2, @NotNull String string3, @NotNull String string4) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        Intrinsics.checkParameterIsNotNull(string2, "uuid");
        Intrinsics.checkParameterIsNotNull(string3, "accessToken");
        Intrinsics.checkParameterIsNotNull(string4, "accountType");
        return new SessionImpl(new Session(string, string2, string3, string4));
    }

    @Override
    @NotNull
    public IDynamicTexture createDynamicTexture(@NotNull BufferedImage bufferedImage) {
        Intrinsics.checkParameterIsNotNull(bufferedImage, "image");
        return new DynamicTextureImpl<DynamicTexture>(new DynamicTexture(bufferedImage));
    }

    @Override
    @NotNull
    public IItem createItem() {
        return new ItemImpl<Item>(new Item());
    }

    @Override
    @NotNull
    public IItemStack createItemStack(@NotNull IItem iItem, int n, int n2) {
        Intrinsics.checkParameterIsNotNull(iItem, "item");
        IItem iItem2 = iItem;
        boolean bl = false;
        Object t = ((ItemImpl)iItem2).getWrapped();
        int n3 = n2;
        int n4 = n;
        Object t2 = t;
        ItemStack itemStack = new ItemStack(((net.minecraft.item.Item)t2), n4, n3);
        return new ItemStackImpl(itemStack);
    }

    @Override
    @NotNull
    public IItemStack createItemStack(@NotNull IItem iItem) {
        Object t;
        Intrinsics.checkParameterIsNotNull(iItem, "item");
        IItem iItem2 = iItem;
        boolean bl = false;
        Object t2 = t = ((ItemImpl)iItem2).getWrapped();
        ItemStack itemStack = new ItemStack(((net.minecraft.item.Item)t2));
        return new ItemStackImpl(itemStack);
    }

    @Override
    @NotNull
    public IItemStack createItemStack(@NotNull IBlock iBlock) {
        Block block;
        Intrinsics.checkParameterIsNotNull(iBlock, "blockEnum");
        IBlock iBlock2 = iBlock;
        boolean bl = false;
        Block block2 = block = ((BlockImpl)iBlock2).getWrapped();
        ItemStack itemStack = new ItemStack(block2);
        return new ItemStackImpl(itemStack);
    }

    @Override
    @NotNull
    public IAxisAlignedBB createAxisAlignedBB(double d, double d2, double d3, double d4, double d5, double d6) {
        return new AxisAlignedBBImpl(new AxisAlignedBB(d, d2, d3, d4, d5, d6));
    }

    @Override
    @NotNull
    public IScaledResolution createScaledResolution(@NotNull IMinecraft iMinecraft) {
        Minecraft minecraft;
        Intrinsics.checkParameterIsNotNull(iMinecraft, "mc");
        IMinecraft iMinecraft2 = iMinecraft;
        boolean bl = false;
        Minecraft minecraft2 = minecraft = ((MinecraftImpl)iMinecraft2).getWrapped();
        ScaledResolution scaledResolution = new ScaledResolution(minecraft2);
        return new ScaledResolutionImpl(scaledResolution);
    }

    @Override
    @NotNull
    public INBTTagCompound createNBTTagCompound() {
        return new NBTTagCompoundImpl(new NBTTagCompound());
    }

    @Override
    @NotNull
    public INBTTagList createNBTTagList() {
        return new NBTTagListImpl(new NBTTagList());
    }

    @Override
    @NotNull
    public INBTTagString createNBTTagString(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "string");
        return new NBTTagStringImpl<NBTTagString>(new NBTTagString(string));
    }

    @Override
    @NotNull
    public INBTTagDouble createNBTTagDouble(double d) {
        return new NBTTagDoubleImpl<NBTTagDouble>(new NBTTagDouble(d));
    }

    @Override
    @NotNull
    public IEntityOtherPlayerMP createEntityOtherPlayerMP(@NotNull IWorldClient iWorldClient, @NotNull GameProfile gameProfile) {
        Intrinsics.checkParameterIsNotNull(iWorldClient, "world");
        Intrinsics.checkParameterIsNotNull(gameProfile, "gameProfile");
        IWorldClient iWorldClient2 = iWorldClient;
        boolean bl = false;
        WorldClient worldClient = (WorldClient)((WorldClientImpl)iWorldClient2).getWrapped();
        GameProfile gameProfile2 = gameProfile;
        World world = (World)worldClient;
        EntityOtherPlayerMP entityOtherPlayerMP = new EntityOtherPlayerMP(world, gameProfile2);
        return new EntityOtherPlayerMPImpl<EntityOtherPlayerMP>(entityOtherPlayerMP);
    }

    @Override
    @NotNull
    public IPotionEffect createPotionEffect(int n, int n2, int n3) {
        return new PotionEffectImpl(new PotionEffect(Potion.func_188412_a((int)n), n2, n3));
    }

    @Override
    @NotNull
    public IGuiScreen createGuiOptions(@NotNull IGuiScreen iGuiScreen, @NotNull IGameSettings iGameSettings) {
        GameSettings gameSettings;
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "parentScreen");
        Intrinsics.checkParameterIsNotNull(iGameSettings, "gameSettings");
        Object object = iGuiScreen;
        boolean bl = false;
        GuiScreen guiScreen = (GuiScreen)((GuiScreenImpl)object).getWrapped();
        object = iGameSettings;
        bl = false;
        GameSettings gameSettings2 = gameSettings = ((GameSettingsImpl)object).getWrapped();
        GuiScreen guiScreen2 = guiScreen;
        GuiScreen guiScreen3 = (GuiScreen)new GuiOptions(guiScreen2, gameSettings2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiSelectWorld(@NotNull IGuiScreen iGuiScreen) {
        GuiScreen guiScreen;
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "parentScreen");
        IGuiScreen iGuiScreen2 = iGuiScreen;
        boolean bl = false;
        GuiScreen guiScreen2 = guiScreen = (GuiScreen)((GuiScreenImpl)iGuiScreen2).getWrapped();
        GuiScreen guiScreen3 = (GuiScreen)new GuiWorldSelection(guiScreen2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiMultiplayer(@NotNull IGuiScreen iGuiScreen) {
        GuiScreen guiScreen;
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "parentScreen");
        IGuiScreen iGuiScreen2 = iGuiScreen;
        boolean bl = false;
        GuiScreen guiScreen2 = guiScreen = (GuiScreen)((GuiScreenImpl)iGuiScreen2).getWrapped();
        GuiScreen guiScreen3 = (GuiScreen)new GuiMultiplayer(guiScreen2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiModList(@NotNull IGuiScreen iGuiScreen) {
        GuiScreen guiScreen;
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "parentScreen");
        IGuiScreen iGuiScreen2 = iGuiScreen;
        boolean bl = false;
        GuiScreen guiScreen2 = guiScreen = (GuiScreen)((GuiScreenImpl)iGuiScreen2).getWrapped();
        GuiScreen guiScreen3 = (GuiScreen)new GuiModList(guiScreen2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public IGuiScreen createGuiConnecting(@NotNull IGuiScreen iGuiScreen, @NotNull IMinecraft iMinecraft, @NotNull IServerData iServerData) {
        ServerData serverData;
        Intrinsics.checkParameterIsNotNull(iGuiScreen, "parent");
        Intrinsics.checkParameterIsNotNull(iMinecraft, "mc");
        Intrinsics.checkParameterIsNotNull(iServerData, "serverData");
        Object object = iGuiScreen;
        boolean bl = false;
        GuiScreen guiScreen = (GuiScreen)((GuiScreenImpl)object).getWrapped();
        object = iMinecraft;
        bl = false;
        Minecraft minecraft = ((MinecraftImpl)object).getWrapped();
        object = iServerData;
        bl = false;
        ServerData serverData2 = serverData = ((ServerDataImpl)object).getWrapped();
        Minecraft minecraft2 = minecraft;
        GuiScreen guiScreen2 = guiScreen;
        GuiScreen guiScreen3 = (GuiScreen)new GuiConnecting(guiScreen2, minecraft2, serverData2);
        return new GuiScreenImpl<GuiScreen>(guiScreen3);
    }

    @Override
    @NotNull
    public ICPacketHeldItemChange createCPacketHeldItemChange(int n) {
        return new CPacketHeldItemChangeImpl<CPacketHeldItemChange>(new CPacketHeldItemChange(n));
    }

    @Override
    @NotNull
    public ICPacketPlayerBlockPlacement createCPacketPlayerBlockPlacement(@Nullable IItemStack iItemStack) {
        Backend backend = Backend.INSTANCE;
        boolean bl = false;
        throw (new NotImplementedError("1.12.2 doesn't support this feature'"));
    }

    @Override
    @NotNull
    public PacketImpl<?> createCPacketTryUseItem(@NotNull WEnumHand wEnumHand) {
        EnumHand enumHand;
        EnumHand enumHand2;
        Intrinsics.checkParameterIsNotNull((Object)wEnumHand, "hand");
        WEnumHand wEnumHand2 = wEnumHand;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$16[wEnumHand2.ordinal()]) {
            case 1: {
                enumHand2 = EnumHand.MAIN_HAND;
                if (-" ".length() != (6 ^ "  ".length())) break;
                return null;
            }
            case 2: {
                enumHand2 = EnumHand.OFF_HAND;
                if (" ".length() < "   ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        EnumHand enumHand3 = enumHand = enumHand2;
        Packet packet = (Packet)new CPacketPlayerTryUseItem(enumHand3);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public ICPacketPlayerBlockPlacement createCPacketPlayerBlockPlacement(@NotNull WBlockPos wBlockPos, int n, @Nullable IItemStack iItemStack, float f, float f2, float f3) {
        Intrinsics.checkParameterIsNotNull(wBlockPos, "positionIn");
        WBlockPos wBlockPos2 = wBlockPos;
        boolean bl = false;
        BlockPos blockPos = new BlockPos(wBlockPos2.getX(), wBlockPos2.getY(), wBlockPos2.getZ());
        float f4 = f3;
        float f5 = f2;
        float f6 = f;
        EnumHand enumHand = EnumHand.MAIN_HAND;
        EnumFacing enumFacing = EnumFacing.values()[n];
        BlockPos blockPos2 = blockPos;
        CPacketPlayerTryUseItemOnBlock cPacketPlayerTryUseItemOnBlock = new CPacketPlayerTryUseItemOnBlock(blockPos2, enumFacing, enumHand, f6, f5, f4);
        return new CPacketPlayerBlockPlacementImpl<CPacketPlayerTryUseItemOnBlock>(cPacketPlayerTryUseItemOnBlock);
    }

    @Override
    @NotNull
    public ICPacketPlayerPosLook createCPacketPlayerPosLook(double d, double d2, double d3, float f, float f2, boolean bl) {
        return new CPacketPlayerPosLookImpl<CPacketPlayer.PositionRotation>(new CPacketPlayer.PositionRotation(d, d2, d3, f, f2, bl));
    }

    @Override
    @NotNull
    public ICPacketClientStatus createCPacketClientStatus(@NotNull ICPacketClientStatus.WEnumState wEnumState) {
        CPacketClientStatus.State state;
        CPacketClientStatus.State state2;
        Intrinsics.checkParameterIsNotNull((Object)wEnumState, "state");
        ICPacketClientStatus.WEnumState wEnumState2 = wEnumState;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$10[wEnumState2.ordinal()]) {
            case 1: {
                state2 = CPacketClientStatus.State.PERFORM_RESPAWN;
                if ((0x2C & (0x2C ^ -" ".length())) == 0) break;
                return null;
            }
            case 2: {
                state2 = CPacketClientStatus.State.REQUEST_STATS;
                if (" ".length() != "   ".length()) break;
                return null;
            }
            case 3: {
                Backend backend = Backend.INSTANCE;
                boolean bl2 = false;
                throw (new NotImplementedError("1.12.2 doesn't support this feature'"));
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        CPacketClientStatus.State state3 = state = state2;
        CPacketClientStatus cPacketClientStatus = new CPacketClientStatus(state3);
        return new CPacketClientStatusImpl<CPacketClientStatus>(cPacketClientStatus);
    }

    @Override
    @NotNull
    public IPacket createCPacketPlayerDigging(@NotNull ICPacketPlayerDigging.WAction wAction, @NotNull WBlockPos wBlockPos, @NotNull IEnumFacing iEnumFacing) {
        EnumFacing enumFacing;
        CPacketPlayerDigging.Action action;
        Intrinsics.checkParameterIsNotNull((Object)wAction, "wAction");
        Intrinsics.checkParameterIsNotNull(wBlockPos, "pos");
        Intrinsics.checkParameterIsNotNull(iEnumFacing, "facing");
        Object object = wAction;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$12[((Enum)object).ordinal()]) {
            case 1: {
                action = CPacketPlayerDigging.Action.START_DESTROY_BLOCK;
                if (null == null) break;
                return null;
            }
            case 2: {
                action = CPacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                if (4 >= 0) break;
                return null;
            }
            case 3: {
                action = CPacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                if (0 == 0) break;
                return null;
            }
            case 4: {
                action = CPacketPlayerDigging.Action.DROP_ALL_ITEMS;
                if ((0x39 & (0x39 ^ -" ".length())) == 0) break;
                return null;
            }
            case 5: {
                action = CPacketPlayerDigging.Action.DROP_ITEM;
                if (-" ".length() != "   ".length()) break;
                return null;
            }
            case 6: {
                action = CPacketPlayerDigging.Action.RELEASE_USE_ITEM;
                if (null == null) break;
                return null;
            }
            case 7: {
                action = CPacketPlayerDigging.Action.SWAP_HELD_ITEMS;
                if (" ".length() != 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        CPacketPlayerDigging.Action action2 = action;
        object = wBlockPos;
        bl = false;
        BlockPos blockPos = new BlockPos(((WVec3i)object).getX(), ((WVec3i)object).getY(), ((WVec3i)object).getZ());
        object = iEnumFacing;
        bl = false;
        EnumFacing enumFacing2 = enumFacing = ((EnumFacingImpl)object).getWrapped();
        BlockPos blockPos2 = blockPos;
        CPacketPlayerDigging.Action action3 = action2;
        Packet packet = (Packet)new CPacketPlayerDigging(action3, blockPos2, enumFacing2);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public ICPacketPlayer createCPacketPlayerPosition(double d, double d2, double d3, boolean bl) {
        return new CPacketPlayerImpl<CPacketPlayer>((CPacketPlayer)new CPacketPlayer.Position(d, d2, d3, bl));
    }

    @Override
    @NotNull
    public IPacket createICPacketResourcePackStatus(@NotNull String string, @NotNull ICPacketResourcePackStatus.WAction wAction) {
        CPacketResourcePackStatus.Action action;
        CPacketResourcePackStatus.Action action2;
        Intrinsics.checkParameterIsNotNull(string, "hash");
        Intrinsics.checkParameterIsNotNull((Object)wAction, "status");
        ICPacketResourcePackStatus.WAction wAction2 = wAction;
        boolean bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$13[wAction2.ordinal()]) {
            case 1: {
                action2 = CPacketResourcePackStatus.Action.SUCCESSFULLY_LOADED;
                if ("  ".length() < 4) break;
                return null;
            }
            case 2: {
                action2 = CPacketResourcePackStatus.Action.DECLINED;
                if (0 >= 0) break;
                return null;
            }
            case 3: {
                action2 = CPacketResourcePackStatus.Action.FAILED_DOWNLOAD;
                if (null == null) break;
                return null;
            }
            case 4: {
                action2 = CPacketResourcePackStatus.Action.ACCEPTED;
                if ("   ".length() > " ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        CPacketResourcePackStatus.Action action3 = action = action2;
        Packet packet = (Packet)new CPacketResourcePackStatus(action3);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public ICPacketPlayer createCPacketPlayerLook(float f, float f2, boolean bl) {
        return new CPacketPlayerImpl<CPacketPlayer>((CPacketPlayer)new CPacketPlayer.Rotation(f, f2, bl));
    }

    @Override
    @NotNull
    public ICPacketUseEntity createCPacketUseEntity(@NotNull IEntity iEntity, @NotNull ICPacketUseEntity.WAction wAction) {
        ICPacketUseEntity iCPacketUseEntity;
        Intrinsics.checkParameterIsNotNull(iEntity, "player");
        Intrinsics.checkParameterIsNotNull((Object)wAction, "wAction");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$0[wAction.ordinal()]) {
            case 1: {
                IEntity iEntity2 = iEntity;
                boolean bl = false;
                Object t = ((EntityImpl)iEntity2).getWrapped();
                EnumHand enumHand = EnumHand.MAIN_HAND;
                Object t2 = t;
                CPacketUseEntity cPacketUseEntity = new CPacketUseEntity(((net.minecraft.entity.Entity)t2), enumHand);
                iCPacketUseEntity = new CPacketUseEntityImpl<CPacketUseEntity>(cPacketUseEntity);
                if ("  ".length() != 0) break;
                return null;
            }
            case 2: {
                Object t;
                IEntity iEntity3 = iEntity;
                boolean bl = false;
                Object t3 = t = ((EntityImpl)iEntity3).getWrapped();
                CPacketUseEntity cPacketUseEntity = new CPacketUseEntity(((net.minecraft.entity.Entity)t3));
                iCPacketUseEntity = new CPacketUseEntityImpl<CPacketUseEntity>(cPacketUseEntity);
                if ("  ".length() <= "  ".length()) break;
                return null;
            }
            case 3: {
                Backend backend = Backend.INSTANCE;
                boolean bl = false;
                throw (new NotImplementedError("1.12.2 doesn't support this feature'"));
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return iCPacketUseEntity;
    }

    @Override
    @NotNull
    public ICPacketUseEntity createCPacketUseEntity(@NotNull IEntity iEntity, @NotNull WVec3 wVec3) {
        Vec3d vec3d;
        Intrinsics.checkParameterIsNotNull(iEntity, "entity");
        Intrinsics.checkParameterIsNotNull(wVec3, "positionVector");
        Object object = iEntity;
        boolean bl = false;
        Object t = ((EntityImpl)object).getWrapped();
        object = wVec3;
        EnumHand enumHand = EnumHand.MAIN_HAND;
        bl = false;
        Vec3d vec3d2 = vec3d = new Vec3d(((WVec3)object).getXCoord(), ((WVec3)object).getYCoord(), ((WVec3)object).getZCoord());
        EnumHand enumHand2 = enumHand;
        Object t2 = t;
        CPacketUseEntity cPacketUseEntity = new CPacketUseEntity(((net.minecraft.entity.Entity)t2), enumHand2, vec3d2);
        return new CPacketUseEntityImpl<CPacketUseEntity>(cPacketUseEntity);
    }

    @Override
    @NotNull
    public IPacket createCPacketCreativeInventoryAction(int n, @NotNull IItemStack iItemStack) {
        ItemStack itemStack;
        Intrinsics.checkParameterIsNotNull(iItemStack, "itemStack");
        IItemStack iItemStack2 = iItemStack;
        int n2 = n;
        boolean bl = false;
        ItemStack itemStack2 = itemStack = ((ItemStackImpl)iItemStack2).getWrapped();
        int n3 = n2;
        Packet packet = (Packet)new CPacketCreativeInventoryAction(n3, itemStack2);
        return new PacketImpl<Packet<?>>(packet);
    }

    @Override
    @NotNull
    public ICPacketEntityAction createCPacketEntityAction(@NotNull IEntity iEntity, @NotNull ICPacketEntityAction.WAction wAction) {
        CPacketEntityAction.Action action;
        CPacketEntityAction.Action action2;
        Intrinsics.checkParameterIsNotNull(iEntity, "player");
        Intrinsics.checkParameterIsNotNull((Object)wAction, "wAction");
        Object object = iEntity;
        boolean bl = false;
        Object t = ((EntityImpl)object).getWrapped();
        object = wAction;
        bl = false;
        switch (BackendExtentionsKt$WhenMappings.$EnumSwitchMapping$14[((Enum)object).ordinal()]) {
            case 1: {
                action2 = CPacketEntityAction.Action.START_SNEAKING;
                if (" ".length() <= "  ".length()) break;
                return null;
            }
            case 2: {
                action2 = CPacketEntityAction.Action.STOP_SNEAKING;
                if (-4 < 0) break;
                return null;
            }
            case 3: {
                action2 = CPacketEntityAction.Action.STOP_SLEEPING;
                if (null == null) break;
                return null;
            }
            case 4: {
                action2 = CPacketEntityAction.Action.START_SPRINTING;
                if (" ".length() <= "  ".length()) break;
                return null;
            }
            case 5: {
                action2 = CPacketEntityAction.Action.STOP_SPRINTING;
                if (-" ".length() != 0) break;
                return null;
            }
            case 6: {
                action2 = CPacketEntityAction.Action.OPEN_INVENTORY;
                if (-" ".length() <= 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        CPacketEntityAction.Action action3 = action = action2;
        Object t2 = t;
        CPacketEntityAction cPacketEntityAction = new CPacketEntityAction(((net.minecraft.entity.Entity)t2), action3);
        return new CPacketEntityActionImpl<CPacketEntityAction>(cPacketEntityAction);
    }

    @Override
    @NotNull
    public ICPacketCustomPayload createCPacketCustomPayload(@NotNull String string, @NotNull IPacketBuffer iPacketBuffer) {
        PacketBuffer packetBuffer;
        Intrinsics.checkParameterIsNotNull(string, "channel");
        Intrinsics.checkParameterIsNotNull(iPacketBuffer, "payload");
        IPacketBuffer iPacketBuffer2 = iPacketBuffer;
        String string2 = string;
        boolean bl = false;
        PacketBuffer packetBuffer2 = packetBuffer = ((PacketBufferImpl)iPacketBuffer2).getWrapped();
        String string3 = string2;
        CPacketCustomPayload cPacketCustomPayload = new CPacketCustomPayload(string3, packetBuffer2);
        return new CPacketCustomPayloadImpl<CPacketCustomPayload>(cPacketCustomPayload);
    }

    @Override
    @NotNull
    public ICPacketCloseWindow createCPacketCloseWindow(int n) {
        return new CPacketCloseWindowImpl<CPacketCloseWindow>(new CPacketCloseWindow(n));
    }

    @Override
    @NotNull
    public ICPacketCloseWindow createCPacketCloseWindow() {
        return new CPacketCloseWindowImpl<CPacketCloseWindow>(new CPacketCloseWindow());
    }

    @Override
    @NotNull
    public ICPacketPlayer createCPacketPlayer(boolean bl) {
        return new CPacketPlayerImpl<CPacketPlayer>(new CPacketPlayer(bl));
    }

    @Override
    @NotNull
    public IPacket createCPacketTabComplete(@NotNull String string) {
        Intrinsics.checkParameterIsNotNull(string, "text");
        return new PacketImpl<Packet<?>>((Packet)new CPacketTabComplete(string, null, false));
    }

    @Override
    @NotNull
    public ICPacketAnimation createCPacketAnimation() {
        return new CPacketAnimationImpl<CPacketAnimation>(new CPacketAnimation(EnumHand.MAIN_HAND));
    }

    @Override
    @NotNull
    public ICPacketKeepAlive createCPacketKeepAlive() {
        return new CPacketKeepAliveImpl<CPacketKeepAlive>(new CPacketKeepAlive());
    }

    @Override
    public boolean isEntityAnimal(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityAnimal) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntitySquid(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntitySquid) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityBat(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityBat) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityGolem(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityGolem) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityMob(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityMob) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityVillager(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityVillager) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntitySlime(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntitySlime) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityGhast(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityGhast) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityDragon(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityDragon) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityLivingBase(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityLivingBase) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityPlayer(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityPlayer) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityArmorStand(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityArmorStand) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityTNTPrimed(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityTNTPrimed) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityBoat(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityBoat) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityMinecart(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityMinecart) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityItem(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityItem) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityArrow(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityArrow) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityFallingBlock(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityFallingBlock) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityMinecartChest(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityMinecartChest) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isEntityShulker(@Nullable Object object) {
        boolean bl;
        if (object instanceof EntityImpl && ((EntityImpl)object).getWrapped() instanceof EntityShulker) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isTileEntityChest(@Nullable Object object) {
        boolean bl;
        if (object instanceof TileEntityImpl && ((TileEntityImpl)object).getWrapped() instanceof TileEntityChest) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isTileEntityEnderChest(@Nullable Object object) {
        boolean bl;
        if (object instanceof TileEntityImpl && ((TileEntityImpl)object).getWrapped() instanceof TileEntityEnderChest) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isTileEntityFurnace(@Nullable Object object) {
        boolean bl;
        if (object instanceof TileEntityImpl && ((TileEntityImpl)object).getWrapped() instanceof TileEntityFurnace) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isTileEntityDispenser(@Nullable Object object) {
        boolean bl;
        if (object instanceof TileEntityImpl && ((TileEntityImpl)object).getWrapped() instanceof TileEntityDispenser) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isTileEntityHopper(@Nullable Object object) {
        boolean bl;
        if (object instanceof TileEntityImpl && ((TileEntityImpl)object).getWrapped() instanceof TileEntityHopper) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isTileEntityShulkerBox(@Nullable Object object) {
        boolean bl;
        if (object instanceof TileEntityImpl && ((TileEntityImpl)object).getWrapped() instanceof TileEntityShulkerBox) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketEntity(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketEntity) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketResourcePackSend(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketResourcePackSend) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketPlayerPosLook(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketPlayerPosLook) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketAnimation(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketAnimation) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketEntityVelocity(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketEntityVelocity) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketExplosion(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketEntityVelocity) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketCloseWindow(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketCloseWindow) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketTabComplete(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketTabComplete) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketPlayer(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketPlayer) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketPlayerBlockPlacement(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketPlayerTryUseItemOnBlock) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketUseEntity(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketUseEntity) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketCloseWindow(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketCloseWindow) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketChatMessage(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketChatMessage) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketKeepAlive(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketKeepAlive) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketPlayerPosition(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketPlayer.Position) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketPlayerPosLook(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketPlayer.PositionRotation) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketClientStatus(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketClientStatus) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketAnimation(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketAnimation) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketEntityAction(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketEntityAction) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isSPacketWindowItems(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof SPacketWindowItems) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketHeldItemChange(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketHeldItemChange) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketPlayerLook(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketPlayer.Rotation) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketCustomPayload(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof CPacketCustomPayload) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isCPacketHandshake(@Nullable Object object) {
        boolean bl;
        if (object instanceof PacketImpl && ((PacketImpl)object).getWrapped() instanceof C00Handshake) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemSword(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemSword) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemTool(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemTool) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemArmor(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemArmor) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemPotion(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemPotion) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemBlock(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemBlock) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemBow(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemBow) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemBucket(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemBucket) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemFood(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemFood) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemBucketMilk(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemBucketMilk) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemPickaxe(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemPickaxe) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemAxe(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemAxe) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemBed(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemBed) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemEnderPearl(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemEnderPearl) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemEnchantedBook(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemEnchantedBook) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemBoat(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemBoat) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemMinecart(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemMinecart) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemAppleGold(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemAppleGold) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemSnowball(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemSnowball) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemEgg(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemEgg) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemFishingRod(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemFishingRod) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isItemAir(@Nullable Object object) {
        boolean bl;
        if (object instanceof ItemImpl && ((ItemImpl)object).getWrapped() instanceof ItemAir) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockAir(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockAir) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockFence(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockFence) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockSnow(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockSnow) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockLadder(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockLadder) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockVine(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockVine) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockSlime(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockSlime) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockSlab(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockSlab) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockStairs(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockStairs) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockCarpet(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockCarpet) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockPane(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockPane) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockLiquid(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockLiquid) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockCactus(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockCactus) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockBedrock(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && Intrinsics.areEqual(((BlockImpl)object).getWrapped(), Blocks.field_150357_h)) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isBlockBush(@Nullable Object object) {
        boolean bl;
        if (object instanceof BlockImpl && ((BlockImpl)object).getWrapped() instanceof BlockBush) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiInventory(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiImpl && ((GuiImpl)object).getWrapped() instanceof GuiInventory) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiContainer(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiImpl && ((GuiImpl)object).getWrapped() instanceof GuiContainer) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiGameOver(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiImpl && ((GuiImpl)object).getWrapped() instanceof GuiGameOver) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiChat(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiImpl && ((GuiImpl)object).getWrapped() instanceof GuiChat) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiIngameMenu(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiImpl && ((GuiImpl)object).getWrapped() instanceof GuiIngameMenu) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiChest(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiImpl && ((GuiImpl)object).getWrapped() instanceof GuiChest) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isGuiHudDesigner(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiScreenImpl && ((GuiScreenImpl)object).getWrapped() instanceof GuiScreenWrapper && ((GuiScreenWrapper)((Object)((GuiScreenImpl)object).getWrapped())).getWrapped() instanceof GuiHudDesigner) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isClickGui(@Nullable Object object) {
        boolean bl;
        if (object instanceof GuiScreenImpl && ((GuiScreenImpl)object).getWrapped() instanceof GuiScreenWrapper && ((GuiScreenWrapper)((Object)((GuiScreenImpl)object).getWrapped())).getWrapped() instanceof ClickGui) {
            bl = true;
            {}
        } else {
            bl = false;
        }
        return bl;
    }

    @Override
    @NotNull
    public IPotion getPotionEnum(@NotNull PotionType potionType) {
        Potion potion;
        Intrinsics.checkParameterIsNotNull((Object)potionType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$1[potionType.ordinal()]) {
            case 1: {
                potion = MobEffects.field_76422_e;
                if (" ".length() <= 4) break;
                return null;
            }
            case 2: {
                potion = MobEffects.field_76430_j;
                if (null == null) break;
                return null;
            }
            case 3: {
                potion = MobEffects.field_76420_g;
                if (" ".length() <= 4) break;
                return null;
            }
            case 4: {
                potion = MobEffects.field_76432_h;
                if (-4 <= 0) break;
                return null;
            }
            case 5: {
                potion = MobEffects.field_76428_l;
                if (4 == 4) break;
                return null;
            }
            case 6: {
                potion = MobEffects.field_76440_q;
                if (-" ".length() < "  ".length()) break;
                return null;
            }
            case 7: {
                potion = MobEffects.field_76424_c;
                if (5 != 0) break;
                return null;
            }
            case 8: {
                potion = MobEffects.field_76438_s;
                if ("  ".length() > " ".length()) break;
                return null;
            }
            case 9: {
                potion = MobEffects.field_76419_f;
                if (4 > 0) break;
                return null;
            }
            case 10: {
                potion = MobEffects.field_76431_k;
                if (5 != 0) break;
                return null;
            }
            case 11: {
                potion = MobEffects.field_76437_t;
                if ("   ".length() > " ".length()) break;
                return null;
            }
            case 12: {
                potion = MobEffects.field_76421_d;
                if ((0x3B & (0x3B ^ -" ".length())) == 0) break;
                return null;
            }
            case 13: {
                potion = MobEffects.field_76433_i;
                if (0 >= 0) break;
                return null;
            }
            case 14: {
                potion = MobEffects.field_82731_v;
                if (-" ".length() != "  ".length()) break;
                return null;
            }
            case 15: {
                potion = MobEffects.field_76436_u;
                if (-"   ".length() < 0) break;
                return null;
            }
            case 16: {
                potion = MobEffects.field_76439_r;
                if ("   ".length() > -" ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(potion, "when (type) {\n          \u2026s.NIGHT_VISION\n\n        }");
        return new PotionImpl(potion);
    }

    @Override
    @NotNull
    public IEnumFacing getEnumFacing(@NotNull EnumFacingType enumFacingType) {
        EnumFacing enumFacing;
        Intrinsics.checkParameterIsNotNull((Object)enumFacingType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$2[enumFacingType.ordinal()]) {
            case 1: {
                enumFacing = EnumFacing.DOWN;
                if ("   ".length() > 0) break;
                return null;
            }
            case 2: {
                enumFacing = EnumFacing.UP;
                if (4 >= 0) break;
                return null;
            }
            case 3: {
                enumFacing = EnumFacing.NORTH;
                if ((0x52 & (0x52 ^ -" ".length())) == 0) break;
                return null;
            }
            case 4: {
                enumFacing = EnumFacing.SOUTH;
                if (4 > 0) break;
                return null;
            }
            case 5: {
                enumFacing = EnumFacing.WEST;
                if (-"  ".length() <= 0) break;
                return null;
            }
            case 6: {
                enumFacing = EnumFacing.EAST;
                if (-4 < 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return new EnumFacingImpl(enumFacing);
    }

    @Override
    @NotNull
    public IBlock getBlockEnum(@NotNull BlockType blockType) {
        IBlock iBlock;
        Intrinsics.checkParameterIsNotNull((Object)blockType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$3[blockType.ordinal()]) {
            case 1: {
                Block block = Blocks.field_150381_bn;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.ENCHANTING_TABLE");
                Block block2 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block2);
                if (" ".length() > 0) break;
                return null;
            }
            case 2: {
                BlockChest blockChest = Blocks.field_150486_ae;
                Intrinsics.checkExpressionValueIsNotNull(blockChest, "Blocks.CHEST");
                Block block = (Block)blockChest;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if (null == null) break;
                return null;
            }
            case 3: {
                Block block = Blocks.field_150477_bB;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.ENDER_CHEST");
                Block block3 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block3);
                if (0 == 0) break;
                return null;
            }
            case 4: {
                Block block = Blocks.field_150447_bR;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.TRAPPED_CHEST");
                Block block4 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block4);
                if (0 == 0) break;
                return null;
            }
            case 5: {
                Block block = Blocks.field_150467_bQ;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.ANVIL");
                Block block5 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block5);
                if ("   ".length() > -" ".length()) break;
                return null;
            }
            case 6: {
                BlockSand blockSand = Blocks.field_150354_m;
                Intrinsics.checkExpressionValueIsNotNull(blockSand, "Blocks.SAND");
                Block block = (Block)blockSand;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if ("  ".length() != 0) break;
                return null;
            }
            case 7: {
                Block block = Blocks.field_150321_G;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.WEB");
                Block block6 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block6);
                if (null == null) break;
                return null;
            }
            case 8: {
                Block block = Blocks.field_150478_aa;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.TORCH");
                Block block7 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block7);
                if ("  ".length() >= 0) break;
                return null;
            }
            case 9: {
                Block block = Blocks.field_150462_ai;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.CRAFTING_TABLE");
                Block block8 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block8);
                if ("   ".length() >= 0) break;
                return null;
            }
            case 10: {
                Block block = Blocks.field_150460_al;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.FURNACE");
                Block block9 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block9);
                if (" ".length() >= 0) break;
                return null;
            }
            case 11: {
                Block block = Blocks.field_150392_bi;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.WATERLILY");
                Block block10 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block10);
                if (null == null) break;
                return null;
            }
            case 12: {
                Block block = Blocks.field_150367_z;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.DISPENSER");
                Block block11 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block11);
                if (-"  ".length() <= 0) break;
                return null;
            }
            case 13: {
                Block block = Blocks.field_150456_au;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.STONE_PRESSURE_PLATE");
                Block block12 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block12);
                if (null == null) break;
                return null;
            }
            case 14: {
                Block block = Blocks.field_150452_aw;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.WOODEN_PRESSURE_PLATE");
                Block block13 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block13);
                if (4 > 0) break;
                return null;
            }
            case 15: {
                Block block = Blocks.field_150335_W;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.TNT");
                Block block14 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block14);
                if (4 >= 4) break;
                return null;
            }
            case 16: {
                Block block = Blocks.field_180393_cK;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.STANDING_BANNER");
                Block block15 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block15);
                if (-" ".length() == -" ".length()) break;
                return null;
            }
            case 17: {
                Block block = Blocks.field_180394_cL;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.WALL_BANNER");
                Block block16 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block16);
                if (4 >= "  ".length()) break;
                return null;
            }
            case 18: {
                Block block = Blocks.field_150429_aA;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.REDSTONE_TORCH");
                Block block17 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block17);
                if (" ".length() != (0xB & (0xB ^ -" ".length()))) break;
                return null;
            }
            case 19: {
                Block block = Blocks.field_150323_B;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.NOTEBLOCK");
                Block block18 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block18);
                if (4 > " ".length()) break;
                return null;
            }
            case 20: {
                Block block = Blocks.field_150409_cd;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.DROPPER");
                Block block19 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block19);
                if (4 != 0) break;
                return null;
            }
            case 21: {
                Block block = Blocks.field_150431_aC;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.SNOW_LAYER");
                Block block20 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block20);
                if (4 > 0) break;
                return null;
            }
            case 22: {
                Block block = Blocks.field_150350_a;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.AIR");
                Block block21 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block21);
                if (-" ".length() < 4) break;
                return null;
            }
            case 23: {
                Block block = Blocks.field_150403_cj;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.PACKED_ICE");
                Block block22 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block22);
                if ("   ".length() <= 4) break;
                return null;
            }
            case 24: {
                Block block = Blocks.field_150432_aD;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.ICE");
                Block block23 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block23);
                if (-"   ".length() <= 0) break;
                return null;
            }
            case 25: {
                BlockStaticLiquid blockStaticLiquid = Blocks.field_150355_j;
                Intrinsics.checkExpressionValueIsNotNull(blockStaticLiquid, "Blocks.WATER");
                Block block = (Block)blockStaticLiquid;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if (-"  ".length() <= 0) break;
                return null;
            }
            case 26: {
                Block block = Blocks.field_180401_cv;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.BARRIER");
                Block block24 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block24);
                if ("   ".length() > 0) break;
                return null;
            }
            case 27: {
                BlockDynamicLiquid blockDynamicLiquid = Blocks.field_150358_i;
                Intrinsics.checkExpressionValueIsNotNull(blockDynamicLiquid, "Blocks.FLOWING_WATER");
                Block block = (Block)blockDynamicLiquid;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if ("   ".length() >= -" ".length()) break;
                return null;
            }
            case 28: {
                Block block = Blocks.field_150365_q;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.COAL_ORE");
                Block block25 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block25);
                if (4 != 0) break;
                return null;
            }
            case 29: {
                Block block = Blocks.field_150366_p;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.IRON_ORE");
                Block block26 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block26);
                if (" ".length() >= 0) break;
                return null;
            }
            case 30: {
                Block block = Blocks.field_150352_o;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.GOLD_ORE");
                Block block27 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block27);
                if (5 != 0) break;
                return null;
            }
            case 31: {
                Block block = Blocks.field_150450_ax;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.REDSTONE_ORE");
                Block block28 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block28);
                if (null == null) break;
                return null;
            }
            case 32: {
                Block block = Blocks.field_150369_x;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.LAPIS_ORE");
                Block block29 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block29);
                if (-" ".length() < " ".length()) break;
                return null;
            }
            case 33: {
                Block block = Blocks.field_150482_ag;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.DIAMOND_ORE");
                Block block30 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block30);
                if (" ".length() >= -" ".length()) break;
                return null;
            }
            case 34: {
                Block block = Blocks.field_150412_bA;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.EMERALD_ORE");
                Block block31 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block31);
                if (-" ".length() < "   ".length()) break;
                return null;
            }
            case 35: {
                Block block = Blocks.field_150449_bY;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.QUARTZ_ORE");
                Block block32 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block32);
                if (0 == 0) break;
                return null;
            }
            case 36: {
                Block block = Blocks.field_150435_aG;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.CLAY");
                Block block33 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block33);
                if (-" ".length() <= 0) break;
                return null;
            }
            case 37: {
                Block block = Blocks.field_150426_aN;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.GLOWSTONE");
                Block block34 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block34);
                if ("   ".length() == "   ".length()) break;
                return null;
            }
            case 38: {
                Block block = Blocks.field_150468_ap;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.LADDER");
                Block block35 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block35);
                if (null == null) break;
                return null;
            }
            case 39: {
                Block block = Blocks.field_150402_ci;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.COAL_BLOCK");
                Block block36 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block36);
                if (" ".length() > 0) break;
                return null;
            }
            case 40: {
                Block block = Blocks.field_150339_S;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.IRON_BLOCK");
                Block block37 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block37);
                if (0 == 0) break;
                return null;
            }
            case 41: {
                Block block = Blocks.field_150340_R;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.GOLD_BLOCK");
                Block block38 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block38);
                if (null == null) break;
                return null;
            }
            case 42: {
                Block block = Blocks.field_150484_ah;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.DIAMOND_BLOCK");
                Block block39 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block39);
                if ("   ".length() == "   ".length()) break;
                return null;
            }
            case 43: {
                Block block = Blocks.field_150475_bE;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.EMERALD_BLOCK");
                Block block40 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block40);
                if (4 >= 0) break;
                return null;
            }
            case 44: {
                Block block = Blocks.field_150451_bX;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.REDSTONE_BLOCK");
                Block block41 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block41);
                if (-" ".length() <= 4) break;
                return null;
            }
            case 45: {
                Block block = Blocks.field_150368_y;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.LAPIS_BLOCK");
                Block block42 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block42);
                if (-" ".length() <= 0) break;
                return null;
            }
            case 46: {
                BlockFire blockFire = Blocks.field_150480_ab;
                Intrinsics.checkExpressionValueIsNotNull(blockFire, "Blocks.FIRE");
                Block block = (Block)blockFire;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if (5 != 0) break;
                return null;
            }
            case 47: {
                Block block = Blocks.field_150341_Y;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.MOSSY_COBBLESTONE");
                Block block43 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block43);
                if ("   ".length() >= "  ".length()) break;
                return null;
            }
            case 48: {
                Block block = Blocks.field_150474_ac;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.MOB_SPAWNER");
                Block block44 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block44);
                if (null == null) break;
                return null;
            }
            case 49: {
                Block block = Blocks.field_150378_br;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.END_PORTAL_FRAME");
                Block block45 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block45);
                if (" ".length() < 4) break;
                return null;
            }
            case 50: {
                Block block = Blocks.field_150342_X;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.BOOKSHELF");
                Block block46 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block46);
                if (0 == 0) break;
                return null;
            }
            case 51: {
                Block block = Blocks.field_150483_bI;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.COMMAND_BLOCK");
                Block block47 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block47);
                if (-" ".length() < 0) break;
                return null;
            }
            case 52: {
                BlockStaticLiquid blockStaticLiquid = Blocks.field_150353_l;
                Intrinsics.checkExpressionValueIsNotNull(blockStaticLiquid, "Blocks.LAVA");
                Block block = (Block)blockStaticLiquid;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if (" ".length() > (0x4A & (0x4A ^ -" ".length()))) break;
                return null;
            }
            case 53: {
                BlockDynamicLiquid blockDynamicLiquid = Blocks.field_150356_k;
                Intrinsics.checkExpressionValueIsNotNull(blockDynamicLiquid, "Blocks.FLOWING_LAVA");
                Block block = (Block)blockDynamicLiquid;
                boolean bl = false;
                iBlock = new BlockImpl(block);
                if (-" ".length() <= " ".length()) break;
                return null;
            }
            case 54: {
                Block block = Blocks.field_150470_am;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.LIT_FURNACE");
                Block block48 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block48);
                if (4 >= 0) break;
                return null;
            }
            case 55: {
                Block block = Blocks.field_150380_bt;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.DRAGON_EGG");
                Block block49 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block49);
                if (null == null) break;
                return null;
            }
            case 56: {
                Block block = Blocks.field_150420_aW;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.BROWN_MUSHROOM_BLOCK");
                Block block50 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block50);
                if ("   ".length() >= 0) break;
                return null;
            }
            case 57: {
                Block block = Blocks.field_150419_aX;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.RED_MUSHROOM_BLOCK");
                Block block51 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block51);
                if (" ".length() < 4) break;
                return null;
            }
            case 58: {
                Block block = Blocks.field_150458_ak;
                Intrinsics.checkExpressionValueIsNotNull(block, "Blocks.FARMLAND");
                Block block52 = block;
                boolean bl = false;
                iBlock = new BlockImpl(block52);
                if (4 > " ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return iBlock;
    }

    @Override
    @NotNull
    public IMaterial getMaterialEnum(@NotNull MaterialType materialType) {
        Material material;
        Intrinsics.checkParameterIsNotNull((Object)materialType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$4[materialType.ordinal()]) {
            case 1: {
                material = Material.field_151579_a;
                if ("   ".length() != 0) break;
                return null;
            }
            case 2: {
                material = Material.field_151586_h;
                if ((0x4D & (0x4D ^ -" ".length())) <= (8 & (8 ^ -" ".length()))) break;
                return null;
            }
            case 3: {
                material = Material.field_151587_i;
                if (" ".length() <= 4) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(material, "when (type) {\n          \u2026al.LAVA\n                }");
        return new MaterialImpl(material);
    }

    @Override
    @NotNull
    public IStatBase getStatEnum(@NotNull StatType statType) {
        StatBase statBase;
        Intrinsics.checkParameterIsNotNull((Object)statType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$5[statType.ordinal()]) {
            case 1: {
                statBase = StatList.field_75953_u;
                if (-" ".length() != "   ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(statBase, "when (type) {\n          \u2026st.JUMP\n                }");
        return new StatBaseImpl(statBase);
    }

    @Override
    @NotNull
    public IItem getItemEnum(@NotNull ItemType itemType) {
        Item item;
        Intrinsics.checkParameterIsNotNull((Object)itemType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$6[itemType.ordinal()]) {
            case 1: {
                item = Items.field_151009_A;
                if ("  ".length() > " ".length()) break;
                return null;
            }
            case 2: {
                item = Items.field_151054_z;
                if ((8 & (8 ^ -" ".length())) >= 0) break;
                return null;
            }
            case 3: {
                item = Items.field_151033_d;
                if (-" ".length() == -" ".length()) break;
                return null;
            }
            case 4: {
                item = Items.field_151129_at;
                if ((4 & (4 ^ -" ".length())) < "  ".length()) break;
                return null;
            }
            case 5: {
                item = Items.field_151099_bA;
                if (0 == 0) break;
                return null;
            }
            case 6: {
                item = Items.field_151131_as;
                if ("  ".length() <= "  ".length()) break;
                return null;
            }
            case 7: {
                item = Items.field_151095_cc;
                if ("   ".length() >= "   ".length()) break;
                return null;
            }
            case 8: {
                item = (Item)Items.field_151068_bn;
                if ("  ".length() != 0) break;
                return null;
            }
            case 9: {
                item = Items.field_151144_bL;
                if ("  ".length() > -" ".length()) break;
                return null;
            }
            case 10: {
                item = (Item)Items.field_179565_cj;
                if (4 > "  ".length()) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return new ItemImpl<Item>(item);
    }

    @Override
    @NotNull
    public IEnchantment getEnchantmentEnum(@NotNull EnchantmentType enchantmentType) {
        Enchantment enchantment;
        Intrinsics.checkParameterIsNotNull((Object)enchantmentType, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$7[enchantmentType.ordinal()]) {
            case 1: {
                enchantment = Enchantments.field_185302_k;
                if (null == null) break;
                return null;
            }
            case 2: {
                enchantment = Enchantments.field_185309_u;
                if ("  ".length() >= 0) break;
                return null;
            }
            case 3: {
                enchantment = Enchantments.field_180310_c;
                if (5 > 0) break;
                return null;
            }
            case 4: {
                enchantment = Enchantments.field_180309_e;
                if (5 > 0) break;
                return null;
            }
            case 5: {
                enchantment = Enchantments.field_180308_g;
                if (" ".length() <= 4) break;
                return null;
            }
            case 6: {
                enchantment = Enchantments.field_92091_k;
                if (0 <= " ".length()) break;
                return null;
            }
            case 7: {
                enchantment = Enchantments.field_77329_d;
                if (-" ".length() == -" ".length()) break;
                return null;
            }
            case 8: {
                enchantment = Enchantments.field_185298_f;
                if (-" ".length() <= "  ".length()) break;
                return null;
            }
            case 9: {
                enchantment = Enchantments.field_185299_g;
                if (null == null) break;
                return null;
            }
            case 10: {
                enchantment = Enchantments.field_185297_d;
                if ((0x5B & (0x5B ^ -" ".length())) <= 0) break;
                return null;
            }
            case 11: {
                enchantment = Enchantments.field_185307_s;
                if (4 > 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(enchantment, "when (type) {\n          \u2026REAKING\n                }");
        return new EnchantmentImpl(enchantment);
    }

    @Override
    @NotNull
    public IVertexFormat getVertexFormatEnum(@NotNull WDefaultVertexFormats wDefaultVertexFormats) {
        VertexFormat vertexFormat;
        Intrinsics.checkParameterIsNotNull((Object)wDefaultVertexFormats, "type");
        switch (ClassProviderImpl$WhenMappings.$EnumSwitchMapping$8[wDefaultVertexFormats.ordinal()]) {
            case 1: {
                vertexFormat = DefaultVertexFormats.field_181705_e;
                if (null == null) break;
                return null;
            }
            case 2: {
                vertexFormat = DefaultVertexFormats.field_181707_g;
                if (" ".length() >= 0) break;
                return null;
            }
            case 3: {
                vertexFormat = DefaultVertexFormats.field_181706_f;
                if (-5 < 0) break;
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(vertexFormat, "when (type) {\n          \u2026N_COLOR\n                }");
        return new VertexFormatImpl(vertexFormat);
    }

    @Override
    @NotNull
    public IFontRenderer wrapFontRenderer(@NotNull IWrappedFontRenderer iWrappedFontRenderer) {
        Intrinsics.checkParameterIsNotNull(iWrappedFontRenderer, "fontRenderer");
        return new FontRendererImpl(new FontRendererWrapper(iWrappedFontRenderer));
    }

    @Override
    @NotNull
    public IGuiScreen wrapGuiScreen(@NotNull WrappedGuiScreen wrappedGuiScreen) {
        Intrinsics.checkParameterIsNotNull(wrappedGuiScreen, "clickGui");
        GuiScreenImpl<GuiScreen> guiScreenImpl = new GuiScreenImpl<GuiScreen>(new GuiScreenWrapper(wrappedGuiScreen));
        wrappedGuiScreen.setRepresentedScreen(guiScreenImpl);
        return guiScreenImpl;
    }

    @Override
    @NotNull
    public IVertexBuffer createSafeVertexBuffer(@NotNull IVertexFormat iVertexFormat) {
        VertexFormat vertexFormat;
        Intrinsics.checkParameterIsNotNull(iVertexFormat, "vertexFormat");
        IVertexFormat iVertexFormat2 = iVertexFormat;
        boolean bl = false;
        VertexFormat vertexFormat2 = vertexFormat = ((VertexFormatImpl)iVertexFormat2).getWrapped();
        SafeVertexBuffer buffer = new SafeVertexBuffer(vertexFormat2);
        bl = false;
        return new VertexBufferImpl(buffer);
    }

    @Override
    public void wrapCreativeTab(@NotNull String string, @NotNull WrappedCreativeTabs wrappedCreativeTabs) {
        Intrinsics.checkParameterIsNotNull(string, "name");
        Intrinsics.checkParameterIsNotNull(wrappedCreativeTabs, "wrappedCreativeTabs");
        wrappedCreativeTabs.setRepresentedType(new CreativeTabsImpl(new CreativeTabsWrapper(wrappedCreativeTabs, string)));
    }

    @Override
    public void wrapGuiSlot(@NotNull WrappedGuiSlot wrappedGuiSlot, @NotNull IMinecraft iMinecraft, int n, int n2, int n3, int n4, int n5) {
        Intrinsics.checkParameterIsNotNull(wrappedGuiSlot, "wrappedGuiSlot");
        Intrinsics.checkParameterIsNotNull(iMinecraft, "mc");
        new GuiSlotWrapper(wrappedGuiSlot, iMinecraft, n, n2, n3, n4, n5);
    }

    @Override
    @NotNull
    public IGlStateManager getGlStateManager() {
        return GlStateManagerImpl.INSTANCE;
    }

    @Override
    @NotNull
    public IPacket createCPacketEncryptionResponse(@NotNull SecretKey secretKey, @NotNull PublicKey publicKey, @NotNull byte[] byArray) {
        Intrinsics.checkParameterIsNotNull(secretKey, "secretKey");
        Intrinsics.checkParameterIsNotNull(publicKey, "publicKey");
        Intrinsics.checkParameterIsNotNull(byArray, "verifyToken");
        return new PacketImpl<Packet<?>>((Packet)new CPacketEncryptionResponse(secretKey, publicKey, byArray));
    }

    private ClassProviderImpl() {
    }

    static {
        ClassProviderImpl classProviderImpl;
        INSTANCE = classProviderImpl = new ClassProviderImpl();
    }

    @Override
    public boolean isCPacketConfirmTransaction(@Nullable Object object) {
        return IClassProvider.DefaultImpls.isCPacketConfirmTransaction(this, object);
    }
}

