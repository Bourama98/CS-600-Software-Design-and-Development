<div align="center">

<h1 align="center">Module 7 — External API Integration</h1>

**Assignments 7-1 and 7-2**

**CS-600 | Southern New Hampshire University**

</div>

<h2 align="center">Assignment 7-1 — Integration Requirements and Design Decisions</h2>

The analysis examined integration with SunriseSunset.io for a Spring Boot and Vaadin application. It identified synchronous request flow, latitude and longitude validation, JSON response mapping, network failures, API changes, time-zone handling, and user-facing error behavior.

<p align="center">
  <img src="./API_Integration_Pattern.drawio.png" alt="Sunrise and sunset API integration pattern" width="850">
</p>
<p align="center"><em>Figure 1. Adapter-based API integration architecture.</em></p>

The recommended adapter/anti-corruption-layer pattern placed external API communication in a dedicated Java service. The Vaadin view would not depend directly on the external URL, query parameters, or JSON structure.

<h2 align="center">Assignment 7-2 — API Integration and Testing</h2>

A separate Sunrise and Sunset dashboard was added without modifying the existing Login or Names features.

<p align="center">
  <img src="./SunriseSunsetDashboard.png" alt="Sunrise and Sunset dashboard" width="850">
</p>
<p align="center"><em>Figure 2. Successful astronomical-information dashboard.</em></p>

<p align="center">
  <img src="./SunriseSunsetDashboard_Invalid.png" alt="Invalid-coordinate dashboard result" width="850">
</p>
<p align="center"><em>Figure 3. Invalid-coordinate error behavior.</em></p>

<p align="center">
  <img src="./MVN_Test.png" alt="Maven API integration test result" width="850">
</p>
<p align="center"><em>Figure 4. Reported API integration Maven test result.</em></p>

The final verification reported 10 tests, with zero failures, zero errors, and zero skipped. The suite used mocked HTTP responses to cover successful responses and mapping, invalid coordinates, unsuccessful status, empty results, and service failures. The live dashboard was also checked manually.

The project README is [here](./module7/README.md).

<h2 align="center">Skills Demonstrated</h2>

- External REST API integration
- Adapter and anti-corruption-layer design
- Spring RestClient
- JSON-to-Java response mapping
- Input validation
- Error handling
- MockRestServiceServer testing
- Manual UI verification

[Back to the CS-600 portfolio](../README.md)
