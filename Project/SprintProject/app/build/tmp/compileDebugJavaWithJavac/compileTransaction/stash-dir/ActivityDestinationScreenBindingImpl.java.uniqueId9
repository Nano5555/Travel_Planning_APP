package com.example.sprintproject.databinding;
import com.example.sprintproject.R;
import com.example.sprintproject.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class ActivityDestinationScreenBindingImpl extends ActivityDestinationScreenBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.destination_page, 7);
        sViewsWithIds.put(R.id.title, 8);
        sViewsWithIds.put(R.id.LogTravelButton, 9);
        sViewsWithIds.put(R.id.logTravelField, 10);
        sViewsWithIds.put(R.id.TravelLocationText, 11);
        sViewsWithIds.put(R.id.TravelLocationEditText, 12);
        sViewsWithIds.put(R.id.EstimatedStart, 13);
        sViewsWithIds.put(R.id.EstimatedEnd, 14);
        sViewsWithIds.put(R.id.cancel_button, 15);
        sViewsWithIds.put(R.id.submit_button, 16);
        sViewsWithIds.put(R.id.calculateVacationTimeButton, 17);
        sViewsWithIds.put(R.id.TravelLogDisplay, 18);
        sViewsWithIds.put(R.id.calculateVacationTimeField, 19);
        sViewsWithIds.put(R.id.startDate, 20);
        sViewsWithIds.put(R.id.endDate, 21);
        sViewsWithIds.put(R.id.duration, 22);
        sViewsWithIds.put(R.id.submitTimeButton, 23);
        sViewsWithIds.put(R.id.calculateVacationTimeResultField, 24);
        sViewsWithIds.put(R.id.resultTitle, 25);
        sViewsWithIds.put(R.id.days, 26);
        sViewsWithIds.put(R.id.backButton, 27);
        sViewsWithIds.put(R.id.bottomNavigationView, 28);
    }
    // views
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public ActivityDestinationScreenBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 29, sIncludes, sViewsWithIds));
    }
    private ActivityDestinationScreenBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 5
            , (android.widget.TextView) bindings[14]
            , (android.widget.Button) bindings[2]
            , (android.widget.TextView) bindings[13]
            , (android.widget.Button) bindings[1]
            , (android.widget.Button) bindings[9]
            , (android.widget.ScrollView) bindings[0]
            , (android.widget.EditText) bindings[12]
            , (android.widget.TextView) bindings[11]
            , (android.widget.ListView) bindings[18]
            , (android.widget.Button) bindings[27]
            , (com.google.android.material.bottomnavigation.BottomNavigationView) bindings[28]
            , (android.widget.Button) bindings[17]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[19]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[24]
            , (android.widget.Button) bindings[15]
            , (android.widget.TextView) bindings[26]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[7]
            , (android.widget.TextView) bindings[22]
            , (android.widget.EditText) bindings[4]
            , (android.widget.TextView) bindings[21]
            , (android.widget.Button) bindings[5]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[10]
            , (android.widget.TextView) bindings[6]
            , (android.widget.TextView) bindings[25]
            , (android.widget.TextView) bindings[20]
            , (android.widget.Button) bindings[3]
            , (android.widget.Button) bindings[16]
            , (android.widget.Button) bindings[23]
            , (android.widget.TextView) bindings[8]
            );
        this.EstimatedEndButton.setTag(null);
        this.EstimatedStartButton.setTag(null);
        this.ScrollView.setTag(null);
        this.durationInput.setTag(null);
        this.endDateInput.setTag(null);
        this.numDays.setTag(null);
        this.startDateInput.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x40L;
        }
        requestRebind();
    }

    @Override
    public boolean hasPendingBindings() {
        synchronized(this) {
            if (mDirtyFlags != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean setVariable(int variableId, @Nullable Object variable)  {
        boolean variableSet = true;
        if (BR.DestinationScreenViewModel == variableId) {
            setDestinationScreenViewModel((com.example.sprintproject.viewmodel.DestinationScreenViewModel) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setDestinationScreenViewModel(@Nullable com.example.sprintproject.viewmodel.DestinationScreenViewModel DestinationScreenViewModel) {
        this.mDestinationScreenViewModel = DestinationScreenViewModel;
        synchronized(this) {
            mDirtyFlags |= 0x20L;
        }
        notifyPropertyChanged(BR.DestinationScreenViewModel);
        super.requestRebind();
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
            case 0 :
                return onChangeDestinationScreenViewModelStartDate((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 1 :
                return onChangeDestinationScreenViewModelVacationStartDate((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 2 :
                return onChangeDestinationScreenViewModelVacationDuration((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 3 :
                return onChangeDestinationScreenViewModelEndDate((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 4 :
                return onChangeDestinationScreenViewModelVacationEndDate((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
        }
        return false;
    }
    private boolean onChangeDestinationScreenViewModelStartDate(androidx.lifecycle.LiveData<java.lang.String> DestinationScreenViewModelStartDate, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x1L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeDestinationScreenViewModelVacationStartDate(androidx.lifecycle.LiveData<java.lang.String> DestinationScreenViewModelVacationStartDate, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x2L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeDestinationScreenViewModelVacationDuration(androidx.lifecycle.LiveData<java.lang.String> DestinationScreenViewModelVacationDuration, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x4L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeDestinationScreenViewModelEndDate(androidx.lifecycle.LiveData<java.lang.String> DestinationScreenViewModelEndDate, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x8L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeDestinationScreenViewModelVacationEndDate(androidx.lifecycle.LiveData<java.lang.String> DestinationScreenViewModelVacationEndDate, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x10L;
            }
            return true;
        }
        return false;
    }

    @Override
    protected void executeBindings() {
        long dirtyFlags = 0;
        synchronized(this) {
            dirtyFlags = mDirtyFlags;
            mDirtyFlags = 0;
        }
        java.lang.String destinationScreenViewModelVacationDurationGetValue = null;
        androidx.lifecycle.LiveData<java.lang.String> destinationScreenViewModelStartDate = null;
        java.lang.String destinationScreenViewModelStartDateGetValue = null;
        androidx.lifecycle.LiveData<java.lang.String> destinationScreenViewModelVacationStartDate = null;
        java.lang.String destinationScreenViewModelEndDateGetValue = null;
        com.example.sprintproject.viewmodel.DestinationScreenViewModel destinationScreenViewModel = mDestinationScreenViewModel;
        androidx.lifecycle.LiveData<java.lang.String> destinationScreenViewModelVacationDuration = null;
        androidx.lifecycle.LiveData<java.lang.String> destinationScreenViewModelEndDate = null;
        java.lang.String destinationScreenViewModelVacationStartDateGetValue = null;
        java.lang.String destinationScreenViewModelVacationEndDateGetValue = null;
        androidx.lifecycle.LiveData<java.lang.String> destinationScreenViewModelVacationEndDate = null;

        if ((dirtyFlags & 0x7fL) != 0) {


            if ((dirtyFlags & 0x61L) != 0) {

                    if (destinationScreenViewModel != null) {
                        // read DestinationScreenViewModel.startDate
                        destinationScreenViewModelStartDate = destinationScreenViewModel.getStartDate();
                    }
                    updateLiveDataRegistration(0, destinationScreenViewModelStartDate);


                    if (destinationScreenViewModelStartDate != null) {
                        // read DestinationScreenViewModel.startDate.getValue()
                        destinationScreenViewModelStartDateGetValue = destinationScreenViewModelStartDate.getValue();
                    }
            }
            if ((dirtyFlags & 0x62L) != 0) {

                    if (destinationScreenViewModel != null) {
                        // read DestinationScreenViewModel.vacationStartDate
                        destinationScreenViewModelVacationStartDate = destinationScreenViewModel.getVacationStartDate();
                    }
                    updateLiveDataRegistration(1, destinationScreenViewModelVacationStartDate);


                    if (destinationScreenViewModelVacationStartDate != null) {
                        // read DestinationScreenViewModel.vacationStartDate.getValue()
                        destinationScreenViewModelVacationStartDateGetValue = destinationScreenViewModelVacationStartDate.getValue();
                    }
            }
            if ((dirtyFlags & 0x64L) != 0) {

                    if (destinationScreenViewModel != null) {
                        // read DestinationScreenViewModel.vacationDuration
                        destinationScreenViewModelVacationDuration = destinationScreenViewModel.getVacationDuration();
                    }
                    updateLiveDataRegistration(2, destinationScreenViewModelVacationDuration);


                    if (destinationScreenViewModelVacationDuration != null) {
                        // read DestinationScreenViewModel.vacationDuration.getValue()
                        destinationScreenViewModelVacationDurationGetValue = destinationScreenViewModelVacationDuration.getValue();
                    }
            }
            if ((dirtyFlags & 0x68L) != 0) {

                    if (destinationScreenViewModel != null) {
                        // read DestinationScreenViewModel.endDate
                        destinationScreenViewModelEndDate = destinationScreenViewModel.getEndDate();
                    }
                    updateLiveDataRegistration(3, destinationScreenViewModelEndDate);


                    if (destinationScreenViewModelEndDate != null) {
                        // read DestinationScreenViewModel.endDate.getValue()
                        destinationScreenViewModelEndDateGetValue = destinationScreenViewModelEndDate.getValue();
                    }
            }
            if ((dirtyFlags & 0x70L) != 0) {

                    if (destinationScreenViewModel != null) {
                        // read DestinationScreenViewModel.vacationEndDate
                        destinationScreenViewModelVacationEndDate = destinationScreenViewModel.getVacationEndDate();
                    }
                    updateLiveDataRegistration(4, destinationScreenViewModelVacationEndDate);


                    if (destinationScreenViewModelVacationEndDate != null) {
                        // read DestinationScreenViewModel.vacationEndDate.getValue()
                        destinationScreenViewModelVacationEndDateGetValue = destinationScreenViewModelVacationEndDate.getValue();
                    }
            }
        }
        // batch finished
        if ((dirtyFlags & 0x68L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.EstimatedEndButton, destinationScreenViewModelEndDateGetValue);
        }
        if ((dirtyFlags & 0x61L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.EstimatedStartButton, destinationScreenViewModelStartDateGetValue);
        }
        if ((dirtyFlags & 0x64L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.durationInput, destinationScreenViewModelVacationDurationGetValue);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.numDays, destinationScreenViewModelVacationDurationGetValue);
        }
        if ((dirtyFlags & 0x70L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.endDateInput, destinationScreenViewModelVacationEndDateGetValue);
        }
        if ((dirtyFlags & 0x62L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.startDateInput, destinationScreenViewModelVacationStartDateGetValue);
        }
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): DestinationScreenViewModel.startDate
        flag 1 (0x2L): DestinationScreenViewModel.vacationStartDate
        flag 2 (0x3L): DestinationScreenViewModel.vacationDuration
        flag 3 (0x4L): DestinationScreenViewModel.endDate
        flag 4 (0x5L): DestinationScreenViewModel.vacationEndDate
        flag 5 (0x6L): DestinationScreenViewModel
        flag 6 (0x7L): null
    flag mapping end*/
    //end
}