<div align="center">

<h1 align="center">Module 2 — Spring JPA and System Integration</h1>

**Assignments 2-1 and 2-2**

**CS-600 | Southern New Hampshire University**

</div>

<h2 align="center">Module Overview</h2>

Module 2 connected business-domain analysis with database-backed Java development.

<h2 align="center">Assignment 2-1 — Visualizing Business Strategy for Application Development</h2>

The work used a Business Model Canvas and Wardley Map for Margent Books, a used-book buyer and retailer.

The main application capabilities identified were customer management, inventory management, and sales management. The models showed how customer value depends on accurate book records, inventory availability, sales processing, and reliable data storage. The Wardley Map also identified future opportunities such as customer-facing inventory search and sales analysis without presenting those ideas as confirmed requirements.

<p align="center">
  <img src="./Diagrams/BusinessModelCanvas.png" alt="Margent Books Business Model Canvas" width="850">
</p>
<p align="center"><em>Figure 1. Business Model Canvas for Margent Books.</em></p>

<p align="center">
  <img src="./Diagrams/Margent-Books_Wardley-Map.png" alt="Margent Books Wardley Map" width="850">
</p>
<p align="center"><em>Figure 2. Wardley Map showing the Margent Books value chain.</em></p>

<h2 align="center">Assignment 2-2 — Integrating Spring JPA Into System Design</h2>

The Spring Boot application was connected to PostgreSQL using Spring Data JPA. The implementation separates the Book entity, repository, service, and API controller.

<p align="center">
  <img src="./2-2/DataBaseCreation.png" alt="PostgreSQL database creation" width="850">
</p>
<p align="center"><em>Figure 3. PostgreSQL setup for the Module 2 application.</em></p>

<p align="center">
  <img src="./2-2/ReadResult_Postman.png" alt="Postman book retrieval result" width="850">
</p>
<p align="center"><em>Figure 4. Book retrieval verified with Postman.</em></p>

<p align="center">
  <img src="./2-2/InsertResult_Postman.png" alt="Postman book insertion result" width="850">
</p>
<p align="center"><em>Figure 5. Successful book insertion returned by the API.</em></p>

<p align="center">
  <img src="./2-2/TestResult.png" alt="Maven test result" width="850">
</p>
<p align="center"><em>Figure 6. Maven test verification for the Module 2 application.</em></p>

Key troubleshooting work included identifying a missing `id` column in native SQL results and correcting sequence and JPA insertion behavior. JUnit and Mockito tests verify service behavior without writing test records into PostgreSQL.

<h2 align="center">Skills Demonstrated</h2>

- Domain-driven design
- Business Model Canvas and Wardley Mapping
- Spring Data JPA
- PostgreSQL
- REST controller and service separation
- Postman verification
- JUnit and Mockito testing
- Maven and development-environment troubleshooting

[Back to the CS-600 portfolio](../README.md)
