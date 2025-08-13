package com.example.SK;


import android.app.ProgressDialog;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Controls extends AppCompatActivity {

        Button btnDis;
        TextView progressBt;
        private ProgressDialog progress;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            requestWindowFeature(Window.FEATURE_NO_TITLE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                    WindowManager.LayoutParams.FLAG_FULLSCREEN);
            setContentView(R.layout.activity_led_control2);
            progressBt = findViewById(R.id.progressbt);

            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

            btnDis = findViewById(R.id.button4);

            btnDis.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Disconnect();
                }
            });
        }

        private void Disconnect() {
            finish();
        }

        private void msg(String s) {
            Toast.makeText(getApplicationContext(), s, Toast.LENGTH_LONG).show();
            progressBt.setText(s);
        }
    }


