package com.example.aqi.dto;

public class AqiCategory {
    private String label;
    private int level;
    private String message;

    public AqiCategory() {}

    public AqiCategory(String label, int level, String message) {
        this.label = label;
        this.level = level;
        this.message = message;
    }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
