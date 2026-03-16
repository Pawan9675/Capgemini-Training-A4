# Spring Boot Training API Assessment

## Problem Statement

Create a Spring Boot project with the following dependencies:

- Spring Web
- Hibernate
- Spring Data JPA
- Database Connector

Consider a database named **trainingdb** with a table **training** containing the following fields:

- trainingid (auto generated)
- topic
- startDate
- endDate
- trainername
- venue

Insert **minimum 6 rows** in the table such that:

- 2 trainings have finished
- 2 trainings are ongoing
- 2 trainings are upcoming

### API Requirements

1. **GET /trainings**

Return all **ongoing and upcoming trainings**.

2. **GET /trainings?name=spring**

Return trainings that are **ongoing or upcoming** and contain the word **spring** in the topic.

3. **GET /trainings/upcoming?name=spring**

Return only **upcoming trainings** containing the word **spring** in the topic.

---