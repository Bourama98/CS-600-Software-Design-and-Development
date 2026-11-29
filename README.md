<div align="center">

<h1 align="center">CS-600 | Software Design and Development</h1>

<h2 align="center">Graduate Software Engineering Portfolio</h2>

**Southern New Hampshire University**

**Bourama Mangara**

</div>

This portfolio presents my completed work in CS-600, from requirements analysis and domain modeling through Java, Spring Boot, Vaadin, PostgreSQL, security, testing, API integration, software sustainability, and responsible AI-assisted development.

<p align="center">
  <img src="https://img.shields.io/badge/Java-27-ED8B00?logo=openjdk&logoColor=white" alt="Java 27">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot 4.1.1">
  <img src="https://img.shields.io/badge/Vaadin-25.3.3-00B4F0?logo=vaadin&logoColor=white" alt="Vaadin 25.3.3">
  <img src="https://img.shields.io/badge/PostgreSQL-316192?logo=postgresql&logoColor=white" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Spring%20Security-6DB33F?logo=springsecurity&logoColor=white" alt="Spring Security">
</p>

<p align="center">
  <img src="./Module_9/Companies_Sales%20Guru+Companies-Dashboard.png"
       alt="Sales Guru+ Companies dashboard"
       width="850">
</p>
<p align="center"><em>Sales Guru+ company and representative management interface.</em></p>

<div align="center">

<h3 align="center">Live Application</h3>

[![Open Sales Guru+](https://img.shields.io/badge/Open-Live%20Application-2563EB?style=for-the-badge)](https://salesguru.cour2web.com/)

</div>

---

<h2 align="center">Course Overview</h2>

CS-600 combined software engineering principles with practical application development. Major learning areas included domain-driven design, object-oriented and layered architecture, database integration, application security, exception handling, unit and integration testing, requirements traceability, software life cycles, maintainability and sustainability, external API integration, deployment, troubleshooting, and responsible use of AI-assisted development.

<h2 align="center">Featured Project — Sales Guru+</h2>

**Sales Guru+** is the course's flagship project. It extends the ACME Sales Resources application with company and representative management, an item catalog, invoice records, line-item processing, and gross-total calculations.

| Verified area | Implementation |
|---|---|
| Language and framework | Java 27, Spring Boot 4.1.1 |
| User interface | Vaadin 25.3.3 |
| Persistence | PostgreSQL; Spring Data JPA and JDBC access |
| Authentication | Separate PostgreSQL authentication database |
| Security | Spring Security, route protection, HTTP Basic REST access |
| Database migration | Flyway business-database migrations |
| API integration | Protected REST endpoints for company and representative data |
| Testing | JUnit 5 and Mockito, mocked API/security tests, full-context integration tests, and manual browser checks |
| Deployment | HTTPS and a live deployed application |

The UI intentionally remains read-only for the delivered scope: About, Companies, Items, and Invoices are available to authorized users, while invoice creation and controlled record setup are implemented in the service layer. This scope is preserved intentionally rather than expanded with an accounting workflow that was not required.

- [Open the live application](https://salesguru.cour2web.com/)
- [Read the Sales Guru+ project documentation](./Module_9/salesguru/README.md)

---

<h2 align="center">Technology Stack</h2>

| Category | Technologies |
|---|---|
| Programming languages | Java 27 |
| Frameworks | Spring Boot 4.1.1, Spring Web, Spring Data JPA, Spring Security, Vaadin 25.3.3 |
| Database technologies | PostgreSQL 42.7.x drivers, Flyway |
| Security | Spring Security, HTTP Basic, HTTPS/TLS, BCrypt password hashing |
| Software testing | JUnit 5, Mockito, Spring test support, MockRestServiceServer |
| Development tools | Maven wrapper, IntelliJ IDEA, VS Code, Postman, DBeaver |
| Deployment technologies | Spring Boot executable JAR, HTTPS, Vaadin production frontend build |

<h2 align="center">Featured Project Showcase</h2>

<h3 align="center">Module 1 — Principles of Effective Software Design</h3>

Documented functional and nonfunctional requirements, measurable quality targets, role-based access, and an incremental Agile recommendation.

**Skills:** requirements analysis, quality attributes, scope, stakeholder communication

[View Module 1](./Module_1/README.md)

<h3 align="center">Module 2 — Spring JPA and System Integration</h3>

<p align="center">
  <img src="./Module_2/Diagrams/BusinessModelCanvas.png" alt="Margent Books Business Model Canvas" width="850">
</p>

Connected domain analysis with Spring Data JPA and PostgreSQL. The practical activity verified book retrieval and insertion using REST and Postman.

**Skills:** DDD strategy, JPA, PostgreSQL, native SQL, Maven testing

[View Module 2](./Module_2/README.md)

<h3 align="center">Module 3 — Application Security and Testing</h3>

<p align="center">
  <img src="./Module_3/DomainStory_Diagram_Final.png" alt="Digital mirror domain story" width="850">
</p>

Clarified a digital-mirror workflow, added Spring Security and HTTPS, and documented authentication and invalid-input testing.

**Skills:** domain storytelling, authentication, transport security, exception handling

[View Module 3](./Module_3/README.md)

<h3 align="center">Module 4 — Efficient Data Models and Life Cycles</h3>

<p align="center">
  <img src="./Module_4/DataModelDiagram.drawio3.png" alt="ACME Materials data model" width="850">
</p>

Designed a normalized relational model for customers, addresses, contacts, products, orders, and order details; analyzed an Agile life cycle for sustainable development.

**Skills:** entity relationships, normalization, life-cycle analysis, maintainability

[View Module 4](./Module_4/README.md)

<h3 align="center">Module 5 — Framework-Based Web Interface</h3>

<p align="center">
  <img src="./Module_5/aboutView.png" alt="Vaadin About view" width="850">
</p>

Implemented a Vaadin interface with Spring Security and PostgreSQL-backed CRUD views.

**Skills:** layered architecture, framework integration, CRUD, manual UI verification

[View Module 5](./Module_5/README.md)

<h3 align="center">Module 6 — Feature Implementation and Integration Testing</h3>

<p align="center">
  <img src="./Module_6/PopulatedEmailColumn.png" alt="Vaadin contact list with generated email addresses" width="850">
</p>

Expanded a contact application with generated email addresses and 15 feature tests plus application startup verification.

**Skills:** feature planning, JPA lifecycle behavior, integration testing, data-type troubleshooting

[View Module 6](./Module_6/README.md)

<h3 align="center">Module 7 — API Integration and Testing</h3>

<p align="center">
  <img src="./Module_7/SunriseSunsetDashboard.png" alt="Sunrise and Sunset API dashboard" width="850">
</p>

Integrated SunriseSunset.io with Spring RestClient and tested successful responses, invalid coordinates, and service failures.

**Skills:** REST integration, adapter design, JSON mapping, mocked HTTP testing

[View Module 7](./Module_7/README.md)

<h3 align="center">Module 8 — Traceability and Software Sustainability</h3>

<p align="center">
  <img src="./Module_8/ApplicationRoadMap_RTM.png" alt="Application roadmap and requirements traceability matrix" width="850">
</p>

Mapped roadmap requirements to planned verification activities and proposed service, availability, performance, and recovery targets.

**Skills:** RTM, nonfunctional requirements, sustainability planning, SLA metrics

[View Module 8](./Module_8/README.md)

<h3 align="center">Module 9 — Sales Guru+ Final Project</h3>

<p align="center">
  <img src="./Module_9/Invoices_Sales Guru+Companies-Dashboard.png" alt="Sales Guru+ invoices view" width="850">
</p>

Delivered the final Spring Boot and Vaadin sales-information application with PostgreSQL persistence, separate authentication, protected routes, REST APIs, migrations, and automated testing.

**Skills:** full-stack Java, database integration, security, deployment, troubleshooting

[View Module 9](./Module_9/README.md)

<h3 align="center">Module 10 — AI and the Future of Software Development</h3>

No standalone project artifact or image was produced for this academic analysis.

Evaluated AI-assisted coding and testing using Sales Guru+ as a practical context, emphasizing human review, privacy, security, maintainability, and measured value.

**Skills:** responsible AI use, professional judgment, test review, software sustainability

[View Module 10](./Module_10/README.md)

---

<h2 align="center">Course Modules</h2>

| Module | Focus Area | Key Deliverables | Documentation |
|---|---|---|---|
| 1 | Effective software design | Requirements, quality attributes, scope, Agile recommendation | [Module 1](./Module_1/README.md) |
| 2 | Spring JPA and system integration | Business strategy models, PostgreSQL/JPA application, REST and test evidence | [Module 2](./Module_2/README.md) |
| 3 | Domains, security, and testing | Domain story, Spring Security, HTTPS, exception handling | [Module 3](./Module_3/README.md) |
| 4 | Data models and life cycles | Relational data model, Agile sustainability analysis | [Module 4](./Module_4/README.md) |
| 5 | Vaadin interface development | Vaadin CRUD UI, authentication, layered architecture | [Module 5](./Module_5/README.md) |
| 6 | Feature expansion and integration testing | Roadmap, email-generation feature, unit and integration tests | [Module 6](./Module_6/README.md) |
| 7 | External API integration | SunriseSunset.io API design and testing | [Module 7](./Module_7/README.md) |
| 8 | Traceability and sustainability | RTM, service targets, test-plan linkages | [Module 8](./Module_8/README.md) |
| 9 | Sales Guru+ final project | Enhanced sales application, deployment, 63-test verification evidence | [Module 9](./Module_9/README.md) |
| 10 | AI-assisted software development | Benefits, risks, professional practice, and sustainability | [Module 10](./Module_10/README.md) |

<h2 align="center">Software Engineering Skills</h2>

- Domain-driven design and domain storytelling
- Object-oriented design and layered architecture
- Software development life cycles and incremental delivery
- Database design, persistence, migrations, and troubleshooting
- REST API integration and external-system boundaries
- Authentication, authorization, HTTPS, and input validation
- Unit, mocked, integration, security, API, and manual testing
- Requirements traceability and verification planning
- Software maintainability and sustainability
- Deployment, configuration, and production troubleshooting
- Responsible and review-focused AI-assisted development

<h2 align="center">Learning Outcomes</h2>

The course strengthened my ability to turn business needs into testable requirements, connect domain concepts to software architecture, implement Java applications with database and security integration, and verify behavior across multiple layers. It also reinforced the importance of preserving scope, recording assumptions, measuring risks and quality attributes, documenting decisions, and keeping a working system maintainable after delivery.

<h2 align="center">About the Author</h2>

**Bourama Mangara**

- B.S. in Software Engineering
- M.S. in Software Engineering — In progress
- Southern New Hampshire University

---

<div align="center">
<strong>CS-600 | Software Design and Development</strong><br>
Southern New Hampshire University
</div>
