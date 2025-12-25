**API Automtaion using RestAssured**

This project serves a sample framework for API Automtaion using RestAssured java library.

### Prerequisites
Make sure you have the following installed on your system:

*   **Java Development Kit (JDK)**: Version 17 (e.g. JDK 17).
*   **Apache Maven**: Latest version (e.g., 3.x).
*   An **Integrated Development Environment (IDE)**: IntelliJ IDEA or Eclipse are recommended.

### Installation
1.  **Clone the repository**:
    ```bash
    git clone github.com
    cd your-repository-name
    ```

2.  **Import as a Maven Project**:
    *   Open your IDE and import the cloned directory as an existing Maven project. The IDE should automatically detect the `pom.xml` file.

3.  **Build the project (optional but recommended)**:
    ```bash
    mvn clean install -DskipTests
    ```
    This command compiles the code, installs necessary dependencies, and packages the project, while skipping test execution for a quick build.
	
4. ## How to Run Tests

You can run the tests using your IDE or via the command line.

   **Using Command Line**:
    *   To run all tests:
        ```bash
        mvn clean install
        ```
    *   To run specific test classes (e.g., `getRequest`):
        ```bash
        mvn test -Dtest=getRequest	
	
   **Using an IDE**:
   *   Navigate to the test classes in `src/test/java`, select the desired class or method, and click "RunAll".
    *   Navigate to the test classes in `src/test/java`, select the desired class or method, and click "RunAll".

