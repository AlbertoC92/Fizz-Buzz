# Fizz-Buzz

This project uses [Gradle](https://gradle.org/).
To build and run the application, use the *Gradle* tool window by clicking the Gradle icon in the right-hand toolbar,
or run it directly from the terminal:

* Run `./gradlew run` to build and run the application.
* Run `./gradlew build` to only build the application.
* Run `./gradlew check` to run all checks, including tests.
* Run `./gradlew clean` to clean all build outputs.

Note the usage of the Gradle Wrapper (`./gradlew`).
This is the suggested way to use Gradle in production projects.

[Learn more about the Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html).

[Learn more about Gradle tasks](https://docs.gradle.org/current/userguide/command_line_interface.html#common_tasks).

This project follows the suggested multi-module setup and consists of the `app` and `utils` subprojects.
The shared build logic was extracted to a convention plugin located in `buildSrc`.

This project uses a version catalog (see `gradle/libs.versions.toml`) to declare and version dependencies
and both a build cache and a configuration cache (see `gradle.properties`).

Aquí tienes el contenido completo del archivo para que simplemente lo copies y pegues en un archivo llamado README.md en la raíz de tu proyecto.

Markdown

## 🛠 Tech Stack & Versions

| Component            | Version                          |
| :------------------- | :------------------------------- |
| **Java SDK** | 21 (Eclipse Temurin)             |
| **Kotlin** | 2.1.0 (K2 Compiler)              |
| **Gradle** | 9.0.0                            |
| **Spring Boot** | 3.2.2                            |
| **OpenAPI/Swagger** | 2.3.0 (Jakarta EE 10 / Springdoc)|
| **Groovy** | 4.0.27                           |

---

## Architecture Principles

The project follows the **Hexagonal Architecture** (Ports and Adapters) pattern to ensure that the business logic remains independent of external frameworks, UI, or databases.

* **Domain**: Contains Pure Kotlin business models (`FizzBuzzRequest`) and repository interfaces.
* **Application**: Contains Use Cases (`FizzBuzzUseCase`) that orchestrate the business logic.
* **Infrastructure**: Contains REST Controllers, Swagger configuration, and Adapters (In-memory statistics storage).

---

##  Running the Project Locally

### Prerequisites
* JDK 21 installed.
* Gradle 9.0 (included via the `./gradlew` wrapper).

## Testing with Swagger (OpenAPI)

Once the application is running, you can access the interactive documentation to test the endpoints without external tools like Postman:

**Swagger UI URL:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### Available Endpoints:
* **GET `/api/v1/fizz-buzz`**: Pass 5 parameters (`int1`, `int2`, `limit`, `str1`, `str2`) to generate the sequence.
* **GET `/api/v1/statistics`**: Retrieve the parameters of the most frequent request and its hit count.

---

## Dockerization & AWS Deployment

The project includes a multi-stage `Dockerfile` designed for cloud environments. It separates the build process from the runtime to ensure a lightweight and secure image.

### Build the Docker Image
```bash
docker build -t fizzbuzz-api:latest .