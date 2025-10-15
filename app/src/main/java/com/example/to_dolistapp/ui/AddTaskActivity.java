package com.example.to_dolistapp.ui;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.to_dolistapp.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import android.view.View;
import android.widget.Button;
import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {
    private TextInputEditText etTitle, etDesc;
    private Button btnPickDate, btnSave;
    private Long dueDate = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_task_activity);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        etTitle = findViewById(R.id.etTitle);
        etDesc = findViewById(R.id.etDesc);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnSave = findViewById(R.id.btnSave);

        btnPickDate.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int y = c.get(Calendar.YEAR), m = c.get(Calendar.MONTH), d = c.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                Calendar sel = Calendar.getInstance();
                sel.set(year, month, dayOfMonth, 0, 0);
                dueDate = sel.getTimeInMillis();
                btnPickDate.setText(String.format("%02d/%02d/%04d", dayOfMonth, month+1, year));
            }, y, m, d);
            dpd.show();
        });

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
            if (title.isEmpty()) {
                etTitle.setError("Judul wajib");
                return;
            }
            String desc = etDesc.getText() != null ? etDesc.getText().toString().trim() : null;
            Intent res = new Intent();
            res.putExtra("title", title);
            res.putExtra("desc", desc);
            res.putExtra("due", dueDate != null ? dueDate : -1L);
            setResult(RESULT_OK, res);
            finish();
        });
    }
}
