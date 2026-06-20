# Interview Questions and Answers

---

## Java Core

### Q1: What are the four pillars of Object-Oriented Programming? How are they demonstrated in this project?

**A:** The four pillars are:
1. **Encapsulation** - Student class has private fields with public getters. GradeCalculator hides its implementation.
2. **Inheritance** - Not explicitly used here (preferring composition), but Student could extend a base Person class.
3. **Polymorphism** - The `getGrade()` method in Student delegates to `GradeCalculator.calculateGrade()`, allowing different implementations.
4. **Abstraction** - StudentService abstracts complex operations behind simple method calls. App.java doesn't need to know how grades are calculated.

---

### Q2: Explain method overloading and overriding. Are they used in this project?

**A:**
- **Method Overloading** - Same method name, different parameters (compile-time polymorphism). Example: `println()` with different argument types.
- **Method Overriding** - Subclass provides specific implementation of a parent class method (runtime polymorphism).

In this project, we don't directly use overriding (no inheritance hierarchy), but we use overloading conceptually through the `readInt()` and `readDouble()` helper methods in App.java.

---

### Q3: What is the difference between `final`, `finally`, and `finalize()`?

**A:**
- **`final`** - Keyword used with variables (constant), methods (cannot be overridden), and classes (cannot be extended). Used in `GradeCalculator` class declaration.
- **`finally`** - Block in try-catch that always executes, used for cleanup.
- **`finalize()`** - Deprecated method called by GC before object destruction (do not use).

---

### Q4: Explain the `static` keyword. Where is it used in this project?

**A:** `static` means the member belongs to the class, not instances:
- **Static methods** - `GradeCalculator.calculateGrade()` is static because it's a utility method that doesn't depend on instance state
- **Static variables** - Not used in this project, but could be used for constants

Benefits: No need to instantiate the class, memory efficient for utility methods.

---

### Q5: What is the difference between `ArrayList` and `LinkedList`?

**A:**
| Feature | ArrayList | LinkedList |
|---------|-----------|------------|
| Internal Structure | Resizable array | Doubly-linked list |
| Random Access | O(1) - Fast | O(n) - Slow |
| Insert/Delete (middle) | O(n) - Slow | O(1) - Fast |
| Memory | Less overhead | More overhead (pointers) |
| Use Case | Frequent reads | Frequent insertions/deletions |

In this project, `ArrayList` is used in `StudentService` because we need fast iteration and random access by index.

---

## Gradle

### Q6: Compare Gradle with Maven.

**A:**

| Feature | Gradle | Maven |
|---------|--------|-------|
| Build Script | Groovy/Kotlin DSL (programmable) | XML (declarative) |
| Performance | Incremental builds, build cache | Slower, less optimized |
| Dependency Management | Dynamic versions, rich API | Standard, less flexible |
| Learning Curve | Steeper | Gentler |
| Configuration | Convention over configuration, but flexible | Strict conventions |
| Task Model | DAG-based, custom tasks | Lifecycle phases, plugins |
| Popularity | Android, modern Java | Enterprise, legacy projects |

Gradle is generally faster and more flexible, making it the preferred choice for new projects.

---

### Q7: Explain Gradle's dependency configurations.

**A:**
- **`implementation`** - Dependency available in production and test code. Not exposed to consumers of the library.
- **`api`** - Like implementation, but exposed to consumers (used in multi-module projects).
- **`compileOnly`** - Available at compile time only (e.g., Lombok).
- **`runtimeOnly`** - Available at runtime only (e.g., JDBC driver).
- **`testImplementation`** - Available only during test compilation and execution.
- **`testRuntimeOnly`** - Available only during test runtime.

---

### Q8: What is an incremental build in Gradle?

**A:** Incremental build means Gradle only re-executes tasks whose inputs have changed. Gradle tracks task inputs (source files) and outputs (class files). If neither has changed, the task is marked as `UP-TO-DATE` and skipped. This significantly speeds up builds.

---

### Q9: How does the application plugin work?

**A:** The `application` plugin:
- Adds the `run` task that starts the application
- Configures `mainClass` as the entry point
- Creates distribution archives (tar/zip)
- Generates startup scripts

Configuration: `application { mainClass = 'com.internship.gradleapp.App' }`

---

### Q10: How would you create a custom Gradle task?

**A:**
```groovy
tasks.register('hello') {
    doLast {
        println 'Hello, Gradle!'
    }
}
```
This creates a task named "hello" that prints a message when executed.

---

## Git & GitHub

### Q11: Explain Git workflow for this project.

**A:**
1. Create repository on GitHub
2. Clone locally: `git clone <url>`
3. Create feature branch: `git checkout -b feature/feature-name`
4. Make changes and commit: `git add .` then `git commit -m "message"`
5. Push: `git push -u origin feature/feature-name`
6. Create Pull Request on GitHub
7. CI/CD runs automatically
8. Merge after review

---

### Q12: What is a pull request and why is it important?

**A:** A Pull Request (PR) is a proposal to merge changes from one branch to another. It's important because:
- Enables code review before merging
- Triggers CI/CD pipelines automatically
- Provides discussion context for changes
- Maintains code quality and team collaboration

---

## CI/CD & DevOps

### Q13: Explain the entire CI/CD pipeline for this project.

**A:**
1. **Developer pushes code** to GitHub
2. **GitHub Actions triggers** on push event
3. **Checkout** - Fetches repository
4. **Setup JDK** - Installs Java 17 on Ubuntu runner
5. **Setup Gradle** - Configures Gradle with caching
6. **Clean** - Removes previous build artifacts
7. **Build** - Compiles source code and runs tests
8. **Test** - Executes JUnit 5 tests
9. **Coverage** - Generates JaCoCo report
10. **Package** - Creates JAR file
11. **Upload Artifacts** - Stores JAR and reports
12. **Matrix Test** - Runs tests again on JDK 21

---

### Q14: What are GitHub Actions artifacts?

**A:** Artifacts are files produced by a workflow run that can be:
- Downloaded for manual inspection
- Shared between jobs in the same workflow
- Deployed to production environments

In this project, the JAR file and coverage reports are uploaded as artifacts.

---

### Q15: How would you add Docker containerization to this project?

**A:**
```dockerfile
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY build/libs/student-grade-manager-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Then update the CI pipeline to also build and push the Docker image to Docker Hub or GitHub Container Registry.

---

## Problem Solving

### Q16: A build fails with "Could not find or load main class". How do you fix it?

**A:** Steps:
1. Check `build.gradle` for correct `mainClass` configuration
2. Verify the class exists in the correct package
3. Run `./gradlew clean build` to rebuild
4. Check for compilation errors
5. Verify the manifest in the JAR: `jar tf build/libs/*.jar`

---

### Q17: Tests are failing in CI but passing locally. What could be wrong?

**A:** Possible causes:
1. **Environment differences** - Different JDK versions
2. **File system case sensitivity** - Linux is case-sensitive
3. **Locale differences** - Date/number formatting
4. **Resource availability** - Memory, disk space
5. **Timing issues** - Race conditions in tests
6. **Dependency versions** - Different resolved versions

Solution: Use Gradle Wrapper (same version), matrix testing, and containerization.

---

### Q18: How would you optimize the Gradle build time?

**A:**
1. Enable **parallel execution**: `org.gradle.parallel=true` in `gradle.properties`
2. Enable **build cache**: `org.gradle.caching=true`
3. Use **Gradle daemon** for faster startup (default)
4. Enable **incremental compilation**
5. Configure **test caching** and parallel test execution
6. Use **dependency locking** for consistent builds
7. Exclude unnecessary tasks from CI: `./gradlew build -x javadoc`

---

### Q19: What security considerations should you have for this project?

**A:**
1. **Input validation** - Prevent injection attacks (already implemented)
2. **Dependency scanning** - Use Dependabot or Snyk for vulnerability detection
3. **Secrets management** - Never hardcode credentials
4. **Access control** - GitHub branch protection rules
5. **Secure CI/CD** - Use OIDC for cloud access
6. **Dependency verification** - Enable Gradle's dependency verification

---

### Q20: Describe a situation where you'd choose Gradle over Maven.

**A:** I'd choose Gradle when:
- **Build performance matters** - Gradle's incremental builds and build cache are significantly faster
- **Custom build logic needed** - Gradle's Groovy/Kotlin DSL makes custom tasks easy
- **Multi-module projects** - Gradle handles complex project structures efficiently
- **Android development** - Gradle is the standard for Android
- **Dynamic dependency management** - Gradle's rich API allows complex dependency resolution

For simple projects with a team familiar with Maven, Maven might be simpler. But for most new projects, Gradle is the better choice.
