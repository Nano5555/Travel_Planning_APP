package com.example.sprintproject.model;

import androidx.annotation.Nullable;

public class TravelLog extends DatePlanner {
    private String location;

    public TravelLog(String startDate, String endDate, String location) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof TravelLog) {
            TravelLog log = (TravelLog) obj;
            return (this.startDate.equals(log.startDate)
                    && this.endDate.equals(log.endDate)
                    && this.location.equals(log.location));
        }
        return false;
    }
}
