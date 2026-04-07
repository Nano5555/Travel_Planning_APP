package com.example.sprintproject.model;

import java.util.ArrayList;
import java.util.List;

public class TravelCommunityPosts {
    private final List<TravelPost> posts;

    private static volatile TravelCommunityPosts travelCommunityPosts;

    private TravelCommunityPosts() {
        posts = new ArrayList<>();
    }

    public static TravelCommunityPosts getInstance() {
        if (travelCommunityPosts == null) {
            synchronized (FireBaseSingleTon.class) {
                if (travelCommunityPosts == null) {
                    travelCommunityPosts = new TravelCommunityPosts();
                }
            }
        }
        return travelCommunityPosts;
    }

    public void addPost(TravelPost post) {
        posts.add(post);
    }

    public List<TravelPost> getPosts() {
        return posts;
    }

}
