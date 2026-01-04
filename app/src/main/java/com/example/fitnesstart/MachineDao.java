package com.example.fitnesstart;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface MachineDao {
    @Insert
    void insertMachine(Machine machine);

    @Insert
    void insertSession(WorkoutSession session);

    @Query("SELECT * FROM machines ORDER BY machineName ASC")
    List<Machine> getAllMachines();

    @Query("SELECT * FROM workout_sessions ORDER BY timestamp DESC")
    List<WorkoutSession> getAllSessions();

    @Query("DELETE FROM machines")
    void deleteAll();
}