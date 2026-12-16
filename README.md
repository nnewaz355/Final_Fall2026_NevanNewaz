# Student Course Registration System
Hey! What's Up? This project is a desktop application that allows a college administrator to enter student information, select a course and semester, save registration details to a database, and retrieve existing registration records.
## Software Requirements
* JDK 25 (Eclipse project configuration)
* JavaFX SDK 21.0.13 (https://gluonhq.com/products/javafx/)
* MySQL Server and MySQL Workbench
* MySQL Connector/J (JDBC driver jar)
* Eclipse IDE. (__**NOT**__ a Maven or Gradle project).
The checked-in .classpath contains absolute Windows paths from the development machine. Update those library entries to match your local JavaFX SDK and Connector/J locations.
## Setup
1. Database: open `database\database.sql` in MySQL Workbench and run it. It creates the database college_registration and the table registrations.
2. **Password**: Navigate to `Run > Run Configurations > Environment` and click **Add**. Write your MySQL root password in it with **DB_PASSWORD** as the name and your password as the value.
3. **Libraries**: in Eclipse, right click the project > Build Path > Configure Build Path > Libraries. The jar paths in .classpath are from my computer, so you may need to add them again:
* * Modulepath: Add External JARs > all jars in javafx-sdk-<version>/lib
* * Classpath: Add External JARs > mysql-connector-j-<version>.jar
4. **Run**: right click src/application/Main.java > Run As > Java Application.
## Project structure
| File                                         | What it does                                                                                                                                            |
| -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `src/application/Main.java`                  | JavaFX window. `BorderPane` is the main layout, `GridPane` holds the form. Button events with `setOnAction()`, input validation and exception handling. |
| `src/com/nn/week14/controller/RegistrationController.java` | Houses the register, view, and clear handlers that are triggered by the buttons                                                           |
| `src/com/nn/week14/dao/RegistrationDao.java` | JDBC: `INSERT` and `SELECT` with `PreparedStatement`, resources closed with try-with-resources.                                                         |
| `src/com/nn/week14/dao/DatabaseConnection.java` | Opens the JDBC connection. Reads the password from `Run > Run Configurations > Environment`.                                                         |
| `src/com/nn/week14/model/Registration.java`  | Model class for one registration (getters are used by the `TableView`).                                                                                 |
| `src/com/nn/week14/service/RegistrationLoaderService.java` | Implements `Runnable`. Runs `regDao.getAllRegistrations()` on a background thread and updates the UI with `Platform.runLater()`.          |
| `src/module-info.java`                       | Requires `javafx.controls`, `javafx.graphics`, and `java.sql`.                                                                                          |
| `database/database.sql`                      | Database creation script.                                                                                                                               |

## How to test
* First, click Register Student with an empty form or without inputting all the fields. A red validation message should be shown.
* Now fill in all fields and click **Register Student**; A green confirmation message should be shown.
* Click View Registrations; The records should then be loaded in the background and shown in the table.
* Stop the MySQL service with `Win + R > services.msc` and click a button; a database error message should be shown, and the application should keep running.