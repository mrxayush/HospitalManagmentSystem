# Smart Hospital Appointment Management System

Core Java console application covering Module 1 (doctor and patient management) and Module 2 (appointment booking and management).

## Run
Open this folder in IntelliJ IDEA, select JDK 21 in Project Structure if needed, and run src/Main.java.
Alternatively: `javac -d out src/*.java` then `java -cp out Main`.

## Features
Display, search, filter and sort doctors; search patients; book, display, search and cancel appointments; show today's appointments; reject duplicate active slots and invalid IDs.

Uses records, List.of, Map.of, streams, lambda expressions, method references, Supplier, Consumer, Predicate, Function, Optional, LocalDate, LocalTime, sealed interface and pattern matching switch.

Patient 201 is Rahul from the assessment; IDs 202–204 are sample data. Data is stored in memory. Module 3 is intentionally excluded; menu options 9 and 10 are omitted and 12/13 provide filtering and sorting.
