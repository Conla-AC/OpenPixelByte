/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.INetHandler
 *  net.minecraft.network.Packet
 *  net.minecraft.network.PacketBuffer
 *  net.minecraft.network.play.INetHandlerPlayServer
 *  net.minecraft.network.play.client.CPacketPlayerTryUseItem
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 */
package net.ccbluex.liquidbounce.recovered.custom;

import java.io.IOException;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;

public class C08PacketPlayerBlockPlacement
extends CPacketPlayerTryUseItem
implements Packet<INetHandlerPlayServer> {
    public static final BlockPos field_179726_a = new BlockPos(-1, -1, -1);
    public BlockPos position;
    public WBlockPos position2;
    public int placedBlockDirection;
    public EnumHand stack;
    public ItemStack stack2;
    public float facingX;
    public float facingY;
    public float facingZ;

    public C08PacketPlayerBlockPlacement() {
    }

    public C08PacketPlayerBlockPlacement(EnumHand enumHand) {
        this(field_179726_a, 255, enumHand, 0.0f, 0.0f, 0.0f);
    }

    public C08PacketPlayerBlockPlacement(BlockPos blockPos, int n, ItemStack itemStack, float f, float f2, float f3) {
        ItemStack itemStack2;
        this.position = blockPos;
        this.placedBlockDirection = n;
        if (itemStack != null) {
            itemStack2 = itemStack.func_77946_l();
            {}
        } else {
            itemStack2 = null;
        }
        this.stack2 = itemStack2;
        this.facingX = f;
        this.facingY = f2;
        this.facingZ = f3;
    }

    public C08PacketPlayerBlockPlacement(WBlockPos wBlockPos, int n, EnumHand enumHand, float f, float f2, float f3) {
        this.position2 = wBlockPos;
        this.placedBlockDirection = n;
        this.stack = enumHand;
        this.facingX = f;
        this.facingY = f2;
        this.facingZ = f3;
    }

    public C08PacketPlayerBlockPlacement(BlockPos blockPos, int n, EnumHand enumHand, float f, float f2, float f3) {
        this.position = blockPos;
        this.placedBlockDirection = n;
        this.stack = enumHand;
        this.facingX = f;
        this.facingY = f2;
        this.facingZ = f3;
    }

    public void func_148837_a(PacketBuffer packetBuffer) throws IOException {
        this.position = packetBuffer.func_179259_c();
        this.placedBlockDirection = packetBuffer.readUnsignedByte();
        this.stack = (EnumHand)packetBuffer.func_179257_a(EnumHand.class);
        this.facingX = (float)packetBuffer.readUnsignedByte() / 16.0f;
        this.facingY = (float)packetBuffer.readUnsignedByte() / 16.0f;
        this.facingZ = (float)packetBuffer.readUnsignedByte() / 16.0f;
    }

    public void func_148840_b(PacketBuffer packetBuffer) throws IOException {
        packetBuffer.func_179255_a(this.position);
        packetBuffer.writeByte(this.placedBlockDirection);
        packetBuffer.func_179249_a((Enum)this.stack);
        packetBuffer.writeByte((int)(this.facingX * 16.0f));
        packetBuffer.writeByte((int)(this.facingY * 16.0f));
        packetBuffer.writeByte((int)(this.facingZ * 16.0f));
    }

    public void func_148833_a(INetHandlerPlayServer iNetHandlerPlayServer) {
        iNetHandlerPlayServer.func_147346_a((CPacketPlayerTryUseItem)this);
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public int getPlacedBlockDirection() {
        return this.placedBlockDirection;
    }

    public EnumHand getStack() {
        return this.stack;
    }

    public float getPlacedBlockOffsetX() {
        return this.facingX;
    }

    public float getPlacedBlockOffsetY() {
        return this.facingY;
    }

    public float getPlacedBlockOffsetZ() {
        return this.facingZ;
    }

    
}

