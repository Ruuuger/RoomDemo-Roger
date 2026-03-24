package com.example.roomdemo_roger.ui;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.roomdemo_roger.data.Repository;
import com.example.roomdemo_roger.data.Tag;
import com.example.roomdemo_roger.data.TaskWithTags;

import java.util.List;

public class TasksViewModel extends AndroidViewModel {
    private final Repository repository;

    public TasksViewModel(@NonNull Application application) {
        super(application);
        repository = new Repository(application.getApplicationContext());
    }

    public LiveData<List<TaskWithTags>> getAllTasks() { return repository.getAllTasks(); }
    public LiveData<List<Tag>> getAllTags() { return repository.getAllTags(); }
    public LiveData<List<TaskWithTags>> getTasksForTag(long tagId) { return repository.getTasksForTag(tagId); }

    public void insertTag(Tag tag) { repository.insertTag(tag); }
    public void insertTask(com.example.roomdemo_roger.data.Task task, long[] tagIds) { repository.insertTask(task, tagIds); }
}
