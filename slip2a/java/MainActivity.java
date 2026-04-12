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

    EditText n;
    Button b;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        n = findViewById(R.id.n);
        b = findViewById(R.id.b);

        b.setOnClickListener(v -> {
            int num = Integer.parseInt(n.getText().toString());
            int fact = 1;

            for(int i = 2; i < num+1; i++){
                fact *= i;
            }

            Toast.makeText(this, "a" + fact, Toast.LENGTH_SHORT).show();

            Intent i = new Intent(MainActivity.this, MainActivity2.class);
            i.putExtra("a", String.valueOf(fact));
            startActivity(i);
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}