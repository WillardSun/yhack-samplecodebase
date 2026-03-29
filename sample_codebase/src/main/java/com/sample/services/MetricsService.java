package com.sample.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MetricsService {
    private final Map<String, Integer> counters = new HashMap<>();
    private final Map<String, List<Double>> series = new HashMap<>();

    public int increment(String name) {
        return increment(name, 1);
    }

    public int increment(String name, int value) {
        int current = counters.getOrDefault(name, 0) + value;
        counters.put(name, current);
        return current;
    }

    public void observe(String name, double value) {
        series.computeIfAbsent(name, key -> new ArrayList<>()).add(value);
    }

    public int getCounter(String name) {
        return counters.getOrDefault(name, 0);
    }

    public List<Double> getSeries(String name) {
        return series.getOrDefault(name, List.of());
    }

    public Map<String, Double> summary() {
        Map<String, Double> output = new HashMap<>();
        for (Map.Entry<String, List<Double>> entry : series.entrySet()) {
            List<Double> values = entry.getValue();
            double sum = 0.0;
            for (Double value : values) {
                sum += value;
            }
            output.put(entry.getKey() + "_count", (double) values.size());
            output.put(entry.getKey() + "_sum", sum);
            output.put(entry.getKey() + "_avg", values.isEmpty() ? 0.0 : (sum / values.size()));
        }
        return output;
    }

    public List<String> listCounterNames() {
        return new ArrayList<>(counters.keySet());
    }
}
