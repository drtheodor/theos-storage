package dev.drtheo.storage.v2.config;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;

public class ModStorageConfig implements StorageConfig {

    private final FileStorageConfig fileConfig;
    private final RuleStorageConfig ruleConfig;

    @Override
    public ResourceLocation binderId() {
        return null;
    }

    public static void get(MinecraftServer server) {
        server.getGameRules();
    }

    public static void init() {
        FileStorageConfig.init();
        RuleStorageConfig.init();
    }
}
