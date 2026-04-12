package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView t;
    Button b;

    String friends[] = {"OM", "ASHISH", "ROHAN", "SUMMET"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        t = findViewById(R.id.t);
        b = findViewById(R.id.b);

        b.setOnClickListener(v -> {
            AlertDialog.Builder adb = new AlertDialog.Builder(this);
            adb.setTitle("Friends");
            adb.setItems(friends, ((dialogInterface, i) -> {
                t.setText("Hello " + friends[i] + " How are you!");
            }));
            adb.show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}