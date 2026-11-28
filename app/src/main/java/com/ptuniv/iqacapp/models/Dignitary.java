package com.ptuniv.iqacapp.models;

public class Dignitary {
    private String name;
    private String title;
    private String role;
    private int imageResId;

    public Dignitary(String name, String title, String role, int imageResId) {
        this.name = name;
        this.title = title;
        this.role = role;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getTitle() { return title; }
    public String getRole() { return role; }
    public int getImageResId() { return imageResId; }
}
