package com.example.aqi.dto;

public class TimeInfo {
    private String iso;
    private String tz;

    public TimeInfo() {}

    public TimeInfo(String iso, String tz) {
        this.iso = iso;
        this.tz = tz;
    }

    public String getIso() { return iso; }
    public void setIso(String iso) { this.iso = iso; }

    public String getTz() { return tz; }
    public void setTz(String tz) { this.tz = tz; }
}
