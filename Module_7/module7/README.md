<h1 align="center">Module 7 — Sunrise & Sunset API Integration</h1>

**CS-600: Software Design and Development | Southern New Hampshire University**  
**Author:** Bourama Mangara

<h2 align="center">Overview</h2>

This Module 7 project extends an existing **Spring Boot and Vaadin** application by integrating the [SunriseSunset.io API](https://sunrisesunset.io/api/). A dedicated **Sunrise & Sunset** view presents astronomical information for the **Seattle Space Needle** (latitude `47.62061`, longitude `-122.34926`). The interface is built using Vaadin components and Lumo utilities rather than custom hardcoded color values.

The existing **About**, **Name List**, and **Login** features were retained. The API integration was implemented in a separate view instead of modifying `AboutView`, as shown in the optional lab manual. This keeps the new feature distinct and avoids changes unrelated to the Module 7 rubric.

<h2 align="center">Features</h2>

<h3 align="center">Sunrise & Sunset Dashboard (`/sunrise`)</h3>

- Sunrise, solar noon, and sunset times
- Observation date, location label, time zone, and day length
- Morning and evening **golden-hour** and **blue-hour** intervals
- Moon phase and illumination percentage
- A dark astronomical dashboard using **Vaadin Flow**, **Vaadin Icons**, and **Lumo** styling utilities
- Accessible navigation through the application's existing sidebar and toolbar
- Visible [SunriseSunset.io](https://sunrisesunset.io/) attribution

The dashboard uses live astronomical information retrieved from the API. The **Seattle, Washington** location label and latitude/longitude are configured in the view; the API provides the astronomical results and time zone. City and state are **not** reverse-geocoded from the API.

<h3 align="center">Existing Application Features</h3>

- **About:** existing application information
- **Name List:** existing name-management feature backed by PostgreSQL
- **Login:** existing authentication and route access controls

These features were kept in place rather than expanded for this assignment.

<h2 align="center">Technical Approach</h2>

- **Java 27** and **Spring Boot 4.1.1**
- **Vaadin 25.3.3** for the user interface
- **Spring `RestClient`** for HTTP requests to SunriseSunset.io
- **Jackson-mapped Java records** (`SunriseResponse`, `Results`, and nested `TimeInterval`) for JSON response data
- **PostgreSQL** for the existing Name List feature; sunrise/sunset results are not stored in the database
- **JUnit 5** and **MockRestServiceServer** for repeatable API service tests
- **JavaDoc** comments for the new API integration and view code

<h3 align="center">API Request</h3>

```text
GET https://api.sunrisesunset.io/json?lat=47.62061&lng=-122.34926
```

An API key is not required for this endpoint. The service validates latitude and longitude before sending the request, checks the response status and results, and converts REST client errors into meaningful application errors. The view displays feedback when the request fails.

<h2 align="center">Project Structure</h2>

The relevant source files are organized as follows (other original starter components remain in the project):

```text
module7/
├── src/
│   ├── main/
│   │   ├── frontend/
│   │   ├── java/com/snhu/mscs/cs600/
│   │   │   ├── aboutfeature/ui/             # Existing About view
│   │   │   ├── base/ui/                     # Shared layout, toolbar, security
│   │   │   ├── namesfeature/
│   │   │   │   ├── data/
│   │   │   │   │   ├── Name.java
│   │   │   │   │   ├── NameRepository.java
│   │   │   │   │   ├── NameService.java
│   │   │   │   │   ├── Results.java
│   │   │   │   │   ├── SunriseResponse.java
│   │   │   │   │   └── SunriseService.java
│   │   │   │   └── ui/
│   │   │   │       ├── NameView.java
│   │   │   │       └── SunriseView.java
│   │   │   └── Application.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/java/com/snhu/mscs/cs600/
│       ├── ApplicationTest.java
│       └── namesfeature/data/
│           └── SunriseServiceTest.java
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

`Application.java` is the Spring Boot entry point. `SunriseService` calls the external API; `SunriseResponse` and `Results` represent the JSON response; `SunriseView` displays the data using Vaadin components.

<h2 align="center">Running the Application</h2>

<h3 align="center">Prerequisites</h3>

- Java 27 and Maven (or the included Maven wrapper)
- A running PostgreSQL database configured for the existing Names feature
- Network access to `api.sunrisesunset.io` for live astronomical data
- The project's existing HTTPS configuration, including its local keystore

Review `src/main/resources/application.properties` and configure the PostgreSQL connection and HTTPS settings for your own environment. **Do not commit database passwords or keystore credentials to a public repository.**

From IntelliJ IDEA, run `Application.java`. Alternatively, on Windows PowerShell, run:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

With the project's current local HTTPS setup, open:

```text
https://localhost:8443/sunrise
```

Sign in with the application's existing credentials if prompted. A local self-signed certificate may produce a browser trust warning until it is trusted; this is separate from the API integration.

<h2 align="center">Testing and Verification</h2>

Run the full test suite:

```powershell
.\mvnw.cmd clean test
```

Or with Maven installed globally:

```bash
mvn clean test
```

<h3 align="center">API Service Tests</h3>

`SunriseServiceTest.java` uses **mocked HTTP responses** to verify the service without depending on live API availability or changing astronomical results.

| Test | Scenario |
|---|---|
| T01 | Successful API response |
| T02 | Correct sunrise, sunset, and solar-noon values |
| T03 | Invalid latitude and longitude |
| T04 | Unsuccessful API status |
| T05 | Empty or missing results |
| T06 | HTTP/service failure |
| T07 | Golden-hour and blue-hour interval mapping |
| T08 | Moon phase and illumination mapping |
| T09 | Date, day length, and time zone mapping |

**Last reported Maven run — November 7, 2026:** **10 tests run, 0 failures, 0 errors, 0 skipped** (9 API service tests plus 1 application context test); **BUILD SUCCESS**. Mocked fixture values are synthetic test data, not evidence of live astronomical observations.

<h3 align="center">Manual UI Checks</h3>

- Open `/sunrise` and verify the dashboard shows the current API response for the configured location.
- Temporarily supply out-of-range coordinates and verify that the view displays a meaningful error message while keeping the header/navigation accessible.
- Restore valid Seattle Space Needle coordinates after error testing.
- Compare the dashboard values with a live API response for the same coordinates and date.

The UI error-display check is **manual**; there is no claim of an automated Vaadin view test. Capture screenshots of the successful dashboard, the Maven test results, and the invalid-coordinate error for assignment evidence.

<h2 align="center">Building for Production</h2>

The starter project includes a Maven production profile and Dockerfile. If those configurations are retained, use:

```bash
./mvnw -Pproduction package
```

```bash
docker build -t module7:latest .
```

These production commands are provided for reference; the documented verification above is the development/test build, not a production deployment test.

<h2 align="center">Assignment Scope and AI Acknowledgment</h2>

The Module 7-2 rubric focuses on external system communication, API integration, error handling, testing, and verification. The existing Login and Names features were not redesigned because doing so was outside the requested integration work. A dedicated Sunrise & Sunset view was chosen instead of adding fields to the About view used in the optional lab example.

**AI acknowledgment:** ChatGPT assisted with the SunriseView page structure, Vaadin/Lumo layout and color-scheme choices, API integration explanations, error-handling guidance, JavaDoc documentation, and JUnit test development. The application and test results were reviewed and verified in the local development environment.

<h2 align="center">References</h2>

- [SunriseSunset.io API documentation](https://sunrisesunset.io/api/)
- [Vaadin documentation](https://vaadin.com/docs/latest)
- [Spring Framework REST clients](https://docs.spring.io/spring-framework/reference/integration/rest-clients.html)
