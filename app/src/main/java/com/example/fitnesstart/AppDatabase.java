package com.example.fitnesstart;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Machine.class, WorkoutSession.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract MachineDao machineDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "fitness_db")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}