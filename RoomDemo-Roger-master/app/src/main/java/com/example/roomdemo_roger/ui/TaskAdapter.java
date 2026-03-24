package com.example.roomdemo_roger.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roomdemo_roger.R;
import com.example.roomdemo_roger.data.TaskWithTags;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {
    private List<TaskWithTags> items = new ArrayList<>();

    public void setItems(List<TaskWithTags> list) {
        this.items = list == null ? new ArrayList<>() : list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TaskWithTags t = items.get(position);
        holder.title.setText(t.task.title);
        StringBuilder sb = new StringBuilder();
        if (t.tags != null) {
            for (int i = 0; i < t.tags.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(t.tags.get(i).name);
            }
        }
        holder.tags.setText(sb.toString());
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView tags;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.taskTitle);
            tags = itemView.findViewById(R.id.taskTags);
        }
    }
}
