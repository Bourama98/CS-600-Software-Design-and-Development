<div align="center">

<h1 align="center">📊 Sales Guru+</h1>

<h3 align="center">Smarter Sales. Simpler Management.</h3>

**A secure, database-backed sales management application built with Java, Spring Boot, Vaadin, and PostgreSQL.**

**CS-600 · Software Design and Development · Southern New Hampshire University**

![Java](https://img.shields.io/badge/Java-27-ED8B00?style=flat-square) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F?style=flat-square) ![Vaadin](https://img.shields.io/badge/Vaadin-25-00B4F0?style=flat-square) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18.1-4169E1?style=flat-square) ![Tests](https://img.shields.io/badge/Tests-63%20passed-238636?style=flat-square)

</div>

---

<h2 align="center">Overview</h2>

**Sales Guru+** brings company records, sales representatives, product information, and invoices into one organized workspace. Its Vaadin interface offers read-only browsing and filtering of business data, while Spring Boot services handle validation, sales operations, and invoice calculations. PostgreSQL stores the business records, and a separate authentication database supports secure access.

Visitors can explore the **About** page without logging in. Authenticated users can access the **Companies**, **Items**, and **Invoices** views. The application also exposes a small REST API for retrieving company and representative data.

<h2 align="center">Features</h2>

| Area | What it provides |
| --- | --- |
| **About** | Public landing page introducing the application and its features |
| **Companies** | Searchable company list and representatives filtered by selected company |
| **Representatives** | Salutation, name, and direct-line contact information |
| **Items** | Read-only catalog with product descriptions, cost, and retail price |
| **Invoices** | Searchable invoices with customer, representative, and date information |
| **Invoice details** | Line items, quantities, discounts, unit prices, and calculated gross totals |
| **Security** | Public About/Login routes, protected business views, conditional sidebar, and logout |
| **REST API** | Version, companies, representatives, and representatives-by-company endpoints |

> **Scope:** The main Vaadin business views are intentionally read-only. Sales creation logic exists in the service layer, but additional editing controls have not been added to the interface.

<h2 align="center">Application Experience</h2>

- **Consistent layout:** A shared `MainLayout`, `ViewToolbar`, and sidebar provide navigation and a common visual structure.
- **Public entry point:** The About page is available at `/` without authentication.
- **Context-aware navigation:** Anonymous visitors see About and Login; authenticated users see About, Companies, Items, Invoices, and account/logout controls.
- **Responsive design:** The interface uses Vaadin 25 and the Aura theme, with reusable styling in `sales-guru-theme.css`.
- **Invoice transparency:** Gross totals are calculated from retail price × quantity. Discounts are displayed as stored values and are **not subtracted from gross totals**.

<h3 align="center">Screenshots</h3>

Add verified screenshots of the **About**, **Companies**, **Items**, **Invoices**, and **Login** views here before publishing. Keep the original screenshot filenames and use their actual repository-relative paths; no image paths are assumed in this README.

<h2 align="center">Technology Stack</h2>

| Layer | Technology |
| --- | --- |
| Language | Java 27 |
| Application framework | Spring Boot 4.1.1 |
| Web interface | Vaadin 25, Aura theme |
| Persistence | Spring Data JPA, Hibernate, JDBC (`JdbcTemplate`) |
| Databases | PostgreSQL 18.1 (business and authentication) |
| Authentication / authorization | Spring Security; database-backed users; HTTP Basic for protected REST endpoints |
| Database migrations | Flyway |
| Build | Maven |
| Testing | JUnit Jupiter, Mockito, Spring Boot Test, API/security tests |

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

<h3 align="center">Main components</h3>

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
        └── components/          # ViewToolbar, AppSidebar, invoice panels, etc.
```

The business domain uses scalar identifiers to link companies, representatives, invoices, items, and line items. Invoice records also contain an integer array of line-item IDs, consistent with the existing database schema.

<h2 align="center">Access and Security</h2>

| Resource | Anonymous visitor | Authenticated user |
| --- | :---: | :---: |
| About (`/`) | ✅ | ✅ |
| Login (`/login`) | ✅ | Not needed |
| Companies | 🔒 | ✅ |
| Items | 🔒 | ✅ |
| Invoices | 🔒 | ✅ |
| Protected REST endpoints | 🔒 | ✅ (with API authentication) |

- `MainLayout` and `AboutView` allow anonymous access; business views require authentication.
- The sidebar displays only the navigation and account actions appropriate to the current login state.
- Logging out returns the user to the public About page.
- Authentication is backed by a separate PostgreSQL database.
- REST endpoints under `/api/**` use the configured HTTP Basic security chain.

<h2 align="center">REST API</h2>

| Method | Endpoint | Access | Purpose |
| --- | --- | --- | --- |
| `GET` | `/api/v1/version` | Public | Returns `Version-1.0` |
| `GET` | `/api/v1/companies` | Authenticated | Lists companies |
| `GET` | `/api/v1/representatives` | Authenticated | Lists representatives |
| `GET` | `/api/v1/repsForCompany/{customer_number}` | Authenticated | Lists representatives for a company |

Protected endpoints can be verified in **Postman** using HTTP Basic authentication. Endpoint paths are case-sensitive; use the route names shown above.

<h2 align="center">Local Setup</h2>

<h3 align="center">Prerequisites</h3>

- **JDK 27** and **Maven** (or the included Maven wrapper, if present)
- **PostgreSQL 18** with the application's existing business schema and authentication schema
- Valid PostgreSQL credentials for both configured datasources

<h3 align="center">1. Configure database connections</h3>

Review `src/main/resources/application.properties` and its referenced environment variables. The application uses a **business datasource** and a **separate authentication datasource**. Set the variables required by your current configuration; do not commit credentials to the repository.

For example, if the business datasource references `${DB_USERNAME}` and `${DB_PASSWORD}`, those variables must exist in the terminal or run environment. Configure the authentication datasource using the **actual variable names** in `application.properties`.

> **Safety:** Normal application startup initializes Flyway. Verify the target database URLs and migration configuration before starting against any database containing important records.

<h3 align="center">2. Build and run</h3>

From the project root, use the commands supported by your local Maven installation:

```powershell
mvn clean package
mvn spring-boot:run
```

Open the application at the **URL and port configured in `application.properties`**. If HTTPS is enabled, use the configured `https://` address and certificate settings.

<h3 align="center">3. Optional demo records</h3>

An optional, profile-controlled demo-data loader can generate sample products and invoices using existing company–representative relationships. Enable the `demo-data` profile **only when you intentionally want to seed a disposable or development dataset**. Keep it disabled for normal use and automated tests.

The loader checks existing invoice data, so seeding behavior depends on the current database contents. Do not delete existing invoices merely to trigger sample generation.

<h2 align="center">Testing and Verification</h2>

Sales Guru+ includes automated tests for business rules, invoice calculations, validation, service interactions, and security/REST behavior.

- **JUnit 5 and Mockito** test business behavior with mock repository and JDBC responses; these tests do not establish real PostgreSQL persistence, native SQL correctness, or transaction rollback.
- **API/security tests** check public endpoints, protected HTTP Basic access, and controller behavior using mocked services and a test authentication setup.
- **Vaadin access-annotation checks** verify configured view access annotations; these are not a replacement for a browser login/logout or navigation test.
- **Existing Spring Boot context tests** start the application against configured databases and can initialize Flyway; they are not database-independent unit tests.
- **Manual verification** of the live API and browser navigation complements the automated suite.

<h3 align="center">Latest verified Maven results</h3>

| Metric | Result |
| --- | ---: |
| Tests executed | **63** |
| Failures | **0** |
| Errors | **0** |
| Skipped | **0** |
| Maven outcome | **BUILD SUCCESS** |

*Verified from the reported `mvn clean test` execution on November 22, 2026. These totals include the existing full-context tests; they should not be described as 63 isolated mock-only tests.*

<h3 align="center">Running tests</h3>

```powershell
# Full suite: starts Spring and may connect to both configured PostgreSQL databases
mvn clean test
```

For database-independent unit and mocked security/API tests, run the selected classes without the full-context tests:

```powershell
mvn "-Dtest=InvoiceTest,SalesOrderServiceTest,SalesOrderInvoiceCreationTest,InvoiceDetailsServiceTest,SalesGuruServiceTest,SecurityApiTest" test
```

**Before running the full suite:** Check both effective datasource URLs and credentials. The existing context tests access the configured business and authentication databases, and Flyway may apply pending migrations. Do not assume the full test suite is safe for production data.

<h2 align="center">Design Decisions and Maintainability</h2>

- **Read-only Vaadin views** keep the interface aligned with its intended browsing and reporting scope.
- **Shared UI components** reduce duplication while preserving a consistent experience across pages.
- **Service-layer logic** centralizes invoice creation, validation, and total calculations.
- **Repository and JDBC access** are separated from presentation concerns.
- **Public landing page plus authenticated business views** provides an accessible introduction without exposing protected records.
- **Mock-based tests** make core behavior fast to test without requiring a separate database, with explicit limits on what those tests establish.

<h2 align="center">Project Context</h2>

Sales Guru+ was developed for **CS-600: Software Design and Development**, part of the graduate Software Engineering program at **Southern New Hampshire University (SNHU)**. It demonstrates the application of modular design, domain modeling, data access, security, reuse, testing, and maintainability to a small sales management system.

---

<div align="center">

**Sales Guru+ · Smarter Sales. Simpler Management.**

</div>
