package com.example.sprintproject;

import static org.junit.Assert.assertEquals;

import com.example.sprintproject.model.TravelLog;
import com.example.sprintproject.model.User;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class TravelLogTests {
    @Test //akhil palli
    public void testUpdateEndDate() {
        String startDate1 = "OCT 27 2024";
        String endDate1 = "OCT 30 2024";
        String location1 = "Atlanta";
        String endDate2 = "NOV 1 2024";
        TravelLog testlog = new TravelLog(startDate1, endDate1, location1);

        testlog.setEndDate(endDate2);

        assertEquals("NOV 1 2024", testlog.getEndDate());

    }

    @Test//isabel rodriguez
    public void testUpdateLocation() {
        String startDate1 = "AUG 8 2024";
        String endDate1 = "SEP 26 2024";
        String location1 = "Florida";
        String location2 = "Georgia";

        TravelLog testLog = new TravelLog(startDate1, endDate1, location1);

        testLog.setLocation(location2);

        assertEquals("Georgia", testLog.getLocation());
    }

    @Test//nguyen nguyen
    public void testForDuplicateLog() {
        String startDate = "OCT 26 2024";
        String endDate = "OCT 26 2025";
        String location = "NewYork";

        User.setCurrentUser(new User("", ""));

        ArrayList<TravelLog> testTravelsLog = new ArrayList<>();
        testTravelsLog.add(new TravelLog(startDate, endDate, location));

        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate, endDate, location));
        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate, endDate, location));

        assertEquals(testTravelsLog, User.getCurrentUser().getVacation().getTrips());
    }

    @Test//nguyen nguyen
    public void testForAddingValidLog() {
        //to be added
        String startDate1 = "OCT 26 2024";
        String endDate1 = "OCT 26 2025";
        String location1 = "NewYork";

        //Not to be added
        String startDate2 = "OCT 26 2025";
        String endDate2 = "OCT 26 2024";
        String location2 = "NewYork";

        ArrayList<TravelLog> testTravelsLog = new ArrayList<>();
        testTravelsLog.add(new TravelLog(startDate1, endDate1, location1));

        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate1, endDate1, location1));
        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate2, endDate2, location2));

        assertEquals(testTravelsLog, User.getCurrentUser().getVacation().getTrips());
    }

    @Before // ryan p
    public void setUp() {
        User.setCurrentUser(new User("user1", "password"));
    }

    @Test // ryan p
    public void testForSingleEntryLog() {
        String startDate = "NOV 1 2024";
        String endDate = "NOV 10 2024";
        String location = "San Francisco";

        User.setCurrentUser(new User("user1", "password"));

        ArrayList<TravelLog> expectedTravelLogs = new ArrayList<>();
        expectedTravelLogs.add(new TravelLog(startDate, endDate, location));

        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate, endDate, location));

        assertEquals(expectedTravelLogs, User.getCurrentUser().getVacation().getTrips());
    }

    @Test // ryan p
    public void testForUniqueAndValidLogs() {
        // Valid log details
        String startDate1 = "DEC 1 2024";
        String endDate1 = "DEC 5 2024";
        String location1 = "Los Angeles";

        // Another valid log details (different location and dates)
        String startDate2 = "DEC 6 2024";
        String endDate2 = "DEC 10 2024";
        String location2 = "San Diego";

        // Invalid log details (end date is before start date)
        String startDate3 = "DEC 10 2024";
        String endDate3 = "DEC 8 2024";
        String location3 = "Los Angeles";

        ArrayList<TravelLog> expectedTravelLogs = new ArrayList<>();
        expectedTravelLogs.add(new TravelLog(startDate1, endDate1, location1));
        expectedTravelLogs.add(new TravelLog(startDate2, endDate2, location2));

        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate1, endDate1, location1));
        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate2, endDate2, location2));
        User.getCurrentUser().getVacation().addTrip(new TravelLog(startDate3, endDate3, location3)); // Should not be added

        assertEquals(expectedTravelLogs, User.getCurrentUser().getVacation().getTrips());
    }

    @Test //tyler chevalier
    public void testUpdateStartDate() {
        String startdate1 = "DEC 11 2024";
        String enddate1 = "Jan 1 2024";
        String locay1 = "NewOrleans";
        String startdate2 = "NOV 11 2024";

        TravelLog testlog = new TravelLog(startdate1, enddate1, locay1);

        testlog.setStartDate(startdate2);

        assertEquals("NOV 11 2024", testlog.getStartDate());
    }
}
