package com.mouadh.smarthabittracker.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.mouadh.smarthabittracker.data.model.HabitHistory;
import java.util.List;

@Dao
public interface HabitHistoryDao {
    @Insert
    void insert(HabitHistory habitHistory);

    @Query("SELECT * FROM habit_history_table WHERE habitId = :habitId ORDER BY date DESC")
    LiveData<List<HabitHistory>> getHistoryForHabit(int habitId);

    @Query("SELECT * FROM habit_history_table WHERE habitId = :habitId AND date = :today LIMIT 1")
    HabitHistory getHistoryForHabitToday(int habitId, long today);

    @Query("SELECT * FROM habit_history_table")
    LiveData<List<HabitHistory>> getAllHistory();

    // Query for streaks could be complex in SQL, typically handled in
    // Repository/ViewModel logic by fetching history
}
