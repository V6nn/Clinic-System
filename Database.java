import java.sql.*;

public class Database {

    private static final String URL = "jdbc:sqlite:clinic.db";

    // Create table if not exists
    public static void initialize() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {

            String sql = """
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    firstname TEXT,
                    lastname TEXT,
                    username TEXT UNIQUE,
                    password TEXT
                )
            """;

            stmt.execute(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert user from Register page
    public static boolean registerUser(
            String f, String l,
            String u, String p) {

        String sql = "INSERT INTO users(firstname,lastname,username,password) VALUES(?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1,f);
            ps.setString(2,l);
            ps.setString(3,u);
            ps.setString(4,p);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Check login credentials
    public static boolean loginUser(String u, String p) {

        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1,u);
            ps.setString(2,p);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}