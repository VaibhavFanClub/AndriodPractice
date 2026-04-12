package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.content.Intent;import android.graphics.Color;
import android.net.Uri;import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText p;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        p = findViewById(R.id.p);
        b = findViewById(R.id.b);

        b.setOnClickListener(v -> {
            String phone = p.getText().toString();
            Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
            startActivity(i);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}