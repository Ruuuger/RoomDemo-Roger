package com.example.roomdemo_roger.data;

import androidx.room.Entity;

@Entity(primaryKeys = {"taskId", "tagId"}, tableName = "task_tag")
public class TaskTag {
    public long taskId;
    public long tagId;

    public TaskTag(long taskId, long tagId) {
        this.taskId = taskId;
        this.tagId = tagId;
    }

    public TaskTag() {}
}
