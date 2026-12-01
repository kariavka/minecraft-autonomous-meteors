package com.kariavka.minecraft.autonomousmeteors;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
    modid = AutonomousMeteors.MOD_ID,
    name = AutonomousMeteors.NAME,
    version = AutonomousMeteors.VERSION, 
    serverSideOnly = true,
    acceptableRemoteVersions = "*",
    acceptedMinecraftVersions = "[1.12.2]"
)
public class AutonomousMeteors {
    public static final String MOD_ID = "autonomousmeteors";
    public static final String NAME = "Autonomous Meteors";
    public static final String VERSION = "1.0.0";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        LOGGER.info("{} {} initialized", NAME, VERSION);
    }
}
