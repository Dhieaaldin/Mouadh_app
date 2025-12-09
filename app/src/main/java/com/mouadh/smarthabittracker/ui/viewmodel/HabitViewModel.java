package com.mouadh.smarthabittracker.ui.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.mouadh.smarthabittracker.data.model.Habit;
import com.mouadh.smarthabittracker.data.model.HabitHistory;
import com.mouadh.smarthabittracker.data.repository.HabitRepository;
import java.util.List;

public class HabitViewModel extends AndroidViewModel {
    private HabitRepository repository;
    private LiveData<List<Habit>> allHabits;

    public HabitViewModel(@NonNull Application application) {
        super(application);
        repository = new HabitRepository(application);
        allHabits = repository.getAllHabits();
    }

    public LiveData<List<Habit>> getAllHabits() {
        return allHabits;
    }

    public void insert(Habit habit) {
        repository.insert(habit);
    }

    public void update(Habit habit) {
        repository.update(habit);
    }

    public void delete(Habit habit) {
        repository.delete(habit);
    }

    public void insertHistory(HabitHistory history) {
        repository.insertHistory(history);
    }

    public LiveData<List<HabitHistory>> getHistoryForHabit(int habitId) {
        return repository.getHistoryForHabit(habitId);
    }

    public LiveData<List<HabitHistory>> getAllHistory() {
        return repository.getAllHistory();
    }
}
