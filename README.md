# Workshop Registration System — EX3 Spring Evolution

Requires JDK 25 and Maven 3.9+ (check `java -version` and `mvn -version`). Run the following from the repository root. Internet access is needed for Maven Central dependencies.

## One-time local API installation

The supplied jars are stored in `lib/`. Execute these commands once per computer:

```sh
mvn install:install-file -Dfile=lib/model-2.0.jar -DgroupId=patmal.workshops -DartifactId=model -Dversion=2.0 -Dpackaging=jar -DgeneratePom=true
mvn install:install-file -Dfile=lib/logic-2.0.jar -DgroupId=patmal.workshops -DartifactId=logic -Dversion=2.0 -Dpackaging=jar -DgeneratePom=true
mvn install:install-file -Dfile=lib/workshop-tester-3.0.jar -DgroupId=patmal.workshops -DartifactId=workshop-tester -Dversion=3.0 -Dpackaging=jar -DgeneratePom=true
```

## Build and verify

```sh
mvn clean install
mvn dependency:tree
```

The verify phase runs the supplied tester in a separate Java process; a nonzero exit fails the build. The final jar is `app/target/workshop-cli.jar`.

## Run

```sh
java -jar app/target/workshop-cli.jar app/src/main/resources/students.csv
```

Without the CSV argument, the app reads the bundled demo CSV. Both modes write three JSON files in the working directory.

Manual tester (Windows):

```sh
java -cp "lib/workshop-tester-3.0.jar;app/target/workshop-cli.jar" patmal.workshops.main.Main
```

Linux/macOS: replace the semicolon with a colon.

## Architecture and libraries

Root aggregates core and app. Core aggregates model-impl and logic-impl. Both aggregators are also parents. The root manages dependency and plugin versions. The parent coordinates in children must reference the root/core version (Maven 3 parent resolution). Java packages use `patmal.workshops.student.impl`.

- Log4j API in logic and app, with Log4j Core as the runtime provider in app. Configuration lives in app resources.
- Commons Validator: email validation before insertion.
- Gson: JSON generation from explicit maps/lists, with null values enabled to avoid cyclic model serialization.
- Commons CSV: sequential CSV parsing, quoted values, and validation through createStudent.
- Maven Assembly: packages runtime dependencies; tester is test scoped and excluded.
- Exec Maven Plugin: launches the tester during verify.

Use `mvn dependency:tree` to inspect actual transitive dependencies. Spring Core 6.2.11 manages the facade, managers and in-memory repository using constructor injection. The bridge creates a fresh context for each call.

## Submission

Copy this project into the existing EX1 Git repository, preserving its `.git` folder. Remove the old EX1 source folder, old lib jars, out and artifacts. Build and confirm `RESULT: ALL OK` before tagging.

```sh
git add -A
git commit -m "Complete EX3 Spring Evolution"
git tag EX3-Spring-Evolution
git push origin HEAD
git push origin EX3-Spring-Evolution
```

## Verification status
Converted from the archived EX2 source. Maven and external dependencies are unavailable in the preparation environment; run the official tester locally before submitting. For the required negative build check, temporarily change team.max-students to 4, run mvn clean install (expect failure), restore 3 and rerun (expect success).
