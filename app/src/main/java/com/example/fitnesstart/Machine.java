package com.example.fitnesstart;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "machines")
public class Machine {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String machineName;
    public String muscleGroup;

    // Constructor
    public Machine(String machineName, String muscleGroup) {
        this.machineName = machineName;
        this.muscleGroup = muscleGroup;
    }
}
