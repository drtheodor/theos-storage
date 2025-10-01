package dev.drtheo.storage.v2.config;

import dev.architectury.event.events.common.LifecycleEvent;
import dev.drtheo.storage.v2.PerPlayerStorageBinder;
import dev.drtheo.storage.v2.StorageBinders;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.GameRules;

public class RuleStorageConfig extends NoImplStorageConfig {

    private static final GameRules.Category CATEGORY = GameRules.Category.PLAYER;

    private static String rule(String path) {
        return "theos-storage:" + path.substring(0, 1).toUpperCase() + path.substring(1);
    }

    private static GameRules.Key<GameRules.BooleanValue> boolRule(String path, boolean value) {
        return GameRules.register(rule(path), CATEGORY, GameRules.BooleanValue.create(value));
    }

    private static final ResourceLocation DEFAULT_BINDER = StorageBinders.DEFAULT;

    private static final GameRules.Key<GameRules.BooleanValue> STORAGE_PER_PLAYER
            = boolRule("perPlayer", StorageBinders.REGISTRY.get(DEFAULT_BINDER) instanceof PerPlayerStorageBinder);
    private static final GameRules.Key<GameRules.BooleanValue> STORAGE_VIRTUAL
            = boolRule("uniqueVirtual", true);


    private static RuleStorageConfig INSTANCE;

    private final GameRules gameRules;

    private RuleStorageConfig(GameRules gameRules) {
        this.gameRules = gameRules;
    }

    @Override
    public ResourceLocation binderId() {
        if (gameRules.getBoolean(STORAGE_PER_PLAYER))
            return StorageBinders.PLAYER;

        return this.gameRules.getBoolean(STORAGE_VIRTUAL) ? StorageBinders.VIRTUAL : StorageBinders.PHYSICAL;
    }

    public static RuleStorageConfig readOrGet(GameRules gameRules) {
        return INSTANCE == null ? INSTANCE = new RuleStorageConfig(gameRules) : INSTANCE;
    }

    public static void init() {
        LifecycleEvent.SERVER_STARTED.register(server -> INSTANCE = new RuleStorageConfig(server.getGameRules()));
        LifecycleEvent.SERVER_STOPPED.register(server -> INSTANCE = null);
    }
}
