# MultipleDb - Spring Boot with Two Databases (Oracle + MySQL)

A Spring Boot demo that connects one application to **two databases at the same time**:
`User` entities are stored in **Oracle** and `Product` entities in **MySQL**.
Each database has its own `DataSource`, `EntityManagerFactory` and `TransactionManager`, configured manually.

## What it demonstrates

- Configuring multiple datasources without relying on Spring Boot's single-datasource auto-configuration
- Separate `@EnableJpaRepositories` per database, scoped by repository package
- Marking one set of beans as `@Primary` (Oracle) so default injection points stay unambiguous
- Entity scanning per package (`Oracle.entity` vs `Mysql.entity`)
- Lombok builders for entities and an integration test that writes to both databases

## Tech Stack

| Component | Version |
|-----------|---------|
| Java | 17 |
| Spring Boot | 3.3.0 |
| Spring Data JPA / Hibernate | Hibernate ORM 6.5.2.Final |
| MySQL driver | `mysql-connector-j` (managed by Spring Boot) |
| Oracle driver | `ojdbc11` (managed by Spring Boot) |
| Lombok | managed by Spring Boot |
| Build | Maven (wrapper included) |

## Project Structure

```
src/main/java/com/lcwd/db/MultipleDb
├── MultipleDbApplication.java      # Spring Boot entry point
├── Mysql
│   ├── config/MySqlDbConfig.java   # MySQL DataSource, EntityManagerFactory, TransactionManager
│   ├── entity/Product.java         # table: products
│   └── repo/ProductRepo.java
└── Oracle
    ├── config/OracleDbConfig.java  # Oracle beans (marked @Primary)
    ├── entity/User.java            # table: users
    └── repo/UserRepo.java
src/main/resources/application.properties
src/test/java/.../MultipleDbApplicationTests.java   # saves a User and a Product
```

## Prerequisites

- JDK 17+
- MySQL running on `localhost:3306` with a database named `multipleDb`
- Oracle (e.g. Oracle XE) running on `localhost:1521`, SID `XE`, with a user/schema `AQUIBSYSTEM` (or your own)

Tables are created automatically (`hbm2ddl.auto=update`).

## Setup

Credentials are read from environment variables (see `application.properties`):

| Variable | Used for | Default |
|----------|----------|---------|
| `DB_USERNAME` | MySQL user | `root` |
| `DB_PASSWORD` | MySQL password | none (required) |
| `PRIMARY_DB_USERNAME` | Oracle user | `AQUIBSYSTEM` |
| `PRIMARY_DB_PASSWORD` | Oracle password | none (required) |

PowerShell:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your_mysql_password"
$env:PRIMARY_DB_USERNAME = "AQUIBSYSTEM"
$env:PRIMARY_DB_PASSWORD = "your_oracle_password"
```

bash:

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
export PRIMARY_DB_USERNAME=AQUIBSYSTEM
export PRIMARY_DB_PASSWORD=your_oracle_password
```

If you use your own Oracle schema, also update `primary.jpa.properties.hibernate.default_schema` in `application.properties`.

## Run

```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

The app starts on port **8383**. It has no REST controllers; to see both databases in action run the integration test:

```bash
./mvnw test
```

The test inserts one `User` into Oracle and one `Product` into MySQL.

## Notes

- The `spring.datasource.*` keys feed the MySQL config and the custom `primary.datasource.*` keys feed the Oracle config; both are read through Spring's `Environment`.
- Hibernate dialect, `show_sql` and `hbm2ddl.auto` are set in Java code inside each config class.
- `mvnw` downloads Maven on first run; a locally installed `mvn` works too.
