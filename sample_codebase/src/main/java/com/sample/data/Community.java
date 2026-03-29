package com.sample.data;

import java.util.HashSet;
import java.util.Set;

public class Community {
    private final String communityId;
    private final String name;
    private final String description;
    private final Set<String> memberIds;

    public Community(String communityId, String name, String description) {
        this.communityId = communityId;
        this.name = name;
        this.description = description;
        this.memberIds = new HashSet<>();
    }

    public String getCommunityId() {
        return communityId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Set<String> getMemberIds() {
        return memberIds;
    }

    public void addMember(String userId) {
        memberIds.add(userId);
    }

    public boolean hasMember(String userId) {
        return memberIds.contains(userId);
    }
}
