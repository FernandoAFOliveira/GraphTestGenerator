# Graph Test Generator

A Java application for generating graph test cases for shortest-path assignments.

## Available Test Generators

1. **Star Graph**
   - Generates a star topology with a known number of city and road treasures.

2. **Chain Graph**
   - Generates a linear chain with predictable shortest-path distances.

3. **Random Connected Graph**
   - Generates a connected random graph for stress testing.

## Requirements

- Java 21 or later
- Apache Maven 3.9 or later

Verify your installation:

```bash
java -version
mvn -version
```

## Compile

From the project root, compile the project with:

```bash
mvn clean compile
```

## Run

Execute the application with:

```bash
mvn exec:java
```

## Package

To build the project JAR:

```bash
mvn package
```

The generated JAR will be located in:

```text
target/graph-test-generator-1.0-SNAPSHOT.jar
```