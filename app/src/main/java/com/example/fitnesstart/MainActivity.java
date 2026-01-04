package com.example.fitnesstart;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editName;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.edit_user_name);
        Button btnSave = findViewById(R.id.btn_save_profile);
        Button btnNext = findViewById(R.id.btn_go_to_machines);
        Button btnViewMachines = findViewById(R.id.btn_view_machines);
        Button btnViewHistory = findViewById(R.id.btn_view_history);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        // Load existing name if it exists
        String savedName = sharedPreferences.getString("name", "");
        editName.setText(savedName);

        btnSave.setOnClickListener(v -> {
            String name = editName.getText().toString();

            // Save to "notebook"
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("name", name);
            editor.apply();

            Toast.makeText(this, "Profile Saved!", Toast.LENGTH_SHORT).show();
        });

        // Navigation to your next step
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddMachineActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btn_start_workout).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WorkoutActivity.class);
            startActivity(intent);
        });

        btnViewMachines.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewMachinesActivity.class);
            startActivity(intent);
        });

        // 3. Set the "Workout History" click logic
        btnViewHistory.setOnClickListener(v -> {
            // Replace 'HistoryActivity' with whatever you named your history class
            Intent intent = new Intent(MainActivity.this, com.example.fitnesstart.HistoryActivity.class);
            startActivity(intent);
        });
    }
}