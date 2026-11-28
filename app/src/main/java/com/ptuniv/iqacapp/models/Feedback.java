package com.ptuniv.iqacapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "feedbacks")
public class Feedback {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String formType; // Student, Alumni, Parent, Faculty
    private String respondentName;
    private String responseData; // JSON or simple string representation of form answers
    private long submittedAt;

    public Feedback(String formType, String respondentName, String responseData, long submittedAt) {
        this.formType = formType;
        this.respondentName = respondentName;
        this.responseData = responseData;
        this.submittedAt = submittedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFormType() { return formType; }
    public String getRespondentName() { return respondentName; }
    public String getResponseData() { return responseData; }
    public long getSubmittedAt() { return submittedAt; }
}
