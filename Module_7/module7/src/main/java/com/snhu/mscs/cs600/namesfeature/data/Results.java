/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 7-2 Activity: API Integration and Testing
 * Results.java for modeling the API response's results object.
 * @author: Bourama Mangara
 * @Date: November 5, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.namesfeature.data;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Models the astronomical fields within the API response's results object.
 * JSON property annotations map snake_case provider keys to Java components.
 *
 * @param date observation date returned by the API
 * @param sunrise local sunrise time
 * @param sunset local sunset time
 * @param timeZone reported time-zone identifier
 * @param solarNoon local solar-noon time
 * @param dayLength reported length of daylight
 * @param sunAltitude reported solar altitude
 * @param sunAzimuth reported solar azimuth
 * @param moonPhase name of the lunar phase
 * @param moonIllumination percentage of the moon illuminated
 * @param goldenHourMorning beginning and end of morning golden hour
 * @param goldenHourEvening beginning and end of evening golden hour
 * @param blueHourMorning beginning and end of morning blue hour
 * @param blueHourEvening beginning and end of evening blue hour
 */

@JsonIgnoreProperties(ignoreUnknown = true)
public record Results(
    @JsonProperty("date")
    String date,

    @JsonProperty("sunrise")
    String sunrise,
    @JsonProperty("sunset")
    String sunset,

    @JsonProperty("timezone")
    String timeZone,

    @JsonProperty("solar_noon")
    String solarNoon,

    @JsonProperty("day_length")
    String dayLength,

    @JsonProperty("sun_altitude")
    Double sunAltitude,

    @JsonProperty("sun_azimuth")
    Double sunAzimuth,

    @JsonProperty("moon_phase")
    String moonPhase,

    @JsonProperty("moon_illumination")
    Double  moonIllumination,

    @JsonProperty("golden_hour_morning")
    TimeInterval goldenHourMorning,

    @JsonProperty("golden_hour_evening")
    TimeInterval goldenHourEvening,

    @JsonProperty("blue_hour_morning")
    TimeInterval blueHourMorning,

    @JsonProperty("blue_hour_evening")
    TimeInterval blueHourEvening

){
    /**
     * Represents a time range included in the astronomical response.
     *
     * @param begin beginning of the period as provided by the API
     * @param end end of the period as provided by the API
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record TimeInterval(
        String begin,
        String end
    ){}

}

