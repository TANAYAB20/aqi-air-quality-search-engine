package com.example.aqi.service;

import com.example.aqi.dto.*;
import com.example.aqi.util.AqiCategoryUtil;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AqiMapper {

    public AqiData map(JsonNode root) {
        if (root == null || !"ok".equals(root.path("status").asText())) {
            return null;
        }

        JsonNode data = root.path("data");

        Integer aqi = data.path("aqi").isNumber() ? data.path("aqi").asInt() : null;
        AqiCategory category = AqiCategoryUtil.fromAqi(aqi);
        String dominantPol = data.path("dominentpol").asText(null);

        // City info
        JsonNode cityNode = data.path("city");
        String cityName = cityNode.path("name").asText(null);

        List<Double> geo = new ArrayList<>();
        if (cityNode.path("geo").isArray()) {
            for (JsonNode g : cityNode.path("geo")) {
                geo.add(g.asDouble());
            }
        }
        String cityUrl = cityNode.path("url").asText(null);
        CityInfo cityInfo = new CityInfo(cityName, geo.isEmpty() ? null : geo, cityUrl);

        // Time info
        JsonNode timeNode = data.path("time");
        String iso = timeNode.hasNonNull("iso") ? timeNode.get("iso").asText()
                : timeNode.path("s").asText(null);
        String tz = timeNode.path("tz").asText(null);
        TimeInfo timeInfo = new TimeInfo(iso, tz);

        // Source attributions
        List<SourceAttribution> attributions = new ArrayList<>();
        if (data.path("attributions").isArray()) {
            for (JsonNode attr : data.path("attributions")) {
                SourceAttribution sa = new SourceAttribution(
                        attr.path("name").asText(null),
                        attr.path("url").asText(null),
                        attr.path("logo").asText(null),
                        attr.path("type").asText(null)
                );
                attributions.add(sa);
            }
        }

        AqiData aqiData = new AqiData();
        aqiData.setAqi(aqi);
        aqiData.setCategory(category);
        aqiData.setDominantPollutant(dominantPol);
        aqiData.setCity(cityInfo);
        aqiData.setTime(timeInfo);
        aqiData.setSourceAttributions(attributions);
        aqiData.setRaw(data); // expose raw data (contains iaqi etc.)

        return aqiData;
    }
}
