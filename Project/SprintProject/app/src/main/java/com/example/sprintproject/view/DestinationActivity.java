package com.example.sprintproject.view;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.BR;
import com.example.sprintproject.R;
import com.example.sprintproject.databinding.ActivityDestinationScreenBinding;
import com.example.sprintproject.viewmodel.DestinationScreenViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Calendar;


public class DestinationActivity extends AppCompatActivity {
    private DatePickerDialog startDatePickerDialog;
    private DatePickerDialog endDatePickerDialog;
    private DatePickerDialog vacationStartDatePickerDialog;
    private DatePickerDialog vacationEndDatePickerDialog;
    private DestinationScreenViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDestinationScreenBinding binding = ActivityDestinationScreenBinding.inflate(
                getLayoutInflater()
        );
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(DestinationScreenViewModel.class);
        binding.setVariable(BR.DestinationScreenViewModel, viewModel);
        binding.setLifecycleOwner(this);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.bottom_destinations);
        ListView listView = findViewById(R.id.TravelLogDisplay);
        viewModel.getNumberOfLogs().observe(this, new Observer<Integer>() {
            @Override
            public void onChanged(Integer integer) {
                ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                        DestinationActivity.this,
                        android.R.layout.simple_list_item_1, viewModel.travelLogsToArray());
                listView.setAdapter(arrayAdapter);
                setListViewHeightBasedOnChildren(listView);
            }
        });
        initDatePicker();
        Button startDateButton = findViewById(R.id.EstimatedStartButton);
        Button endDateButton = findViewById(R.id.EstimatedEndButton);
        startDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startDatePickerDialog.show();
            }
        });
        endDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                endDatePickerDialog.show();
            }
        });
        Button submitButton = findViewById(R.id.submit_button);
        Button cancelButton = findViewById(R.id.cancel_button);
        EditText travelLocationInput = findViewById(R.id.TravelLocationEditText);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(travelLocationInput.getText().toString())
                        || TextUtils.isEmpty(startDateButton.getText().toString())
                        || TextUtils.isEmpty(endDateButton.getText().toString())) {
                    Toast.makeText(DestinationActivity.this, "No empty fields allowed",
                            Toast.LENGTH_SHORT).show();
                } else {
                    viewModel.addTravelLog(
                            startDateButton.getText().toString(),
                            endDateButton.getText().toString(),
                            travelLocationInput.getText().toString());
                }
            }
        });
        cancelButton.setOnClickListener(v -> {
            EditText travelLocationInput1 = findViewById(R.id.TravelLocationEditText);
            travelLocationInput1.setText("");
            viewModel.updateStartDate(getTodayDate());
            viewModel.updateStartDate(getTodayDate());
        });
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
                startActivity(new Intent(getApplicationContext(), AccommodationsActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            } else if (item.getItemId() == R.id.bottom_destinations) {
                return true; // Stay on the current screen
            } else if (item.getItemId() == R.id.bottom_travel) {
                startActivity(new Intent(getApplicationContext(), TravelCommunityActivity.class));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                return true;
            }
            return false; // Return false if no item is selected
        });
        View logTravelField = findViewById(R.id.logTravelField);
        Button logTravelButton = findViewById(R.id.LogTravelButton);
        logTravelButton.setOnClickListener(view -> {
            if (logTravelField.getVisibility() == View.GONE) {
                logTravelField.setVisibility(View.VISIBLE);
            } else {
                logTravelField.setVisibility(View.GONE);
            }
        });
        View calculateVacationTimeField = findViewById(R.id.calculateVacationTimeField);
        View resultsField = findViewById(R.id.calculateVacationTimeResultField);
        Button calculateVacationTimeButton = findViewById(R.id.calculateVacationTimeButton);
        Button vacationStartDateButton = findViewById(R.id.startDateInput);
        Button vacationEndDateButton = findViewById(R.id.endDateInput);
        EditText vacationDuration = findViewById(R.id.durationInput);
        vacationStartDateButton.setOnClickListener(v -> vacationStartDatePickerDialog.show());
        vacationEndDateButton.setOnClickListener(v -> vacationEndDatePickerDialog.show());
        calculateVacationTimeButton.setOnClickListener(view -> {
            if (resultsField.getVisibility() == View.VISIBLE) {
                resultsField.setVisibility(View.GONE);
            } else if (calculateVacationTimeField.getVisibility() == View.GONE) {
                calculateVacationTimeField.setVisibility(View.VISIBLE);
            } else {
                calculateVacationTimeField.setVisibility(View.GONE);
            }
        });
        Button submitTimeButton = findViewById(R.id.submitTimeButton);
        submitTimeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String[] addStatus = viewModel.addVacation(
                        vacationStartDateButton.getText().toString(),
                        vacationEndDateButton.getText().toString(),
                        vacationDuration.getText().toString().trim());
                if (addStatus[0].equals("success")) {
                    if (resultsField.getVisibility() == View.GONE) {
                        calculateVacationTimeField.setVisibility(View.GONE);
                        resultsField.setVisibility(View.VISIBLE);
                    } else {
                        resultsField.setVisibility(View.GONE);
                    }
                } else {
                    Toast.makeText(DestinationActivity.this, addStatus[1],
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        Button backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resultsField.setVisibility(View.GONE);
                calculateVacationTimeField.setVisibility(View.VISIBLE);
            }
        });
    }
    private void initDatePicker() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog.OnDateSetListener startDatePickerListener = new
                DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                month = month + 1;
                String date = String.format("%s %s %s", formatMonth(month), day, year);
                viewModel.updateStartDate(date);
            }
        };

        DatePickerDialog.OnDateSetListener endDatePickerListener = new
                DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                month = month + 1;
                String date = String.format("%s %s %s", formatMonth(month), day, year);
                viewModel.updateEndDate(date);
            }
        };

        DatePickerDialog.OnDateSetListener vacationEndDatePickerListener = new
                DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                month = month + 1;
                String date = String.format("%s %s %s", formatMonth(month), day, year);
                viewModel.updateVacationEndDate(date);
            }
        };

        DatePickerDialog.OnDateSetListener vacationStartDatePickerListener = new
                DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                month = month + 1;
                String date = String.format("%s %s %s", formatMonth(month), day, year);
                viewModel.updateVacationStartDate(date);
            }
        };

        startDatePickerDialog = new DatePickerDialog(
                DestinationActivity.this, startDatePickerListener, year, month, day);
        startDatePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());

        endDatePickerDialog = new DatePickerDialog(this, endDatePickerListener, year, month, day);

        vacationStartDatePickerDialog = new DatePickerDialog(
                this, vacationStartDatePickerListener, year, month, day);
        vacationStartDatePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());

        vacationEndDatePickerDialog = new
                DatePickerDialog(this, endDatePickerListener, year, month, day);
        vacationEndDatePickerDialog = new DatePickerDialog(
                this, vacationEndDatePickerListener, year, month, day);

        viewModel.updateStartDate(getTodayDate());
        viewModel.updateEndDate(getTodayDate());
    }

    private String formatMonth(int month) {
        switch (month) {
        case 2:
            return "FEB";
        case 3:
            return "MAR";
        case 4:
            return "APR";
        case 5:
            return "MAY";
        case 6:
            return "JUN";
        case 7:
            return "JUL";
        case 8:
            return "AUG";
        case 9:
            return "SEP";
        case 10:
            return "OCT";
        case 11:
            return "NOV";
        case 12:
            return "DEC";
        default:
            return "JAN";
        }
    }

    public String getTodayDate() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        return String.format("%s %s %s", formatMonth(month + 1), day, year);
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
            totalHeight += listItem.getMeasuredHeight();
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight
                + (listView.getDividerHeight() * (listAdapter.getCount() - 1));

        listView.setLayoutParams(params);
    }
}
