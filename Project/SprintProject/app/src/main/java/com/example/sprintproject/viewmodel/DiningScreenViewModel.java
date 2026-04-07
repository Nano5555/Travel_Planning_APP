package com.example.sprintproject.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.DiningReservation;
import com.example.sprintproject.model.FireBaseSingleTon;
import com.example.sprintproject.model.Reservation;
import com.example.sprintproject.model.ReservationSorting;

import com.example.sprintproject.model.User;

import com.google.firebase.database.DatabaseReference;


import java.util.List;

public class DiningScreenViewModel extends ViewModel {
    private final User currentUser = User.getCurrentUser();
    private final DatabaseReference database = FireBaseSingleTon.getInstance().getDatabaseData();
    private final MutableLiveData<String> reservationDate;
    private final MutableLiveData<String> reservationTime;

    private final MutableLiveData<List<Reservation>> reservations;
    public DiningScreenViewModel() {
        reservationDate = new MutableLiveData<>("");
        reservationTime = new MutableLiveData<>("");
        reservations = new MutableLiveData<>(currentUser.getDiningReservation());
    }

    public String addReservation(String location, String website) {
        if (location.isEmpty() || reservationDate.getValue().isEmpty()
                ||  reservationTime.getValue().isEmpty() || website.isEmpty()) {
            return "Please fill out all field";
        }
        if (!website.contains(".com")) {
            return "Please use a '.com' website";
        }
        DiningReservation newDiningReservation = new DiningReservation(
                location, website, reservationDate.getValue(), reservationTime.getValue());

        if (currentUser.getDiningReservation().contains(newDiningReservation)) {
            return "Already have this reservation";
        } else {
            currentUser.getDiningReservation().add(newDiningReservation);
            currentUser.sortDiningReservation();
            reservations.setValue(currentUser.getDiningReservation());
            database.child("user").child(currentUser.getUsername()).child("dining").
                    child(location).setValue(location);
            database.child("dining").child(currentUser.getUsername()).child(location).
                    setValue(newDiningReservation);
            return "";
        }
    }

    public void changeSortingStyle(ReservationSorting sorting) {
        currentUser.setDiningReservationSorting(sorting);
        currentUser.sortDiningReservation();
        reservations.setValue(currentUser.getDiningReservation());
    }

    public String[] reservationToArrays() {
        String[] returnArray = new String[currentUser.getDiningReservation().size()];
        for (int i = 0; i < returnArray.length; i++) {
            DiningReservation diningReservation = (DiningReservation)
                    currentUser.getDiningReservation().get(i);
            if (diningReservation.isExpire()) {
                returnArray[i] = String.format(
                        "Location: %s  Website: %s  Time: %s  Date: %s EXPIRED",
                        diningReservation.getLocation(), diningReservation.getWebsite(),
                        diningReservation.getCheckInTime(), diningReservation.getCheckInDate());
            } else {
                returnArray[i] = String.format("Location: %s  Website: %s  Time: %s  Date: %s",
                        diningReservation.getLocation(), diningReservation.getWebsite(),
                        diningReservation.getCheckInTime(), diningReservation.getCheckInDate());
            }
        }
        return returnArray;
    }

    public MutableLiveData<List<Reservation>> getReservations() {
        return reservations;
    }

    public void updateReservationDate(String newReservation) {
        reservationDate.setValue(newReservation);
    }

    public LiveData<String> getReservationDate() {
        return reservationDate;
    }

    public void setReservationTime(String newReservationTime) {
        reservationTime.setValue(newReservationTime);
    }

    public LiveData<String> getReservationTime() {
        return reservationTime;
    }
}
