package com.example.sprintproject.model;

import androidx.annotation.Nullable;

public class AccommodationsReservation extends Reservation {
    private final String numberOfRooms;
    private final String roomType;
    private final String location;
    public AccommodationsReservation(String checkInDate, String checkOutDate, String location,
                                     String numberOfRooms, String roomType) {
        super(checkInDate, checkOutDate, null, null); // check here
        this.numberOfRooms = numberOfRooms;
        this.roomType = roomType;
        this.location = location;
    }

    public String getNumberOfRooms() {
        return numberOfRooms;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getLocation() {
        return location; }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (super.equals(obj)) {
            if (obj instanceof AccommodationsReservation) {
                AccommodationsReservation accommodationsReservation =
                        (AccommodationsReservation) obj;
                return this.numberOfRooms == accommodationsReservation.numberOfRooms
                        && this.roomType.equals(accommodationsReservation.roomType);
            }
        }
        return false;
    }
}
