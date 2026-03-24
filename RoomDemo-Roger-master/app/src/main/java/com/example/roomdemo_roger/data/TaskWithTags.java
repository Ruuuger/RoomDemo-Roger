package com.example.roomdemo_roger.data;

import androidx.room.Embedded;
import androidx.room.Junction;
import androidx.room.Relation;

import java.util.List;

public class TaskWithTags {
    @Embedded
    public Task task;

    @Relation(parentColumn = "id", entity = Tag.class, entityColumn = "id", associateBy = @Junction(value = TaskTag.class, parentColumn = "taskId", entityColumn = "tagId"))
    public List<Tag> tags;
}
