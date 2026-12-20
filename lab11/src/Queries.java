import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Queries {
    private static final String SELECT_EMPLOYEES =
            "SELECT e.employee_id, e.last_name, e.first_name, e.position, d.name "
            + "FROM employees e JOIN departments d ON d.department_id = e.department_id ";
    private static final String SELECT_TASKS =
            "SELECT t.task_id, t.description, e.last_name, e.first_name "
            + "FROM tasks t JOIN employees e ON e.employee_id = t.employee_id ";

    private final Connection connection;

    public Queries(Connection connection) {
        this.connection = connection;
    }

    public void printAllEmployees() throws SQLException {
        String sql = SELECT_EMPLOYEES + "ORDER BY e.employee_id";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            printEmployees(resultSet);
        }
    }

    public void printAllTasks() throws SQLException {
        String sql = SELECT_TASKS + "ORDER BY t.task_id";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            printTasks(resultSet);
        }
    }

    public void printEmployeesByDepartment(String departmentName) throws SQLException {
        String sql = SELECT_EMPLOYEES + "WHERE d.name = ? ORDER BY e.employee_id";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, departmentName);
            try (ResultSet resultSet = statement.executeQuery()) {
                printEmployees(resultSet);
            }
        }
    }

    public void addTask(String description, int employeeId) throws SQLException {
        String sql = "INSERT INTO tasks (description, employee_id) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, description);
            statement.setInt(2, employeeId);
            int rows = statement.executeUpdate();
            System.out.println("Tasks added: " + rows);
        }
    }

    public void printTasksByEmployee(int employeeId) throws SQLException {
        String sql = SELECT_TASKS + "WHERE t.employee_id = ? ORDER BY t.task_id";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            try (ResultSet resultSet = statement.executeQuery()) {
                printTasks(resultSet);
            }
        }
    }

    public void deleteEmployee(int employeeId) throws SQLException {
        String sql = "DELETE FROM employees WHERE employee_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            int rows = statement.executeUpdate();
            System.out.println("Employees deleted: " + rows);
        }
    }

    private void printEmployees(ResultSet resultSet) throws SQLException {
        System.out.printf("%-4s %-15s %-12s %-15s %s%n", "ID", "Last name", "First name", "Position", "Department");
        while (resultSet.next()) {
            String position = resultSet.getString("position");
            System.out.printf("%-4d %-15s %-12s %-15s %s%n",
                    resultSet.getInt("employee_id"),
                    resultSet.getString("last_name"),
                    resultSet.getString("first_name"),
                    position == null ? "-" : position,
                    resultSet.getString("name").trim());
        }
    }

    private void printTasks(ResultSet resultSet) throws SQLException {
        System.out.printf("%-4s %-28s %s%n", "ID", "Description", "Employee");
        while (resultSet.next()) {
            System.out.printf("%-4d %-28s %s %s%n",
                    resultSet.getInt("task_id"),
                    resultSet.getString("description"),
                    resultSet.getString("last_name"),
                    resultSet.getString("first_name"));
        }
    }
}