package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText n, s, c, g, h, m;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        n = findViewById(R.id.n);
        s = findViewById(R.id.s);
        c = findViewById(R.id.c);
        g = findViewById(R.id.g);
        h = findViewById(R.id.h);
        m  = findViewById(R.id.m);
        b = findViewById(R.id.b);

        b.setOnClickListener(v -> {
            String name = n.getText().toString();
            String sur = s.getText().toString();
            String clas = c.getText().toString();
            String gen = g.getText().toString();
            String hob = h.getText().toString();
            String mar = m.getText().toString();
            Intent i = new Intent(getApplicationContext(), MainActivity2.class);
            i.putExtra("n", name);
            i.putExtra("s", sur);
            i.putExtra("c", clas);
            i.putExtra("g", gen);
            i.putExtra("h", hob);
            i.putExtra("m", mar);
            startActivity(i);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}