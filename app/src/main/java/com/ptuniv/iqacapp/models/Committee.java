package com.ptuniv.iqacapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "committees")
public class Committee {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String department; // CSE, ECE, etc.
    private String year;
    private String members; // Simplified as a string or a separate entity
    private String roles;
    private String documentPath;

    public Committee(String department, String year, String members, String roles, String documentPath) {
        this.department = department;
        this.year = year;
        this.members = members;
        this.roles = roles;
        this.documentPath = documentPath;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDepartment() { return department; }
    public String getYear() { return year; }
    public String getMembers() { return members; }
    public String getRoles() { return roles; }
    public String getDocumentPath() { return documentPath; }
}
