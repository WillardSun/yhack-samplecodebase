package com.sample.utils;

import java.util.Map;
import java.util.StringJoiner;

public class JsonSerializer {
    public String toFlatJson(Map<String, String> payload) {
        StringJoiner joiner = new StringJoiner(",", "{", "}");
        for (Map.Entry<String, String> entry : payload.entrySet()) {
            String key = escape(entry.getKey());
            String value = escape(entry.getValue());
            joiner.add("\"" + key + "\":\"" + value + "\"");
        }
        return joiner.toString();
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public String toJsonOrEmpty(Map<String, String> payload) {
        if (payload == null || payload.isEmpty()) {
            return "{}";
        }
        return toFlatJson(payload);
    }
}
