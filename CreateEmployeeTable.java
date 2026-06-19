package sqlcommands.EmployeeDatabase;
import java.sql.*;
public class CreateEmployeeTable {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mits";
        String user = "root";
        String password = "root";
        String query = """
                CREATE TABLE IF NOT EXISTS employee (
                    emp_id INT PRIMARY KEY,
                    emp_name VARCHAR(50) NOT NULL,
                    emp_jobrole VARCHAR(50),
                    hire_date DATE,
                    salary DECIMAL(10,2)
                )
                """;
        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement()
        ) {
            System.out.println("Database connected successfully!");
            stmt.executeUpdate(query);
            System.out.println("Employee table created successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}