package com.example.sprintproject;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.example.sprintproject.model.DiningReservation;
import com.example.sprintproject.model.Reservation;
import com.example.sprintproject.model.ReservationSorting;
import com.example.sprintproject.model.ReservationSortingByCheckInDate;
import com.example.sprintproject.model.ReservationSortingByCheckInTime;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class DiningTests {
    @Test //akhil palli
    public void testDiningEquals() {
        String location = "location";
        String website = "website";
        String checkInDate = "NOV 10 2024";
        String checkInTime = "2:00";

        DiningReservation diningReservation1 = new DiningReservation(location, website, checkInDate, checkInTime);
        DiningReservation diningReservation2 = new DiningReservation(location, website, checkInDate, checkInTime);


        assertTrue(diningReservation1.equals(diningReservation2));

    }

    @Test //isabel rodriguez
    public void testLocationDiningReservationGetter() {
        DiningReservation reservation = new DiningReservation("Atlanta", "food.com",
                "NOV 20 2024", "12:22");
        assertEquals("Atlanta", reservation.getLocation());
    }

    @Test //isabel rodriguez
    public void testWebsiteDiningReservationGetter() {
        DiningReservation reservation = new DiningReservation("Chicago", "yummy.com",
                "OCT 16 2024", "22:22");
        assertEquals("yummy.com", reservation.getWebsite());
    }

    @Test //nguyen nguyen
    public void testForReservationDateSortingDiningScreen() {
        DiningReservation diningReservation1 = new DiningReservation("location1", "website1.com", "OCT 26 2024", "12:10");
        DiningReservation diningReservation2 = new DiningReservation("location2", "website2.com", "OCT 26 2025", "12:10");
        List<Reservation> diningReservationList = new ArrayList<>();
        diningReservationList.add(diningReservation1);
        diningReservationList.add(diningReservation2);
        ReservationSorting sorting = new ReservationSortingByCheckInDate();
        List<Reservation> sortedReservations = sorting.sort(diningReservationList);

        List<Reservation> diningReservationListCorrect = new ArrayList<>();
        diningReservationListCorrect.add(diningReservation1);
        diningReservationListCorrect.add(diningReservation2);

        assertEquals(diningReservationListCorrect, sortedReservations);
    }

    @Test //nguyen nguyen
    public void testForReservationTimeSortingDiningScreen() {
        DiningReservation diningReservation1 = new DiningReservation("location1", "website1", "OCT 26 2024", "12:10");
        DiningReservation diningReservation2 = new DiningReservation("location2", "website2", "OCT 26 2024", "2:10");
        List<Reservation> diningReservationList = new ArrayList<>();
        diningReservationList.add(diningReservation2);
        diningReservationList.add(diningReservation1);
        ReservationSorting sorting = new ReservationSortingByCheckInTime();
        List<Reservation> sortedReservations = sorting.sort(diningReservationList);

        List<Reservation> diningReservationListCorrect = new ArrayList<>();
        diningReservationListCorrect.add(diningReservation1);
        diningReservationListCorrect.add(diningReservation2);

        assertEquals(diningReservationListCorrect, sortedReservations);
    }
}
