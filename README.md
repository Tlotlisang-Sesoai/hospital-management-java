# Hospital Management — Data Layer (Java, JDBC, MySQL)

CRUD data-access layer for patient and doctor records using JDBC PreparedStatements.
Coursework: Systems Development (2025–2026), Boston City Campus.

## Status
- ✅ Data layer: insert / select / update / delete for patients & doctors (parameterized queries)
- ✅ Schema: patients, doctors, appointments (foreign-key linked) — see `sql/schema.sql`
- 🚧 Swing GUI: in progress (not included in this repository yet)

## Setup
1. Install MySQL 8+ and run `sql/schema.sql`.
2. Open `src/DatabaseManager.java` and set your MySQL password where indicated.
3. Add MySQL Connector/J to the project classpath (NetBeans: Project Properties → Libraries).