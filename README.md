# Student Grade Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Gradle](https://img.shields.io/badge/Gradle-8.6-blue)
![JUnit](https://img.shields.io/badge/JUnit-5.10-green)
![CI/CD](https://img.shields.io/badge/CI/CD-GitHub%20Actions-brightgreen)

A **console-based Java application** for managing student grades, built with **Gradle** and integrated with **GitHub Actions CI/CD**. This project demonstrates object-oriented programming, dependency management, automated builds, and DevOps best practices.

---

## Features

- **Student Management** - Add, view, and search for students
- **Score Tracking** - Record multiple scores per student (0-100 scale)
- **Automated Grading** - Letter grade calculation (A/B/C/D/F) based on average
- **Grade Distribution** - Class-wide performance statistics
- **Formatted Output** - Tabular and structured display of student data
- **Interactive Menu** - User-friendly console interface
- **Comprehensive Testing** - Unit tests with JUnit 5
- **Code Coverage** - JaCoCo test coverage reports
- **CI/CD Pipeline** - Automated build, test, and artifact generation via GitHub Actions

---

## Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Core programming language |
| Gradle | 8.6 | Build automation and dependency management |
| Gradle Wrapper | 8.6 | Version-pinned build tool distribution |
| JUnit Jupiter | 5.10.2 | Unit testing framework |
| JaCoCo | Latest | Code coverage reporting |
| GitHub Actions | - | Continuous Integration / Continuous Deployment |
| Temurin JDK | 17 & 21 | Java distributions for CI matrix testing |

---

## Project Structure

```
student-grade-manager/
├── .github/
│   └── workflows/
│       └── build.yml              # CI/CD pipeline definition
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar      # Gradle Wrapper binary
│       └── gradle-wrapper.properties
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── internship/
│   │               └── gradleapp/
│   │                   ├── App.java                  # Main entry point
│   │                   ├── model/
│   │                   │   ├── Student.java          # Student entity
│   │                   │   └── GradeCalculator.java  # Grade calculation logic
│   │                   └── service/
│   │                       └── StudentService.java   # Business operations
│   └── test/
│       └── java/
│           └── com/
│               └── internship/
│                   └── gradleapp/
│                       ├── AppTest.java
│                       ├── model/
│                       │   ├── StudentTest.java
│                       │   └── GradeCalculatorTest.java
│                       └── service/
│                           └── StudentServiceTest.java
├── build.gradle                   # Gradle build configuration
├── settings.gradle                # Project settings
├── gradlew                        # Gradle Wrapper (Unix)
├── gradlew.bat                    # Gradle Wrapper (Windows)
├── .gitignore
└── README.md
```

---

## Installation

### Prerequisites

- **Java JDK 17** or later ([Download](https://adoptium.net/))
- **Git** ([Download](https://git-scm.com/))

> Gradle is **not required** - the project uses the **Gradle Wrapper** (`gradlew`), which automatically downloads the correct Gradle version.

### Step 1: Install Java JDK

**Windows:**
1. Download the Temurin JDK 17 MSI from [Adoptium](https://adoptium.net/)
2. Run the installer
3. Set environment variables:
   ```cmd
   setx JAVA_HOME "C:\Program Files\Eclipse Adoptium\jdk-17.0.xx-hotspot"
   setx PATH "%PATH%;%JAVA_HOME%\bin"
   ```
4. Verify:
   ```bash
   java -version
   ```

**Linux (Ubuntu/Debian):**
```bash
sudo apt update
sudo apt install openjdk-17-jdk
java -version
```

**macOS:**
```bash
brew install openjdk@17
java -version
```

### Step 2: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/student-grade-manager.git
cd student-grade-manager
```

---

## Build Instructions

### Clean Build

Remove previous build artifacts and rebuild everything:

```bash
./gradlew clean build
```

### Build Without Tests

```bash
./gradlew build -x test
```

### What `build` Does

The `build` task is a **lifecycle task** that runs:
1. `compileJava` - Compiles production Java sources
2. `processResources` - Copies resources to output
3. `classes` - Assembles class files
4. `compileTestJava` - Compiles test sources
5. `processTestResources` - Copies test resources
6. `testClasses` - Assembles test class files
7. `test` - Executes JUnit tests
8. `jar` - Packages the application into a JAR file

---

## Run Instructions

### Run with Gradle

```bash
./gradlew run
```

This launches the interactive **Student Grade Management System** console application.

### Run the Executable JAR

```bash
java -jar build/libs/student-grade-manager-1.0.0.jar
```

### Run on Windows

Use the batch file:

```cmd
gradlew.bat run
```

---

## Test Instructions

### Run All Tests

```bash
./gradlew test
```

### Run Tests with Output

```bash
./gradlew test --info
```

### Generate Coverage Report

```bash
./gradlew jacocoTestReport
```

The HTML report is available at: `build/reports/jacoco/test/html/index.html`

### View Test Results

HTML test report: `build/reports/tests/test/index.html`

---

## CI/CD Workflow

The project includes a **GitHub Actions** pipeline defined in `.github/workflows/build.yml`.

### Pipeline Stages

| Stage | Description |
|-------|-------------|
| **Checkout** | Fetches the repository code |
| **Setup JDK 17** | Installs Temurin JDK 17 |
| **Setup Gradle** | Configures Gradle with caching |
| **Clean** | Removes previous build artifacts |
| **Build** | Compiles and assembles the project |
| **Test** | Executes JUnit 5 unit tests |
| **Coverage** | Generates JaCoCo code coverage report |
| **Package** | Builds the executable JAR |
| **Upload Artifacts** | Stores JAR and coverage reports |

### Trigger Events

- Push to `main` or `develop` branches
- Pull requests targeting `main`
- Manual trigger via `workflow_dispatch`

### Matrix Testing

The pipeline tests the build against **JDK 17** and **JDK 21** to ensure compatibility.

---

## Gradle Lifecycle

Gradle follows a **three-phase lifecycle**:

### Phase 1: Initialization
- Determines which projects participate in the build
- Evaluates `settings.gradle`
- Creates `Project` instances

### Phase 2: Configuration
- Evaluates `build.gradle` for each project
- Creates task graph
- Configures tasks and extensions

### Phase 3: Execution
- Runs the tasks in the required order
- Executes actions associated with each task

### Key Build Tasks

| Task | Type | Description |
|------|------|-------------|
| `clean` | **Delete** | Removes the `build/` directory |
| `compileJava` | **Lifecycle** | Compiles Java source files |
| `processResources` | **Copy** | Copies resources to output |
| `classes` | **Lifecycle** | Assembles main classes |
| `compileTestJava` | **Lifecycle** | Compiles test sources |
| `test` | **Lifecycle** | Runs unit tests |
| `jar` | **Lifecycle** | Creates a JAR archive |
| `javadoc` | **Lifecycle** | Generates Javadoc documentation |
| `jacocoTestReport` | **Lifecycle** | Generates coverage report |
| `run` | **Exec** | Runs the application via `application` plugin |
| `build` | **Lifecycle** | Assembles and tests the project |
| `assemble` | **Lifecycle** | Assembles outputs without tests |

---

## Dependency Management

Dependencies are declared in `build.gradle`:

```groovy
dependencies {
    testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```

- **`testImplementation`** - Dependency available only during test compilation and execution
- **`testRuntimeOnly`** - Dependency available only during test runtime
- **`implementation`** - (not used here) Dependency available in production and test code

Gradle resolves dependencies from **Maven Central** by default (`repositories { mavenCentral() }`).

Dependencies are:
1. **Resolved** - Downloaded from repositories
2. **Cached** - Stored in `~/.gradle/caches/` for reuse
3. **Verified** - Checksums validated
4. **Scoped** - Available only in the declared configuration scope

---

## Common Gradle Errors and Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| `JAVA_HOME is not set` | Java not installed or not configured | Install JDK and set `JAVA_HOME` |
| `Could not find or load main class` | Incorrect main class configuration | Verify `mainClass` in `build.gradle` |
| `Failed to apply plugin` | Plugin version mismatch | Check plugin compatibility |
| `Build cancelled` | Out-of-memory | Increase heap: `./gradlew -Dorg.gradle.jvmargs=-Xmx2g` |
| `Could not resolve dependency` | Network issue or missing repository | Check internet and `repositories` block |

---

## Common Java Build Errors and Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| `cannot find symbol` | Missing import or typo | Verify class names and imports |
| `incompatible types` | Type mismatch | Check method signatures |
| `class X is public, should be declared in a file named X.java` | Filename mismatch | Rename file to match class name |
| `non-static variable cannot be referenced from a static context` | Static context issue | Make variable static or create an instance |
| `gradlew` is not executable | Permission denied | Run `chmod +x gradlew` on Unix |

---

## GitHub Repository Information

| Field | Value |
|-------|-------|
| **Repository Name** | `student-grade-manager` |
| **Description** | A Java console application for managing student grades, built with Gradle and CI/CD with GitHub Actions. Demonstrates OOP, automated builds, and DevOps best practices. |
| **Topics/Tags** | `java`, `gradle`, `student-management`, `grade-calculator`, `console-application`, `junit`, `jacoco`, `github-actions`, `cicd`, `devops`, `build-automation` |

---

## Git Commit History (Recommended)

```bash
# Initial project setup
git init
git add .
git commit -m "chore: initial project scaffolding with Gradle wrapper"

# Add build configuration
git add build.gradle settings.gradle .gitignore
git commit -m "feat: add Gradle build configuration and .gitignore"

# Add domain models
git add src/main/java/com/internship/gradleapp/model/
git commit -m "feat: add Student model and GradeCalculator utility"

# Add business logic service
git add src/main/java/com/internship/gradleapp/service/
git commit -m "feat: add StudentService with business operations"

# Add main application
git add src/main/java/com/internship/gradleapp/App.java
git commit -m "feat: add interactive console application"

# Add unit tests
git add src/test/
git commit -m "test: add comprehensive JUnit 5 test suite"

# Add CI/CD pipeline
git add .github/
git commit -m "ci: add GitHub Actions build and test workflow"

# Add documentation
git add README.md
git commit -m "docs: add professional README with build instructions"

# Finalize project
git add -A
git commit -m "chore: finalize project structure and documentation"
```

---

## LinkedIn Post for Internship Submission

```
🎓 Excited to share my latest project: Student Grade Management System!

I built a complete Java console application using Gradle for build
automation and GitHub Actions for CI/CD.

🛠️ Tech Stack:
• Java 17 with OOP principles (encapsulation, abstraction)
• Gradle 8.6 with Wrapper for build automation
• JUnit 5 for unit testing (21 test cases)
• JaCoCo for code coverage analysis
• GitHub Actions for automated CI/CD pipeline

✨ Features:
• Add and manage student records
• Track scores and calculate grades
• Interactive console menu
• Class performance statistics
• Automated JAR generation

🔑 Key Learnings:
• Gradle build lifecycle (init, config, execution phases)
• Dependency management with Maven Central
• CI/CD pipeline design and matrix testing
• Test-driven development with JUnit 5
• Java best practices and project organization

🔗 https://github.com/YOUR_USERNAME/student-grade-manager

#Java #Gradle #DevOps #GitHubActions #CI #CD #Internship
#StudentProject #SoftwareEngineering #BuildAutomation
```

---

## Future Improvements

- [ ] **Database Integration** - Persist student data using SQLite or PostgreSQL
- [ ] **REST API** - Expose endpoints using Spring Boot
- [ ] **Web Interface** - Build a frontend with React or Thymeleaf
- [ ] **Authentication** - Add user login and role-based access
- [ ] **Grade Analytics** - Charts and visualizations for performance trends
- [ ] **CSV Import/Export** - Bulk upload and download student data
- [ ] **Docker Containerization** - Package as a Docker image
- [ ] **Multi-module Gradle** - Split into API, core, and web modules
- [ ] **Internationalization** - Multi-language support
- [ ] **Performance Optimization** - Caching and database indexing

---

## Screenshots

*(Add screenshots here after running the application)*

```
Application Output Example:

==========================================
   STUDENT GRADE MANAGEMENT SYSTEM v1.0
   Welcome to the Java Gradle Project
==========================================

--- Main Menu ---
1. Add a New Student
2. Add Scores to a Student
3. Display All Students
4. Search Student by ID
5. Class Performance Summary
6. Exit

Enter your choice: 1
Enter student name: Alice Johnson
Student added successfully!
ID: 1, Name: Alice Johnson
```

---

## License

This project is created for educational purposes as part of a DevOps internship program.

---

*Built with ❤️ using Java and Gradle*
