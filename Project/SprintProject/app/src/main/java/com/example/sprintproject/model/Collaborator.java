package com.example.sprintproject.model;

public class Collaborator {
    private String userId;
    private String note = "";

    public Collaborator() {
    }

    public Collaborator(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
