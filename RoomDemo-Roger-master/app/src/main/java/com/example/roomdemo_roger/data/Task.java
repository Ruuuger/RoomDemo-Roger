package com.example.roomdemo_roger.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "task")
public class Task {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String title;
    public String description;
    public String status; // "pendent", "en procés", "completada"
    public long createdAt;
    public Long changedAt; // nullable

    public Task(String title, String description, String status, long createdAt, Long changedAt) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.changedAt = changedAt;
    }

    public Task() {
    }
}
