package com.example.aqi.controller;

import com.example.aqi.dto.ApiResponse;
import com.example.aqi.dto.AqiData;
import com.example.aqi.service.AqiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/air-quality")
public class AirQualityController {

    private final AqiService aqiService;

    public AirQualityController(AqiService aqiService) {
        this.aqiService = aqiService;
    }

    @GetMapping
    public ResponseEntity<?> getAirQuality(@RequestParam(name = "city", required = false) String city) {
        if (city == null || city.trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(java.util.Map.of("error", "Missing 'city' query parameter"));
        }

        AqiService.AqiResult result;
        try {
            result = aqiService.getAqiForCity(city.trim());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.BAD_GATEWAY)
                    .body(java.util.Map.of(
                            "error", "Failed to fetch data from AQ provider",
                            "details", e.getMessage()
                    ));
        }

        AqiData data = result.getData();
        if (data == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(java.util.Map.of(
                            "error", "City not found or AQ data unavailable"
                    ));
        }

        ApiResponse response = new ApiResponse(result.isFromCache(), data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public java.util.Map<String, String> health() {
        return java.util.Map.of("status", "ok");
    }
}
