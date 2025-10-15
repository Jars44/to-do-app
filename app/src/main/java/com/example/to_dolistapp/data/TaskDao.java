package com.example.to_dolistapp.data;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import java.util.List;

@Dao
public interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY isDone ASC, dueDate IS NULL, dueDate ASC")
    LiveData<List<Task>> getAllTasks();

    @Insert
    long insert(Task task);

    @Update
    void update(Task task);

    @Delete
    void delete(Task task);

    @Query("DELETE FROM tasks WHERE isDone = 1")
    void deleteCompleted();
}
