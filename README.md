# SpringShopJPA

Console application for managing an article and category catalog, built as a Spring Boot and Spring Data JPA exercise.

## Features

- Create, view, update and delete articles and categories.
- List articles by category or browse them page by page.
- Use `NEXT` and `PREV` to change pages, `PAGE 7` to show seven articles per page, and `EXIT` to go back to the main menu.

## Stack and structure

| Area | Source |
|---|---|
| Console menu | [ShopUI](src/main/java/fr/fms/ui/ShopUI.java) |
| Business logic | [ShopService](src/main/java/fr/fms/business/ShopService.java) |
| Persistence | [JPA repositories](src/main/java/fr/fms/dao/) and [entities](src/main/java/fr/fms/entities/) |
| Build | [Maven](pom.xml), Java 17 target and Spring Boot 2.5.3 |

## Run locally

1. Start a local MariaDB instance. The [application configuration](src/main/resources/application.properties) targets `localhost:3308` and the `stock` database.
2. Use a disposable local database and set your connection details through Spring's `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` environment variables as needed. Hibernate updates the schema on startup.
3. Build and run the JAR from the repository root to keep the console interactive:

```bash
bash ./mvnw -DskipTests package
java -jar target/SpringShopJpa-0.0.1-SNAPSHOT.jar
```

On Windows, use `.\mvnw.cmd -DskipTests package`, then run the same JAR. In IntelliJ IDEA, you can also run `fr.fms.SpringShopJpaApplication` directly.

The sample-data inserts in the application class are commented out. On a fresh database, start by adding a category and then an article from the menu.

## Tests

`ShopServiceTest` uses Mockito and does not require MariaDB.

```bash
bash ./mvnw -Dtest=ShopServiceTest test
```

On Windows, use `.\mvnw.cmd -Dtest=ShopServiceTest test`. The separate Spring context test uses the application's database configuration and is not part of this targeted command.
