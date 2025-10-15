package com.example.to_dolistapp.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.to_dolistapp.R;
import com.example.to_dolistapp.data.Task;
import com.example.to_dolistapp.viewmodel.TaskViewModel;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {
    private TaskViewModel viewModel;
    private TaskAdapter adapter;

    private final ActivityResultLauncher<Intent> addLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String title = result.getData().getStringExtra("title");
                    String desc = result.getData().getStringExtra("desc");
                    long due = result.getData().getLongExtra("due", -1);
                    Long dueObj = (due == -1 ? null : due);
                    if (title != null && !title.isEmpty()) {
                        viewModel.insert(new Task(title, desc, dueObj));
                        Toast.makeText(this, "Tugas ditambahkan", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        RecyclerView rv = findViewById(R.id.rvTasks);
        FloatingActionButton fab = findViewById(R.id.fabAdd);

        adapter = new TaskAdapter(new TaskAdapter.Listener() {
            @Override public void onToggleDone(Task task) { viewModel.update(task); }
            @Override public void onDelete(Task task) { viewModel.delete(task); }
            @Override public void onEdit(Task task) {
                // Optional: open AddTaskActivity with prefilled data for editing
                // For simplicity, we can show a toast
                Toast.makeText(MainActivity.this, "Edit belum diimplementasikan", Toast.LENGTH_SHORT).show();
            }
        });

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(TaskViewModel.class);
        viewModel.getAllTasks().observe(this, tasks -> adapter.submitList(tasks));

        fab.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTaskActivity.class);
            addLauncher.launch(i);
        });
    }
}
