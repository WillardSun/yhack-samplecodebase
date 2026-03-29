package com.sample.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class EntityRepository {
    private final Map<String, Entity> storage = new HashMap<>();

    public void save(Entity entity) {
        storage.put(entity.getEntityId(), entity);
    }

    public Optional<Entity> get(String entityId) {
        return Optional.ofNullable(storage.get(entityId));
    }

    public List<Entity> listAll() {
        return new ArrayList<>(storage.values());
    }

    public boolean delete(String entityId) {
        return storage.remove(entityId) != null;
    }
}
