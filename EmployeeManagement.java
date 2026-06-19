package sqlcommands.EmployeeDatabase;
import java.sql.*;
import java.util.Scanner;
public class EmployeeManagement {
    static final String URL = "jdbc:mysql://localhost:3306/mits";
    static final String USER = "root";
    static final String PASSWORD = "root";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Database Connected Successfully!");
            while (true) {
                System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Employee");
                System.out.println("2. Display Employee Details");
                System.out.println("3. Update Salary");
                System.out.println("4. Delete Employee");
                System.out.println("5. Display Column Details");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        addEmployee(conn, sc);
                        break;
                    case 2:
                        displayEmployees(conn);
                        break;
                    case 3:
                        updateSalary(conn, sc);
                        break;
                    case 4:
                        deleteEmployee(conn, sc);
                        break;
                    case 5:
                        displayColumnDetails(conn);
                        break;
                    case 6:
                        System.out.println("Exiting Application...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void addEmployee(Connection conn, Scanner sc) throws SQLException {
        String query = "INSERT INTO employee VALUES(?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(query);
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Job Role: ");
        String role = sc.nextLine();
        System.out.print("Enter Hire Date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, role);
        ps.setDate(4, Date.valueOf(date));
        ps.setDouble(5, salary);
        int rows = ps.executeUpdate();
        System.out.println(rows + " Employee Added Successfully!");
    }
    public static void displayEmployees(Connection conn) throws SQLException {
        String query = "SELECT * FROM employee";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        System.out.println("\nEmployee Details");
        System.out.println("---------------------------------------------");
        while (rs.next()) {
            System.out.println(
                    rs.getInt("emp_id") + " | " +
                    rs.getString("emp_name") + " | " +
                    rs.getString("emp_jobrole") + " | " +
                    rs.getDate("hire_date") + " | " +
                    rs.getDouble("salary"));
        }
    }
    public static void updateSalary(Connection conn, Scanner sc) throws SQLException {
        String query = "UPDATE employee SET salary=? WHERE emp_id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();
        ps.setDouble(1, salary);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Salary Updated Successfully!");
        else
            System.out.println("Employee Not Found!");
    }
    public static void deleteEmployee(Connection conn, Scanner sc) throws SQLException {
        String query = "DELETE FROM employee WHERE emp_id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Employee Deleted Successfully!");
        else
            System.out.println("Employee Not Found!");
    }
    public static void displayColumnDetails(Connection conn) throws SQLException {
        String query = "SELECT * FROM employee";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        ResultSetMetaData meta = rs.getMetaData();
        int count = meta.getColumnCount();
        System.out.println("\nColumn Details");
        System.out.println("------------------------");
        for (int i = 1; i <= count; i++) {
            System.out.println(
                    "Column Name : " + meta.getColumnName(i)
                    + " | Data Type : " + meta.getColumnTypeName(i));
        }
    }
}