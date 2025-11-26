package com.example.aqi.dto;

public class ApiResponse {
    private boolean fromCache;
    private AqiData data;

    public ApiResponse() {}

    public ApiResponse(boolean fromCache, AqiData data) {
        this.fromCache = fromCache;
        this.data = data;
    }

    public boolean isFromCache() { return fromCache; }
    public void setFromCache(boolean fromCache) { this.fromCache = fromCache; }

    public AqiData getData() { return data; }
    public void setData(AqiData data) { this.data = data; }
}
