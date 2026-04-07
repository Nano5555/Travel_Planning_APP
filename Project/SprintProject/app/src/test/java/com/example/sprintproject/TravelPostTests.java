package com.example.sprintproject;

import static org.junit.Assert.assertEquals;

import com.example.sprintproject.model.TravelPost;

import org.junit.Test;

public class TravelPostTests {
    @Test
    public void testTravelPostGetStartDate() { // Isabel Rodriguez
        TravelPost travelPost = new TravelPost.TravelPostBuilder()
                .setUsername("isa") // Add required fields
                .setStartDate("NOV 24 2024")
                .setEndDate("NOV 25 2024") // Required to avoid the invalid date exception
                .build();

        assertEquals("NOV 24 2024", travelPost.getStartDate());
    }

    @Test
    public void testTravelPostGetEndDate() { // Isabel Rodriguez
        TravelPost travelPost = new TravelPost.TravelPostBuilder()
                .setUsername("wilson") // Add required fields
                .setStartDate("NOV 24 2024") // Required to avoid invalid date exception
                .setEndDate("DEC 25 2024")
                .build();

        assertEquals("DEC 25 2024", travelPost.getEndDate());
    }

}
