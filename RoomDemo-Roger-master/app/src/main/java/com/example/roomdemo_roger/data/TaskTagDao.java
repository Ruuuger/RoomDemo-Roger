package com.example.roomdemo_roger.data;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface TaskTagDao {
    @Insert
    void insert(TaskTag taskTag);
}
