package dev.drtheo.storage.data;

import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

public interface Storage {

    UUID id();
    String type();

    void openTerminal(@Nullable ServerPlayer player);

    void save(@NotNull CompoundTag nbt);
}
