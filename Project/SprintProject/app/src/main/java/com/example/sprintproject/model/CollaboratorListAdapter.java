package com.example.sprintproject.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.sprintproject.R;

import java.util.List;

public class CollaboratorListAdapter extends ArrayAdapter<Collaborator> {

    // Constructor
    public CollaboratorListAdapter(Context context, List<Collaborator> collaborators) {
        super(context, 0, collaborators);
    }

    // Method to update the list of collaborators
    public void updateCollaborators(List<Collaborator> collaborators) {
        clear();  // Clear the existing list
        if (collaborators != null) {
            addAll(collaborators);  // Add new collaborators
        }
        notifyDataSetChanged();  // Notify the adapter that the data set has changed
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).
                    inflate(R.layout.collaborator_item, parent, false);
        }

        // Get the data item for this position
        Collaborator collaborator = getItem(position);

        // Lookup view for data population
        TextView collaboratorName = convertView.findViewById(R.id.collaboratorName);
        TextView collaboratorNote = convertView.findViewById(R.id.collaboratorNote);

        // Populate the data into the template view using the data object
        if (collaborator != null) {
            collaboratorName.setText(collaborator.getUserId());
            collaboratorNote.setText(collaborator.getNote());
        }

        // Return the completed view to render on screen
        return convertView;
    }
}
