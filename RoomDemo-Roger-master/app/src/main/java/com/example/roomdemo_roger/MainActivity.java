package com.example.roomdemo_roger;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roomdemo_roger.data.Tag;
import com.example.roomdemo_roger.data.Task;
import com.example.roomdemo_roger.data.TaskWithTags;
import com.example.roomdemo_roger.ui.TaskAdapter;
import com.example.roomdemo_roger.ui.TasksViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TasksViewModel viewModel;
    private TaskAdapter adapter;
    private Spinner tagSpinner;
    private List<Tag> currentTags = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewModel = new ViewModelProvider(this).get(TasksViewModel.class);

        tagSpinner = findViewById(R.id.tagSpinner);
        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TaskAdapter();
        recycler.setAdapter(adapter);

        viewModel.getAllTags().observe(this, tags -> {
            currentTags = tags == null ? new ArrayList<>() : tags;
            List<String> names = new ArrayList<>();
            names.add("Totes");
            for (Tag t : currentTags) names.add(t.name);
            ArrayAdapter<String> spAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, names);
            spAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            tagSpinner.setAdapter(spAdapter);
        });

        tagSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    viewModel.getAllTasks().observe(MainActivity.this, tasks -> adapter.setItems(tasks));
                } else {
                    Tag t = currentTags.get(position - 1);
                    viewModel.getTasksForTag(t.id).observe(MainActivity.this, tasks -> adapter.setItems(tasks));
                }
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { }
        });

        FloatingActionButton fabAddTask = findViewById(R.id.fabAddTask);
        FloatingActionButton fabAddTag = findViewById(R.id.fabAddTag);

        fabAddTag.setOnClickListener(v -> showAddTagDialog());

        fabAddTask.setOnClickListener(v -> showAddTaskDialog());
    }

    private void showAddTagDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Nou tag");
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        b.setView(input);
        b.setPositiveButton("Afegir", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (!name.isEmpty()) {
                viewModel.insertTag(new Tag(name));
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void showAddTaskDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Nova tasca");
        final EditText title = new EditText(this);
        title.setHint("Títol");
        final EditText desc = new EditText(this);
        desc.setHint("Descripció");
        desc.setInputType(InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        LinearLayoutWrapper wrapper = new LinearLayoutWrapper(this, title, desc);
        b.setView(wrapper.view);
        b.setPositiveButton("Afegir", (dialog, which) -> {
            String t = title.getText().toString().trim();
            String d = desc.getText().toString().trim();
            if (t.isEmpty()) return;
            // ask for tags selection
            CharSequence[] items = new CharSequence[currentTags.size()];
            boolean[] checked = new boolean[currentTags.size()];
            for (int i = 0; i < currentTags.size(); i++) {
                items[i] = currentTags.get(i).name;
                checked[i] = false;
            }
            AlertDialog.Builder tagPick = new AlertDialog.Builder(this);
            tagPick.setTitle("Assigna tags");
            tagPick.setMultiChoiceItems(items, checked, (dialog1, which1, isChecked) -> checked[which1] = isChecked);
            tagPick.setPositiveButton("OK", (dDialog, which1) -> {
                List<Long> chosen = new ArrayList<>();
                for (int i = 0; i < checked.length; i++) if (checked[i]) chosen.add(currentTags.get(i).id);
                long[] tagIds = new long[chosen.size()];
                for (int i = 0; i < chosen.size(); i++) tagIds[i] = chosen.get(i);
                long now = System.currentTimeMillis();
                Task task = new Task(t, d, "pendent", now, null);
                viewModel.insertTask(task, tagIds);
            });
            tagPick.setNegativeButton("Cap", (dDialog, which1) -> {
                long now = System.currentTimeMillis();
                Task task = new Task(t, d, "pendent", now, null);
                viewModel.insertTask(task, null);
            });
            tagPick.show();
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    // small helper to place two EditTexts vertically
    static class LinearLayoutWrapper {
        public final android.widget.LinearLayout view;
        LinearLayoutWrapper(MainActivity ctx, EditText a, EditText b) {
            view = new android.widget.LinearLayout(ctx);
            view.setOrientation(android.widget.LinearLayout.VERTICAL);
            view.addView(a);
            view.addView(b);
            int pad = (int) (16 * ctx.getResources().getDisplayMetrics().density);
            view.setPadding(pad,pad,pad,pad);
        }
    }
}
