package com.example.sprintproject.view;

import android.app.DatePickerDialog;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.BR;
import com.example.sprintproject.R;
import com.example.sprintproject.databinding.ActivityAccommodationsBinding;

import com.example.sprintproject.model.DateCalculation;
import com.example.sprintproject.model.ReservationSortingByCheckInDate;
import com.example.sprintproject.model.ReservationSortingByCheckOutDate;
import com.example.sprintproject.model.User;
import com.example.sprintproject.viewmodel.AccommodationsScreenViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

import java.util.Calendar;

public class AccommodationsActivity extends AppCompatActivity {
    private AccommodationsScreenViewModel viewModel;
    private DatePickerDialog checkInDatePicker;
    private DatePickerDialog checkOutDatePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAccommodationsBinding binding =
                ActivityAccommodationsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).
                get(AccommodationsScreenViewModel.class);
        binding.setVariable(BR.AccountManagementViewModel, viewModel);
        binding.setLifecycleOwner(this);
        ListView reservationsList = findViewById(R.id.accommodationReservation);
        viewModel.getReservations().observe(this, reservations -> {
            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                    AccommodationsActivity.this,
                    android.R.layout.simple_list_item_1, viewModel.reservationToArrays());
            reservationsList.setAdapter(arrayAdapter);
            setListViewHeightBasedOnChildren(reservationsList);
        }
        );
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.bottom_accommodations);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.bottom_logistics) {
                startActivity(new Intent(getApplicationContext(), LogisticsActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_dining) {
                startActivity(new Intent(getApplicationContext(),
                        DiningEstablishmentsActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_accommodations) {
                return true; // Stay on the current screen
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
        Button openCardButton = findViewById(R.id.addAccommodationButton);
        MaterialCardView cardView = findViewById(R.id.inputAccommodationInfo);
        openCardButton.setOnClickListener(view -> {
            if (cardView.getVisibility() == view.GONE) {
                cardView.setVisibility(view.VISIBLE);
            } else {
                cardView.setVisibility(view.GONE);
            }
        });
        Button closeButton = findViewById(R.id.CloseButton);
        closeButton.setOnClickListener(view -> {
            cardView.setVisibility(view.GONE);
        });
        EditText locationInput = findViewById(R.id.locationinput);
        Spinner roomNumberInput = findViewById(R.id.roomNumberinput);
        final int[] roomNumberInt = new int[1];
        Spinner roomTypeInput = findViewById(R.id.roomTypeinput);
        final String[] roomTypeString = new String[1];
        Button createButton = findViewById(R.id.CreateButton);
        Integer[] roomNumberArray = {0, 1, 2, 3, 4, 5};
        ArrayAdapter<Integer> adapter1 = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, roomNumberArray);
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roomNumberInput.setAdapter(adapter1);
        roomNumberInput.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                roomNumberInt[0] = (int) parent.getItemAtPosition(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        String[] suiteArray = {"Junior Suite", "King Suite",
            "Penthouse Suite", "Presidential Suite"};
        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, suiteArray);
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roomTypeInput.setAdapter(adapter2);
        roomTypeInput.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                roomTypeString[0] = parent.getItemAtPosition(position).toString();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        initPicker();
        Spinner sortingOption = findViewById(R.id.sortingOption);
        String[] option = new String[]{"Check In", "Check Out"};
        ArrayAdapter<String> optionAdapter = new ArrayAdapter<>(AccommodationsActivity.this,
                android.R.layout.simple_spinner_dropdown_item, option);
        sortingOption.setAdapter(optionAdapter);
        sortingOption.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    viewModel.changeSortingStyle(new ReservationSortingByCheckInDate());
                } else {
                    viewModel.changeSortingStyle(new ReservationSortingByCheckOutDate());
                }
                User.getCurrentUser().sortAccommodationReservation();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        EditText checkInButton = findViewById(R.id.CheckinInput);
        checkInButton.setFocusable(false);
        checkInButton.setClickable(true);
        checkInButton.setCursorVisible(false);
        checkInButton.setOnClickListener(v -> checkInDatePicker.show());
        EditText checkOutButton = findViewById(R.id.CheckoutInput);
        checkOutButton.setFocusable(false);
        checkOutButton.setClickable(true);
        checkOutButton.setCursorVisible(false);
        checkOutButton.setOnClickListener(v -> checkOutDatePicker.show());
        createButton.setOnClickListener(v -> {
            if (TextUtils.isEmpty(locationInput.getText().toString())
                    || roomNumberInt[0] == 0
                    || roomTypeString[0].isEmpty()) {
                Toast.makeText(AccommodationsActivity.this, "No empty fields allowed",
                        Toast.LENGTH_SHORT).show();
            } else {
                String result = viewModel.addAccommodation(locationInput.
                                getText().toString().trim(),
                        String.valueOf(roomNumberInt[0]), roomTypeString[0]);
                if (result.isEmpty()) {
                    ArrayAdapter<String> newArrayAdapter = new ArrayAdapter<>(
                            AccommodationsActivity.this,
                            android.R.layout.simple_list_item_1, viewModel.reservationToArrays());
                    reservationsList.setAdapter(newArrayAdapter);
                    cardView.setVisibility(View.GONE);
                } else {
                    Toast.makeText(AccommodationsActivity.this,
                            result, Toast.LENGTH_SHORT).show();
                }
                Toast.makeText(AccommodationsActivity.this, "Accommodation made!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void initPicker() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);



        DatePickerDialog.OnDateSetListener checkInSetListener = new
                DatePickerDialog.OnDateSetListener() {
            private final EditText checkInInput = findViewById(R.id.CheckinInput);
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                month = month + 1;
                String date = String.format("%s %s %s",
                        DateCalculation.toMonth(month), day, year);
                viewModel.updateReservationCheckInDate(date);
                checkInInput.setText(date);
            }
        };

        checkInDatePicker = new DatePickerDialog(this, checkInSetListener, year, month, day);

        DatePickerDialog.OnDateSetListener checkOutSetListener = new
                DatePickerDialog.OnDateSetListener() {
            private final EditText checkOutInput = findViewById(R.id.CheckoutInput);
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                month = month + 1;
                String date = String.format("%s %s %s",
                        DateCalculation.toMonth(month), day, year);
                viewModel.updateReservationCheckOutDate(date);
                checkOutInput.setText(date);
            }
        };

        checkOutDatePicker = new DatePickerDialog(this, checkOutSetListener, year, month, day);

    }

    public void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null) {
            return;
        }

        int totalHeight = 0;
        for (int i = 0, len = listAdapter.getCount(); i < len; i++) {
            View listItem = listAdapter.getView(i, null, listView);
            listItem.measure(0, 0);
            totalHeight += listItem.getMeasuredHeight() + 100;
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight
                + (listView.getDividerHeight() * (listAdapter.getCount() - 1));

        listView.setLayoutParams(params);
    }

}


