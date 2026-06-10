/*import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {*/
        /*for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }*/
        /*
        int i = 10;

        while (i >= 1) {
            System.out.println(i);
            i--;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите пароль:");
        String password = scanner.nextLine();
        while (!password.equals("jarvis")) {

            System.out.println("Введите пароль еще раз:");
            password = scanner.nextLine();
        }*//*
        System.out.println("Добро пожаловать!");
        int secret = 7;
        int us;

        do {
            System.out.println("Введите число:");
            us = scanner.nextInt();

            if (us < secret) {
                System.out.println("Загаданное число больше");
            } else if (us > secret) {
                System.out.println("Загаданное число меньше");
            }

        } while (us != secret);

        System.out.println("Поздравляю!");



        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        while (true) {

            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1 - Играть");
            System.out.println("2 - Правила");
            System.out.println("3 - Выход");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    int secret = random.nextInt(10) + 1;
                    int attempts = 5;

                    System.out.println("Я загадал число от 1 до 10!");
                    System.out.println("У тебя " + attempts + " попыток");

                    while (attempts > 0) {

                        System.out.print("Введите число: ");
                        int guess = scanner.nextInt();

                        if (guess == secret) {
                            System.out.println("Поздравляю! Ты угадал 🎉");
                            break;
                        }

                        attempts--;

                        if (guess < secret) {
                            System.out.println("Загаданное число больше");
                        } else {
                            System.out.println("Загаданное число меньше");
                        }

                        System.out.println("Осталось попыток: " + attempts);
                    }

                    if (attempts == 0) {
                        System.out.println("Ты проиграл 😢 Загаданное число: " + secret);
                    }

                    break;

                case 2:
                    System.out.println("Правила:");
                    System.out.println("- Компьютер загадывает число от 1 до 10");
                    System.out.println("- У тебя 5 попыток");
                    System.out.println("- Нужно угадать число");
                    break;

                case 3:
                    System.out.println("Выход из игры...");
                    return;

                default:
                    System.out.println("Неверный выбор, попробуй снова");
            }
        }
    }
}*/
/*
import java.util.Scanner;
import java.util.Random;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        while (true) {
            showMenu();

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> playGame();
                case 2 -> showRules();
                case 3 -> exitGame();
                default -> System.out.println("Неверный выбор");
            }
        }
    }

    public static void showMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1 - Играть");
        System.out.println("2 - Правила");
        System.out.println("3 - Выход");
        System.out.print("Выбор: ");
    }

    public static void playGame() {

        int secret = random.nextInt(10) + 1;
        int attempts = 3;

        System.out.println("Я загадал число от 1 до 10!");

        while (attempts > 0) {

            System.out.print("Введите число: ");
            int guess = scanner.nextInt();

            if (guess == secret) {
                System.out.println("Поздравляю! Ты угадал 🎉");
                return;
            }

            attempts--;

            if (guess < secret) {
                System.out.println("Загаданное число больше");
            } else {
                System.out.println("Загаданное число меньше");
            }

            System.out.println("Осталось попыток: " + attempts);
        }

        System.out.println("Ты проиграл 😢 Загаданное число: " + secret);
    }

    public static void showRules() {
        System.out.println("\n=== ПРАВИЛА ===");
        System.out.println("- Компьютер загадывает число от 1 до 10");
        System.out.println("- У тебя 3 попытки");
        System.out.println("- Нужно угадать число");
    }

    public static void exitGame() {
        System.out.println("Выход из игры...");
        System.exit(0);
    }
}
/*import java.util.Scanner;
import java.util.ArrayList;

class User {
    int id;
    String name;
    int age;

    User(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();

        int nextId = 1;

        while  (true) {

            System.out.println("\n1 - Добавить игрока");
            System.out.println("2 - Показать игроков");
            System.out.println("3 - Удалить игрока по ID");
            System.out.println("4 - Выход");
            System.out.print("Выбор: ");

            String input = scanner.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести число!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("Введите имя игрока:");
                    String name = scanner.nextLine();

                    System.out.println("Введите возраст игрока:");
                    int age = Integer.parseInt(scanner.nextLine());

                    users.add(new User(nextId, name, age));
                    System.out.println("Добавлен игрок с ID: " + nextId);
                    nextId++;
                    break;

                case 2:
                    if (users.isEmpty()) {
                        System.out.println("Список игроков пуст");
                    } else {
                        for (User user : users) {
                            System.out.println("ID: " + user.id +
                                    " | " + user.name +
                                    " (" + user.age + " лет)");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Введите ID игрока:");
                    int idToRemove = Integer.parseInt(scanner.nextLine());

                    boolean removed = users.removeIf(user -> user.id == idToRemove);

                    if (removed) {
                        System.out.println("Игрок удален");
                    } else {
                        System.out.println("Игрок не найден");
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Неверный пункт меню");
            }
        }
    }
}*/
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
public class InsertTest {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/java_course";
        String user = "postgres";
        String password = "Wolksvagen";

        String sql = "INSERT INTO users (name, age) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "Мехрон");
            stmt.setInt(2, 20);

            stmt.executeUpdate();

            System.out.println("Пользователь добавлен в БД!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}