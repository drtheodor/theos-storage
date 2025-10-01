package dev.drtheo.storage.data;

import java.util.UUID;

public interface StorageContainer {

    Storage getStorage(UUID id);
}
