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
    SQLiteDatabase db;

    EditText n, a, p;
    Button b1, b2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        db = openOrCreateDatabase("Customer", MODE_PRIVATE, null);
        db.execSQL("Create table if not exists Customer (id Integer Primary key autoincrement, name Text, addr Text, phno Text)");

        n = findViewById(R.id.n);
        a = findViewById(R.id.a);
        p = findViewById(R.id.p);
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);

        b1.setOnClickListener(v -> {
            ContentValues cv = new ContentValues();
            cv.put("name", n.getText().toString());
            cv.put("addr", a.getText().toString());
            cv.put("phno", p.getText().toString());
            db.insert("Customer", null, cv);
            Toast.makeText(this, "Inserted!", Toast.LENGTH_SHORT).show();
        });

        b2.setOnClickListener(v -> {
            Cursor c = db.rawQuery("select * from Customer", null);
            StringBuilder sb = new StringBuilder();
            while (c.moveToNext()){
                sb.append(c.getInt(0)).append(" . ")
                .append(c.getString(1)).append(" | ")
                .append(c.getString(2)).append(" | ")
                .append(c.getString(3)).append("\n");
            }
            c.close();
            Toast.makeText(this, sb.length() > 0 ? sb.toString() : "No records", Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}