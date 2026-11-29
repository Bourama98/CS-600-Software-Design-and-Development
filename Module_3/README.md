<div align="center">

<h1 align="center">Module 3 — Domains, Security, and Testing</h1>

**Assignments 3-1 and 3-2**

**CS-600 | Southern New Hampshire University**

</div>

<h2 align="center">Assignment 3-1 — Connecting Domains and Methodologies</h2>

This short paper analyzed a proposed digital-mirror application for a closet-design firm. Domain storytelling clarified the customer, designer, mirror, camera permission, outfit analysis, and result-review workflow.

<p align="center">
  <img src="./DomainStory_Diagram_Final.png" alt="Digital mirror domain story" width="850">
</p>
<p align="center"><em>Figure 1. Proposed digital-mirror domain story.</em></p>

<p align="center">
  <img src="./Digital Mirror Workflow Diagram.png" alt="Digital mirror workflow" width="850">
</p>
<p align="center"><em>Figure 2. Actor and workflow diagram.</em></p>

Agile was recommended over Waterfall or Spiral because customer and designer feedback was needed to clarify matching, privacy, accuracy, and camera behavior.

<h2 align="center">Assignment 3-2 — Reflection on Integrating Security Frameworks</h2>

The Spring Boot rare-books application was enhanced with HTTP Basic authentication, BCrypt password encoding, in-memory development credentials through environment variables, a public version endpoint, protected book endpoints, and a stateless session policy.

The local HTTPS configuration used port 8443 and a self-signed certificate. A global exception handler produced clear HTTP 400 responses for invalid book fields.

Verified manual checks included HTTP 401 for unauthenticated requests and HTTP 400 responses for missing or invalid fields. The reported automated run passed 11 tests: ten service tests and one application-context test.

<h2 align="center">Skills Demonstrated</h2>

- Domain storytelling
- Development-methodology analysis
- Spring Security
- Authentication and authorization
- HTTPS configuration
- Input validation
- Exception handling
- JUnit and Mockito testing
- Postman and browser verification

<h2 align="center">Learning Outcomes</h2>

The activity demonstrated that securing an application requires authentication, transport security, authorization, validation, useful errors, and repeatable testing to work together.

[Back to the CS-600 portfolio](../README.md)
