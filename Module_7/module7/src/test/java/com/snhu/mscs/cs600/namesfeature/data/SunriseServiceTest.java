/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 7-2 Activity: API Integration and Testing
 * SunriseServiceTest.java for testing the SunriseService class.
 * @author: Bourama Mangara
 * @Date: November 5, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.namesfeature.data;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

/**
 * Tests the SunriseSunset.io API integration using
 * JUnit 5 and mocked HTTP responses.
 *
 * Tests T01-T09 cover successful API requests,
 * coordinate validation, JSON mapping, and error handling.
 *
 * Note: Vaadin UI error notifications are verified manually
 * by entering invalid coordinates and confirming that the
 * application displays the appropriate error messages.
 */
@SpringBootTest
class SunriseServiceTest {

    private static final String LATITUDE = "47.62061";
    private static final String LONGITUDE = "-122.34926";
    private static final String URL =
            "https://api.sunrisesunset.io/json?lat=47.62061&lng=-122.34926";

    private SunriseService service;
    private MockRestServiceServer server;

    /**
     * Synthetic response: test fixtures, not actual astronomical observations.
     */
    private static final String VALID_JSON = """
            {
              "status": "OK",
              "results": {
                "date": "2026-11-05",
                "sunrise": "6:59:53 AM",
                "sunset": "4:45:30 PM",
                "solar_noon": "11:53:00 AM",
                "day_length": "9:45:37",
                "timezone": "America/Los_Angeles",
                "moon_phase": "Waning Crescent",
                "moon_illumination": 12.09,
                "golden_hour_morning": {
                  "begin": "6:39:44 AM", "end": "7:45:32 AM"
                },
                "golden_hour_evening": {
                  "begin": "3:59:53 PM", "end": "5:05:39 PM"
                },
                "blue_hour_morning": {
                  "begin": "6:27:14 AM", "end": "6:39:44 AM"
                },
                "blue_hour_evening": {
                  "begin": "5:05:39 PM", "end": "5:18:08 PM"
                }
              }
            }
            """;
    /**
     * Creates a fresh service and mock HTTP server before each test.
     */
    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder();
        server = MockRestServiceServer.bindTo(builder).build();
        service = new SunriseService(builder);
    }
    /**
     * Configures a successful mock GET response for the standard test URL.
     *
     * @param json simulated JSON body returned by the API
     */
    private void expectJson(String json) {
        server.expect(requestTo(URL))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));
    }

    /**
     * T01: Verifies a successful response produces non-null results and a date.
     */
    @Test
    void T01_SuccessfulAPIResponse() {
        expectJson(VALID_JSON);
        Results results = service.getSunriseSunset(LATITUDE, LONGITUDE);
        assertNotNull(results);
        assertEquals("2026-11-05", results.date());
        server.verify();

    }
    /**
     * T02: Verifies sunrise, sunset, and solar-noon fields are mapped correctly.
     */
    @Test
    void T02_CorrectSunriseSunsetValues() {
        expectJson(VALID_JSON);
        Results result = service.getSunriseSunset(LATITUDE, LONGITUDE);
        assertAll(
                () -> assertEquals("6:59:53 AM", result.sunrise()),
                () -> assertEquals("4:45:30 PM", result.sunset()),
                () -> assertEquals("11:53:00 AM", result.solarNoon())
        );
        server.verify();
    }
    /**
     * T03: Checks that invalid coordinates are rejected before an HTTP request.
     */
    @Test
    void T03_InvalidLatitudeLongitude() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.getSunriseSunset("120", LONGITUDE)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.getSunriseSunset(LATITUDE, "-200")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.getSunriseSunset("ABC", LONGITUDE)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.getSunriseSunset("NaN", LONGITUDE)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.getSunriseSunset("abc", LONGITUDE)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.getSunriseSunset(LATITUDE, "xyz"))
        );
        server.verify();
    }
    /**
     * T04: Checks that a non-OK API status causes an informative exception.
     */
    @Test
    void T04_UnsuccessfulAPIStatus() {
        expectJson("""
                {
                  "status": "ERROR",
                  "results": {
                    "date": "2026-11-05",
                    "sunrise": "6:59:53 AM",
                    "sunset": "4:45:30 PM"
                  }
                }
                """);
        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> service.getSunriseSunset(LATITUDE, LONGITUDE));
        assertTrue(exception.getMessage().contains("Unable to retrieve sunrise/sunset data"));
    }

    /**
     * T05: Checks that a response without results is rejected.
     */
    @Test
    void T05_EmptyOrMissingResponse() {
        expectJson("""
                {"status":"OK"}
                
                """);
        assertThrows(IllegalStateException.class,
                () -> service.getSunriseSunset(LATITUDE, LONGITUDE));
        server.verify();
    }
    /**
     * T06: Checks that an HTTP 503 response is reported as a service error.
     */
    @Test
    void T06_HttpOrConnectionFailure() {
        server.expect(requestTo(URL))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withStatus(HttpStatus.SERVICE_UNAVAILABLE));
       IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> service.getSunriseSunset(LATITUDE, LONGITUDE));
        assertTrue(exception.getMessage().contains("Error occurred while retrieving sunrise/sunset data"));
        server.verify();
    }
    /**
     * T07: Verifies begin and end values for morning and evening magic hours.
     */
    @Test
    void T07_CorrectMappingOfGoldenOrBlueHour() {
        expectJson(VALID_JSON);
        Results result = service.getSunriseSunset(LATITUDE, LONGITUDE);
        assertAll(
                () -> assertEquals("6:39:44 AM", result.goldenHourMorning().begin()),
                () -> assertEquals("7:45:32 AM", result.goldenHourMorning().end()),
                () -> assertEquals("3:59:53 PM", result.goldenHourEvening().begin()),
                () -> assertEquals("5:05:39 PM", result.goldenHourEvening().end()),
                () -> assertEquals("6:27:14 AM", result.blueHourMorning().begin()),
                () -> assertEquals("6:39:44 AM", result.blueHourMorning().end()),
                () -> assertEquals("5:05:39 PM", result.blueHourEvening().begin()),
                () -> assertEquals("5:18:08 PM", result.blueHourEvening().end())
        );
        server.verify();
    }
    /**
     * T08: Verifies moon phase and illumination values are mapped.
     */
    @Test
    void T08_CorrectMappingOfMoonInformation() {
        expectJson(VALID_JSON);
        Results result = service.getSunriseSunset(LATITUDE, LONGITUDE);
        assertAll(
                () -> assertEquals("Waning Crescent", result.moonPhase()),
                () -> assertEquals(12.09, result.moonIllumination(), 0.001)
        );
        server.verify();
    }
    /**
     * T09: Verifies date, day length, and timezone mapping.
     */
    @Test
    void T09_CorrectMappingOfDateAndTimezone() {
        // Verify date, day length, and timezone.
        expectJson(VALID_JSON);
        Results result = service.getSunriseSunset(LATITUDE, LONGITUDE);
        assertAll(
                () -> assertEquals("2026-11-05", result.date()),
                () -> assertEquals("9:45:37", result.dayLength()),
                () -> assertEquals("America/Los_Angeles", result.timeZone())
        );
        server.verify();

    }

}
