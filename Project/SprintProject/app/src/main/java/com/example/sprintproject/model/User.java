package com.example.sprintproject.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {
    private static User currentUser;
    private final String username;
    private final String password;
    private Vacation vacation;

    private List<Reservation> diningReservation;

    private ReservationSorting diningReservationSorting;

    private List<Reservation> accommodationsReservation;

    private ReservationSorting accommodationsReservationSorting;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.diningReservationSorting = new ReservationSortingByCheckInTime();
        this.diningReservation = new ArrayList<>();
        this.accommodationsReservationSorting = new ReservationSortingByCheckInDate();
        this.accommodationsReservation = new ArrayList<>();
        vacation = new Vacation();
    }

    public List<Reservation> getDiningReservation() {
        return diningReservation;
    }

    public ReservationSorting getDiningReservationSorting() {
        return diningReservationSorting;
    }

    public void sortDiningReservation() {
        diningReservation = diningReservationSorting.sort(diningReservation);
    }

    public void setDiningReservationSorting(ReservationSorting diningReservationSorting) {
        this.diningReservationSorting = diningReservationSorting;
    }

    public List<Reservation> getAccommodationReservation() {
        return accommodationsReservation; }

    public ReservationSorting getAccommodationsReservationSorting() {
        return accommodationsReservationSorting; }

    public void sortAccommodationReservation() {
        accommodationsReservation = accommodationsReservationSorting.
                sort(accommodationsReservation); }

    public void setAccommodationsReservationSorting(ReservationSorting
                                                            accommodataionsReservationSorting) {
        this.accommodationsReservationSorting = accommodataionsReservationSorting;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User currentUser) {
        User.currentUser = currentUser;
    }

    public void addVacation(Vacation vacation) {
        this.vacation = vacation;
    }

    public Vacation getVacation() {
        return vacation;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        User user = (User) o;
        return Objects.equals(username, user.username)
                && Objects.equals(password, user.password);
    }

}
