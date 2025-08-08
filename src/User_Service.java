import java.sql.*;

class User_Service {
    private static final String URL = "jdbc:mysql://localhost:3306/university";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public boolean student_login(String username, String password) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ? and role = 'student' ";
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean faculty_login(String username, String password) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ? and role = 'faculty' ";
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean registerUser(String username, String password, String role) {
        String query = "INSERT INTO users (username, password, role ) VALUES (?, ?, ?)";
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement stmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            int rowsInserted = stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rowsInserted > 0) {
                if (rs.next()) {
                    System.out
                            .println("Your User id is : " + rs.getInt(1) + "Please Note It for Further Communication");
                }
            }
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    boolean admin_login(String username, String password) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ? and role = 'admin' ";
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}