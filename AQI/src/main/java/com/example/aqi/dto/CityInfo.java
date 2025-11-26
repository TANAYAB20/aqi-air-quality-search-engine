package com.example.aqi.dto;

import java.util.List;

public class CityInfo {
    private String name;
    private List<Double> geo;
    private String url;

    public CityInfo() {}

    public CityInfo(String name, List<Double> geo, String url) {
        this.name = name;
        this.geo = geo;
        this.url = url;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Double> getGeo() { return geo; }
    public void setGeo(List<Double> geo) { this.geo = geo; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}
