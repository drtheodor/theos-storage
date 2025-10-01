package dev.drtheo.storage.v2;

import dev.architectury.registry.registries.Registrar;
import dev.architectury.registry.registries.RegistrarManager;
import dev.architectury.registry.registries.options.DefaultIdRegistrarOption;
import dev.drtheo.storage.StorageMod;
import net.minecraft.resources.ResourceLocation;

public class StorageBinders {

    public static final ResourceLocation PLAYER = StorageMod.id("player");
    public static final ResourceLocation VIRTUAL = StorageMod.id("unique/virtual");
    public static final ResourceLocation PHYSICAL = StorageMod.id("unique/physical");
    public static final ResourceLocation DEFAULT = PLAYER;

    public static final Registrar<StorageBinder> REGISTRY = RegistrarManager.get(StorageMod.MOD_ID)
            .<StorageBinder>builder(StorageMod.id("storage_binders"))
            .option(new DefaultIdRegistrarOption(DEFAULT)).build();

    public static void init() {
        register(PLAYER, new PerPlayerStorageBinder());
        register(PHYSICAL, new PhysicalStorageBinder());
        register(VIRTUAL, new PerPlayerStorageBinder());
    }

    private static void register(String path, StorageBinder binder) {
        register(StorageMod.id(path), binder);
    }

    private static void register(ResourceLocation res, StorageBinder binder) {
        REGISTRY.register(res, () -> binder);
    }
}
