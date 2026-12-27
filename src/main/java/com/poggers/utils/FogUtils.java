package com.poggers.utils;

import com.poggers.config.holoutils.ModConfig;
import com.poggers.config.holoutils.ModConfig.FogRemoval;

import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;

public final class FogUtils {
    private FogUtils() {}

    public static boolean shouldRemoveFog(ClientLevel level) {
        ModConfig config = AutoConfig.getConfigHolder(ModConfig.class).getConfig();

        FogRemoval fogState = config.visualSettings.getAllFogState();

        return fogState == FogRemoval.EVERYWHERE || (fogState == FogRemoval.NETHER_ONLY && level.dimension() == Level.NETHER);
    }
}
