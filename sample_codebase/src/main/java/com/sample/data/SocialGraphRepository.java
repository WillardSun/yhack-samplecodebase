package com.sample.data;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SocialGraphRepository {
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, Community> communities = new HashMap<>();
    private final Map<String, Interest> interests = new HashMap<>();
    private final Map<String, Page> pages = new HashMap<>();

    public void saveUser(User user) {
        users.put(user.getUserId(), user);
    }

    public void saveCommunity(Community community) {
        communities.put(community.getCommunityId(), community);
    }

    public void saveInterest(Interest interest) {
        interests.put(interest.getInterestId(), interest);
    }

    public void savePage(Page page) {
        pages.put(page.getPageId(), page);
    }

    public Optional<User> getUser(String userId) {
        return Optional.ofNullable(users.get(userId));
    }

    public Optional<Community> getCommunity(String communityId) {
        return Optional.ofNullable(communities.get(communityId));
    }

    public Optional<Interest> getInterest(String interestId) {
        return Optional.ofNullable(interests.get(interestId));
    }

    public Optional<Page> getPage(String pageId) {
        return Optional.ofNullable(pages.get(pageId));
    }

    public Collection<User> listUsers() {
        return users.values();
    }

    public Collection<Community> listCommunities() {
        return communities.values();
    }

    public Collection<Interest> listInterests() {
        return interests.values();
    }

    public Collection<Page> listPages() {
        return pages.values();
    }
}
