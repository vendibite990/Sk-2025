package com.example.SK;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Menu extends AppCompatActivity {

    TextView menu_dish1, menu_dish2,  menu_dish3, menu_dish4, menu_dish5,menu_dish6,menu_dish7,menu_dish8,menu_dish9,menu_dish10,
            menu_dish1_rate, menu_dish2_rate,  menu_dish3_rate, menu_dish4_rate,menu_dish5_rate,  menu_dish6_rate,menu_dish7_rate,menu_dish8_rate,menu_dish9_rate,menu_dish10_rate,
            dish1_quant, dish2_quant, dish3_quant, dish4_quant,dish5_quant, dish6_quant,dish7_quant,dish8_quant,dish9_quant,dish10_quant, menu_total;
    Button   dish1_addbtn, dish2_addbtn, dish3_addbtn,dish4_addbtn,dish5_addbtn,dish6_addbtn,dish7_addbtn,dish8_addbtn,dish9_addbtn,dish10_addbtn,dish ,dish1_miunsbtn,dish2_miunsbtn,dish3_miunsbtn, dish4_miunsbtn,dish5_miunsbtn,dish6_miunsbtn,dish7_miunsbtn,dish8_miunsbtn,dish9_miunsbtn,dish10_miunsbtn;
    public static ArrayList<Orderitem> arrayList=new ArrayList();
    List<Orderitem> orderItems = new ArrayList<>();
    TextView home,save;
    private AlertDialog milkDialog;

    Animation blink;
    TextView  addbottle,dish1quantity,dish2quantity,dish3quantity,dish4quantity,dish5quantity,dish6quantity,dish7quantity,dish8quantity,dish9quantity,dish10quantity
    ,dish1stock,dish2stock,dish3stock,dish4stock,dish5stock,dish6stock,dish7stock,dish8stock,dish9stock,dish10stock;
    ImageView img1,img2,img3,img4,img5,img6,img7,img8,img9,img10;
    String dish1stts,dish2stts,dish3stts,dish4stts,dish5stts,dish6stts,dish7stts,dish8stts,dish9stts,dish10stts;
    LinearLayout  menu_linear1, menu_linear2, menu_linear3, menu_linear4, menu_linear5,menu_linear6,menu_linear7,menu_linear8,menu_linear9,menu_linear10, linear1,linear2,linear3,linear4,linear5,linear6,linear7,linear8,linear9,linear10;
    int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0,count6 = 0,count7=0,count8=0,count9=0,count10=0,count11=0;
    double cart;
    double dish1_total, dish2_total, dish3_total, dish4_total, dish5_total, dish6_total,dish7_total,dish8_total,dish9_total,dish10_total;

    String dish1rate,dish2rate,dish3rate,dish4rate,dish5rate,dish6rate,dish7rate,dish8rate,dish9rate,dish10rate,dish11rat,quant1,quant2,quant3,quant4,quant5,quant6,quant7,quant8,quant9,quant10;
    String  dish_1,dish_2,dish_3,dish_4,dish_5,dish_6,dish_7,dish_8,dish_9,dish_10;
    MediaPlayer mMediaPlayer;
    Context context;
    String dishstock1,dishstock2,dishstock3,dishstock4,dishstock5,dishstock6,dishstock7,dishstock8,dishstock9,dishstock10;
    int dishstock1new,dishstock2new,dishstock3new,dishstock4new,dishstock5new,dishstock6new,dishstock7new,dishstock8new,dishstock9new,dishstock10new;
    SharedPreferences sharedPreferencesnew;
    public static HashMap<String, String> hasordecode = new HashMap<>();
    public static HashMap<String, Integer> hasordecodelist = new HashMap<>();
    public static HashMap<String, Integer> hasordecodeliststock = new HashMap<>();
    private HorizontalScrollView horizontalScrollView;
    private LinearLayout menuContainer;
    int dish_total;
    private ImageView arrowLeft, arrowRight;
    private int totalMenuItems = 10;  // Total menu items
    private int visibleItemsCount = 5; // Items visible at a time
    private int currentStartIndex = 0; // Current position of the first visible item
    int menuItemWidth = 230; // Example value; adjust based on your layout


    String mailid, password;
    IdleCountDownTimer idleCountDownTimer;
    int i=0;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
private void manageNetworkConnections(Boolean isEthernet) {
    Log.d("Network", "inside the Managing network connections");
    // Get the connectivity manager
    ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
    if (isEthernet){
        // Check if Ethernet is available
        NetworkRequest ethernetRequest = new NetworkRequest.Builder()
                .addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
                .build();

        connectivityManager.requestNetwork(ethernetRequest, new ConnectivityManager.NetworkCallback() {
            @Override
            public void onAvailable(Network network) {
                Log.d("Network", "Ethernet is available");

                // Bind Ethernet network only if it's not bound already
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Network activeNetwork = connectivityManager.getBoundNetworkForProcess();
                    if (activeNetwork != null) {
                        Log.d("Network", "Releasing currently bound network before binding Ethernet");
                        connectivityManager.bindProcessToNetwork(null); // Unbind the current network
                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    connectivityManager.bindProcessToNetwork(network); // Bind Ethernet
                    Log.d("network Log:"," Ethernet Succesfully Bind");
                }
                Log.d("Network", "Bound to Ethernet");
            }

            @Override
            public void onUnavailable() {
                Log.d("Network", "Ethernet is unavailable");
            }
        });

    }
    else {
        // Check if Wi-Fi is available
        NetworkRequest wifiRequest = new NetworkRequest.Builder()
                .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
                .build();

        connectivityManager.requestNetwork(wifiRequest, new ConnectivityManager.NetworkCallback() {
            @Override
            public void onAvailable(Network network) {
                Log.d("Network", "Wi-Fi is available");

                // Check if Ethernet is bound and unbind it if necessary
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Network activeNetwork = connectivityManager.getBoundNetworkForProcess();
                    if (activeNetwork != null) {
                        Log.d("Network", "Releasing currently bound network before binding Wi-Fi");
                        connectivityManager.bindProcessToNetwork(null); // Unbind the current network
                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    connectivityManager.bindProcessToNetwork(network); // Bind Wi-Fi
                    Log.d("network Log:","wifi Succesfully Bind");
                }
                Log.d("Network", "Bound to Wi-Fi");
            }

            @Override
            public void onUnavailable() {
                Log.d("Network", "Wi-Fi is unavailable");
            }
        });

    }
}

    @Override
    protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_menu);
        if (getSupportActionBar()!=null){
            getSupportActionBar().hide();
        }
        overridePendingTransition(R.anim.enter_activity, R.anim.exit_activity);
        idleCountDownTimer = new IdleCountDownTimer(30000, 30000);
        idleCountDownTimer.start();
        context=this;
        init();
        // Initialize the arrow views
        arrowLeft = findViewById(R.id.arrowLeft); // Find the left arrow by its ID
        arrowRight = findViewById(R.id.arrowRight); // Find the right arrow by its ID

        // Check if the views are not null
        if (arrowLeft == null || arrowRight == null) {
            Log.e("MenuActivity", "Arrow views are not initialized properly.");
            return; // Exit early if the views are not found
        }

        // Set listeners for arrows
        arrowLeft.setOnClickListener(v -> scrollLeft());
        arrowRight.setOnClickListener(v -> scrollRight());

        // Initialize other components and variables
        totalMenuItems = 10; // Example, replace with dynamic value
        visibleItemsCount = 5; // Example, replace with your logic
        currentStartIndex = 0;





        hasordecode.clear();
        hasordecodelist.clear();
        hasordecodeliststock.clear();
        blink = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_blink);
        try {
            mMediaPlayer = new MediaPlayer();
            mMediaPlayer = MediaPlayer.create(this, R.raw.selectmenu);
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setLooping(false);
            mMediaPlayer.start();
        }catch (Exception e){}

        // Assume each menu item width is fixed
        //menuItemWidth = getResources().getDimensionPixelSize(R.dimen.menu_item_width);

        // Call initializeMenu
       // initializeMenu();

        sharedPreferencesnew = getSharedPreferences("jc", MODE_PRIVATE);
        //owner info
        try {
            dishstock1 = sharedPreferencesnew.getString("stock1","");
            dish1stock.setText("Qty" + ": "  + dishstock1);
        }catch (Exception e){}
        try {
            dishstock2 = sharedPreferencesnew.getString("stock2","");
            dish2stock.setText("Stock Qty" + ": "  + dishstock2);
        }catch (Exception e){}
        try {
            dishstock3 = sharedPreferencesnew.getString("stock3","");
            dish3stock.setText("Stock Qty" + ": "  + dishstock3);
        }catch (Exception e){}


        try {
            dishstock4 = sharedPreferencesnew.getString("stock4","");
            dish4stock.setText("Stock Qty" + ": "  + dishstock4);
        }catch (Exception e){}
        try {
            dishstock5 = sharedPreferencesnew.getString("stock5","");
            dish5stock.setText("Stock Qty" + ": "  + dishstock5);
        }catch (Exception e){}
        try {
            dishstock5 = sharedPreferencesnew.getString("stock5","");
            dish5stock.setText("Qty" + ": "  + dishstock5);
        }catch (Exception e){}
        try {
            dishstock6 = sharedPreferencesnew.getString("stock6","");
            dish6stock.setText("Qty" + ": "  + dishstock6);
        }catch (Exception e){}
        try {
            dishstock7 = sharedPreferencesnew.getString("stock7","");
            dish7stock.setText("Qty" + ": "  + dishstock7);
        }catch (Exception e){}
        try {
            dishstock8 = sharedPreferencesnew.getString("stock8","");
            dish8stock.setText("Qty" + ": "  + dishstock8);
        }catch (Exception e){}
        try {
            dishstock9 = sharedPreferencesnew.getString("stock9","");
            dish9stock.setText("Qty" + ": "  + dishstock9);
        }catch (Exception e){}
        try {
            dishstock10 = sharedPreferencesnew.getString("stock10","");
            dish10stock.setText("Qty" + ": "  + dishstock10);
        }catch (Exception e){}


        try {
            dishstock1new= Integer.parseInt(dishstock1);
            dishstock2new= Integer.parseInt(dishstock2);
            dishstock3new= Integer.parseInt(dishstock3);
            dishstock4new= Integer.parseInt(dishstock4);
            dishstock5new= Integer.parseInt(dishstock5);
            dishstock6new= Integer.parseInt(dishstock6);
            dishstock7new= Integer.parseInt(dishstock7);
            dishstock8new= Integer.parseInt(dishstock8);
            dishstock9new= Integer.parseInt(dishstock9);
            dishstock10new= Integer.parseInt(dishstock10);

        }catch (Exception e){}
        // Dish 1
        if (dishstock1new <= 0) {
            img1.setImageResource(R.drawable.outofstock);
            img1.setEnabled(false);
            img1.clearAnimation();
            linear1.setVisibility(View.INVISIBLE);
        } else {
            img1.setImageResource(R.drawable.sk1);
            img1.setEnabled(true);
            linear1.setVisibility(View.VISIBLE);
        }

// Dish 2
        if (dishstock2new <= 0) {
            img2.setImageResource(R.drawable.outofstock);
            img2.setEnabled(false);
            img2.clearAnimation();
            linear2.setVisibility(View.INVISIBLE);
        } else {
            img2.setImageResource(R.drawable.sk2);
            img2.setEnabled(true);
            linear2.setVisibility(View.VISIBLE);
        }

// Dish 3
        if (dishstock3new <= 0) {
            img3.setImageResource(R.drawable.outofstock);
            img3.setEnabled(false);
            img3.clearAnimation();
            linear3.setVisibility(View.INVISIBLE);
        } else {
            img3.setImageResource(R.drawable.sk3);
            img3.setEnabled(true);
            linear3.setVisibility(View.VISIBLE);
        }

// Dish 4
        if (dishstock4new <= 0) {
            img4.setImageResource(R.drawable.outofstock);
            img4.setEnabled(false);
            img4.clearAnimation();
            linear4.setVisibility(View.INVISIBLE);
        } else {
            img4.setImageResource(R.drawable.sk4);
            img4.setEnabled(true);
            linear4.setVisibility(View.VISIBLE);
        }

// Dish 5
        if (dishstock5new <= 0) {
            img5.setImageResource(R.drawable.outofstock);
            img5.setEnabled(false);
            img5.clearAnimation();
            linear5.setVisibility(View.INVISIBLE);
        } else {
            img5.setImageResource(R.drawable.sk1);
            img5.setEnabled(true);
            linear5.setVisibility(View.VISIBLE);
        }

// Dish 6
        if (dishstock6new <= 0) {
            img6.setImageResource(R.drawable.outofstock);
            img6.setEnabled(false);
            img6.clearAnimation();
            linear6.setVisibility(View.INVISIBLE);
        } else {
            img6.setImageResource(R.drawable.sk1);
            img6.setEnabled(true);
            linear6.setVisibility(View.VISIBLE);
        }

// Dish 7
        if (dishstock7new <= 0) {
            img7.setImageResource(R.drawable.outofstock);
            img7.setEnabled(false);
            img7.clearAnimation();
            linear7.setVisibility(View.INVISIBLE);
        } else {
            img7.setImageResource(R.drawable.sk1);
            img7.setEnabled(true);
            linear7.setVisibility(View.VISIBLE);
        }

// Dish 8
        if (dishstock8new <= 0) {
            img8.setImageResource(R.drawable.outofstock);
            img8.setEnabled(false);
            img8.clearAnimation();
            linear8.setVisibility(View.INVISIBLE);
        } else {
            img8.setImageResource(R.drawable.sk1);
            img8.setEnabled(true);
            linear8.setVisibility(View.VISIBLE);
        }

// Dish 9
        if (dishstock9new <= 0) {
            img9.setImageResource(R.drawable.outofstock);
            img9.setEnabled(false);
            img9.clearAnimation();
            linear9.setVisibility(View.INVISIBLE);
        } else {
            img9.setImageResource(R.drawable.sk1);
            img9.setEnabled(true);
            linear9.setVisibility(View.VISIBLE);
        }

// Dish 10
        if (dishstock10new <= 0) {
            img10.setImageResource(R.drawable.outofstock);
            img10.setEnabled(false);
            img10.clearAnimation();
            linear10.setVisibility(View.INVISIBLE);
        } else {
            img10.setImageResource(R.drawable.sk1);
            img10.setEnabled(true);
            linear10.setVisibility(View.VISIBLE);
        }


        horizontalScrollView = findViewById(R.id.horizontalScrollView);
        menuContainer = findViewById(R.id.main);
        arrowLeft = findViewById(R.id.arrowLeft);  // Reference to the left arrow (arrow1)
        arrowRight = findViewById(R.id.arrowRight); // Reference to the right arrow (arrow2)



        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        mailid = sharedPreferences.getString("email", "");
        password = sharedPreferences.getString("password", "");
        //dish rate
        dish1rate = sharedPreferences.getString("dish1rate", "");
        menu_dish1_rate.setText("Rs " + dish1rate+".00");
        dish2rate = sharedPreferences.getString("dish2rate", "");
        menu_dish2_rate.setText("Rs " + dish2rate+".00");
        dish3rate = sharedPreferences.getString("dish3rate", "");
        menu_dish3_rate.setText("Rs " + dish3rate+".00");
        dish4rate = sharedPreferences.getString("dish4rate", "");
        menu_dish4_rate.setText("Rs " + dish4rate+".00");
        dish5rate = sharedPreferences.getString("dish5rate", "");
        menu_dish5_rate.setText("Rs " + dish5rate+".00");
        dish6rate = sharedPreferences.getString("dish6rate", "");
        menu_dish6_rate.setText("Rs " + dish6rate+".00");
        dish7rate = sharedPreferences.getString("dish7rate", "");
        menu_dish7_rate.setText("Rs " + dish7rate+".00");
        dish8rate = sharedPreferences.getString("dish8rate", "");
        menu_dish8_rate.setText("Rs " + dish8rate+".00");
        dish9rate = sharedPreferences.getString("dish9rate", "");
        menu_dish9_rate.setText("Rs " + dish9rate+".00");
        dish10rate = sharedPreferences.getString("dish10rate", "");
        menu_dish10_rate.setText("Rs " + dish10rate+".00");

        //Dish Name

        dish_1 = sharedPreferences.getString("dish1", "");
        menu_dish1.setText(dish_1);
        dish_2 = sharedPreferences.getString("dish2", "");
        menu_dish2.setText(dish_2);
        dish_3 = sharedPreferences.getString("dish3", "");
        menu_dish3.setText(dish_3);
        dish_4 = sharedPreferences.getString("dish4", "");
        menu_dish4.setText(dish_4);
        dish_5 = sharedPreferences.getString("dish5", "");
        menu_dish5.setText(dish_5);
        dish_6 = sharedPreferences.getString("dish6", "");
        menu_dish6.setText(dish_6);
        dish_7 = sharedPreferences.getString("dish7", "");
        menu_dish7.setText(dish_7);
        dish_8 = sharedPreferences.getString("dish8", "");
        menu_dish8.setText(dish_8);
        dish_9 = sharedPreferences.getString("dish9", "");
        menu_dish9.setText(dish_9);
        dish_10 = sharedPreferences.getString("dish10", "");
        menu_dish10.setText(dish_10);

        //dish status

        dish1stts = sharedPreferences.getString("dishstatus1", "");
        dish2stts = sharedPreferences.getString("dishstatus2", "");
        dish3stts = sharedPreferences.getString("dishstatus3", "");
        dish4stts = sharedPreferences.getString("dishstatus4", "");
        dish5stts = sharedPreferences.getString("dishstatus5", "");
        dish6stts = sharedPreferences.getString("dishstatus6", "");
        dish7stts = sharedPreferences.getString("dishstatus7", "");
        dish8stts = sharedPreferences.getString("dishstatus8", "");
        dish9stts = sharedPreferences.getString("dishstatus9", "");
        dish10stts = sharedPreferences.getString("dishstatus10", "");

        if (dish1stts.contains("disable")) {
            menu_linear1.setVisibility(View.GONE);
        }
        if (dish2stts.contains("disable")) {
            menu_linear2.setVisibility(View.GONE);
        }
        if (dish3stts.contains("disable")) {
            menu_linear3.setVisibility(View.GONE);
        }
        if (dish4stts.contains("disable")) {
            menu_linear4.setVisibility(View.GONE);
        }
        if (dish5stts.contains("disable")) {
            menu_linear5.setVisibility(View.GONE);
        }
        if (dish6stts.contains("disable")) {
            menu_linear6.setVisibility(View.GONE);
        }
        if (dish7stts.contains("disable")) {
            menu_linear7.setVisibility(View.GONE);
        }
        if (dish8stts.contains("disable")) {
            menu_linear8.setVisibility(View.GONE);
        }
        if (dish9stts.contains("disable")) {
            menu_linear9.setVisibility(View.GONE);

        }
        if (dish10stts.contains("disable")) {
            menu_linear10.setVisibility(View.GONE);
            // Count the number of visible items
            int visibleItemsCount = getVisibleMenuItemCount();

            // Update the arrow visibility based on the number of visible items
            updateArrowVisibility(visibleItemsCount);
        }
        dish1_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {


                    double quantity = Double.parseDouble(dish1_quant.getText().toString());

                    if (quantity > 0) {
                        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                        dish_1 = sharedPreferences.getString("dish1", "");
                        menu_dish1.setText(dish_1);

                        dish1_total = quantity * Double.parseDouble(sharedPreferences.getString("dish1rate", "0"));

                        Milkdialog(dish_1, dish1_total, quantity, 1);
                    } else {
                        dish1_total = 0;
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid quantity.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                updateTotal();
            }
        });

        dish2_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    double quantity = Double.parseDouble(dish2_quant.getText().toString());

                    if (quantity > 0) {
                        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                        dish_2 = sharedPreferences.getString("dish2", "");
                        menu_dish2.setText(dish_2);

                        dish2_total = quantity * Double.parseDouble(sharedPreferences.getString("dish2rate", "0"));

                        Milkdialog(dish_2, dish2_total, quantity, 2);
                    } else {
                        dish2_total = 0;
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid quantity.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                updateTotal();
            }
        });

        dish3_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    double quantity = Double.parseDouble(dish3_quant.getText().toString());

                    if (quantity > 0) {
                        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                        dish_3 = sharedPreferences.getString("dish3", "");
                        menu_dish3.setText(dish_3);

                        dish3_total = quantity * Double.parseDouble(sharedPreferences.getString("dish3rate", "0"));

                        Milkdialog(dish_3, dish3_total, quantity, 3);
                    } else {
                        dish3_total = 0;
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid quantity.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                updateTotal();
            }
        });

        dish4_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    double quantity = Double.parseDouble(dish4_quant.getText().toString());

                    if (quantity > 0) {
                        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                        dish_4 = sharedPreferences.getString("dish4", "");
                        menu_dish4.setText(dish_4);

                        dish4_total = quantity * Double.parseDouble(sharedPreferences.getString("dish4rate", "0"));

                        Milkdialog(dish_4, dish4_total, quantity, 4);
                    } else {
                        dish4_total = 0;
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid quantity.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                updateTotal();
            }
        });

// Dish 5 TextWatcher
        dish5_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    double quantity = Double.parseDouble(dish5_quant.getText().toString());

                    if (quantity > 0) {  // ✅ Only show dialog if quantity > 0
                        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
                        dish_5 = sharedPreferences.getString("dish5", "");
                        menu_dish5.setText(dish_5);

                        // Update total price for dish5
                        dish5_total = quantity * Double.parseDouble(sharedPreferences.getString("dish5rate", "0"));

                        // Show MilkDialog only if quantity > 0
                        Milkdialog(dish_5, dish5_total, quantity, 5);
                    } else {
                        dish5_total = 0; // Reset total if quantity is 0
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid quantity.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update total menu price
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        dish6_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    // Get quantity from user input for dish 6
                    double quantity = Double.parseDouble(dish6_quant.getText().toString());

                    // Update dish6 total (price * quantity)
                    dish6_total = quantity * Double.parseDouble(dish6rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;

                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;

                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;


                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock6new) {
                        dish6_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish6_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total + dish6_total+ dish7_total+ dish8_total+ dish9_total+ dish10_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish7_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {


                    // Get quantity from user input for dish 7
                    double quantity = Double.parseDouble(dish7_quant.getText().toString());

                    // Update dish7 total (price * quantity)
                    dish7_total = quantity * Double.parseDouble(dish7rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock7new) {
                        dish7_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish7_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total + dish6_total + dish7_total+ dish8_total+ dish9_total+ dish10_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        dish8_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    // Get quantity from user input for dish 8
                    double quantity = Double.parseDouble(dish8_quant.getText().toString());

                    // Update dish8 total (price * quantity)
                    dish8_total = quantity * Double.parseDouble(dish8rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock8new) {
                        dish8_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish8_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total + dish6_total + dish7_total + dish8_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        dish9_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {

                    // Get quantity from user input for dish 9
                    double quantity = Double.parseDouble(dish9_quant.getText().toString());

                    // Update dish9 total (price * quantity)
                    dish9_total = quantity * Double.parseDouble(dish9rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock9new) {
                        dish9_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish9_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total + dish6_total + dish7_total + dish8_total + dish9_total + dish10_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });


        dish10_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // No operation needed
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    // Get quantity from user input for dish 10
                    double quantity = Double.parseDouble(dish10_quant.getText().toString());

                    // Update dish10 total (price * quantity)
                    dish10_total = quantity * Double.parseDouble(dish10rate);

                    // Update cart total based on available stock
                    double cartTotal = 0;
                    cartTotal += (quantity <= dishstock1new) ? Double.parseDouble(dish1_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock2new) ? Double.parseDouble(dish2_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock3new) ? Double.parseDouble(dish3_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock4new) ? Double.parseDouble(dish4_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock5new) ? Double.parseDouble(dish5_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock6new) ? Double.parseDouble(dish6_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock7new) ? Double.parseDouble(dish7_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock8new) ? Double.parseDouble(dish8_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock9new) ? Double.parseDouble(dish9_quant.getText().toString()) : 0;
                    cartTotal += (quantity <= dishstock10new) ? Double.parseDouble(dish10_quant.getText().toString()) : 0;

                    // Disable or enable buttons based on stock and cart total
                    if (quantity >= dishstock10new) {
                        dish10_addbtn.setEnabled(false);  // Disable add button if stock is exceeded
                    } else {
                        dish10_addbtn.setEnabled(true);   // Enable add button if stock is available
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(),
                            "Please ensure product Name and Price are added in the admin screen.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Update the total after text change
                double total = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total + dish6_total + dish7_total + dish8_total + dish9_total + dish10_total;
                menu_total.setText(String.format("%.2f", total));
            }
        });

        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                // Start animation for img1 and clear animations for other images
                img1.startAnimation(blink);
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count1 < 1) { // Ensure order does not exceed stock
                    count1++;
                    dish1display(count1);
                    hasordecodelist.put("1", count1);
                    hasordecodeliststock.put("1", count1);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock1new - count1 <= 0) {
                    img1.setImageResource(R.drawable.outofstock);
                    img1.setEnabled(false);
                } else {
                    img1.setImageResource(R.drawable.sk1);
                    img1.setEnabled(true);
                }
            }
        });

        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1 =0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish1_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                // Start animation for img2 and clear animations for other images
                img2.startAnimation(blink);
                img1.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count2 < 1) { // Ensure order does not exceed stock
                    count2++;
                    dish2display(count2);
                    hasordecodelist.put("2", count2);
                    hasordecodeliststock.put("2", count2);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock2new - count2 <= 0) {
                    img2.setImageResource(R.drawable.outofstock);
                    img2.setEnabled(false);
                } else {
                    img2.setImageResource(R.drawable.sk2); // Replace with actual image
                    img2.setEnabled(true);
                }
            }
        });

        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1 =0;
                count2 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish1_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                // Start animation for img3 and clear animations for other images
                img3.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count3 < 1) { // Ensure order does not exceed stock
                    count3++;
                    dish3display(count3);
                    hasordecodelist.put("3", count3);
                    hasordecodeliststock.put("3", count3);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock3new - count3 <= 0) {
                    img3.setImageResource(R.drawable.outofstock);
                    img3.setEnabled(false);
                } else {
                    img3.setImageResource(R.drawable.sk3); // Replace with actual image
                    img3.setEnabled(true);
                }
            }
        });

        img4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img4 and clear animations for other images
                count1 =0;
                count2 = 0;
                count3 = 0;

                count5 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish1_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                img4.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count4 < 1) { // Ensure order does not exceed stock
                    count4++;

                    dish4display(count4);
                    hasordecodelist.put("4", count4);
                    hasordecodeliststock.put("4", count4);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock4new - count4 <= 0) {
                    img4.setImageResource(R.drawable.outofstock);
                    img4.setEnabled(false);
                } else {
                    img4.setImageResource(R.drawable.sk4); // Replace with actual image
                    img4.setEnabled(true);
                }
            }
        });

        img5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish1_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                // Start animation for img5 and clear animations for other images
                img5.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count5 < 1) { // Ensure order does not exceed stock
                    count5++;
                    dish5display(count5);
                    hasordecodelist.put("5", count5);
                    hasordecodeliststock.put("5", count5);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock5new - count5 <= 0) {
                    img5.setImageResource(R.drawable.outofstock);
                    img5.setEnabled(false);
                } else {
                    img5.setImageResource(R.drawable.sk1); // Replace with actual image
                    img5.setEnabled(true);
                }
            }
        });

        img6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img6 and clear animations for other images
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish1_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                img6.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count6 < 1) { // Ensure order does not exceed stock
                    count6++;
                    dish6display(count6);
                    hasordecodelist.put("6", count6);
                    hasordecodeliststock.put("6", count6);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock6new - count6 <= 0) {
                    img6.setImageResource(R.drawable.outofstock);
                    img6.setEnabled(false);
                } else {
                    img6.setImageResource(R.drawable.sk1); // Replace with actual image
                    img6.setEnabled(true);
                }
            }
        });

        img7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img7 and clear animations for other images
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count8 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish1_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                img7.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count7 < 1) { // Ensure order does not exceed stock
                    count7++;
                    dish7display(count7);
                    hasordecodelist.put("7", count7);
                    hasordecodeliststock.put("7", count7);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock7new - count7 <= 0) {
                    img7.setImageResource(R.drawable.outofstock);
                    img7.setEnabled(false);
                } else {
                    img7.setImageResource(R.drawable.sk1); // Replace with actual image
                    img7.setEnabled(true);
                }
            }
        });

        img8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count7 = 0;
                count9 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish1_quant.setText("0");
                dish9_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                // Start animation for img8 and clear animations for other images
                img8.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img9.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count8 < 1) { // Ensure order does not exceed stock
                    count8++;
                    dish8display(count8);
                    hasordecodelist.put("8", count8);
                    hasordecodeliststock.put("8", count8);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock8new - count8 <= 0) {
                    img8.setImageResource(R.drawable.outofstock);
                    img8.setEnabled(false);
                } else {
                    img8.setImageResource(R.drawable.sk1); // Replace with actual image
                    img8.setEnabled(true);
                }
            }
        });

        img9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img9 and clear animations for other images
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count10 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish1_quant.setText("0");
                dish10_quant.setText("0");
                dish_total=0;
                img9.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img10.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count9 < 1) { // Ensure order does not exceed stock
                    count9++;
                    dish9display(count9);
                    hasordecodelist.put("9", count9);
                    hasordecodeliststock.put("9", count9);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock9new - count9 <= 0) {
                    img9.setImageResource(R.drawable.outofstock);
                    img9.setEnabled(false);
                } else {
                    img9.setImageResource(R.drawable.sk1); // Replace with actual image
                    img9.setEnabled(true);
                }
            }
        });

        img10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start animation for img10 and clear animations for other images
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                count7 = 0;
                count8 = 0;
                count9 = 0;
                count11 =0;
                dish2_quant.setText("0");
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish6_quant.setText("0");
                dish7_quant.setText("0");
                dish8_quant.setText("0");
                dish9_quant.setText("0");
                dish1_quant.setText("0");
                dish_total=0;
                img10.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img3.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                img6.clearAnimation();
                img7.clearAnimation();
                img8.clearAnimation();
                img9.clearAnimation();

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception, log if necessary
                }

                // Increment count and update dish count display
                if (count10 < 1) { // Ensure order does not exceed stock
                    count10++;
                    dish10display(count10);
                    hasordecodelist.put("10", count10);
                    hasordecodeliststock.put("10", count10);
                } else {
                    // Show "Out of Stock" message if stock is insufficient
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock10new - count10 <= 0) {
                    img10.setImageResource(R.drawable.outofstock);
                    img10.setEnabled(false);
                } else {
                    img10.setImageResource(R.drawable.sk1); // Replace with actual image
                    img10.setEnabled(true);
                }
            }
        });


        dish1_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count1 < 1) { // Check if current order is within the available stock
                    count1++;
                    dish1display(count1);
                    hasordecodelist.put("1", count1);
                    hasordecodeliststock.put("1", count1);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock1new - count1 <= 0) {
                    img1.setImageResource(R.drawable.outofstock);
                    img1.setEnabled(false);
                    img1.clearAnimation();
                    linear1.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish minus button logic
        dish1_miunsbtn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count1 > 0) {
                    count1--;
                    dish1display(count1);
                    hasordecodelist.put("1", count1);
                }

                // Update stock status dynamically
                if (dishstock1new - count1 > 0) {
                    img1.setImageResource(R.drawable.sk1);
                    img1.setEnabled(true);
                    linear1.setVisibility(View.VISIBLE);
                }
            }
        });


        // Dish 2 - Add button logic
        dish2_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;

                    count3 = 0;
                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish1_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count2 < 1) { // Check if the current order is within the available stock
                    count2++;
                    dish2display(count2);
                    hasordecodelist.put("2", count2);
                    hasordecodeliststock.put("2", count2);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock2new - count2 <= 0) {
                    img2.setImageResource(R.drawable.outofstock);
                    img2.setEnabled(false);
                    img2.clearAnimation();
                    linear2.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 2 - Minus button logic
        dish2_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }

                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count2 > 0) {
                    count2--;
                    dish2display(count2);
                    hasordecodelist.put("2", count2);
                }

                // Update stock status dynamically
                if (dishstock2new - count2 > 0) {
                    img2.setImageResource(R.drawable.sk2);
                    img2.setEnabled(true);
                    linear2.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 3 - Add button logic
        dish3_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;

                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish1_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count3 < 1) { // Check if the current order is within the available stock
                    count3++;
                    dish3display(count3);
                    hasordecodelist.put("3", count3);
                    hasordecodeliststock.put("3", count3);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock3new - count3 <= 0) {
                    img3.setImageResource(R.drawable.outofstock);
                    img3.setEnabled(false);
                    img3.clearAnimation();
                    linear3.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 3 - Minus button logic
        dish3_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count3 > 0) {
                    count3--;
                    dish3display(count3);
                    hasordecodelist.put("3", count3);
                }

                // Update stock status dynamically
                if (dishstock3new - count3 > 0) {
                    img3.setImageResource(R.drawable.sk3);
                    img3.setEnabled(true);
                    linear3.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 4 - Add button logic
        dish4_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;

                    count5 = 0;
                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish1_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count4 < 1) { // Check if the current order is within the available stock
                    count4++;
                    dish4display(count4);
                    hasordecodelist.put("4", count4);
                    hasordecodeliststock.put("4", count4);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock4new - count4 <= 0) {
                    img4.setImageResource(R.drawable.outofstock);
                    img4.setEnabled(false);
                    img4.clearAnimation();
                    linear4.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 4 - Minus button logic
        dish4_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count4 > 0) {
                    count4--;
                    dish4display(count4);
                    hasordecodelist.put("4", count4);
                }

                // Update stock status dynamically
                if (dishstock4new - count4 > 0) {
                    img4.setImageResource(R.drawable.sk4);
                    img4.setEnabled(true);
                    linear4.setVisibility(View.VISIBLE);
                }
            }
        });


        // Dish 5 - Add button logic
        dish5_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;

                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish1_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count5 < dishstock5new) { // Check if the current order is within the available stock
                    count5++;
                    dish5display(count5);
                    hasordecodelist.put("5", count5);
                    hasordecodeliststock.put("5", count5);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock5new - count5 <= 0) {
                    img5.setImageResource(R.drawable.outofstock);
                    img5.setEnabled(false);
                    img5.clearAnimation();
                    linear5.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 5 - Minus button logic
        dish5_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count5 > 0) {
                    count5--;
                    dish5display(count5);
                    hasordecodelist.put("5", count5);
                }

                // Update stock status dynamically
                if (dishstock5new - count5 > 0) {
                    img5.setImageResource(R.drawable.sk1);
                    img5.setEnabled(true);
                    linear5.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 6 - Add button logic
        dish6_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;
                    count5 = 0;

                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish1_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count6 < 1) { // Check if the current order is within the available stock
                    count6++;
                    dish6display(count6);
                    hasordecodelist.put("6", count6);
                    hasordecodeliststock.put("6", count6);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock6new - count6 <= 0) {
                    img6.setImageResource(R.drawable.outofstock);
                    img6.setEnabled(false);
                    img6.clearAnimation();
                    linear6.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 6 - Minus button logic
        dish6_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count6 > 0) {
                    count6--;
                    dish6display(count6);
                    hasordecodelist.put("6", count6);
                }

                // Update stock status dynamically
                if (dishstock6new - count6 > 0) {
                    img6.setImageResource(R.drawable.sk1);
                    img6.setEnabled(true);
                    linear6.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 7 - Add button logic
        dish7_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count8 = 0;
                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish1_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count7 < 1) { // Check if the current order is within the available stock
                    count7++;
                    dish7display(count7);
                    hasordecodelist.put("7", count7);
                    hasordecodeliststock.put("7", count7);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock7new - count7 <= 0) {
                    img7.setImageResource(R.drawable.outofstock);
                    img7.setEnabled(false);
                    img7.clearAnimation();
                    linear7.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 7 - Minus button logic
        dish7_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count7 > 0) {
                    count7--;
                    dish7display(count7);
                    hasordecodelist.put("7", count7);
                }

                // Update stock status dynamically
                if (dishstock7new - count7 > 0) {
                    img7.setImageResource(R.drawable.sk1);
                    img7.setEnabled(true);
                    linear7.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 8 - Add button logic
        dish8_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count7 = 0;

                    count9 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish1_quant.setText("0");
                    dish9_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count8 < 1) { // Check if the current order is within the available stock
                    count8++;
                    dish8display(count8);
                    hasordecodelist.put("8", count8);
                    hasordecodeliststock.put("8", count8);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock8new - count8 <= 0) {
                    img8.setImageResource(R.drawable.outofstock);
                    img8.setEnabled(false);
                    img8.clearAnimation();
                    linear8.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 8 - Minus button logic
        dish8_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count8 > 0) {
                    count8--;
                    dish8display(count8);
                    hasordecodelist.put("8", count8);
                }

                // Update stock status dynamically
                if (dishstock8new - count8 > 0) {
                    img8.setImageResource(R.drawable.sk1);
                    img8.setEnabled(true);
                    linear8.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 9 - Add button logic
        dish9_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count10 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish1_quant.setText("0");
                    dish10_quant.setText("0");
                    dish_total=0;
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count9 < 1) { // Check if the current order is within the available stock
                    count9++;
                    dish9display(count9);
                    hasordecodelist.put("9", count9);
                    hasordecodeliststock.put("9", count9);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock9new - count9 <= 0) {
                    img9.setImageResource(R.drawable.outofstock);
                    img9.setEnabled(false);
                    img9.clearAnimation();
                    linear9.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 9 - Minus button logic
        dish9_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count9 > 0) {
                    count9--;
                    dish9display(count9);
                    hasordecodelist.put("9", count9);
                }

                // Update stock status dynamically
                if (dishstock9new - count9 > 0) {
                    img9.setImageResource(R.drawable.sk1);
                    img9.setEnabled(true);
                    linear9.setVisibility(View.VISIBLE);
                }
            }
        });

// Dish 10 - Add button logic
        dish10_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    count1 =0;
                    count2 = 0;
                    count3 = 0;
                    count4 = 0;
                    count5 = 0;
                    count6 = 0;
                    count7 = 0;
                    count8 = 0;
                    count9 = 0;
                    count11 =0;
                    dish2_quant.setText("0");
                    dish3_quant.setText("0");
                    dish4_quant.setText("0");
                    dish5_quant.setText("0");
                    dish6_quant.setText("0");
                    dish7_quant.setText("0");
                    dish8_quant.setText("0");
                    dish9_quant.setText("0");
                    dish1_quant.setText("0");
                    dish_total=0;

                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count10 < 1) { // Check if the current order is within the available stock
                    count10++;
                    dish10display(count10);
                    hasordecodelist.put("10", count10);
                    hasordecodeliststock.put("10", count10);
                } else {
                    // Show out of stock if the order exceeds the stock limit
                    Toast.makeText(getApplicationContext(), "Out of stock!", Toast.LENGTH_SHORT).show();
                }

                // Update stock status dynamically
                if (dishstock10new - count10 <= 0) {
                    img10.setImageResource(R.drawable.outofstock);
                    img10.setEnabled(false);
                    img10.clearAnimation();
                    linear10.setVisibility(View.INVISIBLE);
                }
            }
        });

// Dish 10 - Minus button logic
        dish10_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if (milkDialog != null && milkDialog.isShowing()) {
                        milkDialog.dismiss();
                    }
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    // Handle exception
                }

                if (count10 > 0) {
                    count10--;
                    dish10display(count10);
                    hasordecodelist.put("10", count10);
                }

                // Update stock status dynamically
                if (dishstock10new - count10 > 0) {
                    img10.setImageResource(R.drawable.sk1);
                    img10.setEnabled(true);
                    linear10.setVisibility(View.VISIBLE);
                }
            }
        });

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                onBackPressed();
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);

                finish();
            }
        });
        SharedPreferences sharedPreferencess = getSharedPreferences("p006", MODE_PRIVATE);
        String val = sharedPreferencess.getString("valuee","");
//---------------------------------------------------------------------------
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (val.equals("free")) {
                    Log.d("Message", "We stopped");

                    if (menu_total.getText().toString().equals("0.00") ||
                            menu_total.getText().toString().equals("00") ||
                            menu_total.getText().toString().equals("add")) {
                        showCustomDialog();
                    } else {
                        SharedPreferences s1 = getSharedPreferences("BillData", MODE_PRIVATE);
                        SharedPreferences.Editor editor = s1.edit();

                        // Save totalAmount in SharedPreferences
                        editor.putString("totalAmount", menu_total.getText().toString());

                        Intent i = new Intent(getApplicationContext(), TerminalActivity.class);
                        JSONObject menuDetailsJson = new JSONObject();

                        // Check each dish's quantity and add only selected dishes to JSON
                        try {
                            double quantityDish1 = 0;
                            try {
                                quantityDish1 = Double.parseDouble(dish1_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish1 = 0;
                            }
                            if (quantityDish1 > 0) {
                                menuDetailsJson.put("dish1", new JSONObject()
                                        .put("name", dish_1)
                                        .put("quantity", quantityDish1)
                                        .put("rate", dish1rate)
                                        .put("total", dish1_total));
                            }

                            double quantityDish2 = 0;
                            try {
                                quantityDish2 = Double.parseDouble(dish2_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish2 = 0;
                            }
                            if (quantityDish2 > 0) {
                                menuDetailsJson.put("dish2", new JSONObject()
                                        .put("name", dish_2)
                                        .put("quantity", quantityDish2)
                                        .put("rate", dish2rate)
                                        .put("total", dish2_total));
                            }

                            double quantityDish3 = 0;
                            try {
                                quantityDish3 = Double.parseDouble(dish3_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish3 = 0;
                            }
                            if (quantityDish3 > 0) {
                                menuDetailsJson.put("dish3", new JSONObject()
                                        .put("name", dish_3)
                                        .put("quantity", quantityDish3)
                                        .put("rate", dish3rate)
                                        .put("total", dish3_total));
                            }

                            double quantityDish4 = 0;
                            try {
                                quantityDish4 = Double.parseDouble(dish4_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish4 = 0;
                            }
                            if (quantityDish4 > 0) {
                                menuDetailsJson.put("dish4", new JSONObject()
                                        .put("name", dish_4)
                                        .put("quantity", quantityDish4)
                                        .put("rate", dish4rate)
                                        .put("total", dish4_total));
                            }

                            double quantityDish5 = 0;
                            try {
                                quantityDish5 = Double.parseDouble(dish5_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish5 = 0;
                            }
                            if (quantityDish5 > 0) {
                                menuDetailsJson.put("dish5", new JSONObject()
                                        .put("name", dish_5)
                                        .put("quantity", quantityDish5)
                                        .put("rate", dish5rate)
                                        .put("total", dish5_total));
                            }

                            double quantityDish6 = 0;
                            try {
                                quantityDish6 = Double.parseDouble(dish6_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish6 = 0;
                            }
                            if (quantityDish6 > 0) {
                                menuDetailsJson.put("dish6", new JSONObject()
                                        .put("name", dish_6)
                                        .put("quantity", quantityDish6)
                                        .put("rate", dish6rate)
                                        .put("total", dish6_total));
                            }

                            double quantityDish7 = 0;
                            try {
                                quantityDish7 = Double.parseDouble(dish7_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish7 = 0;
                            }
                            if (quantityDish7 > 0) {
                                menuDetailsJson.put("dish7", new JSONObject()
                                        .put("name", dish_7)
                                        .put("quantity", quantityDish7)
                                        .put("rate", dish7rate)
                                        .put("total", dish7_total));
                            }

                            double quantityDish8 = 0;
                            try {
                                quantityDish8 = Double.parseDouble(dish8_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish8 = 0;
                            }
                            if (quantityDish8 > 0) {
                                menuDetailsJson.put("dish8", new JSONObject()
                                        .put("name", dish_8)
                                        .put("quantity", quantityDish8)
                                        .put("rate", dish8rate)
                                        .put("total", dish8_total));
                            }

                            double quantityDish9 = 0;
                            try {
                                quantityDish9 = Double.parseDouble(dish9_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish9 = 0;
                            }
                            if (quantityDish9 > 0) {
                                menuDetailsJson.put("dish9", new JSONObject()
                                        .put("name", dish_9)
                                        .put("quantity", quantityDish9)
                                        .put("rate", dish9rate)
                                        .put("total", dish9_total));
                            }

                            double quantityDish10 = 0;
                            try {
                                quantityDish10 = Double.parseDouble(dish10_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish10 = 0;
                            }
                            if (quantityDish10 > 0) {
                                menuDetailsJson.put("dish10", new JSONObject()
                                        .put("name", dish_10)
                                        .put("quantity", quantityDish10)
                                        .put("rate", dish10rate)
                                        .put("total", dish10_total));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                        Log.d("SelectedMenuDetails", menuDetailsJson.toString());


                        if (menuDetailsJson.length() == 0) {
                            Log.e("MenuDetails", "menuDetailsJson is empty, no dishes selected.");
                            showCustomDialog();
                            return;
                        }


                        Log.d("SelectedMenuDetails", menuDetailsJson.toString());
                        i.putExtra("totalAmount", menu_total.getText().toString());


                        // Pass the selected menu details to the next activity
                        i.putExtra("menuDetails", menuDetailsJson.toString());
                        Log.d("in menu save img","img dosent pass here");
                        //i.putIntegerArrayListExtra("selected_images", selectedImages);
                        startActivity(i);
                        hasordecode.size();
                        hasordecode.put("D","("+count1+","+count2+","+count3+","+count4+","+count5+","+count6+","+count7+","+count8+","+count9+","+count10+","+count11+")");
                        startActivity(i);


                        finish();

                    }
                }
                else if (val.equals("paid")){
                    try {
                        Log.d("messgae", "we stopped");
                    }catch (Exception e){}

                    if (menu_total.getText().toString().equals("0.00") ||
                            menu_total.getText().toString().equals("00") ||
                            menu_total.getText().toString().equals("add")) {
                        showCustomDialog();
                    } else {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            manageNetworkConnections(false);
                        }
                        Intent intent = new Intent(getApplicationContext(), Payment.class);
                        String t1 = menu_total.getText().toString().trim();
                        JSONObject menuDetailsJson = new JSONObject();
                        try {
                            double quantityDish1 = Double.parseDouble(dish1_quant.getText().toString());
                            if (quantityDish1 > 0) {
                                menuDetailsJson.put("dish1", new JSONObject()
                                        .put("name", dish_1) // dynamically fetched name
                                        .put("quantity", quantityDish1)
                                        .put("rate", dish1rate)
                                        .put("total", dish1_total));
                            }

                            double quantityDish2 = Double.parseDouble(dish2_quant.getText().toString());
                            if (quantityDish2 > 0) {
                                menuDetailsJson.put("dish2", new JSONObject()
                                        .put("name", dish_2)
                                        .put("quantity", quantityDish2)
                                        .put("rate", dish2rate)
                                        .put("total", dish2_total));

                            }

                            double quantityDish3 = Double.parseDouble(dish3_quant.getText().toString());
                            if (quantityDish3 > 0) {
                                menuDetailsJson.put("dish3", new JSONObject()
                                        .put("name", dish_3)
                                        .put("quantity", quantityDish3)
                                        .put("rate", dish3rate)
                                        .put("total", dish3_total));

                            }
                            double quantityDish4 = Double.parseDouble(dish4_quant.getText().toString());
                            if (quantityDish4 > 0) {
                                menuDetailsJson.put("dish4", new JSONObject()
                                        .put("name", dish_4)
                                        .put("quantity", quantityDish4)
                                        .put("rate", dish4rate)
                                        .put("total", dish4_total));

                            }
                            double quantityDish5 = Double.parseDouble(dish5_quant.getText().toString());
                            if (quantityDish5 > 0) {
                                menuDetailsJson.put("dish5", new JSONObject()
                                        .put("name", dish_5)
                                        .put("quantity", quantityDish5)
                                        .put("rate", dish5rate)
                                        .put("total", dish5_total));

                            }
                            double quantityDish6 = Double.parseDouble(dish6_quant.getText().toString());
                            if (quantityDish6 > 0) {
                                menuDetailsJson.put("dish6", new JSONObject()
                                        .put("name", dish_6)
                                        .put("quantity", quantityDish6)
                                        .put("rate", dish6rate)
                                        .put("total", dish6_total));

                            }
                            double quantityDish7 = Double.parseDouble(dish7_quant.getText().toString());
                            if (quantityDish7 > 0) {
                                menuDetailsJson.put("dish7", new JSONObject()
                                        .put("name", dish_7)
                                        .put("quantity", quantityDish7)
                                        .put("rate", dish7rate)
                                        .put("total", dish7_total));

                            }
                            double quantityDish8 = Double.parseDouble(dish8_quant.getText().toString());
                            if (quantityDish8 > 0) {
                                menuDetailsJson.put("dish8", new JSONObject()
                                        .put("name", dish_8)
                                        .put("quantity", quantityDish8)
                                        .put("rate", dish8rate)
                                        .put("total", dish8_total));

                            }
                            double quantityDish9 = Double.parseDouble(dish9_quant.getText().toString());
                            if (quantityDish9 > 0) {
                                menuDetailsJson.put("dish9", new JSONObject()
                                        .put("name", dish_9)
                                        .put("quantity", quantityDish9)
                                        .put("rate", dish9rate)
                                        .put("total", dish9_total));

                            }
                            double quantityDish10 = Double.parseDouble(dish10_quant.getText().toString());
                            if (quantityDish10 > 0) {
                                menuDetailsJson.put("dish10", new JSONObject()
                                        .put("name", dish_10)
                                        .put("quantity", quantityDish10)
                                        .put("rate", dish10rate)
                                        .put("total", dish10_total));

                            }

                        } catch (JSONException | NumberFormatException e) {
                            e.printStackTrace();
                        }

                        // Log the selected menu details for debugging
                        Log.d("SelectedMenuDetails", menuDetailsJson.toString());
                        intent.putExtra("totalAmount", menu_total.getText().toString());


                        // Pass the selected menu details to the next activity
                        intent.putExtra("menuDetails", menuDetailsJson.toString());


                        intent.putExtra("total" , t1);
                        hasordecode.size();
                        hasordecode.put("D","("+count1+","+count2+","+count3+","+count4+","+count5+","+count6+","+count7+","+count8+","+count9+","+count10+","+count11+")");
                        startActivity(intent);


                        finish();
                    }
                }

            }
        });
    }


    @Override
    public void onBackPressed() {
//       super.onBackPressed();
        try {
            Log.d("messgae", "we stopped");
        }catch (Exception e){}

}
    private void dish1display(int number) {
        dish1_quant.setText("" + number);
    }
    private void dish2display(int number) {
        dish2_quant.setText("" + number);
    }
    private void dish3display(int number) {
        dish3_quant.setText("" + number);
    }
    private void dish4display(int number) {
        dish4_quant.setText("" + number);
    }
    private void dish5display(int number) {
        dish5_quant.setText("" + number);
    }
    private void dish6display(int number) {
        dish6_quant.setText("" + number);
    }
    private void dish7display(int number) {
        dish7_quant.setText("" + number);
    }
    private void dish8display(int number) {
        dish8_quant.setText("" + number);
    }
    private void dish9display(int number) {
        dish9_quant.setText("" + number);
    }
    private void dish10display(int number) {
        dish10_quant.setText("" + number);
    }

    private void showCustomDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialog.setContentView(R.layout.dialog_warning);
        dialog.setCancelable(false);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        (dialog.findViewById(R.id.bt_close)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setAttributes(lp);
    }

    public void Enable() {

        dish1_addbtn.setEnabled(true);
        dish2_addbtn.setEnabled(true);
        dish3_addbtn.setEnabled(true);
        dish4_addbtn.setEnabled(true);
        dish5_addbtn.setEnabled(true);
        dish6_addbtn.setEnabled(true);
        dish7_addbtn.setEnabled(true);
        dish8_addbtn.setEnabled(true);
        dish9_addbtn.setEnabled(true);
        dish10_addbtn.setEnabled(true);

        img1.setEnabled(true);
        img2.setEnabled(true);
        img3.setEnabled(true);
        img4.setEnabled(true);
        img5.setEnabled(true);
        img6.setEnabled(true);
        img7.setEnabled(true);
        img8.setEnabled(true);
        img9.setEnabled(true);
        img10.setEnabled(true);
    }
    public void Disable() {

        dish1_addbtn.setEnabled(false);
        dish2_addbtn.setEnabled(false);
        dish3_addbtn.setEnabled(false);
        dish4_addbtn.setEnabled(false);
        dish5_addbtn.setEnabled(false);
        dish6_addbtn.setEnabled(false);
        dish7_addbtn.setEnabled(false);
        dish8_addbtn.setEnabled(false);
        dish9_addbtn.setEnabled(false);
        dish10_addbtn.setEnabled(false);

        img1.setEnabled(false);
        img2.setEnabled(false);
        img3.setEnabled(false);
        img4.setEnabled(false);
        img5.setEnabled(false);
        img6.setEnabled(false);
        img7.setEnabled(false);
        img8.setEnabled(false);
        img9.setEnabled(false);
        img10.setEnabled(false);

    }

    private void rate(){
        dish1_quant.setText("0");
        dish2_quant.setText("0");
        dish3_quant.setText("0");
        dish4_quant.setText("0");
        dish5_quant.setText("0");
        dish6_quant.setText("0");
        dish7_quant.setText("0");
        dish8_quant.setText("0");
        dish9_quant.setText("0");
        dish10_quant.setText("0");
        count1 = 0;
        count2 = 0;
        count3 = 0;
        count4 = 0;
        count5 = 0;
        count6 =0;
        count7 =0;
        count8 =0;
        count9 =0;
        count10 =0;

    }
    // Method to count the visible menu items
    private int getVisibleMenuItemCount() {
        int visibleCount = 0;

        // Check each menu item's visibility
        if (menu_linear1.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear2.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear3.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear4.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear5.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear6.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear7.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear8.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear9.getVisibility() == View.VISIBLE) visibleCount++;
        if (menu_linear10.getVisibility() == View.VISIBLE) visibleCount++;

        return visibleCount;
    }

    private void updateArrowVisibility(int visibleItemsCount) {
        // Log visible items count for debugging
        Log.d("Menu", "Visible Items Count: " + visibleItemsCount);

        // If there are fewer than 5 visible items, hide both arrows
        if (visibleItemsCount <= 5) {
            arrowLeft.setVisibility(View.GONE);
            arrowRight.setVisibility(View.GONE);
        } else {
            // Otherwise, show arrows based on current scroll position
            arrowLeft.setVisibility(View.VISIBLE);  // Show left arrow
            arrowRight.setVisibility(View.VISIBLE); // Show right arrow
        }
    }

    private void scrollLeft() {
        if (currentStartIndex > 0) {
            currentStartIndex = Math.max(0, currentStartIndex - visibleItemsCount);
            updateArrowVisibility(visibleItemsCount);
        }
    }

    private void scrollRight() {
        if (currentStartIndex + visibleItemsCount < totalMenuItems) {
            currentStartIndex = Math.min(totalMenuItems - visibleItemsCount, currentStartIndex + visibleItemsCount);
            updateArrowVisibility(visibleItemsCount);
        }
    }



//    private void initializeMenu() {
//        // Example total menu items; adjust this dynamically as needed
//        totalMenuItems = 10; // Replace with the logic to dynamically fetch the total menu items
//
//        // Determine visibility of arrows initially
//        updateArrowVisibility();
//
//        // Set click listeners for arrows
//        arrowLeft.setOnClickListener(v -> scrollLeft());
//        arrowRight.setOnClickListener(v -> scrollRight());
//    }
private void Milkdialog(String dishName, double dishTotal, double quantity, int dishIndex) {
    runOnUiThread(() -> {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.milkwant, null);

        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.TransparentDialog);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();

        ImageView milkImage = dialogView.findViewById(R.id.milk);
        ImageView noMilkImage = dialogView.findViewById(R.id.nomilk);
        TextView milkPriceText = dialogView.findViewById(R.id.milklprice);
        Button okButton = dialogView.findViewById(R.id.okButton);

        CardView cardWithMilk = dialogView.findViewById(R.id.cardWithMilk);
        CardView cardWithoutMilk = dialogView.findViewById(R.id.cardWithoutMilk);

        Animation blinkAnim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_blink);
        Animation popAnim = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.pop_scale);

        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        int milkPrice = Integer.parseInt(sharedPreferences.getString("dish11rate", "0"));
        milkPriceText.setText("Milk Price: Rs " + milkPrice);

        final boolean[] withMilk = {false};

        // Default backgrounds
        cardWithMilk.setBackgroundResource(R.drawable.rounded_card_yellow);
        cardWithoutMilk.setBackgroundResource(R.drawable.rounded_card_gray);

        // Select WITH MILK
        cardWithMilk.setOnClickListener(v -> {
            count11 =1;
            withMilk[0] = true;
            milkImage.startAnimation(blinkAnim);
            milkImage.startAnimation(popAnim);
            noMilkImage.clearAnimation();

            cardWithMilk.setBackgroundResource(R.drawable.border_yellow_selected);
            cardWithoutMilk.setBackgroundResource(R.drawable.rounded_card_gray);
        });

        // Select WITHOUT MILK
        cardWithoutMilk.setOnClickListener(v -> {
            count11 =0;
            withMilk[0] = false;
            noMilkImage.startAnimation(blinkAnim);
            noMilkImage.startAnimation(popAnim);
            milkImage.clearAnimation();

            cardWithoutMilk.setBackgroundResource(R.drawable.border_gray_selected);
            cardWithMilk.setBackgroundResource(R.drawable.rounded_card_yellow);
        });

        // Confirm Button
        okButton.setOnClickListener(v -> {
            MediaPlayer mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
            mediaPlayer.start();

            double totalPrice = dishTotal;
            String newDishName = dishName;

            // ✅ Add milk price and update dish name
            if (withMilk[0]) {
                totalPrice += milkPrice * quantity;
                newDishName = dishName + " + Milk";
            }

            // ✅ Save milk status for billing screen
            SharedPreferences milkPrefs = getSharedPreferences("p006", MODE_PRIVATE);
            SharedPreferences.Editor milkEditor = milkPrefs.edit();
            milkEditor.putString("milkstatus", withMilk[0] ? "yes" : "no");
            milkEditor.apply();

            // ✅ Update dish in BillData
            try {
                SharedPreferences sharedPreferences1 = getSharedPreferences("BillData", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences1.edit();
                String menuDetailsString = sharedPreferences1.getString("menuDetails", "{}");
                JSONObject menuDetailsJson = new JSONObject(menuDetailsString);

                if (menuDetailsJson.has(dishName)) {
                    JSONObject dish = menuDetailsJson.getJSONObject(dishName);
                    dish.put("name", newDishName);
                    dish.put("total", totalPrice);
                    menuDetailsJson.put(newDishName, dish);
                    menuDetailsJson.remove(dishName);
                }

                editor.putString("menuDetails", menuDetailsJson.toString());
                editor.apply();

            } catch (JSONException e) {
                e.printStackTrace();
            }

            updateDishTotal(dishIndex, totalPrice);
            Toast.makeText(getApplicationContext(), (withMilk[0] ? "Milk added to " : "No Milk for ") + dishName, Toast.LENGTH_SHORT).show();

            milkImage.clearAnimation();
            noMilkImage.clearAnimation();
            dialog.dismiss();
        });

        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            window.setGravity(Gravity.CENTER);
        }
    });
}





 private void updateTotal() {
        double grandTotal = dish1_total + dish2_total + dish3_total + dish4_total + dish5_total;
        menu_total.setText(String.format("%.2f", grandTotal));
    }


    private void updateDishTotal(int dishIndex, double totalPrice) {
        switch (dishIndex) {
            case 1:
                dish1_total = totalPrice;
                break;
            case 2:
                dish2_total = totalPrice;
                break;
            case 3:
                dish3_total = totalPrice;
                break;
            case 4:
                dish4_total = totalPrice;
                break;
            case 5:
                dish5_total = totalPrice;
                break;
        }
        updateTotal(); // Recalculate the grand total
    }



    private void init(){
        ImageView milkImage =findViewById(R.id.milk);
        ImageView noMilkImage = findViewById(R.id.nomilk);
        menu_dish1 = findViewById(R.id.menu1_name);
        menu_dish2 = findViewById(R.id.menu2_name);
        menu_dish3 = findViewById(R.id.menu3_name);
        menu_dish4 = findViewById(R.id.menu4_name);
        menu_dish5 = findViewById(R.id.menu5_name);
        menu_dish6 = findViewById(R.id.menu6_name);
        menu_dish7 = findViewById(R.id.menu7_name);
        menu_dish8 = findViewById(R.id.menu8_name);
        menu_dish9 = findViewById(R.id.menu9_name);
        menu_dish10 = findViewById(R.id.menu10_name);

        menu_dish1_rate = findViewById(R.id.menu1_rate);
        menu_dish2_rate = findViewById(R.id.menu2_rate);
        menu_dish3_rate = findViewById(R.id.menu3_rate);
        menu_dish4_rate = findViewById(R.id.menu4_rate);
        menu_dish5_rate = findViewById(R.id.menu5_rate);
        menu_dish6_rate = findViewById(R.id.menu6_rate);
        menu_dish7_rate = findViewById(R.id.menu7_rate);
        menu_dish8_rate = findViewById(R.id.menu8_rate);
        menu_dish9_rate = findViewById(R.id.menu9_rate);
        menu_dish10_rate = findViewById(R.id.menu10_rate);

        dish1_quant = findViewById(R.id.dish1_quant);
        dish2_quant = findViewById(R.id.dish2_quant);
        dish3_quant = findViewById(R.id.dish3_quant);
        dish4_quant = findViewById(R.id.dish4_quant);
        dish5_quant = findViewById(R.id.dish5_quant);
        dish6_quant = findViewById(R.id.dish6_quant);
        dish7_quant = findViewById(R.id.dish7_quant);
        dish8_quant = findViewById(R.id.dish8_quant);
        dish9_quant = findViewById(R.id.dish9_quant);
        dish10_quant = findViewById(R.id.dish10_quant);


        menu_total = findViewById(R.id.menutotal);
        home = findViewById(R.id.menu_home);
        save = findViewById(R.id.confirm);

        img1 = findViewById(R.id.dish1_img);
        img2 = findViewById(R.id.dish2_img);
        img3 = findViewById(R.id.dish3_img);
        img4 = findViewById(R.id.dish4_img);
        img5= findViewById(R.id.dish5_img);
        img6 = findViewById(R.id.dish6_img);
        img7 = findViewById(R.id.dish7_img);
        img8 = findViewById(R.id.dish8_img);
        img9 = findViewById(R.id.dish9_img);
        img10 = findViewById(R.id.dish10_img);


        menu_linear1 = findViewById(R.id.linear1);
        menu_linear2 = findViewById(R.id.linear2);
        menu_linear3 = findViewById(R.id.linear3);
        menu_linear4 = findViewById(R.id.linear4);
        menu_linear5=findViewById(R.id.linear5);
        menu_linear6 = findViewById(R.id.linear6);
        menu_linear7 = findViewById(R.id.linear7);
        menu_linear8 = findViewById(R.id.linear8);
        menu_linear9 = findViewById(R.id.linear9);
        menu_linear10 = findViewById(R.id.linear10);

        linear1 = findViewById(R.id.hori_linear1);
        linear2 = findViewById(R.id.hori_linear2);
        linear3 = findViewById(R.id.hori_linear3);
        linear4 = findViewById(R.id.hori_linear4);
        linear5 = findViewById(R.id.hori_linear5);
        linear6 = findViewById(R.id.hori_linear6);
        linear7 = findViewById(R.id.hori_linear7);
        linear8 = findViewById(R.id.hori_linear8);
        linear9 = findViewById(R.id.hori_linear9);
        linear10 = findViewById(R.id.hori_linear10);

        dish1_addbtn = findViewById(R.id.dish1_addbtn);
        dish1_miunsbtn = findViewById(R.id.dish1_miunsbtn);
        dish2_addbtn = findViewById(R.id.dish2_addbtn);
        dish2_miunsbtn = findViewById(R.id.dish2_miunsbtn);
        dish3_addbtn = findViewById(R.id.dish3_addbtn);
        dish3_miunsbtn = findViewById(R.id.dish3_miunsbtn);
        dish4_addbtn = findViewById(R.id.dish4_addbtn);
        dish4_miunsbtn = findViewById(R.id.dish4_miunsbtn);
        dish5_addbtn = findViewById(R.id.dish5_addbtn);
        dish5_miunsbtn = findViewById(R.id.dish5_miunsbtn);

        dish6_addbtn = findViewById(R.id.dish6_addbtn);
        dish6_miunsbtn = findViewById(R.id.dish6_miunsbtn);
        dish7_addbtn = findViewById(R.id.dish7_addbtn);
        dish7_miunsbtn = findViewById(R.id.dish7_miunsbtn);
        dish8_addbtn = findViewById(R.id.dish8_addbtn);
        dish8_miunsbtn = findViewById(R.id.dish8_miunsbtn);
        dish9_addbtn = findViewById(R.id.dish9_addbtn);
        dish9_miunsbtn = findViewById(R.id.dish9_miunsbtn);
        dish10_addbtn = findViewById(R.id.dish10_addbtn);
        dish10_miunsbtn = findViewById(R.id.dish10_miunsbtn);


        dish1stock = findViewById(R.id.dish1stock);
        dish2stock = findViewById(R.id.dish2stock);
        dish3stock = findViewById(R.id.dish3stock);
        dish4stock = findViewById(R.id.dish4stock);
        dish5stock = findViewById(R.id.dish5stock);
        dish6stock = findViewById(R.id.dish6stock);
        dish7stock = findViewById(R.id.dish7stock);
        dish8stock = findViewById(R.id.dish8stock);
        dish9stock = findViewById(R.id.dish9stock);
        dish10stock = findViewById(R.id.dish10stock);
        HorizontalScrollView scrollView = findViewById(R.id.horizontalScrollView);
        LinearLayout menuLinearLayout = findViewById(R.id.menu_mainlinear);

    }
    public class IdleCountDownTimer extends CountDownTimer {
        public IdleCountDownTimer(long startTime, long interval) {
            super(startTime, interval);
        }

        @Override
        public void onFinish() {
            //Time lapsed
//            bluetoothSerialmain.stop();
            Intent i = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(i);

        }

        @Override
        public void onTick(long millisUntilFinished) {
        }
    }
    @Override
    public void onUserInteraction(){
        super.onUserInteraction();

        //Reset the count down
        idleCountDownTimer.cancel();

    }
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //Reset the count down
        idleCountDownTimer.cancel();

        // Let the event flow
        return false;
    }
}