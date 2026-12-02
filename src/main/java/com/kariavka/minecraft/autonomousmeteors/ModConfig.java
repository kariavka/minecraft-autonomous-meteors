package com.kariavka.minecraft.autonomousmeteors;

import net.minecraftforge.common.config.Config;

@Config(modid = AutonomousMeteors.MOD_ID)
public class ModConfig {

    @Config.Comment("Multiplier for autonomous meteor density. 0 disables autonomous spawning. 1 uses the reference Galacticraft density model.")
    @Config.RangeDouble(min = 0.0, max = 100.0)
    @Config.RequiresMcRestart
    public static double meteorDensityMultiplier = 1.0;
}
