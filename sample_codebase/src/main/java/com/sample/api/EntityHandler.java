package com.sample.api;

import com.sample.data.Entity;
import com.sample.data.EntityRepository;
import com.sample.utils.PayloadValidator;
import com.sample.utils.ValidationResult;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class EntityHandler {
    public static class Response {
        private final int status;
        private final Map<String, String> body;

        public Response(int status, Map<String, String> body) {
            this.status = status;
            this.body = body;
        }

        public int getStatus() {
            return status;
        }

        public Map<String, String> getBody() {
            return body;
        }
    }

    private final EntityRepository repository;
    private final PayloadValidator validator;

    public EntityHandler(EntityRepository repository, PayloadValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public Response createEntity(Map<String, String> payload) {
        ValidationResult result = validator.validateRequiredKeys(payload, List.of("entity_id", "name"));
        if (!result.isValid()) {
            return new Response(400, Map.of("error", String.join("; ", result.getErrors())));
        }

        String entityId = payload.get("entity_id");
        Entity entity = new Entity(entityId, payload);
        repository.save(entity);
        return new Response(201, Map.of("status", "created", "entity_id", entityId));
    }

    public Response getEntity(String entityId) {
        Optional<Entity> entity = repository.get(entityId);
        if (entity.isEmpty()) {
            return new Response(404, Map.of("error", "not found"));
        }
        Map<String, String> body = new HashMap<>(entity.get().getAttributes());
        body.put("entity_id", entity.get().getEntityId());
        return new Response(200, body);
    }
}
