package com.example.roomdemo_roger.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;

public class Repository {
    private final TaskDao taskDao;
    private final TagDao tagDao;
    private final TaskTagDao taskTagDao;

    public Repository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        taskDao = db.taskDao();
        tagDao = db.tagDao();
        taskTagDao = db.taskTagDao();
    }

    public LiveData<List<TaskWithTags>> getAllTasks() {
        return taskDao.getAllTasksWithTags();
    }

    public LiveData<List<Tag>> getAllTags() {
        return tagDao.getAllTags();
    }

    public LiveData<List<TaskWithTags>> getTasksForTag(long tagId) {
        return taskDao.getTasksForTag(tagId);
    }

    public void insertTag(final Tag tag) {
        AppDatabase.databaseWriteExecutor.execute(() -> tagDao.insert(tag));
    }

    public void insertTask(final Task task, final long[] tagIds) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            long taskId = taskDao.insert(task);
            if (tagIds != null) {
                for (long tagId : tagIds) {
                    taskTagDao.insert(new TaskTag(taskId, tagId));
                }
            }
        });
    }
}
