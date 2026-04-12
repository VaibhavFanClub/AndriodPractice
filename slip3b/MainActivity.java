package com.example.testing;

import static android.graphics.Typeface.BOLD;

import android.content.DialogInterface;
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
            for (int i = 2; i <= num; i++){
                fact *= i;
            }
            AlertDialog.Builder adb = new AlertDialog.Builder(this);
            adb.setTitle("Factorial");
            adb.setMessage("Factorial = " + fact);
            adb.setPositiveButton("OK", ((dialogInterface, i) -> {
                finish();
            }) );
            adb.setNegativeButton("NO", ((dialogInterface, i) -> {
                dialogInterface.dismiss();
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