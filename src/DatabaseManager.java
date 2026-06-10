import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseManager {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/java_course";

    private static final String USER =
            "postgres";

    private static final String PASSWORD =
            "Wolksvagen";

    public static Connection getConnection()
            throws Exception {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}