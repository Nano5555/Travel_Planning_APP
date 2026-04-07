package com.example.sprintproject.model;


import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class FireBaseSingleTon {
    private static volatile FireBaseSingleTon fireBaseSingleTon;
    private DatabaseReference databaseReference;

    private FireBaseSingleTon() {
        databaseReference = FirebaseDatabase.getInstance().getReference();
    }

    public static FireBaseSingleTon getInstance() {
        if (fireBaseSingleTon == null) {
            synchronized (FireBaseSingleTon.class) {
                if (fireBaseSingleTon == null) {
                    fireBaseSingleTon = new FireBaseSingleTon();
                }
            }
        }
        return fireBaseSingleTon;
    }

    public DatabaseReference getDatabaseData() {
        return databaseReference;
    }
}
