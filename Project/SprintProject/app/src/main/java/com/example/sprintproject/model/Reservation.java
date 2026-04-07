package com.example.sprintproject.model;

import androidx.annotation.Nullable;

import java.util.Objects;

public class Reservation {
    private final String checkInTime;
    private final String checkOutTime;
    private final String checkInDate;
    private final String checkOutDate;

    private final boolean expire;
    private final boolean expireCheckOut;

    public Reservation(String checkInDate, String checkOutDate,
                       String checkInTime, String checkOutTime) {
        this.checkInTime = checkInTime;
        this.checkOutDate = checkOutDate;
        this.checkOutTime = checkOutTime;
        this.checkInDate = checkInDate;

        expire = DateCalculation.getDaysDifferent(checkInDate, DateCalculation.getTodayDate()) < 0;
        expireCheckOut = DateCalculation.getDaysDifferent(checkOutDate,
                DateCalculation.getTodayDate()) < 0;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Reservation)) {
            return false;
        }
        Reservation reservation = (Reservation) obj;
        if (!Objects.equals(checkInTime, reservation.checkInTime)) {
            return false;
        }
        if (!Objects.equals(checkInDate, reservation.checkInDate)) {
            return false;
        }
        if (checkOutDate == null && reservation.checkOutDate != null) {
            return false;
        }
        if (checkOutDate != null && !checkOutDate.equals(reservation.checkOutDate)) {
            return false;
        }
        return Objects.equals(checkOutTime, reservation.checkOutTime);
    }


    public double checkInTimeToNumber() {
        if (checkInTime == null) {
            return 0;
        }
        String[] checkInTimeArray = checkInTime.split(":");
        return Double.parseDouble(checkInTimeArray[0])
                + (Double.parseDouble(checkInTimeArray[1]) / 60);
    }

    public double checkOutTimeToNumber() {
        String[] checkOutTimeArray = checkOutTime.split(":");
        return Double.parseDouble(checkOutTimeArray[0])
                + (Double.parseDouble(checkOutTimeArray[1]) / 60);
    }

    public boolean isExpire() {
        return expire;
    }

    public boolean isExpireCheckOut() {
        return expireCheckOut;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckInTime() {
        return checkInTime;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public String getCheckOutTime() {
        return checkOutTime;
    }


}
