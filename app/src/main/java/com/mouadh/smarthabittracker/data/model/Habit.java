package com.mouadh.smarthabittracker.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.List;

@Entity(tableName = "habit_table")
public class Habit {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String description;
    private int color; // Color resource ID or hex value
    private String icon; // Icon name or resource ID
    private String reminderTime; // Format "HH:mm"
    private List<Boolean> repetitionDays; // 7 days: Mon-Sun

    public Habit(String title, String description, int color, String icon, String reminderTime,
            List<Boolean> repetitionDays) {
        this.title = title;
        this.description = description;
        this.color = color;
        this.icon = icon;
        this.reminderTime = reminderTime;
        this.repetitionDays = repetitionDays;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(String reminderTime) {
        this.reminderTime = reminderTime;
    }

    public List<Boolean> getRepetitionDays() {
        return repetitionDays;
    }

    public void setRepetitionDays(List<Boolean> repetitionDays) {
        this.repetitionDays = repetitionDays;
    }
}
