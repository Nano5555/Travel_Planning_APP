package com.example.sprintproject.viewmodel;

import android.annotation.SuppressLint;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sprintproject.model.AccommodationsReservation;
import com.example.sprintproject.model.DiningReservation;
import com.example.sprintproject.model.FireBaseSingleTon;
import com.example.sprintproject.model.TravelCommunityPosts;
import com.example.sprintproject.model.TravelLog;
import com.example.sprintproject.model.TravelPost;
import com.example.sprintproject.model.User;

import java.util.List;

public class TravelCommunityViewModel extends ViewModel {
    private final User currentUser = User.getCurrentUser();
    private final MutableLiveData<List<TravelPost>> posts;
    private final MutableLiveData<String> startDate;
    private final MutableLiveData<String> endDate;

    public TravelCommunityViewModel() {
        posts = new MutableLiveData<>(TravelCommunityPosts.getInstance().getPosts());
        startDate = new MutableLiveData<>();
        endDate = new MutableLiveData<>();
    }

    public String addPost(String destination, String dining, float diningRating,
                        String accommodation, float accommodationRating, String note) {
        try {
            TravelPost newPost = new TravelPost.TravelPostBuilder()
                    .setUsername(currentUser.getUsername())
                    .setStartDate(startDate.getValue())
                    .setEndDate(endDate.getValue())
                    .setLog(destination)
                    .setDining(dining)
                    .setDiningRating(diningRating)
                    .setAccommodations(accommodation)
                    .setAccommodationRating(accommodationRating)
                    .setNote(note)
                    .build();
            TravelCommunityPosts.getInstance().addPost(newPost);
            posts.setValue(TravelCommunityPosts.getInstance().getPosts());

            FireBaseSingleTon.getInstance().getDatabaseData().child("TravelCommunityPost")
                    .setValue(TravelCommunityPosts.getInstance());
            return "";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @SuppressLint("DefaultLocale")
    public String[] postsToArray() {
        String[] list = new String[posts.getValue().size()];
        for (int i = 0; i < list.length; i++) {
            TravelPost post = posts.getValue().get(i);
            list[i] = String.format(
                    "User: %s, Start: %s, End: %s, Destination: %s, Dining: %s, DiningRating: %.1f "
                    + "Accommodation: %s, AccommodationRating: %.1f, note: %s",
                    post.getUsername(), post.getStartDate(), post.getEndDate(), post.getLog(),
                    post.getDining(), post.getDiningRating(), post.getAccommodations(),
                    post.getAccommodationRating(), post.getNote());
        }
        return list;
    }

    public LiveData<List<TravelPost>> getPosts() {
        return posts;
    }

    public String[] getDiningReservationList() {
        String[] diningList = new String[currentUser.getDiningReservation().size()];
        for (int i = 0; i < diningList.length; i++) {
            DiningReservation d = (DiningReservation) currentUser.getDiningReservation().get(i);
            diningList[i] = d.getLocation();
        }
        return diningList;
    }

    public String[] getAccommodationList() {
        String[] accommodationList = new String[currentUser.getAccommodationReservation().size()];
        for (int i = 0; i < accommodationList.length; i++) {
            AccommodationsReservation d = (AccommodationsReservation)
                    currentUser.getAccommodationReservation().get(i);
            accommodationList[i] = d.getLocation();
        }
        return accommodationList;
    }

    public String[] getDestinationList() {
        String[] destinationList = new String[currentUser.getVacation().getTrips().size()];
        for (int i = 0; i < destinationList.length; i++) {
            TravelLog d = (TravelLog) currentUser.getVacation().getTrips().get(i);
            destinationList[i] = d.getLocation();
        }
        return destinationList;
    }

    public MutableLiveData<String> getStartDate() {
        return startDate;
    }

    public MutableLiveData<String> getEndDate() {
        return endDate;
    }
}
