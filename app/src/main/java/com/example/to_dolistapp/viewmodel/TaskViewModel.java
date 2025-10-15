package com.example.to_dolistapp.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.to_dolistapp.data.Task;
import com.example.to_dolistapp.data.TaskRepository;

import java.util.List;

public class TaskViewModel extends AndroidViewModel {
    private final TaskRepository repo;
    private final LiveData<List<Task>> tasks;

    public TaskViewModel(@NonNull Application application) {
        super(application);
        repo = new TaskRepository(application);
        tasks = repo.getAllTasks();
    }

    public LiveData<List<Task>> getAllTasks() { return tasks; }
    public void insert(Task t) { repo.insert(t); }
    public void update(Task t) { repo.update(t); }
    public void delete(Task t) { repo.delete(t); }
    public void deleteCompleted() { repo.deleteCompleted(); }
}
