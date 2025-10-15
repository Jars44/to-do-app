package com.example.to_dolistapp.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "tasks")
public class Task {
    @PrimaryKey(autoGenerate = true)
    private long id;

    @NonNull
    private String title;

    private String description;
    private Long dueDate; // epoch millis, nullable
    private boolean isDone;
    private long createdAt;

    public Task(@NonNull String title, String description, Long dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isDone = false;
        this.createdAt = System.currentTimeMillis();
    }

    // --- getters & setters ---
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    @NonNull
    public String getTitle() { return title; }
    public void setTitle(@NonNull String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getDueDate() { return dueDate; }
    public void setDueDate(Long dueDate) { this.dueDate = dueDate; }

    public boolean isDone() { return isDone; }
    public void setDone(boolean done) { isDone = done; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}
