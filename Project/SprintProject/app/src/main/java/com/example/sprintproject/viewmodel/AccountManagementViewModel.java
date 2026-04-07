package com.example.sprintproject.viewmodel;

import android.graphics.Color;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.AccommodationsReservation;
import com.example.sprintproject.model.DateCalculation;
import com.example.sprintproject.model.DiningReservation;
import com.example.sprintproject.model.FireBaseSingleTon;
import com.example.sprintproject.model.TravelCommunityPosts;
import com.example.sprintproject.model.TravelLog;
import com.example.sprintproject.model.TravelPost;
import com.example.sprintproject.model.User;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class AccountManagementViewModel extends ViewModel {
    private final DatabaseReference databaseReference;
    private final MutableLiveData<Integer> visibilityMutableLiveData;
    private final MutableLiveData<String> errorMessage;
    private final MutableLiveData<Integer> backgroundColor;
    private final MutableLiveData<Boolean> accessGranted;
    private final ArrayList<User> allUser;

    public AccountManagementViewModel() {
        databaseReference = FireBaseSingleTon.getInstance().getDatabaseData();
        errorMessage = new MutableLiveData<>();
        visibilityMutableLiveData = new MutableLiveData<>(View.INVISIBLE);
        backgroundColor = new MutableLiveData<>(Color.parseColor("#ffb4b4"));
        accessGranted = new MutableLiveData<>();
        allUser = new ArrayList<>();

        databaseReference.child("user").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot d : snapshot.getChildren()) {
                    User user = new User(d.getKey(), (String) d.child("password").getValue());
                    allUser.add(user);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    public void createAccount(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            errorMessage.setValue("Please enter both username and password");
            visibilityMutableLiveData.setValue(View.VISIBLE);
            backgroundColor.setValue(Color.parseColor("#ffb4b4"));
            return;
        }
        User newUser = new User(username, password);
        if (allUser.contains(newUser)) {
            errorMessage.setValue("Account already exists");
            backgroundColor.setValue(Color.parseColor("#ffb4b4"));
        } else {
            errorMessage.setValue("Successfully created account");
            databaseReference.child("user").child(username).child("password").setValue(password);
            databaseReference.child("user").child(username).child("vacation").
                    child("start date").setValue(newUser.getVacation().getStartDate());
            databaseReference.child("user").child(username).child("vacation").
                    child("end date").setValue(newUser.getVacation().getEndDate());
            databaseReference.child("user").child(username).child("vacation").
                    child("duration").setValue(newUser.getVacation().getDuration());
            for (TravelLog log : newUser.getVacation().getTrips()) {
                databaseReference.child("user").child(username).child("vacation").
                        child("trips").child(log.getLocation()).setValue(log.getLocation());
            }

            allUser.add(newUser);
            backgroundColor.setValue(Color.GREEN);
        }
        visibilityMutableLiveData.setValue(View.VISIBLE);
    }

    public void login(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            errorMessage.setValue("Please enter both username and password");
            accessGranted.setValue(false);
            backgroundColor.setValue(Color.parseColor("#ffb4b4"));
            visibilityMutableLiveData.setValue(View.VISIBLE);
            return;
        }
        User loginUser = new User(username, password);
        if (!allUser.contains(loginUser)) {
            errorMessage.setValue("Incorrect Credential");
            accessGranted.setValue(false);
            backgroundColor.setValue(Color.parseColor("#ffb4b4"));
            visibilityMutableLiveData.setValue(View.VISIBLE);
        } else {
            errorMessage.setValue("");
            User.setCurrentUser(loginUser);
            DateCalculation.getTodayDate();
            databaseReference.child("TravelCommunityPost").child("posts").
                    addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot d: snapshot.getChildren()) {
                                String user = (String) d.child("username").getValue();
                                String start = (String) d.child("startDate").getValue();
                                String end = (String) d.child("endDate").getValue();
                                String log = (String) d.child("log").getValue();
                                String dining = (String) d.child("dining").getValue();
                                double diningRating =
                                        d.child("diningRating").getValue(Double.class);
                                String accommodation = (String) d.child("accommodation").getValue();
                                double accommodationRating =
                                        d.child("accommodationRating").getValue(Double.class);
                                String note = (String) d.child("note").getValue();
                                TravelPost newPost = new TravelPost.TravelPostBuilder()
                                        .setUsername(user)
                                        .setStartDate(start)
                                        .setEndDate(end)
                                        .setLog(log)
                                        .setDining(dining)
                                        .setDiningRating(diningRating)
                                        .setAccommodations(accommodation)
                                        .setAccommodationRating(accommodationRating).setNote(note)
                                        .build();
                                TravelCommunityPosts.getInstance().addPost(newPost);
                            }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                        } });
            databaseReference.child("user").child(User.getCurrentUser()
                .getUsername()).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        User.getCurrentUser().getVacation().setStartDate(
                                (String) snapshot.child("vacation").
                                        child("start date").getValue());
                        User.getCurrentUser().getVacation().setEndDate(
                                (String) snapshot.child("vacation").
                                        child("end date").getValue());
                        User.getCurrentUser().getVacation().setDuration(
                                ((Long) snapshot.child("vacation").
                                        child("duration").getValue()).intValue());
                        for (DataSnapshot d : snapshot.child("dining").getChildren()) {
                            String diningPlace = (String) d.getValue();
                            databaseReference.child("dining").child(User.
                                            getCurrentUser().getUsername())
                                    .child(diningPlace).addListenerForSingleValueEvent(
                                            new ValueEventListener() {
                                            @Override
                                            public void onDataChange(
                                                    @NonNull DataSnapshot snapshot) {
                                                String website = (String) snapshot.
                                                        child("website").getValue();
                                                String checkInDate = (String) snapshot.
                                                        child("checkInDate").getValue();
                                                String checkInTime = (String) snapshot.
                                                        child("checkInTime").getValue();
                                                User.getCurrentUser().getDiningReservation()
                                                        .add(new DiningReservation(
                                                        diningPlace, website, checkInDate,
                                                                checkInTime));
                                                User.getCurrentUser().sortDiningReservation();
                                            }
                                            @Override
                                            public void onCancelled(
                                                    @NonNull DatabaseError error) { } }); }
                        for (DataSnapshot d : snapshot.child("accommodation").
                                getChildren()) {
                            String location = (String) d.getValue();
                            databaseReference.child("Accommodation").child(User.
                                            getCurrentUser().getUsername())
                                    .child(location).addListenerForSingleValueEvent(
                                            new ValueEventListener() {
                                                @Override
                                                public void onDataChange(
                                                        @NonNull DataSnapshot snapshot) {
                                                    String checkInDate = (String) snapshot.
                                                            child("checkInDate").getValue();
                                                    String checkOutDate = (String) snapshot.
                                                            child("checkOutDate").getValue();
                                                    String numberOfRoom = (String) snapshot
                                                            .child("numberOfRooms").getValue();
                                                    String roomType = (String) snapshot
                                                            .child("roomType").getValue();
                                                    User.getCurrentUser().
                                                            getAccommodationReservation()
                                                            .add(new AccommodationsReservation(
                                                                    checkInDate, checkOutDate,
                                                                    location, numberOfRoom,
                                                                    roomType));
                                                    User.getCurrentUser().sortDiningReservation(); }
                                                @Override
                                                public void onCancelled(
                                                        @NonNull DatabaseError error) { }
                                            }); }
                        for (DataSnapshot d : snapshot.child("vacation").child("trips").
                                getChildren()) {
                            String trip = (String) d.getValue();
                            databaseReference.child("destination").child(trip).
                                    child(User.getCurrentUser().getUsername()).
                                    addListenerForSingleValueEvent(
                                        new ValueEventListener() {
                                            @Override
                                            public void onDataChange(
                                                    @NonNull DataSnapshot snapshot) {
                                                String startDate = (String)
                                                        snapshot.child("start date").getValue();
                                                String endDate = (String)
                                                        snapshot.child("end date").getValue();
                                                TravelLog newTrip =
                                                        new TravelLog(startDate, endDate, trip);
                                                User.getCurrentUser().
                                                        getVacation().getTrips().add(newTrip);
                                                User.getCurrentUser().sortDiningReservation();
                                            }
                                            @Override
                                            public void onCancelled(
                                                    @NonNull DatabaseError error) {
                                            } });
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
            accessGranted.setValue(true);
            visibilityMutableLiveData.setValue(View.INVISIBLE);
        }
    }

    public User getCurrentUser() {
        return User.getCurrentUser();
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public LiveData<Integer> getVisibility() {
        return visibilityMutableLiveData;
    }

    public LiveData<Boolean> getAccess() {
        return accessGranted;
    }

    public LiveData<Integer> getBackgroundColor() {
        return backgroundColor;
    }
}
