package dev.drtheo.storage;

import dev.drtheo.storage.data.StorageContainer;
import dev.drtheo.storage.data.StorageKey;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public class StorageConfig {

    public StorageKey key(ServerPlayer player, UUID terminalId) {
        return new StorageKey(player);
    }

    public static void init() {

    }
}
