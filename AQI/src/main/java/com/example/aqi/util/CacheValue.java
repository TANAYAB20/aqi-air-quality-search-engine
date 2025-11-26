package com.example.aqi.util;

/**
 * Wrapper for a cached value with an expiry timestamp.
 *
 * @param <V> type of value stored in cache
 */
public class CacheValue<V> {

    private final V value;
    private final long expiresAt;

    public CacheValue(V value, long expiresAt) {
        this.value = value;
        this.expiresAt = expiresAt;
    }

    public V getValue() {
        return value;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiresAt;
    }
}
