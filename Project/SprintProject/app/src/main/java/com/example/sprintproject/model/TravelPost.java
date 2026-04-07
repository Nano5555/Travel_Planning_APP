package com.example.sprintproject.model;

public class TravelPost {
    private final String username;
    private final String startDate;
    private final String endDate;
    private final String log;
    private final String dining;

    private final double diningRating;
    private final String accommodations;

    private final double accommodationRating;
    private final String note;

    private TravelPost(TravelPostBuilder builder) {
        if (DateCalculation.getDaysDifferent(builder.endDate, builder.startDate) < 0) {
            throw new IllegalArgumentException("invalid date");
        }
        this.username = builder.username;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.log = builder.log;
        this.dining = builder.dining;
        this.diningRating = builder.diningRating;
        this.accommodations = builder.accommodations;
        this.accommodationRating = builder.accommodationRating;
        this.note = builder.note;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getUsername() {
        return username;
    }

    public String getAccommodations() {
        return accommodations;
    }

    public String getDining() {
        return dining;
    }

    public String getLog() {
        return log;
    }

    public double getDiningRating() {
        return diningRating;
    }

    public double getAccommodationRating() {
        return accommodationRating;
    }

    public String getNote() {
        return note;
    }

    public static class TravelPostBuilder {
        private String username;
        private String startDate;
        private String endDate;
        private String log;
        private String dining;

        private double diningRating;
        private String accommodations;

        private double accommodationRating;
        private String note;

        public TravelPostBuilder setEndDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        public TravelPostBuilder setStartDate(String startDate) {
            this.startDate = startDate;
            return this;

        }

        public TravelPostBuilder setAccommodationRating(double accommodationRating) {
            this.accommodationRating = accommodationRating;
            return this;

        }

        public TravelPostBuilder setAccommodations(String accommodations) {
            this.accommodations = accommodations;
            return this;
        }

        public TravelPostBuilder setDining(String dining) {
            this.dining = dining;
            return this;
        }

        public TravelPostBuilder setDiningRating(double diningRating) {
            this.diningRating = diningRating;
            return this;
        }

        public TravelPostBuilder setLog(String log) {
            this.log = log;
            return this;
        }

        public TravelPostBuilder setNote(String note) {
            if (note == null) {
                throw new IllegalArgumentException("note cannot be null!");
            }
            this.note = note;
            return this;
        }

        public TravelPostBuilder setUsername(String username) {
            if (username == null) {
                throw new IllegalArgumentException("username cannot be null!");
            }
            this.username = username;
            return this;
        }

        public TravelPost build() {
            return new TravelPost(this);
        }
    }
}
