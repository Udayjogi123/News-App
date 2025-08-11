package com.ws.example.blognewsapp;

public class BlogModel {
    private String title;
    private String content;
    private String username;
    private String date;

    public BlogModel() {
        // Needed for Firestore
    }

    public BlogModel(String title, String content, String username, String date) {
        this.title = title;
        this.content = content;
        this.username = username;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getUsername() {
        return username;
    }

    public String getDate() {
        return date;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
