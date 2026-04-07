package com.example.sprintproject.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.DateCalculation;
import com.example.sprintproject.model.DatePlanner;
import com.example.sprintproject.model.FireBaseSingleTon;
import com.example.sprintproject.model.TravelLog;
import com.example.sprintproject.model.User;
import com.example.sprintproject.model.Vacation;
import com.google.firebase.database.DatabaseReference;

public class DestinationScreenViewModel extends ViewModel {
    private final MutableLiveData<String> startDate;
    private final MutableLiveData<String> endDate;
    private final MutableLiveData<String> vacationStartDate;
    private final MutableLiveData<String> vacationEndDate;
    private final MutableLiveData<String> vacationDuration;
    private final MutableLiveData<Integer> numberOfLogs;
    private final DatabaseReference databaseReference;
    private final MutableLiveData<Integer> allottedDays;
    private final MutableLiveData<Integer> plannedDays;


    public DestinationScreenViewModel() {
        databaseReference = FireBaseSingleTon.getInstance().getDatabaseData();
        startDate = new MutableLiveData<>();
        endDate = new MutableLiveData<>();
        numberOfLogs = new MutableLiveData<>(0);
        vacationStartDate = new MutableLiveData<>();
        vacationEndDate = new MutableLiveData<>();
        vacationDuration = new MutableLiveData<>();

        vacationStartDate.setValue(User.getCurrentUser().getVacation().getStartDate());
        vacationEndDate.setValue(User.getCurrentUser().getVacation().getEndDate());
        vacationDuration.setValue(String.valueOf(User.getCurrentUser()
                .getVacation().getDuration()));
        numberOfLogs.setValue(User.getCurrentUser().getVacation().getTrips().size());

        allottedDays = new MutableLiveData<>(User.getCurrentUser().getVacation().getDuration());
        plannedDays = new MutableLiveData<>(calculatePlannedDays());

    }

    private int calculatePlannedDays() {
        int totalPlannedDays = 0;
        for (TravelLog log : User.getCurrentUser().getVacation().getTrips()) {
            String startDate = log.getStartDate();
            String endDate = log.getEndDate();
            totalPlannedDays += DateCalculation.convertDateToDays(endDate)
                    - DateCalculation.convertDateToDays(startDate);
        }
        return totalPlannedDays;
    }

    public void updateVacationStartDate(String date) {
        vacationStartDate.setValue(date);
    }

    public void updateVacationEndDate(String date) {
        vacationEndDate.setValue(date);
    }

    public void updateStartDate(String date) {
        startDate.setValue(date);
    }

    public void updateEndDate(String date) {
        endDate.setValue(date);
    }

    public String[] addVacation(String startDate, String endDate, String duration) {
        String[] status = new String[2];
        Vacation newVacation;
        if (!startDate.isEmpty() && !endDate.isEmpty() && !duration.isEmpty()) {
            Vacation tempVacation = new Vacation(startDate, endDate);
            if (tempVacation.getDuration() != Integer.parseInt(duration)) {
                status[0] = "fail";
                status[1] = "Date and Duration don't match";
                return status;
            }
        }
        if (!startDate.isEmpty() && !endDate.isEmpty()) {
            newVacation = new Vacation(startDate, endDate);
        } else if (!startDate.isEmpty() && !duration.isEmpty()) {
            newVacation = new Vacation(startDate, Integer.parseInt(duration));
        } else if (!endDate.isEmpty() && !duration.isEmpty()) {
            newVacation = new Vacation(Integer.parseInt(duration), endDate);
        } else {
            status[0] = "fail";
            status[1] = "fill out at least 2 field";
            return status;
        }
        if (Integer.parseInt(daysCalculation(newVacation)) > 0) {
            User.getCurrentUser().addVacation(newVacation);
            vacationDuration.setValue(String.valueOf(newVacation.getDuration()));

            databaseReference.child("user").
                    child(User.getCurrentUser().getUsername()).child("vacation")
                    .child("start date").setValue(newVacation.getStartDate());
            databaseReference.child("user").
                    child(User.getCurrentUser().getUsername()).child("vacation")
                    .child("end date").setValue(newVacation.getEndDate());
            databaseReference.child("user").
                    child(User.getCurrentUser().getUsername()).child("vacation")
                    .child("duration").setValue(newVacation.getDuration());
            status[0] = "success";
        } else {
            status[0] = "fail";
            status[1] = "Invalid date";
        }

        return status;
    }

    public void addTravelLog(String startDate, String endDate, String location) {
        TravelLog newTravelLog = new TravelLog(startDate, endDate, location);

        if (!User.getCurrentUser().getVacation().getTrips().contains(newTravelLog)
                && Integer.parseInt(daysCalculation(newTravelLog)) > 0) {

            User.getCurrentUser().getVacation().addTrip(newTravelLog);
            numberOfLogs.postValue(numberOfLogs.getValue() + 1);

            databaseReference.child("destination").
                    child(location).child(User.getCurrentUser().getUsername())
                    .child("start date").setValue(startDate);
            databaseReference.child("destination").
                    child(location).child(User.getCurrentUser().getUsername())
                    .child("end date").setValue(endDate);

            databaseReference.child("user").child(User.getCurrentUser().getUsername())
                    .child("vacation").child("trips")
                    .child(location).setValue(location);
        }
    }

    public String[] travelLogsToArray() {
        String[] returnArray = new String[User.getCurrentUser().getVacation().getTrips().size()];
        for (int i = 0; i < User.getCurrentUser().getVacation().getTrips().size(); i++) {
            TravelLog log = User.getCurrentUser().getVacation().getTrips().get(i);
            returnArray[i] = String.format("%s: %s days",
                    log.getLocation(), daysCalculation(log));
        }
        return returnArray;
    }

    public String daysCalculation(DatePlanner datePlanner) {
        String startDate = datePlanner.getStartDate();
        String endDate = datePlanner.getEndDate();

        return String.valueOf(DateCalculation.convertDateToDays(endDate)
                - DateCalculation.convertDateToDays(startDate));
    }

    public LiveData<String> getVacationDuration() {
        return vacationDuration;
    }


    public LiveData<String> getVacationStartDate() {
        return vacationStartDate;
    }

    public LiveData<String> getVacationEndDate() {
        return vacationEndDate;
    }

    public LiveData<String> getStartDate() {
        return startDate;
    }

    public LiveData<String> getEndDate() {
        return endDate;
    }

    public LiveData<Integer> getNumberOfLogs() {
        return numberOfLogs;
    }

    public LiveData<Integer> getAllottedDays() {
        return allottedDays;
    }

    public LiveData<Integer> getPlannedDays() {
        return plannedDays;
    }

    public void refreshPlannedDays() {
        plannedDays.setValue(calculatePlannedDays());
    }


}