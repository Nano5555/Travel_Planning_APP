package com.example.sprintproject.view;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.BR;
import com.example.sprintproject.R;
import com.example.sprintproject.databinding.ActivityTravelCommunityBinding;
import com.example.sprintproject.model.AccommodationsReservation;
import com.example.sprintproject.model.DateCalculation;
import com.example.sprintproject.model.DiningReservation;
import com.example.sprintproject.model.TravelLog;
import com.example.sprintproject.model.User;
import com.example.sprintproject.viewmodel.TravelCommunityViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

import java.util.Calendar;

public class TravelCommunityActivity extends AppCompatActivity {
    private DatePickerDialog startDatePickerDialog;
    private DatePickerDialog endDatePickerDialog;
    private TravelCommunityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTravelCommunityBinding binding = ActivityTravelCommunityBinding
                .inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(TravelCommunityViewModel.class);

        binding.setVariable(BR.TravelCommunityViewModel, viewModel);
        binding.setLifecycleOwner(this);

        ListView listView = findViewById(R.id.travelList);
        viewModel.getPosts().observe(this, travelPosts -> {
            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                    TravelCommunityActivity.this,
                    android.R.layout.simple_list_item_1, viewModel.postsToArray());
            listView.setAdapter(arrayAdapter);
            setListViewHeightBasedOnChildren(listView);
        }
        );
        CardView postInputField = findViewById(R.id.postInputField);
        MaterialButton travelNoteButton = findViewById(R.id.travelNoteButton);
        travelNoteButton.setOnClickListener(view -> {
            if (postInputField.getVisibility() == View.GONE) {
                postInputField.setVisibility(View.VISIBLE);
            } else {
                postInputField.setVisibility(View.GONE);
            }
        });
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        Button startDateInput = findViewById(R.id.startTravelInput);
        DatePickerDialog.OnDateSetListener startDatePickerListener
                = (view, year1, month1, day1) -> {
                    month1 = month1 + 1;
                    String date = String.format("%s %s %s",
                        DateCalculation.toMonth(month1), day1, year1);
                    viewModel.getStartDate().setValue(date);
                };
        startDatePickerDialog = new DatePickerDialog(TravelCommunityActivity.this,
                startDatePickerListener, year, month, day);
        viewModel.getStartDate().setValue(DateCalculation.getTodayDate());
        startDateInput.setOnClickListener(v -> startDatePickerDialog.show());
        Button endDateInput = findViewById(R.id.endTravelInput);
        DatePickerDialog.OnDateSetListener endDatePickerListener =
                (view, year12, month12, day12) -> {
                month12 = month12 + 1;
                String date = String.format("%s %s %s",
                        DateCalculation.toMonth(month12), day12, year12);
                viewModel.getEndDate().setValue(date);
            };
        endDatePickerDialog = new DatePickerDialog(TravelCommunityActivity.this,
                endDatePickerListener, year, month, day);
        viewModel.getEndDate().setValue(DateCalculation.getTodayDate());
        endDateInput.setOnClickListener(v -> endDatePickerDialog.show());
        Spinner destinationInput = findViewById(R.id.destinationInput);
        ArrayAdapter<String> destinationAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                viewModel.getDestinationList());
        destinationInput.setAdapter(destinationAdapter);
        destinationInput.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                TravelLog d = User.getCurrentUser().getVacation().getTrips().get(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        Spinner accommodationInput = findViewById(R.id.accommodationsInput);
        ArrayAdapter<String> accommodationAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                viewModel.getAccommodationList());
        accommodationInput.setAdapter(accommodationAdapter);
        accommodationInput.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                AccommodationsReservation d = (AccommodationsReservation)
                        User.getCurrentUser().getAccommodationReservation().get(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        RatingBar accommodationRating = findViewById(R.id.accommodationRating);
        Spinner diningInput = findViewById(R.id.diningReservationInput);
        ArrayAdapter<String> diningAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                viewModel.getDiningReservationList());
        diningInput.setAdapter(diningAdapter);
        diningInput.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                DiningReservation d = (DiningReservation)
                        User.getCurrentUser().getDiningReservation().get(position);
                System.out.println(d.getLocation());
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        RatingBar diningRating = findViewById(R.id.diningRating);
        EditText note = findViewById(R.id.tripNotesInput);
        Button addPostButton = findViewById(R.id.addTravelPost);
        addPostButton.setOnClickListener(v -> {
            String result = viewModel.addPost(
                    destinationInput.getSelectedItem().toString(),
                    diningInput.getSelectedItem().toString(), diningRating.getRating(),
                    accommodationInput.getSelectedItem().toString(),
                    accommodationRating.getRating(),
                    note.getText().toString().trim());
            if (result.isEmpty()) {
                postInputField.setVisibility(View.GONE);
            } else {
                Toast.makeText(TravelCommunityActivity.this,
                        result, Toast.LENGTH_SHORT).show();
            }
        });
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.bottom_travel);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.bottom_logistics) {
                return true; // Stay on the current screen
            } else if (item.getItemId() == R.id.bottom_dining) {
                startActivity(new Intent(getApplicationContext(),
                        DiningEstablishmentsActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_accommodations) {
                startActivity(new Intent(getApplicationContext(), AccommodationsActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_destinations) {
                startActivity(new Intent(getApplicationContext(), DestinationActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_travel) {
                startActivity(new Intent(getApplicationContext(), TravelCommunityActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            }
            return false; // Return false if no item is selected
        });
    }
    public void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null) {
            // pre-condition
            return;
        }
        int totalHeight = 0;
        for (int i = 0; i < listAdapter.getCount(); i++) {
            View listItem = listAdapter.getView(i, null, listView);
            listItem.measure(0, 0);
            totalHeight += listItem.getMeasuredHeight() + 200;
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() * (listAdapter.getCount() - 1));
        listView.setLayoutParams(params);
        listView.requestLayout();
    }

}