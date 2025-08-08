package com.example.todolistwsqlite;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

public class AddTaskActivity extends AppCompatActivity {

    EditText etTaskName, etDuration, etDescriptions;
    DatePicker dpDeadline;
    Button buttonAdd;
    DatabaseHelper databaseHelper;  // ✅ thêm database helper

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTaskName = findViewById(R.id.etTaskName);
        etDuration = findViewById(R.id.etDuration);
        etDescriptions = findViewById(R.id.etDescriptions);
        dpDeadline = findViewById(R.id.dpDeadline);
        buttonAdd = findViewById(R.id.buttonAdd);

        databaseHelper = new DatabaseHelper(this); // ✅ khởi tạo DB

        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addTask();
            }
        });
    }

    private void addTask() {
        String name = etTaskName.getText().toString().trim();
        String durationText = etDuration.getText().toString().trim();
        String descriptions = etDescriptions.getText().toString().trim();

        if (name.isEmpty() || durationText.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationText);

        int day = dpDeadline.getDayOfMonth();
        int month = dpDeadline.getMonth() + 1;
        int year = dpDeadline.getYear();
        String deadline = day + "/" + month + "/" + year;

        // ✅ Lưu vào SQLite
        Task task = new Task(name, deadline, duration, descriptions);
        databaseHelper.addTask(task);

        Toast.makeText(this, "Task added successfully!", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
    }
}
