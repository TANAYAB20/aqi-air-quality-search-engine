package com.example.aqi.dto;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

public class AqiData {
    private Integer aqi;
    private AqiCategory category;
    private String dominantPollutant;
    private CityInfo city;
    private TimeInfo time;
    private List<SourceAttribution> sourceAttributions;
    private JsonNode raw; // to expose iaqi etc. directly to UI

    public Integer getAqi() { return aqi; }
    public void setAqi(Integer aqi) { this.aqi = aqi; }

    public AqiCategory getCategory() { return category; }
    public void setCategory(AqiCategory category) { this.category = category; }

    public String getDominantPollutant() { return dominantPollutant; }
    public void setDominantPollutant(String dominantPollutant) { this.dominantPollutant = dominantPollutant; }

    public CityInfo getCity() { return city; }
    public void setCity(CityInfo city) { this.city = city; }

    public TimeInfo getTime() { return time; }
    public void setTime(TimeInfo time) { this.time = time; }

    public List<SourceAttribution> getSourceAttributions() { return sourceAttributions; }
    public void setSourceAttributions(List<SourceAttribution> sourceAttributions) {
        this.sourceAttributions = sourceAttributions;
    }

    public JsonNode getRaw() { return raw; }
    public void setRaw(JsonNode raw) { this.raw = raw; }
}
