package com.cozary.cozarybiomes;

import com.cozary.cozarybiomes.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CozaryBiomesNeoForge {

    public static final String MOD_ID = "cozarybiomes";
    public static final String MOD_NAME = "CozaryBiomes";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    public static void init() {
        LOG.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        LOG.info("The ID for diamonds is {}", BuiltInRegistries.ITEM.getKey(Items.DIAMOND));

        if (Services.PLATFORM.isModLoaded("cozarybiomes")) {
            LOG.info("Hello to cozarybiomes");
        }
    }
}
