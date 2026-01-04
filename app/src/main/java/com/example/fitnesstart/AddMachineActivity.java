package com.example.fitnesstart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMachineActivity extends AppCompatActivity {

    private EditText editMachineName;
    private Spinner spinnerMuscleGroup;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_machine);

        editMachineName = findViewById(R.id.edit_machine_name);
        spinnerMuscleGroup = findViewById(R.id.spinner_muscle_group);
        btnSave = findViewById(R.id.btn_save_machine);

        // Setup the Spinner with some basic muscle groups
        String[] muscleGroups = {"Chest", "Back", "Legs", "Arms", "Core"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, muscleGroups);
        spinnerMuscleGroup.setAdapter(adapter);

        btnSave.setOnClickListener(v -> saveMachineToDatabase());
    }

    private void saveMachineToDatabase() {
        String name = editMachineName.getText().toString().trim();
        String muscle = spinnerMuscleGroup.getSelectedItem().toString();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            return;
        }

        // Run database operation on a background thread
        new Thread(() -> {
            Machine machine = new Machine(name, muscle);
            AppDatabase.getDatabase(getApplicationContext()).machineDao().insertMachine(machine);

            // Move back to the main thread to update UI (like a Toast)
            runOnUiThread(() -> {
                Intent intent = new Intent(AddMachineActivity.this, ViewMachinesActivity.class);
                startActivity(intent);
                finish(); // Close this screen and go back
            });
        }).start();
    }
}