package com.example.aqi.service;

import com.example.aqi.dto.AqiData;
import com.example.aqi.util.LruCache;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AqiService {

    private final AqicnClient aqicnClient;
    private final AqiMapper aqiMapper;
    private final LruCache<String, AqiData> cache;

    public AqiService(
            AqicnClient aqicnClient,
            AqiMapper aqiMapper,
            @Value("${aqicn.cache.max-entries:100}") int maxEntries,
            @Value("${aqicn.cache.ttl-ms:300000}") long ttlMs
    ) {
        this.aqicnClient = aqicnClient;
        this.aqiMapper = aqiMapper;
        this.cache = new LruCache<>(maxEntries, ttlMs);
    }

    public AqiResult getAqiForCity(String city) {
        String key = city.toLowerCase();

        // 1. Try cache
        AqiData cached = cache.get(key);
        if (cached != null) {
            return new AqiResult(true, cached);
        }

        // 2. Fetch from provider
        JsonNode raw = aqicnClient.fetchCityAqi(city);
        AqiData mapped = aqiMapper.map(raw);

        if (mapped != null) {
            cache.put(key, mapped);
        }

        return new AqiResult(false, mapped);
    }

    public static class AqiResult {
        private final boolean fromCache;
        private final AqiData data;

        public AqiResult(boolean fromCache, AqiData data) {
            this.fromCache = fromCache;
            this.data = data;
        }

        public boolean isFromCache() { return fromCache; }
        public AqiData getData() { return data; }
    }
}
