package dev.drtheo.storage.v2.config;

import net.minecraft.resources.ResourceLocation;

import java.util.NoSuchElementException;

public class NoImplStorageConfig implements StorageConfig {

    @Override
    public ResourceLocation binderId() {
        throw new NoSuchElementException();
    }
}
