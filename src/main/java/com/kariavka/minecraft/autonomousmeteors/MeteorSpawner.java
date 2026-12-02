package com.kariavka.minecraft.autonomousmeteors;

import micdoodle8.mods.galacticraft.core.dimension.WorldProviderMoon;
import micdoodle8.mods.galacticraft.core.entities.EntityMeteor;
import micdoodle8.mods.galacticraft.core.util.ConfigManagerCore;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MeteorSpawner {

    private static final double SPAWN_HEIGHT = 355.0;
    private static final int MAX_ACTIVE_METEORS = 10;
    private static final int SAFETY_MARGIN = 12;
    private static final int CHECK_INTERVAL = 100;

    @SubscribeEvent
    public void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END
                || !(event.world instanceof WorldServer)) {
            return;
        }

        WorldServer world = (WorldServer) event.world;

        if (!(world.provider instanceof WorldProviderMoon)
                || !world.playerEntities.isEmpty()) {
            return;
        }

        if (world.getTotalWorldTime() % CHECK_INTERVAL != 0) {
            return;
        }

        double frequency =
                ((WorldProviderMoon) world.provider).getMeteorFrequency();

        double modifier = ConfigManagerCore.meteorSpawnMod;
        double multiplier = ModConfig.meteorDensityMultiplier;

        if (frequency <= 0.0
                || modifier <= 0.0
                || multiplier <= 0.0) {
            return;
        }

        Set<ChunkPos> chunks =
                ChunkLoaderMonitor.getForcedChunks(world);

        if (chunks.isEmpty()) {
            return;
        }

        int viewDistance = world.getMinecraftServer()
                .getPlayerList().getViewDistance();

        int diameter = viewDistance * 2 + 1;
        double referenceChunks = diameter * diameter;
        double areaFactor = chunks.size() / referenceChunks;

        double interval = Math.max(
                1.0,
                Math.floor(frequency * 750.0 / modifier)
        );

        double probability =
                areaFactor * multiplier / interval;

        spawnWithProbability(
                world, chunks, probability, 1
        );

        spawnWithProbability(
                world, chunks, probability / 3.0, 6
        );
    }

    private void spawnWithProbability(
            WorldServer world,
            Set<ChunkPos> chunks,
            double probability,
            int size
    ) {
        double expected = probability * CHECK_INTERVAL;

        int attempts = (int) Math.min(
                MAX_ACTIVE_METEORS,
                Math.floor(expected)
        );

        if (attempts < MAX_ACTIVE_METEORS
                && world.rand.nextDouble()
                < expected - Math.floor(expected)) {
            attempts++;
        }

        for (int i = 0; i < attempts; i++) {
            if (countActiveMeteors(world)
                    >= MAX_ACTIVE_METEORS) {
                return;
            }

            spawnMeteor(world, chunks, size);
        }
    }

    private void spawnMeteor(
            WorldServer world,
            Set<ChunkPos> chunks,
            int size
    ) {
        List<ChunkPos> candidates =
                new ArrayList<>(chunks);

        ChunkPos chunk = candidates.get(
                world.rand.nextInt(candidates.size())
        );

        double x = chunk.x * 16
                + world.rand.nextDouble() * 16.0;

        double z = chunk.z * 16
                + world.rand.nextDouble() * 16.0;

        if (!isAreaLoaded(world, chunks, x, z)) {
            return;
        }

        EntityMeteor meteor = new EntityMeteor(
                world,
                x,
                SPAWN_HEIGHT,
                z,
                0.0,
                0.0,
                0.0,
                size
        );

        if (world.spawnEntity(meteor)) {
            AutonomousMeteors.LOGGER.debug(
                    "Autonomous meteor spawned: size={}, x={}, z={}",
                    size, x, z
            );
        }
    }

    private boolean isAreaLoaded(
            WorldServer world,
            Set<ChunkPos> chunks,
            double x,
            double z
    ) {
        int minX = ((int) Math.floor(x - SAFETY_MARGIN)) >> 4;
        int maxX = ((int) Math.floor(x + SAFETY_MARGIN)) >> 4;
        int minZ = ((int) Math.floor(z - SAFETY_MARGIN)) >> 4;
        int maxZ = ((int) Math.floor(z + SAFETY_MARGIN)) >> 4;

        for (int cx = minX; cx <= maxX; cx++) {
            for (int cz = minZ; cz <= maxZ; cz++) {
                if (!chunks.contains(new ChunkPos(cx, cz))
                        || world.getChunkProvider()
                        .getLoadedChunk(cx, cz) == null) {
                    return false;
                }
            }
        }

        return true;
    }

    private int countActiveMeteors(WorldServer world) {
        int count = 0;

        for (Entity entity : world.loadedEntityList) {
            if (entity instanceof EntityMeteor
                    && !entity.isDead) {
                count++;
            }
        }

        return count;
    }
}
