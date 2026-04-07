package com.example.sprintproject.view;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.R;
import com.example.sprintproject.model.Collaborator;
import com.example.sprintproject.model.CollaboratorListAdapter;
import com.example.sprintproject.model.User;
import com.example.sprintproject.viewmodel.DestinationScreenViewModel;
import com.example.sprintproject.viewmodel.LogisticsScreenViewModel;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;


public class LogisticsActivity extends AppCompatActivity {
    private DestinationScreenViewModel destinationViewModel;
    private PieChart pieChart;
    private LogisticsScreenViewModel logisticsViewModel;
    private ArrayAdapter<String> collaboratorSpinnerAdapter;
    private Collaborator selected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logistics_screen);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.bottom_logistics);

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

        // Initialize ViewModel and UI components for the chart visualization
        destinationViewModel = new ViewModelProvider(this).get(DestinationScreenViewModel.class);
        pieChart = findViewById(R.id.pieChart); // Ensure this ID matches your XML layout
        Button visualizeButton = findViewById(R.id.visualizeButton);

        // Set up the visualize button click listener
        visualizeButton.setOnClickListener(v -> visualizeTripDays());

        // Initialize collaborator button and card view here
        Button addCollaboratorButton = findViewById(R.id.addCollaboratorbutton);
        MaterialCardView collaboratorCard = findViewById(R.id.addCollaboratorcard);
        logisticsViewModel = new ViewModelProvider(this).get(LogisticsScreenViewModel.class);

        //Initialize edittexts
        EditText userIdEditText = findViewById(R.id.collaboratoruserinput);
        Button enterCollaboratorBtn = findViewById(R.id.enterCollaboratorbutton);

        EditText noteEditText = findViewById(R.id.noteInput);
        // Observe the current list of collaborators from the ViewModel
        logisticsViewModel.getCollaborators().observe(this, collaborators -> {
            updateCollaboratorListView(); // Update the displayed list whenever collaborators change
        });

        enterCollaboratorBtn.setOnClickListener(v -> {
            String userId = userIdEditText.getText().toString().trim();
            String note = noteEditText.getText().toString().trim();
            if (userId.isEmpty()) {
                userIdEditText.setError("User ID cannot be empty");
                return;
            }
            // Check if the collaborator already exists
            List<Collaborator> currentCollaborators =
                    logisticsViewModel.getCollaborators().getValue();
            if (currentCollaborators != null
                    && currentCollaborators.stream().anyMatch(c -> c.getUserId().equals(userId))) {
                userIdEditText.setError("Collaborator already exists");
                return;
            }

            // Proceed to add the collaborator
            Collaborator newCollaborator = new Collaborator(userId);

            newCollaborator.setNote(note);
            logisticsViewModel.addCollaborator(newCollaborator);
            userIdEditText.setText(""); // Clear input field after successful addition
            noteEditText.setText("");

            collaboratorCard.setVisibility(View.GONE);
        });

        // Set onClickListener for the add collaborator button
        addCollaboratorButton.setOnClickListener(v -> {
            if (collaboratorCard.getVisibility() == View.GONE) {
                collaboratorCard.setVisibility(View.VISIBLE);
            } else {
                collaboratorCard.setVisibility(View.GONE);
            }
        });

        //initalize notes stuff
        MaterialCardView noteCard = findViewById(R.id.noteCard);
        Button addButton = findViewById(R.id.addNote);
        TextView notesTextView = findViewById(R.id.enterNoteTextView);
        Spinner collaboratorSpinner = findViewById(R.id.collaboratorSpinner);
        EditText editNoteEditText = findViewById(R.id.editNoteEditText);
        Button saveNoteButton = findViewById(R.id.saveNoteButton);
        Button cancelNoteButton = findViewById(R.id.cancelNoteButton);
        List<Collaborator> collaboratorList = fetchCollaborators();

        addButton.setOnClickListener(v -> {
            if (noteCard.getVisibility() == View.GONE) {
                noteCard.setVisibility(View.VISIBLE);
            } else {
                noteCard.setVisibility(View.GONE);
            }
        });
        // Initialize spinner for collaborators
        collaboratorSpinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, new ArrayList<>());
        collaboratorSpinnerAdapter
                .setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        collaboratorSpinner.setAdapter(collaboratorSpinnerAdapter);

        logisticsViewModel.getCollaborators().observe(this, collaborators -> {
            if (collaborators != null) {
                collaboratorList.clear(); // Ensure list is cleared before adding
                collaboratorList.addAll(collaborators); // Update the list
                updateCollaboratorSpinner(collaborators);
            }
        });

        // Handle dropdown selection with empty state check
        collaboratorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (collaboratorList.isEmpty()) {
                    // Do nothing if the list is empty
                    editNoteEditText.setText("");
                    return;
                }

                // Get the selected collaborator and display their note
                selected = collaboratorList.get(position);
                editNoteEditText.setText(selected.getNote());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                editNoteEditText.setText(""); // Clear note field
            }
        });
        // Save Note Button functionality
        saveNoteButton.setOnClickListener(v -> {
            int selectedIndex = collaboratorSpinner.getSelectedItemPosition();

            // Ensure the index is valid before updating
            if (selectedIndex != AdapterView.INVALID_POSITION && !collaboratorList.isEmpty()) {
                // Get the updated note from the EditText
                String updatedNote = editNoteEditText.getText().toString().trim();

                // Set the updated note in the Collaborator object
                selected.setNote(updatedNote);

                updateCollaboratorSpinner(collaboratorList); // Refresh the spinner, if needed
                updateCollaboratorListView();
                // Hide the note card after saving
                noteCard.setVisibility(View.GONE);
                editNoteEditText.setText("");
            }
        });

        // Cancel Note Button functionality
        cancelNoteButton.setOnClickListener(v -> {
            // Clear the EditText and hide the note card
            editNoteEditText.setText("");
            noteCard.setVisibility(View.GONE);
        });

    }

    private void visualizeTripDays() {
        // Observe allotted and planned days from ViewModel
        destinationViewModel.getAllottedDays().observe(this, allottedDays -> {
            destinationViewModel.getPlannedDays().observe(this, plannedDays -> {
                displayPieChart(allottedDays, plannedDays);
            });
        });
    }


    private void displayPieChart(int allottedDays, int plannedDays) {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(allottedDays, "Allotted Days"));
        entries.add(new PieEntry(plannedDays, "Planned Days"));

        // Set an empty string for the dataset label to avoid "Description Label"
        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setSliceSpace(3f); // Adds space between slices
        dataSet.setValueTextSize(14f); // Adjust text size as needed
        dataSet.setValueTextColor(Color.WHITE); // Set text color for slice labels

        // Set custom gray shades for slice colors
        List<Integer> colors = new ArrayList<>();
        colors.add(Color.parseColor("#B0B0B0")); // Light gray
        colors.add(Color.parseColor("#808080")); // Medium gray
        dataSet.setColors(colors);

        // Center labels within the slices
        dataSet.setXValuePosition(PieDataSet.ValuePosition.INSIDE_SLICE);
        dataSet.setYValuePosition(PieDataSet.ValuePosition.INSIDE_SLICE);

        PieData pieData = new PieData(dataSet);
        pieChart.setData(pieData);
        pieChart.getDescription().setEnabled(false);

        // Configure and center the legend
        Legend legend = pieChart.getLegend();
        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false);

        // Refresh chart to display data
        pieChart.invalidate();
    }

    private void updateCollaboratorListView() {
        ListView collaboratorsListView = findViewById(R.id.collaboratorListView);
        CollaboratorListAdapter adapter =
                new CollaboratorListAdapter(this, new ArrayList<>());
        collaboratorsListView.setAdapter(adapter);

        // Observe the LiveData from the ViewModel
        logisticsViewModel.getCollaborators().observe(this, collaborators -> {
            if (collaborators != null) {
                adapter.updateCollaborators(collaborators);
                adapter.notifyDataSetChanged(); // Notify adapter of data changes
            }
        });
    }

    private List<Collaborator> fetchCollaborators() {
        User user = User.getCurrentUser();
        return user.getVacation().getCollaborators();
    }

    private List<String> getCollaboratorNames(List<Collaborator> collaborators) {
        // Extract names for dropdown
        ArrayList list = new ArrayList();
        for (Collaborator elt : collaborators) {
            list.add(elt.getUserId());
        }
        return list;
    }

    private void updateCollaboratorSpinner(List<Collaborator> collaborators) {
        List<String> collaboratorNames = getCollaboratorNames(collaborators);
        collaboratorSpinnerAdapter.clear();
        collaboratorSpinnerAdapter.addAll(collaboratorNames);
        collaboratorSpinnerAdapter.notifyDataSetChanged();
    }

}