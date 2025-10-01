package dev.drtheo.storage.data;

import dev.drtheo.storage.StorageMod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class SingleStorageData extends SavedData implements StorageContainer {

    @Override
    public CompoundTag save(CompoundTag compoundTag) {

    }

    private static SingleStorageData load(CompoundTag nbt) {

    }

    public static SingleStorageData get(@NotNull MinecraftServer server) {
        return get(server.overworld());
    }

    private static SingleStorageData get(@NotNull ServerLevel level) {
        DimensionDataStorage manager = level.getDataStorage();
        SingleStorageData state = manager.computeIfAbsent(SingleStorageData::load, SingleStorageData::new, StorageMod.MOD_ID);


    }

    @Override
    public Storage getStorage(UUID key) {
        return null;
    }
}
