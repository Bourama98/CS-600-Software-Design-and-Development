<div align="center">

<h1 align="center">Module 5 — Framework-Based Web Interface</h1>

**Assignments 5-1 and 5-2**

**CS-600 | Southern New Hampshire University**

</div>

<h2 align="center">Assignment 5-1 — Mapping User Tasks to Application Architecture</h2>

The proposed customer-request system mapped customer and administrator goals to CRUD operations and task-based workflows. A three-layer architecture separated Vaadin presentation, Spring Boot application services, and Spring Data JPA persistence.

<p align="center">
  <img src="./Layered_Architecture_Diagram.drawio.png" alt="Three-layer application architecture" width="850">
</p>
<p align="center"><em>Figure 1. Presentation, application, and data layers.</em></p>

<h2 align="center">Assignment 5-2 — Implementing a Framework-Based Web Interface</h2>

The Module 5 Spring Boot application used Vaadin to present PostgreSQL-backed book records. A scrollable grid, create/update forms, and delete confirmation were integrated with Spring Data JPA and Spring Security.

<p align="center">
  <img src="./aboutView.png" alt="Vaadin About view" width="850">
</p>
<p align="center"><em>Figure 2. About view.</em></p>

<p align="center">
  <img src="./BookView.png" alt="Vaadin Books view" width="850">
</p>
<p align="center"><em>Figure 3. Vaadin books list.</em></p>

<p align="center">
  <img src="./LoginView.png" alt="Vaadin login view" width="850">
</p>
<p align="center"><em>Figure 4. Login view.</em></p>

Login, logout, CRUD operations, and missing or incorrect credentials were manually verified. No separate automated unit suite was created for this activity.

<h2 align="center">Skills Demonstrated</h2>

- Vaadin and Spring integration
- CRUD interface design
- Authentication and navigation
- Layered architecture
- PostgreSQL-backed UI data
- Manual UI verification
- Framework evaluation

<h2 align="center">Learning Outcomes</h2>

The work showed how a Java UI framework can reuse existing backend services, while also highlighting the navigation and styling effort required and the maintainability value of separating presentation, application, and persistence concerns.

[Back to the CS-600 portfolio](../README.md)
