package com.sample.data;

import java.util.HashSet;
import java.util.Set;

public class Page {
    private final String pageId;
    private final String title;
    private final String ownerUserId;
    private final String category;
    private final Set<String> followerIds;

    public Page(String pageId, String title, String ownerUserId, String category) {
        this.pageId = pageId;
        this.title = title;
        this.ownerUserId = ownerUserId;
        this.category = category;
        this.followerIds = new HashSet<>();
    }

    public String getPageId() {
        return pageId;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerUserId() {
        return ownerUserId;
    }

    public String getCategory() {
        return category;
    }

    public Set<String> getFollowerIds() {
        return followerIds;
    }

    public void addFollower(String userId) {
        followerIds.add(userId);
    }
}
