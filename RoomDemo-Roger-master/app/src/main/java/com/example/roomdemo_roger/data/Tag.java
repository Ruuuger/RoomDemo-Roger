package com.example.roomdemo_roger.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tag")
public class Tag {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String name;

    public Tag(String name) {
        this.name = name;
    }

    public Tag() {}
}
