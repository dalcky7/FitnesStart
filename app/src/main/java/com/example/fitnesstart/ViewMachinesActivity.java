package com.example.fitnesstart;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;


public class ViewMachinesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MachineAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_machines); // Ensure you have a RecyclerView in this XML

        recyclerView = findViewById(R.id.recycler_machines);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadMachines();
    }

    private void loadMachines() {
        new Thread(() -> {
            // Get data from Database
            List<Machine> machines = AppDatabase.getDatabase(this).machineDao().getAllMachines();

            // Set up adapter on the Main Thread
            runOnUiThread(() -> {
                adapter = new MachineAdapter(machines);
                recyclerView.setAdapter(adapter);
            });
        }).start();
    }
}