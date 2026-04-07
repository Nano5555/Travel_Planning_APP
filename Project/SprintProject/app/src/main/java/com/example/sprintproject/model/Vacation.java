package com.example.sprintproject.model;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Vacation extends DatePlanner {
    private final ArrayList<TravelLog> trips = new ArrayList<>();
    private final ArrayList<Collaborator> collaborators = new ArrayList<>();
    private int duration;

    public Vacation() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        String todayDate = String.format("%s %s %s", DateCalculation.toMonth(month + 1), day, year);

        startDate = todayDate;
        endDate = todayDate;
        duration = 0;
    }

    public Vacation(String startDate, String endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.duration = DateCalculation.getDaysDifferent(endDate, startDate);
    }

    public Vacation(String startDate, int duration) {
        this.startDate = startDate;
        this.duration = duration;
        this.endDate = DateCalculation.convertDaysToDate(
                DateCalculation.convertDateToDays(startDate) + duration);
    }

    public Vacation(int duration, String endDate) {
        this.duration = duration;
        this.endDate = endDate;
        this.startDate = DateCalculation.convertDaysToDate(
                DateCalculation.convertDateToDays(endDate) - duration);
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
        this.endDate = DateCalculation.convertDaysToDate(
                DateCalculation.convertDateToDays(this.startDate) + duration);
    }

    public ArrayList<TravelLog> getTrips() {
        return trips;
    }

    public void addTrip(TravelLog log) {
        if (!trips.contains(log)) {
            if (!(DateCalculation.convertDateToDays(log.getStartDate())
                    > DateCalculation.convertDateToDays(log.getEndDate()))) {
                trips.add(log);
            }
        }

    }
    public List<Collaborator> getCollaborators() {
        return collaborators;
    }

    public void addCollaborator(Collaborator collaborator) {
        if (!collaborators.contains(collaborator)) {
            collaborators.add(collaborator);
        }
    }

    public void removeCollaborator(Collaborator collaborator) {
        collaborators.remove(collaborator);
    }

}
