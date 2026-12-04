package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.awt.Color;
import java.awt.Robot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import me.utils.ColorUtils2;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.IParticleManager;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.potion.PotionType;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovingObjectPosition;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.api.minecraft.world.IWorldSettings;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EntityMovementEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.StrafeEvent;
import net.ccbluex.liquidbounce.event.TickEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.color.Gident;
import net.ccbluex.liquidbounce.features.module.modules.color.Rainbow;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.features.module.modules.misc.Teams;
import net.ccbluex.liquidbounce.features.module.modules.player.Blink;
import net.ccbluex.liquidbounce.features.module.modules.render.FreeCam;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.recovered.custom.AnimationUtils;
import net.ccbluex.liquidbounce.recovered.custom.Animations;
import net.ccbluex.liquidbounce.recovered.custom.BlendUtils;
import net.ccbluex.liquidbounce.recovered.custom.PlayerUtil;
import net.ccbluex.liquidbounce.recovered.custom.Scaffold;
import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.ui.font.GameFontRenderer;
import net.ccbluex.liquidbounce.utils.EntityUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.PacketUtils;
import net.ccbluex.liquidbounce.utils.RaycastUtils;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.VecRotation;
import net.ccbluex.liquidbounce.utils.extensions.PlayerExtensionKt;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.EaseUtils;
import net.ccbluex.liquidbounce.utils.timer.MSTimer;
import net.ccbluex.liquidbounce.utils.timer.TimeUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketPlayerDigging.Action;
import net.minecraft.network.play.server.SPacketSpawnGlobalEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;

@ModuleInfo(name = "KillAura", description = "Automatically attacks targets around you.", category = ModuleCategory.COMBAT, keyBind = 19)
@Metadata(
   mv = {1, 1, 16},
   bv = {1, 0, 3},
   k = 1,
   d1 = "\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ²\u00012\u00020\u0001:\u0002²\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0006\u0010=\u001a\u000208H\u0002J\t\u0010\u0095\u0001\u001a\u00020\u001cH\u0002J\u0012\u0010\u0096\u0001\u001a\u00020\t2\u0007\u0010=\u001a\u00030\u0097\u0001H\u0002J\u0011\u0010\u0098\u0001\u001a\u00020\u001c2\u0006\u0010=\u001a\u000208H\u0002J\u0014\u0010\u0099\u0001\u001a\u00020\u001c2\t\u0010=\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\n\u0010\u009a\u0001\u001a\u00030\u0094\u0001H\u0016J\n\u0010\u009b\u0001\u001a\u00030\u0094\u0001H\u0016J\u0014\u0010\u009c\u0001\u001a\u00030\u0094\u00012\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0007J\u0014\u0010\u009f\u0001\u001a\u00030\u0094\u00012\b\u0010\u009d\u0001\u001a\u00030 \u0001H\u0007J\u0014\u0010¡\u0001\u001a\u00030\u0094\u00012\b\u0010\u009d\u0001\u001a\u00030¢\u0001H\u0007J\u0014\u0010£\u0001\u001a\u00030\u0094\u00012\b\u0010\u009d\u0001\u001a\u00030¤\u0001H\u0007J\u0016\u0010¥\u0001\u001a\u00030\u0094\u00012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010¦\u0001H\u0007J\u0014\u0010§\u0001\u001a\u00030\u0094\u00012\b\u0010\u009d\u0001\u001a\u00030¨\u0001H\u0007J\n\u0010©\u0001\u001a\u00030\u0094\u0001H\u0002J\u001d\u0010ª\u0001\u001a\u00030\u0094\u00012\b\u0010«\u0001\u001a\u00030\u0097\u00012\u0007\u0010¬\u0001\u001a\u00020\u001cH\u0002J\n\u0010\u00ad\u0001\u001a\u00030\u0094\u0001H\u0002J\b\u0010®\u0001\u001a\u00030\u0094\u0001J\n\u0010¯\u0001\u001a\u00030\u0094\u0001H\u0002J\u0012\u0010°\u0001\u001a\u00020\u001c2\u0007\u0010=\u001a\u00030\u0097\u0001H\u0002J\n\u0010±\u0001\u001a\u00030\u0094\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010#\u001a\u00020\u001c8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010H\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u000e\u0010K\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010L\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\bL\u0010\u001eR\u000e\u0010M\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010R\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bS\u0010JR\u000e\u0010T\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010_\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u000e\u0010b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u000e\u0010g\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00160qX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010v\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010xR\u000e\u0010y\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010{\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b|\u0010aR\u000e\u0010}\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010~\u001a\b\u0012\u0004\u0012\u00020\t0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0084\u0001\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u0089\u0001\u001a\u0002028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u008c\u0001\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u0086\u0001\"\u0006\b\u008e\u0001\u0010\u0088\u0001R\u000f\u0010\u008f\u0001\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006³\u0001",
   d2 = {
         "Lnet/ccbluex/liquidbounce/features/module/modules/combat/KillAura;",
         "Lnet/ccbluex/liquidbounce/features/module/Module;",
         "()V",
         "BlockRangeValue",
         "Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "aacValue",
         "Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "afterAttackValue",
         "al",
         "",
         "attackDelay",
         "",
         "attackTimer",
         "Lnet/ccbluex/liquidbounce/utils/timer/MSTimer;",
         "autoBlockFacing",
         "autoBlockPacketValue",
         "Lnet/ccbluex/liquidbounce/value/ListValue;",
         "autoBlockValue",
         "bb",
         "Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;",
         "blinkCheck",
         "blockKey",
         "",
         "getBlockKey",
         "()I",
         "blockRate",
         "Lnet/ccbluex/liquidbounce/value/IntegerValue;",
         "blockingStatus",
         "",
         "getBlockingStatus",
         "()Z",
         "setBlockingStatus",
         "(Z)V",
         "brightnessValue",
         "Lnet/ccbluex/liquidbounce/value/Value;",
         "cancelRun",
         "getCancelRun",
         "circleAccuracy",
         "circleAlpha",
         "circleBlue",
         "circleGreen",
         "circleRed",
         "circleThicknessValue",
         "circleValue",
         "circletargetValue",
         "clicks",
         "colorAlphaValue",
         "colorBlueValue",
         "colorGreenValue",
         "colorModeValue",
         "",
         "colorRedValue",
         "colorTeam",
         "containerOpen",
         "cooldownValue",
         "currentTarget",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "delayedBlockValue",
         "direction",
         "",
         "displayText",
         "entity",
         "espAnimation",
         "failRateValue",
         "fakeSharpValue",
         "fakeSwingValue",
         "fixfovValue",
         "fovValue",
         "hitable",
         "hitableValue",
         "hiteffect",
         "hurtTimeValue",
         "hyt180fovfixValue",
         "getHyt180fovfixValue",
         "()Lnet/ccbluex/liquidbounce/value/BoolValue;",
         "interactAutoBlockValue",
         "isBlockingChestAura",
         "isUp",
         "jelloAlphaValue",
         "jelloFadeSpeedValue",
         "jelloGradientHeightValue",
         "jelloWidthValue",
         "keepSprintValue",
         "getKeepSprintValue",
         "lastDeltaMS",
         "lastMS",
         "lastTarget",
         "lightingModeValue",
         "lightingSoundValue",
         "lightingValue",
         "limitedMultiTargetsValue",
         "livingRaycastValue",
         "markEntity",
         "Lnet/minecraft/entity/EntityLivingBase;",
         "markTimer",
         "markValue",
         "getMarkValue",
         "()Lnet/ccbluex/liquidbounce/value/ListValue;",
         "maxCPS",
         "maxPredictSize",
         "maxRange",
         "getMaxRange",
         "()F",
         "maxTurnSpeed",
         "minCPS",
         "minPredictSize",
         "minTurnSpeed",
         "noInventoryAttackValue",
         "noInventoryDelayValue",
         "noScaffValue",
         "outborderValue",
         "predictValue",
         "prevTargetEntities",
         "",
         "priorityValue",
         "progress",
         "randomCenterValue",
         "rangeSprintReducementValue",
         "rangeValue",
         "getRangeValue",
         "()Lnet/ccbluex/liquidbounce/value/FloatValue;",
         "raycastIgnoredValue",
         "raycastValue",
         "rotationStrafeValue",
         "getRotationStrafeValue",
         "rotations",
         "saturationValue",
         "silentRotationValue",
         "stopSprintAir",
         "swingValue",
         "switchDelayValue",
         "switchTimer",
         "syncEntity",
         "getSyncEntity",
         "()Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;",
         "setSyncEntity",
         "(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntityLivingBase;)V",
         "tag",
         "getTag",
         "()Ljava/lang/String;",
         "target",
         "getTarget",
         "setTarget",
         "targetModeValue",
         "throughWallsRangeValue",
         "vanillamode",
         "yPos2",
         "attackEntity",
         "",
         "canBlock",
         "getRange",
         "Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;",
         "isAlive",
         "isEnemy",
         "onDisable",
         "onEnable",
         "onEntityMove",
         "event",
         "Lnet/ccbluex/liquidbounce/event/EntityMovementEvent;",
         "onMotion",
         "Lnet/ccbluex/liquidbounce/event/MotionEvent;",
         "onRender3D",
         "Lnet/ccbluex/liquidbounce/event/Render3DEvent;",
         "onStrafe",
         "Lnet/ccbluex/liquidbounce/event/StrafeEvent;",
         "onTick",
         "Lnet/ccbluex/liquidbounce/event/TickEvent;",
         "onUpdate",
         "Lnet/ccbluex/liquidbounce/event/UpdateEvent;",
         "runAttack",
         "startBlocking",
         "interactEntity",
         "interact",
         "stopBlocking",
         "update",
         "updateHitable",
         "updateRotations",
         "updateTarget",
         "Companion",
         "LiquidBounce"
   }
)
public final class KillAura extends Module {
   public final IntegerValue maxCPS = new IntegerValue("MaxCPS", 8, 1, 20) {
      public void onChanged(int var1, int var2) {
         int i = ((Number)KillAura.this.minCPS.get()).intValue();
         if (i > var2) {
            this.set(i);
         }

         KillAura.this.attackDelay = TimeUtils.randomClickDelay(((Number)KillAura.this.minCPS.get()).intValue(), ((Number)this.get()).intValue());
      }
   };
   public final IntegerValue minCPS = new IntegerValue("MinCPS", 5, 1, 20) {
      public void onChanged(int var1, int var2) {
         int i = ((Number)KillAura.this.maxCPS.get()).intValue();
         if (i < var2) {
            this.set(i);
         }

         KillAura.this.attackDelay = TimeUtils.randomClickDelay(((Number)this.get()).intValue(), ((Number)KillAura.this.maxCPS.get()).intValue());
      }
   };
   public final IntegerValue hurtTimeValue = new IntegerValue("HurtTime", 10, 0, 10);
   public final FloatValue cooldownValue = new FloatValue("Cooldown", 1.0F, 0.0F, 1.0F);
   @NotNull
   public final FloatValue rangeValue = new FloatValue("Range", 3.3F, 1.0F, 8.0F);
   public final FloatValue throughWallsRangeValue = new FloatValue("ThroughWallsRange", 3.0F, 0.0F, 8.0F);
   public final FloatValue rangeSprintReducementValue = new FloatValue("RangeSprintReducement", 0.0F, 0.0F, 0.4F);
   public final ListValue priorityValue = new ListValue(
      "Priority",
      new String[]{"Health", "Distance", "Direction", "LivingTime", "fov", "strengthcheck", "armor", "hurtresistanttime", "regenamplifier"},
      "Distance"
   );
   public final ListValue targetModeValue = new ListValue("TargetMode", new String[]{"Single", "Switch", "Multi"}, "Switch");
   public final BoolValue swingValue = new BoolValue("Swing", true);
   @NotNull
   public final BoolValue keepSprintValue = new BoolValue("KeepSprint", true);
   public final BoolValue stopSprintAir = new BoolValue("StopSprintOnAir", true);
   public final ListValue autoBlockValue = new ListValue("AutoBlock", new String[]{"HuaYuTing", "AllTime", "Range", "Off"}, "Off");
   public final FloatValue BlockRangeValue = new FloatValue("BlockRange", 3.0F, 0.0F, 8.0F);
   public final ListValue autoBlockPacketValue = new ListValue("AutoBlockPacket", new String[]{"Vanilla", "Fake", "Mouse", "GameSettings", "UseItem"}, "Simple");
   public final ListValue vanillamode = new ListValue("VanillaMode", new String[]{"TryUseItem", "UseItem", "CPacketPlayerBlockPlacement"}, "TryUseItem");
   public final BoolValue interactAutoBlockValue = new BoolValue("InteractAutoBlock", true);
   public final BoolValue delayedBlockValue = new BoolValue("AutoBlock-AfterTck", false);
   public final BoolValue afterAttackValue = new BoolValue("AutoBlock-AfterAttack", false);
   public final BoolValue autoBlockFacing = new BoolValue("AutoBlockFacing", false);
   public final IntegerValue blockRate = new IntegerValue("BlockRate", 100, 1, 100);
   public final BoolValue blinkCheck = new BoolValue("BlinkCheck", true);
   public final BoolValue noScaffValue = new BoolValue("NoScaffold", true);
   @NotNull
   public final BoolValue hyt180fovfixValue = new BoolValue("Hyt180FovFix", false);
   public final FloatValue fixfovValue = new FloatValue("FixFOV", 30.0F, 0.0F, 180.0F);
   public final BoolValue raycastValue = new BoolValue("RayCast", true);
   public final BoolValue raycastIgnoredValue = new BoolValue("RayCastIgnored", false);
   public final BoolValue livingRaycastValue = new BoolValue("LivingRayCast", true);
   public final BoolValue aacValue = new BoolValue("AAC", false);
   public final FloatValue maxTurnSpeed = new FloatValue("MaxTurnSpeed", 180.0F, 0.0F, 180.0F) {
      public void onChanged(float var1, float var2) {
         float f = ((Number)KillAura.this.minTurnSpeed.get()).floatValue();
         if (gzWsihCjwXqYUQgr(f, var2) > 0) {
            this.set(f);
         }
      }

      
   };
   public final FloatValue minTurnSpeed = new FloatValue("MinTurnSpeed", 180.0F, 0.0F, 180.0F) {
      public void onChanged(float var1, float var2) {
         float f = ((Number)KillAura.this.maxTurnSpeed.get()).floatValue();
         if (tpCfjYcVkRpjhQ(f, var2) < 0) {
            this.set(f);
         }
      }

      
   };
   public final BoolValue lightingValue = new BoolValue("Lighting", false);
   public final ListValue lightingModeValue = new ListValue("Lighting-Mode", new String[]{"Dead", "Attack"}, "Dead");
   public final BoolValue lightingSoundValue = new BoolValue("Lighting-Sound", true);
   public final BoolValue randomCenterValue = new BoolValue("RandomCenter", true);
   public final ListValue rotations = new ListValue(
      "RotationMode", new String[]{"None", "New", "Liquidbounce", "BackTrack", "Test1", "Test2", "HytRotation"}, "New"
   );
   public final BoolValue outborderValue = new BoolValue("Outborder", false);
   public final BoolValue silentRotationValue = new BoolValue("SilentRotation", true);
   @NotNull
   public final ListValue rotationStrafeValue = new ListValue("Strafe", new String[]{"Off", "Strict", "Silent"}, "Off");
   public final FloatValue fovValue = new FloatValue("FOV", 180.0F, 0.0F, 180.0F);
   public final BoolValue hitableValue = new BoolValue("AlwaysHitable", true);
   public final IntegerValue switchDelayValue = new IntegerValue("SwitchDelay", 300, 1, 2000);
   public final BoolValue predictValue = new BoolValue("Predict", true);
   public final FloatValue maxPredictSize = new FloatValue("MaxPredictSize", 1.0F, 0.1F, 5.0F) {
      public void onChanged(float var1, float var2) {
         float f = ((Number)KillAura.this.minPredictSize.get()).floatValue();
         if (hugjCfZaNjaPlivXgL(f, var2) > 0) {
            this.set(f);
         }
      }

      
   };
   public final FloatValue minPredictSize = new FloatValue("MinPredictSize", 1.0F, 0.1F, 5.0F) {
      public void onChanged(float var1, float var2) {
         float f = ((Number)KillAura.this.maxPredictSize.get()).floatValue();
         if (PdvIVgGlPXDskWIoa(f, var2) < 0) {
            this.set(f);
         }
      }

      
   };
   public final FloatValue failRateValue = new FloatValue("FailRate", 0.0F, 0.0F, 100.0F);
   public final BoolValue fakeSwingValue = new BoolValue("FakeSwing", true);
   public final BoolValue noInventoryAttackValue = new BoolValue("NoInvAttack", false);
   public final IntegerValue noInventoryDelayValue = new IntegerValue("NoInvDelay", 200, 0, 500);
   public final IntegerValue limitedMultiTargetsValue = new IntegerValue("LimitedMultiTargets", 0, 0, 50);
   public final ListValue hiteffect = new ListValue("HitEffect", new String[]{"Criticals", "Blood", "Fire", "Water", "Smoke", "Flame", "Heart", "None"}, "None");
   @NotNull
   public final ListValue markValue = new ListValue(
      "Mark", new String[]{"Liquid", "FDP", "Block", "Jello", "lies", "jello2", "Plat", "Red", "PixelByte", "Sims", "None"}, "FDP"
   );
   public final Value colorModeValue = new ListValue(
         "JelloColor", new String[]{"Custom", "Rainbow", "Sky", "LiquidSlowly", "Fade", "Health", "Gident"}, "Custom"
      )
      .displayable(new Function0() {
         public final boolean recoveryBooleanInvokePrimitive() {
            return KillAura.this.getMarkValue().equals("Jello");
         }
      
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value colorRedValue = new IntegerValue("JelloRed", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value colorGreenValue = new IntegerValue("JelloGreen", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value colorBlueValue = new IntegerValue("JelloBlue", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value colorAlphaValue = new IntegerValue("JelloAlpha", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value saturationValue = new FloatValue("Saturation", 1.0F, 0.0F, 1.0F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value brightnessValue = new FloatValue("Brightness", 1.0F, 0.0F, 1.0F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value colorTeam = new BoolValue("JelloTeam", false).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value jelloAlphaValue = new FloatValue("JelloEndAlphaPercent", 0.4F, 0.0F, 1.0F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value jelloWidthValue = new FloatValue("JelloCircleWidth", 3.0F, 0.01F, 5.0F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value jelloGradientHeightValue = new FloatValue("JelloGradientHeight", 3.0F, 1.0F, 8.0F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value jelloFadeSpeedValue = new FloatValue("JelloFadeSpeed", 0.1F, 0.01F, 0.5F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return KillAura.this.getMarkValue().equals("Jello");
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final BoolValue fakeSharpValue = new BoolValue("FakeSharp", true);
   public final BoolValue circleValue = new BoolValue("Circle", true);
   public final BoolValue circletargetValue = new BoolValue("CircleTarget", true);
   public final Value circleRed = new IntegerValue("CircleRed", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)KillAura.this.circleValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value circleGreen = new IntegerValue("CircleGreen", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)KillAura.this.circleValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value circleBlue = new IntegerValue("CircleBlue", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)KillAura.this.circleValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value circleAlpha = new IntegerValue("CircleAlpha", 255, 0, 255).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)KillAura.this.circleValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value circleAccuracy = new IntegerValue("CircleAccuracy", 15, 0, 60).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)KillAura.this.circleValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final Value circleThicknessValue = new FloatValue("CircleSize", 2.0F, 1.0F, 5.0F).displayable(new Function0() {
      public final boolean recoveryBooleanInvokePrimitive() {
         return (Boolean)KillAura.this.circleValue.get();
      }
   
                @Override public Boolean invoke() { return recoveryBooleanInvokePrimitive(); }
});
   public final int blockKey = MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().getKeyCode();
   public final MSTimer switchTimer = new MSTimer();
   @Nullable
   public IEntityLivingBase target;
   public IEntityLivingBase currentTarget;
   public boolean hitable;
   public final List prevTargetEntities;
   public IEntityLivingBase lastTarget;
   public double direction;
   public double yPos2;
   public double progress;
   public long lastMS;
   public long lastDeltaMS;
   public float al;
   public final MSTimer attackTimer;
   public long attackDelay;
   public int clicks;
   public EntityLivingBase markEntity;
   public final MSTimer markTimer;
   public long containerOpen;
   public String displayText;
   public IAxisAlignedBB bb;
   public IEntityLivingBase entity;
   public boolean blockingStatus;
   public double espAnimation;
   public boolean isUp;
   @Nullable
   public IEntityLivingBase syncEntity;
   public static int killCounts;
   public static final KillAura.Companion Companion = new KillAura.Companion(null);

   @NotNull
   public final FloatValue getRangeValue() {
      return this.rangeValue;
   }

   @NotNull
   public final BoolValue getKeepSprintValue() {
      return this.keepSprintValue;
   }

   @NotNull
   public final BoolValue getHyt180fovfixValue() {
      return this.hyt180fovfixValue;
   }

   @NotNull
   public final ListValue getRotationStrafeValue() {
      return this.rotationStrafeValue;
   }

   @NotNull
   public final ListValue getMarkValue() {
      return this.markValue;
   }

   public final int getBlockKey() {
      return this.blockKey;
   }

   @Nullable
   public final IEntityLivingBase getTarget() {
      return this.target;
   }

   public final void setTarget(@Nullable IEntityLivingBase var1) {
      this.target = var1;
   }

   public final boolean getBlockingStatus() {
      return this.blockingStatus;
   }

   public final void setBlockingStatus(boolean var1) {
      this.blockingStatus = var1;
   }

   @Nullable
   public final IEntityLivingBase getSyncEntity() {
      return this.syncEntity;
   }

   public final void setSyncEntity(@Nullable IEntityLivingBase var1) {
      this.syncEntity = var1;
   }

   @Override
   public void onEnable() {
      if (MinecraftInstance.mc.getThePlayer() != null) {
         if (-"   ".length() < 0) {
            if (MinecraftInstance.mc.getTheWorld() != null) {
               if ("   ".length() <= (65 + 119 - 57 + 36 ^ 46 + 1 - 34 + 154)) {
                  this.updateTarget();
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.target = (IEntityLivingBase)null;
      this.currentTarget = (IEntityLivingBase)null;
      this.lastTarget = (IEntityLivingBase)null;
      this.hitable = false;
      this.prevTargetEntities.clear();
      this.attackTimer.reset();
      this.clicks = 0;
      this.stopBlocking();
   }

   @EventTarget
   public final void onMotion(@NotNull MotionEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.stopSprintAir.get()) {
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         if (iEntityPlayerSP.getOnGround()) {
            this.keepSprintValue.set(true);
            {}
         } else {
            this.keepSprintValue.set(false);
         }
      }

      if (var1.getEventState() == EventState.POST) {
         if (this.target != null) {
            if (null == null) {
               if (this.currentTarget != null) {
                  if ((56 ^ 61) != 0) {
                     this.updateHitable();
                     if (!StringsKt.equals((String)this.autoBlockValue.get(), "off", true) && (Boolean)this.delayedBlockValue.get() && this.canBlock()) {
                        if (this.currentTarget == null) {
                           Intrinsics.throwNpe();
                        }

                        this.startBlocking(this.currentTarget, (Boolean)this.interactAutoBlockValue.get());
                     }
                  }
               }
            }
         }
      } else {
         if (StringsKt.equals((String)this.rotationStrafeValue.get(), "Off", true)) {
            this.update();
         }
      }
   }

   @EventTarget
   public final void onStrafe(@NotNull StrafeEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if (!StringsKt.equals((String)this.rotationStrafeValue.get(), "Off", true)) {
         this.update();
         if (this.currentTarget != null && RotationUtils.targetRotation != null) {
            String string = (String)this.rotationStrafeValue.get();
            boolean bl = false;
            if (string == null) {
               throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String string1 = string.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
            string = string1;
            switch (string) {
               case "silent":
                  {
                     {}

                     this.update();
                     RotationUtils.targetRotation.applyStrafeToPlayer(var1);
                     var1.cancelEvent();
                     {}
                  }
                  break;
               case "strict":
                  {
                     Rotation rotation1 = RotationUtils.targetRotation;
                     if (RotationUtils.targetRotation == null) {
                        return;
                     }

                     {}

                     Rotation rotation = rotation1;
                     float j = rotation.component1();
                     float k = var1.getStrafe();
                     float f = var1.getForward();
                     float g = var1.getFriction();
                     float h = k * k + f * f;
                     if (BtHESDIDnScd(h, 1.0E-4F) >= 0) {
                        boolean bl1 = false;
                        h = (float)Math.sqrt(h);
                        if (LMWxnTrhuMPmmOycs(h, 1.0F) < 0) {
                           h = 1.0F;
                        }

                        h = g / h;
                        float l = k * h;
                        f *= h;
                        float i = (float)(j * Math.PI / 180.0F);
                        boolean bl2 = false;
                        float m = (float)Math.sin(i);
                        float n = (float)(j * Math.PI / 180.0F);
                        boolean bl3 = false;
                        i = (float)Math.cos(n);
                        IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP1 == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
                        iEntityPlayerSP.setMotionX(iEntityPlayerSP.getMotionX() + (l * i - f * m));
                        iEntityPlayerSP.setMotionZ(iEntityPlayerSP.getMotionZ() + (f * i + l * m));
                     }

                     var1.cancelEvent();
                     {}
                  }
            }
         }
      }
   }

   public final void update() {
      boolean bl;
      KillAura killAura = this;
      int i = 0;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      label70: {
         if (!iEntityPlayerSP.isSpectator()) {
            IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP1 == null) {
               Intrinsics.throwNpe();
            }

            label67:
            if (access$isAlive(killAura, iEntityPlayerSP1)) {
               if ((Boolean)access$getBlinkCheck$p(killAura).get()) {
                  Module module = LiquidBounce.INSTANCE.getModuleManager().get(Blink.class);
                  if (module == null) {
                     Intrinsics.throwNpe();
                  }

                  if (module.getState()) {
                     break label67;
                  }
               }

               if ((Boolean)access$getNoScaffValue$p(killAura).get()) {
                  Module module1 = LiquidBounce.INSTANCE.getModuleManager().get(Scaffold.class);
                  if (module1 == null) {
                     Intrinsics.throwNpe();
                  }

                  if (module1.getState()) {
                     break label67;
                  }
               }

               if (!LiquidBounce.INSTANCE.getModuleManager().get(Blink.class).getState()
                  && !LiquidBounce.INSTANCE.getModuleManager().get(FreeCam.class).getState()) {
                  bl = false;
                  break label70;
               }
            }
         }

         bl = true;
         {}
      }

      if (!bl
         && (
            !(Boolean)this.noInventoryAttackValue.get()
               || !MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
                  && exQAEVBtOVAVepOEBdh(System.currentTimeMillis() - this.containerOpen, ((Number)this.noInventoryDelayValue.get()).longValue()) >= 0
         )) {
         this.updateTarget();
         if (this.target == null) {
            this.stopBlocking();
         } else {
            this.currentTarget = this.target;
            if (!StringsKt.equals((String)this.targetModeValue.get(), "Switch", true) && this.isEnemy(this.currentTarget)) {
               this.target = this.currentTarget;
            }
         }
      }
   }

   @EventTarget
   public final void onTick(@Nullable TickEvent var1) {
      if (StringsKt.equals((String)this.markValue.get(), "jello", true)) {
         float f = this.al;
         float g;
         if (this.target != null) {
            g = ((Number)this.jelloFadeSpeedValue.get()).floatValue();
            {}
         } else {
            g = -((Number)this.jelloFadeSpeedValue.get()).floatValue();
         }

         this.al = AnimationUtils.changer(f, g, 0.0F, ((Number)this.colorAlphaValue.get()).floatValue() / 255.0F);
      }
   }

   @EventTarget
   public final void onUpdate(@NotNull UpdateEvent var1) {
      boolean bl1;
      Intrinsics.checkParameterIsNotNull(var1, "event");
      if ((Boolean)this.lightingValue.get()) {
         String string = (String)this.lightingModeValue.get();
         boolean bl = false;
         if (string == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
         }

         String string1 = string.toLowerCase();
         Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
         string = string1;
         switch (string) {
            case "attack":
               {
                  {}

                  INetHandlerPlayClient iNetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler2();
                  SPacketSpawnGlobalEntity sPacketSpawnGlobalEntity1;
                  EntityLightningBolt entityLightningBolt;
                  World world = MinecraftInstance.mc2.field_71441_e;
                  if (this.target == null) {
                     Intrinsics.throwNpe();
                  }

                  double e = this.target.getPosX();
                  if (this.target == null) {
                     Intrinsics.throwNpe();
                  }

                  double g = this.target.getPosY();
                  if (this.target == null) {
                     Intrinsics.throwNpe();
                  }

                  entityLightningBolt = new EntityLightningBolt(world, e, g, this.target.getPosZ(), true);
                  sPacketSpawnGlobalEntity1 = new SPacketSpawnGlobalEntity(entityLightningBolt);
                  iNetHandlerPlayClient1.func_147292_a(sPacketSpawnGlobalEntity1);
                  if ((Boolean)this.lightingSoundValue.get()) {
                     MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 0.5F);
                     {}
                  }
               }
               break;
            case "dead":
               {
                  if (this.target != null) {
                     IEntityLivingBase iEntityLivingBase;
                     if (this.lastTarget == null) {
                        iEntityLivingBase = this.target;
                        {}
                     } else {
                        if (this.lastTarget == null) {
                           Intrinsics.throwNpe();
                        }

                        if (pBdWLTeHqWuigLKQwkd(this.lastTarget.getHealth(), 0) <= 0) {
                           INetHandlerPlayClient iNetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler2();
                           SPacketSpawnGlobalEntity sPacketSpawnGlobalEntity2;
                           EntityLightningBolt entityLightningBolt2;
                           World world2 = MinecraftInstance.mc2.field_71441_e;
                           if (this.lastTarget == null) {
                              Intrinsics.throwNpe();
                           }

                           double h = this.lastTarget.getPosX();
                           if (this.lastTarget == null) {
                              Intrinsics.throwNpe();
                           }

                           double l = this.lastTarget.getPosY();
                           if (this.lastTarget == null) {
                              Intrinsics.throwNpe();
                           }

                           entityLightningBolt2 = new EntityLightningBolt(world2, h, l, this.lastTarget.getPosZ(), true);
                           sPacketSpawnGlobalEntity2 = new SPacketSpawnGlobalEntity(entityLightningBolt2);
                           iNetHandlerPlayClient2.func_147292_a(sPacketSpawnGlobalEntity2);
                           if ((Boolean)this.lightingSoundValue.get()) {
                              MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 0.5F);
                           }
                        }

                        iEntityLivingBase = this.target;
                     }

                     this.lastTarget = iEntityLivingBase;
                     {}
                  } else {
                     if (this.lastTarget != null) {
                        if (this.lastTarget == null) {
                           Intrinsics.throwNpe();
                        }

                        if (pBdWLTeHqWuigLKQwkd(this.lastTarget.getHealth(), 0) <= 0) {
                           INetHandlerPlayClient iNetHandlerPlayClient = MinecraftInstance.mc.getNetHandler2();
                           SPacketSpawnGlobalEntity sPacketSpawnGlobalEntity;
                           EntityLightningBolt entityLightningBolt1;
                           World world1 = MinecraftInstance.mc2.field_71441_e;
                           if (this.lastTarget == null) {
                              Intrinsics.throwNpe();
                           }

                           double d = this.lastTarget.getPosX();
                           if (this.lastTarget == null) {
                              Intrinsics.throwNpe();
                           }

                           double f = this.lastTarget.getPosY();
                           if (this.lastTarget == null) {
                              Intrinsics.throwNpe();
                           }

                           entityLightningBolt1 = new EntityLightningBolt(world1, d, f, this.lastTarget.getPosZ(), true);
                           sPacketSpawnGlobalEntity = new SPacketSpawnGlobalEntity(entityLightningBolt1);
                           iNetHandlerPlayClient.func_147292_a(sPacketSpawnGlobalEntity);
                           if ((Boolean)this.lightingSoundValue.get()) {
                              MinecraftInstance.mc.getSoundHandler().playSound("entity.lightning.impact", 0.5F);
                           }

                           this.lastTarget = this.target;
                        }
                     }

                     {}
                  }
               }
         }
      }

      if (this.syncEntity != null) {
         if (this.syncEntity == null) {
            Intrinsics.throwNpe();
         }

         if (this.syncEntity.isDead()) {
            killCounts++;
            this.syncEntity = (IEntityLivingBase)null;
         }
      }

      label257:
      if ((Boolean)this.hyt180fovfixValue.get()) {
         if (FFCWHBTMPaqiqoUkI(RotationUtils.getRotationDifference(this.target), ((Number)this.fixfovValue.get()).doubleValue()) > 0) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (iEntityPlayerSP.getOnGround()) {
               if (Intrinsics.areEqual((String)this.rotationStrafeValue.get(), "Strict") ^ true) {
                  this.rotationStrafeValue.set("Strict");
                  {}
               }
               break label257;
            }
         }

         if (Intrinsics.areEqual((String)this.rotationStrafeValue.get(), "Silent") ^ true) {
            this.rotationStrafeValue.set("Silent");
         }
      }

      KillAura killAura = this;
      int k = 0;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      label249: {
         if (!iEntityPlayerSP1.isSpectator()) {
            IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP2 == null) {
               Intrinsics.throwNpe();
            }

            label246:
            if (access$isAlive(killAura, iEntityPlayerSP2)) {
               if ((Boolean)access$getBlinkCheck$p(killAura).get()) {
                  Module module = LiquidBounce.INSTANCE.getModuleManager().get(Blink.class);
                  if (module == null) {
                     Intrinsics.throwNpe();
                  }

                  if (module.getState()) {
                     break label246;
                  }
               }

               if ((Boolean)access$getNoScaffValue$p(killAura).get()) {
                  Module module1 = LiquidBounce.INSTANCE.getModuleManager().get(Scaffold.class);
                  if (module1 == null) {
                     Intrinsics.throwNpe();
                  }

                  if (module1.getState()) {
                     break label246;
                  }
               }

               if (!LiquidBounce.INSTANCE.getModuleManager().get(Blink.class).getState()
                  && !LiquidBounce.INSTANCE.getModuleManager().get(FreeCam.class).getState()) {
                  bl1 = false;
                  break label249;
               }
            }
         }

         bl1 = true;
         {}
      }

      if (bl1) {
         this.target = (IEntityLivingBase)null;
         this.currentTarget = (IEntityLivingBase)null;
         this.hitable = false;
         this.stopBlocking();
      } else {
         if (Intrinsics.areEqual((String)this.autoBlockValue.get(), "HuaYuTing")) {
            iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP1 == null) {
               Intrinsics.throwNpe();
            }

            if (iEntityPlayerSP1.getHeldItem() != null) {
               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               IItemStack iItemStack2 = iEntityPlayerSP1.getHeldItem();
               if (iItemStack2 == null) {
                  Intrinsics.throwNpe();
               }

               if (iItemStack2.getItem() instanceof ItemSword) {
                  if (MinecraftInstance.mc2.field_71439_g.field_110158_av == -1) {
                     PacketUtils.sendPacketNoEvent(new CPacketPlayerDigging(Action.RELEASE_USE_ITEM, new BlockPos(-1, -1, -1), EnumFacing.DOWN));
                     {}
                  } else if (qsnbPOvAOVYo(MinecraftInstance.mc2.field_71439_g.field_110158_av, 0.5) < 0
                     && MinecraftInstance.mc2.field_71439_g.field_110158_av != -1) {
                     PacketUtils.sendPacketNoEvent(
                        new CPacketPlayerTryUseItemOnBlock(new BlockPos(-1, -1, -1), EnumFacing.WEST, EnumHand.MAIN_HAND, 0.0F, 0.0F, 0.0F)
                     );
                     iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     IINetHandlerPlayClient iINetHandlerPlayClient1 = iEntityPlayerSP1.getSendQueue();
                     IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP3 == null) {
                        Intrinsics.throwNpe();
                     }

                     IItemStack iItemStack = iEntityPlayerSP3.getInventory().getCurrentItemInHand();
                     WEnumHand wEnumHand = WEnumHand.MAIN_HAND;
                     IINetHandlerPlayClient iINetHandlerPlayClient = iINetHandlerPlayClient1;
                     int i = 0;
                     IPacket iPacket = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                     iINetHandlerPlayClient.addToSendQueue(iPacket);
                     iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP1 == null) {
                        Intrinsics.throwNpe();
                     }

                     IINetHandlerPlayClient iINetHandlerPlayClient2 = iEntityPlayerSP1.getSendQueue();
                     iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
                     if (iEntityPlayerSP3 == null) {
                        Intrinsics.throwNpe();
                     }

                     IItemStack iItemStack1 = iEntityPlayerSP3.getInventory().getCurrentItemInHand();
                     WEnumHand wEnumHand1 = WEnumHand.OFF_HAND;
                     iINetHandlerPlayClient = iINetHandlerPlayClient2;
                     i = 0;
                     iPacket = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand1);
                     iINetHandlerPlayClient.addToSendQueue(iPacket);
                  }
               }
            }
         }

         if (!(Boolean)this.noInventoryAttackValue.get()
            || !MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
               && tSQRaREZJEPkfSHYpxB(System.currentTimeMillis() - this.containerOpen, ((Number)this.noInventoryDelayValue.get()).longValue()) >= 0) {
            if (this.target != null && this.currentTarget != null) {
               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               if (sCdLhDKCNnTaeiTH(iEntityPlayerSP1.getCooledAttackStrength(0.0F), ((Number)this.cooldownValue.get()).floatValue()) >= 0) {
                  while (this.clicks > 0) {
                     this.runAttack();
                     int j = this.clicks;
                     this.clicks += -1;
                     {}
                  }
               }
            }
         } else {
            this.target = (IEntityLivingBase)null;
            this.currentTarget = (IEntityLivingBase)null;
            this.hitable = false;
            if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
               this.containerOpen = System.currentTimeMillis();
            }
         }
      }
   }

   @EventTarget
   public final void onRender3D(@NotNull Render3DEvent var1) {
      boolean bl13;
      Intrinsics.checkParameterIsNotNull(var1, "event");
      KillAura$onRender3D$Recovered13 recovered13 = KillAura$onRender3D$Recovered13.INSTANCE;
      KillAura$onRender3D$Recovered12 recovered12 = KillAura$onRender3D$Recovered12.INSTANCE;
      KillAura$onRender3D$Recovered3 recovered3 = KillAura$onRender3D$Recovered3.INSTANCE;
      Function1<IEntityLivingBase, Color> recoveredAnonymous24 = new Function1<IEntityLivingBase, Color>() {
         @Nullable
         public final Color invoke(@Nullable IEntityLivingBase var1) {
            int[] do_xxxxxx = new int[]{0};
            if (var1 instanceof EntityLivingBase) {
               IEntityLivingBase iEntityLivingBase5 = var1;
               if (StringsKt.equals((String)KillAura.this.colorModeValue.get(), "Health", true)) {
                  return BlendUtils.getHealthColor(iEntityLivingBase5.getHealth(), iEntityLivingBase5.getMaxHealth());
               }

               if ((Boolean)KillAura.this.colorTeam.get()) {
                  IIChatComponent iIChatComponent = iEntityLivingBase5.getDisplayName();
                  if (iIChatComponent == null) {
                     Intrinsics.throwNpe();
                  }

                  String string8 = iIChatComponent.getFormattedText();
                  int do_x = 0;
                  if (string8 == null) {
                     throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                  }

                  char[] colorChars = string8.toCharArray();
                  Intrinsics.checkExpressionValueIsNotNull(colorChars, "(this as java.lang.String).toCharArray()");
                  char[] do_xx = colorChars;
                  int do_xxx = Integer.MAX_VALUE;
                  do_x = 0;
                  int do_xxxxx = do_xx.length;

                  while (do_x < do_xxxxx) {
                     if (do_xx[do_x] == 167) {
                        if (do_x + 1 >= do_xx.length) {
                           {}
                        } else {
                           int do_xxxxxx$local1 = GameFontRenderer.Companion.getColorIndex(do_xx[do_x + 1]);
                           if (do_xxxxxx$local1 >= 0) {
                              if (do_xxxxxx$local1 <= 15) {
                                 do_xxx = ColorUtils.hexColors[do_xxxxxx$local1];
                                 {}
                                 break;
                              }

                              {}
                           }
                        }
                     }

                     do_x++;
                     {}
                  }

                  return new Color(do_xxx);
               }
            }

            String string9 = (String)KillAura.this.colorModeValue.get();
            switch (string9) {
               case "Rainbow":
                  {
                     {}

                     Color color12 = ColorUtils2.hslRainbow$default(
                        do_xxxxxx[0] * 100 + 1, 0.0F, 0.0F, 100 * ((Number)Rainbow.rainbowSpeed.get()).intValue(), 0, 0.0F, 0.0F, 118, null
                     );
                     {}

                     return color12;
                  }
                  
               case "LiquidSlowly":
                  {
                     {}

                     Color color11 = ColorUtils.LiquidSlowly(
                        System.nanoTime(),
                        0,
                        ((Number)KillAura.this.saturationValue.get()).floatValue(),
                        ((Number)KillAura.this.brightnessValue.get()).floatValue()
                     );
                     {}

                     return color11;
                  }
                  
               case "Sky":
                  {
                     {}

                     Color color10 = RenderUtils.skyRainbow(
                        0, ((Number)KillAura.this.saturationValue.get()).floatValue(), ((Number)KillAura.this.brightnessValue.get()).floatValue()
                     );
                     {}

                     return color10;
                  }
                  
               case "Custom":
                  {
                     {}

                     Color color9 = new Color(
                        ((Number)KillAura.this.colorRedValue.get()).intValue(),
                        ((Number)KillAura.this.colorGreenValue.get()).intValue(),
                        ((Number)KillAura.this.colorBlueValue.get()).intValue()
                     );
                     {}

                     return color9;
                  }
                  
               case "Gident":
                  {
                     {}

                     Color color13 = RenderUtils.getGradientOffset(
                        new Color(
                           ((Number)Gident.redValue.get()).intValue(),
                           ((Number)Gident.greenValue.get()).intValue(),
                           ((Number)Gident.blueValue.get()).intValue()
                        ),
                        new Color(
                           ((Number)Gident.redValue2.get()).intValue(),
                           ((Number)Gident.greenValue2.get()).intValue(),
                           ((Number)Gident.blueValue2.get()).intValue()
                        ),
                        Math.abs((double)System.currentTimeMillis() / ((Number)Gident.gidentspeed.get()).intValue())
                     );
                     {}

                     return color13;
                  }
            }

            return ColorUtils.fade(
               new Color(
                  ((Number)KillAura.this.colorRedValue.get()).intValue(),
                  ((Number)KillAura.this.colorGreenValue.get()).intValue(),
                  ((Number)KillAura.this.colorBlueValue.get()).intValue()
               ),
               0,
               100
            );
         }
      };
      if ((Boolean)this.circletargetValue.get() && LiquidBounce.INSTANCE.getCombatManager().getTarget() != null) {
         GL11.glPushMatrix();
         IEntityLivingBase iEntityLivingBase = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase == null) {
            Intrinsics.throwNpe();
         }

         double dh = iEntityLivingBase.getLastTickPosX();
         IEntityLivingBase iEntityLivingBase1 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase1 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxxxxxxxxxxxxxxxxxxxxxxxx = iEntityLivingBase1.getPosX();
         IEntityLivingBase iEntityLivingBase2 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase2 == null) {
            Intrinsics.throwNpe();
         }

         double di = dh
            + (do_xxxxxxxxxxxxxxxxxxxxxxxxx - iEntityLivingBase2.getLastTickPosX()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
            - MinecraftInstance.mc.getRenderManager().getRenderPosX();
         iEntityLivingBase1 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase1 == null) {
            Intrinsics.throwNpe();
         }

         double do_x = iEntityLivingBase1.getLastTickPosY();
         iEntityLivingBase2 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase2 == null) {
            Intrinsics.throwNpe();
         }

         double do_xx = iEntityLivingBase2.getPosY();
         IEntityLivingBase iEntityLivingBase3 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase3 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxx = do_x
            + (do_xx - iEntityLivingBase3.getLastTickPosY()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
            - MinecraftInstance.mc.getRenderManager().getRenderPosY();
         iEntityLivingBase2 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase2 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxxx = iEntityLivingBase2.getLastTickPosZ();
         iEntityLivingBase3 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase3 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxxxx = iEntityLivingBase3.getPosZ();
         IEntityLivingBase iEntityLivingBase4 = LiquidBounce.INSTANCE.getCombatManager().getTarget();
         if (iEntityLivingBase4 == null) {
            Intrinsics.throwNpe();
         }

         label821: {
            GL11.glTranslated(
               di,
               do_xxx,
               do_xxxx
                  + (do_xxxxx - iEntityLivingBase4.getLastTickPosZ()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                  - MinecraftInstance.mc.getRenderManager().getRenderPosZ()
            );
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glBlendFunc(770, 771);
            GL11.glLineWidth(((Number)this.circleThicknessValue.get()).floatValue());
            GL11.glColor4f(
               ((Number)this.circleRed.get()).intValue() / 255.0F,
               ((Number)this.circleGreen.get()).intValue() / 255.0F,
               ((Number)this.circleBlue.get()).intValue() / 255.0F,
               ((Number)this.circleAlpha.get()).intValue() / 255.0F
            );
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glBegin(3);
            byte b = 0;
            IntProgression intProgression = RangesKt.step(new IntRange(b, 360), 61 - ((Number)this.circleAccuracy.get()).intValue());
            int i = intProgression.getFirst();
            int j = intProgression.getLast();
            int k = intProgression.getStep();
            if (k >= 0) {
               if (i > j) {
                  break label821;
               }

               {}
            } else if (i < j) {
               break label821;
            }

            while (true) {
               double bv = i * Math.PI / 180.0;
               boolean bl = false;
               float dj = (float)Math.cos(bv) * 2;
               double bw = i * Math.PI / 180.0;
               float ba = dj;
               bl = false;
               double bbx = Math.sin(bw);
               GL11.glVertex2f(ba, (float)bbx * 2);
               if (i == j) {
                  break;
               }

               i += k;
               {}
            }
         }

         double bh = Math.PI * 2;
         boolean bl6 = false;
         float dk = (float)Math.cos(bh) * 2;
         bh = Math.PI * 2;
         float cy = dk;
         bl6 = false;
         double dd = Math.sin(bh);
         GL11.glVertex2f(cy, (float)dd * 2);
         GL11.glEnd();
         GL11.glDisable(3042);
         GL11.glEnable(3553);
         GL11.glEnable(2929);
         GL11.glDisable(2848);
         GL11.glPopMatrix();
      }

      if ((Boolean)this.circleValue.get()) {
         GL11.glPushMatrix();
         IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP == null) {
            Intrinsics.throwNpe();
         }

         double dl = iEntityPlayerSP.getLastTickPosX();
         IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = iEntityPlayerSP2.getPosX();
         IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP4 == null) {
            Intrinsics.throwNpe();
         }

         double dm = dl
            + (do_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - iEntityPlayerSP4.getLastTickPosX()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
            - MinecraftInstance.mc.getRenderManager().getRenderPosX();
         iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP2 == null) {
            Intrinsics.throwNpe();
         }

         double do_x = iEntityPlayerSP2.getLastTickPosY();
         iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP4 == null) {
            Intrinsics.throwNpe();
         }

         double do_xx = iEntityPlayerSP4.getPosY();
         IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP5 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxx = do_x
            + (do_xx - iEntityPlayerSP5.getLastTickPosY()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
            - MinecraftInstance.mc.getRenderManager().getRenderPosY();
         iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP4 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxxx = iEntityPlayerSP4.getLastTickPosZ();
         iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP5 == null) {
            Intrinsics.throwNpe();
         }

         double do_xxxxx = iEntityPlayerSP5.getPosZ();
         IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP6 == null) {
            Intrinsics.throwNpe();
         }

         label796: {
            GL11.glTranslated(
               dm,
               do_xxx,
               do_xxxx
                  + (do_xxxxx - iEntityPlayerSP6.getLastTickPosZ()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                  - MinecraftInstance.mc.getRenderManager().getRenderPosZ()
            );
            GL11.glEnable(3042);
            GL11.glEnable(2848);
            GL11.glDisable(3553);
            GL11.glDisable(2929);
            GL11.glBlendFunc(770, 771);
            GL11.glLineWidth(((Number)this.circleThicknessValue.get()).floatValue());
            GL11.glColor4f(
               ((Number)this.circleRed.get()).intValue() / 255.0F,
               ((Number)this.circleGreen.get()).intValue() / 255.0F,
               ((Number)this.circleBlue.get()).intValue() / 255.0F,
               ((Number)this.circleAlpha.get()).intValue() / 255.0F
            );
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glBegin(3);
            byte bx = 0;
            IntProgression intProgression1 = RangesKt.step(new IntRange(bx, 360), 61 - ((Number)this.circleAccuracy.get()).intValue());
            int bi = intProgression1.getFirst();
            int bm = intProgression1.getLast();
            int bs = intProgression1.getStep();
            if (bs >= 0) {
               if (bi > bm) {
                  break label796;
               }

               {}
            } else if (bi < bm) {
               break label796;
            }

            while (true) {
               double by = bi * Math.PI / 180.0;
               boolean bl11 = false;
               float dn = (float)Math.cos(by) * ((Number)this.rangeValue.get()).floatValue();
               double bz = bi * Math.PI / 180.0;
               float cz = dn;
               bl11 = false;
               double de = Math.sin(bz);
               GL11.glVertex2f(cz, (float)de * ((Number)this.rangeValue.get()).floatValue());
               if (bi == bm) {
                  break;
               }

               bi += bs;
               {}
            }
         }

         double bj = Math.PI * 2;
         boolean bl7 = false;
         float do_xxxxxx = (float)Math.cos(bj) * ((Number)this.rangeValue.get()).floatValue();
         bj = Math.PI * 2;
         float da = do_xxxxxx;
         bl7 = false;
         double df = Math.sin(bj);
         GL11.glVertex2f(da, (float)df * ((Number)this.rangeValue.get()).floatValue());
         GL11.glEnd();
         GL11.glDisable(3042);
         GL11.glEnable(3553);
         GL11.glEnable(2929);
         GL11.glDisable(2848);
         GL11.glPopMatrix();
      }

      KillAura killAura = this;
      int bn = 0;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      label785: {
         if (!iEntityPlayerSP1.isSpectator()) {
            IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP3 == null) {
               Intrinsics.throwNpe();
            }

            label782:
            if (access$isAlive(killAura, iEntityPlayerSP3)) {
               if ((Boolean)access$getBlinkCheck$p(killAura).get()) {
                  Module module = LiquidBounce.INSTANCE.getModuleManager().get(Blink.class);
                  if (module == null) {
                     Intrinsics.throwNpe();
                  }

                  if (module.getState()) {
                     break label782;
                  }
               }

               if ((Boolean)access$getNoScaffValue$p(killAura).get()) {
                  Module module1 = LiquidBounce.INSTANCE.getModuleManager().get(Scaffold.class);
                  if (module1 == null) {
                     Intrinsics.throwNpe();
                  }

                  if (module1.getState()) {
                     break label782;
                  }
               }

               if (!LiquidBounce.INSTANCE.getModuleManager().get(Blink.class).getState()
                  && !LiquidBounce.INSTANCE.getModuleManager().get(FreeCam.class).getState()) {
                  bl13 = false;
                  break label785;
               }
            }
         }

         bl13 = true;
         {}
      }

      if (bl13) {
         this.target = (IEntityLivingBase)null;
         this.currentTarget = (IEntityLivingBase)null;
         this.hitable = false;
         this.stopBlocking();
      } else if (!(Boolean)this.noInventoryAttackValue.get()
         || !MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())
            && VNmwYXZdLBlPunTTLD(System.currentTimeMillis() - this.containerOpen, ((Number)this.noInventoryDelayValue.get()).longValue()) >= 0) {
         if (this.target != null) {
            if (-"   ".length() <= 0) {
               String string = (String)this.hiteffect.get();
               byte bo = 0;
               if (string == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string5 = string.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).toLowerCase()");
               String string1 = string5;
               switch (string1) {
                  case "fire":
                     {
                        {}

                        IParticleManager iParticleManager6 = MinecraftInstance.mc.getEffectRenderer();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        iParticleManager6.emitParticleAtEntity(this.target, EnumParticleTypes.LAVA);
                        {}
                     }
                     break;
                  case "blood":
                     {
                        {}

                        bo = 10;
                        boolean bl8 = false;
                        int ca = 0;
                        ca = 0;
                        byte c = bo;

                        while (ca < c) {
                           int l = 0;
                           IParticleManager iParticleManager5 = MinecraftInstance.mc.getEffectRenderer();
                           int do_xxxxxxxxxxxx = EnumParticleTypes.BLOCK_CRACK.func_179348_c();
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_x = this.target.getPosX();
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_xx = this.target.getPosY();
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           do_xx += this.target.getHeight() / 2;
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_xxx = this.target.getPosZ();
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_xxxx = this.target.getMotionX() + RandomUtils.INSTANCE.nextFloat(-0.5F, 0.5F);
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_xxxxx = this.target.getMotionY() + RandomUtils.INSTANCE.nextFloat(-0.5F, 0.5F);
                           if (this.target == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_xxxxxx = this.target.getMotionZ() + RandomUtils.INSTANCE.nextFloat(-0.5F, 0.5F);
                           Block block = Blocks.field_150451_bX;
                           Intrinsics.checkExpressionValueIsNotNull(Blocks.field_150451_bX, "Blocks.REDSTONE_BLOCK");
                           iParticleManager5.spawnEffectParticle(
                              do_xxxxxxxxxxxx, do_x, do_xx, do_xxx, do_xxxx, do_xxxxx, do_xxxxxx, Block.func_176210_f(block.func_176223_P())
                           );
                           ca++;
                           {}
                        }
                     }
                     break;
                  case "flame":
                     {
                        {}

                        IParticleManager iParticleManager4 = MinecraftInstance.mc.getEffectRenderer();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        iParticleManager4.emitParticleAtEntity(this.target, EnumParticleTypes.FLAME);
                        {}
                     }
                     break;
                  case "heart":
                     {
                        {}

                        IParticleManager iParticleManager3 = MinecraftInstance.mc.getEffectRenderer();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        iParticleManager3.emitParticleAtEntity(this.target, EnumParticleTypes.HEART);
                        {}
                     }
                     break;
                  case "smoke":
                     {
                        {}

                        IParticleManager iParticleManager2 = MinecraftInstance.mc.getEffectRenderer();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        iParticleManager2.emitParticleAtEntity(this.target, EnumParticleTypes.SMOKE_LARGE);
                        {}
                     }
                     break;
                  case "water":
                     {
                        {}

                        IParticleManager iParticleManager1 = MinecraftInstance.mc.getEffectRenderer();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        iParticleManager1.emitParticleAtEntity(this.target, EnumParticleTypes.WATER_DROP);
                        {}
                     }
                     break;
                  case "criticals":
                     {
                        {}

                        IParticleManager iParticleManager = MinecraftInstance.mc.getEffectRenderer();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        iParticleManager.emitParticleAtEntity(this.target, EnumParticleTypes.CRIT);
                        {}
                     }
               }

               String string2 = (String)this.markValue.get();
               int bp = 0;
               if (string2 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string6 = string2.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string6, "(this as java.lang.String).toLowerCase()");
               String string3 = string6;
               switch (string3) {
                  case "liquid":
                     {
                        {}

                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntity iEntity3 = this.target;
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        Color color7;
                        if (this.target.getHurtTime() <= 0) {
                           color7 = new Color(37, 126, 255, 170);
                           {}
                        } else {
                           color7 = new Color(255, 0, 0, 170);
                        }

                        RenderUtils.drawPlatform(iEntity3, color7);
                        {}
                     }
                     break;
                  case "fdp":
                     {
                        {}

                        bp = (int)(System.currentTimeMillis() % 1500);
                        boolean bl15;
                        if (bp > 750) {
                           bl15 = true;
                           {}
                        } else {
                           bl15 = false;
                        }

                        boolean bl9 = bl15;
                        double cb = bp / 750.0;
                        if (!bl9) {
                           cb = 1 - cb;
                           {}
                        } else {
                           cb -= 1;
                        }

                        cb = EaseUtils.easeInOutQuad(cb);
                        GL11.glPushMatrix();
                        GL11.glDisable(3553);
                        GL11.glEnable(2848);
                        GL11.glEnable(2881);
                        GL11.glEnable(2832);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        GL11.glHint(3154, 4354);
                        GL11.glHint(3155, 4354);
                        GL11.glHint(3153, 4354);
                        GL11.glDisable(2929);
                        GL11.glDepthMask(false);
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IAxisAlignedBB iAxisAlignedBB1 = this.target.getEntityBoundingBox();
                        double cg = iAxisAlignedBB1.getMaxX() - iAxisAlignedBB1.getMinX() + 0.3;
                        double ch = iAxisAlignedBB1.getMaxY() - iAxisAlignedBB1.getMinY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxxxx = this.target.getLastTickPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_x = this.target.getPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double ci = do_xxxxxx
                           + (do_x - this.target.getLastTickPosX()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xx = this.target.getLastTickPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x = this.target.getPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double cj = do_xx
                           + (do_x - this.target.getLastTickPosY()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosY()
                           + ch * cb;
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxx = this.target.getLastTickPosZ();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x = this.target.getPosZ();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double ck = do_xxx
                           + (do_x - this.target.getLastTickPosZ()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosZ();
                        GL11.glLineWidth((float)(cg * 5.0F));
                        GL11.glBegin(3);
                        int cl = 0;
                        short cn = 360;

                        while (cl <= cn) {
                           iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                           if (iEntityPlayerSP1 == null) {
                              Intrinsics.throwNpe();
                           }

                           double do_xxxx = iEntityPlayerSP1.getTicksExisted() / 70.0;
                           double cp = cl / 50.0 * 1.75;
                           double dg = do_xxxx;
                           boolean bl12 = false;
                           double bd = Math.sin(cp);
                           int bg = Color.HSBtoRGB((float)(dg + bd) % 1.0F, 0.7F, 1.0F);
                           Color color1 = new Color(bg);
                           GL11.glColor3f(color1.getRed() / 255.0F, color1.getGreen() / 255.0F, color1.getBlue() / 255.0F);
                           cp = cl * (Math.PI * 2) / 45.0;
                           dg = cg;
                           double dc = ci;
                           bl12 = false;
                           bd = Math.cos(cp);
                           double do_xxxxx = dc + dg * bd;
                           cp = cl * (Math.PI * 2) / 45.0;
                           double be = cg;
                           bd = ck;
                           dg = cj;
                           dc = do_xxxxx;
                           bl12 = false;
                           double bf = Math.sin(cp);
                           GL11.glVertex3d(dc, dg, bd + be * bf);
                           cl++;
                           {}
                        }

                        GL11.glEnd();
                        GL11.glDepthMask(true);
                        GL11.glEnable(2929);
                        GL11.glDisable(2848);
                        GL11.glDisable(2881);
                        GL11.glEnable(2832);
                        GL11.glEnable(3553);
                        GL11.glPopMatrix();
                        {}
                     }
                     break;
                  case "red":
                     {
                        {}

                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntity iEntity2 = this.target;
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        Color color6;
                        if (this.target.getHurtTime() <= 0) {
                           color6 = new Color(255, 255, 255, 255);
                           {}
                        } else {
                           color6 = new Color(124, 215, 255, 255);
                        }

                        RenderUtils.drawPlatform(iEntity2, color6);
                        {}
                     }
                     break;
                  case "lies":
                     {
                        {}

                        bp = 3000;
                        int bu = (int)(System.currentTimeMillis() % bp);
                        boolean bl14;
                        if (bu > bp / 2) {
                           bl14 = true;
                           {}
                        } else {
                           bl14 = false;
                        }

                        boolean bl10 = bl14;
                        double ce = bu / (bp / 2.0);
                        if (!bl10) {
                           ce = 1 - ce;
                           {}
                        } else {
                           ce -= 1;
                        }

                        ce = EaseUtils.easeInOutQuad(ce);
                        MinecraftInstance.mc.getEntityRenderer().disableLightmap();
                        GL11.glPushMatrix();
                        GL11.glDisable(3553);
                        GL11.glBlendFunc(770, 771);
                        GL11.glEnable(2848);
                        GL11.glEnable(3042);
                        GL11.glDisable(2929);
                        GL11.glDisable(2884);
                        GL11.glShadeModel(7425);
                        MinecraftInstance.mc.getEntityRenderer().disableLightmap();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IAxisAlignedBB iAxisAlignedBB2 = this.target.getEntityBoundingBox();
                        double d = (iAxisAlignedBB2.getMaxX() - iAxisAlignedBB2.getMinX() + (iAxisAlignedBB2.getMaxZ() - iAxisAlignedBB2.getMinZ())) * 0.5F;
                        double f = iAxisAlignedBB2.getMaxY() - iAxisAlignedBB2.getMinY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxxxxxxxxxxxxxxxxxxxx = this.target.getLastTickPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_x = this.target.getPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double h = do_xxxxxxxxxxxxxxxxxxxxxx
                           + (do_x - this.target.getLastTickPosX()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xx = this.target.getLastTickPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x = this.target.getPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double n = do_xx
                           + (do_x - this.target.getLastTickPosY()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosY()
                           + f * ce;
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxx = this.target.getLastTickPosZ();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x = this.target.getPosZ();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double p = do_xxx
                           + (do_x - this.target.getLastTickPosZ()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosZ();
                        double do_xxxx = f / 3;
                        if (IHBQVazcoYXTPp(ce, 0.5) > 0) {
                           do_x = 1 - ce;
                           {}
                        } else {
                           do_x = ce;
                        }

                        double do_xxxxx = do_xxxx * do_x;
                        byte do_xxxxxx;
                        if (bl10) {
                           do_xxxxxx = -1;
                           {}
                        } else {
                           do_xxxxxx = 1;
                        }

                        label696: {
                           double cm = do_xxxxx * do_xxxxxx;
                           byte cs = 5;
                           IntProgression intProgression2 = RangesKt.step(new IntRange(cs, 360), 5);
                           int co = intProgression2.getFirst();
                           int cq = intProgression2.getLast();
                           int cr = intProgression2.getStep();
                           if (cr >= 0) {
                              if (co > cq) {
                                 break label696;
                              }

                              {}
                           } else if (co < cq) {
                              break label696;
                           }

                           while (true) {
                              float do_xxxxxxx;
                              if (co < 180) {
                                 do_xxxxxxx = ((Number)HUD.Companion.getRainbowStartValue().get()).floatValue()
                                    + (
                                          ((Number)HUD.Companion.getRainbowStopValue().get()).floatValue()
                                             - ((Number)HUD.Companion.getRainbowStartValue().get()).floatValue()
                                       )
                                       * (co / 180.0F);
                                 {}
                              } else {
                                 do_xxxxxxx = ((Number)HUD.Companion.getRainbowStartValue().get()).floatValue()
                                    + (
                                          ((Number)HUD.Companion.getRainbowStopValue().get()).floatValue()
                                             - ((Number)HUD.Companion.getRainbowStartValue().get()).floatValue()
                                       )
                                       * (-(co - 360) / 180.0F);
                              }

                              Color color2 = Color.getHSBColor(do_xxxxxxx, 0.7F, 1.0F);
                              double y = co * Math.PI / 180.0F;
                              double db = h;
                              boolean bl1 = false;
                              double bc = Math.sin(y);
                              double w = db - bc * d;
                              double ct = co * Math.PI / 180.0F;
                              db = p;
                              boolean bl2 = false;
                              bc = Math.cos(ct);
                              y = db + bc * d;
                              double cv = (co - 5) * Math.PI / 180.0F;
                              db = h;
                              boolean bl3 = false;
                              bc = Math.sin(cv);
                              double cu = db - bc * d;
                              double cx = (co - 5) * Math.PI / 180.0F;
                              db = p;
                              boolean bl4 = false;
                              bc = Math.cos(cx);
                              double cw = db + bc * d;
                              GL11.glBegin(7);
                              RenderUtils.glColor(color2, 0.0F);
                              GL11.glVertex3d(w, n + cm, y);
                              GL11.glVertex3d(cu, n + cm, cw);
                              RenderUtils.glColor(color2, 150.0F);
                              GL11.glVertex3d(cu, n, cw);
                              GL11.glVertex3d(w, n, y);
                              GL11.glEnd();
                              if (co == cq) {
                                 break;
                              }

                              co += cr;
                              {}
                           }
                        }

                        GL11.glEnable(2884);
                        GL11.glShadeModel(7424);
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                        GL11.glEnable(2929);
                        GL11.glDisable(2848);
                        GL11.glDisable(3042);
                        GL11.glEnable(3553);
                        GL11.glPopMatrix();
                        {}
                     }
                     break;
                  case "plat":
                     {
                        {}

                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntity iEntity1 = this.target;
                        Color color5;
                        if (this.hitable) {
                           color5 = new Color(37, 126, 255, 70);
                           {}
                        } else {
                           color5 = new Color(255, 0, 0, 70);
                        }

                        RenderUtils.drawPlatform(iEntity1, color5);
                        {}
                     }
                     break;
                  case "sims":
                     {
                        {}

                        float br = 0.15F;
                        int bt = 4;
                        GL11.glPushMatrix();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxxxxxxx = this.target.getLastTickPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_x = this.target.getPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xx = do_xxxxxxxxx
                           + (do_x - this.target.getLastTickPosX()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosX();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x = this.target.getLastTickPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxx = this.target.getPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x = do_x
                           + (do_xxx - this.target.getLastTickPosY()) * var1.getPartialTicks()
                           - MinecraftInstance.mc.getRenderManager().getViewerPosY();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_x += this.target.getHeight() * 1.1;
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        do_xxx = this.target.getLastTickPosZ();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxx = this.target.getPosZ();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        GL11.glTranslated(
                           do_xx,
                           do_x,
                           do_xxx
                              + (do_xxxx - this.target.getLastTickPosZ()) * var1.getPartialTicks()
                              - MinecraftInstance.mc.getRenderManager().getViewerPosZ()
                        );
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        GL11.glRotatef(-this.target.getWidth(), 0.0F, 1.0F, 0.0F);
                        iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
                        if (iEntityPlayerSP1 == null) {
                           Intrinsics.throwNpe();
                        }

                        GL11.glRotatef((iEntityPlayerSP1.getTicksExisted() + MinecraftInstance.mc.getTimer().getRenderPartialTicks()) * 5, 0.0F, 1.0F, 0.0F);
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        Color color3;
                        if (this.target.getHurtTime() <= 0) {
                           color3 = new Color(80, 255, 80);
                           {}
                        } else {
                           color3 = new Color(255, 0, 0);
                        }

                        RenderUtils.glColor(color3);
                        RenderUtils.enableSmoothLine(1.5F);
                        Cylinder cylinder = new Cylinder();
                        GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                        cylinder.draw(0.0F, br, 0.3F, bt, 1);
                        cylinder.setDrawStyle(100012);
                        GL11.glTranslated(0.0, 0.0, 0.3);
                        cylinder.draw(br, 0.0F, 0.3F, bt, 1);
                        GL11.glRotatef(90.0F, 0.0F, 0.0F, 1.0F);
                        GL11.glTranslated(0.0, 0.0, -0.3);
                        cylinder.draw(0.0F, br, 0.3F, bt, 1);
                        GL11.glTranslated(0.0, 0.0, 0.3);
                        cylinder.draw(br, 0.0F, 0.3F, bt, 1);
                        RenderUtils.disableSmoothLine();
                        GL11.glPopMatrix();
                        {}
                     }
                     break;
                  case "block":
                     {
                        {}

                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IAxisAlignedBB iAxisAlignedBB = this.target.getEntityBoundingBox();
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        this.target.setEntityBoundingBox(iAxisAlignedBB.expand(0.2, 0.2, 0.2));
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        IEntity iEntity = this.target;
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        Color color4;
                        if (this.target.getHurtTime() <= 0) {
                           color4 = Color.GREEN;
                           {}
                        } else {
                           color4 = Color.RED;
                        }

                        RenderUtils.drawEntityBox(iEntity, color4, true);
                        if (this.target == null) {
                           Intrinsics.throwNpe();
                        }

                        this.target.setEntityBoundingBox(iAxisAlignedBB);
                        {}
                     }
                     break;
                  case "jello":
                     {
                        {}

                        double bq = this.yPos2;
                        KillAura$onRender3D$Recovered10 recovered10 = KillAura$onRender3D$Recovered10.INSTANCE;
                        if (RrruHWtLVoOpttEKq(this.al, 0.0F) > 0) {
                           if (VNmwYXZdLBlPunTTLD(System.currentTimeMillis() - this.lastMS, 1000L) >= 0) {
                              this.direction = -this.direction;
                              this.lastMS = System.currentTimeMillis();
                           }

                           long do_xxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                           if (IHBQVazcoYXTPp(this.direction, 0) > 0) {
                              do_xxxxxxxxxxxxxxxxxxxxxxxxxxxx = System.currentTimeMillis() - this.lastMS;
                              {}
                           } else {
                              do_xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1000L - (System.currentTimeMillis() - this.lastMS);
                           }

                           long cc = do_xxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                           this.progress = cc / 1000.0;
                           this.lastDeltaMS = System.currentTimeMillis() - this.lastMS;
                           {}
                        } else {
                           this.lastMS = System.currentTimeMillis() - this.lastDeltaMS;
                        }

                        if (this.target != null) {
                           this.entity = this.target;
                           if (this.entity == null) {
                              Intrinsics.throwNpe();
                           }

                           this.bb = this.entity.getEntityBoundingBox();
                        }

                        if (this.bb == null || this.entity == null) {
                           return;
                        }

                        if (this.bb == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.bb.getMaxX();
                        if (this.bb == null) {
                           Intrinsics.throwNpe();
                        }

                        double cd = do_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - this.bb.getMinX();
                        if (this.bb == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_x = this.bb.getMaxY();
                        if (this.bb == null) {
                           Intrinsics.throwNpe();
                        }

                        double cf = do_x - this.bb.getMinY();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xx = this.entity.getLastTickPosX();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxx = this.entity.getPosX();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double e = do_xx + (do_xxx - this.entity.getLastTickPosX()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxx = this.entity.getLastTickPosY();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        do_xxx = this.entity.getPosY();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double g = do_xxxx + (do_xxx - this.entity.getLastTickPosY()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double do_xxxxx = this.entity.getLastTickPosZ();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        do_xxx = this.entity.getPosZ();
                        if (this.entity == null) {
                           Intrinsics.throwNpe();
                        }

                        double m = do_xxxxx + (do_xxx - this.entity.getLastTickPosZ()) * MinecraftInstance.mc.getTimer().getRenderPartialTicks();
                        this.yPos2 = recovered10.invoke(this.progress) * cf;
                        double do_xxxxxx;
                        if (IHBQVazcoYXTPp(this.direction, 0) > 0) {
                           do_xxxxxx = this.yPos2 - bq;
                           {}
                        } else {
                           do_xxxxxx = bq - this.yPos2;
                        }

                        double o = do_xxxxxx * -this.direction * ((Number)this.jelloGradientHeightValue.get()).doubleValue();
                        if (rgDRGvrGpqn(this.al, 0) <= 0 && this.entity != null) {
                           this.entity = (IEntityLivingBase)null;
                           return;
                        }

                        Color color = recoveredAnonymous24.invoke(this.entity);
                        if (color == null) {
                           Intrinsics.throwNpe();
                        }

                        float q = color.getRed() / 255.0F;
                        float r = color.getGreen() / 255.0F;
                        float s = color.getBlue() / 255.0F;
                        recovered3.invoke();
                        GL11.glTranslated(
                           -MinecraftInstance.mc.getRenderManager().getViewerPosX(),
                           -MinecraftInstance.mc.getRenderManager().getViewerPosY(),
                           -MinecraftInstance.mc.getRenderManager().getViewerPosZ()
                        );
                        GL11.glBegin(8);
                        int t = 0;
                        short u = 360;

                        while (t <= u) {
                           double v = t * Math.PI / 180;
                           double x = e - Math.sin(v) * cd;
                           double z = m + Math.cos(v) * cd;
                           GL11.glColor4f(q, r, s, 0.0F);
                           GL11.glVertex3d(x, g + this.yPos2 + o, z);
                           GL11.glColor4f(q, r, s, this.al * ((Number)this.jelloAlphaValue.get()).floatValue());
                           GL11.glVertex3d(x, g + this.yPos2, z);
                           t++;
                           {}
                        }

                        GL11.glEnd();
                        recovered12.invoke(e, g + this.yPos2, m, ((Number)this.jelloWidthValue.get()).floatValue(), cd, q, r, s, this.al);
                        recovered13.invoke();
                        {}
                     }
               }

               if (this.currentTarget != null && this.attackTimer.hasTimePassed(this.attackDelay)) {
                  if (this.currentTarget == null) {
                     Intrinsics.throwNpe();
                  }

                  if (this.currentTarget.getHurtTime() <= ((Number)this.hurtTimeValue.get()).intValue()) {
                     int bk = this.clicks++;
                     this.attackTimer.reset();
                     this.attackDelay = TimeUtils.randomClickDelay(((Number)this.minCPS.get()).intValue(), ((Number)this.maxCPS.get()).intValue());
                  }
               }

               String string4 = (String)this.markValue.get();
               boolean bl5 = false;
               if (string4 == null) {
                  throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
               }

               String string7 = string4.toLowerCase();
               Intrinsics.checkExpressionValueIsNotNull(string7, "(this as java.lang.String).toLowerCase()");
               if (string7.equals("PixelByte") && !StringsKt.equals((String)this.targetModeValue.get(), "Multi", true)) {
                  IEntity iEntity4 = this.target;
                  Color color8 = Color.RED;
                  Intrinsics.checkExpressionValueIsNotNull(Color.RED, "Color.RED");
                  RenderUtils.drawCircleESP(iEntity4, 0.67, color8.getRGB(), true);
               }
            }
         }
      } else {
         this.target = (IEntityLivingBase)null;
         this.currentTarget = (IEntityLivingBase)null;
         this.hitable = false;
         if (MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
            this.containerOpen = System.currentTimeMillis();
         }
      }
   }

   @EventTarget
   public final void onEntityMove(@NotNull EntityMovementEvent var1) {
      Intrinsics.checkParameterIsNotNull(var1, "event");
      IEntity iEntity = var1.getMovedEntity();
      if (this.target != null && !(Intrinsics.areEqual(iEntity, this.currentTarget) ^ true)) {
         this.updateHitable();
      }
   }

   public final void runAttack() {
      if (this.target != null) {
         if (((96 ^ 61) & ~(211 ^ 142)) == 0) {
            if (this.currentTarget != null) {
               if ("   ".length() > -" ".length()) {
                  IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
                  if (iEntityPlayerSP2 != null) {
                     if (null == null) {
                        IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP2;
                        IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
                        if (iWorldClient1 != null) {
                           if ("  ".length() >= 0) {
                              IWorldClient iWorldClient = iWorldClient1;
                              float f = ((Number)this.failRateValue.get()).floatValue();
                              boolean bl = (Boolean)this.swingValue.get();
                              boolean bl1 = StringsKt.equals((String)this.targetModeValue.get(), "Multi", true);
                              boolean bl4;
                              if ((Boolean)this.aacValue.get() && MinecraftInstance.classProvider.isGuiContainer(MinecraftInstance.mc.getCurrentScreen())) {
                                 bl4 = true;
                                 {}
                              } else {
                                 bl4 = false;
                              }

                              boolean bl2 = bl4;
                              boolean bl5;
                              if (GpyVQZbVlDEKttSHRe(f, 0) > 0 && UxuSWHfRGHiqOujHd(new Random().nextInt(100), f) <= 0) {
                                 bl5 = true;
                                 {}
                              } else {
                                 bl5 = false;
                              }

                              boolean bl3 = bl5;
                              if (bl2) {
                                 MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketCloseWindow());
                              }

                              if (this.hitable && !bl3) {
                                 if (!bl1) {
                                    if (this.currentTarget == null) {
                                       Intrinsics.throwNpe();
                                    }

                                    this.attackEntity(this.currentTarget);
                                    {}
                                 } else {
                                    int i = 0;

                                    for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
                                       double d = PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, iEntity);
                                       if (MinecraftInstance.classProvider.isEntityLivingBase(iEntity)
                                          && this.isEnemy(iEntity)
                                          && tObbJajdHPnoITvzdx(d, this.getRange(iEntity)) <= 0) {
                                          this.attackEntity(iEntity.asEntityLivingBase());
                                          if (((Number)this.limitedMultiTargetsValue.get()).intValue() != 0
                                             && ((Number)this.limitedMultiTargetsValue.get()).intValue() <= ++i) {
                                             {}
                                             break;
                                          }
                                       }

                                       {}
                                    }
                                 }

                                 if (StringsKt.equals((String)this.targetModeValue.get(), "Switch", true)) {
                                    if (this.switchTimer.hasTimePassed(((Number)this.switchDelayValue.get()).intValue())) {
                                       List list = this.prevTargetEntities;
                                       int l;
                                       if ((Boolean)this.aacValue.get()) {
                                          if (this.target == null) {
                                             Intrinsics.throwNpe();
                                          }

                                          l = this.target.getEntityId();
                                          {}
                                       } else {
                                          if (this.currentTarget == null) {
                                             Intrinsics.throwNpe();
                                          }

                                          l = this.currentTarget.getEntityId();
                                       }

                                       list.add(l);
                                       this.switchTimer.reset();
                                       {}
                                    }
                                 } else {
                                    List list1 = this.prevTargetEntities;
                                    int k;
                                    if ((Boolean)this.aacValue.get()) {
                                       if (this.target == null) {
                                          Intrinsics.throwNpe();
                                       }

                                       k = this.target.getEntityId();
                                       {}
                                    } else {
                                       if (this.currentTarget == null) {
                                          Intrinsics.throwNpe();
                                       }

                                       k = this.currentTarget.getEntityId();
                                    }

                                    list1.add(k);
                                 }

                                 if (Intrinsics.areEqual(this.target, this.currentTarget)) {
                                    this.target = (IEntityLivingBase)null;
                                 }
                              } else if (bl && ((Boolean)this.fakeSwingValue.get() || bl3)) {
                                 iEntityPlayerSP.swingItem();
                                 {}
                              }

                              if (bl2) {
                                 IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
                                 int j = 0;
                                 IClassProvider iClassProvider = WrapperImpl.INSTANCE.getClassProvider();
                                 IEntityPlayerSP iEntityPlayerSP1 = LiquidBounce.INSTANCE.getWrapper().getMinecraft().getThePlayer();
                                 if (iEntityPlayerSP1 == null) {
                                    Intrinsics.throwNpe();
                                 }

                                 IPacket iPacket = iClassProvider.createCPacketEntityAction(iEntityPlayerSP1, ICPacketEntityAction.WAction.OPEN_INVENTORY);
                                 iINetHandlerPlayClient.addToSendQueue(iPacket);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public final void updateTarget() {
      this.target = (IEntityLivingBase)null;
      int i = ((Number)this.hurtTimeValue.get()).intValue();
      float f = ((Number)this.fovValue.get()).floatValue();
      boolean bl = StringsKt.equals((String)this.targetModeValue.get(), "Switch", true);
      boolean bl1 = false;
      List list = new ArrayList();
      IWorldClient iWorldClient1 = MinecraftInstance.mc.getTheWorld();
      if (iWorldClient1 == null) {
         Intrinsics.throwNpe();
      }

      IWorldClient iWorldClient = iWorldClient1;
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;

      for (IEntity iEntity : iWorldClient.getLoadedEntityList()) {
         if (MinecraftInstance.classProvider.isEntityLivingBase(iEntity)
            && this.isEnemy(iEntity)
            && (!bl || !this.prevTargetEntities.contains(iEntity.getEntityId()))) {
            double d = PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, iEntity);
            double e = RotationUtils.getRotationDifference(iEntity);
            if (NAMcIGMDKwlVvWq(d, this.getMaxRange()) <= 0
               && (lFOkJTAYvcnDY(f, 180.0F) == 0 || NAMcIGMDKwlVvWq(e, f) <= 0)
               && iEntity.asEntityLivingBase().getHurtTime() <= i) {
               list.add(iEntity.asEntityLivingBase());
            }
         } else {}

         {}
      }

      String string = (String)this.priorityValue.get();
      boolean bl2 = false;
      if (string == null) {
         throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
      }

      String string1 = string.toLowerCase();
      Intrinsics.checkExpressionValueIsNotNull(string1, "(this as java.lang.String).toLowerCase()");
      string = string1;
      switch (string) {
         case "strengthcheck":
            {
               {}

               List list10 = list;
               int r = 0;
               if (list10.size() > 1) {
                  List list18 = list10;
                  boolean bl11 = false;
                  Comparator comparator8 = new KillAura$updateTarget$Recovered8();
                  CollectionsKt.sortWith(list18, comparator8);
               }

               {}
            }
            break;
         case "health":
            {
               {}

               List list9 = list;
               int q = 0;
               if (list9.size() > 1) {
                  List list17 = list9;
                  boolean bl10 = false;
                  Comparator comparator7 = new KillAura$updateTarget$Recovered7();
                  CollectionsKt.sortWith(list17, comparator7);
               }

               {}
            }
            break;
         case "direction":
            {
               {}

               List list8 = list;
               int p = 0;
               if (list8.size() > 1) {
                  List list16 = list8;
                  boolean bl9 = false;
                  Comparator comparator6 = new KillAura$updateTarget$Recovered11();
                  CollectionsKt.sortWith(list16, comparator6);
               }

               {}
            }
            break;
         case "regenamplifier":
            {
               {}

               List list7 = list;
               int o = 0;
               if (list7.size() > 1) {
                  List list15 = list7;
                  boolean bl8 = false;
                  Comparator comparator5 = new KillAura$updateTarget$Recovered1();
                  CollectionsKt.sortWith(list15, comparator5);
               }

               {}
            }
            break;
         case "fov":
            {
               {}

               List list6 = list;
               int n = 0;
               if (list6.size() > 1) {
                  List list14 = list6;
                  boolean bl7 = false;
                  Comparator comparator4 = new KillAura$updateTarget$Recovered4();
                  CollectionsKt.sortWith(list14, comparator4);
               }

               {}
            }
            break;
         case "armor":
            {
               {}

               List list5 = list;
               int m = 0;
               if (list5.size() > 1) {
                  List list13 = list5;
                  boolean bl6 = false;
                  Comparator comparator3 = new KillAura$updateTarget$Recovered6();
                  CollectionsKt.sortWith(list13, comparator3);
               }

               {}
            }
            break;
         case "hurtresistanttime":
            {
               {}

               List list4 = list;
               int l = 0;
               if (list4.size() > 1) {
                  List list12 = list4;
                  boolean bl5 = false;
                  Comparator comparator2 = new KillAura$updateTarget$Recovered9();
                  CollectionsKt.sortWith(list12, comparator2);
               }

               {}
            }
            break;
         case "distance":
            {
               {}

               List list3 = list;
               int k = 0;
               if (list3.size() > 1) {
                  List list11 = list3;
                  boolean bl4 = false;
                  Comparator comparator1 = new KillAura$updateTarget$Recovered5(iEntityPlayerSP);
                  CollectionsKt.sortWith(list11, comparator1);
               }

               {}
            }
            break;
         case "livingtime":
            {
               {}

               List list2 = list;
               int j = 0;
               if (list2.size() > 1) {
                  List list1 = list2;
                  boolean bl3 = false;
                  Comparator comparator = new KillAura$updateTarget$Recovered2();
                  CollectionsKt.sortWith(list1, comparator);
               }

               {}
            }
      }

      for (IEntityLivingBase iEntityLivingBase : (List<IEntityLivingBase>)list) {
         if (this.updateRotations(iEntityLivingBase)) {
            this.target = iEntityLivingBase;
            return;
         }

         {}

         {}
      }

      Collection collection = this.prevTargetEntities;
      bl2 = false;
      boolean bl12;
      if (!collection.isEmpty()) {
         bl12 = true;
         {}
      } else {
         bl12 = false;
      }

      if (bl12) {
         this.prevTargetEntities.clear();
         this.updateTarget();
      }
   }

   public final boolean isEnemy(IEntity var1) {
      if (!MinecraftInstance.classProvider.isEntityLivingBase(var1)
         || var1 == null
         || !EntityUtils.targetDead && !this.isAlive(var1.asEntityLivingBase())
         || !(Intrinsics.areEqual(var1, MinecraftInstance.mc.getThePlayer()) ^ true)) {
         return false;
      }

      if (!EntityUtils.targetInvisible && var1.isInvisible()) {
         return false;
      }

      if (EntityUtils.targetPlayer && MinecraftInstance.classProvider.isEntityPlayer(var1)) {
         IEntityPlayer iEntityPlayer = var1.asEntityPlayer();
         if (iEntityPlayer.isSpectator() || AntiBot.isBot(iEntityPlayer)) {
            return false;
         }

         if (PlayerExtensionKt.isClientFriend(iEntityPlayer) && !LiquidBounce.INSTANCE.getModuleManager().get(NoFriends.class).getState()) {
            return false;
         }

         Module module = LiquidBounce.INSTANCE.getModuleManager().get(Teams.class);
         if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.misc.Teams");
         }

         Teams teams = (Teams)module;
         boolean bl;
         if (teams.getState() && teams.isInYourTeam(var1.asEntityLivingBase())) {
            bl = false;
         } else {
            bl = true;
            {}
         }

         return bl;
      } else {
         boolean bl1;
         if (EntityUtils.targetMobs && PlayerExtensionKt.isMob(var1) || EntityUtils.targetAnimals && PlayerExtensionKt.isAnimal(var1)) {
            bl1 = true;
            {}
         } else {
            bl1 = false;
         }

         return bl1;
      }
   }

   public final void attackEntity(IEntityLivingBase var1) {
      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      IEntityPlayerSP iEntityPlayerSP = iEntityPlayerSP1;
      if (!StringsKt.equals((String)this.autoBlockPacketValue.get(), "Vanilla", true)) {
         iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         if (iEntityPlayerSP1.isBlocking() || this.blockingStatus) {
            MinecraftInstance.mc
               .getNetHandler()
               .addToSendQueue(
                  MinecraftInstance.classProvider
                     .createCPacketPlayerDigging(
                        ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                        WBlockPos.Companion.getORIGIN(),
                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)
                     )
               );
            if ((Boolean)this.afterAttackValue.get()) {
               this.blockingStatus = false;
            }
         }
      }

      LiquidBounce.INSTANCE.getEventManager().callEvent(new AttackEvent(var1));
      if ((Boolean)this.swingValue.get()) {
      }

      MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(var1, ICPacketUseEntity.WAction.ATTACK));
      if ((Boolean)this.swingValue.get()) {
         iEntityPlayerSP.swingItem();
      }

      if ((Boolean)this.keepSprintValue.get()) {
         if (LkdgGGvHTKLhyHEB(iEntityPlayerSP.getFallDistance(), 0.0F) > 0
            && !iEntityPlayerSP.getOnGround()
            && !iEntityPlayerSP.isOnLadder()
            && !iEntityPlayerSP.isInWater()
            && !iEntityPlayerSP.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.BLINDNESS))
            && !iEntityPlayerSP.isRiding()) {
            iEntityPlayerSP.onCriticalHit(var1);
         }

         if (LkdgGGvHTKLhyHEB(MinecraftInstance.functions.getModifierForCreature(iEntityPlayerSP.getHeldItem(), var1.getCreatureAttribute()), 0.0F) > 0) {
            iEntityPlayerSP.onEnchantmentCritical(var1);
            {}
         }
      } else if (MinecraftInstance.mc.getPlayerController().getCurrentGameType() != IWorldSettings.WGameType.SPECTATOR) {
         iEntityPlayerSP.attackTargetEntityWithCurrentItem(var1);
      }

      Module module = LiquidBounce.INSTANCE.getModuleManager().get(Criticals.class);
      if (module == null) {
         throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.Criticals");
      }

      Criticals criticals = (Criticals)module;
      int i = 0;
      byte b = 2;

      while (i <= b) {
         if (LkdgGGvHTKLhyHEB(iEntityPlayerSP.getFallDistance(), 0.0F) > 0
               && !iEntityPlayerSP.getOnGround()
               && !iEntityPlayerSP.isOnLadder()
               && !iEntityPlayerSP.isInWater()
               && !iEntityPlayerSP.isPotionActive(MinecraftInstance.classProvider.getPotionEnum(PotionType.BLINDNESS))
               && iEntityPlayerSP.getRidingEntity() == null
            || criticals.getState()
               && criticals.getMsTimer().hasTimePassed(((Number)criticals.getDelayValue().get()).intValue())
               && !iEntityPlayerSP.isInWater()
               && !iEntityPlayerSP.isInLava()
               && !iEntityPlayerSP.isInWeb()) {
            if (this.target == null) {
               Intrinsics.throwNpe();
            }

            iEntityPlayerSP.onCriticalHit(this.target);
         }

         IExtractedFunctions iExtractedFunctions = MinecraftInstance.functions;
         IItemStack iItemStack = iEntityPlayerSP.getHeldItem();
         if (this.target == null) {
            Intrinsics.throwNpe();
         }

         if (LkdgGGvHTKLhyHEB(iExtractedFunctions.getModifierForCreature(iItemStack, this.target.getCreatureAttribute()), 0.0F) > 0
            || (Boolean)this.fakeSharpValue.get()) {
            if (this.target == null) {
               Intrinsics.throwNpe();
            }

            iEntityPlayerSP.onEnchantmentCritical(this.target);
         }

         i++;
         {}
      }

      iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      if (iEntityPlayerSP1.isBlocking() || !StringsKt.equals((String)this.autoBlockValue.get(), "off", true) && this.canBlock()) {
         if ((Boolean)this.delayedBlockValue.get()) {
            return;
         }

         if (((Number)this.blockRate.get()).intValue() <= 0 || new Random().nextInt(100) > ((Number)this.blockRate.get()).intValue()) {
            return;
         }

         this.startBlocking(var1, (Boolean)this.interactAutoBlockValue.get());
      }

      iEntityPlayerSP.resetCooldown();
      if (-(248 ^ 171 ^ 8 ^ 95) < 0) {
         ;
      }
   }

   public final boolean updateRotations(IEntity var1) {
      IAxisAlignedBB iAxisAlignedBB = var1.getEntityBoundingBox();
      if (StringsKt.equals((String)this.rotations.get(), "test1", true)) {
         if (DmxncZXebfWliA(((Number)this.maxTurnSpeed.get()).floatValue(), 0.0F) <= 0) {
            return true;
         }

         if ((Boolean)this.predictValue.get()) {
            iAxisAlignedBB = iAxisAlignedBB.offset(
               (var1.getPosX() - var1.getPrevPosX())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosY() - var1.getPrevPosY())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosZ() - var1.getPrevPosZ())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue())
            );
         }

         boolean bl3;
         if ((Boolean)this.outborderValue.get() && !this.attackTimer.hasTimePassed(this.attackDelay / 2)) {
            bl3 = true;
            {}
         } else {
            bl3 = false;
         }

         boolean bl7 = (Boolean)this.randomCenterValue.get();
         boolean bl12 = (Boolean)this.predictValue.get();
         IEntityPlayerSP iEntityPlayerSP10 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP10 == null) {
            Intrinsics.throwNpe();
         }

         boolean bl18;
         if (VEKKUNESEdrqvPfF(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP10, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue()) < 0
            )
          {
            bl18 = true;
            {}
         } else {
            bl18 = false;
         }

         VecRotation vecRotation8 = RotationUtils.searchCenter(iAxisAlignedBB, (boolean)bl3, bl7, bl12, bl18, this.getMaxRange());
         if (vecRotation8 != null) {
            {}

            VecRotation vecRotation4 = vecRotation8;
            WVec3 wVec33 = vecRotation4.component1();
            Rotation rotation6 = vecRotation4.component2();
            Rotation rotation16 = RotationUtils.limitAngleChange(
               RotationUtils.serverRotation,
               RotationUtils.getNCPRotations(RotationUtils.getCenter(var1.getEntityBoundingBox()), false),
               (float)(
                  Math.random() * (((Number)this.maxTurnSpeed.get()).floatValue() - ((Number)this.minTurnSpeed.get()).floatValue())
                     + ((Number)this.minTurnSpeed.get()).doubleValue()
               )
            );
            Intrinsics.checkExpressionValueIsNotNull(rotation16, "RotationUtils.limitAngle…rnSpeed.get()).toFloat())");
            Rotation rotation10 = rotation16;
            if ((Boolean)this.silentRotationValue.get()) {
               int recoveryRotationKeepTicks1;
               if ((Boolean)this.aacValue.get()) {
                  recoveryRotationKeepTicks1 = 15;
                  {}
               } else {
                  recoveryRotationKeepTicks1 = 0;
               }

               RotationUtils.setTargetRotation(rotation10, recoveryRotationKeepTicks1);
               {}
            } else {
               IEntityPlayerSP iEntityPlayerSP5 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP5 == null) {
                  Intrinsics.throwNpe();
               }

               rotation10.toPlayer(iEntityPlayerSP5);
            }

            return true;
         } else {
            return false;
         }
      } else if (StringsKt.equals((String)this.rotations.get(), "test2", true)) {
         if (DmxncZXebfWliA(((Number)this.maxTurnSpeed.get()).floatValue(), 0.0F) <= 0) {
            return true;
         }

         if ((Boolean)this.predictValue.get()) {
            iAxisAlignedBB = iAxisAlignedBB.offset(
               (var1.getPosX() - var1.getPrevPosX())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosY() - var1.getPrevPosY())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosZ() - var1.getPrevPosZ())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue())
            );
         }

         boolean bl2;
         if ((Boolean)this.outborderValue.get() && !this.attackTimer.hasTimePassed(this.attackDelay / 2)) {
            bl2 = true;
            {}
         } else {
            bl2 = false;
         }

         boolean bl6 = (Boolean)this.randomCenterValue.get();
         boolean bl11 = (Boolean)this.predictValue.get();
         IEntityPlayerSP iEntityPlayerSP9 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP9 == null) {
            Intrinsics.throwNpe();
         }

         boolean bl17;
         if (VEKKUNESEdrqvPfF(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP9, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue()) < 0) {
            bl17 = true;
            {}
         } else {
            bl17 = false;
         }

         VecRotation vecRotation7 = RotationUtils.searchCenter(iAxisAlignedBB, (boolean)bl2, bl6, bl11, bl17, this.getMaxRange());
         if (vecRotation7 != null) {
            {}

            VecRotation vecRotation3 = vecRotation7;
            WVec3 wVec32 = vecRotation3.component1();
            Rotation rotation5 = vecRotation3.component2();
            Rotation rotation15 = RotationUtils.limitAngleChange(
               RotationUtils.serverRotation,
               RotationUtils.toRotation(RotationUtils.getCenter(var1.getEntityBoundingBox()), false),
               (float)(
                  Math.random() * (((Number)this.maxTurnSpeed.get()).floatValue() - ((Number)this.minTurnSpeed.get()).floatValue())
                     + ((Number)this.minTurnSpeed.get()).doubleValue()
               )
            );
            Intrinsics.checkExpressionValueIsNotNull(rotation15, "RotationUtils.limitAngle…rnSpeed.get()).toFloat())");
            Rotation rotation9 = rotation15;
            if ((Boolean)this.silentRotationValue.get()) {
               int recoveryRotationKeepTicks2;
               if ((Boolean)this.aacValue.get()) {
                  recoveryRotationKeepTicks2 = 15;
                  {}
               } else {
                  recoveryRotationKeepTicks2 = 0;
               }

               RotationUtils.setTargetRotation(rotation9, recoveryRotationKeepTicks2);
               {}
            } else {
               IEntityPlayerSP iEntityPlayerSP4 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP4 == null) {
                  Intrinsics.throwNpe();
               }

               rotation9.toPlayer(iEntityPlayerSP4);
            }

            return true;
         } else {
            return false;
         }
      } else if (StringsKt.equals((String)this.rotations.get(), "HytRotation", true)) {
         if ((Boolean)this.predictValue.get()) {
            iAxisAlignedBB = iAxisAlignedBB.offset(
               (var1.getPosX() - var1.getPrevPosX())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosY() - var1.getPrevPosY())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosZ() - var1.getPrevPosZ())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue())
            );
         }

         boolean bl1;
         if ((Boolean)this.outborderValue.get() && !this.attackTimer.hasTimePassed(this.attackDelay / 2)) {
            bl1 = true;
            {}
         } else {
            bl1 = false;
         }

         boolean bl5 = (Boolean)this.randomCenterValue.get();
         boolean bl10 = (Boolean)this.predictValue.get();
         IEntityPlayerSP iEntityPlayerSP8 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP8 == null) {
            Intrinsics.throwNpe();
         }

         boolean bl16;
         if (VEKKUNESEdrqvPfF(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP8, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue()) < 0) {
            bl16 = true;
            {}
         } else {
            bl16 = false;
         }

         VecRotation vecRotation6 = RotationUtils.lockView(iAxisAlignedBB, (boolean)bl1, bl5, bl10, bl16, this.getMaxRange());
         if (vecRotation6 != null) {
            {}

            VecRotation vecRotation1 = vecRotation6;
            Rotation rotation2 = vecRotation1.component2();
            Rotation rotation14 = RotationUtils.limitAngleChange(
               RotationUtils.serverRotation,
               rotation2,
               (float)(
                  Math.random() * (((Number)this.maxTurnSpeed.get()).floatValue() - ((Number)this.minTurnSpeed.get()).floatValue())
                     + ((Number)this.minTurnSpeed.get()).doubleValue()
               )
            );
            Intrinsics.checkExpressionValueIsNotNull(rotation14, "RotationUtils.limitAngle…rnSpeed.get()).toFloat())");
            Rotation rotation4 = rotation14;
            if ((Boolean)this.silentRotationValue.get()) {
               int rotationTicks;
               if ((Boolean)this.aacValue.get()) {
                  rotationTicks = 15;
                  {}
               } else {
                  rotationTicks = 0;
               }

               RotationUtils.setTargetRotation(rotation4, rotationTicks);
               {}
            } else {
               IEntityPlayerSP iEntityPlayerSP3 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP3 == null) {
                  Intrinsics.throwNpe();
               }

               rotation4.toPlayer(iEntityPlayerSP3);
            }

            return true;
         } else {
            return false;
         }
      } else if (StringsKt.equals((String)this.rotations.get(), "New", true)) {
         if (DmxncZXebfWliA(((Number)this.maxTurnSpeed.get()).floatValue(), 0.0F) <= 0) {
            return true;
         }

         if ((Boolean)this.predictValue.get()) {
            iAxisAlignedBB = iAxisAlignedBB.offset(
               (var1.getPosX() - var1.getPrevPosX())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosY() - var1.getPrevPosY())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosZ() - var1.getPrevPosZ())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue())
            );
         }

         boolean bl;
         if ((Boolean)this.outborderValue.get() && !this.attackTimer.hasTimePassed(this.attackDelay / 2)) {
            bl = true;
            {}
         } else {
            bl = false;
         }

         boolean bl4 = (Boolean)this.randomCenterValue.get();
         boolean bl9 = (Boolean)this.predictValue.get();
         IEntityPlayerSP iEntityPlayerSP7 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP7 == null) {
            Intrinsics.throwNpe();
         }

         boolean bl15;
         if (VEKKUNESEdrqvPfF(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP7, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue()) < 0) {
            bl15 = true;
            {}
         } else {
            bl15 = false;
         }

         VecRotation vecRotation5 = RotationUtils.searchCenter(iAxisAlignedBB, (boolean)bl, bl4, bl9, bl15, this.getMaxRange());
         if (vecRotation5 != null) {
            {}

            VecRotation vecRotation2 = vecRotation5;
            WVec3 wVec31 = vecRotation2.component1();
            Rotation rotation3 = vecRotation2.component2();
            Rotation rotation13 = RotationUtils.limitAngleChange(
               RotationUtils.serverRotation,
               RotationUtils.getNewRotations(RotationUtils.getCenter(var1.getEntityBoundingBox()), false),
               (float)(
                  Math.random() * (((Number)this.maxTurnSpeed.get()).floatValue() - ((Number)this.minTurnSpeed.get()).floatValue())
                     + ((Number)this.minTurnSpeed.get()).doubleValue()
               )
            );
            Intrinsics.checkExpressionValueIsNotNull(rotation13, "RotationUtils.limitAngle…rnSpeed.get()).toFloat())");
            Rotation rotation8 = rotation13;
            if ((Boolean)this.silentRotationValue.get()) {
               int recoveryRotationKeepTicks3;
               if ((Boolean)this.aacValue.get()) {
                  recoveryRotationKeepTicks3 = 15;
                  {}
               } else {
                  recoveryRotationKeepTicks3 = 0;
               }

               RotationUtils.setTargetRotation(rotation8, recoveryRotationKeepTicks3);
               {}
            } else {
               IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               rotation8.toPlayer(iEntityPlayerSP2);
            }

            return true;
         } else {
            return false;
         }
      } else if (!StringsKt.equals((String)this.rotations.get(), "LiquidBounce", true)) {
         if (StringsKt.equals((String)this.rotations.get(), "BackTrack", true)) {
            if ((Boolean)this.predictValue.get()) {
               iAxisAlignedBB = iAxisAlignedBB.offset(
                  (var1.getPosX() - var1.getPrevPosX())
                     * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
                  (var1.getPosY() - var1.getPrevPosY())
                     * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
                  (var1.getPosZ() - var1.getPrevPosZ())
                     * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue())
               );
            }

            Rotation rotation12 = RotationUtils.serverRotation;
            WVec3 wVec34 = RotationUtils.getCenter(var1.getEntityBoundingBox());
            boolean bl8 = (Boolean)this.predictValue.get();
            IEntityPlayerSP iEntityPlayerSP6 = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP6 == null) {
               Intrinsics.throwNpe();
            }

            boolean bl14;
            if (VEKKUNESEdrqvPfF(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP6, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue())
               < 0) {
               bl14 = true;
               {}
            } else {
               bl14 = false;
            }

            rotation12 = RotationUtils.limitAngleChange(
               rotation12,
               RotationUtils.OtherRotation(iAxisAlignedBB, wVec34, bl8, bl14, this.getMaxRange()),
               (float)(
                  Math.random() * (((Number)this.maxTurnSpeed.get()).floatValue() - ((Number)this.minTurnSpeed.get()).floatValue())
                     + ((Number)this.minTurnSpeed.get()).doubleValue()
               )
            );
            Intrinsics.checkExpressionValueIsNotNull(rotation12, "RotationUtils.limitAngle…rnSpeed.get()).toFloat())");
            Rotation rotation1 = rotation12;
            if (!(Boolean)this.silentRotationValue.get()) {
               IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               rotation1.toPlayer(iEntityPlayerSP1);
               return true;
            }

            byte b;
            if ((Boolean)this.aacValue.get()) {
               b = 15;
               {}
            } else {
               b = 0;
            }

            RotationUtils.setTargetRotation(rotation1, b);
            {}
         }

         return true;
      } else {
         if (DmxncZXebfWliA(((Number)this.maxTurnSpeed.get()).floatValue(), 0.0F) <= 0) {
            return true;
         }

         if ((Boolean)this.predictValue.get()) {
            iAxisAlignedBB = iAxisAlignedBB.offset(
               (var1.getPosX() - var1.getPrevPosX())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosY() - var1.getPrevPosY())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue()),
               (var1.getPosZ() - var1.getPrevPosZ())
                  * RandomUtils.INSTANCE.nextFloat(((Number)this.minPredictSize.get()).floatValue(), ((Number)this.maxPredictSize.get()).floatValue())
            );
         }

         boolean bl19;
         if ((Boolean)this.outborderValue.get() && !this.attackTimer.hasTimePassed(this.attackDelay / 2)) {
            bl19 = true;
            {}
         } else {
            bl19 = false;
         }

         boolean bl20 = (Boolean)this.randomCenterValue.get();
         boolean bl21 = (Boolean)this.predictValue.get();
         IEntityPlayerSP iEntityPlayerSP11 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP11 == null) {
            Intrinsics.throwNpe();
         }

         boolean bl13;
         if (VEKKUNESEdrqvPfF(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP11, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue()) < 0
            )
          {
            bl13 = true;
            {}
         } else {
            bl13 = false;
         }

         VecRotation vecRotation9 = RotationUtils.searchCenter(iAxisAlignedBB, (boolean)bl19, bl20, bl21, bl13, this.getMaxRange());
         if (vecRotation9 != null) {
            {}

            VecRotation vecRotation = vecRotation9;
            WVec3 wVec3 = vecRotation.component1();
            Rotation rotation = vecRotation.component2();
            Rotation rotation11 = RotationUtils.limitAngleChange(
               RotationUtils.serverRotation,
               rotation,
               (float)(
                  Math.random() * (((Number)this.maxTurnSpeed.get()).floatValue() - ((Number)this.minTurnSpeed.get()).floatValue())
                     + ((Number)this.minTurnSpeed.get()).doubleValue()
               )
            );
            Intrinsics.checkExpressionValueIsNotNull(rotation11, "RotationUtils.limitAngle…rnSpeed.get()).toFloat())");
            Rotation rotation7 = rotation11;
            if ((Boolean)this.silentRotationValue.get()) {
               int recoveryRotationKeepTicks4;
               if ((Boolean)this.aacValue.get()) {
                  recoveryRotationKeepTicks4 = 15;
                  {}
               } else {
                  recoveryRotationKeepTicks4 = 0;
               }

               RotationUtils.setTargetRotation(rotation7, recoveryRotationKeepTicks4);
               {}
            } else {
               IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP == null) {
                  Intrinsics.throwNpe();
               }

               rotation7.toPlayer(iEntityPlayerSP);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public final void updateHitable() {
      if ((Boolean)this.hitableValue.get()) {
         this.hitable = true;
      } else if (ymTjIPCvEuEAIwM(((Number)this.maxTurnSpeed.get()).floatValue(), 0.0F) <= 0) {
         this.hitable = true;
      } else {
         double e = this.getMaxRange();
         IEntity iEntity1 = MinecraftInstance.mc.getThePlayer();
         if (iEntity1 == null) {
            Intrinsics.throwNpe();
         }

         iEntity1 = iEntity1;
         if (this.target == null) {
            Intrinsics.throwNpe();
         }

         double f = PlayerExtensionKt.getDistanceToEntityBox(iEntity1, this.target);
         boolean bl = false;
         double d = Math.min(e, f) + 1;
         if ((Boolean)this.raycastValue.get()) {
            IEntity iEntity = RaycastUtils.raycastEntity(
               d,
               new RaycastUtils.EntityFilter() {
                  @Override
                  public boolean canRaycast(@Nullable IEntity var1) {
                     if (!(Boolean)KillAura.this.livingRaycastValue.get()
                        || MinecraftInstance.classProvider.isEntityLivingBase(var1) && !MinecraftInstance.classProvider.isEntityArmorStand(var1)) {
                        if (!KillAura.this.isEnemy(var1) && !(Boolean)KillAura.this.raycastIgnoredValue.get()) {
                           if (!(Boolean)KillAura.this.aacValue.get()) {
                              return false;
                           }

                           IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                           if (iWorldClient == null) {
                              Intrinsics.throwNpe();
                           }

                           if (var1 == null) {
                              Intrinsics.throwNpe();
                           }

                           Collection collection = iWorldClient.getEntitiesWithinAABBExcludingEntity(var1, var1.getEntityBoundingBox());
                           boolean bl2 = false;
                           boolean bl3;
                           if (!collection.isEmpty()) {
                              bl3 = true;
                              {}
                           } else {
                              bl3 = false;
                           }

                           if (!bl3) {
                              return false;
                           }
                        }

                        return -" ".length() != -" ".length() ? (true ^ true) & (true ^ true ^ true) : true;
                     } else {
                        return false;
                     }
                  }
               }
            );
            if ((Boolean)this.raycastValue.get()
               && iEntity != null
               && MinecraftInstance.classProvider.isEntityLivingBase(iEntity)
               && (
                  LiquidBounce.INSTANCE.getModuleManager().get(NoFriends.class).getState()
                     || !MinecraftInstance.classProvider.isEntityPlayer(iEntity)
                     || !PlayerExtensionKt.isClientFriend(iEntity.asEntityPlayer())
               )) {
               this.currentTarget = iEntity.asEntityLivingBase();
            }

            boolean bl1;
            if (EOBgCbaZuwR(((Number)this.maxTurnSpeed.get()).floatValue(), 0.0F) > 0) {
               bl1 = Intrinsics.areEqual(this.currentTarget, iEntity);
               {}
            } else {
               bl1 = true;
            }

            this.hitable = bl1;
            {}
         } else {
            this.hitable = RotationUtils.isFaced(this.currentTarget, d);
         }
      }
   }

   public final void startBlocking(IEntity var1, boolean var2) {
        try {
      if (LiquidBounce.INSTANCE.getModuleManager().get(Animations.class).getState()) {
         if (this.autoBlockValue.equals("Range")) {
            IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
            if (iEntityPlayerSP == null) {
               Intrinsics.throwNpe();
            }

            if (tllDsnsCtRKCzgRgfKv(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, var1), ((Number)this.BlockRangeValue.get()).doubleValue()) > 0) {
               return;
            }
         }

         if (this.blockingStatus) {
            return;
         }

         if (var2) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(var1, var1.getPositionVector()));
            MinecraftInstance.mc
               .getNetHandler()
               .addToSendQueue(MinecraftInstance.classProvider.createCPacketUseEntity(var1, ICPacketUseEntity.WAction.INTERACT));
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "UseItem", true)) {
            KeyBinding.func_74510_a(MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().getKeyCode(), true);
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "GameSettings", true)) {
            MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().setPressed(true);
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "Mouse", true)) {
            new Robot().mousePress(4096);
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "Vanilla", true)) {
            if (StringsKt.equals((String)this.vanillamode.get(), "TryUseItem", true)) {
               MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketTryUseItem(WEnumHand.MAIN_HAND));
               MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketTryUseItem(WEnumHand.OFF_HAND));
            }

            if (StringsKt.equals((String)this.vanillamode.get(), "UseItem", true)) {
               IINetHandlerPlayClient iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
               IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               IItemStack iItemStack = iEntityPlayerSP1.getInventory().getCurrentItemInHand();
               WEnumHand wEnumHand = WEnumHand.MAIN_HAND;
               IINetHandlerPlayClient iINetHandlerPlayClient = iINetHandlerPlayClient1;
               int i = 0;
               IPacket iPacket = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
               iINetHandlerPlayClient.addToSendQueue(iPacket);
               iINetHandlerPlayClient1 = MinecraftInstance.mc.getNetHandler();
               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               iItemStack = iEntityPlayerSP1.getInventory().getCurrentItemInHand();
               wEnumHand = WEnumHand.OFF_HAND;
               iINetHandlerPlayClient = iINetHandlerPlayClient1;
               i = 0;
               iPacket = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
               iINetHandlerPlayClient.addToSendQueue(iPacket);
            }

            if (StringsKt.equals((String)this.vanillamode.get(), "OldC08", true)) {
               IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
               IClassProvider iClassProvider = MinecraftInstance.classProvider;
               WBlockPos wBlockPos = new WBlockPos(-0.5534147541, -0.5534147541, -0.5534147541);
               IEntityPlayerSP iEntityPlayerSP2 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP2 == null) {
                  Intrinsics.throwNpe();
               }

               iINetHandlerPlayClient2.addToSendQueue(
                  iClassProvider.createCPacketPlayerBlockPlacement(wBlockPos, 255, iEntityPlayerSP2.getInventory().getCurrentItemInHand(), 0.0F, 0.0F, 0.0F)
               );
            }
         }

         if (StringsKt.equals((String)this.vanillamode.get(), "CPacketPlayerBlockPlacement", true)) {
            Minecraft minecraft = MinecraftInstance.mc2;
            Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "mc2");
            NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
            if (netHandlerPlayClient == null) {
               Intrinsics.throwNpe();
            }

            netHandlerPlayClient.func_147297_a(
               new CPacketPlayerTryUseItemOnBlock(
                  new BlockPos(-0.5534147541, -0.5534147541, -0.5534147541), EnumFacing.WEST, EnumHand.OFF_HAND, 0.0F, 0.0F, 0.0F
               )
            );
            minecraft = MinecraftInstance.mc2;
            Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "mc2");
            NetHandlerPlayClient netHandlerPlayClient1 = minecraft.func_147114_u();
            if (netHandlerPlayClient1 == null) {
               Intrinsics.throwNpe();
            }

            netHandlerPlayClient1.func_147297_a(
               new CPacketPlayerTryUseItemOnBlock(
                  new BlockPos(-0.5534147541, -0.5534147541, -0.5534147541), EnumFacing.WEST, EnumHand.MAIN_HAND, 0.0F, 0.0F, 0.0F
               )
            );
         }
      }

      this.blockingStatus = true;
   
        } catch (Throwable recoveryFailure) {
            throw KillAura.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

   public final void stopBlocking() {
        try {
      if (this.blockingStatus) {
         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "Vanilla", true)) {
            IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
            IClassProvider iClassProvider = MinecraftInstance.classProvider;
            ICPacketPlayerDigging.WAction wAction = ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM;
            WBlockPos wBlockPos;
            if (PlayerUtil.isMoving()) {
               wBlockPos = new WBlockPos(-1, -1, -1);
               {}
            } else {
               wBlockPos = WBlockPos.Companion.getORIGIN();
            }

            iINetHandlerPlayClient.addToSendQueue(
               iClassProvider.createCPacketPlayerDigging(wAction, wBlockPos, MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN))
            );
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "UseItem", true)) {
            KeyBinding.func_74510_a(MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().getKeyCode(), false);
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "GameSettings", true)) {
            MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().setPressed(false);
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "Mouse", true)) {
            new Robot().mouseRelease(4096);
         }

         if (StringsKt.equals((String)this.autoBlockPacketValue.get(), "Vanilla", true)) {
            MinecraftInstance.mc
               .getNetHandler()
               .addToSendQueue(
                  MinecraftInstance.classProvider
                     .createCPacketPlayerDigging(
                        ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                        WBlockPos.Companion.getORIGIN(),
                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)
                     )
               );
         }

         this.blockingStatus = false;
      }
   
        } catch (Throwable recoveryFailure) {
            throw KillAura.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

   public final boolean getCancelRun() {
      int i = 0;
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      if (!iEntityPlayerSP.isSpectator()) {
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         if (access$isAlive(this, iEntityPlayerSP1)) {
            if ((Boolean)access$getBlinkCheck$p(this).get()) {
               Module module = LiquidBounce.INSTANCE.getModuleManager().get(Blink.class);
               if (module == null) {
                  Intrinsics.throwNpe();
               }

               if (module.getState()) {
                  return (boolean)(null != null ? (64 + 168 - -3 + 0 ^ 53 + 25 - 20 + 111) & (64 + 109 - 59 + 89 ^ 15 + 70 - 25 + 77 ^ -" ".length()) : true);
               }
            }

            if ((Boolean)access$getNoScaffValue$p(this).get()) {
               Module module1 = LiquidBounce.INSTANCE.getModuleManager().get(Scaffold.class);
               if (module1 == null) {
                  Intrinsics.throwNpe();
               }

               if (module1.getState()) {
                  return (boolean)(null != null ? (64 + 168 - -3 + 0 ^ 53 + 25 - 20 + 111) & (64 + 109 - 59 + 89 ^ 15 + 70 - 25 + 77 ^ -" ".length()) : true);
               }
            }

            if (!LiquidBounce.INSTANCE.getModuleManager().get(Blink.class).getState()
               && !LiquidBounce.INSTANCE.getModuleManager().get(FreeCam.class).getState()) {
               return false;
            }
         }
      }

      return (boolean)(null != null ? (64 + 168 - -3 + 0 ^ 53 + 25 - 20 + 111) & (64 + 109 - 59 + 89 ^ 15 + 70 - 25 + 77 ^ -" ".length()) : true);
   }

   public final boolean isAlive(IEntityLivingBase var1) {
      boolean bl;
      if (var1.isEntityAlive() && QZRGYwapPVVkln(var1.getHealth(), 0) > 0 || (Boolean)this.aacValue.get() && var1.getHurtTime() > 5) {
         bl = true;
         {}
      } else {
         bl = false;
      }

      return bl;
   }

   public final boolean canBlock() {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      if (iEntityPlayerSP.getHeldItem() != null) {
         IClassProvider iClassProvider = MinecraftInstance.classProvider;
         IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
         if (iEntityPlayerSP1 == null) {
            Intrinsics.throwNpe();
         }

         IItemStack iItemStack = iEntityPlayerSP1.getHeldItem();
         if (iItemStack == null) {
            Intrinsics.throwNpe();
         }

         if (iClassProvider.isItemSword(iItemStack.getItem())) {
            if ((Boolean)this.autoBlockFacing.get()) {
               if (this.target == null) {
                  Intrinsics.throwNpe();
               }

               IEntity iEntity = this.target;
               iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
               if (iEntityPlayerSP1 == null) {
                  Intrinsics.throwNpe();
               }

               if (bvsxSkoRtxKHebOx(PlayerExtensionKt.getDistanceToEntityBox(iEntity, iEntityPlayerSP1), this.getMaxRange()) < 0) {
                  if (this.target == null) {
                     Intrinsics.throwNpe();
                  }

                  IMovingObjectPosition iMovingObjectPosition = this.target.rayTrace(this.getMaxRange(), 1.0F);
                  if (iMovingObjectPosition == null) {
                     Intrinsics.throwNpe();
                  }

                  boolean bl;
                  if (iMovingObjectPosition.getTypeOfHit() != IMovingObjectPosition.WMovingObjectType.MISS) {
                     bl = true;
                     {}
                  } else {
                     bl = false;
                     {}
                  }

                  return bl;
               }
            }

            {}

            return true;
         }
      }

      return false;
   }

   public final float getMaxRange() {
      float f = ((Number)this.rangeValue.get()).floatValue();
      float g = ((Number)this.throughWallsRangeValue.get()).floatValue();
      boolean bl = false;
      return Math.max(f, g);
   }

   public final float getRange(IEntity var1) {
      IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP == null) {
         Intrinsics.throwNpe();
      }

      float f;
      if (DdIirNOGxQTHC(PlayerExtensionKt.getDistanceToEntityBox(iEntityPlayerSP, var1), ((Number)this.throughWallsRangeValue.get()).doubleValue()) >= 0) {
         f = ((Number)this.rangeValue.get()).floatValue();
         {}
      } else {
         f = ((Number)this.rangeValue.get()).floatValue();
      }

      IEntityPlayerSP iEntityPlayerSP1 = MinecraftInstance.mc.getThePlayer();
      if (iEntityPlayerSP1 == null) {
         Intrinsics.throwNpe();
      }

      float g;
      if (iEntityPlayerSP1.getSprinting()) {
         g = ((Number)this.rangeSprintReducementValue.get()).floatValue();
         {}
      } else {
         g = 0.0F;
      }

      return f - g;
   }

   @NotNull
   @Override
   public String getTag() {
      return (String)this.targetModeValue.get();
   }

   public final boolean isBlockingChestAura() {
      boolean bl;
      if (this.getState() && this.target != null) {
         bl = true;
         {}
      } else {
         bl = false;
      }

      return bl;
   }

   public KillAura() {
      KillAura killAura = this;
      boolean bl = false;
      List list = new ArrayList();
      this.prevTargetEntities = list;
      this.direction = 1.0;
      this.lastMS = System.currentTimeMillis();
      this.attackTimer = new MSTimer();
      this.markTimer = new MSTimer();
      this.containerOpen = -1L;
      this.displayText = "";
      this.isUp = true;
   }

   public static final int getKillCounts() {
      return killCounts;
   }

   public static final void setKillCounts(int var0) {
      killCounts = var0;
   }

   private static int BtHESDIDnScd(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int LMWxnTrhuMPmmOycs(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int exQAEVBtOVAVepOEBdh(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int tSQRaREZJEPkfSHYpxB(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int sCdLhDKCNnTaeiTH(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int pBdWLTeHqWuigLKQwkd(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int FFCWHBTMPaqiqoUkI(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int qsnbPOvAOVYo(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int VNmwYXZdLBlPunTTLD(long var0, long var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int RrruHWtLVoOpttEKq(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int rgDRGvrGpqn(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int IHBQVazcoYXTPp(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int GpyVQZbVlDEKttSHRe(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int UxuSWHfRGHiqOujHd(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int tObbJajdHPnoITvzdx(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int lFOkJTAYvcnDY(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int NAMcIGMDKwlVvWq(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int LkdgGGvHTKLhyHEB(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int DmxncZXebfWliA(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int VEKKUNESEdrqvPfF(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int EOBgCbaZuwR(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int ymTjIPCvEuEAIwM(float var0, float var1) { return var0 < var1 ? -1 : (var0 == var1 ? 0 : 1); }

   private static int tllDsnsCtRKCzgRgfKv(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   private static int QZRGYwapPVVkln(float var0, float var1) { return var0 > var1 ? 1 : (var0 == var1 ? 0 : -1); }

   private static int bvsxSkoRtxKHebOx(double var0, double var2) { return var0 < var2 ? -1 : (var0 == var2 ? 0 : 1); }

   private static int DdIirNOGxQTHC(double var0, double var2) { return var0 > var2 ? 1 : (var0 == var2 ? 0 : -1); }

   @Metadata(
      mv = {1, 1, 16},
      bv = {1, 0, 3},
      k = 1,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n",
      d2 = {
            "Lnet/ccbluex/liquidbounce/features/module/modules/combat/KillAura$Companion;",
            "",
            "()V",
            "killCounts",
            "",
            "killCounts$annotations",
            "getKillCounts",
            "()I",
            "setKillCounts",
            "(I)V",
            "LiquidBounce"
      }
   )
   public static final class Companion {
      public final int getKillCounts() {
         return KillAura.killCounts;
      }

      public final void setKillCounts(int var1) {
         KillAura.killCounts = var1;
      }

      public Companion() {
      }
   
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { this(); }
}

    public static net.ccbluex.liquidbounce.value.BoolValue access$getBlinkCheck$p(net.ccbluex.liquidbounce.features.module.modules.combat.KillAura arg0) {
        return arg0.blinkCheck;
    }

    public static net.ccbluex.liquidbounce.value.BoolValue access$getNoScaffValue$p(net.ccbluex.liquidbounce.features.module.modules.combat.KillAura arg0) {
        return arg0.noScaffValue;
    }

    public static boolean access$isAlive(net.ccbluex.liquidbounce.features.module.modules.combat.KillAura arg0, net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase arg1) {
        return arg0.isAlive(arg1);
    }

    public static net.ccbluex.liquidbounce.value.Value access$getColorModeValue$p(net.ccbluex.liquidbounce.features.module.modules.combat.KillAura arg0) {
        return arg0.colorModeValue;
    }

    private static int gzWsihCjwXqYUQgr(float var0, float var1) {
         float f;
         return (f = var0 - var1) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
      }
    private static int tpCfjYcVkRpjhQ(float var0, float var1) {
         float f;
         return (f = var0 - var1) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
      }
    private static int hugjCfZaNjaPlivXgL(float var0, float var1) {
         float f;
         return (f = var0 - var1) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
      }
    private static int PdvIVgGlPXDskWIoa(float var0, float var1) {
         float f;
         return (f = var0 - var1) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
      }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}
