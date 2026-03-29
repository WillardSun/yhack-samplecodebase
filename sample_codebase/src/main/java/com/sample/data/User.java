package com.sample.data;

import java.util.HashSet;
import java.util.Set;

public class User {
    private final String userId;
    private final String displayName;
    private final String bio;
    private final Set<String> interestIds;
    private final Set<String> communityIds;
    private final Set<String> followedPageIds;

    public User(String userId, String displayName, String bio) {
        this.userId = userId;
        this.displayName = displayName;
        this.bio = bio;
        this.interestIds = new HashSet<>();
        this.communityIds = new HashSet<>();
        this.followedPageIds = new HashSet<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getBio() {
        return bio;
    }

    public Set<String> getInterestIds() {
        return interestIds;
    }

    public Set<String> getCommunityIds() {
        return communityIds;
    }

    public Set<String> getFollowedPageIds() {
        return followedPageIds;
    }

    public void addInterest(String interestId) {
        interestIds.add(interestId);
    }

    public void joinCommunity(String communityId) {
        communityIds.add(communityId);
    }

    public void followPage(String pageId) {
        followedPageIds.add(pageId);
    }

    public boolean followsPage(String pageId) {
        return followedPageIds.contains(pageId);
    }
}
