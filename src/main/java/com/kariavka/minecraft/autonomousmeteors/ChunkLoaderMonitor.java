package com.kariavka.minecraft.autonomousmeteors;

import micdoodle8.mods.galacticraft.core.dimension.WorldProviderMoon;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.util.Set;

public class ChunkLoaderMonitor {
    private static final int CHECK_INTERVAL = 100;

    private int lastChunkCount = -1;
    private int lastPlayerCount = -1;

    public static Set<ChunkPos> getForcedChunks(WorldServer world) {
        return ForgeChunkManager.getPersistentChunksFor(world).keySet();
    }

    @SubscribeEvent
    public void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld() instanceof WorldServer
                && event.getWorld().provider instanceof WorldProviderMoon) {
            lastChunkCount = -1;
            lastPlayerCount = -1;
            AutonomousMeteors.LOGGER.info("Moon dimension loaded");
        }
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        if (event.getWorld() instanceof WorldServer
                && event.getWorld().provider instanceof WorldProviderMoon) {
            lastChunkCount = -1;
            lastPlayerCount = -1;
            AutonomousMeteors.LOGGER.info("Moon dimension unloaded");
        }
    }

    @SubscribeEvent
    public void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (!(event.world instanceof WorldServer)) {
            return;
        }

        WorldServer world = (WorldServer) event.world;

        if (!(world.provider instanceof WorldProviderMoon)) {
            return;
        }

        if (world.getTotalWorldTime() % CHECK_INTERVAL != 0) {
            return;
        }

        int chunkCount = getForcedChunks(world).size();
        int playerCount = world.playerEntities.size();

        if (chunkCount != lastChunkCount
                || playerCount != lastPlayerCount) {
            AutonomousMeteors.LOGGER.info(
                "Moon dimension: {}, forced chunks: {}, players: {}",
                world.provider.getDimension(),
                chunkCount,
                playerCount
            );

            lastChunkCount = chunkCount;
            lastPlayerCount = playerCount;
        }
    }
}
