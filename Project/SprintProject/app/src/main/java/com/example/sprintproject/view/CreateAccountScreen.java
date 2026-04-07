package com.example.sprintproject.view;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.sprintproject.BR;
import com.example.sprintproject.R;
import com.example.sprintproject.databinding.CreateAccountScreenBinding;
import com.example.sprintproject.viewmodel.AccountManagementViewModel;

public class CreateAccountScreen extends AppCompatActivity {
    private final String tag = "Create Account";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CreateAccountScreenBinding binding = CreateAccountScreenBinding.inflate(
                getLayoutInflater());
        setContentView(binding.getRoot());

        AccountManagementViewModel viewModel = new ViewModelProvider(this).
                get(AccountManagementViewModel.class);

        binding.setVariable(BR.AccountManagementViewModel, viewModel);
        binding.setLifecycleOwner(this);

        EditText username = findViewById(R.id.UsernameCredential);
        EditText password = findViewById(R.id.PasswordCredential);


        Button loginButton = findViewById(R.id.LoginButton);
        loginButton.setOnClickListener(view -> {
            Intent intent = new Intent(CreateAccountScreen.this, LoginScreen.class);
            startActivity(intent);
        });

        Button registerButton = findViewById(R.id.RegisterButton);
        registerButton.setOnClickListener(view ->
                viewModel.createAccount(username.getText().toString().trim(),
                        password.getText().toString().trim()));

        Button backButton = findViewById(R.id.BackButton);
        backButton.setOnClickListener(view -> {
            Intent intent = new Intent(CreateAccountScreen.this, WelcomeScreen.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(tag, "onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(tag, "onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(tag, "onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(tag, "onStop called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(tag, "onDestroy called");
    }
}
