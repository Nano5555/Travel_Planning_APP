package com.example.sprintproject.viewmodel;


import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.Collaborator;
import com.example.sprintproject.model.User;
import com.example.sprintproject.model.Vacation;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class LogisticsScreenViewModel extends ViewModel {

    private static final String TAG = "LogisticsScreenViewModel";
    private final DatabaseReference usersRef;
    private final DatabaseReference vacationsRef;
    private final MutableLiveData<List<Collaborator>> collaborators;
    private MutableLiveData<String> addCollaboratorResult = new MutableLiveData<>();

    public LogisticsScreenViewModel() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        usersRef = database.getReference("user");

        // Set vacationsRef to the specific user's vacation node
        String userId = User.getCurrentUser().getUsername();
        vacationsRef = database.getReference("user").child(userId).child("vacation");

        collaborators = new MutableLiveData<>();
        loadCollaborators();
    }


    // LiveData to observe add collaborator result
    public LiveData<String> getAddCollaboratorResult() {
        return addCollaboratorResult;
    }


    private void loadCollaborators() {
        User currentUser = User.getCurrentUser();
        if (currentUser != null) {
            vacationsRef.child("collaborator")
                    .addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            List<Collaborator> collaboratorList = new ArrayList<>();
                            for (DataSnapshot collaboratorSnapshot : snapshot.getChildren()) {
                                Collaborator collaborator = collaboratorSnapshot.
                                        getValue(Collaborator.class);
                                if (collaborator != null) {
                                    collaboratorList.add(collaborator);
                                }
                            }
                            collaborators.setValue(collaboratorList); // Update LiveData
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            Log.e(TAG, "Failed to load collaborators: " + error.getMessage());
                        }
                    });
        }
    }

    public LiveData<List<Collaborator>> getCollaborators() {
        return collaborators;
    }

    public void addCollaborator(Collaborator collaborator) {
        User currentUser = User.getCurrentUser();
        if (currentUser != null) {
            Vacation userVacation = currentUser.getVacation();
            if (userVacation != null) {
                // Check locally if collaborator already exists
                if (userVacation.getCollaborators().stream()
                        .anyMatch(existingCollaborator ->
                                existingCollaborator.getUserId()
                                        .equals(collaborator.getUserId()))) {
                    addCollaboratorResult.setValue("Collaborator already exists.");
                    return;
                }

                // Create a reference to the vacation's collaborators in Firebase
                DatabaseReference collaboratorRef = vacationsRef.child("collaborator");

                // Query Firebase to check if the collaborator already exists
                collaboratorRef.child(collaborator.getUserId())
                        .addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(DataSnapshot dataSnapshot) {
                                if (dataSnapshot.exists()) {
                                    addCollaboratorResult
                                            .setValue("Collaborator already exists in Firebase.");
                                } else {
                                    // Add collaborator to the local list
                                    userVacation.addCollaborator(collaborator);
                                    collaborators.setValue(userVacation.getCollaborators());

                                    // Add the collaborator to Firebase
                                    collaboratorRef.child(collaborator.getUserId())
                                            .setValue(collaborator)
                                            .addOnSuccessListener(aVoid -> {
                                                addCollaboratorResult
                                                        .setValue("Collaborator added successfully.");
                                            })
                                            .addOnFailureListener(e -> {
                                                Log.e(TAG, "Failed to add collaborator: "
                                                        + e.getMessage());
                                                addCollaboratorResult
                                                        .setValue("Failed to add collaborator.");
                                            });
                                }
                            }

                            @Override
                            public void onCancelled(DatabaseError databaseError) {
                                Log.e(TAG, "Database error: " + databaseError.getMessage());
                                addCollaboratorResult
                                        .setValue("Error checking collaborator in Firebase.");
                            }
                        });
            } else {
                addCollaboratorResult.setValue("No vacation found for the user.");
            }
        } else {
            addCollaboratorResult.setValue("No user logged in.");
        }
    }


}
