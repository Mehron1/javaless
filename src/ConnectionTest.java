import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionTest {

    static final String URL =
            "jdbc:postgresql://localhost:5432/java_course";

    static final String USER = "postgres";
    static final String PASSWORD = "Wolksvagen";

    public static void main(String[] args) {

        try (Connection conn =
                     DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Подключение успешно!");

        } catch (Exception e) {

            System.out.println("Ошибка подключения:");
        }
    }
}