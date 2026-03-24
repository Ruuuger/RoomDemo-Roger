package com.example.roomdemo_roger.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface TagDao {
    @Insert
    long insert(Tag tag);

    @Query("SELECT * FROM tag ORDER BY name ASC")
    LiveData<List<Tag>> getAllTags();
}
