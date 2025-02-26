package com.example.MD;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;

//import static com.example.MD.MainActivity.bluetoothSerialmain;


public class Admin extends AppCompatActivity {
    private int clickCount = 0;
    private final int resetTime = 2000; // 2 seconds to reset the counter
    private Handler handler = new Handler();
    EditText owner_email,password,mobile_no,targetSSID,targetpassword,merchant_data,cowsnf,cowdensity,cowprotein,cowfat,buffalosnf,buffalodensity,buffaloprotein,buffalofat;
    Button home,free,paid;
    TextView dish1status,dish2status,dish3status,dish4status,dish5status,dish6status,dish7status,dish8status,dish9status,dish10status,ID1,ID2,ID3,ID4,ID5,ID6,ID7, ID8,ID9,ID10,value;
    EditText dish1,dish2,dish3,dish4,dish5,dish6,dish7,dish8,dish9,dish10,dish3quant,dish4quant,dish5quant;
    public static int Retrytime = 200000;
    EditText dish1_rate,dish2_rate,dish3_rate,dish4_rate,dish5_rate,dish6_rate,dish7_rate,dish8_rate,dish9_rate,dish10_rate;
    Button save,set, dish1_enable,dish1_disable,dish2_enable,dish2_disable,dish3_enable,dish3_disable,dish4_enable,dish4_disable,dish5_enable,dish5_disable,dish6_enable,dish6_disable,dish7_enable,dish7_disable,dish8_enable,dish8_disable,dish9_enable,dish9_disable,dish10_enable,dish10_disable;
    String pattern = "^\\s*(?:\\+?(\\d{1,3}))?[-. (]*(\\d{3})[-. )]*(\\d{3})[-. ]*(\\d{4})(?: *x(\\d+))?\\s*$";
    Matcher m;
    ImageView stock,clean;
    Context context;
    String B="B";
    static int y = 0;
    String Modelno,dish1name,dish2name,dish3name,dish4name,dish5name,dish6name,dish7name,dish8name,dish9name,dish10name;
    private boolean crlf = false;
    private AlertDialog SSIDIncorrect;
    private AlertDialog showSSIDDialog;
    private AlertDialog showConnectedDialog;
    private  AlertDialog   showRetryDialog;
    private static Admin instance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_admin);
        context=this;

        findViewById(android.R.id.content).setFocusableInTouchMode(true);
        overridePendingTransition(R.anim.enter_activity, R.anim.exit_activity);
        init();
        ImageView imageView3 = findViewById(R.id.imageView3);
        Button setup = findViewById(R.id.set); // Initialize the button
        setup.setOnClickListener(view -> showSSIDDialog()); // Now set the listener


        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                y++;
                if (y == 5) {
                    y = 0;
                    Intent y = new Intent(getApplicationContext(),password.class);
                    startActivity(y);
                    finish();
                }
            }
        });
      
        //        clean = findViewById(R.id.cleaning);

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the main screen
                Intent intent = new Intent(Admin.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish(); // This will finish the current activity and remove it from the back stack
            }
        });
        



        stock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stockdialog();
            }
        });


/*        clean.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    hasordecode.size();
                    hasordecode.put("D","(0,0,0,0,0,1)");
                    Intent intent = new Intent(getApplicationContext(),TerminalActivity.class);
                    startActivity(intent);
                }catch (Exception e){}

            }
        });*/

        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);

        String email = sharedPreferences.getString("email","");
        owner_email.setText(email);
        String phone1 = sharedPreferences.getString("phone","");
        mobile_no.setText(phone1);
        String wname = sharedPreferences.getString("wifin","");
        targetSSID.setText(wname);
        String wpass = sharedPreferences.getString("wifip", "");
        targetpassword.setText(wpass);
        String pass = sharedPreferences.getString("password","");
        password.setText(pass);
        String mid = sharedPreferences.getString("merchant", "");
        merchant_data.setText(mid);

        //dish rate
        String dish1rate = sharedPreferences.getString("dish1rate","");
        dish1_rate.setText(dish1rate);
        String dish2rate = sharedPreferences.getString("dish2rate", "");
        dish2_rate.setText(dish2rate);
        String dish3rate = sharedPreferences.getString("dish3rate", "");
        dish3_rate.setText(dish3rate);
        String dish4rate = sharedPreferences.getString("dish4rate", "");
        dish4_rate.setText(dish4rate);
        String dish5rate = sharedPreferences.getString("dish5rate", "");
        dish5_rate.setText(dish5rate);
        String dish6rate = sharedPreferences.getString("dish6rate", "");
        dish6_rate.setText(dish6rate);
        String dish7rate = sharedPreferences.getString("dish7rate", "");
        dish7_rate.setText(dish7rate);
        String dish8rate = sharedPreferences.getString("dish8rate", "");
        dish8_rate.setText(dish8rate);
        String dish9rate = sharedPreferences.getString("dish9rate", "");
        dish9_rate.setText(dish9rate);
        String dish10rate = sharedPreferences.getString("dish10rate", "");
        dish10_rate.setText(dish10rate);

         dish1name = sharedPreferences.getString("dish1","");
        dish1.setText(dish1name);
         dish2name = sharedPreferences.getString("dish2", "");
         dish2.setText(dish2name);
         dish3name = sharedPreferences.getString("dish3", "");
         dish3.setText(dish3name);
         dish4name = sharedPreferences.getString("dish4", "");
         dish4.setText(dish4name);
         dish5name = sharedPreferences.getString("dish5", "");
         dish5.setText(dish5name);
         dish6name = sharedPreferences.getString("dish6", "");
         dish6.setText(dish6name);
         dish7name = sharedPreferences.getString("dish7","");
         dish7.setText(dish7name);
         dish8name = sharedPreferences.getString("dish8","");
         dish8.setText(dish8name);
         dish9name = sharedPreferences.getString("dish9","");
         dish9.setText(dish9name);
         dish10name = sharedPreferences.getString("dish10","");
         dish10.setText(dish10name);
         String val = sharedPreferences.getString("valuee","");
         value.setText(val);





        if (val.equals("free")){
            free.setVisibility(View.GONE);
            paid.setVisibility(View.VISIBLE);
        }

        if (val.equals("paid")){
            paid.setVisibility(View.GONE);
            free.setVisibility(View.VISIBLE);
        }


        String dish1stts = sharedPreferences.getString("dishstatus1","");
        dish1status.setText(dish1stts);

        String dish2stts = sharedPreferences.getString("dishstatus2","");
        dish2status.setText(dish2stts);

        String dish3stts = sharedPreferences.getString("dishstatus3","");
        dish3status.setText(dish3stts);

        String dish4stts = sharedPreferences.getString("dishstatus4","");
        dish4status.setText(dish4stts);
        String dish5stts = sharedPreferences.getString("dishstatus5","");
        dish5status.setText(dish5stts);
        String dish6stts = sharedPreferences.getString("dishstatus6","");
        dish6status.setText(dish6stts);

        String dish7stts = sharedPreferences.getString("dishstatus7","");
        dish7status.setText(dish7stts);

        String dish8stts = sharedPreferences.getString("dishstatus8","");
        dish8status.setText(dish8stts);

        String dish9stts = sharedPreferences.getString("dishstatus9","");
        dish9status.setText(dish9stts);

        String dish10stts = sharedPreferences.getString("dishstatus10","");
        dish10status.setText(dish10stts);

        if (dish1stts.equals("enable"))
        {
            dish1_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish1_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish1stts.equals("disable"))
        {
            dish1_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish1_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }

        if (dish2stts.equals("enable"))
        {
            dish2_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish2_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish2stts.equals("disable"))
        {
            dish2_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish2_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish3stts.equals("enable"))
        {
            dish3_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish3_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish3stts.equals("disable"))
        {
            dish3_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish3_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish4stts.equals("enable"))
        {
            dish4_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish4_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish4stts.equals("disable"))
        {
            dish4_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish4_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }

        if (dish5stts.equals("enable"))
        {
            dish5_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish5_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));

        }if (dish5stts.equals("disable"))
        {
            dish5_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish5_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish6stts.equals("enable"))
        {
            dish6_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish6_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish6stts.equals("disable"))
        {
            dish6_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish6_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish7stts.equals("enable"))
        {
            dish7_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish7_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish7stts.equals("disable"))
        {
            dish7_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish7_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish8stts.equals("enable"))
        {
            dish8_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish8_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish8stts.equals("disable"))
        {
            dish8_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish9_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish9stts.equals("enable"))
        {
            dish9_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish9_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish9stts.equals("disable"))
        {
            dish9_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish9_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish10stts.equals("enable"))
        {
            dish10_enable.setBackgroundColor(getResources().getColor(R.color.GreenYellow));
            dish10_disable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }
        if (dish10stts.equals("disable"))
        {
            dish10_disable.setBackgroundColor(getResources().getColor(R.color.Red));
            dish10_enable.setBackgroundColor(getResources().getColor(R.color.SlateGray));
        }



        dish1_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish1status.setText("enable");
                dish1_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish1_disable.setBackgroundColor(Color.parseColor("#708090"));

            }
        });

        dish1_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish1status.setText("disable");
                dish1_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish1_enable.setBackgroundColor(Color.parseColor("#708090"));



            }
        });



        dish2_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish2status.setText("enable");
                dish2_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish2_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish2_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish2status.setText("disable");
                dish2_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish2_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });


        dish3_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish3status.setText("enable");
                dish3_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish3_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish3_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish3status.setText("disable");
                dish3_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish3_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });


        dish4_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish4status.setText("enable");
                dish4_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish4_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish4_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish4status.setText("disable");
                dish4_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish4_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish5_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish5status.setText("enable");
                dish5_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish5_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish5_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish5status.setText("disable");
                dish5_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish5_enable.setBackgroundColor(Color.parseColor("#708090"));
            }

        });
        dish6_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish6status.setText("enable");
                dish6_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish6_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish6_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish6status.setText("disable");
                dish6_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish6_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish7_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish7status.setText("enable");
                dish7_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish7_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish7_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish7status.setText("disable");
                dish7_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish7_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish8_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish8status.setText("enable");
                dish8_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish8_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish8_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish8status.setText("disable");
                dish8_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish8_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish9_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish9status.setText("enable");
                dish9_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish9_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish9_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish9status.setText("disable");
                dish9_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish9_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish10_enable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish10status.setText("enable");
                dish10_enable.setBackgroundColor(Color.parseColor("#ADFF2F"));
                dish10_disable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });

        dish10_disable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dish10status.setText("disable");
                dish10_disable.setBackgroundColor(Color.parseColor("#FF0000"));
                dish10_enable.setBackgroundColor(Color.parseColor("#708090"));
            }
        });




        free.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                value.setText("free");
                free.setVisibility(View.GONE);
                paid.setVisibility(View.VISIBLE);

            }
        });

        paid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                value.setText("paid");
                paid.setVisibility(View.GONE);
                free.setVisibility(View.VISIBLE);

            }
        });


        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                editor.putString("email", owner_email.getText().toString().trim());
                editor.putString("phone", mobile_no.getText().toString().trim());
                editor.putString("merchant",merchant_data.getText().toString().trim());
                editor.putString("wifin",targetSSID.getText().toString().trim());
                editor.putString("wifip",targetpassword.getText().toString().trim());
                editor.putString("password",password.getText().toString().trim());

                editor.putString("dish1rate",dish1_rate.getText().toString().trim());
                editor.putString("dish2rate",dish2_rate.getText().toString().trim());
                editor.putString("dish3rate",dish3_rate.getText().toString().trim());
                editor.putString("dish4rate",dish4_rate.getText().toString().trim());
                editor.putString("dish5rate",dish5_rate.getText().toString().trim());
                editor.putString("dish6rate",dish6_rate.getText().toString().trim());
                editor.putString("dish7rate",dish7_rate.getText().toString().trim());
                editor.putString("dish8rate",dish8_rate.getText().toString().trim());
                editor.putString("dish9rate",dish9_rate.getText().toString().trim());
                editor.putString("dish10rate",dish10_rate.getText().toString().trim());



                //Dish name
                editor.putString("dish1",dish1.getText().toString().trim());
                editor.putString("dish2",dish2.getText().toString().trim());
                editor.putString("dish3",dish3.getText().toString().trim());
                editor.putString("dish4",dish4.getText().toString().trim());
                editor.putString("dish5",dish5.getText().toString().trim());
                editor.putString("dish6",dish6.getText().toString().trim());
                editor.putString("dish7",dish7.getText().toString().trim());
                editor.putString("dish8",dish8.getText().toString().trim());
                editor.putString("dish9",dish9.getText().toString().trim());
                editor.putString("dish10",dish10.getText().toString().trim());





                //Dish status
                editor.putString("dishstatus1",dish1status.getText().toString().trim());
                editor.putString("dishstatus2",dish2status.getText().toString().trim());
                editor.putString("dishstatus3",dish3status.getText().toString().trim());
                editor.putString("dishstatus4",dish4status.getText().toString().trim());
                editor.putString("dishstatus5",dish5status.getText().toString().trim());
                editor.putString("dishstatus6",dish6status.getText().toString().trim());
                editor.putString("dishstatus7",dish7status.getText().toString().trim());
                editor.putString("dishstatus8",dish8status.getText().toString().trim());
                editor.putString("dishstatus9",dish9status.getText().toString().trim());
                editor.putString("dishstatus10",dish10status.getText().toString().trim());

                editor.putString("valuee",value.getText().toString().trim());




/*                String ownername = owner_name.getText().toString();
                String machinenumber = model.getText().toString();
                String modelname =Modelname .getText().toString();
                String btaddress = other_info.getText().toString();
                String btname = sn.getText().toString();
                String city =City.getText().toString();
                String mobileno = mobile_no .getText().toString();
                String id1 =ID1 .getText().toString();
                String id2 = ID2.getText().toString();
                String id3 = ID3.getText().toString();

                String dish1name =dish1 .getText().toString();
                String dish2name = dish2.getText().toString();
                String dish3name = dish3.getText().toString();

                String dish1price =dish1_rate .getText().toString();
                String dish2price = dish2_rate.getText().toString();
                String dish3price = dish3_rate.getText().toString();*/

              //  Updaterofile(ownername,  machinenumber,  modelname,  btaddress,  btname,  city, mobileno, dish1name, dish2name, dish3name,id1,id2,id3,dish1price,dish2price,dish3price);

                    editor.apply();
                Toast.makeText(getApplicationContext(),"Saved Successfully",Toast.LENGTH_SHORT).show();
            }
        });

    }
    public static Admin getInstance() {
        return instance;
    }
    public void showSSIDDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Wi-Fi Credentials");

        // Inflate the custom dialog layout
        View dialogView = LayoutInflater.from(this).inflate(R.layout.ssid_pass_popup, null);
        builder.setView(dialogView);

        // Get references to the input fields
        EditText ssidInput = dialogView.findViewById(R.id.ssid_input);
        EditText passwordInput = dialogView.findViewById(R.id.password_input);
        Button connectButton = dialogView.findViewById(R.id.pair1);

        showSSIDDialog = builder.create();
        //showSSIDDialog.setCancelable(false); // Disable touching outside to dismiss

        // Set the button click listener
        connectButton.setOnClickListener(v -> {
            String ssid = ssidInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            Log.d("showSSIDDialog", "SSID: " + ssid + ", Password: " + password); // Log input values

            if (ssid.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "SSID and Password cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // Send SSID and Password to the server
            sendSSIDAndPasswordToServer(ssid, password);
        });

        // Show the dialog
        showSSIDDialog.show();
    }

    // Override onBackPressed to dismiss the dialog when back button is pressed
    @Override
    public void onBackPressed() {
        if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
            showSSIDDialog.dismiss(); // Dismiss the dialog when back button is pressed
        } else {
            super.onBackPressed(); // Otherwise, proceed with the default back action
        }
    }

    // Override onOptionsItemSelected to handle the action bar's back button
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {  // Handle back arrow click
            if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
                showSSIDDialog.dismiss(); // Dismiss the dialog when back arrow is pressed
            } else {
                super.onBackPressed(); // Proceed with the default back action
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    public void sendSSIDAndPasswordToServer(final String ssid, final String password) {
        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Processing...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        executorService.execute(() -> {
            String result = null;
            try {
                // Check if SSID or password is empty
                if (ssid == null || ssid.isEmpty() || password == null || password.isEmpty()) {
                    result = "SSID or Password is empty!";
                    throw new IllegalArgumentException(result);
                }

                // Ensure that SSID and password are properly URL encoded
                String encodedSSID = URLEncoder.encode(ssid, "UTF-8");
                String encodedPassword = URLEncoder.encode(password, "UTF-8");

                Log.d("sendSSIDAndPassword", "Encoded SSID: " + encodedSSID);
                Log.d("sendSSIDAndPassword", "Encoded Password: " + encodedPassword);

                String serverip = "10.42.0.1:5000";
                String endpoint = "/config";
                String urlString = "http://" + serverip + endpoint
                        + "?ssid=" + encodedSSID
                        + "&password=" + encodedPassword;

                Log.d("sendSSIDAndPassword", "URL: " + urlString);

                // Open a connection to the server
                URL url = new URL(urlString);
                HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setRequestMethod("GET");

                // Set timeouts
                urlConnection.setConnectTimeout(60000); // Increased timeout for connection
                urlConnection.setReadTimeout(60000);    // Increased timeout for reading

                int responseCode = urlConnection.getResponseCode();
                Log.d("sendSSIDAndPassword", "Response Code: " + responseCode);

                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        response.append(inputLine);
                    }
                    in.close();

                    result = response.toString();
                } else {
                    result = "Error: Server returned response code " + responseCode;
                }

            } catch (Exception e) {
                e.printStackTrace();
                result = "Error sending SSID and Password: " + e.getMessage();
            }

            final String finalResult = result;

            runOnUiThread(() -> {
                progressDialog.dismiss();
                Log.d("sendSSIDAndPassword", "Server Response: " + finalResult);

                // Check if the response contains "B2" (success)
                if (finalResult.contains("B2")) {
                    // Set the flag in SharedPreferences to indicate successful connection
                    SharedPreferences sharedPreferences = getSharedPreferences("poo2", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("connection_successful", true);  // Set the flag
                    editor.apply();

                    // Show connected dialog
                    showConnectedDialog();
                } else {
                    // Handle other responses (e.g., show retry dialog)
                    showRetryDialog();
                }
            });
        });
    }

    public void saveConnectionStatus(boolean isB2Received) {
        SharedPreferences sharedPreferences = getSharedPreferences("connectionPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("connection_successful", isB2Received);
        editor.apply();
    }
    public void showConnectedDialog() {
        // Ensure showRetryDialog is not null and is showing before dismissing
        if (showRetryDialog != null && showRetryDialog.isShowing()) {
            showRetryDialog.dismiss(); // Dismiss only if it's not null and showing
        }

        // Ensure showSSIDDialog is not null and is showing before dismissing
        if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
            showSSIDDialog.dismiss();
        }

        // Inflate the custom dialog layout
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.connect, null);
        builder.setView(dialogView);

        // Create the dialog
        AlertDialog connect = builder.create();
        connect.setCancelable(true);

        // Show the dialog
        connect.show();

        // Automatically dismiss the dialog after 2 seconds
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (connect.isShowing()) {
                connect.dismiss();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }

    public void showRetryDialog() {
        // Dismiss the SSID dialog if it's currently showing
        if (showSSIDDialog != null && showSSIDDialog.isShowing()) {
            showSSIDDialog.dismiss();
        }

        // Inflate the custom layout (retrypopup.xml)
        View dialogView = getLayoutInflater().inflate(R.layout.retrypopup, null);

        // Create the dialog using the custom layout
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        // Find the Retry button and set the onClickListener
        Button retryButton = dialogView.findViewById(R.id.Retry);
        retryButton.setOnClickListener(v -> {
            // Retry the connection by reopening SSID dialog
            showSSIDDialog();
        });

        // Create and show the dialog
        AlertDialog retryDialog = builder.create();
         // Prevent dismissal by tapping outside the dialog
        retryDialog.show();
    }


    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        View v = getCurrentFocus();

        if (v != null && (ev.getAction() == MotionEvent.ACTION_UP || ev.getAction() == MotionEvent.ACTION_MOVE) &&
                v instanceof EditText &&
                !v.getClass().getName().startsWith("android.webkit.")) {
            int[] sourceCoordinates = new int[2];
            v.getLocationOnScreen(sourceCoordinates);
            float x = ev.getRawX() + v.getLeft() - sourceCoordinates[0];
            float y = ev.getRawY() + v.getTop() - sourceCoordinates[1];

            if (x < v.getLeft() || x > v.getRight() || y < v.getTop() || y > v.getBottom()) {
                hideKeyboard(Admin.this);
            }

        }
        return super.dispatchTouchEvent(ev);
    }

    private void hideKeyboard(Activity activity) {
        findViewById(android.R.id.content).clearFocus();
        if (activity != null && activity.getWindow() != null) {
            activity.getWindow().getDecorView();
            InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(activity.getWindow().getDecorView().getWindowToken(), 0);
            }
        }
    }

//    public void onBackPressed() {
//        super.onBackPressed();
//        bluetoothSerialmain.stop();
//        Intent intent = new Intent(getApplicationContext(),MainActivity.class);
//        startActivity(intent);
//        finish();
//    }



    private void stockdialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialog.setContentView(R.layout.stockr);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCancelable(true);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;

        Button button = dialog.findViewById(R.id.savestock);
        EditText stock1 = dialog.findViewById(R.id.dish1stock);
        EditText stock2 = dialog.findViewById(R.id.dish2stock);
        EditText stock3 = dialog.findViewById(R.id.dish3stock);
        EditText stock4 = dialog.findViewById(R.id.dish4stock);
        EditText stock5 = dialog.findViewById(R.id.dish5stock);
        EditText stock6 = dialog.findViewById(R.id.dish6stock);
        EditText stock7 = dialog.findViewById(R.id.dish7stock);
        EditText stock8 = dialog.findViewById(R.id.dish8stock);
        EditText stock9 = dialog.findViewById(R.id.dish9stock);
        EditText stock10 = dialog.findViewById(R.id.dish10stock);

        TextView stock1name = dialog.findViewById(R.id.dish1stockname);
        TextView stock2name = dialog.findViewById(R.id.dish2stockname);
        TextView stock3name = dialog.findViewById(R.id.dish3stockname);
        TextView stock4name = dialog.findViewById(R.id.dish4stockname);
        TextView stock5name = dialog.findViewById(R.id.dish5stockname);
        TextView stock6name = dialog.findViewById(R.id.dish6stockname);
        TextView stock7name = dialog.findViewById(R.id.dish7stockname);
        TextView stock8name = dialog.findViewById(R.id.dish8stockname);
        TextView stock9name = dialog.findViewById(R.id.dish9stockname);
        TextView stock10name = dialog.findViewById(R.id.dish10stockname);



        SharedPreferences sharedPreferences = getSharedPreferences("jc", MODE_PRIVATE);
        //owner info
        String dishstock1 = sharedPreferences.getString("stock1", "");
        stock1.setText(dishstock1);
        String dishstock2 = sharedPreferences.getString("stock2", "");
        stock2.setText(dishstock2);
        String dishstock3 = sharedPreferences.getString("stock3", "");
        stock3.setText(dishstock3);
        String dishstock4 = sharedPreferences.getString("stock4", "");
        stock4.setText(dishstock4);
        String dishstock5 = sharedPreferences.getString("stock5", "");
        stock5.setText(dishstock5);
        String dishstock6 = sharedPreferences.getString("stock6", "");
        stock6.setText(dishstock6);
        String dishstock7 = sharedPreferences.getString("stock7", "");
        stock7.setText(dishstock7);
        String dishstock8 = sharedPreferences.getString("stock8", "");
        stock8.setText(dishstock8);
        String dishstock9 = sharedPreferences.getString("stock9", "");
        stock9.setText(dishstock9);
        String dishstock10 = sharedPreferences.getString("stock10", "");
        stock10.setText(dishstock10);





        stock1name.setText(dish1name);
        stock2name.setText(dish2name);
        stock3name.setText(dish3name);
        stock4name.setText(dish4name);
        stock5name.setText(dish5name);
        stock6name.setText(dish6name);
        stock7name.setText(dish7name);
        stock8name.setText(dish8name);
        stock9name.setText(dish9name);
        stock10name.setText(dish10name);


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                SharedPreferences sharedPreferences = getSharedPreferences("jc", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                //owner info.
                editor.putString("stock1", stock1.getText().toString().trim());
                editor.putString("stock2", stock2.getText().toString().trim());
                editor.putString("stock3",stock3.getText().toString().trim());
                editor.putString("stock4",stock4.getText().toString().trim());
                editor.putString("stock5",stock5.getText().toString().trim());
                editor.putString("stock6",stock6.getText().toString().trim());
                editor.putString("stock7",stock7.getText().toString().trim());
                editor.putString("stock8",stock8.getText().toString().trim());
                editor.putString("stock9",stock9.getText().toString().trim());
                editor.putString("stock10",stock10.getText().toString().trim());
                Toast.makeText(getApplicationContext(),"Stock Saved Successfully",Toast.LENGTH_SHORT).show();
                editor.apply();
                dialog.dismiss();

            }
        });
        if(!((Activity) context).isFinishing())
        {
            //show dialog
            dialog.show();
        }

    }

private void init(){
    owner_email = findViewById(R.id.editemail);
    mobile_no = findViewById(R.id.editno);
    password = findViewById(R.id.editpass);
//    bt_name = findViewById(R.id.btname);
//    bt_add = findViewById(R.id.btadd);
    targetSSID= findViewById(R.id.wifiname);
    targetpassword=findViewById(R.id.wifipassword);
    merchant_data = findViewById(R.id.editmid);

    home = findViewById(R.id.home);
    stock=findViewById(R.id.stock);
    dish1 = findViewById(R.id.admin_optn1_name);
    dish2 = findViewById(R.id.admin_optn2_name);
    dish3 = findViewById(R.id.admin_optn3_name);
    dish4 = findViewById(R.id.admin_optn4_name);
    dish5 = findViewById(R.id.admin_optn5_name);
    dish6 = findViewById(R.id.admin_optn6_name);
    dish7 = findViewById(R.id.admin_optn7_name);
    dish8 = findViewById(R.id.admin_optn8_name);
    dish9 = findViewById(R.id.admin_optn9_name);
    dish10 = findViewById(R.id.admin_optn10_name);

    dish1_rate = findViewById(R.id.admin_optn1_rate);
    dish2_rate = findViewById(R.id.admin_optn2_rate);
    dish3_rate = findViewById(R.id.admin_optn3_rate);
    dish4_rate = findViewById(R.id.admin_optn4_rate);
    dish5_rate = findViewById(R.id.admin_optn5_rate);
    dish6_rate = findViewById(R.id.admin_optn6_rate);
    dish7_rate = findViewById(R.id.admin_optn7_rate);
    dish8_rate = findViewById(R.id.admin_optn8_rate);
    dish9_rate = findViewById(R.id.admin_optn9_rate);
    dish10_rate = findViewById(R.id.admin_optn10_rate);


    dish1status = findViewById(R.id.optn1_status);
    dish2status = findViewById(R.id.optn2_status);
    dish3status = findViewById(R.id.optn3_status);
    dish4status = findViewById(R.id.optn4_status);
    dish5status = findViewById(R.id.optn5_status);
    dish6status = findViewById(R.id.optn6_status);
    dish7status = findViewById(R.id.optn7_status);
    dish8status = findViewById(R.id.optn8_status);
    dish9status = findViewById(R.id.optn9_status);
    dish10status = findViewById(R.id.optn10_status);


    dish1_enable = findViewById(R.id.dish1_enable);
    dish1_disable = findViewById(R.id.dish1_disable);
    dish2_enable = findViewById(R.id.dish2_enable);
    dish2_disable = findViewById(R.id.dish2_disable);
    dish3_enable = findViewById(R.id.dish3_enable);
    dish3_disable = findViewById(R.id.dish3_disable);
    dish4_enable = findViewById(R.id.dish4_enable);
    dish4_disable = findViewById(R.id.dish4_disable);
    dish5_enable = findViewById(R.id.dish5_enable);
    dish5_disable = findViewById(R.id.dish5_disable);
    dish6_enable = findViewById(R.id.dish6_enable);
    dish6_disable = findViewById(R.id.dish6_disable);
    dish7_enable = findViewById(R.id.dish7_enable);
    dish7_disable = findViewById(R.id.dish7_disable);
    dish8_enable = findViewById(R.id.dish8_enable);
    dish8_disable = findViewById(R.id.dish8_disable);
    dish9_enable = findViewById(R.id.dish9_enable);
    dish9_disable = findViewById(R.id.dish9_disable);
    dish10_enable = findViewById(R.id.dish10_enable);
    dish10_disable = findViewById(R.id.dish10_disable);


    save = findViewById(R.id.save);
    ID1=findViewById(R.id.sr1);
    ID2=findViewById(R.id.sr2);
    ID3=findViewById(R.id.sr3);
    ID4=findViewById(R.id.sr4);
    ID5=findViewById(R.id.sr5);
    ID6=findViewById(R.id.sr6);
    ID7=findViewById(R.id.sr7);
    ID8=findViewById(R.id.sr8);
    ID9=findViewById(R.id.sr9);
    ID10=findViewById(R.id.sr10);
    free = findViewById(R.id.free);
    paid = findViewById(R.id.paid);
    value = findViewById(R.id.value);
}
}