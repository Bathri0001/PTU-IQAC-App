package com.ptuniv.iqacapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "meetings")
public class Meeting {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String description;
    private long scheduledTime;
    private String location;
    private String status; // UPCOMING, COMPLETED, CANCELLED

    public Meeting(String title, String description, long scheduledTime, String location, String status) {
        this.title = title;
        this.description = description;
        this.scheduledTime = scheduledTime;
        this.location = location;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public long getScheduledTime() { return scheduledTime; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
}
