import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database {
    private static final String URL = "jdbc:mysql://localhost:3306/latihan_p4_243040003";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private database() {
    }

    public static Connection buka() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}