package com.example.firstapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    final String TAG = "HENRIK";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // När Activity ska skapas i minnet
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Gör UI-komponenter interaktiva efter setContentView
        Button btn = findViewById(R.id.button);
        TextView tv = findViewById(R.id.textView2);

        btn.setOnClickListener(v -> {
            if (tv == null) return;

            CharSequence current = tv.getText();
            // Använd sträng från resources om din TextView har android:text="@string/hello_world"
            CharSequence hello = getString(R.string.hello_world); // eller "Hello World"

            if (hello.equals(current)) {
                tv.setText("Du klickade!");
                Toast.makeText(this, "Knapp klickad!", Toast.LENGTH_SHORT).show();
                Log.d(TAG, "Button clicked -> Du klickade!");
            } else {
                tv.setText(hello);
                Log.d(TAG, "Button clicked -> Hello World");
            }
        });

        // System insets hantering
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            int score = 1;
            score++;

            Log.i("Henrik", "HELLO WORLD");
            Log.d(TAG, "onCreate:");

            Toast.makeText(this, "Welcome Henrik", Toast.LENGTH_SHORT).show();

            return insets;
        });
    }

    @Override
    protected void onStart() {
        super.onStart(); // När Activity ska visas (den syns då)
        Log.d(TAG, "onStart");
        Toast.makeText(this, "onStart: Activity visas", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume(); // När Activity blir aktiv & användaren kan interagera
        Log.d(TAG, "onResume");
        Toast.makeText(this, "onResume: Aktiv och interaktiv", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause(); // När annan Activity gömmer denna delvis
        Log.d(TAG, "onPause");
        Toast.makeText(this, "onPause: Delvis gömd", Toast.LENGTH_SHORT).show();
    }
}