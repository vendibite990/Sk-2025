package com.example.MD;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

import com.hanks.passcodeview.PasscodeView;

public class password extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.password); // Ensure the correct layout file is being used

        // Initialize PasscodeView
        PasscodeView passcodeView = findViewById(R.id.password); // Matches the ID in your XML

        if (passcodeView != null) {
            passcodeView.setPasscodeLength(4) // Set passcode length to 4 digits
                    .setLocalPasscode("1234") // Example passcode
                    .setListener(new PasscodeView.PasscodeViewListener() {
                        @Override
                        public void onFail() {
                            // Handle incorrect passcode entry
                            // e.g., Toast.makeText(password.this, "Incorrect Passcode", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onSuccess(String number) {
                            Intent i = new Intent(getApplicationContext(), Dev.class);
                            startActivity(i);
                            finish();
                            // Handle correct passcode entry
                            // e.g., Toast.makeText(password.this, "Welcome!", Toast.LENGTH_SHORT).show();
                        }
                    });
        } else {
            // Log an error if PasscodeView is not found
            Log.e("PasswordActivity", "PasscodeView is null! Check the XML layout file.");
        }
    }
}
