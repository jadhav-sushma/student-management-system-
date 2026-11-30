# Student Management System (Java)

A console-based Java application to add, view, update, delete and analyse student records.
Built with Java 17 and Maven, tested with JUnit 5.

## Features
- Add, view, update marks, delete and list students
- Average marks and topper
- Input validation and custom exceptions

## Project structure
- `Student` : model with validation
- `StudentRepository` : in-memory storage
- `StudentService` : business logic
- `Main` : console menu

## How to run
```
mvn compile exec:java -Dexec.mainClass=com.sushma.sms.Main
```
Or open in IntelliJ/Eclipse and run `Main`.

## How to run the tests
```
mvn test
```

## Test cases
| ID | Type | Scenario | Expected result |
|----|------|----------|-----------------|
| T1 | Unit | Create valid student (name has spaces) | Created, name trimmed |
| T2 | Unit (edge) | Marks = 0 and 100 | Accepted |
| T3 | Unit (edge) | Null or blank name | InvalidStudentException |
| T4 | Unit (edge) | Id = 0 or negative | InvalidStudentException |
| T5 | Unit (edge) | Marks = -0.1 or 100.1 | InvalidStudentException |
| T6 | Unit | setMarks with invalid value | Exception, old value kept |
| T7 | Unit | Add then get student | Correct student returned |
| T8 | Unit | Add duplicate id | InvalidStudentException |
| T9 | Unit | Add invalid data | Nothing stored |
| T10 | Unit | Get, update, delete missing id | StudentNotFoundException |
| T11 | Unit | Update marks | New marks saved |
| T12 | Unit | Delete student | Student removed |
| T13 | Unit (edge) | Average of empty list | 0.0 |
| T14 | Unit | Average of 60 and 80 | 70.0 |
| T15 | Unit | Topper among 3 students | Highest marks |
| T16 | Unit (edge) | Topper with no students | Empty |
| T17 | Integration | Add, update, delete with service + repository | Data consistent |
| T18 | Integration | Failed operations | Stored data unchanged |
