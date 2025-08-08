package com.example.todolistwsqlite;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView listviewTask;
    Button buttonAddTask;
    ArrayList<String> taskDisplayList;
    ArrayAdapter<String> adapter;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listviewTask = findViewById(R.id.listviewTask);
        buttonAddTask = findViewById(R.id.buttonAddTask);

        databaseHelper = new DatabaseHelper(this);

        taskDisplayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, taskDisplayList);
        listviewTask.setAdapter(adapter);

        loadTasksFromDB();

        buttonAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    private void loadTasksFromDB() {
        taskDisplayList.clear();
        List<Task> tasks = databaseHelper.getAllTasks();

        for (Task t : tasks) {
            String displayText = t.getName() +
                    "\nDue on: " + t.getDeadline() +
                    "  #Days needed: " + t.getDuration() +
                    "\nDetails: " + t.getDescription();
            taskDisplayList.add(displayText);
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            loadTasksFromDB();
        }
    }
}
