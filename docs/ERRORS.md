# Common Gradle and Java Build Errors

---

## Common Gradle Errors

### 1. `JAVA_HOME is not set`

**Error Message:**
```
ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.
```

**Cause:** Java JDK is not installed or the environment variable is not configured.

**Solution:**
```bash
# Windows
setx JAVA_HOME "C:\Program Files\Eclipse Adoptium\jdk-17.0.xx-hotspot"
setx PATH "%PATH%;%JAVA_HOME%\bin"

# Linux/Mac
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
export PATH=$PATH:$JAVA_HOME/bin
```

---

### 2. `gradlew: Permission denied`

**Error Message:**
```
bash: ./gradlew: Permission denied
```

**Cause:** The `gradlew` script does not have execute permission.

**Solution:**
```bash
chmod +x gradlew
```
On Windows, use `gradlew.bat` instead.

---

### 3. `Could not find or load main class`

**Error Message:**
```
Error: Could not find or load main class com.internship.gradleapp.App
```

**Cause:** The JAR manifest does not specify the correct main class, or the class is missing.

**Solution:**
- Verify `mainClass` in `build.gradle`:
  ```groovy
  application {
      mainClass = 'com.internship.gradleapp.App'
  }
  ```
- Run `./gradlew clean build` then `./gradlew run`
- Verify the class exists at the correct path

---

### 4. `Could not resolve all dependencies`

**Error Message:**
```
Could not resolve all artifacts for configuration ':compileClasspath'
```

**Cause:** Network issues, repository misconfiguration, or dependency version doesn't exist.

**Solution:**
- Check internet connection
- Verify `repositories { mavenCentral() }` is present
- Check dependency name and version
- Use `--refresh-dependencies` flag:
  ```bash
  ./gradlew build --refresh-dependencies
  ```

---

### 5. `Build cancelled due to timeout`

**Error Message:**
```
Build cancelled due to timeout
```

**Cause:** Gradle daemon ran out of memory or the build took too long.

**Solution:**
```bash
# Increase JVM memory
./gradlew -Dorg.gradle.jvmargs="-Xmx2g -XX:MaxMetaspaceSize=512m"

# Or disable daemon
./gradlew --no-daemon
```

---

### 6. `Failed to apply plugin`

**Error Message:**
```
Failed to apply plugin [id 'application']
```

**Cause:** Plugin version incompatibility or missing dependency.

**Solution:**
- Use the `java` plugin before `application` plugin
- Ensure compatible Gradle version (8.x for modern plugins)
- Check for plugin conflicts

---

### 7. `Entry-point is not specified`

**Error Message:**
```
> Task :run FAILED
Entry-point is not specified
```

**Cause:** The `mainClass` property is not set in the `application` block.

**Solution:** Ensure `build.gradle` has:
```groovy
application {
    mainClass = 'com.internship.gradleapp.App'
}
```

---

### 8. `Task with name 'test' not found`

**Error Message:**
```
Task 'test' not found in root project
```

**Cause:** The `java` plugin is not applied, so test tasks are not available.

**Solution:** Ensure `plugins { id 'java' }` is in `build.gradle`.

---

### 9. `No tests found for given includes`

**Error Message:**
```
No tests found for given includes
```

**Cause:** Test classes don't match the Gradle test filter pattern, or JUnit is not configured.

**Solution:**
- Ensure test class names end with `Test` (default pattern)
- Add to `build.gradle`:
  ```groovy
  test {
      useJUnitPlatform()
  }
  ```
- Verify JUnit dependency:
  ```groovy
  testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2'
  ```

---

### 10. `Could not target platform: 'Java SE 17' using tool chain`

**Error Message:**
```
Could not target platform: 'Java SE 17' using tool chain
```

**Cause:** The installed JDK version does not match the toolchain specification.

**Solution:**
- Install JDK 17 or later
- Update the toolchain version in `build.gradle`:
  ```groovy
  java {
      toolchain {
          languageVersion = JavaLanguageVersion.of(17)
      }
  }
  ```
- Or set `JAVA_HOME` to point to a compatible JDK

---

## Common Java Build Errors

### 1. `cannot find symbol`

**Error Message:**
```
error: cannot find symbol
  symbol:   class GradeCalculator
  location: class Student
```

**Cause:** Missing import or the referenced class does not exist.

**Solution:**
- Add the correct import statement
- Verify the class exists in the specified package
- Check for typos in class names
- Ensure all source files are in the correct directories

---

### 2. `incompatible types`

**Error Message:**
```
error: incompatible types: String cannot be converted to int
```

**Cause:** Assigning a value of one type to a variable of another incompatible type.

**Solution:** Check method signatures and variable declarations. Use proper type conversion.

---

### 3. `class X is public, should be declared in a file named X.java`

**Error Message:**
```
error: class Student is public, should be declared in a file named Student.java
```

**Cause:** The file name does not match the public class name.

**Solution:** Rename the file to match the class name exactly (case-sensitive).

---

### 4. `non-static variable cannot be referenced from a static context`

**Error Message:**
```
error: non-static variable scanner cannot be referenced from a static context
```

**Cause:** A static method tries to access an instance variable.

**Solution:**
- Make the variable static: `private static final Scanner scanner = ...`
- Or create an instance and call the method on it

---

### 5. `missing return statement`

**Error Message:**
```
error: missing return statement
```

**Cause:** A method with a return type does not return a value in all code paths.

**Solution:** Ensure every execution path in the method returns a value, including edge cases.

---

### 6. `unreported exception X must be caught or declared`

**Error Message:**
```
error: unreported exception IOException; must be caught or declared
```

**Cause:** The method does not handle or declare a checked exception.

**Solution:**
- Wrap in try-catch block
- Or add `throws` clause to the method signature

---

### 7. `reached end of file while parsing`

**Error Message:**
```
error: reached end of file while parsing
```

**Cause:** Missing closing brace `}` in a class, method, or block.

**Solution:** Check for unmatched braces. Use an IDE with syntax highlighting to spot the issue.

---

### 8. `constructor X in class Y cannot be applied to given types`

**Error Message:**
```
error: constructor Student in class Student cannot be applied to given types
```

**Cause:** The constructor arguments don't match the defined parameters.

**Solution:** Check the constructor signature and provide the correct arguments:
```java
// Constructor: Student(int id, String name)
// Correct: new Student(1, "Alice")
// Wrong:   new Student("Alice")
```

---

### 9. `void type not allowed here`

**Error Message:**
```
error: 'void' type not allowed here
```

**Cause:** Using a void method call inside an expression that expects a value.

**Solution:** Don't use void methods in expressions. Call them as separate statements.

---

### 10. `duplicate class`

**Error Message:**
```
error: duplicate class: com.internship.gradle.App
```

**Cause:** Two source files define the same class, or the class is defined in both source and the build output.

**Solution:**
- Remove duplicate class definitions
- Run `./gradlew clean` to clear old compiled classes
- Check for copy-paste errors

---

## Environment Setup Errors

### 1. `'java' is not recognized`

**Error (Windows):**
```
'java' is not recognized as an internal or external command
```

**Solution:**
- Install JDK from https://adoptium.net/
- Add `%JAVA_HOME%\bin` to PATH
- Restart terminal

---

### 2. `'gradlew' is not recognized`

**Error (Windows):**
```
'gradlew' is not recognized as an internal or external command
```

**Solution:**
- Ensure you're in the project root directory
- Use `.\gradlew.bat` instead of `./gradlew`
- Check if `gradlew.bat` exists in the directory

---

### 3. Port already in use

**Error:**
```
Port 8080 was already in use.
```

**Solution:**
- Find the process: `netstat -ano | findstr :8080`
- Kill the process: `taskkill /PID <PID> /F`
- Or change the port in configuration

---

## Quick Reference Commands

```bash
# Verify Java installation
java -version

# Clean build
./gradlew clean build

# Run application
./gradlew run

# Run tests with detailed output
./gradlew test --info

# Run tests with stack traces
./gradlew test --stacktrace

# Refresh dependencies
./gradlew build --refresh-dependencies

# Build without tests
./gradlew build -x test

# Generate Javadoc
./gradlew javadoc

# Run with increased memory
./gradlew -Dorg.gradle.jvmargs="-Xmx2g" build

# Enable parallel execution
./gradlew build --parallel

# Show dependency tree
./gradlew dependencies

# Show task graph
./gradlew tasks --all
```
