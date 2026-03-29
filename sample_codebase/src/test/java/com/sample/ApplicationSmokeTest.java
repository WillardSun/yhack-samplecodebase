package com.sample;

import java.util.Map;

public class ApplicationSmokeTest {
    public static void main(String[] args) {
        Application app = new Application();
        String userResult = app.registerUser(Map.of("user_id", "u-1", "display_name", "  alice  ", "bio", "hello"));
        if (!userResult.contains("created")) {
            throw new IllegalStateException("Expected user creation response but got: " + userResult);
        }

        app.createInterest("i-java", "Java", "JVM engineering");
        app.createCommunity("c-builders", "Builders", "People who build software");
        app.createPage("p-dev-updates", "Dev Updates", "u-1", "Technology");
        app.addInterestToUser("u-1", "i-java");
        app.joinCommunity("u-1", "c-builders");
        app.followPage("u-1", "p-dev-updates");

        String snapshot = app.platformSnapshot();
        if (!snapshot.contains("\"users\":\"1\"")) {
            throw new IllegalStateException("Expected one user in snapshot but got: " + snapshot);
        }

        System.out.println("Smoke test passed");
    }
}
