package com.example.sprintproject.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReservationSortingByCheckOutDate implements ReservationSorting {
    @Override
    public List<Reservation> sort(List<Reservation> reservations) {
        Reservation[] reservationsArray = reservations.toArray(
                new Reservation[0]);
        boolean swapMade = true;
        while (swapMade) {
            swapMade = false;
            for (int i = 0; i < reservationsArray.length - 1; i++) {
                if (compareReservation(reservationsArray[i], reservationsArray[i + 1]) > 0) {
                    swapIndex(reservationsArray, i, i + 1);
                    swapMade = true;
                }
            }
        }
        return new ArrayList<>(Arrays.asList(reservationsArray));
    }

    @Override
    public double compareReservation(Reservation reservation1, Reservation reservation2) {
        return  DateCalculation.getDaysDifferent(reservation1.getCheckOutDate(),
                reservation2.getCheckOutDate());
    }

    public void swapIndex(Reservation[] reservations, int index1, int index2) {
        Reservation reservation = reservations[index1];
        reservations[index1] = reservations[index2];
        reservations[index2] = reservation;
    }
}
