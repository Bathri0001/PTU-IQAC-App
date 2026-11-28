package com.ptuniv.iqacapp.models;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "announcements")
public class Announcement {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String content;
    private long date;
    private String postedBy;
    private String type; // announcement, meeting, event, audit
    private String targetRole; // ALL, STUDENT, FACULTY, ADMIN, ALUMNI

    public Announcement() {
        this.type = "announcement";
        this.targetRole = "ALL";
    }

    @Ignore
    public Announcement(String title, String content, long date, String postedBy, String type, String targetRole) {
        this.title = title;
        this.content = content;
        this.date = date;
        this.postedBy = postedBy;
        this.type = type;
        this.targetRole = targetRole;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public long getDate() { return date; }
    public void setDate(long date) { this.date = date; }
    public String getPostedBy() { return postedBy; }
    public void setPostedBy(String postedBy) { this.postedBy = postedBy; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTargetRole() { return targetRole; }
    public void setTargetRole(String targetRole) { this.targetRole = targetRole; }
}
