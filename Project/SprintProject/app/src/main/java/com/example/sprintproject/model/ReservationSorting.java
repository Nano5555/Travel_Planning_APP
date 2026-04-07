package com.example.sprintproject.model;


import java.util.List;

public interface ReservationSorting {
    public List<Reservation> sort(List<Reservation> reservations);

    public double compareReservation(Reservation reservation1, Reservation reservation2);
}
