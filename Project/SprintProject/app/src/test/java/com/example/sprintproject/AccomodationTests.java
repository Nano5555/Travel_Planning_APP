package com.example.sprintproject;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.example.sprintproject.model.AccommodationsReservation;
import com.example.sprintproject.model.Reservation;
import com.example.sprintproject.model.ReservationSorting;
import com.example.sprintproject.model.ReservationSortingByCheckInDate;
import com.example.sprintproject.model.ReservationSortingByCheckOutDate;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class AccomodationTests {
    @Test //akhil palli
    public void testAccommodationsEquals() {
        String checkInDate = "NOV 10 2024";
        String checkOutDate = "NOV 14 2024";
        String location = "HolidayInn";
        String numberOfRooms = "1";
        String roomType = "Junior Suite";

        AccommodationsReservation accommodationsReservation1 = new AccommodationsReservation(checkInDate, checkOutDate, location, numberOfRooms, roomType);
        AccommodationsReservation accommodationsReservation2 = new AccommodationsReservation(checkInDate, checkOutDate, location, numberOfRooms, roomType);

        assertTrue(accommodationsReservation1.equals(accommodationsReservation2));

    }

    @Test //ryan p
    public void testForReservationDateSortingCheckIn() {
        // Create accommodation reservations with different check-in dates
        AccommodationsReservation reservation1 = new AccommodationsReservation("Nov 10 2024", "Nov 12 2024", "Location1", "2", "Suite");
        AccommodationsReservation reservation2 = new AccommodationsReservation("Oct 10 2024", "Oct 12 2024", "Location2", "2", "Suite");

        List<Reservation> reservationList = new ArrayList<>();
        reservationList.add(reservation1);
        reservationList.add(reservation2);

        ReservationSorting sorting = new ReservationSortingByCheckInDate();

        List<Reservation> sortedReservations = sorting.sort(reservationList);

        List<Reservation> expectedOrder = new ArrayList<>();
        expectedOrder.add(reservation1);
        expectedOrder.add(reservation2);

        assertEquals(expectedOrder, sortedReservations);
    }

    @Test //ryan p
    public void testForReservationDateSortingCheckOut() {
        // Create accommodation reservations with different check-out dates
        AccommodationsReservation reservation1 = new AccommodationsReservation("Nov 10 2024", "Nov 12 2024", "Location1", "2", "Suite");
        AccommodationsReservation reservation2 = new AccommodationsReservation("Oct 10 2024", "Oct 12 2024", "Location2", "2", "Suite");

        List<Reservation> reservationList = new ArrayList<>();
        reservationList.add(reservation1);
        reservationList.add(reservation2);

        // Sort using check-out date
        ReservationSorting sorting = new ReservationSortingByCheckOutDate();

        List<Reservation> sortedReservations = sorting.sort(reservationList);

        List<Reservation> expectedOrder = new ArrayList<>();
        expectedOrder.add(reservation1);
        expectedOrder.add(reservation2);

        assertEquals(expectedOrder, sortedReservations);
    }
}
