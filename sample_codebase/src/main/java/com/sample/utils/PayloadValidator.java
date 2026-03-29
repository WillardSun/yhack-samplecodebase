package com.sample.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PayloadValidator {
    public ValidationResult validateRequiredKeys(Map<String, String> payload, List<String> required) {
        List<String> errors = new ArrayList<>();
        for (String key : required) {
            if (!payload.containsKey(key) || payload.get(key) == null || payload.get(key).isEmpty()) {
                errors.add("Missing required key: " + key);
            }
        }
        return new ValidationResult(errors.isEmpty(), errors);
    }

    public ValidationResult validateLengths(Map<String, String> payload, int maxLength) {
        List<String> errors = new ArrayList<>();
        for (Map.Entry<String, String> entry : payload.entrySet()) {
            if (entry.getValue() != null && entry.getValue().length() > maxLength) {
                errors.add("Value for '" + entry.getKey() + "' exceeds max length " + maxLength);
            }
        }
        return new ValidationResult(errors.isEmpty(), errors);
    }
}
