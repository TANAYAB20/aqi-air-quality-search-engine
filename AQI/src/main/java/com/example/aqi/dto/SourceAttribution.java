package com.example.aqi.dto;

public class SourceAttribution {
    private String name;
    private String url;
    private String logo;
    private String type;

    public SourceAttribution() {}

    public SourceAttribution(String name, String url, String logo, String type) {
        this.name = name;
        this.url = url;
        this.logo = logo;
        this.type = type;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
