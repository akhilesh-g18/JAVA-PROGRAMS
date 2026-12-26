# Java Programming Practice

A structured collection of Java programs and hands-on practice projects covering core Java, object-oriented programming, collections, generics, functional programming, Stream API, exception handling, and JDBC with MySQL.

The repository is organized by topic so that programs can be explored progressively while learning Java.

## Repository Structure

```text
JAVA-PROGRAMS/
├── 01-Basics/
│   └── tap_programs/
│       ├── Calculator.java
│       └── day_3.java
├── 02-OOP/
│   └── tap_programs/
│       ├── Abstract_method.java
│       ├── Interface.java
│       └── RunTime_polymerisation.java
├── 03-Collections/
│   ├── tap_programs/
│   │   ├── ArrayList1.java
│   │   ├── Hashsetsss.java
│   │   ├── Map_interface.java
│   │   └── StringArray.java
│   └── LinkedLists/
│       ├── LinkedHashSet.java
│       ├── LinkedList1.java
│       ├── Linked_hash_map.java
│       └── TreeListss.java
├── 04-Generics/
│   └── LinkedLists/
│       ├── GenericClassForTwovariables.java
│       ├── GenericClassforArrays.java
│       ├── GenericUsingInterface.java
│       └── Genericss12.java
├── 05-Lambda_Expressions/
│   ├── AddLambdaDemo.java
│   ├── AdvancePredicate.java
│   ├── ConsumerFunctionalInterface.java
│   ├── FunctionClass.java
│   ├── FunctionalInterfacess.java
│   ├── FunctionalInterfacs.java
│   ├── FunctionsInFunctionalInterface.java
│   ├── LambdaExpWithoutCurlyBraces.java
│   ├── MessageLambdaDemo.java
│   ├── PredicateUsage.java
│   ├── RandomClass.java
│   ├── StreamApis.java
│   ├── StreamApisCollectors.java
│   ├── StudentPassOrFail.java
│   └── Threads.java
├── 06-Stream_API/
│   ├── ConsumerFuntionalInterface.java
│   ├── DistinctElmentss.java
│   ├── EvenNummbersUsingStream.java
│   ├── FunctionalOperators.java
│   ├── MapMethods.java
│   ├── MinAndMax.java
│   ├── SortingUsingStreamApi.java
│   ├── StreamGenerate.java
│   └── StreamIterate.java
├── 07-Exceptions/
│   ├── ArthematicException.java
│   ├── CustomExeptionss.java
│   ├── IOExceptionsss.java
│   ├── MultipleCatchBlocks.java
│   ├── NestedTryBlocks.java
│   ├── NullPointerExceptionssss.java
│   ├── NummberFormatExceptionns.java
│   ├── ThrowsKeyword.java
│   ├── UncheckedExceptions.java
│   ├── UncheckedExceptionsRuntimeExceptions.java
│   └── UserDefinedExceptionss.java
└── 08-SQL_PROJECT/
    └── com/
        └── student/
            ├── DBConnection.java
            ├── DeleteStudent.java
            ├── DisplayStudents.java
            ├── StudentManagement.java
            ├── TestConnection.java
            └── UPDATE.java
```

## Topics Covered

- **Core Java:** Basic syntax, methods, calculations, and introductory programs.
- **Object-Oriented Programming:** Abstraction, interfaces, and runtime polymorphism.
- **Collections Framework:** ArrayList, HashSet, Map, LinkedList, LinkedHashSet, LinkedHashMap, and TreeSet.
- **Generics:** Generic classes, arrays, and interfaces.
- **Lambda Expressions and Functional Interfaces:** Lambda syntax, Predicate, Consumer, and Function.
- **Stream API:** Filtering, mapping, sorting, distinct elements, minimum and maximum values, stream generation, iteration, and terminal operations.
- **Multithreading:** Introductory thread practice.
- **Exception Handling:** Common built-in exceptions, custom exceptions, multiple and nested try-catch blocks, and the `throw` and `throws` keywords.
- **JDBC and MySQL:** Database connectivity, inserting student records, displaying records, updating records, and deleting records using JDBC and `PreparedStatement`.

## SQL Student Management Project

The `08-SQL_PROJECT` folder contains a small Java JDBC project for practicing database operations with a MySQL student table.

| File | Purpose |
|---|---|
| `DBConnection.java` | Establishes a connection to the MySQL database. |
| `TestConnection.java` | Checks whether the database connection succeeds. |
| `StudentManagement.java` | Accepts student details and inserts a record. |
| `DisplayStudents.java` | Retrieves and displays student records. |
| `UPDATE.java` | Updates a student's mobile number. |
| `DeleteStudent.java` | Deletes a student record by ID. |

### Requirements

- Java Development Kit (JDK)
- MySQL Server
- MySQL Connector/J added to the project's classpath
- A MySQL database and student table matching the SQL statements in the Java files

Update the local database connection settings in `DBConnection.java` to match your MySQL setup before running the project.

**Security note:** Keep database usernames and passwords out of source control. Use environment variables or a local configuration file that is excluded from Git. If a real credential has already been pushed to a public repository, rotate it immediately and remove it from the tracked source.

## Notes

- These programs are learning exercises and small practice projects.
- The original filenames are retained, including some spelling variations from the practice files.
- Topic folders are organized for convenient browsing; configure source roots and packages appropriately in your IDE.
- The SQL project requires a separately configured local MySQL database and JDBC driver.

## Author

G. Akhilesh
