import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception {
        DbConnector connector = new DbConnector("db.properties");
        try (Connection connection = connector.getConnection()) {
            resetDatabase(connection);
            Queries queries = new Queries(connection);

            System.out.println("=== All employees ===");
            queries.printAllEmployees();

            System.out.println();
            System.out.println("=== All tasks ===");
            queries.printAllTasks();

            System.out.println();
            System.out.println("=== Employees of department IT ===");
            queries.printEmployeesByDepartment("IT");

            System.out.println();
            System.out.println("=== Add a task for employee 2 ===");
            queries.addTask("Prepare release notes", 2);

            System.out.println();
            System.out.println("=== Tasks of employee 2 ===");
            queries.printTasksByEmployee(2);

            System.out.println();
            System.out.println("=== Delete employee 3 ===");
            queries.deleteEmployee(3);

            System.out.println();
            System.out.println("=== All employees after deletion ===");
            queries.printAllEmployees();

            System.out.println();
            System.out.println("=== All tasks after deletion ===");
            queries.printAllTasks();
        }
    }

    private static void resetDatabase(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("DROP ALL OBJECTS");
            statement.execute("RUNSCRIPT FROM 'sql/schema.sql'");
            statement.execute("RUNSCRIPT FROM 'sql/data.sql'");
        }
    }
}