package com.sample.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class Pipeline {
    public static class PipelineStage {
        private final String name;
        private final Function<Map<String, String>, Map<String, String>> action;

        public PipelineStage(String name, Function<Map<String, String>, Map<String, String>> action) {
            this.name = name;
            this.action = action;
        }

        public String getName() {
            return name;
        }

        public Map<String, String> run(Map<String, String> payload) {
            return action.apply(payload);
        }
    }

    private final String name;
    private final List<PipelineStage> stages = new ArrayList<>();

    public Pipeline(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addStage(PipelineStage stage) {
        stages.add(stage);
    }

    public Map<String, String> execute(Map<String, String> payload) {
        Map<String, String> current = new HashMap<>(payload);
        for (PipelineStage stage : stages) {
            current = stage.run(current);
        }
        return current;
    }
}
