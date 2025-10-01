package dev.drtheo.storage.forge;

import dev.drtheo.storage.StorageMod;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(StorageMod.MOD_ID)
public final class StorageModForge {

    public StorageModForge(FMLJavaModLoadingContext ctx) {
        // Submit our event bus to let Architectury API register our content on the right time.
        EventBuses.registerModEventBus(StorageMod.MOD_ID, ctx.getModEventBus());

        // Run our common setup.
        StorageMod.init();
    }
}
