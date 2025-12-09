package com.mouadh.smarthabittracker.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.mouadh.smarthabittracker.data.dao.HabitDao;
import com.mouadh.smarthabittracker.data.dao.HabitHistoryDao;
import com.mouadh.smarthabittracker.data.database.AppDatabase;
import com.mouadh.smarthabittracker.data.model.Habit;
import com.mouadh.smarthabittracker.data.model.HabitHistory;
import java.util.List;
import java.util.concurrent.Future;

public class HabitRepository {
    private HabitDao habitDao;
    private HabitHistoryDao habitHistoryDao;
    private LiveData<List<Habit>> allHabits;

    public HabitRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        habitDao = db.habitDao();
        habitHistoryDao = db.habitHistoryDao();
        allHabits = habitDao.getAllHabits();
    }

    // Habit Operations
    public LiveData<List<Habit>> getAllHabits() {
        return allHabits;
    }

    public void insert(Habit habit) {
        AppDatabase.databaseWriteExecutor.execute(() -> habitDao.insert(habit));
    }

    public void update(Habit habit) {
        AppDatabase.databaseWriteExecutor.execute(() -> habitDao.update(habit));
    }

    public void delete(Habit habit) {
        AppDatabase.databaseWriteExecutor.execute(() -> habitDao.delete(habit));
    }

    // History Operations
    public LiveData<List<HabitHistory>> getHistoryForHabit(int habitId) {
        return habitHistoryDao.getHistoryForHabit(habitId);
    }

    public LiveData<List<HabitHistory>> getAllHistory() {
        return habitHistoryDao.getAllHistory();
    }

    public void insertHistory(HabitHistory history) {
        AppDatabase.databaseWriteExecutor.execute(() -> habitHistoryDao.insert(history));
    }

    // For synchronous check if needed (careful with main thread)
    // Ideally use LiveData everywhere or callbacks
}
