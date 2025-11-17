# Expression Evaluator

A simple yet powerful mathematical expression evaluator written in Java using Maven. The application can compute expressions containing numbers, basic arithmetic operations, parentheses, and variables whose values are requested from the user at runtime.

This project serves as an educational example demonstrating modern development practices, including dependency management with Maven, unit testing with JUnit, and code documentation with Javadoc.

## Features

- Supports basic arithmetic operations (`+`, `-`, `*`, `/`).
- Correctly handles parentheses to manage the order of operations.
- Supports variables (e.g., `x`, `y`, `a`).
- Interactively prompts the user for variable values.
- Handles invalid expressions gracefully by displaying an error message.

## Technologies Used

- Java 21
- Maven
- JUnit 5
- `exp4j` library for expression evaluation

## Build and Run

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/fleekwy/expression-evaluator.git
    cd YOUR-REPOSITORY
    ```

2.  **Build the project using Maven:**

    ```bash
    mvn clean package
    ```

    This command will compile the code, run tests, and create an executable `.jar` file in the `target/` directory.

3.  **Run the application:**
    ```bash
    java -jar target/expression-evaluator-1.0-SNAPSHOT.jar
    ```

## Documentation

The project includes Javadoc comments, allowing for the generation of a complete HTML documentation for the source code.

To generate the documentation, run the following command:

```bash
mvn javadoc:javadoc
```

The generated documentation will be available at `target/site/apidocs/index.html`. Simply open this file in your web browser.
