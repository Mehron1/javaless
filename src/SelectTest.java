  import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SelectTest {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/java_course";
        String user = "postgres";
        String password = "Wolksvagen";

        String sql = "SELECT * FROM users";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println("ID: " + id +
                        " | " + name +
                        " | " + age);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}