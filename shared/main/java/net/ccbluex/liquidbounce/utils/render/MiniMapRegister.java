/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils.render;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.state.IIBlockState;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.MiniMapRegister;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\u0015R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000bj\b\u0012\u0004\u0012\u00020\u0005`\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u000bj\b\u0012\u0004\u0012\u00020\u000e`\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister;", "Lnet/ccbluex/liquidbounce/utils/MinecraftInstance;", "()V", "chunkTextureMap", "Ljava/util/HashMap;", "Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister$ChunkLocation;", "Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister$MiniMapTexture;", "Lkotlin/collections/HashMap;", "deleteAllChunks", "Ljava/util/concurrent/atomic/AtomicBoolean;", "queuedChunkDeletions", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "queuedChunkUpdates", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IChunk;", "getChunkTextureAt", "x", "", "z", "getLoadedChunkCount", "unloadAllChunks", "", "unloadChunk", "updateChunk", "chunk", "updateChunks", "ChunkLocation", "MiniMapTexture", "LiquidBounce"})
public final class MiniMapRegister
extends MinecraftInstance {
    public static final HashMap<ChunkLocation, MiniMapTexture> chunkTextureMap;
    public static final HashSet<IChunk> queuedChunkUpdates;
    public static final HashSet<ChunkLocation> queuedChunkDeletions;
    public static final AtomicBoolean deleteAllChunks;
    public static final MiniMapRegister INSTANCE;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void updateChunk(@NotNull IChunk iChunk) {
        Intrinsics.checkParameterIsNotNull(iChunk, "chunk");
        HashSet<IChunk> hashSet = queuedChunkUpdates;
        boolean bl = false;
        boolean bl2 = false;
        synchronized (hashSet) {
            boolean bl3 = false;
            bl2 = queuedChunkUpdates.add(iChunk);
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl10 : MonitorExitStatement: MONITOREXIT : var2_2
            {}
        }
    }

    @Nullable
    public final MiniMapTexture getChunkTextureAt(int n, int n2) {
        return chunkTextureMap.get(new ChunkLocation(n, n2));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void updateChunks() {
        Object object;
        Object object2;
        Iterator iterator2;
        boolean bl;
        boolean bl2;
        Object object3;
        HashSet<IChunk> hashSet = queuedChunkUpdates;
        boolean bl3 = false;
        boolean bl4 = false;
        // MONITORENTER : hashSet
        boolean bl5 = false;
        if (deleteAllChunks.get()) {
            object3 = queuedChunkDeletions;
            bl2 = false;
            boolean bl6 = false;
            // MONITORENTER : object3
            bl = false;
            queuedChunkDeletions.clear();
            Unit ignoredUnit = Unit.INSTANCE;
            // MONITOREXIT : object3
            queuedChunkUpdates.clear();
            object3 = chunkTextureMap;
            bl2 = false;
            Map<ChunkLocation, MiniMapTexture> texturesToDelete = (Map<ChunkLocation, MiniMapTexture>)object3;
            bl = false;
            for (Map.Entry entry : texturesToDelete.entrySet()) {
                object2 = entry;
                boolean bl7 = false;
                ((MiniMapTexture)((java.util.Map.Entry)object2).getValue()).delete$LiquidBounce();
                if ((0x5E & (0x5E ^ -" ".length())) == 0) continue;
                return;
            }
            chunkTextureMap.clear();
            deleteAllChunks.set(false);
            {}
        } else {
            object3 = queuedChunkDeletions;
            bl2 = false;
            boolean bl8 = false;
            // MONITORENTER : object3
            bl = false;
            object = queuedChunkDeletions;
            boolean bl9 = false;
            object2 = ((java.util.HashSet)object).iterator();
            while (((java.util.Iterator)object2).hasNext()) {
                Object t = ((java.util.Iterator)object2).next();
                ChunkLocation chunkLocation = (ChunkLocation)t;
                boolean bl10 = false;
                MiniMapTexture miniMapTexture = chunkTextureMap.remove(chunkLocation);
                if (miniMapTexture != null) {
                    miniMapTexture.delete$LiquidBounce();
                    {}
                }
                if ("  ".length() > " ".length()) continue;
                return;
            }
            queuedChunkDeletions.clear();
            Unit ignoredUnit = Unit.INSTANCE;
            // MONITOREXIT : object3
        }
        object3 = queuedChunkUpdates;
        bl2 = false;
        iterator2 = ((java.util.HashSet)object3).iterator();
        do {
            if (!iterator2.hasNext()) {
                queuedChunkUpdates.clear();
                Unit unit = Unit.INSTANCE;
                // MONITOREXIT : hashSet
                if ("   ".length() != " ".length()) return;
                return;
            }
            Object t = iterator2.next();
            object = (IChunk)t;
            boolean bl11 = false;
            chunkTextureMap.computeIfAbsent(new ChunkLocation(((net.ccbluex.liquidbounce.api.minecraft.world.IChunk)object).getX(), ((net.ccbluex.liquidbounce.api.minecraft.world.IChunk)object).getZ()), net.ccbluex.liquidbounce.utils.render.MiniMapRegister$updateChunks$Recovered1.INSTANCE).updateChunkData((IChunk)object);
        } while ("  ".length() >= 0);
    }

    public final int getLoadedChunkCount() {
        return chunkTextureMap.size();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void unloadChunk(int n, int n2) {
        HashSet<ChunkLocation> hashSet = queuedChunkDeletions;
        boolean bl = false;
        boolean bl2 = false;
        synchronized (hashSet) {
            boolean bl3 = false;
            bl2 = queuedChunkDeletions.add(new ChunkLocation(n, n2));
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl9 : MonitorExitStatement: MONITOREXIT : var3_3
            {}
        }
    }

    public final void unloadAllChunks() {
        deleteAllChunks.set(true);
    }

    static {
        MiniMapRegister miniMapRegister;
        INSTANCE = miniMapRegister = new MiniMapRegister();
        chunkTextureMap = new HashMap();
        queuedChunkUpdates = new HashSet(256);
        queuedChunkDeletions = new HashSet(256);
        deleteAllChunks = new AtomicBoolean(false);
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\r\u0010\r\u001a\u00020\u000eH\u0000\u00a2\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u00020\u000eH\u0004J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister$MiniMapTexture;", "", "()V", "deleted", "", "getDeleted", "()Z", "setDeleted", "(Z)V", "texture", "Lnet/minecraft/client/renderer/texture/DynamicTexture;", "getTexture", "()Lnet/minecraft/client/renderer/texture/DynamicTexture;", "delete", "", "delete$LiquidBounce", "finalize", "updateChunkData", "chunk", "Lnet/ccbluex/liquidbounce/api/minecraft/world/IChunk;", "LiquidBounce"})
    public static final class MiniMapTexture {
        @NotNull
        public final DynamicTexture texture = new DynamicTexture(16, 16);
        public boolean deleted;

        @NotNull
        public final DynamicTexture getTexture() {
            return this.texture;
        }

        public final boolean getDeleted() {
            return this.deleted;
        }

        public final void setDeleted(boolean bl) {
            this.deleted = bl;
        }

        public final void updateChunkData(@NotNull IChunk iChunk) {
            Intrinsics.checkParameterIsNotNull(iChunk, "chunk");
            int[] nArray = this.texture.func_110565_c();
            int n = 15;
            for (int i = 0; i <= n; ++i) {
                int n2 = 15;
                for (int j = 0; j <= n2; ++j) {
                    WBlockPos wBlockPos = new WBlockPos(i, iChunk.getHeightValue(i, j) - 1, j);
                    IIBlockState iIBlockState = iChunk.getBlockState(wBlockPos);
                    int n3 = nArray.length - (j * 16 + i + 1);
                    IBlock iBlock = iIBlockState.getBlock();
                    IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
                    if (iWorldClient == null) {
                        Intrinsics.throwNpe();
                    }
                    nArray[n3] = iBlock.getMapColor(iIBlockState, iWorldClient, wBlockPos) | 0xFF000000;
                    if (4 > "   ".length()) continue;
                    return;
                }
                if (-" ".length() < (0xA & (0xA ^ -" ".length()))) continue;
                return;
            }
            this.texture.func_110564_a();
        }

        public final void delete$LiquidBounce() {
            if (!this.deleted) {
                this.texture.func_147631_c();
                this.deleted = true;
            }
        }

        public final void finalize() {
            if (!this.deleted) {
                this.texture.func_147631_c();
            }
        }
    }

    @Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/utils/render/MiniMapRegister$ChunkLocation;", "", "x", "", "z", "(II)V", "getX", "()I", "getZ", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "LiquidBounce"})
    public static final class ChunkLocation {
        public final int x;
        public final int z;

        public final int getX() {
            return this.x;
        }

        public final int getZ() {
            return this.z;
        }

        public ChunkLocation(int n, int n2) {
            this.x = n;
            this.z = n2;
        }

        public final int component1() {
            return this.x;
        }

        public final int component2() {
            return this.z;
        }

        @NotNull
        public final ChunkLocation copy(int n, int n2) {
            return new ChunkLocation(n, n2);
        }

        public static ChunkLocation copy$default(ChunkLocation chunkLocation, int n, int n2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = chunkLocation.x;
            }
            if ((n3 & 2) != 0) {
                n2 = chunkLocation.z;
            }
            return chunkLocation.copy(n, n2);
        }

        @NotNull
        public String toString() {
            return "ChunkLocation(x=" + this.x + ", z=" + this.z + ")";
        }

        public int hashCode() {
            return Integer.hashCode(this.x) * 31 + Integer.hashCode(this.z);
        }

        public boolean equals(@Nullable Object object) {
            block3: {
                block2: {
                    if (this == object) break block2;
                    if (!(object instanceof ChunkLocation)) break block3;
                    ChunkLocation chunkLocation = (ChunkLocation)object;
                    if (this.x != chunkLocation.x || this.z != chunkLocation.z) break block3;
                }
                return true;
            }
            return false;
        }
    }
}

