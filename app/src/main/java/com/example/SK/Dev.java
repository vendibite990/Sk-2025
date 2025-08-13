package com.example.SK;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Dev extends AppCompatActivity {

    private TextView textviewph;
    private EditText editText1, editText2; // Machine ID
    private Button saveButton, homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_dev);

        // Initialize UI elements
        textviewph = findViewById(R.id.moid);
        editText1 = findViewById(R.id.machineid); // Machine ID input
        saveButton = findViewById(R.id.save_button);
        editText2 = findViewById(R.id.editname);
        homeButton = findViewById(R.id.home); // Button to go to Admin

        // Load saved values
        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        String savedPhone = sharedPreferences.getString("phone", "");
        String savedMachineId = sharedPreferences.getString("machineId", "");
        String savedMachinename = sharedPreferences.getString("machinename", "");

        // Display saved values in UI
        textviewph.setText(savedPhone); // Phone number
        editText1.setText(savedMachineId); // Machine ID
        editText2.setText(savedMachinename);

        // Save button logic
        saveButton.setOnClickListener(view -> {
            String mobileNumber = textviewph.getText().toString().trim();
            String machineId = editText1.getText().toString().trim();
            String machinename = editText2.getText().toString().trim();

            // Validate Machine ID
            if (machineId.isEmpty()) {
                Toast.makeText(this, "Please enter a valid Machine ID.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validate mobile number if entered
            if (!mobileNumber.isEmpty() && !mobileNumber.matches("\\d{10}")) { // Only validate if the mobile number is not empty
                Toast.makeText(this, "Please enter a valid 10-digit mobile number.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save Machine ID, Phone, and Machine Name in SharedPreferences
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("phone", mobileNumber);  // Optional phone number
            editor.putString("machineId", machineId);
            editor.putString("machinename", machinename);
            editor.apply(); // Save asynchronously

            Log.d("DevActivity", "Phone Number saved: " + mobileNumber);
            Log.d("DevActivity", "Machine ID saved: " + machineId);
            Toast.makeText(this, "Machine ID saved successfully!", Toast.LENGTH_SHORT).show();
        });

        // Home button logic to navigate to Admin activity
        homeButton.setOnClickListener(view -> {
            Intent intent = new Intent(Dev.this, Admin.class);
            startActivity(intent);
        });
    }
}
