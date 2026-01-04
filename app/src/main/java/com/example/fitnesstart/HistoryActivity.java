package com.example.fitnesstart;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnesstart.AppDatabase;
import com.example.fitnesstart.R;
import com.example.fitnesstart.WorkoutSession;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private com.example.fitnesstart.HistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recycler_history);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadHistory();
    }

    private void loadHistory() {
        new Thread(() -> {
            // Fetch all sessions from the database
            List<WorkoutSession> sessions = AppDatabase.getDatabase(this).machineDao().getAllSessions();

            runOnUiThread(() -> {
                adapter = new com.example.fitnesstart.HistoryAdapter(sessions);
                recyclerView.setAdapter(adapter);
            });
        }).start();
    }
}