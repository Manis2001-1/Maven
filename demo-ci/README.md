# demo-ci

A minimal Maven project with multiple JUnit 5 tests. Suitable for Jenkins CI assignments.

## Build & Test

```bash
mvn -v
mvn clean test
```

## What’s inside

- `pom.xml` — Maven config (JUnit 5 + Surefire)
- `src/main/java/com/example/App.java` — simple entry point
- `src/main/java/com/example/Calculator.java` — logic to test
- `src/test/java/com/example/AppTest.java` — sanity test
- `src/test/java/com/example/CalculatorTest.java` — parameterized tests
- `src/test/java/com/example/EdgeCaseTest.java` — exception test

## Jenkins (optional)

If you want to use a Pipeline job, add this Jenkinsfile to the repo root and create a “Pipeline” job pointing to it:

```groovy
pipeline {
  agent any
  tools { maven 'Maven-3' } // Define this under Jenkins -> Manage Jenkins -> Tools
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Test')     { steps { bat 'mvn -B -e clean test' } }
    stage('Archive')  { steps { junit 'target/surefire-reports/*.xml' } }
  }
}
```

Or, for a Freestyle job, add a build step: **Invoke top-level Maven targets** with goals `clean test`.
