package com.kariavka.minecraft.autonomousmeteors;

import micdoodle8.mods.galacticraft.core.entities.EntityMeteor;
import micdoodle8.mods.galacticraft.core.dimension.WorldProviderMoon;
import micdoodle8.mods.galacticraft.api.world.IGalacticraftWorldProvider;
import micdoodle8.mods.galacticraft.core.util.ConfigManagerCore;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = AutonomousMeteors.MOD_ID, name = AutonomousMeteors.NAME, version = AutonomousMeteors.VERSION, serverSideOnly = true, acceptableRemoteVersions = "*", acceptedMinecraftVersions = "[1.12.2]", dependencies = "required-after:galacticraftcore")
public class AutonomousMeteors {
    public static final String MOD_ID = "autonomousmeteors";
    public static final String NAME = "Autonomous Meteors";
    public static final String VERSION = "1.0.0";
    public static final Logger LOGGER = LogManager.getLogger("AutonomousMeteors");

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ChunkLoaderMonitor());
        MinecraftForge.EVENT_BUS.register(new MeteorSpawner());
        LOGGER.info("{} {} initialized", NAME, VERSION);
        LOGGER.info("Galacticraft integration initialized");
        LOGGER.info("Meteor entity: {}", EntityMeteor.class.getName());
        LOGGER.info("Moon provider: {}", WorldProviderMoon.class.getName());
        LOGGER.info("World provider API: {}", IGalacticraftWorldProvider.class.getName());
        LOGGER.info("Meteor spawn modifier: {}", ConfigManagerCore.meteorSpawnMod);
    }
}