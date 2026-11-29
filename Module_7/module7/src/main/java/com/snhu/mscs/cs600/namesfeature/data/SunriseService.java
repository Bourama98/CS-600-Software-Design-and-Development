/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 7-2 Activity: API Integration and Testing
 * SunriseService.java for modeling the API response's results object.
 * @author: Bourama Mangara
 * @Date: November 5, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.namesfeature.data;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/**
 * Retrieves astronomical information from the SunriseSunset.io API.
 * Validates requested coordinates and handles unsuccessful API responses
 * and HTTP communication errors.
 */
@Service
public class SunriseService {
    private final RestClient restClient;

    /**
     * Creates the service using the supplied REST client builder.
     *
     * @param builder builder used to configure the SunriseSunset.io client
     */
    public SunriseService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://api.sunrisesunset.io")
                .build();
    }

    /**
     * Requests astronomical data for the supplied geographic coordinates.
     *
     * @param latitude latitude in decimal degrees, between -90 and 90
     * @param longitude longitude in decimal degrees, between -180 and 180
     * @return astronomical results supplied by the external API
     * @throws IllegalArgumentException if the coordinates are invalid
     * @throws IllegalStateException if the API response is unsuccessful,
     *         missing results, or cannot be retrieved
     */
    public Results getSunriseSunset(String latitude, String longitude) {

        validateCoordinates(latitude, longitude);
        try {
            SunriseResponse response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/json")
                            .queryParam("lat", latitude)
                            .queryParam("lng", longitude)
                            .build())
                    .retrieve()
                    .body(SunriseResponse.class);

            if (response == null ||
                    !"OK".equalsIgnoreCase(response.status()) ||
                    response.results() == null) {

                throw new IllegalStateException(
                        "Unable to retrieve sunrise/sunset data."
                );
            }

            return response.results();
        } catch (RestClientException e) {
            throw new IllegalStateException(
                    "Error occurred while retrieving sunrise/sunset data.",
                    e
            );
        }
    }
    /**
     * Checks that both coordinates are numeric, finite, and in range.
     *
     * @param latitude latitude supplied by the caller
     * @param longitude longitude supplied by the caller
     * @throws IllegalArgumentException if either value is invalid
     */
    private void validateCoordinates(
            String latitude, String longitude) {

        try {
            double lat = Double.parseDouble(latitude);
            double lng = Double.parseDouble(longitude);

            if (!Double.isFinite(lat) ||
                    !Double.isFinite(lng) ||
                    lat < -90 || lat > 90 ||
                    lng < -180 || lng > 180) {

                throw new IllegalArgumentException(
                        "Latitude or longitude is out of range."
                );
            }

        } catch (NullPointerException | NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Invalid latitude or longitude.", e
            );
        }
    }
}
