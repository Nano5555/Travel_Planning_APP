package com.example.sprintproject.viewmodel;


import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.AccommodationsReservation;

import com.example.sprintproject.model.FireBaseSingleTon;
import com.example.sprintproject.model.Reservation;
import com.example.sprintproject.model.ReservationSorting;

import com.example.sprintproject.model.User;
import com.google.firebase.database.DatabaseReference;

import java.util.List;

public class AccommodationsScreenViewModel extends ViewModel {
    private final User currentUser = User.getCurrentUser();
    private final DatabaseReference database = FireBaseSingleTon.getInstance().getDatabaseData();
    private final MutableLiveData<List<Reservation>> reservations;
    private final MutableLiveData<String> reservationCheckInDate;
    private final MutableLiveData<String> reservationCheckOutDate;

    public AccommodationsScreenViewModel() {
        reservationCheckInDate = new MutableLiveData<>("");
        reservationCheckOutDate = new MutableLiveData<>("");
        reservations = new MutableLiveData<>(currentUser.getAccommodationReservation());
    }

    //    public void addAccommodation(String checkInTime, String checkOutTime, String location,
    //                                 int numberOfRooms, String roomType) {
    //
    //        AccommodationsReservation newAccommodationReservation =
    //        new AccommodationsReservation(checkInTime,
    //                checkOutTime, location, numberOfRooms, roomType);
    //
    //        if(!currentUser.getAccommodationReservation().contains(newAccommodationReservation)) {
    //            currentUser.getAccommodationReservation().add(newAccommodationReservation);
    //            database.child("user").child(currentUser.getUsername()).child("accommodation").
    //                    child(location).setValue(location);
    //            database.child("Accommodation").child(currentUser.getUsername()).child(location).
    //                    setValue(newAccommodationReservation);
    //            currentUser.sortAccommodationReservation();
    //        }
    //    }

    public String addAccommodation(String location, String numberOfRooms, String roomType) {
        if (location.isEmpty() || reservationCheckInDate.getValue().isEmpty()
                ||  reservationCheckOutDate.getValue().isEmpty() || roomType.isEmpty()
                || numberOfRooms.isEmpty()) {
            return "Please fill out all field";
        }

        AccommodationsReservation newAccommodationReservation = new AccommodationsReservation(
                reservationCheckInDate.getValue(), reservationCheckOutDate.getValue(), location,
                numberOfRooms, roomType);

        if (currentUser.getAccommodationReservation().contains(newAccommodationReservation)) {
            return "Already have this accommodation";
        } else {
            currentUser.getAccommodationReservation().add(newAccommodationReservation);
            currentUser.sortAccommodationReservation();
            reservations.setValue(currentUser.getAccommodationReservation());
            database.child("user").child(currentUser.getUsername()).child("accommodation").
                    child(location).setValue(location);
            database.child("Accommodation").child(currentUser.getUsername()).child(location).
                    setValue(newAccommodationReservation);
            return "";
        }
    }


    public void changeSortingStyle(ReservationSorting sorting) {
        currentUser.setAccommodationsReservationSorting(sorting);
        currentUser.sortAccommodationReservation();
        reservations.setValue(currentUser.getAccommodationReservation());
    }

    public String[] reservationToArrays() {
        String[] returnArray = new String[currentUser.getAccommodationReservation().size()];
        for (int i = 0; i < returnArray.length; i++) {
            AccommodationsReservation accommodationsReservation = (AccommodationsReservation)
                    currentUser.getAccommodationReservation().get(i);
            if (accommodationsReservation.isExpire()
                    && accommodationsReservation.isExpireCheckOut()) {
                returnArray[i] = String.format(
                        "Check In: %s EXPIRED  Check Out: %s EXPIRED  Location: "
                                + "%s Number of Rooms: %s Room Type: %s",
                        accommodationsReservation.getCheckInDate(),
                        accommodationsReservation.getCheckOutDate(),
                        accommodationsReservation.getLocation(),
                        accommodationsReservation.getNumberOfRooms(),
                        accommodationsReservation.getRoomType());
            } else if (accommodationsReservation.isExpire()) {
                returnArray[i] = String.format(
                        "Check In: %s EXPIRED  Check Out: %s  Location: "
                                + "%s Number of Rooms: %s Room Type: %s",
                        accommodationsReservation.getCheckInDate(),
                        accommodationsReservation.getCheckOutDate(),
                        accommodationsReservation.getLocation(),
                        accommodationsReservation.getNumberOfRooms(),
                        accommodationsReservation.getRoomType());
            } else if (accommodationsReservation.isExpireCheckOut()) {
                returnArray[i] = String.format(
                        "Check In: %s  Check Out: %s EXPIRED Location: "
                                + "%s Number of Rooms: %s Room Type: %s",
                        accommodationsReservation.getCheckInDate(),
                        accommodationsReservation.getCheckOutDate(),
                        accommodationsReservation.getLocation(),
                        accommodationsReservation.getNumberOfRooms(),
                        accommodationsReservation.getRoomType());
            } else {
                returnArray[i] = String.format(
                        "Check In: %s  Check Out: %s  Location: "
                                + "%s Number of Rooms: %s Room Type: %s",
                        accommodationsReservation.getCheckInDate(),
                        accommodationsReservation.getCheckOutDate(),
                        accommodationsReservation.getLocation(),
                        accommodationsReservation.getNumberOfRooms(),
                        accommodationsReservation.getRoomType());
            }
        }
        return returnArray;
    }

    public MutableLiveData<List<Reservation>> getReservations() {
        return reservations;
    }

    public void updateReservationCheckInDate(String newReservation) {
        reservationCheckInDate.setValue(newReservation);
    }

    public void updateReservationCheckOutDate(String newReservation) {
        reservationCheckOutDate.setValue(newReservation);
    }
}
