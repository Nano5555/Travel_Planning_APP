package com.example.sprintproject.model;

import androidx.annotation.Nullable;

public class DiningReservation extends Reservation {
    private final String location;
    private final String website;
    public DiningReservation(String location, String website,
                             String checkInDate, String checkInTime) {
        super(checkInDate, null, checkInTime, null);
        this.location = location;
        this.website = website;
    }

    public String getLocation() {
        return location;
    }

    public String getWebsite() {
        return website;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (super.equals(obj)) {
            if (obj instanceof DiningReservation) {
                DiningReservation diningReservation = (DiningReservation) obj;
                return this.location.equals(diningReservation.location)
                        && this.website.equals(diningReservation.website);
            }
        }
        return false;
    }
}
