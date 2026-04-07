package com.example.sprintproject.databinding;
import com.example.sprintproject.R;
import com.example.sprintproject.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class ActivityAccommodationsBindingImpl extends ActivityAccommodationsBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.Accommodations_Title, 1);
        sViewsWithIds.put(R.id.sortingOption, 2);
        sViewsWithIds.put(R.id.accommodationReservation, 3);
        sViewsWithIds.put(R.id.addAccommodationButton, 4);
        sViewsWithIds.put(R.id.inputAccommodationInfo, 5);
        sViewsWithIds.put(R.id.newAccommodation, 6);
        sViewsWithIds.put(R.id.Checkin, 7);
        sViewsWithIds.put(R.id.CheckinInput, 8);
        sViewsWithIds.put(R.id.Checkout, 9);
        sViewsWithIds.put(R.id.CheckoutInput, 10);
        sViewsWithIds.put(R.id.locationText, 11);
        sViewsWithIds.put(R.id.locationinput, 12);
        sViewsWithIds.put(R.id.RoomsNumbertext, 13);
        sViewsWithIds.put(R.id.roomNumberinput, 14);
        sViewsWithIds.put(R.id.roomTypeText, 15);
        sViewsWithIds.put(R.id.roomTypeinput, 16);
        sViewsWithIds.put(R.id.CreateButton, 17);
        sViewsWithIds.put(R.id.CloseButton, 18);
        sViewsWithIds.put(R.id.bottomNavigationView, 19);
    }
    // views
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public ActivityAccommodationsBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 20, sIncludes, sViewsWithIds));
    }
    private ActivityAccommodationsBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0
            , (android.widget.TextView) bindings[1]
            , (android.widget.TextView) bindings[7]
            , (android.widget.EditText) bindings[8]
            , (android.widget.TextView) bindings[9]
            , (android.widget.EditText) bindings[10]
            , (android.widget.Button) bindings[18]
            , (android.widget.Button) bindings[17]
            , (android.widget.TextView) bindings[13]
            , (android.widget.ListView) bindings[3]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[0]
            , (android.widget.Button) bindings[4]
            , (com.google.android.material.bottomnavigation.BottomNavigationView) bindings[19]
            , (com.google.android.material.card.MaterialCardView) bindings[5]
            , (android.widget.TextView) bindings[11]
            , (android.widget.EditText) bindings[12]
            , (android.widget.TextView) bindings[6]
            , (android.widget.Spinner) bindings[14]
            , (android.widget.TextView) bindings[15]
            , (android.widget.Spinner) bindings[16]
            , (android.widget.Spinner) bindings[2]
            );
        this.accommodationScreen.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x1L;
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
            return variableSet;
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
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
        // batch finished
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): null
    flag mapping end*/
    //end
}