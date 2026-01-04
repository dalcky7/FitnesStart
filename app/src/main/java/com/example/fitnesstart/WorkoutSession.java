package com.example.fitnesstart;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "workout_sessions")
public class WorkoutSession {
    @PrimaryKey(autoGenerate = true)
    public int sessionId;

    public long timestamp; // The date/time of the workout
    public String duration; // How long it lasted

    public WorkoutSession(long timestamp, String duration) {
        this.timestamp = timestamp;
        this.duration = duration;
    }
}