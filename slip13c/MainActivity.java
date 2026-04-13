package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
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
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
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
    SQLiteDatabase db;
    TextView t;
    Button b;
    EditText e;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        t = findViewById(R.id.t);
        e = findViewById(R.id.e);
        b = findViewById(R.id.b);

        db = openOrCreateDatabase("School", MODE_PRIVATE, null);
        db.execSQL("Create table if not exists Student (sno integer primary key, sname text, class text, saddr text)");
        db.execSQL("Create table if not exists Teacher (tno integer primary key, tname text, qualification text, experience integer)");
        db.execSQL("Create table if not exists Stud_Teach (sno integer, tno integer, subject text, primary key(sno, tno))");

        db.execSQL("Insert or ignore into Teacher values (1, 'Prof. Raj', 'MBA', 8)");
        db.execSQL("Insert or ignore into Student values (1, 'Om', 'TYBCA', 'Pune'), (2, 'Ashish', 'TYBCA', 'Nagar')");
        db.execSQL("Insert or ignore into Stud_Teach values (1, 1, 'AP'), (2, 1, 'JAVA')");

        b.setOnClickListener(v -> {
            String tname = e.getText().toString();
            Cursor c = db.rawQuery("Select Distinct sname, subject from Student s join Stud_Teach st on s.sno = st.sno join Teacher t on t.tno = st.tno where tname = ?", new String[]{tname});
            StringBuilder sb = new StringBuilder();
            while (c.moveToNext()){
                sb.append(c.getString(0)).append(" -> ").append(c.getString(1)).append("\n");
            }
            c.close();
            t.setText(sb.length() > 0 ? sb.toString(): "No records");
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}