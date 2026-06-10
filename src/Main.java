import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
public class Main {

    static final String URL =
            "jdbc:postgresql://localhost:5432/java_course";

    static final String USER = "postgres";
    static final String PASSWORD = "Wolksvagen";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1 - Добавить пользователя");
            System.out.println("2 - Показать пользователей");
            System.out.println("3 - Редактировать пользователя");
            System.out.println("4 - Удалить пользователя");
            System.out.println("5 - Выход");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            switch (choice) {
                case 1:
                    addUser(scanner);
                    break;

                case 2:
                   showUsers();
                    break;

                case 3:
                    updateUser(scanner);
                    break;

                case 4:
                    removeUser(scanner);
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Неверный пункт");
            }
        }
    }
    public static void showUsers() {

        java.util.ArrayList<User> users =
                getUsers();

        if (users.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }

        for (User user : users) {
            System.out.println(user);
        }
    }
    public static void addUser(Scanner scanner) {

        System.out.print("Введите имя: ");
        String name = scanner.nextLine();

        int age = readPositiveInt(
                scanner,
                "Введите возраст: "
        );

        String sql = "INSERT INTO users (name, age) VALUES (?, ?)";

        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, name);
            stmt.setInt(2, age);

            stmt.executeUpdate();

            System.out.println("Пользователь добавлен!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void removeUser(Scanner scanner) {

        int id = readPositiveInt(
                scanner,
                "Введите ID пользователя: "
        );
        String sql = "DELETE FROM users where id = ?";

        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {


            stmt.setInt(1,id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Пользователь удален");
            }else{
                System.out.println("Пользователь не найден!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void updateUser(Scanner scanner) {
        int id = readPositiveInt(
                scanner,
                "Введите ID пользователя: "
        );
        int age = readPositiveInt(
                scanner,
                "Введите новый возраст: "
        );

        String sql = "UPDATE users SET age = ? WHERE id = ?";

        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, age);
            stmt.setInt(2, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Пользователь обновлен");
            }else{
                System.out.println("Пользователь не найден!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static int readPositiveInt(
            Scanner scanner,
            String message
    ) {
        while (true) {

            System.out.print(message);

            try {

                int value =
                        Integer.parseInt(scanner.nextLine());

                if (value <= 0) {
                    System.out.println("Число должно быть больше 0!");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
            }
        }
    }
    public static Connection getConnection() throws java.sql.SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static java.util.ArrayList<User> getUsers() {

        java.util.ArrayList<User> users =
                new java.util.ArrayList<>();

        String sql = "SELECT * FROM users";

        try (
                Connection conn = getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                User user = new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age")
                );

                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

}