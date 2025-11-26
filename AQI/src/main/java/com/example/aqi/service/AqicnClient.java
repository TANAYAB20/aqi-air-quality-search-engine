package com.example.aqi.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class AqicnClient {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${aqicn.base-url}")
    private String baseUrl;

    @Value("${aqicn.api-token}")
    private String apiToken;

    public AqicnClient() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public JsonNode fetchCityAqi(String cityName) {
        String url = UriComponentsBuilder
                .fromHttpUrl(baseUrl + "/feed/" + cityName + "/")
                .queryParam("token", apiToken)
                .toUriString();

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                requestEntity,
                String.class
        );

        try {
            return objectMapper.readTree(response.getBody());
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AQICN response", e);
        }
    }
}
