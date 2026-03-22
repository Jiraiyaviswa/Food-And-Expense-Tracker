# Read Me First
This project is organized using a valid Java package structure: `com.myproject.foodandexpensetracker`.

## Running the application (local development)
1. Install JDK 17+ and ensure `java` and `javac` are on your PATH.
2. From the project root, run:

```sh
./mvnw spring-boot:run
```

3. The app listens on `http://localhost:8080` by default.

## Calling the API from Postman
### Create a record
POST http://localhost:8080/records

Body (JSON):

```json
{
  "date": "2026-03-15",
  "type": "food",
  "description": "Lunch",
  "amount": 12.5,
  "calories": 600
}
```

### Get records by date
GET http://localhost:8080/records/2026-03-15

### Update a record
PUT http://localhost:8080/records/{id}

### Delete a record
DELETE http://localhost:8080/records/{id}

# Notes
* The project is configured to use **MySQL by default**. Update `spring.datasource.*` properties in `src/main/resources/application.properties` to match your MySQL credentials.
* If you want to use an in-memory H2 database instead (for local fast tests), run with `-Dspring.profiles.active=h2` and add an `application-h2.properties` profile.

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.0.3/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.0.3/maven-plugin/build-image.html)
* [Spring Web](https://docs.spring.io/spring-boot/4.0.3/reference/web/servlet.html)
* [Spring Data JPA](https://docs.spring.io/spring-boot/4.0.3/reference/data/sql.html#data.sql.jpa-and-spring-data)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Accessing data with MySQL](https://spring.io/guides/gs/accessing-data-mysql/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

