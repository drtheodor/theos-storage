package dev.drtheo.storage;

import dev.drtheo.storage.data.Storage;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public record PerPlayerStorage(MinecraftServer server, UUID id, NonNullList<ItemStack> items) implements Storage {

    public static final String TYPE = "per-player";

    public PerPlayerStorage(MinecraftServer server, UUID id) {
        this(server, id, NonNullList.withSize(27, ItemStack.EMPTY));
    }

    @Override
    public UUID id() {
        return id;
    }

    public @Nullable ServerPlayer player() {
        return server.getPlayerList().getPlayer(id);
    }

    @Override
    public String type() {
        return TYPE;
    }

    @Override
    public void openTerminal(@Nullable ServerPlayer player) {

    }

    @Override
    public void save(@NotNull CompoundTag nbt) {
        nbt.putUUID("Owner", this.id);
        ContainerHelper.saveAllItems(nbt, items);
    }

    public static PerPlayerStorage load(@NotNull MinecraftServer server, @NotNull CompoundTag nbt) {
        UUID owner = nbt.getUUID("Owner");
        PerPlayerStorage storage = new PerPlayerStorage(server, owner);

        ContainerHelper.loadAllItems(nbt, storage.items);
        return storage;
    }
}
