<div align="center">

<h1 align="center">Module 6 — Feature Expansion and Integration Testing</h1>

**Assignments 6-1 and 6-2**

**CS-600 | Southern New Hampshire University**

</div>

<h2 align="center">Assignment 6-1 — Feature Expansion Planning</h2>

The work defined a feature roadmap for Video Game Guru covering machine requirements, game ratings, and enhanced sales analysis.

<p align="center">
  <img src="./VideoGameGuru_Diagram.drawio.png" alt="Video Game Guru feature roadmap" width="850">
</p>
<p align="center"><em>Figure 1. Proposed feature roadmap.</em></p>

Requirements included testable display, filtering, sorting, missing-data, and validation behavior. An incremental Agile sequence was recommended so that each feature could be reviewed before the next one.

<h2 align="center">Assignment 6-2 — Feature Implementation and Integration Testing</h2>

The contact application was extended with automatic email generation in `{firstname}.{lastname}@example.com` format.

<p align="center">
  <img src="./EmptyEmailColumn.png" alt="Vaadin name list before email generation" width="850">
</p>
<p align="center"><em>Figure 2. Existing records before email generation.</em></p>

<p align="center">
  <img src="./PopulatedEmailColumn.png" alt="Vaadin name list after email generation" width="850">
</p>
<p align="center"><em>Figure 3. Vaadin name list after email addresses were generated.</em></p>

<p align="center">
  <img src="./PopulatedEmailColumn_Powershell.png" alt="PostgreSQL email values" width="850">
</p>
<p align="center"><em>Figure 4. Generated email values verified in PostgreSQL.</em></p>

<p align="center">
  <img src="./NVM_test_result.png" alt="Maven test result" width="850">
</p>
<p align="center"><em>Figure 5. Maven reported 16 tests with no failures or errors.</em></p>

The final Maven execution included 15 feature tests plus one application startup test. The implementation preserved existing email values, handled incomplete contacts, backfilled missing values, and retained unauthenticated-route protection.

<h2 align="center">Skills Demonstrated</h2>

- Feature-roadmap planning
- JPA persistence lifecycle
- Vaadin interface enhancement
- PostgreSQL verification
- JUnit and Mockito
- Spring integration testing
- Security regression testing
- Data-type troubleshooting

[Back to the CS-600 portfolio](../README.md)
