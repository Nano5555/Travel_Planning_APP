package com.example.sprintproject.databinding;
import com.example.sprintproject.R;
import com.example.sprintproject.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class ActivityLogisticsScreenBindingImpl extends ActivityLogisticsScreenBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.logisticsTitle, 1);
        sViewsWithIds.put(R.id.visualizeButton, 2);
        sViewsWithIds.put(R.id.pieChart, 3);
        sViewsWithIds.put(R.id.CollaboratorTitle, 4);
        sViewsWithIds.put(R.id.collaboratorListView, 5);
        sViewsWithIds.put(R.id.bottomNavigationView, 6);
        sViewsWithIds.put(R.id.addCollaboratorbutton, 7);
        sViewsWithIds.put(R.id.addNote, 8);
        sViewsWithIds.put(R.id.addCollaboratorcard, 9);
        sViewsWithIds.put(R.id.addCollaboratorTitle, 10);
        sViewsWithIds.put(R.id.collabortoruser, 11);
        sViewsWithIds.put(R.id.collaboratoruserinput, 12);
        sViewsWithIds.put(R.id.enterCollaboratorbutton, 13);
    }
    // views
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public ActivityLogisticsScreenBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 14, sIncludes, sViewsWithIds));
    }
    private ActivityLogisticsScreenBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0
            , (android.widget.TextView) bindings[4]
            , (android.widget.TextView) bindings[10]
            , (android.widget.Button) bindings[7]
            , (com.google.android.material.card.MaterialCardView) bindings[9]
            , (android.widget.Button) bindings[8]
            , (com.google.android.material.bottomnavigation.BottomNavigationView) bindings[6]
            , (android.widget.ListView) bindings[5]
            , (android.widget.EditText) bindings[12]
            , (android.widget.TextView) bindings[11]
            , (android.widget.Button) bindings[13]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[0]
            , (android.widget.TextView) bindings[1]
            , (com.github.mikephil.charting.charts.PieChart) bindings[3]
            , (android.widget.Button) bindings[2]
            );
        this.logisticsPage.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x2L;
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
        if (BR.viewModel == variableId) {
            setViewModel((com.example.sprintproject.viewmodel.LogisticsScreenViewModel) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setViewModel(@Nullable com.example.sprintproject.viewmodel.LogisticsScreenViewModel ViewModel) {
        this.mViewModel = ViewModel;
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
        flag 0 (0x1L): viewModel
        flag 1 (0x2L): null
    flag mapping end*/
    //end
}