package com.sample.services;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Scheduler {
    public static class Job {
        private final String name;
        private final int intervalSeconds;
        private final Runnable action;
        private Instant lastRun;

        public Job(String name, int intervalSeconds, Runnable action) {
            this.name = name;
            this.intervalSeconds = intervalSeconds;
            this.action = action;
            this.lastRun = null;
        }

        public String getName() {
            return name;
        }

        public boolean isDue(Instant now) {
            if (lastRun == null) {
                return true;
            }
            return Duration.between(lastRun, now).getSeconds() >= intervalSeconds;
        }

        public void run(Instant now) {
            action.run();
            lastRun = now;
        }
    }

    private final List<Job> jobs = new ArrayList<>();

    public void addJob(Job job) {
        jobs.add(job);
    }

    public int runPending(Instant now) {
        int executed = 0;
        for (Job job : jobs) {
            if (job.isDue(now)) {
                job.run(now);
                executed++;
            }
        }
        return executed;
    }
}
