package com.example.sprintproject;

import com.example.sprintproject.model.TravelCommunityPosts;
import com.example.sprintproject.model.TravelPost;
import com.example.sprintproject.viewmodel.TravelCommunityViewModel;

import org.junit.Assert;
import org.junit.Test;

public class TravelCommunityTest {

    @Test
    public void testForCorrectDate() { //nguyen^2
        String startDate = "NOV 22 2024";
        String endDate = "NOV 23 2024";
        TravelPost post = new TravelPost.TravelPostBuilder()
                .setStartDate(startDate)
                .setEndDate(endDate)
                .build();
    }

    @Test
    public void testForIncorrectDate() { //nguyen^2
        String startDate = "NOV 23 2024";
        String endDate = "NOV 22 2024";
        Assert.assertThrows(IllegalArgumentException.class, () -> new TravelPost.TravelPostBuilder()
                .setStartDate(startDate)
                .setEndDate(endDate)
                .build());
    }

    @Test
    public void testSetUsername() { //akhil pali
        String username = null;
        Assert.assertThrows(IllegalArgumentException.class, () -> new TravelPost.TravelPostBuilder()
                .setUsername(username)
                .build());
    }

    @Test
    public void testSetNote() { //akhil pali
        String note = null;
        Assert.assertThrows(IllegalArgumentException.class, () -> new TravelPost.TravelPostBuilder()
                .setNote(note)
                .build());
    }
}
