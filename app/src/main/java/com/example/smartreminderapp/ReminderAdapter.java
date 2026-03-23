package com.example.smartreminderapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.ViewHolder> {

    private ArrayList<Reminder> reminderList;

    public ReminderAdapter(ArrayList<Reminder> reminderList) {
        this.reminderList = reminderList;
    }

    @NotNull
    @Override
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reminder, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Reminder currentItem = reminderList.get(position);
        holder.tvTitle.setText(currentItem.title);
        holder.tvDesc.setText(currentItem.description);
        holder.tvTime.setText("Time: " + currentItem.time);
        holder.tvLocation.setText(currentItem.location);
        holder.tvStatus.setText("Status: " + currentItem.status);
    }

    @Override
    public int getItemCount() {
        return reminderList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvTime, tvLocation, tvStatus;

        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvItemTitle);
            tvDesc = itemView.findViewById(R.id.tvItemDesc);
            tvTime = itemView.findViewById(R.id.tvItemTime);
            tvLocation = itemView.findViewById(R.id.tvItemLocation);
            tvStatus = itemView.findViewById(R.id.tvItemStatus);
        }
    }
}
