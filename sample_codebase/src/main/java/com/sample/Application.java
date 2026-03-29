package com.sample;

import com.sample.config.AppConfig;
import com.sample.core.InMemoryLogger;
import com.sample.data.SocialGraphRepository;
import com.sample.services.MetricsService;
import com.sample.services.Pipeline;
import com.sample.services.Scheduler;
import com.sample.services.SocialPlatformService;
import com.sample.utils.JsonSerializer;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class Application {
    private final AppConfig config;
    private final InMemoryLogger logger;
    private final MetricsService metrics;
    private final JsonSerializer serializer;
    private final SocialGraphRepository socialRepository;
    private final SocialPlatformService socialPlatform;
    private final Pipeline pipeline;
    private final Scheduler scheduler;

    public Application() {
        this(AppConfig.defaultConfig());
    }

    public Application(AppConfig config) {
        this.config = config;
        this.logger = new InMemoryLogger();
        this.metrics = new MetricsService();
        this.serializer = new JsonSerializer();
        this.socialRepository = new SocialGraphRepository();
        this.socialPlatform = new SocialPlatformService(socialRepository);
        this.pipeline = new Pipeline("default");
        this.scheduler = new Scheduler();
        configurePipeline();
        configureJobs();
    }

    private void configurePipeline() {
        pipeline.addStage(new Pipeline.PipelineStage("trim", payload -> {
            Map<String, String> out = new HashMap<>();
            for (Map.Entry<String, String> entry : payload.entrySet()) {
                out.put(entry.getKey(), entry.getValue() == null ? "" : entry.getValue().trim());
            }
            return out;
        }));

        pipeline.addStage(new Pipeline.PipelineStage("normalize-profile", payload -> {
            Map<String, String> out = new HashMap<>(payload);
            if (out.containsKey("display_name") && out.get("display_name") != null) {
                String name = out.get("display_name");
                out.put("display_name", name.isEmpty()
                        ? name
                        : Character.toUpperCase(name.charAt(0)) + name.substring(1));
            }
            return out;
        }));
    }

    private void configureJobs() {
        scheduler.addJob(new Scheduler.Job("graph-health-check", 60, () -> {
            logger.info("graph health check");
            metrics.increment("graph_health_check");
        }));
    }

    public String registerUser(Map<String, String> payload) {
        Map<String, String> transformed = pipeline.execute(payload);
        String userId = transformed.getOrDefault("user_id", "");
        String displayName = transformed.getOrDefault("display_name", "");
        String bio = transformed.getOrDefault("bio", "");

        if (userId.isEmpty() || displayName.isEmpty()) {
            return serializer.toFlatJson(Map.of("status", "error", "error", "user_id and display_name are required"));
        }

        Map<String, String> response = socialPlatform.registerUser(userId, displayName, bio);
        metrics.increment("user_register");
        logger.info("register user status=" + response.get("status"));
        return serializer.toFlatJson(response);
    }

    public String ingest(Map<String, String> payload) {
        return registerUser(payload);
    }

    public String createCommunity(String communityId, String name, String description) {
        Map<String, String> response = socialPlatform.createCommunity(communityId, name, description);
        metrics.increment("community_create");
        return serializer.toFlatJson(response);
    }

    public String createInterest(String interestId, String label, String description) {
        Map<String, String> response = socialPlatform.createInterest(interestId, label, description);
        metrics.increment("interest_create");
        return serializer.toFlatJson(response);
    }

    public String createPage(String pageId, String title, String ownerUserId, String category) {
        Map<String, String> response = socialPlatform.createPage(pageId, title, ownerUserId, category);
        metrics.increment("page_create");
        return serializer.toFlatJson(response);
    }

    public String addInterestToUser(String userId, String interestId) {
        Map<String, String> response = socialPlatform.addInterestToUser(userId, interestId);
        metrics.increment("interest_attach");
        return serializer.toFlatJson(response);
    }

    public String joinCommunity(String userId, String communityId) {
        Map<String, String> response = socialPlatform.joinCommunity(userId, communityId);
        metrics.increment("community_join");
        return serializer.toFlatJson(response);
    }

    public String followPage(String userId, String pageId) {
        Map<String, String> response = socialPlatform.followPage(userId, pageId);
        metrics.increment("page_follow");
        return serializer.toFlatJson(response);
    }

    public String platformSnapshot() {
        return serializer.toFlatJson(socialPlatform.platformSnapshot());
    }

    public int runSchedulerTick() {
        return scheduler.runPending(Instant.now());
    }

    public static void main(String[] args) {
        Application app = new Application();
        System.out.println(app.registerUser(Map.of(
                "user_id", "u-alice",
                "display_name", "  alice ",
                "bio", "Builder and gardener")));
        System.out.println(app.createInterest("i-gardening", "Gardening", "Growing plants and food"));
        System.out.println(app.createCommunity("c-urban-gardeners", "Urban Gardeners", "City growers sharing tips"));
        System.out.println(app.createPage("p-garden-digest", "Garden Digest", "u-alice", "Education"));
        System.out.println(app.addInterestToUser("u-alice", "i-gardening"));
        System.out.println(app.joinCommunity("u-alice", "c-urban-gardeners"));
        System.out.println(app.followPage("u-alice", "p-garden-digest"));
        System.out.println(app.platformSnapshot());
    }
}
