package com.example.sprintproject.databinding;
import com.example.sprintproject.R;
import com.example.sprintproject.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class CreateAccountScreenBindingImpl extends CreateAccountScreenBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.CreateAccountTitle, 2);
        sViewsWithIds.put(R.id.LoginCredentialLayOut, 3);
        sViewsWithIds.put(R.id.Username, 4);
        sViewsWithIds.put(R.id.UsernameCredential, 5);
        sViewsWithIds.put(R.id.Password, 6);
        sViewsWithIds.put(R.id.PasswordCredential, 7);
        sViewsWithIds.put(R.id.RegisterButton, 8);
        sViewsWithIds.put(R.id.LoginButton, 9);
        sViewsWithIds.put(R.id.BackButton, 10);
    }
    // views
    @NonNull
    private final androidx.constraintlayout.widget.ConstraintLayout mboundView0;
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public CreateAccountScreenBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 11, sIncludes, sViewsWithIds));
    }
    private CreateAccountScreenBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 3
            , (android.widget.Button) bindings[10]
            , (android.widget.TextView) bindings[1]
            , (android.widget.TextView) bindings[2]
            , (android.widget.Button) bindings[9]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[3]
            , (android.widget.TextView) bindings[6]
            , (android.widget.EditText) bindings[7]
            , (android.widget.Button) bindings[8]
            , (android.widget.TextView) bindings[4]
            , (android.widget.EditText) bindings[5]
            );
        this.CreateAccountOutcome.setTag(null);
        this.mboundView0 = (androidx.constraintlayout.widget.ConstraintLayout) bindings[0];
        this.mboundView0.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x10L;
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
        if (BR.AccountManagementViewModel == variableId) {
            setAccountManagementViewModel((com.example.sprintproject.viewmodel.AccountManagementViewModel) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setAccountManagementViewModel(@Nullable com.example.sprintproject.viewmodel.AccountManagementViewModel AccountManagementViewModel) {
        this.mAccountManagementViewModel = AccountManagementViewModel;
        synchronized(this) {
            mDirtyFlags |= 0x8L;
        }
        notifyPropertyChanged(BR.AccountManagementViewModel);
        super.requestRebind();
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
            case 0 :
                return onChangeAccountManagementViewModelBackgroundColor((androidx.lifecycle.LiveData<java.lang.Integer>) object, fieldId);
            case 1 :
                return onChangeAccountManagementViewModelVisibility((androidx.lifecycle.LiveData<java.lang.Integer>) object, fieldId);
            case 2 :
                return onChangeAccountManagementViewModelErrorMessage((androidx.lifecycle.LiveData<java.lang.String>) object, fieldId);
        }
        return false;
    }
    private boolean onChangeAccountManagementViewModelBackgroundColor(androidx.lifecycle.LiveData<java.lang.Integer> AccountManagementViewModelBackgroundColor, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x1L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeAccountManagementViewModelVisibility(androidx.lifecycle.LiveData<java.lang.Integer> AccountManagementViewModelVisibility, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x2L;
            }
            return true;
        }
        return false;
    }
    private boolean onChangeAccountManagementViewModelErrorMessage(androidx.lifecycle.LiveData<java.lang.String> AccountManagementViewModelErrorMessage, int fieldId) {
        if (fieldId == BR._all) {
            synchronized(this) {
                    mDirtyFlags |= 0x4L;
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
        java.lang.String accountManagementViewModelErrorMessageGetValue = null;
        androidx.lifecycle.LiveData<java.lang.Integer> accountManagementViewModelBackgroundColor = null;
        androidx.lifecycle.LiveData<java.lang.Integer> accountManagementViewModelVisibility = null;
        int androidxDatabindingViewDataBindingSafeUnboxAccountManagementViewModelVisibilityGetValue = 0;
        com.example.sprintproject.viewmodel.AccountManagementViewModel accountManagementViewModel = mAccountManagementViewModel;
        androidx.lifecycle.LiveData<java.lang.String> accountManagementViewModelErrorMessage = null;
        java.lang.Integer accountManagementViewModelBackgroundColorGetValue = null;
        java.lang.Integer accountManagementViewModelVisibilityGetValue = null;

        if ((dirtyFlags & 0x1fL) != 0) {


            if ((dirtyFlags & 0x19L) != 0) {

                    if (accountManagementViewModel != null) {
                        // read AccountManagementViewModel.backgroundColor
                        accountManagementViewModelBackgroundColor = accountManagementViewModel.getBackgroundColor();
                    }
                    updateLiveDataRegistration(0, accountManagementViewModelBackgroundColor);


                    if (accountManagementViewModelBackgroundColor != null) {
                        // read AccountManagementViewModel.backgroundColor.getValue()
                        accountManagementViewModelBackgroundColorGetValue = accountManagementViewModelBackgroundColor.getValue();
                    }
            }
            if ((dirtyFlags & 0x1aL) != 0) {

                    if (accountManagementViewModel != null) {
                        // read AccountManagementViewModel.visibility
                        accountManagementViewModelVisibility = accountManagementViewModel.getVisibility();
                    }
                    updateLiveDataRegistration(1, accountManagementViewModelVisibility);


                    if (accountManagementViewModelVisibility != null) {
                        // read AccountManagementViewModel.visibility.getValue()
                        accountManagementViewModelVisibilityGetValue = accountManagementViewModelVisibility.getValue();
                    }


                    // read androidx.databinding.ViewDataBinding.safeUnbox(AccountManagementViewModel.visibility.getValue())
                    androidxDatabindingViewDataBindingSafeUnboxAccountManagementViewModelVisibilityGetValue = androidx.databinding.ViewDataBinding.safeUnbox(accountManagementViewModelVisibilityGetValue);
            }
            if ((dirtyFlags & 0x1cL) != 0) {

                    if (accountManagementViewModel != null) {
                        // read AccountManagementViewModel.errorMessage
                        accountManagementViewModelErrorMessage = accountManagementViewModel.getErrorMessage();
                    }
                    updateLiveDataRegistration(2, accountManagementViewModelErrorMessage);


                    if (accountManagementViewModelErrorMessage != null) {
                        // read AccountManagementViewModel.errorMessage.getValue()
                        accountManagementViewModelErrorMessageGetValue = accountManagementViewModelErrorMessage.getValue();
                    }
            }
        }
        // batch finished
        if ((dirtyFlags & 0x19L) != 0) {
            // api target 1

            androidx.databinding.adapters.ViewBindingAdapter.setBackground(this.CreateAccountOutcome, androidx.databinding.adapters.Converters.convertColorToDrawable(accountManagementViewModelBackgroundColorGetValue));
        }
        if ((dirtyFlags & 0x1cL) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.CreateAccountOutcome, accountManagementViewModelErrorMessageGetValue);
        }
        if ((dirtyFlags & 0x1aL) != 0) {
            // api target 1

            this.CreateAccountOutcome.setVisibility(androidxDatabindingViewDataBindingSafeUnboxAccountManagementViewModelVisibilityGetValue);
        }
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): AccountManagementViewModel.backgroundColor
        flag 1 (0x2L): AccountManagementViewModel.visibility
        flag 2 (0x3L): AccountManagementViewModel.errorMessage
        flag 3 (0x4L): AccountManagementViewModel
        flag 4 (0x5L): null
    flag mapping end*/
    //end
}