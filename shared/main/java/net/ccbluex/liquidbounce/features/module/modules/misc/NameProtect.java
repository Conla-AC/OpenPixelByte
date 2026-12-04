/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.TextEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.file.configs.FriendsConfig;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.misc.StringUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.TextValue;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name="NameProtect", description="Changes playernames clientside.", category=ModuleCategory.MISC)
@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/liquidbounce/features/module/modules/misc/NameProtect;", "Lnet/ccbluex/liquidbounce/features/module/Module;", "()V", "allPlayersValue", "Lnet/ccbluex/liquidbounce/value/BoolValue;", "fakeNameValue", "Lnet/ccbluex/liquidbounce/value/TextValue;", "skinProtectValue", "onText", "", "event", "Lnet/ccbluex/liquidbounce/event/TextEvent;", "LiquidBounce"})
public final class NameProtect
extends Module {
    @JvmField
    @NotNull
    public final BoolValue allPlayersValue = new BoolValue("AllPlayers", false);
    @JvmField
    @NotNull
    public final BoolValue skinProtectValue = new BoolValue("SkinProtect", true);
    public final TextValue fakeNameValue = new TextValue("FakeName", "&cMe");

    @EventTarget(ignoreCondition=true)
    public final void onText(@NotNull TextEvent textEvent) {
        IEntityPlayerSP iEntityPlayerSP;
        block9: {
            block8: {
                Intrinsics.checkParameterIsNotNull(textEvent, "event");
                iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
                if (iEntityPlayerSP == null) break block8;
                String string = textEvent.getText();
                if (string == null) {
                    Intrinsics.throwNpe();
                }
                if (!StringsKt.contains$default((CharSequence)string, "\u00a78[\u00a79\u00a7lPixelByte\u00a78] \u00a73", false, 2, null)) break block9;
            }
            return;
        }
        FriendsConfig friendsConfig = LiquidBounce.INSTANCE.getFileManager().friendsConfig;
        Intrinsics.checkExpressionValueIsNotNull(friendsConfig, "LiquidBounce.fileManager.friendsConfig");
        for (FriendsConfig.Friend object : friendsConfig.getFriends()) {
            String string = textEvent.getText();
            FriendsConfig.Friend friend = object;
            Intrinsics.checkExpressionValueIsNotNull(friend, "friend");
            String string2 = friend.getPlayerName();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = object.getAlias();
            Intrinsics.checkExpressionValueIsNotNull(string3, "friend.alias");
            textEvent.setText(StringUtils.replace(string, string2, stringBuilder.append(ColorUtils.translateAlternateColorCodes(string3)).append("\u00a7f").toString()));
            if (null == null) continue;
            return;
        }
        if (!this.getState()) {
            return;
        }
        textEvent.setText(StringUtils.replace(textEvent.getText(), iEntityPlayerSP.getName(), ColorUtils.translateAlternateColorCodes((String)this.fakeNameValue.get()) + "\u00a7f"));
        if (((Boolean)this.allPlayersValue.get()).booleanValue()) {
            for (INetworkPlayerInfo iNetworkPlayerInfo : MinecraftInstance.mc.getNetHandler().getPlayerInfoMap()) {
                textEvent.setText(StringUtils.replace(textEvent.getText(), iNetworkPlayerInfo.getGameProfile().getName(), "Protected User"));
                if (-"   ".length() <= 0) continue;
                return;
            }
        }
    }
}

