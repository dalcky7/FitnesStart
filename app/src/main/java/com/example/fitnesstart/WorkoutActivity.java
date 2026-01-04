package com.example.fitnesstart;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ArrayAdapter;
import android.widget.Chronometer;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class WorkoutActivity extends AppCompatActivity {

    private Chronometer chronometer;
    private Spinner machineSpinner;
    private EditText editStats;
    private List<String> machineNames = new ArrayList<>();
    private int currentSessionId; // We will generate this when the activity starts

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        chronometer = findViewById(R.id.workout_chronometer);
        machineSpinner = findViewById(R.id.machine_spinner);
        editStats = findViewById(R.id.edit_reps_sets);

        chronometer.setBase(SystemClock.elapsedRealtime());
        chronometer.start();

        loadMachineSpinner();

        findViewById(R.id.btn_log_set).setOnClickListener(v -> saveExerciseLog());
        findViewById(R.id.btn_finish_workout).setOnClickListener(v -> finishSession());
    }

    private void loadMachineSpinner() {
        new Thread(() -> {
            List<Machine> machines = AppDatabase.getDatabase(this).machineDao().getAllMachines();
            for (Machine m : machines) {
                machineNames.add(m.machineName);
            }
            runOnUiThread(() -> {
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item, machineNames);
                machineSpinner.setAdapter(adapter);
            });
        }).start();
    }

    private void saveExerciseLog() {
        String stats = editStats.getText().toString();
        String selectedMachine = machineSpinner.getSelectedItem().toString();

        new Thread(() -> {
            // Here, you would use the SessionId and save the log
            // ExerciseLog log = new ExerciseLog(currentSessionId, selectedMachine, stats);
            // db.machineDao().insertLog(log);
            runOnUiThread(() -> {
                Toast.makeText(this, "Set Saved!", Toast.LENGTH_SHORT).show();
                editStats.setText(""); // Clear for next set
            });
        }).start();
    }

    private void finishSession() {
        chronometer.stop();
        long elapsedMillis = SystemClock.elapsedRealtime() - chronometer.getBase();

        // Convert millis to a readable string (e.g., 05:30)
        int seconds = (int) (elapsedMillis / 1000) % 60;
        int minutes = (int) ((elapsedMillis / (1000 * 60)) % 60);
        String duration = String.format("%02d:%02d", minutes, seconds);

        new Thread(() -> {
            // Save to Database
            WorkoutSession session = new WorkoutSession(System.currentTimeMillis(), duration);
            AppDatabase.getDatabase(this).machineDao().insertSession(session);

            runOnUiThread(() -> {
                Toast.makeText(this, "Workout Saved!", Toast.LENGTH_SHORT).show();
                finish(); // Go back to main screen
            });
        }).start();
    }
}