import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {
        System.out.println("Healthcare Reporting Service is running.");

        String url = System.getenv().getOrDefault(
            "DB_URL", "jdbc:mysql://db:3306/healthcare_reports"
        );
        String user = System.getenv().getOrDefault("DB_USER", "appuser");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "apppassword");

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT 1")) {
            if (result.next()) {
                System.out.println("Database connection successful.");
            }
        } catch (Exception e) {
            System.err.println("Database connection failed: " + e.getMessage());
            System.exit(1);
        }
    }
}
