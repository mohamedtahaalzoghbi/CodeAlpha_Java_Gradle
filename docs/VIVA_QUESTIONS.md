# Viva Questions and Answers

---

## Project Overview

### Q1: What is the purpose of this project?
**A:** This project is a Student Grade Management System built with Java and Gradle. It demonstrates:
- Object-oriented programming concepts in Java
- Build automation using Gradle with the Wrapper
- Dependency management with Maven Central
- Unit testing with JUnit 5
- CI/CD pipeline integration using GitHub Actions
- DevOps best practices for build and deployment automation

---

### Q2: What are the main features of the application?
**A:** The application provides:
1. Adding new students with unique IDs
2. Recording multiple test scores per student
3. Automatic letter grade calculation (A/B/C/D/F)
4. Displaying all students in a formatted table
5. Searching for students by ID with detailed view
6. Class-wide performance statistics with grade distribution
7. Interactive console-based menu system
8. Input validation and error handling

---

## Architecture & Design

### Q3: Explain the architecture of your project.
**A:** The project follows a layered architecture:
- **Model Layer** (`Student.java`, `GradeCalculator.java`) - Domain classes with data and core logic
- **Service Layer** (`StudentService.java`) - Business logic and operations
- **Presentation Layer** (`App.java`) - User interface and interaction

This separation of concerns makes the code maintainable, testable, and scalable.

---

### Q4: Why did you choose to separate the GradeCalculator as a separate class?
**A:** GradeCalculator is separated to follow the **Single Responsibility Principle**. The Student class handles student data, while GradeCalculator handles grade computation logic. This makes:
- Grade logic reusable across different contexts
- Grade calculation independently testable
- Easy to modify grading criteria without affecting Student class

---

### Q5: How does the application handle input validation?
**A:** Input validation is implemented at multiple levels:
- **Student names** - Cannot be empty, null, or whitespace-only
- **Scores** - Must be between 0 and 100
- **Maximum scores** - Limited to 10 per student
- **Menu choices** - Must be between 1 and 6
- **Numeric input** - Type checking with proper error messages for non-numeric input

---

## Gradle

### Q6: What is Gradle and why did you choose it?
**A:** Gradle is a build automation tool written in Groovy/Kotlin. I chose it because:
- It uses a **Directed Acyclic Graph (DAG)** for task execution, making builds efficient
- Supports **incremental builds** - only rebuilds changed files
- Has excellent **dependency management** through Maven Central
- The **Gradle Wrapper** ensures build reproducibility
- It's the standard for modern Android and Java projects

---

### Q7: What is the Gradle Wrapper and why is it important?
**A:** The Gradle Wrapper (`gradlew`) is a script that:
- Automatically downloads the specified Gradle version
- Ensures everyone uses the same Gradle version
- Eliminates the "works on my machine" problem
- No manual Gradle installation required
- Version is pinned in `gradle-wrapper.properties`

---

### Q8: Explain the three phases of the Gradle build lifecycle.
**A:**
1. **Initialization Phase** - Gradle determines which projects participate. It evaluates `settings.gradle` and creates `Project` instances.
2. **Configuration Phase** - Build scripts are evaluated, tasks are registered and configured, and the task graph is built.
3. **Execution Phase** - Tasks are executed in dependency order. Each task runs its actions.

---

### Q9: What is the difference between `implementation` and `testImplementation`?
**A:**
- **`implementation`** - Dependencies are available in both production and test code, but not exposed to consumers. This is the recommended scope for most dependencies.
- **`testImplementation`** - Dependencies are only available during test compilation and execution. They are not included in the production JAR.

---

### Q10: How does Gradle resolve dependencies?
**A:** Gradle resolves dependencies by:
1. Looking in declared repositories (in order)
2. Downloading missing dependencies
3. Caching them in `~/.gradle/caches/`
4. Verifying checksums for security
5. Applying conflict resolution strategies (newest version by default)

---

### Q11: What Gradle plugins are used in this project?
**A:**
- **`java`** - Provides Java compilation, testing, and JAR packaging tasks
- **`application`** - Adds `run` task and JVM application support
- **`jacoco`** - Adds code coverage reporting tasks

---

### Q12: What is the purpose of the `jar` task? How did you configure it?
**A:** The `jar` task packages compiled classes into a JAR file. I configured it with:
```groovy
jar {
    manifest {
        attributes(
            'Main-Class': 'com.internship.gradleapp.App',
            'Implementation-Title': 'Student Grade Manager',
            'Implementation-Version': version
        )
    }
}
```
This makes the JAR executable with `java -jar`.

---

## Testing

### Q13: What testing framework did you use and why?
**A:** I used **JUnit 5 (Jupiter)** because:
- It's the modern standard for Java unit testing
- Provides rich assertions and exception testing
- Integrates seamlessly with Gradle
- Supports parameterized tests, nested tests, and extensions

---

### Q14: How many test cases did you write and what do they cover?
**A:** I wrote 21 test cases covering:
- **StudentTest (9 tests)** - Constructor, score addition, validation, totals, averages, toString
- **GradeCalculatorTest (12 tests)** - All grade boundaries, grade points, remarks, passing logic, error handling
- **StudentServiceTest (12 tests)** - CRUD operations, edge cases, class calculations, defensive copies

---

### Q15: What is JaCoCo and how does it integrate with the build?
**A:** JaCoCo (Java Code Coverage) measures how much of the code is exercised by tests. It integrates via:
```groovy
test {
    finalizedBy jacocoTestReport
}
jacocoTestReport {
    dependsOn test
}
```
This ensures the coverage report is generated after every test run.

---

## CI/CD

### Q16: What is CI/CD and why is it important?
**A:** CI/CD stands for Continuous Integration and Continuous Deployment.
- **Continuous Integration** - Automatically building and testing code changes when pushed to the repository
- **Continuous Deployment** - Automatically deploying validated changes to production

It's important because it catches bugs early, ensures code quality, and automates repetitive tasks.

---

### Q17: Explain your GitHub Actions workflow.
**A:** The workflow `.github/workflows/build.yml`:
1. Triggers on push to main/develop and PRs to main
2. Sets up JDK 17 and Gradle
3. Runs `clean` to remove old artifacts
4. Runs `build` to compile and assemble
5. Runs `test` to execute JUnit tests
6. Runs `jacocoTestReport` for coverage
7. Runs `jar` to package the application
8. Uploads the JAR and coverage report as artifacts
9. Additionally runs matrix testing on JDK 17 and 21

---

### Q18: What is matrix testing in CI/CD?
**A:** Matrix testing runs the same tests across multiple configurations. In this project, tests run on both JDK 17 and JDK 21, ensuring the application works correctly across Java versions. This is defined using the `strategy.matrix` feature in GitHub Actions.

---

## DevOps Concepts

### Q19: What DevOps concepts does this project demonstrate?
**A:**
1. **Build Automation** - Gradle automates compilation, testing, and packaging
2. **Dependency Management** - Automated resolution of libraries
3. **Continuous Integration** - GitHub Actions runs on every push
4. **Automated Testing** - JUnit tests run automatically
5. **Code Quality** - JaCoCo coverage reports
6. **Build Reproducibility** - Gradle Wrapper pins the version
7. **Artifact Management** - JAR files stored as CI artifacts

---

### Q20: How would you deploy this application in production?
**A:** In production, I would:
1. Containerize with Docker
2. Use a process manager (systemd, supervisor)
3. Set up monitoring (Prometheus, Grafana)
4. Add logging (Logback/Log4j)
5. Implement database persistence
6. Use Kubernetes for orchestration
7. Integrate with CD pipeline for automatic deployment

---

### Q21: What improvements would you make to this project?
**A:** Future improvements include:
1. Database integration for persistent storage
2. REST API layer using Spring Boot
3. Web-based user interface
4. Authentication and authorization
5. CSV export/import functionality
6. Docker containerization
7. Kubernetes deployment configuration
8. Multi-module Gradle project structure
