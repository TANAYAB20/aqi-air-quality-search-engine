package com.example.aqi.util;

import com.example.aqi.dto.AqiCategory;

public class AqiCategoryUtil {

    public static AqiCategory fromAqi(Integer aqi) {
        if (aqi == null) {
            return new AqiCategory("Unknown", 0, "AQI not available");
        }

        int value = aqi;

        if (value <= 50) {
            return new AqiCategory("Good", 1, "Air quality is considered satisfactory.");
        } else if (value <= 100) {
            return new AqiCategory("Moderate", 2, "Acceptable but may pose a risk for some sensitive groups.");
        } else if (value <= 150) {
            return new AqiCategory("Unhealthy for Sensitive Groups", 3,
                    "Members of sensitive groups may experience health effects.");
        } else if (value <= 200) {
            return new AqiCategory("Unhealthy", 4, "Everyone may begin to experience health effects.");
        } else if (value <= 300) {
            return new AqiCategory("Very Unhealthy", 5, "Health warnings of emergency conditions.");
        } else {
            return new AqiCategory("Hazardous", 6,
                    "Serious health effects; everyone may experience more serious effects.");
        }
    }
}
