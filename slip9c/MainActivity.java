package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    SQLiteDatabase db;
    ListView l;
    EditText n, a, p;
    Button b1, b2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        l = findViewById(R.id.l);
        n = findViewById(R.id.n);
        a = findViewById(R.id.a);
        p = findViewById(R.id.p);
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);

        db = openOrCreateDatabase("Company", MODE_PRIVATE, null);
        db.execSQL("Create table if not exists company (id Integer primary key autoincrement, name text, addr text, phn text)");

        b1.setOnClickListener(v->{
            ContentValues cv = new ContentValues();
            cv.put("name", n.getText().toString());
            cv.put("addr", a.getText().toString());
            cv.put("phn", p.getText().toString());
            db.insert("Company", null, cv);
            Toast.makeText(this, "inserted!", Toast.LENGTH_SHORT).show();
        });

        b2.setOnClickListener(v->{
            Cursor c = db.rawQuery("Select * from Company", null);
            ArrayList<String> arr = new ArrayList<>();
            while(c.moveToNext()){
                String item = c.getInt(0) + ". Name: " + c.getString(1)
                        + "\nAddress: " + c.getString(2)
                        + "\nPhone: " + c.getString(3);
                arr.add(item);
            }
            c.close();
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1,
                    arr);
            l.setAdapter(adapter);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}