package com.example.roomdemo_roger.data;

import androidx.room.Embedded;
import androidx.room.Junction;
import androidx.room.Relation;

import java.util.List;

public class TagWithTasks {
    @Embedded
    public Tag tag;

    @Relation(parentColumn = "id", entity = Task.class, entityColumn = "id", associateBy = @Junction(value = TaskTag.class, parentColumn = "tagId", entityColumn = "taskId"))
    public List<Task> tasks;
}
