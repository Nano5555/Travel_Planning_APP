package com.example.sprintproject.view;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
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
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.BR;
import com.example.sprintproject.R;
import com.example.sprintproject.databinding.ActivityDiningEstablishmentsScreenBinding;
import com.example.sprintproject.model.DateCalculation;
import com.example.sprintproject.model.Reservation;
import com.example.sprintproject.model.ReservationSortingByCheckInDate;
import com.example.sprintproject.model.ReservationSortingByCheckInTime;
import com.example.sprintproject.model.User;
import com.example.sprintproject.viewmodel.DiningScreenViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class DiningEstablishmentsActivity extends AppCompatActivity {
    private DiningScreenViewModel viewModel;
    private DatePickerDialog datePickerDialog;
    private TimePickerDialog timePickerDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDiningEstablishmentsScreenBinding binding =
                ActivityDiningEstablishmentsScreenBinding.inflate(
                        getLayoutInflater()
                );
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).
                get(DiningScreenViewModel.class);
        binding.setVariable(BR.DiningScreenViewModel, viewModel);
        binding.setLifecycleOwner(this);

        initPicker();

        Spinner sortingOption = findViewById(R.id.sortingOption);
        String[] option = new String[]{"Time", "Date"};
        ArrayAdapter<String> optionAdapter = new ArrayAdapter<>(DiningEstablishmentsActivity.this,
                android.R.layout.simple_spinner_dropdown_item, option);
        sortingOption.setAdapter(optionAdapter);
        sortingOption.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    viewModel.changeSortingStyle(
                            new ReservationSortingByCheckInTime());
                } else {
                    viewModel.changeSortingStyle(
                            new ReservationSortingByCheckInDate());
                }
                User.getCurrentUser().sortDiningReservation();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        Button openReservationForm = findViewById(R.id.openReservationForm);
        View reservationForm = findViewById(R.id.inputReservationInfo);
        openReservationForm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (reservationForm.getVisibility() == View.GONE) {
                    reservationForm.setVisibility(View.VISIBLE);
                } else {
                    reservationForm.setVisibility(View.GONE);
                }
            }
        });


        EditText dateButton = findViewById(R.id.editDate);
        dateButton.setFocusable(false);
        dateButton.setClickable(true);
        dateButton.setCursorVisible(false);
        dateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datePickerDialog.show();
            }
        });

        EditText timeButton = findViewById(R.id.editTime);
        timeButton.setFocusable(false);
        timeButton.setClickable(true);
        timeButton.setCursorVisible(false);
        timeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                timePickerDialog.show();
            }
        });

        EditText locationField = findViewById(R.id.editLocation);
        EditText websiteField = findViewById(R.id.editWebsite);

        ListView reservationsList = findViewById(R.id.diningReservations);
        viewModel.getReservations().observe(this, new Observer<List<Reservation>>() {
                @Override
                public void onChanged(List<Reservation> reservations) {
                    ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                            DiningEstablishmentsActivity.this,
                            android.R.layout.simple_list_item_1, viewModel.reservationToArrays());
                    reservationsList.setAdapter(arrayAdapter);
                    setListViewHeightBasedOnChildren(reservationsList);
                }
            }
        );

        Button addReservation = findViewById(R.id.addReservation);
        addReservation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result = viewModel.addReservation(locationField.getText().toString().trim(),
                        websiteField.getText().toString().trim());
                if (result.isEmpty()) {
                    ArrayAdapter<String> newArrayAdapter = new ArrayAdapter<>(
                            DiningEstablishmentsActivity.this,
                            android.R.layout.simple_list_item_1, viewModel.reservationToArrays());
                    reservationsList.setAdapter(newArrayAdapter);
                    reservationForm.setVisibility(View.GONE);
                } else {
                    Toast.makeText(DiningEstablishmentsActivity.this,
                            result, Toast.LENGTH_SHORT).show();
                }
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.bottom_dining);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.bottom_logistics) {
                startActivity(new Intent(getApplicationContext(), LogisticsActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_dining) {
                return true; // Stay on the current screen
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

    private void initPicker() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);


        DatePickerDialog.OnDateSetListener dateSetListener = new
                DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int day) {
                    month = month + 1;
                    String date = String.format("%s %s %s",
                            DateCalculation.toMonth(month), day, year);
                    viewModel.updateReservationDate(date);
                }
            };

        datePickerDialog = new DatePickerDialog(this, dateSetListener, year, month, day);


        TimePickerDialog.OnTimeSetListener timeSetListener = new
                TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                System.out.println(minute);
                String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                viewModel.setReservationTime(time);
            }
        };

        timePickerDialog = new TimePickerDialog(
                this, timeSetListener, Calendar.HOUR_OF_DAY, Calendar.MINUTE, true);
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
            totalHeight += listItem.getMeasuredHeight();
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() * (listAdapter.getCount() - 1));
        listView.setLayoutParams(params);
        listView.requestLayout();
    }
}
