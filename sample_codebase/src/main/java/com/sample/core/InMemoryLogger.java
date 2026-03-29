package com.sample.core;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class InMemoryLogger {
    public static class LogRecord {
        private final String level;
        private final String message;
        private final String timestamp;

        public LogRecord(String level, String message) {
            this.level = level;
            this.message = message;
            this.timestamp = Instant.now().toString();
        }

        public String format() {
            return "[" + timestamp + "] " + level + ": " + message;
        }
    }

    private final List<LogRecord> records = new ArrayList<>();

    public void log(String level, String message) {
        records.add(new LogRecord(level.toUpperCase(), message));
    }

    public void info(String message) {
        log("INFO", message);
    }

    public void debug(String message) {
        log("DEBUG", message);
    }

    public void warning(String message) {
        log("WARNING", message);
    }

    public void error(String message) {
        log("ERROR", message);
    }

    public List<String> dump() {
        List<String> lines = new ArrayList<>();
        for (LogRecord record : records) {
            lines.add(record.format());
        }
        return lines;
    }
}
    public int getRecordCount() {
        return records.size();
    }
