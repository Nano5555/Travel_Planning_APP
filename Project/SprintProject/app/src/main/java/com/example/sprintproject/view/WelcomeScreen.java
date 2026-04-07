package com.example.sprintproject.view;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sprintproject.R;
import com.example.sprintproject.databinding.WelcomeScreenBinding;

public class WelcomeScreen extends AppCompatActivity {
    private final String tag = "WelcomeScreen";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WelcomeScreenBinding binding = WelcomeScreenBinding.inflate(
                getLayoutInflater());
        setContentView(binding.getRoot());
        binding.setLifecycleOwner(this);

        Button startButton = findViewById(R.id.Start);

        startButton.setOnClickListener(view -> {
            Intent intent = new Intent(WelcomeScreen.this, LoginScreen.class);
            startActivity(intent);
            finish();
        });

        Button quitButton = findViewById(R.id.Quit);
        quitButton.setOnClickListener(view -> {
            finishAffinity();
            System.exit(0);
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
