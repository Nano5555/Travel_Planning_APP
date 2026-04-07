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
import com.example.sprintproject.databinding.LoginScreenBinding;
import com.example.sprintproject.viewmodel.AccountManagementViewModel;

public class LoginScreen extends AppCompatActivity {
    private final String tag = "LoginScreen";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LoginScreenBinding binding = LoginScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        AccountManagementViewModel viewModel = new ViewModelProvider(this).
                get(AccountManagementViewModel.class);

        binding.setVariable(BR.AccountManagementViewModel, viewModel);
        binding.setLifecycleOwner(this);

        EditText username = findViewById(R.id.UsernameCredential);
        EditText password = findViewById(R.id.PasswordCredential);


        Button createAccountButton = findViewById(R.id.CreateAccountButton);
        createAccountButton.setOnClickListener(view -> {
            Intent intent = new Intent(LoginScreen.this, CreateAccountScreen.class);
            startActivity(intent);
        });

        Button backButton = findViewById(R.id.BackButton);
        backButton.setOnClickListener(view -> {
            Intent intent = new Intent(LoginScreen.this, WelcomeScreen.class);
            startActivity(intent);
        });

        Button loginButton = findViewById(R.id.LoginButton);
        loginButton.setOnClickListener(view ->
                viewModel.login(username.getText().toString().trim(),
                        password.getText().toString().trim()));

        viewModel.getAccess().observe(this, Boolean -> {
            if (Boolean) {
                Intent intent = new Intent(LoginScreen.this, LogisticsActivity.class);
                startActivity(intent);
                finishAffinity();
            }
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