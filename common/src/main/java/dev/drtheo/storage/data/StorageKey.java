package dev.drtheo.storage.data;

import net.minecraft.server.level.ServerPlayer;

public interface StorageKey<T> {

    T id();

    static StorageKey<ServerPlayer> player(ServerPlayer player) {
        return new Impl<>(player);
    }

    record Impl<T>(T id) implements StorageKey<T> { }
}
