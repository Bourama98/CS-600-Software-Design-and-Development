<div align="center">

<h1 align="center">📊 Sales Guru+</h1>

<h2 align="center">Smarter Sales. Simpler Management.</h2>

**A secure, database-backed sales management application built with Java, Spring Boot, Vaadin, and PostgreSQL.**

**CS-600 | Software Design and Development | Southern New Hampshire University**

</div>

<p align="center">
  <img src="https://img.shields.io/badge/Java-27-ED8B00?style=flat-square" alt="Java 27">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F?style=flat-square" alt="Spring Boot 4.1.1">
  <img src="https://img.shields.io/badge/Vaadin-25.3.3-00B4F0?style=flat-square" alt="Vaadin 25.3.3">
  <img src="https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/Tests-63%20passed-238636?style=flat-square" alt="63 tests passed">
</p>

<p align="center">
  <a href="https://salesguru.cour2web.com/">
    <img src="https://img.shields.io/badge/Live%20Application-Sales%20Guru%2B-2563EB?style=for-the-badge&logo=googlechrome&logoColor=white"
         alt="Open Sales Guru+">
  </a>
</p>

---

<h2 align="center">Overview</h2>

**Sales Guru+** brings company records, sales representatives, product information, and invoices into one organized workspace. Its Vaadin interface provides read-only browsing and filtering of business data, while Spring Boot services handle validation, sales operations, and invoice calculations. PostgreSQL stores the business records, and a separate authentication database supports secure access.

Visitors can explore the **About** page without logging in. Authenticated users can access the **Companies**, **Items**, and **Invoices** views. The application also exposes a small REST API for retrieving company and representative data.

<p align="center">
  <img src="./About_Sales%20Guru+Companies-Dashboard.png"
       alt="Sales Guru+ public About view"
       width="850">
</p>
<p align="center"><em>Figure 1. Sales Guru+ public About view and live application navigation.</em></p>

<h2 align="center">Project Highlights</h2>

- Full-stack Java development with Java 27 and Spring Boot 4.1.1.
- Domain-driven and layered software design.
- Separate PostgreSQL business and authentication databases.
- Spring Security authentication and authorization.
- Flyway database migrations.
- Invoice and line-item processing with service-layer gross-total calculations.
- REST API endpoints for application version, companies, and representatives.
- Reusable Vaadin UI components and the Aura theme.
- Automated and manual software testing.
- HTTPS deployment.

<h2 align="center">Features</h2>

| Area | What it provides |
|---|---|
| **About** | Public landing page introducing the application |
| **Companies** | Searchable company list and representatives filtered by selected company |
| **Representatives** | Salutation, name, and direct-line contact information |
| **Items** | Read-only catalog with descriptions, cost, and retail price |
| **Invoices** | Searchable invoices with customer, representative, and date information |
| **Invoice details** | Line items, quantities, discounts, unit prices, and calculated gross totals |
| **Security** | Public About/Login routes, protected business views, conditional sidebar, and logout |
| **REST API** | Version, companies, representatives, and representatives-by-company endpoints |

> **Scope:** The main Vaadin business views are intentionally read-only. Sales creation logic exists in the service layer, but editing controls have not been added to the interface.

<h2 align="center">Application Experience</h2>

- **Consistent layout:** A shared `MainLayout`, `ViewToolbar`, and sidebar provide navigation and a common visual structure.
- **Public entry point:** The About page is available at `/` without authentication.
- **Context-aware navigation:** Anonymous visitors see About and Login; authenticated users see About, Companies, Items, Invoices, and account/logout controls.
- **Reusable interface:** The application uses Vaadin 25.3.3 and the Aura theme.
- **Invoice transparency:** Gross totals are calculated from retail price multiplied by quantity. Discounts are displayed as stored values and are not subtracted from gross totals.

<h3 align="center">Companies</h3>

<p align="center">
  <img src="./Companies_Sales%20Guru+Companies-Dashboard.png"
       alt="Sales Guru+ Companies view showing company and representative information"
       width="850">
</p>
<p align="center"><em>Figure 2. Companies view with company and representative information.</em></p>

<h3 align="center">Items</h3>

<p align="center">
  <img src="./Items_Sales%20Guru+Companies-Dashboard.png"
       alt="Sales Guru+ Items view showing the product catalog"
       width="850">
</p>
<p align="center"><em>Figure 3. Items view displaying the product catalog.</em></p>

<h3 align="center">Invoices</h3>

<p align="center">
  <img src="./Invoices_Sales%20Guru+Companies-Dashboard.png"
       alt="Sales Guru+ Invoices view showing invoice and line-item details"
       width="850">
</p>
<p align="center"><em>Figure 4. Invoices view showing invoice header, line items, and calculated totals.</em></p>

<h2 align="center">Technology Stack</h2>

| Layer | Technology |
|---|---|
| Language | Java 27 |
| Application framework | Spring Boot 4.1.1 |
| Web interface | Vaadin 25.3.3, Aura theme |
| Persistence | Spring Data JPA, Hibernate, JDBC (`JdbcTemplate`) |
| Databases | PostgreSQL business and authentication databases |
| Authentication / authorization | Spring Security, database-backed users, HTTP Basic for protected REST endpoints |
| Database migrations | Flyway |
| Build | Maven |
| Testing | JUnit Jupiter, Mockito, Spring Boot Test, API/security tests |
| Deployment | HTTPS, Dockerfile, live application deployment |

<h2 align="center">Architecture</h2>

The project separates the user interface, application services, domain model, and persistence/security infrastructure.

```mermaid
flowchart TD
    V[Vaadin Views and Shared Layout] --> S[Application Services]
    A[REST API Controller] --> S
    S --> R[Spring Data Repositories / JDBC]
    R --> B[(PostgreSQL Business Database)]
    SEC[Spring Security and UserDetailsService] --> AUTH[(PostgreSQL Authentication Database)]
    V -. route access .-> SEC
    A -. HTTP Basic .-> SEC
```

<h3 align="center">Draw.io System Architecture</h3>

<p align="center">
  <img src="./SalesGuruSystemArchitecture.drawio.png"
       alt="Sales Guru+ logical system architecture diagram"
       width="850">
</p>
<p align="center"><em>Figure 5. Logical system architecture for Sales Guru+.</em></p>

<h3 align="center">Database Architecture</h3>

<p align="center">
  <img src="./SalesGuruInit_tables-1.png"
       alt="Sales Guru+ initial PostgreSQL database tables"
       width="850">
</p>
<p align="center"><em>Figure 6. Initial Sales Guru+ business-database table view.</em></p>

<h3 align="center">Main Components</h3>

```text
src/main/java/com/snhu/mscs/cs600/salesguru/
├── application/                 # Sales services and optional demo-data loader
├── domain/                      # Company, Representative, Item, Invoice, LineItem
├── infrastructure/
│   ├── persistence/             # Business repositories
│   └── security/                # Authentication and access configuration
└── web/
    ├── APIController.java       # REST endpoints
    └── view/
        ├── AboutView.java
        ├── LoginView.java
        ├── CompaniesView.java
        ├── ItemsView.java
        ├── InvoicesView.java
        ├── MainLayout.java
        └── components/          # Toolbar, sidebar, invoice panels, totals
```

The business domain uses scalar identifiers to link companies, representatives, invoices, items, and line items. Invoice records contain line-item IDs consistent with the existing database schema.

<h2 align="center">Deployment Architecture</h2>

The workspace-supported deployment configuration uses a Spring Boot executable JAR packaged in a Docker container:

- **Docker:** the project includes a Dockerfile based on Eclipse Temurin 27 JRE and exposes port 8443.
- **HTTPS:** `application.properties` enables a TLS keystore on port 8443.
- **Live deployment:** the application is available at `https://salesguru.cour2web.com/`.

The available workspace documentation does not verify Ubuntu Server, Proxmox, Portainer, or Cloudflare Tunnel configuration. Those technologies are therefore not claimed as verified deployment details here.

<h2 align="center">Access and Security</h2>

| Resource | Anonymous visitor | Authenticated user |
|---|:---:|:---:|
| About (`/`) | ✅ | ✅ |
| Login (`/login`) | ✅ | Not needed |
| Companies | 🔒 | ✅ |
| Items | 🔒 | ✅ |
| Invoices | 🔒 | ✅ |
| Protected REST endpoints | 🔒 | ✅ (HTTP Basic) |

- `MainLayout` and `AboutView` allow anonymous access; business views require authentication.
- The sidebar displays navigation and account actions appropriate to the current login state.
- Logging out returns the user to the public About page.
- Authentication is backed by a separate PostgreSQL database.
- REST endpoints under `/api/**` use HTTP Basic authentication except for the public version endpoint.

<p align="center">
  <img src="./LoggedOut_Sales%20Guru+Companies-Dashboard.png"
       alt="Sales Guru+ logged-out and login state"
       width="850">
</p>
<p align="center"><em>Figure 7. Logged-out state showing the public About and Login navigation.</em></p>

<h2 align="center">REST API</h2>

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| `GET` | `/api/v1/version` | Public | Returns `Version-1.0` |
| `GET` | `/api/v1/companies` | Authenticated | Lists companies |
| `GET` | `/api/v1/representatives` | Authenticated | Lists representatives |
| `GET` | `/api/v1/repsForCompany/{customer_number}` | Authenticated | Lists representatives for a company |

Protected endpoints can be verified with HTTP Basic authentication. Endpoint paths are case-sensitive.

<h2 align="center">Assignment Requirements and Implementation</h2>

| Requirement | Implementation | Verification |
|---|---|---|
| Unique company customer number | Company model and existing PostgreSQL schema define customer identifiers | Schema and application model review |
| Unique representative ID for a company | Representative model uses a representative identifier and company relationship | Existing database and representative view review |
| Link representatives to one company | `customer_number` links a representative to a company; the by-company REST endpoint filters by it | Manual company selection and REST endpoint implementation |
| Restrict access to authenticated users | Spring Security protects business views and `/api/**` except `/api/v1/version` | Security configuration and manual login/logout checks |
| Encrypt data in transit | HTTPS is configured on port 8443 with a TLS keystore | Live HTTPS application and workspace configuration |
| Display representatives for a given company | Companies view filters representatives; `/api/v1/repsForCompany/{customer_number}` exposes the data | Manual UI and API verification |
| Display all companies | Companies view and `/api/v1/companies` list company records | Manual UI and API verification |
| Store invoices in PostgreSQL | Invoice entities, repositories, and existing database records support invoice persistence | Database and invoice service review |
| Store items for sale | Item entities and repositories provide the product catalog | Items UI and repository/service review |
| Aggregate invoice line items | `InvoiceDetailsService` and invoice components assemble line items and totals | JUnit and Mockito tests |
| Use an external authentication database | Separate `salesguru_auth` datasource and database-backed `UserDetailsService` | Auth datasource configuration and manual login review |
| Visualize lists through a graphical interface | Vaadin displays companies, representatives, items, and invoices | Manual browser screenshots |

<h2 align="center">Local Setup</h2>

<h3 align="center">Prerequisites</h3>

- JDK 27 and Maven or the included Maven wrapper.
- PostgreSQL with the existing business and authentication schemas.
- Valid PostgreSQL credentials for both configured datasources.
- A valid TLS keystore for HTTPS local execution.

<h3 align="center">Configure Database Connections</h3>

Review `src/main/resources/application.properties` and set the required environment variables. The application uses a business datasource and a separate authentication datasource. Do not commit credentials or keystore passwords.

```powershell
$env:DB_USERNAME = "<database-user>"
$env:DB_PASSWORD = "<database-password>"
$env:SSL_KEYSTORE_PASSWORD = "<keystore-password>"
```

<h3 align="center">Build and Run</h3>

```powershell
mvn clean package
mvn spring-boot:run
```

Open the application at the URL and port configured in `application.properties`. Use HTTPS with trusted certificate settings when running the local TLS configuration.

<h3 align="center">Optional Demo Data</h3>

The application includes profile-controlled demo-data loaders. Enable demo data only in a disposable development database and keep it disabled for normal use and automated tests. Do not delete existing records merely to trigger sample generation.

<h2 align="center">Testing and Verification</h2>

Sales Guru+ includes automated tests for business rules, invoice calculations, validation, service interactions, and security/REST behavior.

- **Unit testing:** JUnit 5 verifies domain and service behavior.
- **Mockito-based testing:** mocked repository and JDBC responses test interactions without PostgreSQL.
- **API and security testing:** public endpoints, protected HTTP Basic access, and controller behavior are tested with mocks and an in-memory test setup.
- **Full-context integration testing:** Spring Boot tests start against the configured databases and can initialize Flyway.
- **Manual Postman testing:** API routes were checked separately.
- **Manual browser verification:** About, Companies, Items, Invoices, login, logout, and navigation states were checked in the interface.

<h3 align="center">Latest Verified Maven Results</h3>

| Metric | Result |
|---|---:|
| Tests executed | **63** |
| Failures | **0** |
| Errors | **0** |
| Skipped | **0** |
| Maven outcome | **BUILD SUCCESS** |

*Verified from the Maven `clean test` execution on November 22, 2026. The suite contains unit, mocked, API/security, and full-context integration tests; it is not 63 isolated mock-only tests.*

<p align="center">
  <img src="./MVN-TestResult.png"
       alt="Sales Guru+ Maven test result showing BUILD SUCCESS"
       width="850">
</p>
<p align="center"><em>Figure 8. Maven verification: 63 tests executed, zero failures, zero errors, zero skipped, and BUILD SUCCESS.</em></p>

<h3 align="center">Running Tests Safely</h3>

```powershell
# Full suite; may connect to both configured PostgreSQL databases
mvn clean test
```

Before running the full suite, verify both datasource URLs and confirm that the databases are safe for test startup and Flyway migrations. Do not run tests against a live or production database.

<h2 align="center">Design Decisions and Maintainability</h2>

- **Read-only Vaadin views** keep the interface aligned with its intended browsing and reporting scope.
- **Shared UI components** reduce duplication and preserve a consistent experience.
- **Service-layer logic** centralizes invoice creation, validation, and gross-total calculations.
- **Repository and JDBC access** remain separated from presentation concerns.
- **Public landing page plus authenticated business views** provides accessible introduction without exposing protected records.
- **Mock-based tests** provide fast feedback with explicit limits on database and transaction coverage.
- **Maintained scope** avoids unrequired accounting features such as taxes, approvals, net totals, or interactive invoice editing.

<h2 align="center">Project Context</h2>

Sales Guru+ was developed for **CS-600: Software Design and Development**, part of the graduate Software Engineering program at **Southern New Hampshire University (SNHU)**. It demonstrates modular design, domain modeling, data access, security, reusable interface components, testing, deployment, and maintainability.

---

<div align="center">

[![Open Live Application](https://img.shields.io/badge/Open-Live%20Application-2563EB?style=for-the-badge)](https://salesguru.cour2web.com/)

[Project README](./salesguru/README.md)

[Back to the CS-600 Portfolio](../README.md)

**Sales Guru+ · Smarter Sales. Simpler Management.**

</div>
