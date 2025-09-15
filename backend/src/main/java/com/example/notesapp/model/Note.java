package com.example.notesapp.model;

public class Note {
    private String id;
    private String tenant;
    private String text;

    public Note(String id, String tenant, String text) {
        this.id = id;
        this.tenant = tenant;
        this.text = text;
    }

    public String getId() { return id; }
    public String getTenant() { return tenant; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
