package com.sample.services;

import com.sample.data.Community;
import com.sample.data.Interest;
import com.sample.data.Page;
import com.sample.data.SocialGraphRepository;
import com.sample.data.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SocialPlatformService {
    private final SocialGraphRepository repository;

    public SocialPlatformService(SocialGraphRepository repository) {
        this.repository = repository;
    }

    public Map<String, String> registerUser(String userId, String displayName, String bio) {
        if (repository.getUser(userId).isPresent()) {
            return Map.of("status", "exists", "user_id", userId);
        }
        repository.saveUser(new User(userId, displayName, bio));
        return Map.of("status", "created", "user_id", userId);
    }

    public Map<String, String> createCommunity(String communityId, String name, String description) {
        if (repository.getCommunity(communityId).isPresent()) {
            return Map.of("status", "exists", "community_id", communityId);
        }
        repository.saveCommunity(new Community(communityId, name, description));
        return Map.of("status", "created", "community_id", communityId);
    }

    public Map<String, String> createInterest(String interestId, String label, String description) {
        if (repository.getInterest(interestId).isPresent()) {
            return Map.of("status", "exists", "interest_id", interestId);
        }
        repository.saveInterest(new Interest(interestId, label, description));
        return Map.of("status", "created", "interest_id", interestId);
    }

    public Map<String, String> createPage(String pageId, String title, String ownerUserId, String category) {
        if (repository.getPage(pageId).isPresent()) {
            return Map.of("status", "exists", "page_id", pageId);
        }
        if (repository.getUser(ownerUserId).isEmpty()) {
            return Map.of("status", "error", "error", "owner user not found", "owner_user_id", ownerUserId);
        }
        repository.savePage(new Page(pageId, title, ownerUserId, category));
        return Map.of("status", "created", "page_id", pageId);
    }

    public Map<String, String> addInterestToUser(String userId, String interestId) {
        Optional<User> user = repository.getUser(userId);
        if (user.isEmpty()) {
            return Map.of("status", "error", "error", "user not found", "user_id", userId);
        }
        if (repository.getInterest(interestId).isEmpty()) {
            return Map.of("status", "error", "error", "interest not found", "interest_id", interestId);
        }
        user.get().addInterest(interestId);
        return Map.of("status", "ok", "user_id", userId, "interest_id", interestId);
    }

    public Map<String, String> joinCommunity(String userId, String communityId) {
        Optional<User> user = repository.getUser(userId);
        Optional<Community> community = repository.getCommunity(communityId);
        if (user.isEmpty() || community.isEmpty()) {
            return Map.of("status", "error", "error", "user or community not found");
        }
        user.get().joinCommunity(communityId);
        community.get().addMember(userId);
        return Map.of("status", "ok", "user_id", userId, "community_id", communityId);
    }

    public Map<String, String> followPage(String userId, String pageId) {
        Optional<User> user = repository.getUser(userId);
        Optional<Page> page = repository.getPage(pageId);
        if (user.isEmpty() || page.isEmpty()) {
            return Map.of("status", "error", "error", "user or page not found");
        }
        user.get().followPage(pageId);
        page.get().addFollower(userId);
        return Map.of("status", "ok", "user_id", userId, "page_id", pageId);
    }

    public Map<String, String> platformSnapshot() {
        int userCount = repository.listUsers().size();
        int communityCount = repository.listCommunities().size();
        int interestCount = repository.listInterests().size();
        int pageCount = repository.listPages().size();

        int memberships = 0;
        int follows = 0;
        int userInterests = 0;
        for (User user : repository.listUsers()) {
            memberships += user.getCommunityIds().size();
            follows += user.getFollowedPageIds().size();
            userInterests += user.getInterestIds().size();
        }

        Map<String, String> snapshot = new HashMap<>();
        snapshot.put("users", String.valueOf(userCount));
        snapshot.put("communities", String.valueOf(communityCount));
        snapshot.put("interests", String.valueOf(interestCount));
        snapshot.put("pages", String.valueOf(pageCount));
        snapshot.put("memberships", String.valueOf(memberships));
        snapshot.put("follows", String.valueOf(follows));
        snapshot.put("user_interest_links", String.valueOf(userInterests));
        return snapshot;
    }
}
