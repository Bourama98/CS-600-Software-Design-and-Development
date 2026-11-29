/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 7-2 Activity: API Integration and Testing
 * SunriseResponse.java for modeling the API response's results object.
 * @author: Bourama Mangara
 * @Date: November 5, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.namesfeature.data;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Models the top-level JSON response from SunriseSunset.io.
 *
 * @param results nested astronomical data returned by the API
 * @param status provider-reported request status
 * @param tzid time-zone identifier supplied at the response level
 * @author Bourama Mangara
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record SunriseResponse(
        Results results,
        String status,
        String tzid
) {
}
