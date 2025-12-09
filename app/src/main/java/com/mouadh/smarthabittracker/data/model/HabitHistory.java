package com.mouadh.smarthabittracker.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "habit_history_table")
public class HabitHistory {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int habitId;
    private Date date;
    private boolean completed;

    public HabitHistory(int habitId, Date date, boolean completed) {
        this.habitId = habitId;
        this.date = date;
        this.completed = completed;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHabitId() {
        return habitId;
    }

    public void setHabitId(int habitId) {
        this.habitId = habitId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
