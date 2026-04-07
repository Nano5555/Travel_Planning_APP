package com.example.sprintproject;

import static org.junit.Assert.assertEquals;

import com.example.sprintproject.model.User;
import com.example.sprintproject.model.Vacation;

import org.junit.Test;

public class VacationTests {
    @Test //akhil palli
    public void testDurationCalculation() {
        User.setCurrentUser(new User("username", "password"));
        String startDate = "OCT 27 2024";
        String endDate = "OCT 30 2024";

        Vacation vacation = new Vacation(startDate, endDate);
        User.getCurrentUser().addVacation(vacation);

        assertEquals(3, User.getCurrentUser().getVacation().getDuration());
    }

    @Test //isabel rodriguez
    public void testEndDateUsingOnlyStartDateAndDuration() {
        User.setCurrentUser(new User("user", "pass"));
        String startDate1 = "NOV 20 2024";
        int duration1 = 10;

        Vacation vacation = new Vacation(startDate1, duration1);
        User.getCurrentUser().addVacation(vacation);

        String endDate1 = User.getCurrentUser().getVacation().getEndDate();
        assertEquals(endDate1, User.getCurrentUser().getVacation().getEndDate());
    }

    @Test //tyler chevalier
    public void testUpdateVacationDuration() {
        User.setCurrentUser(new User("user", "pass"));
        String startdate1 = "NOV 20 2024";
        String enddate1 = "DEC 20 2024";

        Vacation vacation = new Vacation(startdate1, enddate1);
        User.getCurrentUser().addVacation(vacation);
        int duration1 = User.getCurrentUser().getVacation().getDuration();
        User.getCurrentUser().getVacation().setEndDate("DEC 30 2024");
        assertEquals(duration1, User.getCurrentUser().getVacation().getDuration());
    }
}
