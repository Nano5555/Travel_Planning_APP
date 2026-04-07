package com.example.sprintproject;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.example.sprintproject.model.TravelCommunityPosts;
import com.example.sprintproject.model.TravelPost;
import com.example.sprintproject.model.User;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TravelCommunityDatabaseTests {

    @Mock
    private FirebaseDatabase mockFirebaseDatabase;
    @Mock
    private DatabaseReference mockDatabaseReference;
    
    private TravelCommunityPosts travelCommunityPosts;

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mockFirebaseDatabase.getReference()).thenReturn(mockDatabaseReference);
        User.setCurrentUser(new User("testUser", "password"));
        travelCommunityPosts = TravelCommunityPosts.getInstance();
    }

    @Test
    public void testSingletonInstance() {//nguyen^2
        TravelCommunityPosts instance1 = TravelCommunityPosts.getInstance();
        TravelCommunityPosts instance2 = TravelCommunityPosts.getInstance();
        assertSame("Singleton instances should be the same", instance1, instance2);
    }

    @Test
    public void testAddPost() {//nguyen^2
        TravelPost post = new TravelPost.TravelPostBuilder()
                .setUsername("testUser")
                .setStartDate("NOV 1 2024")
                .setEndDate("NOV 10 2024")
                .setLog("Test Log")
                .setDining("Test Restaurant")
                .setDiningRating(4.5)
                .setAccommodations("Test Hotel")
                .setAccommodationRating(4.0)
                .setNote("Great trip!")
                .build();

        int initialSize = travelCommunityPosts.getPosts().size();
        travelCommunityPosts.addPost(post);

        assertEquals("Post list should increase by 1",
                initialSize + 1,
                travelCommunityPosts.getPosts().size());
        assertTrue("Posts should contain new post",
                travelCommunityPosts.getPosts().contains(post));
    }


    @Test
    public void testGetPosts() {//ryan
        TravelPost post1 = new TravelPost.TravelPostBuilder()
                .setUsername("testUser")
                .setStartDate("NOV 1 2024")
                .setEndDate("NOV 5 2024")
                .setLog("New York")
                .build();

        TravelPost post2 = new TravelPost.TravelPostBuilder()
                .setUsername("testUser")
                .setStartDate("NOV 6 2024")
                .setEndDate("NOV 10 2024")
                .setLog("Los Angeles")
                .build();

        travelCommunityPosts.addPost(post1);
        travelCommunityPosts.addPost(post2);

        assertNotNull("Posts list should not be null", travelCommunityPosts.getPosts());
        assertTrue("Posts should contain added posts",
                travelCommunityPosts.getPosts().contains(post1) &&
                        travelCommunityPosts.getPosts().contains(post2));
    }


    @Test
    public void testPostDates() { //ryan
        TravelPost post = new TravelPost.TravelPostBuilder()
                .setUsername("testUser")
                .setStartDate("NOV 1 2024")
                .setEndDate("NOV 10 2024")
                .setLog("Chicago")
                .build();

        travelCommunityPosts.addPost(post);

        TravelPost retrievedPost = travelCommunityPosts.getPosts()
                .stream()
                .filter(p -> p.getLog().equals("Chicago"))
                .findFirst()
                .orElse(null);

        assertNotNull("Retrieved post should not be null", retrievedPost);
        assertEquals("Start date should match", "NOV 1 2024", retrievedPost.getStartDate());
        assertEquals("End date should match", "NOV 10 2024", retrievedPost.getEndDate());
    }
}