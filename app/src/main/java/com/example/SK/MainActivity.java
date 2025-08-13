package com.example.SK;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
//import static com.example.MD.TerminalActivity.bluetoothSerial;

public class MainActivity extends AppCompatActivity  {
    Button freemode,ordernow;
    Animation blink;
    MediaPlayer mMediaPlayer;
    RelativeLayout relativeLayout;

    String progress;
    Dialog dialogpick,dialogerror,dialogover;
    int cnt1=0;
    private RelativeLayout mainl;
    ImageView  wifiimg;

    ImageView Clean;
    ImageView logo;
    LinearLayout lyt_progress;
    Handler handlermain = new Handler();
    Runnable runnablemain;
    String wifipassword,wifiname;
    private boolean crlf = false;
    Dialog dialogstock;
    SharedPreferences sharedPreferences;
    Context context;
    TextView parameters,cowsnf,cowdensity,cowprotein,cowfat,buffalosnf,buffalodensity,buffaloprotein,buffalofat;
    // A static or instance variable to check if the code has already run
    private boolean isRunFirst = true;

   int cnt2=0;
   private int i = 0;

    public static int t = 0;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        //remove title bar  from window
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        //used for the full screen
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Ensure you have a corresponding layout
        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        wifiname = sharedPreferences.getString("wifin","");
        wifipassword = sharedPreferences.getString("wifip","");
        String val = sharedPreferences.getString("valuee","");
        isUrlReady();

        context=this;

        //This method overrides the default transition  animation when starting a new ACTIVITY
        overridePendingTransition(0, 0);

        //these line loads an animation  resourse (defijned in animation blink.xml)these applied on UI element
        blink = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_blink);
        ordernow = findViewById(R.id.order_now);
        freemode = findViewById(R.id.freemode);

        mainl=findViewById(R.id.mainl);
        wifiimg =findViewById(R.id.wifi);
        logo = findViewById(R.id.logomain);

        if (val.equals("free")) {
            freemode.setVisibility(View.VISIBLE);
            freemode.setAnimation(blink);
            ordernow.setVisibility(View.GONE);
        }
        if (val.equals("paid")) {
            freemode.setVisibility(View.GONE);
            freemode.clearAnimation();
            ordernow.setAnimation(blink);
        }




        freemode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),Menu.class);
                startActivity(intent);
            }
        });

        ordernow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Menu.class);
                startActivity(intent);
            }
        });

//-------------passcode----------
        logo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                i++;
                if (i == 5) {
                    i = 0;
                    Intent i = new Intent(getApplicationContext(), Passcode.class);
                    startActivity(i);
                    finish();
                }
            }
        });

    }

    
//-------------------------------------------------------------------
private void checkAndRequestPermissions() {
    // Check if ACCESS_FINE_LOCATION is granted
    if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {

        // Permissions are not granted, request them
        ActivityCompat.requestPermissions(this,
                new String[]{
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                },
                LOCATION_PERMISSION_REQUEST_CODE);
    } else {
        // Permissions are already granted, proceed with Wi-Fi operations
//        handleServer.scanNetworks();
        Log.d("permission","permission granted");
    }
}

    // Handle the permission request response
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            // If request is cancelled, the result arrays are empty
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, proceed with Wi-Fi operations
                Toast.makeText(this, "Location Permission Granted", Toast.LENGTH_SHORT).show();
                Log.d("permission","permission granted");
            } else {
                // Permission denied, disable functionality that depends on this permission
                Toast.makeText(this, "Location Permission Denied. Unable to scan Wi-Fi networks.", Toast.LENGTH_LONG).show();
                // Optionally, you can guide the user to enable permissions in settings
            }
        }
    }
    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
    @Override
    public void onBackPressed() {
        showExitConfirmationDialog();
    }
//    -----------------------------------+--------

    private void showExitConfirmationDialog() {
        // Create an AlertDialog
        new AlertDialog.Builder(this)
                .setTitle("Exit Application")
                .setMessage("Are you sure you want to exit the application?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // User confirmed, exit the application
                        finishAffinity(); // Closes all activities in the app
                        System.exit(0);  // Optional: forcefully exit the application
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // User canceled, just dismiss the dialog
                        dialog.dismiss();
                    }
                })
                .show();
    }


    private void Errorfound() {
       dialogerror = new Dialog(this);
        dialogerror.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialogerror.setContentView(R.layout.errorfound);
        dialogerror.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialogerror.setCancelable(true);
        dialogerror.setCanceledOnTouchOutside(false);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialogerror.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        Button button = dialogerror.findViewById(R.id.okbtn);

        if(!((Activity) context).isFinishing())
        {
            //show dialog
            dialogerror.show();
        }
    }
    public void isUrlReady() {
        Log.d("isUrlReady", "Checking if URL is ready...");

        // ExecutorService for the background task
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        // Method to retry the check
        Runnable retryCheck = new Runnable() {
            @Override
            public void run() {
                executorService.execute(() -> {
                    boolean isB11Ready = false;
                    boolean isB3Ready = false;
                    boolean isServerUnavailable = false;

                    try {
                        // Log the URL being checked
                        URL url = new URL("http://10.42.0.1:5000");
                        Log.d("isUrlReady", "Connecting to URL: " + url.toString());

                        HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
                        urlConnection.setRequestMethod("GET");
                        urlConnection.setConnectTimeout(5000);
                        urlConnection.setReadTimeout(5000);

                        int responseCode = urlConnection.getResponseCode();
                        Log.d("isUrlReady", "Response Code: " + responseCode);

                        if (responseCode == HttpURLConnection.HTTP_OK) {
                            // Server responded OK
                            InputStream inputStream = urlConnection.getInputStream();
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                            StringBuilder response = new StringBuilder();
                            String line;
                            while ((line = reader.readLine()) != null) {
                                response.append(line);
                            }
                            String serverResponse = response.toString();
                            Log.d("isUrlReady", "Server Response: " + serverResponse);

                            if (serverResponse.contains("B11")) {
                                isB11Ready = true;
                            } else if (serverResponse.contains("B3")) {
                                isB3Ready = true;
                            }
                        } else {
                            isServerUnavailable = true;
                        }
                    } catch (IOException e) {
                        Log.e("isUrlReady", "Error connecting to server: " + e.getMessage());
                        isServerUnavailable = true;
                    }

                    final boolean finalIsB11Ready = isB11Ready;
                    final boolean finalIsB3Ready = isB3Ready;
                    final boolean finalIsServerUnavailable = isServerUnavailable;

                    // Update the UI on the main thread
                    runOnUiThread(() -> {
                        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                        String val = sharedPreferences.getString("valuee", "");

                        if (finalIsB11Ready) {
                            Log.d("isUrlReady", "B11 detected: Showing buttons and Connect popup");
                            wifiimg.setVisibility(View.GONE);

                            if ("free".equals(val)) {
                                freemode.setVisibility(View.VISIBLE);
                                freemode.setAnimation(blink);
                                ordernow.setVisibility(View.GONE);
                            } else if ("paid".equals(val)) {
                                freemode.setVisibility(View.GONE);
                                freemode.clearAnimation();
                                ordernow.setVisibility(View.VISIBLE);
                                ordernow.setAnimation(blink);
                            }
                        } else if (finalIsB3Ready) {
                            Log.d("isUrlReady", "B3 detected: Retrying in 30 seconds...");
//                            wifiimg.setVisibility(View.VISIBLE);
//                            freemode.setVisibility(View.INVISIBLE);
//                            freemode.clearAnimation();
//                            ordernow.setVisibility(View.INVISIBLE);
//                            ordernow.clearAnimation();

                            // Retry after 30 seconds
                            new Handler(Looper.getMainLooper()).postDelayed(this, 30000);
                        } else if (finalIsServerUnavailable) {
                            Log.d("isUrlReady", "Server unavailable: Retrying in 30 seconds...");
//                            wifiimg.setVisibility(View.VISIBLE);
//                            freemode.setVisibility(View.INVISIBLE);
//                            freemode.clearAnimation();
//                            ordernow.setVisibility(View.INVISIBLE);
//                            ordernow.clearAnimation();

                            // Retry after 30 seconds
                            new Handler(Looper.getMainLooper()).postDelayed(this, 30000);
                        }
                    });
                });
            }
        };

        // Start the first check
        retryCheck.run();
    }


    // BroadcastReceiver to listen for the connection success (B2)
    private BroadcastReceiver connectionReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // If the connection was successful (B2), dismiss the "No Internet" dialog
           // showNoInternetDialog.dismiss();

            // Save the connection status in SharedPreferences
            saveConnectionStatus(true); // Pass true because the "B2" response means success
            SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
            String val = sharedPreferences.getString("valuee", "");
            wifiimg.setVisibility(View.GONE);
            if ("free".equals(val)) {
                freemode.setVisibility(View.VISIBLE);
                freemode.setAnimation(blink);
                ordernow.setVisibility(View.GONE);
            } else if ("paid".equals(val)) {
                freemode.setVisibility(View.GONE);
                freemode.clearAnimation();
                ordernow.setVisibility(View.VISIBLE);
                ordernow.setAnimation(blink);
            }
        }
    };



    // Method to save connection status (B2) in SharedPreferences
    public void saveConnectionStatus(boolean isB2Received) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("connection_successful", isB2Received);
        editor.apply();
    }

    @SuppressLint("SuspiciousIndentation")
    private void stockrefiled() {
     dialogstock = new Dialog(this);
        dialogstock.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialogstock.setContentView(R.layout.stockrefailed);
        dialogstock.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialogstock.setCancelable(true);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialogstock.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;

        Button button = dialogstock.findViewById(R.id.okbtn);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                dialogstock.dismiss();

            }
        });
        if(!((Activity) context).isFinishing())
        {
            //show dialog
            dialogstock.show();
        }
    }

}