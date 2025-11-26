package com.example.aqi.util;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Simple in-memory LRU cache with TTL-based expiry.
 */
public class LruCache<K, V> {

    private final int maxEntries;
    private final long ttlMs;

    private final LinkedHashMap<K, CacheValue<V>> map;

    public LruCache(int maxEntries, long ttlMs) {
        this.maxEntries = maxEntries;
        this.ttlMs = ttlMs;
        this.map = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, CacheValue<V>> eldest) {
                return size() > LruCache.this.maxEntries;
            }
        };
    }

    public synchronized V get(K key) {
        CacheValue<V> entry = map.get(key);
        if (entry == null) {
            return null;
        }
        if (entry.isExpired()) {
            map.remove(key);
            return null;
        }
        return entry.getValue();
    }

    public synchronized void put(K key, V value) {
        long expiresAt = System.currentTimeMillis() + ttlMs;
        map.put(key, new CacheValue<>(value, expiresAt));
    }
}
