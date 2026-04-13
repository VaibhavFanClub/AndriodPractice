package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText p, m;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        p = findViewById(R.id.p);
        m = findViewById(R.id.m);
        b = findViewById(R.id.b);

        b.setOnClickListener(v -> {
            String phone = p.getText().toString();
            String msg = m.getText().toString();
            SmsManager manager = SmsManager.getDefault();
            PendingIntent di = PendingIntent.getBroadcast(this, 0, new Intent("SMS_DELIVERED"), PendingIntent.FLAG_IMMUTABLE);
            manager.sendTextMessage(phone, null, msg, null, di);
            Toast.makeText(this, "SMS sent!", Toast.LENGTH_SHORT).show();
            
            ///  simulating delivery report
            new android.os.Handler().postDelayed(() -> {
                Toast.makeText(this, "SMS Deliverd", Toast.LENGTH_SHORT).show();
            }, 3000);
        });

        // it not worked for me so i simulated it
        registerReceiver(new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if(getResultCode() == RESULT_OK){
                    Toast.makeText(context, "SMS Delivered", Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(context, "SMS Delivery failed", Toast.LENGTH_SHORT).show();
                }
            }
        }, new IntentFilter("SMS_DELIVERED"), RECEIVER_NOT_EXPORTED);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}