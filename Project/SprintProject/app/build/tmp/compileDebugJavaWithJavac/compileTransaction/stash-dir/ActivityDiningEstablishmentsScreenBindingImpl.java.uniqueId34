package com.example.sprintproject.databinding;
import com.example.sprintproject.R;
import com.example.sprintproject.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class ActivityDiningEstablishmentsScreenBindingImpl extends ActivityDiningEstablishmentsScreenBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.diningReservationsTitle, 3);
        sViewsWithIds.put(R.id.sortingOption, 4);
        sViewsWithIds.put(R.id.diningReservations, 5);
        sViewsWithIds.put(R.id.openReservationForm, 6);
        sViewsWithIds.put(R.id.inputReservationInfo, 7);
        sViewsWithIds.put(R.id.newReservation, 8);
        sViewsWithIds.put(R.id.date, 9);
        sViewsWithIds.put(R.id.time, 10);
        sViewsWithIds.put(R.id.location, 11);
        sViewsWithIds.put(R.id.editLocation, 12);
        sViewsWithIds.put(R.id.website, 13);
        sViewsWithIds.put(R.id.editWebsite, 14);
        sViewsWithIds.put(R.id.addReservation, 15);
        sViewsWithIds.put(R.id.bottomNavigationView, 16);
    }
    // views
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public ActivityDiningEstablishmentsScreenBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 17, sIncludes, sViewsWithIds));
    }
    private ActivityDiningEstablishmentsScreenBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 2
            , (android.widget.Button) bindings[15]
            , (com.google.android.material.bottomnavigation.BottomNavigationView) bindings[16]
            , (android.widget.TextView) bindings[9]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[0]
            , (android.widget.ListView) bindings[5]
            , (android.widget.TextView) bindings[3]
            , (android.widget.EditText) bindings[1]
            , (android.widget.EditText) bindings[12]
            , (android.widget.EditText) bindings[2]
            , (android.widget.EditText) bindings[14]
            , (com.google.android.material.card.MaterialCardView) bindings[7]
            , (android.widget.TextView) bindings[11]
            , (android.widget.TextView) bindings[8]
            , (com.google.android.material.button.MaterialButton) bindings[6]
            , (android.widget.Spinner) bindings[4]
            , (android.widget.TextView) bindings[10]
            , (android.widget.TextView) bindings[13]
            );
        this.diningPage.setTag(null);
        this.editDate.setTag(null);
        this.editTime.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x8L;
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
        if (BR.DiningScreenViewModel == variableId) {
            setDiningScreenViewModel((com.example.sprintproject.viewmodel.DiningScreenViewModel) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setDiningScreenViewModel(@Nullable com.example.sprintproject.viewmodel.DiningScreenViewModel DiningScreenViewModel) {
        this.mDiningScreenViewModel = DiningScreenViewModel;
        synchronized(this) {
            mDirtyFlags |= 0x4L;
        }
        notifyPropertyChanged(BR.DiningScreenViewModel);
        super.requestRebind();
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
            case 0 :
                return onChangeDiningScreenViewModelReservationTime((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
            case 1 :
                return onChangeDiningScreenViewModelReservationDate((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
        }
        return false;
    }
    private boolean onChangeDiningScreenViewModelReservationTime(androidx.lifecycle.LiveData<java.lang.String> DiningScreenViewModelReservationTime, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x1L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeDiningScreenViewModelReservationDate(androidx.lifecycle.LiveData<java.lang.String> DiningScreenViewModelReservationDate, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x2L;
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
        java.lang.String diningScreenViewModelReservationDateGetValue = null;
        androidx.lifecycle.LiveData<java.lang.String> diningScreenViewModelReservationTime = null;
        androidx.lifecycle.LiveData<java.lang.String> diningScreenViewModelReservationDate = null;
        java.lang.String diningScreenViewModelReservationTimeGetValue = null;
        com.example.sprintproject.viewmodel.DiningScreenViewModel diningScreenViewModel = mDiningScreenViewModel;

        if ((dirtyFlags & 0xfL) != 0) {


            if ((dirtyFlags & 0xdL) != 0) {

                    if (diningScreenViewModel != null) {
                        // read DiningScreenViewModel.reservationTime
                        diningScreenViewModelReservationTime = diningScreenViewModel.getReservationTime();
                    }
                    updateLiveDataRegistration(0, diningScreenViewModelReservationTime);


                    if (diningScreenViewModelReservationTime != null) {
                        // read DiningScreenViewModel.reservationTime.getValue()
                        diningScreenViewModelReservationTimeGetValue = diningScreenViewModelReservationTime.getValue();
                    }
            }
            if ((dirtyFlags & 0xeL) != 0) {

                    if (diningScreenViewModel != null) {
                        // read DiningScreenViewModel.reservationDate
                        diningScreenViewModelReservationDate = diningScreenViewModel.getReservationDate();
                    }
                    updateLiveDataRegistration(1, diningScreenViewModelReservationDate);


                    if (diningScreenViewModelReservationDate != null) {
                        // read DiningScreenViewModel.reservationDate.getValue()
                        diningScreenViewModelReservationDateGetValue = diningScreenViewModelReservationDate.getValue();
                    }
            }
        }
        // batch finished
        if ((dirtyFlags & 0xeL) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.editDate, diningScreenViewModelReservationDateGetValue);
        }
        if ((dirtyFlags & 0xdL) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.editTime, diningScreenViewModelReservationTimeGetValue);
        }
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): DiningScreenViewModel.reservationTime
        flag 1 (0x2L): DiningScreenViewModel.reservationDate
        flag 2 (0x3L): DiningScreenViewModel
        flag 3 (0x4L): null
    flag mapping end*/
    //end
}