package dev.drtheo.storage.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

public class StorageTypeRegistry {

    public static void init() {
        Map<String, BiFunction<ServerLevel, CompoundTag, Storage>> STORAGES = new HashMap<>();

        STORAGES.put("")
    }
}
