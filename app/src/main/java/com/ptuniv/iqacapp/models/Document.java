package com.ptuniv.iqacapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "documents")
public class Document {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String type; // audit, accreditation, committee, meeting, feedback
    private String filePath;
    private long uploadDate;
    private String uploadedBy;

    public Document(String title, String type, String filePath, long uploadDate, String uploadedBy) {
        this.title = title;
        this.type = type;
        this.filePath = filePath;
        this.uploadDate = uploadDate;
        this.uploadedBy = uploadedBy;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getFilePath() { return filePath; }
    public long getUploadDate() { return uploadDate; }
    public String getUploadedBy() { return uploadedBy; }
}
