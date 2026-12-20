import java.sql.Connection;

public class Main {
    public static void main(String[] args) throws Exception {
        DbConnector connector = new DbConnector("db.properties");
        try (Connection connection = connector.getConnection()) {
            System.out.println("Connected to: " + connection.getMetaData().getURL());
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductName()
                    + " " + connection.getMetaData().getDatabaseProductVersion());
        }
    }
}