/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2={"Lnet/ccbluex/liquidbounce/features/command/commands/HurtCommand;", "Lnet/ccbluex/liquidbounce/features/command/Command;", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "LiquidBounce"})
public final class HurtCommand
extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        Object object;
        Intrinsics.checkParameterIsNotNull(stringArray, "args");
        int n = 1;
        if (stringArray.length > 1) {
            try {
                object = stringArray[1];
                boolean bl = false;
                n = Integer.parseInt((String)object);
            }
            catch (NumberFormatException numberFormatException) {
                this.chatSyntaxError();
                return;
            }
            {}
        }
        IEntityPlayerSP iEntityPlayerSP = MinecraftInstance.mc.getThePlayer();
        if (iEntityPlayerSP != null) {
            {}
        } else {
            return;
        }
        object = iEntityPlayerSP;
        double d = ((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP)object).getPosX();
        double d2 = ((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP)object).getPosY();
        double d3 = ((net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP)object).getPosZ();
        int n2 = 65 * n;
        for (int i = 0; i < n2; ++i) {
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, d2 + 0.049, d3, false));
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, d2, d3, false));
            if (-5 < 0) continue;
            return;
        }
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerPosition(d, d2, d3, true));
        this.chat("You were damaged.");
    }

    public HurtCommand() {
        super("hurt", new String[0]);
    }
}

