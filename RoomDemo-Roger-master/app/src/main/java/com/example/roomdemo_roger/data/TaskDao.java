package com.example.roomdemo_roger.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import java.util.List;

@Dao
public interface TaskDao {
    @Insert
    long insert(Task task);

    @Transaction
    @Query("SELECT * FROM task ORDER BY createdAt DESC")
    LiveData<List<TaskWithTags>> getAllTasksWithTags();

    @Transaction
    @Query("SELECT * FROM task WHERE id IN (SELECT taskId FROM task_tag WHERE tagId = :tagId) ORDER BY createdAt DESC")
    LiveData<List<TaskWithTags>> getTasksForTag(long tagId);
}
